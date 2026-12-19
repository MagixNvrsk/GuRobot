package com.rnim.p003rn.audio;

/* JADX INFO: loaded from: classes.dex */
public class StopWatch {
    private float elapsedTime = 0.0f;
    private boolean paused = true;
    private long start;

    public void start() {
        this.start = System.currentTimeMillis();
        this.paused = false;
    }

    public float stop() {
        if (!this.paused) {
            long now = System.currentTimeMillis();
            this.elapsedTime += (now - this.start) / 1000.0f;
            this.paused = true;
        }
        return this.elapsedTime;
    }

    public void reset() {
        this.start = 0L;
        this.elapsedTime = 0.0f;
        this.paused = true;
    }

    public float getTimeSeconds() {
        if (this.paused) {
            float seconds = this.elapsedTime;
            return seconds;
        }
        long now = System.currentTimeMillis();
        float seconds2 = this.elapsedTime + ((now - this.start) / 1000.0f);
        return seconds2;
    }
}
