package com.chessplus.game;

import android.app.*;
import android.content.Context;
import android.os.Bundle;
import android.graphics.*;
import android.view.*;
import android.widget.*;
import android.media.*;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends Activity {
    private LinearLayout root;
    private ChessGame game;
    private ChessBoardView board;
    private TextView status;
    private ChessSoundPlayer sounds;

    private boolean vsAi = false;
    private boolean busy = false;

    private final ChessAI ai = new ChessAI();

    private int difficulty = 1;
    private int selectedR = -1, selectedC = -1;
    private int gameSession = 0;

    private final int orange = Color.rgb(244, 132, 35);
    private final int bg = Color.rgb(20, 23, 27);
    private final int panel = Color.rgb(34, 39, 45);

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);

        sounds = new ChessSoundPlayer(this);
        showMenu();
    }

    private int dp(float value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setIncludeFontPadding(false);
        return t;
    }

    private Button button(String value, Runnable action) {
        Button b = new Button(this);

        b.setText(value);
        b.setTextColor(Color.WHITE);
        b.setAllCaps(false);
        b.setTextSize(16);
        b.setGravity(Gravity.CENTER);
        b.setPadding(dp(12), 0, dp(12), 0);
        b.setMinHeight(dp(54));
        b.setMinimumHeight(dp(54));
        b.setMinimumWidth(dp(56));
        b.setBackground(shape(orange, dp(18)));
        b.setStateListAnimator(null);

        b.setOnClickListener(v -> action.run());

        return b;
    }

    private void base() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(bg);
        root.setPadding(dp(18), dp(12), dp(18), dp(12));
        root.setClipChildren(false);
        root.setClipToPadding(false);

        root.setOnApplyWindowInsetsListener((v, insets) -> {
            int topInset = insets.getSystemWindowInsetTop();
            int bottomInset = insets.getSystemWindowInsetBottom();

            v.setPadding(
                    dp(18),
                    dp(12) + topInset,
                    dp(18),
                    dp(12) + bottomInset
            );

            return insets.consumeSystemWindowInsets();
        });

        setContentView(root);
        root.requestApplyInsets();
    }

    private void showMenu() {
        gameSession++;
        busy = false;
        game = null;
        board = null;
        status = null;

        base();

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setGravity(Gravity.CENTER);
        content.setPadding(0, dp(22), 0, dp(22));

        scroll.addView(content, new ScrollView.LayoutParams(
                -1, -2
        ));

        root.addView(scroll, new LinearLayout.LayoutParams(
                -1, -1
        ));

        content.addView(new AvatarView(this),
                new LinearLayout.LayoutParams(dp(126), dp(126)));

        TextView title = text("CHESS+", 34, Color.WHITE);
        title.setTypeface(Typeface.create(
                "sans-serif-black", Typeface.BOLD
        ));

        LinearLayout.LayoutParams titleParams =
                new LinearLayout.LayoutParams(-1, dp(54));

        titleParams.topMargin = dp(8);
        content.addView(title, titleParams);

        TextView subtitle = text(
                "CLASSIC CHESS  •  PLAY YOUR WAY",
                12, 0xFFB7BEC7
        );

        content.addView(subtitle,
                new LinearLayout.LayoutParams(-1, dp(28)));

        Space space = new Space(this);
        content.addView(space,
                new LinearLayout.LayoutParams(1, dp(28)));

        addMenuButton(content, "ИГРА С ДРУГОМ",
                () -> startGame(false));

        addMenuButton(content, "ИГРА ПРОТИВ ИИ",
                this::chooseDifficulty);

        TextView footer = text(
                "Обычные шахматы · Локальная игра",
                13, 0xFFADB5BF
        );

        LinearLayout.LayoutParams footerParams =
                new LinearLayout.LayoutParams(-1, dp(42));

        footerParams.topMargin = dp(12);
        content.addView(footer, footerParams);
    }

    private void addMenuButton(
            LinearLayout parent, String value, Runnable action
    ) {
        Button b = button(value, action);

        LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(-1, dp(62));

        lp.setMargins(dp(4), dp(7), dp(4), dp(7));

        parent.addView(b, lp);
    }

    private void chooseDifficulty() {
        String[] levels = {
                "Лёгкий",
                "Средний",
                "Сложный"
        };

        new AlertDialog.Builder(this)
                .setTitle("Сложность ИИ")
                .setSingleChoiceItems(levels, difficulty, (d, w) -> {
                    difficulty = w;
                    d.dismiss();
                    startGame(true);
                })
                .setNegativeButton("Назад", null)
                .show();
    }

    private void startGame(boolean computer) {
        gameSession++;
        busy = false;

        vsAi = computer;
        game = new ChessGame();

        selectedR = selectedC = -1;

        base();

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setOrientation(LinearLayout.HORIZONTAL);

        Button back = button("‹", this::showMenu);
        back.setTextSize(29);
        back.setContentDescription("Назад");

        header.addView(back,
                new LinearLayout.LayoutParams(dp(58), dp(54)));

        TextView name = text(
                computer ? "ИГРА ПРОТИВ ИИ" : "ИГРА ВДВОЁМ",
                17, Color.WHITE
        );

        name.setTypeface(Typeface.create(
                "sans-serif-medium", Typeface.BOLD
        ));

        header.addView(name,
                new LinearLayout.LayoutParams(0, dp(54), 1f));

        Button undo = button("↶", this::undoMove);
        undo.setTextSize(25);
        undo.setContentDescription("Отменить ход");

        header.addView(undo,
                new LinearLayout.LayoutParams(dp(58), dp(54)));

        root.addView(header,
                new LinearLayout.LayoutParams(-1, dp(56)));

        status = text(game.status(), 15, Color.WHITE);
        status.setMaxLines(2);
        status.setPadding(dp(10), dp(8), dp(10), dp(8));
        status.setBackground(shape(panel, dp(16)));

        LinearLayout.LayoutParams statusParams =
                new LinearLayout.LayoutParams(-1, dp(54));

        statusParams.topMargin = dp(8);
        statusParams.bottomMargin = dp(8);

        root.addView(status, statusParams);

        board = new ChessBoardView(this);
        board.setGame(game);
        board.setListener(this::tapSquare);

        LinearLayout.LayoutParams boardParams =
                new LinearLayout.LayoutParams(-1, 0, 1f);

        boardParams.gravity = Gravity.CENTER;

        root.addView(board, boardParams);

        LinearLayout actions = new LinearLayout(this);
        actions.setGravity(Gravity.CENTER);
        actions.setOrientation(LinearLayout.HORIZONTAL);

        Button restart = button("Новая партия", () -> {
            gameSession++;
            busy = false;

            game.reset();
            selectedR = selectedC = -1;

            board.setGame(game);
            board.clearSelection();
            refreshStatus();
        });

        actions.addView(restart,
                new LinearLayout.LayoutParams(0, dp(56), 1f));

        Button menu = button("Меню", this::showMenu);

        LinearLayout.LayoutParams menuParams =
                new LinearLayout.LayoutParams(0, dp(56), 1f);

        menuParams.leftMargin = dp(10);

        actions.addView(menu, menuParams);

        LinearLayout.LayoutParams actionParams =
                new LinearLayout.LayoutParams(-1, dp(58));

        actionParams.topMargin = dp(8);

        root.addView(actions, actionParams);
    }

    private void undoMove() {
        if (busy || game == null || game.historySize() <= 1) {
            return;
        }

        game.undo();

        if (vsAi && game.historySize() > 1) {
            game.undo();
        }

        selectedR = selectedC = -1;

        board.setGame(game);
        board.clearSelection();
        refreshStatus();
    }

    private void tapSquare(int r, int c) {
        if (busy || game.isFinished()) return;
        if (vsAi && !game.whiteTurn()) return;

        int piece = game.piece(r, c);

        if (selectedR < 0) {
            if (piece != 0 &&
                    ChessGame.isWhite(piece) == game.whiteTurn()) {

                selectedR = r;
                selectedC = c;
                board.select(r, c);
            }
            return;
        }

        if (r == selectedR && c == selectedC) {
            selectedR = selectedC = -1;
            board.clearSelection();
            return;
        }

        ChessGame.Move chosen = null;

        for (ChessGame.Move m : game.legalFrom(selectedR, selectedC)) {
            if (m.tr == r && m.tc == c) {
                chosen = m;
                break;
            }
        }

        if (chosen != null) {
            if (chosen.promotion != 0) {
                showPromotion(selectedR, selectedC, r, c);
                return;
            }

            int capturedPiece = game.piece(chosen.tr, chosen.tc);
            if (capturedPiece == 0 && chosen.enPassant) {
                capturedPiece = game.piece(chosen.fr, chosen.tc);
            }

            if (game.play(chosen)) {
                playMoveSound(capturedPiece);
                board.moved(chosen);

                selectedR = selectedC = -1;
                refreshStatus();

                if (vsAi && !game.isFinished()) {
                    makeAiMove();
                }
            }
        } else if (piece != 0 &&
                ChessGame.isWhite(piece) == game.whiteTurn()) {

            selectedR = r;
            selectedC = c;
            board.select(r, c);
        } else {
            selectedR = selectedC = -1;
            board.clearSelection();
        }
    }

    private void showPromotion(int fr, int fc, int tr, int tc) {
        String[] options = {
                "Ферзь",
                "Ладья",
                "Слон",
                "Конь"
        };

        int[] values = {
                ChessGame.QUEEN,
                ChessGame.ROOK,
                ChessGame.BISHOP,
                ChessGame.KNIGHT
        };

        new AlertDialog.Builder(this)
                .setTitle("Превращение пешки")
                .setItems(options, (d, w) -> {
                    ChessGame.Move m =
                            new ChessGame.Move(fr, fc, tr, tc, values[w]);

                    int capturedPiece = game.piece(m.tr, m.tc);
                    if (capturedPiece == 0 && m.enPassant) {
                        capturedPiece = game.piece(m.fr, m.tc);
                    }

                    if (game.play(m)) {
                        playMoveSound(capturedPiece);
                        board.moved(m);

                        selectedR = selectedC = -1;
                        refreshStatus();

                        if (vsAi && !game.isFinished()) {
                            makeAiMove();
                        }
                    }
                })
                .show();
    }

    private void makeAiMove() {
        busy = true;
        status.setText("ИИ думает…");

        final int session = gameSession;
        final ChessGame position = game.copyGame();

        new Thread(() -> {
            ai.setLevel(difficulty);
            ChessGame.Move move = ai.choose(position);

            runOnUiThread(() -> {
                if (session != gameSession) return;

                busy = false;

                if (move != null) {
                    int capturedPiece = game.piece(move.tr, move.tc);
                    if (capturedPiece == 0 && move.enPassant) {
                        capturedPiece = game.piece(move.fr, move.tc);
                    }

                    if (game.play(move)) {
                        playMoveSound(capturedPiece);
                        board.moved(move);
                    }
                }

                refreshStatus();
            });
        }).start();
    }

    private void playMoveSound(int capturedPiece) {
        if (sounds == null || game == null) return;

        if (game.isFinished()) {
            sounds.playEnd();
        } else if (game.inCheck(game.whiteTurn())) {
            sounds.playCheck();
        } else if (capturedPiece != 0) {
            sounds.playCapture();
        } else {
            sounds.playMove();
        }
    }

    private void refresh() {
        board.setGame(game);
        board.clearSelection();
        refreshStatus();
    }

    private void refreshStatus() {
        if (status != null && game != null) {
            status.setText(game.status());
        }

        if (board != null && game != null) {
            board.setGame(game);
        }
    }

    @Override
    protected void onDestroy() {
        if (sounds != null) {
            sounds.release();
            sounds = null;
        }
        super.onDestroy();
    }

    @Override
    public void onBackPressed() {
        if (game != null) {
            showMenu();
        } else {
            super.onBackPressed();
        }
    }

    private class AvatarView extends View {
        private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);

        AvatarView(Context context) {
            super(context);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            float w = getWidth();
            float h = getHeight();

            float s = Math.min(w, h) * 0.43f;
            float x = w / 2f;
            float y = h / 2f;

            p.setColor(0xFF292F36);
            canvas.drawCircle(x, y, s * 1.15f, p);

            p.setShader(new LinearGradient(
                    x - s, y - s,
                    x + s, y + s,
                    0xFFFFA33D,
                    0xFFE56D19,
                    Shader.TileMode.CLAMP
            ));

            canvas.drawCircle(x, y, s, p);
            p.setShader(null);

            p.setColor(0xFF20252B);

            Path shield = new Path();
            shield.moveTo(x, y - s * 0.78f);
            shield.lineTo(x + s * 0.62f, y - s * 0.48f);
            shield.lineTo(x + s * 0.52f, y + s * 0.35f);
            shield.lineTo(x, y + s * 0.78f);
            shield.lineTo(x - s * 0.52f, y + s * 0.35f);
            shield.lineTo(x - s * 0.62f, y - s * 0.48f);
            shield.close();

            canvas.drawPath(shield, p);

            p.setShader(new LinearGradient(
                    x, y - s * 0.6f,
                    x, y + s * 0.5f,
                    0xFFFFF6E5,
                    0xFFD1C2A5,
                    Shader.TileMode.CLAMP
            ));

            Path knight = new Path();
            knight.moveTo(x - s * 0.35f, y + s * 0.43f);
            knight.lineTo(x - s * 0.23f, y - s * 0.05f);
            knight.lineTo(x - s * 0.04f, y - s * 0.25f);
            knight.lineTo(x - s * 0.16f, y - s * 0.58f);
            knight.lineTo(x + s * 0.17f, y - s * 0.43f);
            knight.lineTo(x + s * 0.42f, y - s * 0.05f);
            knight.lineTo(x + s * 0.25f, y + s * 0.43f);
            knight.close();

            canvas.drawPath(knight, p);
            p.setShader(null);

            p.setColor(orange);
            canvas.drawCircle(
                    x + s * 0.1f,
                    y - s * 0.29f,
                    s * 0.045f,
                    p
            );
        }
    }
}
