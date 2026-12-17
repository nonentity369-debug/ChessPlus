package com.games.chessplus;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;

import com.chessplus.game.ChessGame;

import java.util.ArrayList;
import java.util.List;

public class ChessBoardView extends View {
    public interface OnSquareTapListener {
        void onTap(int row, int col);
    }

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rect = new RectF();
    private ChessGame game;
    private OnSquareTapListener listener;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private List<ChessGame.Move> legalMoves = new ArrayList<>();
    private ChessGame.Move lastMove;

    private static final int LIGHT = Color.rgb(238, 238, 210);
    private static final int DARK = Color.rgb(118, 150, 86);
    private static final int SELECTED = Color.rgb(246, 246, 105);
    private static final int LAST_MOVE = Color.argb(105, 246, 246, 80);
    private static final int DOT = Color.argb(105, 20, 35, 18);

    public ChessBoardView(Context context) {
        super(context);
        setLayerType(View.LAYER_TYPE_SOFTWARE, null);
    }

    public void setGame(ChessGame value) {
        game = value;
        invalidate();
    }

    public void setOnSquareTapListener(OnSquareTapListener value) {
        listener = value;
    }

    public void setSelection(int row, int col, List<ChessGame.Move> moves,
                             ChessGame.Move previousMove) {
        selectedRow = row;
        selectedCol = col;
        legalMoves = moves == null ? new ArrayList<>() : moves;
        lastMove = previousMove;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (game == null) return;

        float size = Math.min(getWidth(), getHeight());
        float cell = size / 8f;
        int[][] pieces = game.boardCopy();

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                float left = col * cell;
                float top = row * cell;
                rect.set(left, top, left + cell, top + cell);

                boolean light = (row + col) % 2 == 0;
                paint.setColor(light ? LIGHT : DARK);
                canvas.drawRect(rect, paint);

                if (lastMove != null &&
                        ((row == lastMove.fr && col == lastMove.fc) ||
                         (row == lastMove.tr && col == lastMove.tc))) {
                    paint.setColor(LAST_MOVE);
                    canvas.drawRect(rect, paint);
                }

                if (row == selectedRow && col == selectedCol) {
                    paint.setColor(SELECTED);
                    canvas.drawRect(rect, paint);
                }

                drawPiece(canvas, pieces[row][col], left, top, cell);
            }
        }

        for (ChessGame.Move move : legalMoves) {
            float cx = (move.tc + 0.5f) * cell;
            float cy = (move.tr + 0.5f) * cell;
            int target = pieces[move.tr][move.tc];
            if (target == 0 && move.enPassant) target = pieces[move.fr][move.tc];

            if (target == 0) {
                paint.setColor(DOT);
                canvas.drawCircle(cx, cy, cell * 0.13f, paint);
            } else {
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(3f, cell * 0.055f));
                paint.setColor(Color.argb(190, 25, 45, 24));
                canvas.drawCircle(cx, cy, cell * 0.43f, paint);
                paint.setStyle(Paint.Style.FILL);
            }
        }

        drawCoordinates(canvas, cell, size);
    }

    private void drawPiece(Canvas canvas, int piece, float left, float top, float cell) {
        if (piece == 0) return;
        String symbol;
        switch (Math.abs(piece)) {
            case ChessGame.PAWN: symbol = piece > 0 ? "♙" : "♟"; break;
            case ChessGame.KNIGHT: symbol = piece > 0 ? "♘" : "♞"; break;
            case ChessGame.BISHOP: symbol = piece > 0 ? "♗" : "♝"; break;
            case ChessGame.ROOK: symbol = piece > 0 ? "♖" : "♜"; break;
            case ChessGame.QUEEN: symbol = piece > 0 ? "♕" : "♛"; break;
            default: symbol = piece > 0 ? "♔" : "♚"; break;
        }

        paint.setTypeface(Typeface.create("serif", Typeface.BOLD));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(cell * 0.78f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Math.max(1.2f, cell * 0.018f));
        paint.setColor(piece > 0 ? Color.rgb(48, 57, 48) : Color.rgb(245, 245, 229));
        float x = left + cell / 2f;
        float y = top + cell * 0.79f;
        canvas.drawText(symbol, x, y, paint);

        paint.setStyle(Paint.Style.FILL);
        paint.setColor(piece > 0 ? Color.rgb(250, 249, 235) : Color.rgb(35, 42, 36));
        canvas.drawText(symbol, x, y, paint);
    }

    private void drawCoordinates(Canvas canvas, float cell, float size) {
        paint.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        paint.setTextSize(cell * 0.13f);
        paint.setTextAlign(Paint.Align.LEFT);
        for (int row = 0; row < 8; row++) {
            paint.setColor((row % 2 == 0) ? DARK : LIGHT);
            canvas.drawText(String.valueOf(8 - row), 3f, row * cell + cell * 0.15f, paint);
        }
        paint.setTextAlign(Paint.Align.RIGHT);
        for (int col = 0; col < 8; col++) {
            paint.setColor((col % 2 == 0) ? DARK : LIGHT);
            canvas.drawText(String.valueOf((char) ('a' + col)),
                    (col + 1) * cell - 3f, size - cell * 0.035f, paint);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() != MotionEvent.ACTION_UP) return true;
        float cell = Math.min(getWidth(), getHeight()) / 8f;
        int col = (int) (event.getX() / cell);
        int row = (int) (event.getY() / cell);
        if (row >= 0 && row < 8 && col >= 0 && col < 8 && listener != null) {
            listener.onTap(row, col);
        }
        performClick();
        return true;
    }

    @Override
    public boolean performClick() {
        super.performClick();
        return true;
    }
}
