package me.tvspark.detector.base;

import me.tvspark.detector.base.utils.Logging;

/* loaded from: classes.dex */
public class LockWaitNotifyHelper {
    private volatile int mState = 0;
    private final Object mLock = new Object();

    public final void cZ() {
        synchronized (this.mLock) {
            this.mState = 0;
        }
    }

    public final void da() {
        synchronized (this.mLock) {
            if (this.mState == 0) {
                try {
                    this.mState = 1;
                    this.mLock.wait();
                } catch (InterruptedException unused) {
                    Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("waitForSignal()| error happened");
                }
            } else {
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("waitForSignal()| do nothing mState= " + this.mState);
            }
        }
    }

    public final void db() {
        synchronized (this.mLock) {
            if (this.mState == 0) {
                this.mState = 2;
            } else if (this.mState == 1) {
                this.mLock.notify();
            } else {
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("signalWaiter()| do nothing mState= " + this.mState);
            }
        }
    }
}
