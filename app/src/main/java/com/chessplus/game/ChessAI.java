package com.chessplus.game;

import java.util.*;

public class ChessAI {
    private final Random random = new Random();
    private int depth = 2;

    private static final int MATE_SCORE = 900000;
    private static final int INF = 1000000;

    public void setLevel(int level) {
        depth = level == 0 ? 1 : level == 1 ? 2 : 3;
    }

    public ChessGame.Move choose(ChessGame game) {
        List<ChessGame.Move> moves = game.getLegalMoves();

        if (moves.isEmpty()) return null;

        boolean aiWhite = game.whiteTurn();

        int best = -INF;
        int alpha = -INF;
        int beta = INF;

        ArrayList<ChessGame.Move> choices = new ArrayList<>();

        for (ChessGame.Move move : moves) {
            ChessGame branch = game.copyGame();

            if (!branch.play(move)) continue;

            int score = minimax(
                    branch,
                    depth - 1,
                    alpha,
                    beta,
                    aiWhite
            );

            if (score > best) {
                best = score;
                choices.clear();
                choices.add(move);
            } else if (score == best) {
                choices.add(move);
            }

            alpha = Math.max(alpha, best);
        }

        if (choices.isEmpty()) return null;

        return choices.get(random.nextInt(choices.size()));
    }

    private int minimax(
            ChessGame game,
            int remaining,
            int alpha,
            int beta,
            boolean aiWhite
    ) {
        List<ChessGame.Move> moves = game.getLegalMoves();

        if (moves.isEmpty()) {
            if (game.inCheck(game.whiteTurn())) {
                if (game.whiteTurn() == aiWhite) {
                    return -MATE_SCORE - remaining;
                } else {
                    return MATE_SCORE + remaining;
                }
            }

            return 0;
        }

        if (game.isDraw()) {
            return 0;
        }

        if (remaining <= 0) {
            return evaluate(game, aiWhite);
        }

        boolean maximizing = game.whiteTurn() == aiWhite;

        if (maximizing) {
            int best = -INF;

            for (ChessGame.Move move : moves) {
                ChessGame branch = game.copyGame();

                if (!branch.play(move)) continue;

                int score = minimax(
                        branch,
                        remaining - 1,
                        alpha,
                        beta,
                        aiWhite
                );

                best = Math.max(best, score);
                alpha = Math.max(alpha, best);

                if (beta <= alpha) break;
            }

            return best;
        } else {
            int best = INF;

            for (ChessGame.Move move : moves) {
                ChessGame branch = game.copyGame();

                if (!branch.play(move)) continue;

                int score = minimax(
                        branch,
                        remaining - 1,
                        alpha,
                        beta,
                        aiWhite
                );

                best = Math.min(best, score);
                beta = Math.min(beta, best);

                if (beta <= alpha) break;
            }

            return best;
        }
    }

    private int evaluate(ChessGame game, boolean white) {
        int score = 0;
        int[][] board = game.boardCopy();

        int whiteBishops = 0;
        int blackBishops = 0;

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                int piece = board[r][c];

                if (piece == 0) continue;

                int type = Math.abs(piece);
                int value = ChessGame.value(piece);

                int advance = piece > 0 ? 6 - r : r - 1;

                if (type == ChessGame.PAWN) {
                    value += advance * 7;

                    int center = 3 -
                            Math.abs(3 - c);

                    value += center * 3;
                }

                if (type == ChessGame.KNIGHT ||
                        type == ChessGame.BISHOP) {

                    int center = 6 -
                            (Math.abs(3 - c) + Math.abs(3 - r));

                    value += center * 5;
                }

                if (type == ChessGame.BISHOP) {
                    if (piece > 0) whiteBishops++;
                    else blackBishops++;
                }

                score += piece > 0 ? value : -value;
            }
        }

        if (whiteBishops >= 2) score += 30;
        if (blackBishops >= 2) score -= 30;

        return white ? score : -score;
    }
}
