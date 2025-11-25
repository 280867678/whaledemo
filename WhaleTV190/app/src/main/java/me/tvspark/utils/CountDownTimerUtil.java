package me.tvspark.utils;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* loaded from: classes.dex */
public abstract class CountDownTimerUtil {
    private long IY;
    private long Ja;
    private boolean Jb = false;
    private Handler mHandler = new Handler() { // from class: me.tvspark.utils.CountDownTimerUtil.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            synchronized (CountDownTimerUtil.this) {
                long elapsedRealtime = CountDownTimerUtil.this.Ja - SystemClock.elapsedRealtime();
                if (elapsedRealtime > 0) {
                    if (elapsedRealtime < CountDownTimerUtil.this.IZ) {
                        sendMessageDelayed(obtainMessage(1), elapsedRealtime);
                    } else {
                        long elapsedRealtime2 = SystemClock.elapsedRealtime();
                        CountDownTimerUtil.this.onTick(elapsedRealtime);
                        long elapsedRealtime3 = (elapsedRealtime2 + CountDownTimerUtil.this.IZ) - SystemClock.elapsedRealtime();
                        while (elapsedRealtime3 < 0) {
                            elapsedRealtime3 += CountDownTimerUtil.this.IZ;
                        }
                        if (!CountDownTimerUtil.this.Jb) {
                            sendMessageDelayed(obtainMessage(1), elapsedRealtime3);
                        }
                    }
                } else {
                    CountDownTimerUtil.this.onFinish();
                }
            }
        }
    };
    private long IZ = 1000;

    public abstract void onFinish();

    public abstract void onTick(long j);

    public CountDownTimerUtil(long j) {
        this.IY = j;
    }

    public final void cancel() {
        this.mHandler.removeMessages(1);
        this.Jb = true;
    }

    public final synchronized CountDownTimerUtil dV() {
        if (this.IY <= 0) {
            onFinish();
            return this;
        }
        this.Ja = SystemClock.elapsedRealtime() + this.IY;
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1));
        this.Jb = false;
        return this;
    }
}
