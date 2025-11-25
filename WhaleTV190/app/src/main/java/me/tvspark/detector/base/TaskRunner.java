package me.tvspark.detector.base;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public class TaskRunner {
    private Handler FL;

    /* synthetic */ TaskRunner(byte b) {
        this();
    }

    private TaskRunner() {
        this.FL = new Handler(Looper.getMainLooper());
    }

    /* loaded from: classes.dex */
    static class SingletonHolder {
        static TaskRunner FM = new TaskRunner((byte) 0);

        private SingletonHolder() {
        }
    }

    public static synchronized Handler dc() {
        Handler handler;
        synchronized (TaskRunner.class) {
            handler = SingletonHolder.FM.FL;
        }
        return handler;
    }
}
