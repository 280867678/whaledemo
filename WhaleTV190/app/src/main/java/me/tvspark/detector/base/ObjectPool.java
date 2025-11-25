package me.tvspark.detector.base;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import me.tvspark.detector.base.utils.Logging;

/* loaded from: classes.dex */
public class ObjectPool<T> {
    public IObjectFactory<T> FA;
    public HandlerThread FG;
    public Handler FH;
    private CopyOnWriteArrayList<T> Fz = new CopyOnWriteArrayList<>();
    public int FB = 5;
    private int FC = 0;
    private boolean FD = true;
    private LockWaitNotifyHelper FI = new LockWaitNotifyHelper();
    private final ReentrantLock FE = new ReentrantLock();
    private final Condition FF = this.FE.newCondition();

    public final T pop() throws InterruptedException {
        Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("pop()");
        ReentrantLock reentrantLock = this.FE;
        reentrantLock.lockInterruptibly();
        if (this.Fz.size() <= 0) {
            if (this.FA == null) {
                reentrantLock.unlock();
                return null;
            } else if (this.FC >= this.FB) {
                this.FF.await();
            } else {
                if (this.FD) {
                    this.FI.cZ();
                    TaskRunner.dc().post(new Runnable() { // from class: me.tvspark.detector.base.ObjectPool.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ObjectPool.this.Fz.add(ObjectPool.this.FA.cY());
                            ObjectPool.this.FI.db();
                        }
                    });
                    this.FI.da();
                } else {
                    this.Fz.add(this.FA.cY());
                }
                this.FC++;
            }
        }
        T remove = this.Fz.remove(0);
        reentrantLock.unlock();
        return remove;
    }
}
