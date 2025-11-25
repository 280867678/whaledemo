package me.tvspark.utils.wrapper.autoScrollPager.viewpager;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
//import android.support.v4.view.MotionEventCompat;
//import android.support.v4.view.PagerAdapter;
//import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Interpolator;

import androidx.core.view.MotionEventCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class AutoScrollViewPager extends ViewPager {
    private float MA;
    private CustomDurationScroller MB;
    int MC;
    int MD;
    private long Mq;
    boolean Mr;
    private boolean Ms;
    private int Mt;
    boolean Mu;
    private double Mv;
    private double Mw;
    public boolean Mx;
    private boolean My;
    private float Mz;
    int direction;
    private Handler handler;

    public AutoScrollViewPager(Context context) {
        super(context);
        this.Mq = 1500L;
        this.direction = 1;
        this.Mr = true;
        this.Ms = true;
        this.Mt = 0;
        this.Mu = true;
        this.Mv = 1.0d;
        this.Mw = 1.0d;
        this.Mx = false;
        this.My = false;
        this.Mz = 0.0f;
        this.MA = 0.0f;
        this.MB = null;
        init();
    }

    public AutoScrollViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Mq = 1500L;
        this.direction = 1;
        this.Mr = true;
        this.Ms = true;
        this.Mt = 0;
        this.Mu = true;
        this.Mv = 1.0d;
        this.Mw = 1.0d;
        this.Mx = false;
        this.My = false;
        this.Mz = 0.0f;
        this.MA = 0.0f;
        this.MB = null;
        init();
    }

    private void init() {
        this.handler = new MyHandler(this);
        eq();
    }

    public final void eo() {
        this.Mx = true;
        double d = this.Mq;
        double duration = this.MB.getDuration();
        double d2 = this.Mv;
        Double.isNaN(duration);
        Double.isNaN(d);
        Wwwwwwwwwwwwwwwwwwwwwwwwww((long) (d + ((duration / d2) * this.Mw)));
    }

    public final void ep() {
        this.Mx = false;
        this.handler.removeMessages(0);
    }

    public void setSwipeScrollDurationFactor(double d) {
        this.Mw = d;
    }

    public void setAutoScrollDurationFactor(double d) {
        this.Mv = d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(long j) {
        this.handler.removeMessages(0);
        this.handler.sendEmptyMessageDelayed(0, j);
    }

    private void eq() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            Field declaredField2 = ViewPager.class.getDeclaredField("sInterpolator");
            declaredField2.setAccessible(true);
            this.MB = new CustomDurationScroller(getContext(), (Interpolator) declaredField2.get(null));
            declaredField.set(this, this.MB);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (this.Ms) {
            if (actionMasked == 0 && this.Mx) {
                this.My = true;
                ep();
            } else if (motionEvent.getAction() == 1 && this.My) {
                eo();
            }
        }
        if (this.Mt == 2 || this.Mt == 1) {
            this.Mz = motionEvent.getX();
            if (motionEvent.getAction() == 0) {
                this.MA = this.Mz;
            }
            int currentItem = getCurrentItem();
            PagerAdapter adapter = getAdapter();
            int count = adapter == null ? 0 : adapter.getCount();
            if ((currentItem == 0 && this.MA <= this.Mz) || (currentItem == count - 1 && this.MA >= this.Mz)) {
                if (this.Mt == 2) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                } else {
                    if (count > 1) {
                        setCurrentItem((count - currentItem) - 1, this.Mu);
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return super.dispatchTouchEvent(motionEvent);
            }
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.MC = rawX;
            this.MD = rawY;
        } else if (action == 2) {
            if (Math.abs(rawX - this.MC) < Math.abs(rawY - this.MD)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            getParent().requestDisallowInterceptTouchEvent(true);
            return super.onInterceptTouchEvent(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.support.v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class MyHandler extends Handler {
        private final WeakReference<AutoScrollViewPager> ME;

        public MyHandler(AutoScrollViewPager autoScrollViewPager) {
            this.ME = new WeakReference<>(autoScrollViewPager);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AutoScrollViewPager autoScrollViewPager;
            int count;
            super.handleMessage(message);
            if (message.what == 0 && (autoScrollViewPager = this.ME.get()) != null) {
                autoScrollViewPager.MB.MF = autoScrollViewPager.Mv;
                PagerAdapter adapter = autoScrollViewPager.getAdapter();
                int currentItem = autoScrollViewPager.getCurrentItem();
                if (adapter != null && (count = adapter.getCount()) > 1) {
                    int i = autoScrollViewPager.direction == 0 ? currentItem - 1 : currentItem + 1;
                    if (i < 0) {
                        if (autoScrollViewPager.Mr) {
                            autoScrollViewPager.setCurrentItem(count - 1, autoScrollViewPager.Mu);
                        }
                    } else if (i == count) {
                        if (autoScrollViewPager.Mr) {
                            autoScrollViewPager.setCurrentItem(0, autoScrollViewPager.Mu);
                        }
                    } else {
                        autoScrollViewPager.setCurrentItem(i, true);
                    }
                }
                autoScrollViewPager.MB.MF = autoScrollViewPager.Mw;
                autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwwwwwww(autoScrollViewPager.Mq + autoScrollViewPager.MB.getDuration());
            }
        }
    }

    public long getInterval() {
        return this.Mq;
    }

    public void setInterval(long j) {
        this.Mq = j;
    }

    public int getDirection() {
        return this.direction == 0 ? 0 : 1;
    }

    public void setDirection(int i) {
        this.direction = i;
    }

    public void setCycle(boolean z) {
        this.Mr = z;
    }

    public void setStopScrollWhenTouch(boolean z) {
        this.Ms = z;
    }

    public int getSlideBorderMode() {
        return this.Mt;
    }

    public void setSlideBorderMode(int i) {
        this.Mt = i;
    }

    public void setBorderAnimation(boolean z) {
        this.Mu = z;
    }
}
