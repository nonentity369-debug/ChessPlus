package com.chessplus.game;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.*;
import android.view.*;
import android.view.animation.DecelerateInterpolator;
import java.util.*;

public class ChessBoardView extends View {
    public interface Listener {
        void onSquare(int row, int col);
    }

    private ChessGame game;
    private Listener listener;

    private int selectedR = -1, selectedC = -1;
    private List<ChessGame.Move> hints = new ArrayList<>();
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);

    private float cell, left, top, anim = 1f;
    private ChessGame.Move lastMove;
    private ValueAnimator animator;
    private int lastHistorySize = 1;

    private final int light = Color.rgb(238, 220, 190);
    private final int dark = Color.rgb(143, 96, 68);
    private final int orange = Color.rgb(244, 132, 35);

    public ChessBoardView(Context context) {
        super(context);
        setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        setFocusable(true);
    }

    public void setGame(ChessGame g) {
        if (g == null) return;

        int size = g.historySize();

        if (size < lastHistorySize || size <= 1) {
            lastMove = null;
            anim = 1f;

            if (animator != null) {
                animator.cancel();
                animator = null;
            }
        }

        game = g;
        lastHistorySize = size;
        invalidate();
    }

    public void setListener(Listener l) {
        listener = l;
    }

    public void select(int r, int c) {
        selectedR = r;
        selectedC = c;
        hints = game == null ? new ArrayList<>() : game.legalFrom(r, c);
        invalidate();
    }

    public void clearSelection() {
        selectedR = selectedC = -1;
        hints.clear();
        invalidate();
    }

    public void moved(ChessGame.Move m) {
        if (m == null || game == null) return;

        lastMove = m;
        lastHistorySize = game.historySize();
        clearSelection();

        if (animator != null) animator.cancel();

        anim = 0f;

        animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(210);
        animator.setInterpolator(new DecelerateInterpolator());

        animator.addUpdateListener(v -> {
            anim = (float) v.getAnimatedValue();
            invalidate();
        });

        animator.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        if (game == null) return;

        float size = Math.min(getWidth(), getHeight());
        if (size <= 0) return;

        cell = size / 8f;
        left = (getWidth() - size) / 2f;
        top = (getHeight() - size) / 2f;

        drawBoard(canvas);
        drawCheck(canvas);
        drawHints(canvas);
        drawPieces(canvas);
        drawCoordinates(canvas);
        drawBorder(canvas);
    }

    private void drawBoard(Canvas canvas) {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                float x = left + c * cell;
                float y = top + r * cell;

                p.setStyle(Paint.Style.FILL);
                p.setColor(((r + c) & 1) == 0 ? light : dark);
                p.clearShadowLayer();

                canvas.drawRect(x, y, x + cell, y + cell, p);

                boolean selected = r == selectedR && c == selectedC;
                boolean previous = lastMove != null &&
                        ((r == lastMove.fr && c == lastMove.fc) ||
                         (r == lastMove.tr && c == lastMove.tc));

                if (selected || previous) {
                    p.setColor(selected ? 0x88FF9D22 : 0x55FFAA45);
                    canvas.drawRect(x, y, x + cell, y + cell, p);
                }
            }
        }
    }

    private void drawCheck(Canvas canvas) {
        if (!game.inCheck(game.whiteTurn())) return;

        int king = game.whiteTurn()
                ? ChessGame.KING
                : -ChessGame.KING;

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if (game.piece(r, c) == king) {
                    float x = left + c * cell;
                    float y = top + r * cell;

                    p.setColor(0x88E53935);
                    canvas.drawRect(x, y, x + cell, y + cell, p);
                    return;
                }
            }
        }
    }

    private void drawHints(Canvas canvas) {
        for (ChessGame.Move m : hints) {
            float x = left + (m.tc + 0.5f) * cell;
            float y = top + (m.tr + 0.5f) * cell;

            if (game.piece(m.tr, m.tc) == 0) {
                p.setStyle(Paint.Style.FILL);
                p.setColor(0x9950A060);
                canvas.drawCircle(x, y, cell * 0.115f, p);
            } else {
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(cell * 0.055f);
                p.setColor(0xBB50A060);
                canvas.drawCircle(x, y, cell * 0.43f, p);
                p.setStyle(Paint.Style.FILL);
            }
        }
    }

    private void drawPieces(Canvas canvas) {
        int[][] b = game.boardCopy();

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                int piece = b[r][c];
                if (piece == 0) continue;

                if (anim < 1f && lastMove != null &&
                        r == lastMove.tr && c == lastMove.tc) {
                    continue;
                }

                drawPiece(
                        canvas,
                        left + (c + 0.5f) * cell,
                        top + (r + 0.5f) * cell,
                        piece
                );
            }
        }

        if (anim < 1f && lastMove != null) {
            int piece = b[lastMove.tr][lastMove.tc];

            float x = left +
                    (lastMove.fc +
                    (lastMove.tc - lastMove.fc) * anim + 0.5f) * cell;

            float y = top +
                    (lastMove.fr +
                    (lastMove.tr - lastMove.fr) * anim + 0.5f) * cell;

            drawPiece(canvas, x, y, piece);
        }
    }

    private void drawPiece(Canvas canvas, float x, float y, int piece) {
        if (piece == 0) return;

        boolean white = piece > 0;
        int type = Math.abs(piece);

        float s = cell * 0.58f;

        int outline = white ? 0xFF776B59 : 0xFF111419;
        int detail = white ? 0xFFB7A98F : 0xFF9299A3;
        int topColor = white ? 0xFFFFF9EA : 0xFF646A73;
        int bottomColor = white ? 0xFFD0C2A5 : 0xFF20242B;

        canvas.save();
        canvas.translate(x, y);

        drawBase(canvas, s, white, outline);

        Path shape = new Path();

        switch (type) {
            case ChessGame.PAWN:
                drawPawn(canvas, s, white, outline, detail,
                        topColor, bottomColor);
                break;

            case ChessGame.KNIGHT:
                drawKnight(canvas, s, white, outline, detail,
                        topColor, bottomColor);
                break;

            case ChessGame.BISHOP:
                drawBishop(canvas, s, white, outline, detail,
                        topColor, bottomColor);
                break;

            case ChessGame.ROOK:
                drawRook(canvas, s, white, outline, detail,
                        topColor, bottomColor);
                break;

            case ChessGame.QUEEN:
                drawQueen(canvas, s, white, outline, detail,
                        topColor, bottomColor);
                break;

            case ChessGame.KING:
                drawKing(canvas, s, white, outline, detail,
                        topColor, bottomColor);
                break;
        }

        canvas.restore();
    }

    private void drawBase(Canvas c, float s, boolean white, int outline) {
        p.setStyle(Paint.Style.FILL);
        p.setColor(0x66000000);
        p.setShadowLayer(s * 0.12f, 0, s * 0.09f, 0x99000000);

        c.drawOval(
                -s * 0.72f, s * 0.34f,
                 s * 0.72f, s * 0.64f, p
        );

        p.clearShadowLayer();

        p.setShader(new LinearGradient(
                0, s * 0.32f,
                0, s * 0.62f,
                white ? 0xFFFFF6E2 : 0xFF555A63,
                white ? 0xFFC9B999 : 0xFF191C22,
                Shader.TileMode.CLAMP
        ));

        c.drawRoundRect(
                -s * 0.68f, s * 0.31f,
                 s * 0.68f, s * 0.57f,
                s * 0.09f, s * 0.09f, p
        );

        p.setShader(null);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(s * 0.045f);
        p.setColor(outline);

        c.drawRoundRect(
                -s * 0.68f, s * 0.31f,
                 s * 0.68f, s * 0.57f,
                s * 0.09f, s * 0.09f, p
        );

        p.setStyle(Paint.Style.FILL);
    }

    private void fillShape(
            Canvas c, Path path,
            int outline, int topColor, int bottomColor, float s
    ) {
        p.setStyle(Paint.Style.FILL);
        p.setShader(new LinearGradient(
                0, -s,
                0, s * 0.4f,
                topColor, bottomColor,
                Shader.TileMode.CLAMP
        ));

        p.setShadowLayer(s * 0.045f, 0, s * 0.035f, 0x66000000);
        c.drawPath(path, p);

        p.clearShadowLayer();
        p.setShader(null);

        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(s * 0.045f);
        p.setStrokeJoin(Paint.Join.ROUND);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setColor(outline);
        c.drawPath(path, p);

        p.setStyle(Paint.Style.FILL);
    }

    private void detailLine(
            Canvas c, float x1, float y1,
            float x2, float y2, float s, int color
    ) {
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(s * 0.045f);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setColor(color);
        c.drawLine(x1, y1, x2, y2, p);
        p.setStyle(Paint.Style.FILL);
    }

    private void drawPawn(
            Canvas c, float s, boolean white,
            int outline, int detail, int topColor, int bottomColor
    ) {
        Path body = new Path();

        body.moveTo(-s * 0.31f, s * 0.35f);
        body.quadTo(-s * 0.39f, s * 0.04f, -s * 0.18f, -s * 0.12f);
        body.quadTo(-s * 0.12f, -s * 0.22f, -s * 0.17f, -s * 0.29f);
        body.quadTo(0, -s * 0.38f, s * 0.17f, -s * 0.29f);
        body.quadTo(s * 0.12f, -s * 0.22f, s * 0.18f, -s * 0.12f);
        body.quadTo(s * 0.39f, s * 0.04f, s * 0.31f, s * 0.35f);
        body.close();

        fillShape(c, body, outline, topColor, bottomColor, s);

        p.setShader(new LinearGradient(
                0, -s * 0.72f, 0, -s * 0.35f,
                topColor, bottomColor, Shader.TileMode.CLAMP
        ));
        c.drawCircle(0, -s * 0.49f, s * 0.18f, p);
        p.setShader(null);

        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(s * 0.04f);
        p.setColor(outline);
        c.drawCircle(0, -s * 0.49f, s * 0.18f, p);
        p.setStyle(Paint.Style.FILL);

        detailLine(c, -s * 0.18f, s * 0.17f,
                s * 0.18f, s * 0.17f, s, detail);
    }

    private void drawKnight(
            Canvas c, float s, boolean white,
            int outline, int detail, int topColor, int bottomColor
    ) {
        Path body = new Path();

        body.moveTo(-s * 0.39f, s * 0.36f);
        body.lineTo(-s * 0.31f, -s * 0.05f);
        body.quadTo(-s * 0.30f, -s * 0.27f, -s * 0.08f, -s * 0.38f);
        body.lineTo(-s * 0.20f, -s * 0.69f);
        body.quadTo(s * 0.01f, -s * 0.68f, s * 0.15f, -s * 0.48f);
        body.lineTo(s * 0.39f, -s * 0.20f);
        body.quadTo(s * 0.48f, -s * 0.04f, s * 0.34f, s * 0.36f);
        body.close();

        fillShape(c, body, outline, topColor, bottomColor, s);

        Path mane = new Path();
        mane.moveTo(-s * 0.25f, -s * 0.12f);
        mane.quadTo(-s * 0.02f, -s * 0.29f, s * 0.20f, -s * 0.19f);

        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(s * 0.065f);
        p.setColor(detail);
        c.drawPath(mane, p);
        p.setStyle(Paint.Style.FILL);

        p.setColor(orange);
        c.drawCircle(s * 0.13f, -s * 0.39f, s * 0.055f, p);

        p.setColor(white ? 0xFF5A5042 : 0xFFF0E6D5);
        c.drawCircle(s * 0.13f, -s * 0.39f, s * 0.025f, p);

        detailLine(c, -s * 0.13f, s * 0.17f,
                s * 0.17f, s * 0.17f, s, detail);
    }

    private void drawBishop(
            Canvas c, float s, boolean white,
            int outline, int detail, int topColor, int bottomColor
    ) {
        Path body = new Path();

        body.moveTo(-s * 0.34f, s * 0.36f);
        body.quadTo(-s * 0.30f, s * 0.04f, -s * 0.14f, -s * 0.18f);
        body.lineTo(-s * 0.23f, -s * 0.38f);
        body.lineTo(0, -s * 0.75f);
        body.lineTo(s * 0.23f, -s * 0.38f);
        body.lineTo(s * 0.14f, -s * 0.18f);
        body.quadTo(s * 0.30f, s * 0.04f, s * 0.34f, s * 0.36f);
        body.close();

        fillShape(c, body, outline, topColor, bottomColor, s);

        detailLine(c, -s * 0.13f, -s * 0.45f,
                s * 0.12f, -s * 0.20f, s, orange);

        p.setColor(detail);
        c.drawCircle(0, -s * 0.75f, s * 0.045f, p);

        detailLine(c, -s * 0.20f, s * 0.16f,
                s * 0.20f, s * 0.16f, s, detail);
    }

    private void drawRook(
            Canvas c, float s, boolean white,
            int outline, int detail, int topColor, int bottomColor
    ) {
        Path body = new Path();

        body.moveTo(-s * 0.36f, s * 0.36f);
        body.lineTo(-s * 0.30f, -s * 0.38f);
        body.lineTo(-s * 0.43f, -s * 0.38f);
        body.lineTo(-s * 0.43f, -s * 0.63f);
        body.lineTo(-s * 0.21f, -s * 0.63f);
        body.lineTo(-s * 0.21f, -s * 0.49f);
        body.lineTo(-s * 0.07f, -s * 0.49f);
        body.lineTo(-s * 0.07f, -s * 0.63f);
        body.lineTo(s * 0.07f, -s * 0.63f);
        body.lineTo(s * 0.07f, -s * 0.49f);
        body.lineTo(s * 0.21f, -s * 0.49f);
        body.lineTo(s * 0.21f, -s * 0.63f);
        body.lineTo(s * 0.43f, -s * 0.63f);
        body.lineTo(s * 0.43f, -s * 0.38f);
        body.lineTo(s * 0.30f, -s * 0.38f);
        body.lineTo(s * 0.36f, s * 0.36f);
        body.close();

        fillShape(c, body, outline, topColor, bottomColor, s);

        detailLine(c, -s * 0.22f, -s * 0.20f,
                s * 0.22f, -s * 0.20f, s, detail);

        detailLine(c, -s * 0.24f, s * 0.13f,
                s * 0.24f, s * 0.13f, s, detail);
    }

    private void drawQueen(
            Canvas c, float s, boolean white,
            int outline, int detail, int topColor, int bottomColor
    ) {
        Path body = new Path();

        body.moveTo(-s * 0.37f, s * 0.36f);
        body.lineTo(-s * 0.30f, -s * 0.20f);
        body.lineTo(-s * 0.19f, -s * 0.02f);
        body.lineTo(-s * 0.10f, -s * 0.36f);
        body.lineTo(0, -s * 0.12f);
        body.lineTo(s * 0.10f, -s * 0.36f);
        body.lineTo(s * 0.19f, -s * 0.02f);
        body.lineTo(s * 0.30f, -s * 0.20f);
        body.lineTo(s * 0.37f, s * 0.36f);
        body.close();

        fillShape(c, body, outline, topColor, bottomColor, s);

        for (int i = -1; i <= 1; i++) {
            float xx = i * s * 0.28f;
            float yy = i == 0 ? -s * 0.52f : -s * 0.35f;

            p.setColor(orange);
            c.drawCircle(xx, yy, s * 0.085f, p);

            p.setColor(white ? 0xFFFFE6B7 : 0xFFFFB45C);
            c.drawCircle(xx - s * 0.02f, yy - s * 0.02f,
                    s * 0.025f, p);
        }

        detailLine(c, -s * 0.22f, s * 0.15f,
                s * 0.22f, s * 0.15f, s, detail);
    }

    private void drawKing(
            Canvas c, float s, boolean white,
            int outline, int detail, int topColor, int bottomColor
    ) {
        Path body = new Path();

        body.moveTo(-s * 0.37f, s * 0.36f);
        body.lineTo(-s * 0.30f, -s * 0.28f);
        body.quadTo(-s * 0.20f, -s * 0.43f, -s * 0.12f, -s * 0.45f);
        body.lineTo(s * 0.12f, -s * 0.45f);
        body.quadTo(s * 0.20f, -s * 0.43f, s * 0.30f, -s * 0.28f);
        body.lineTo(s * 0.37f, s * 0.36f);
        body.close();

        fillShape(c, body, outline, topColor, bottomColor, s);

        p.setColor(orange);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(s * 0.09f);
        p.setStrokeCap(Paint.Cap.ROUND);

        c.drawLine(0, -s * 0.94f, 0, -s * 0.43f, p);
        c.drawLine(-s * 0.19f, -s * 0.75f,
                s * 0.19f, -s * 0.75f, p);

        p.setStyle(Paint.Style.FILL);

        p.setColor(white ? 0xFFFFE0A7 : 0xFFFFB45C);
        c.drawCircle(0, -s * 0.94f, s * 0.055f, p);

        detailLine(c, -s * 0.20f, s * 0.14f,
                s * 0.20f, s * 0.14f, s, detail);
    }

    private void drawCoordinates(Canvas canvas) {
        p.setTextSize(cell * 0.12f);
        p.setTypeface(Typeface.create("sans-serif-medium", Typeface.BOLD));
        p.setTextAlign(Paint.Align.LEFT);

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                boolean isLight = ((r + c) & 1) == 0;

                p.setColor(isLight ? 0x997D654C : 0x99F1D9C0);

                float x = left + c * cell + cell * 0.055f;
                float y = top + (r + 1) * cell - cell * 0.045f;

                if (r == 7) {
                    canvas.drawText(
                            String.valueOf((char) ('a' + c)),
                            x, y, p
                    );
                }

                if (c == 0) {
                    canvas.drawText(
                            String.valueOf(8 - r),
                            x, top + r * cell + cell * 0.15f, p
                    );
                }
            }
        }
    }

    private void drawBorder(Canvas canvas) {
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(Math.max(2f, cell * 0.025f));
        p.setColor(0xFF30251E);

        canvas.drawRect(
                left, top,
                left + cell * 8,
                top + cell * 8,
                p
        );

        p.setStyle(Paint.Style.FILL);
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent e) {
        if (e.getActionMasked() == MotionEvent.ACTION_UP) {
            if (cell <= 0 || listener == null) return true;

            float x = e.getX() - left;
            float y = e.getY() - top;

            if (x >= 0 && y >= 0 &&
                    x < cell * 8 && y < cell * 8) {

                listener.onSquare(
                        (int) (y / cell),
                        (int) (x / cell)
                );
            }

            performClick();
            return true;
        }

        return true;
    }

    @Override
    public boolean performClick() {
        super.performClick();
        return true;
    }
}
