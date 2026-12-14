package com.chessplus.game;

import java.util.*;

public class ChessGame {
    public static final int EMPTY=0, PAWN=1, KNIGHT=2, BISHOP=3, ROOK=4, QUEEN=5, KING=6;

    public static class Move {
        public int fr,fc,tr,tc,promotion;
        public boolean enPassant,castle;
        public Move(int fr,int fc,int tr,int tc){this(fr,fc,tr,tc,0);}
        public Move(int fr,int fc,int tr,int tc,int promotion){
            this.fr=fr;this.fc=fc;this.tr=tr;this.tc=tc;this.promotion=promotion;
        }
    }

    public static class State {
        int[][] b;
        boolean whiteTurn,wK,wQ,bK,bQ;
        int epR=-1,epC=-1,halfmove,fullmove=1;

        State(int[][] board){
            b=copyBoard(board);
            whiteTurn=true;
            wK=wQ=bK=bQ=true;
        }

        State(State s){
            b=copyBoard(s.b);
            whiteTurn=s.whiteTurn;
            wK=s.wK;wQ=s.wQ;bK=s.bK;bQ=s.bQ;
            epR=s.epR;epC=s.epC;
            halfmove=s.halfmove;fullmove=s.fullmove;
        }
    }

    private State state;
    private final ArrayList<State> history=new ArrayList<>();

    public ChessGame(){reset();}

    public void reset(){
        int[][] b=new int[8][8];
        int[] back={ROOK,KNIGHT,BISHOP,QUEEN,KING,BISHOP,KNIGHT,ROOK};

        for(int c=0;c<8;c++){
            b[0][c]=-back[c];
            b[1][c]=-PAWN;
            b[6][c]=PAWN;
            b[7][c]=back[c];
        }

        state=new State(b);
        history.clear();
        history.add(new State(state));
    }

    public int piece(int r,int c){return state.b[r][c];}
    public boolean whiteTurn(){return state.whiteTurn;}
    public int[][] boardCopy(){return copyBoard(state.b);}
    public int historySize(){return history.size();}

    public void undo(){
        if(history.size()>1){
            history.remove(history.size()-1);
            state=new State(history.get(history.size()-1));
        }
    }

    public State snapshot(){return new State(state);}

    public ChessGame copyGame(){
        ChessGame copy=new ChessGame();
        copy.state=new State(state);
        copy.history.clear();
        for(State past:history){
            copy.history.add(new State(past));
        }
        return copy;
    }

    public boolean play(Move m){
        for(Move legal:getLegalMoves()){
            if(same(m,legal)){
                apply(legal);
                return true;
            }
        }
        return false;
    }

    private boolean same(Move a,Move b){
        return a.fr==b.fr&&a.fc==b.fc&&a.tr==b.tr&&a.tc==b.tc&&a.promotion==b.promotion;
    }

    public List<Move> getLegalMoves(){
        ArrayList<Move> out=new ArrayList<>();

        for(int r=0;r<8;r++)for(int c=0;c<8;c++){
            int p=state.b[r][c];
            if(p==0||isWhite(p)!=state.whiteTurn)continue;

            for(Move m:pseudo(r,c)){
                State old=state;
                State next=new State(state);
                applyTo(next,m);
                state=next;
                boolean safe=!inCheck(!state.whiteTurn);
                state=old;
                if(safe)out.add(m);
            }
        }
        return out;
    }

    public List<Move> legalFrom(int r,int c){
        ArrayList<Move> out=new ArrayList<>();
        for(Move m:getLegalMoves())
            if(m.fr==r&&m.fc==c)out.add(m);
        return out;
    }

    public boolean inCheck(boolean white){
        int king=white?KING:-KING,kr=-1,kc=-1;
        for(int r=0;r<8;r++)for(int c=0;c<8;c++)
            if(state.b[r][c]==king){kr=r;kc=c;}
        return kr>=0&&attacked(kr,kc,!white);
    }

    private boolean attacked(int r,int c,boolean byWhite){
        int sign=byWhite?1:-1;
        int pr=r+(byWhite?1:-1);

        for(int dc:new int[]{-1,1})
            if(inside(pr,c+dc)&&state.b[pr][c+dc]==sign*PAWN)return true;

        int[][] knights={{-2,-1},{-2,1},{-1,-2},{-1,2},
                {1,-2},{1,2},{2,-1},{2,1}};

        for(int[] d:knights)
            if(inside(r+d[0],c+d[1])&&state.b[r+d[0]][c+d[1]]==sign*KNIGHT)
                return true;

        for(int dr=-1;dr<=1;dr++)for(int dc=-1;dc<=1;dc++){
            if(dr==0&&dc==0)continue;
            int rr=r+dr,cc=c+dc,dist=1;

            while(inside(rr,cc)){
                int p=state.b[rr][cc];

                if(p!=0){
                    if(isWhite(p)==byWhite){
                        int t=Math.abs(p);
                        if(t==QUEEN||
                           (dist==1&&t==KING)||
                           ((dr==0||dc==0)&&t==ROOK)||
                           ((dr!=0&&dc!=0)&&t==BISHOP))
                            return true;
                    }
                    break;
                }

                rr+=dr;cc+=dc;dist++;
            }
        }
        return false;
    }

    private List<Move> pseudo(int r,int c){
        ArrayList<Move> out=new ArrayList<>();
        int p=state.b[r][c],t=Math.abs(p),dir=p>0?-1:1;

        if(t==PAWN){
            int nr=r+dir;

            if(inside(nr,c)&&state.b[nr][c]==0){
                addPawn(out,r,c,nr,c);

                int start=p>0?6:1;
                if(r==start&&state.b[r+2*dir][c]==0)
                    out.add(new Move(r,c,r+2*dir,c));
            }

            for(int dc:new int[]{-1,1}){
                int nc=c+dc;
                if(!inside(nr,nc))continue;

                int target=state.b[nr][nc];
                if(target!=0&&Math.abs(target)!=KING&&isWhite(target)!=(p>0))
                    addPawn(out,r,c,nr,nc);

                if(nr==state.epR&&nc==state.epC){
                    Move m=new Move(r,c,nr,nc);
                    m.enPassant=true;
                    out.add(m);
                }
            }
        }
        else if(t==KNIGHT){
            int[][] ds={{-2,-1},{-2,1},{-1,-2},{-1,2},
                    {1,-2},{1,2},{2,-1},{2,1}};
            for(int[] d:ds)addIfFree(out,r,c,r+d[0],c+d[1],p);
        }
        else{
            int[][] ds;

            if(t==KING)
                ds=new int[][]{{-1,-1},{-1,0},{-1,1},{0,-1},{0,1},{1,-1},{1,0},{1,1}};
            else if(t==BISHOP)
                ds=new int[][]{{-1,-1},{-1,1},{1,-1},{1,1}};
            else if(t==ROOK)
                ds=new int[][]{{-1,0},{1,0},{0,-1},{0,1}};
            else
                ds=new int[][]{{-1,-1},{-1,0},{-1,1},{0,-1},{0,1},{1,-1},{1,0},{1,1}};

            for(int[] d:ds){
                int rr=r+d[0],cc=c+d[1];

                while(inside(rr,cc)){
                    int q=state.b[rr][cc];

                    if(q==0)out.add(new Move(r,c,rr,cc));
                    else{
                        if(Math.abs(q)!=KING&&isWhite(q)!=(p>0))out.add(new Move(r,c,rr,cc));
                        break;
                    }

                    if(t==KING)break;
                    rr+=d[0];cc+=d[1];
                }
            }

            if(t==KING)addCastles(out,r,c,p);
        }

        return out;
    }

    private void addCastles(List<Move> out,int r,int c,int p){
        if(p>0&&r==7&&c==4&&!inCheck(true)){
            if(state.wK&&state.b[7][5]==0&&state.b[7][6]==0&&
               state.b[7][7]==ROOK&&!attacked(7,5,false)&&!attacked(7,6,false)){
                Move m=new Move(7,4,7,6);m.castle=true;out.add(m);
            }

            if(state.wQ&&state.b[7][1]==0&&state.b[7][2]==0&&state.b[7][3]==0&&
               state.b[7][0]==ROOK&&!attacked(7,3,false)&&!attacked(7,2,false)){
                Move m=new Move(7,4,7,2);m.castle=true;out.add(m);
            }
        }

        if(p<0&&r==0&&c==4&&!inCheck(false)){
            if(state.bK&&state.b[0][5]==0&&state.b[0][6]==0&&
               state.b[0][7]==-ROOK&&!attacked(0,5,true)&&!attacked(0,6,true)){
                Move m=new Move(0,4,0,6);m.castle=true;out.add(m);
            }

            if(state.bQ&&state.b[0][1]==0&&state.b[0][2]==0&&state.b[0][3]==0&&
               state.b[0][0]==-ROOK&&!attacked(0,3,true)&&!attacked(0,2,true)){
                Move m=new Move(0,4,0,2);m.castle=true;out.add(m);
            }
        }
    }

    private void addPawn(List<Move> out,int fr,int fc,int tr,int tc){
        if(tr==0||tr==7){
            for(int q:new int[]{QUEEN,ROOK,BISHOP,KNIGHT})
                out.add(new Move(fr,fc,tr,tc,q));
        }else out.add(new Move(fr,fc,tr,tc));
    }

    private void addIfFree(List<Move> out,int r,int c,int rr,int cc,int p){
        if(inside(rr,cc)&&(state.b[rr][cc]==0||(Math.abs(state.b[rr][cc])!=KING&&isWhite(state.b[rr][cc])!=(p>0))))
            out.add(new Move(r,c,rr,cc));
    }

    private boolean inside(int r,int c){return r>=0&&r<8&&c>=0&&c<8;}

    private void apply(Move m){
        applyTo(state,m);
        history.add(new State(state));
    }

    private void applyTo(State s,Move m){
        int p=s.b[m.fr][m.fc],captured=s.b[m.tr][m.tc];
        s.epR=s.epC=-1;

        if(m.enPassant){
            captured=s.b[m.fr][m.tc];
            s.b[m.fr][m.tc]=0;
        }

        s.b[m.fr][m.fc]=0;
        s.b[m.tr][m.tc]=m.promotion==0?p:(p>0?m.promotion:-m.promotion);

        if(m.castle){
            if(m.tc==6){
                s.b[m.tr][5]=s.b[m.tr][7];
                s.b[m.tr][7]=0;
            }else if(m.tc==2){
                s.b[m.tr][3]=s.b[m.tr][0];
                s.b[m.tr][0]=0;
            }
        }

        if(p==KING){s.wK=false;s.wQ=false;}
        if(p==-KING){s.bK=false;s.bQ=false;}

        if(m.fr==7&&m.fc==0||m.tr==7&&m.tc==0)s.wQ=false;
        if(m.fr==7&&m.fc==7||m.tr==7&&m.tc==7)s.wK=false;
        if(m.fr==0&&m.fc==0||m.tr==0&&m.tc==0)s.bQ=false;
        if(m.fr==0&&m.fc==7||m.tr==0&&m.tc==7)s.bK=false;

        if(Math.abs(p)==PAWN&&Math.abs(m.tr-m.fr)==2){
            s.epR=(m.tr+m.fr)/2;s.epC=m.fc;
        }

        s.halfmove=(Math.abs(p)==PAWN||captured!=0)?0:s.halfmove+1;
        if(!s.whiteTurn)s.fullmove++;
        s.whiteTurn=!s.whiteTurn;
    }

    public boolean isDraw(){
        return state.halfmove>=150 ||
                isInsufficientMaterial() ||
                repetitionCount()>=5;
    }

    public boolean isDrawByThreefoldRepetition(){
        return repetitionCount()>=3;
    }

    private int repetitionCount(){
        int count=0;
        for(State past:history){
            if(samePosition(state,past))count++;
        }
        return count;
    }

    private boolean samePosition(State a,State b){
        if(a.whiteTurn!=b.whiteTurn ||
                a.wK!=b.wK || a.wQ!=b.wQ ||
                a.bK!=b.bK || a.bQ!=b.bQ ||
                effectiveEpFile(a)!=effectiveEpFile(b))return false;

        for(int r=0;r<8;r++)
            for(int c=0;c<8;c++)
                if(a.b[r][c]!=b.b[r][c])return false;

        return true;
    }

    private int effectiveEpFile(State s){
        if(s.epR<0 || s.epC<0)return -1;

        int pawnRow=s.epR+(s.whiteTurn?1:-1);
        int pawn=s.whiteTurn?PAWN:-PAWN;

        for(int dc:new int[]{-1,1}){
            int c=s.epC+dc;
            if(inside(pawnRow,c)&&s.b[pawnRow][c]==pawn)
                return s.epC;
        }
        return -1;
    }

    private boolean isInsufficientMaterial(){
        int knights=0,bishops=0;
        int bishopSquareColor=-1;
        boolean bishopsSameColor=true;

        for(int r=0;r<8;r++){
            for(int c=0;c<8;c++){
                int piece=state.b[r][c];
                if(piece==0 || Math.abs(piece)==KING)continue;

                int type=Math.abs(piece);
                if(type==KNIGHT)knights++;
                else if(type==BISHOP){
                    bishops++;
                    int color=(r+c)&1;
                    if(bishopSquareColor<0)bishopSquareColor=color;
                    else if(bishopSquareColor!=color)bishopsSameColor=false;
                }else{
                    return false;
                }
            }
        }

        int minors=knights+bishops;
        if(minors==0)return true;
        if(minors==1)return true;
        return knights==0 && bishops>0 && bishopsSameColor;
    }

    public String status(){
        List<Move> moves=getLegalMoves();

        if(moves.isEmpty())
            return inCheck(state.whiteTurn)?
                    "Мат! Победили "+(state.whiteTurn?"чёрные":"белые")+".":"Пат. Ничья.";

        if(state.halfmove>=150)return "Ничья по правилу 75 ходов.";
        if(isInsufficientMaterial())return "Ничья: недостаточно материала.";
        if(repetitionCount()>=5)return "Ничья: пятикратное повторение позиции.";

        return (state.whiteTurn?"Ход белых":"Ход чёрных")+
                (inCheck(state.whiteTurn)?" · Шах!":"");
    }

    public boolean isFinished(){
        return getLegalMoves().isEmpty() || isDraw();
    }
    public static boolean isWhite(int p){return p>0;}

    public static int value(int p){
        switch(Math.abs(p)){
            case PAWN:return 100;
            case KNIGHT:return 320;
            case BISHOP:return 330;
            case ROOK:return 500;
            case QUEEN:return 900;
            default:return 20000;
        }
    }

    private static int[][] copyBoard(int[][] b){
        int[][] n=new int[8][8];
        for(int r=0;r<8;r++)n[r]=b[r].clone();
        return n;
    }
}
