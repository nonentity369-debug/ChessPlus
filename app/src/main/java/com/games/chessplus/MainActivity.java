package com.games.chessplus;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;

import com.chessplus.game.ChessGame;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {
    private static final int BG = Color.rgb(16, 26, 22);
    private static final int PANEL = Color.rgb(27, 42, 34);
    private static final int PANEL_LIGHT = Color.rgb(38, 58, 46);
    private static final int GREEN = Color.rgb(129, 182, 76);
    private static final int WHITE = Color.rgb(245, 247, 242);
    private static final int MUTED = Color.rgb(170, 184, 172);

    private LinearLayout root;
    private ChessGame game;
    private ChessBoardView boardView;
    private TextView statusView;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private ChessGame.Move lastMove;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        showMainMenu();
    }

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private GradientDrawable rounded(int color, int radiusDp) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radiusDp));
        return drawable;
    }

    private TextView label(String value, int size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setGravity(Gravity.CENTER);
        view.setIncludeFontPadding(false);
        if (bold) view.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        return view;
    }

    private Button makeButton(String title, Runnable action, boolean primary) {
        Button button = new Button(this);
        button.setText(title);
        button.setTextColor(primary ? Color.rgb(18, 30, 21) : WHITE);
        button.setTextSize(16);
        button.setAllCaps(false);
        button.setTypeface(Typeface.create("sans-serif-medium", Typeface.BOLD));
        button.setMinHeight(dp(54));
        button.setBackground(rounded(primary ? GREEN : PANEL_LIGHT, 16));
        button.setStateListAnimator(null);
        button.setOnClickListener(v -> action.run());
        return button;
    }

    private void createRoot() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(BG);
        root.setPadding(dp(18), dp(12), dp(18), dp(14));
        setContentView(root);
    }

    private void showMainMenu() {
        game = null;
        boardView = null;
        createRoot();

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, -1));

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setGravity(Gravity.CENTER_HORIZONTAL);
        content.setPadding(0, dp(24), 0, dp(18));
        scroll.addView(content, new ScrollView.LayoutParams(-1, -2));

        TextView mark = label("♞", 72, GREEN, true);
        content.addView(mark, new LinearLayout.LayoutParams(-1, dp(92)));

        TextView title = label("ШАХМАТЫ+", 31, WHITE, true);
        title.setLetterSpacing(0.08f);
        content.addView(title, new LinearLayout.LayoutParams(-1, dp(52)));

        TextView subtitle = label("ТВОЯ ДОСКА. ТВОИ ПРАВИЛА.", 12, MUTED, true);
        subtitle.setLetterSpacing(0.12f);
        content.addView(subtitle, new LinearLayout.LayoutParams(-1, dp(30)));

        Space gap = new Space(this);
        content.addView(gap, new LinearLayout.LayoutParams(1, dp(30)));

        addMenuCard(content, "ЛОКАЛЬНАЯ ИГРА", "Два игрока на одном устройстве",
                "♟", true, this::startLocalGame);
        addMenuCard(content, "ОНЛАЙН", "Играй с другими игроками",
                "◎", false, this::showOnlineInfo);
        addMenuCard(content, "МОДЫ", "Новые правила, способности и режимы",
                "✦", false, this::showMods);

        TextView footer = label("CHESS+  •  BUILD YOUR OWN GAME", 10, MUTED, false);
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(-1, dp(40));
        footerParams.topMargin = dp(20);
        content.addView(footer, footerParams);
    }

    private void addMenuCard(LinearLayout parent, String title, String subtitle,
                             String symbol, boolean primary, Runnable action) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(dp(16), dp(10), dp(14), dp(10));
        card.setBackground(rounded(primary ? GREEN : PANEL, 18));
        card.setOnClickListener(v -> action.run());

        TextView icon = label(symbol, 30, primary ? BG : GREEN, true);
        card.addView(icon, new LinearLayout.LayoutParams(dp(48), dp(54)));

        LinearLayout textColumn = new LinearLayout(this);
        textColumn.setOrientation(LinearLayout.VERTICAL);
        textColumn.setGravity(Gravity.CENTER_VERTICAL);
        TextView heading = label(title, 15, primary ? BG : WHITE, true);
        heading.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        TextView detail = label(subtitle, 11, primary ? Color.rgb(43, 66, 43) : MUTED, false);
        detail.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        textColumn.addView(heading);
        LinearLayout.LayoutParams detailParams = new LinearLayout.LayoutParams(-1, dp(24));
        textColumn.addView(detail, detailParams);
        card.addView(textColumn, new LinearLayout.LayoutParams(0, -2, 1f));

        TextView arrow = label("›", 30, primary ? BG : MUTED, false);
        card.addView(arrow, new LinearLayout.LayoutParams(dp(24), dp(48)));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(82));
        params.topMargin = dp(8);
        params.bottomMargin = dp(8);
        parent.addView(card, params);
    }

    private void showOnlineInfo() {
        showInfoScreen("ОНЛАЙН", "Онлайн-режим предусмотрен в структуре Chess+, но для настоящих матчей нужен сетевой сервер и система подключения игроков. Сейчас этот раздел подготовлен как пункт меню, а не имитация работающего мультиплеера.");
    }

    private void showMods() {
        showInfoScreen("МОДЫ", "Здесь будет выбор модификаций. Первым запланирован JoJo-мод: расы, стили боя, стенды, фазы, HP и особые способности. Пока модификации не подключены к игровому движку.");
    }

    private void showInfoScreen(String title, String message) {
        createRoot();
        Button back = makeButton("‹  Назад", this::showMainMenu, false);
        LinearLayout.LayoutParams backParams = new LinearLayout.LayoutParams(-1, dp(52));
        root.addView(back, backParams);

        Space gap = new Space(this);
        root.addView(gap, new LinearLayout.LayoutParams(1, dp(34)));

        TextView heading = label(title, 27, WHITE, true);
        root.addView(heading, new LinearLayout.LayoutParams(-1, dp(60)));

        TextView body = label(message, 15, MUTED, false);
        body.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL);
        body.setPadding(dp(12), dp(14), dp(12), dp(14));
        body.setBackground(rounded(PANEL, 18));
        LinearLayout.LayoutParams bodyParams = new LinearLayout.LayoutParams(-1, -2);
        bodyParams.topMargin = dp(14);
        root.addView(body, bodyParams);
    }

    private void startLocalGame() {
        game = new ChessGame();
        selectedRow = selectedCol = -1;
        lastMove = null;
        createRoot();

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setOrientation(LinearLayout.HORIZONTAL);
        Button back = makeButton("‹", this::showMainMenu, false);
        back.setTextSize(25);
        header.addView(back, new LinearLayout.LayoutParams(dp(54), dp(48)));

        TextView heading = label("ЛОКАЛЬНАЯ ИГРА", 15, WHITE, true);
        LinearLayout.LayoutParams headingParams = new LinearLayout.LayoutParams(0, dp(48), 1f);
        headingParams.leftMargin = dp(8);
        header.addView(heading, headingParams);

        Button undo = makeButton("↶", this::undoMove, false);
        undo.setTextSize(23);
        header.addView(undo, new LinearLayout.LayoutParams(dp(54), dp(48)));
        root.addView(header, new LinearLayout.LayoutParams(-1, dp(50)));

        statusView = label(game.status(), 15, WHITE, true);
        statusView.setBackground(rounded(PANEL, 14));
        LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(-1, dp(44));
        statusParams.topMargin = dp(10);
        statusParams.bottomMargin = dp(10);
        root.addView(statusView, statusParams);

        TextView blackPlayer = label("●  ЧЁРНЫЕ", 12, MUTED, true);
        blackPlayer.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        root.addView(blackPlayer, new LinearLayout.LayoutParams(-1, dp(27)));

        int boardSize = getResources().getDisplayMetrics().widthPixels - dp(36);
        boardView = new ChessBoardView(this);
        boardView.setGame(game);
        boardView.setOnSquareTapListener(this::onSquareTap);
        LinearLayout.LayoutParams boardParams = new LinearLayout.LayoutParams(boardSize, boardSize);
        boardParams.gravity = Gravity.CENTER_HORIZONTAL;
        root.addView(boardView, boardParams);

        TextView whitePlayer = label("●  БЕЛЫЕ", 12, MUTED, true);
        whitePlayer.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams whiteParams = new LinearLayout.LayoutParams(-1, dp(27));
        whiteParams.topMargin = dp(4);
        root.addView(whitePlayer, whiteParams);

        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        Button restart = makeButton("Новая партия", this::confirmRestart, true);
        Button menu = makeButton("В меню", this::showMainMenu, false);
        actions.addView(restart, new LinearLayout.LayoutParams(0, dp(52), 1f));
        LinearLayout.LayoutParams menuParams = new LinearLayout.LayoutParams(0, dp(52), 1f);
        menuParams.leftMargin = dp(8);
        actions.addView(menu, menuParams);
        LinearLayout.LayoutParams actionsParams = new LinearLayout.LayoutParams(-1, dp(54));
        actionsParams.topMargin = dp(12);
        root.addView(actions, actionsParams);
    }

    private void confirmRestart() {
        new AlertDialog.Builder(this)
                .setTitle("Новая партия?")
                .setMessage("Текущая партия будет сброшена.")
                .setNegativeButton("Отмена", null)
                .setPositiveButton("Начать", (dialog, which) -> {
                    game.reset();
                    selectedRow = selectedCol = -1;
                    lastMove = null;
                    refreshBoard();
                })
                .show();
    }

    private void undoMove() {
        if (game == null || game.historySize() <= 1) return;
        game.undo();
        selectedRow = selectedCol = -1;
        lastMove = null;
        refreshBoard();
    }

    private void onSquareTap(int row, int col) {
        if (game == null || game.isFinished()) return;
        int piece = game.piece(row, col);

        if (selectedRow < 0) {
            if (piece != 0 && ChessGame.isWhite(piece) == game.whiteTurn()) {
                selectPiece(row, col);
            }
            return;
        }

        if (row == selectedRow && col == selectedCol) {
            clearSelection();
            return;
        }

        List<ChessGame.Move> candidates = game.legalFrom(selectedRow, selectedCol);
        ArrayList<ChessGame.Move> matching = new ArrayList<>();
        for (ChessGame.Move move : candidates) {
            if (move.tr == row && move.tc == col) matching.add(move);
        }

        if (!matching.isEmpty()) {
            if (matching.size() > 1 && matching.get(0).promotion != 0) {
                showPromotion(matching);
            } else {
                executeMove(matching.get(0));
            }
            return;
        }

        if (piece != 0 && ChessGame.isWhite(piece) == game.whiteTurn()) {
            selectPiece(row, col);
        } else {
            clearSelection();
        }
    }

    private void selectPiece(int row, int col) {
        selectedRow = row;
        selectedCol = col;
        boardView.setSelection(row, col, game.legalFrom(row, col), lastMove);
    }

    private void clearSelection() {
        selectedRow = selectedCol = -1;
        boardView.setSelection(-1, -1, new ArrayList<>(), lastMove);
    }

    private void showPromotion(List<ChessGame.Move> moves) {
        String[] names = {"Ферзь", "Ладья", "Слон", "Конь"};
        int[] types = {ChessGame.QUEEN, ChessGame.ROOK, ChessGame.BISHOP, ChessGame.KNIGHT};
        new AlertDialog.Builder(this)
                .setTitle("Превращение пешки")
                .setItems(names, (dialog, which) -> {
                    for (ChessGame.Move move : moves) {
                        if (move.promotion == types[which]) {
                            executeMove(move);
                            return;
                        }
                    }
                })
                .setOnCancelListener(dialog -> clearSelection())
                .show();
    }

    private void executeMove(ChessGame.Move move) {
        if (game.play(move)) {
            lastMove = move;
            selectedRow = selectedCol = -1;
            refreshBoard();
            boardView.performHapticFeedback(android.view.HapticFeedbackConstants.VIRTUAL_KEY);
        }
    }

    private void refreshBoard() {
        if (statusView != null) statusView.setText(game.status());
        if (boardView != null) {
            boardView.setGame(game);
            boardView.setSelection(-1, -1, new ArrayList<>(), lastMove);
        }
    }

    @Override
    public void onBackPressed() {
        if (game != null) showMainMenu();
        else super.onBackPressed();
    }
}
