package com.chessplus.game;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.util.Base64;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

public final class ChessSoundPlayer {
    private final SoundPool pool;
    private final Set<Integer> ready = new HashSet<>();

    private int moveId;
    private int captureId;
    private int checkId;
    private int endId;

    public ChessSoundPlayer(Context context) {
        AudioAttributes attributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build();

        pool = new SoundPool.Builder()
                .setMaxStreams(4)
                .setAudioAttributes(attributes)
                .build();

        pool.setOnLoadCompleteListener((soundPool, sampleId, status) -> {
            if (status == 0) ready.add(sampleId);
        });

        moveId = load(context, "sounds/move.ogg.b64");
        captureId = load(context, "sounds/capture.mp3.b64");
        checkId = load(context, "sounds/check.mp3.b64");
        endId = load(context, "sounds/checkmate.mp3.b64");
    }

    private int load(Context context, String assetName) {
        try {
            ByteArrayOutputStream output = new ByteArrayOutputStream();

            try (InputStream input = context.getAssets().open(assetName)) {
                byte[] buffer = new byte[4096];
                int count;
                while ((count = input.read(buffer)) != -1) {
                    output.write(buffer, 0, count);
                }
            }

            byte[] audio = Base64.decode(
                    output.toByteArray(), Base64.DEFAULT
            );

            String fileName = assetName.substring(
                    assetName.lastIndexOf('/') + 1
            ).replace(".b64", "");

            File file = new File(context.getCacheDir(),
                    "chess_sound_" + fileName);

            try (FileOutputStream stream = new FileOutputStream(file)) {
                stream.write(audio);
                stream.flush();
            }

            return pool.load(file.getAbsolutePath(), 1);
        } catch (Exception ignored) {
            return 0;
        }
    }

    private void play(int soundId, float volume) {
        if (soundId != 0 && ready.contains(soundId)) {
            pool.play(soundId, volume, volume, 1, 0, 1.0f);
        }
    }

    public void playMove() {
        play(moveId, 0.48f);
    }

    public void playCapture() {
        play(captureId, 0.78f);
    }

    public void playCheck() {
        play(checkId, 0.82f);
    }

    public void playEnd() {
        play(endId, 0.9f);
    }

    public void release() {
        ready.clear();
        pool.release();
    }
}
