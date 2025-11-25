package com.example.whaletv.whaleBanner;



import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import androidx.core.view.MotionEventCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;


/* loaded from: classes3.dex */
public class AutoScrollViewPager extends ViewPager {
    public int Wwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwww;
    public rv0 Wwwwwwwwwwwwwwwwww;
    public float Wwwwwwwwwwwwwwwwwww;
    public float Wwwwwwwwwwwwwwwwwwww;
    public boolean Wwwwwwwwwwwwwwwwwwwww;
    public boolean Wwwwwwwwwwwwwwwwwwwwww;
    public Handler Wwwwwwwwwwwwwwwwwwwwwww;
    public double Wwwwwwwwwwwwwwwwwwwwwwww;
    public double Wwwwwwwwwwwwwwwwwwwwwwwww;
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwww;
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

    /* loaded from: classes3.dex */
    public static class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww extends Handler {
        public final WeakReference<AutoScrollViewPager> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoScrollViewPager autoScrollViewPager) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new WeakReference<>(autoScrollViewPager);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AutoScrollViewPager autoScrollViewPager;
            int count;
            int i;
            super.handleMessage(message);
            if (message.what == 0 && (autoScrollViewPager = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get()) != null) {
                autoScrollViewPager.Wwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwwwwww;
                PagerAdapter adapter = autoScrollViewPager.getAdapter();
                int currentItem = autoScrollViewPager.getCurrentItem();
                if (adapter != null && (count = adapter.getCount()) > 1) {
                    int i2 = autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww == 0 ? currentItem - 1 : currentItem + 1;
                    if (i2 < 0) {
                        if (autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
                            i = count - 1;
                            autoScrollViewPager.setCurrentItem(i, autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwwwwwww);
                        }
                    } else if (i2 != count) {
                        autoScrollViewPager.setCurrentItem(i2, true);
                    } else if (autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
                        i = 0;
                        autoScrollViewPager.setCurrentItem(i, autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwwwwwww);
                    }
                }
                rv0 rv0Var = autoScrollViewPager.Wwwwwwwwwwwwwwwwww;
                rv0Var.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwwwww;
                long duration = autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww + rv0Var.getDuration();
                autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwwww.removeMessages(0);
                autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwwww.sendEmptyMessageDelayed(0, duration);
            }
        }
    }

    public AutoScrollViewPager(Context context) {
        super(context);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = 1500L;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = 1;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = true;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = true;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww = 0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww = true;
        this.Wwwwwwwwwwwwwwwwwwwwwwwww = 1.0d;
        this.Wwwwwwwwwwwwwwwwwwwwwwww = 1.0d;
        this.Wwwwwwwwwwwwwwwwwwwwww = false;
        this.Wwwwwwwwwwwwwwwwwwwww = false;
        this.Wwwwwwwwwwwwwwwwwwww = 0.0f;
        this.Wwwwwwwwwwwwwwwwwww = 0.0f;
        this.Wwwwwwwwwwwwwwwwww = null;
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
    }

    public AutoScrollViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = 1500L;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = 1;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = true;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = true;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww = 0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww = true;
        this.Wwwwwwwwwwwwwwwwwwwwwwwww = 1.0d;
        this.Wwwwwwwwwwwwwwwwwwwwwwww = 1.0d;
        this.Wwwwwwwwwwwwwwwwwwwwww = false;
        this.Wwwwwwwwwwwwwwwwwwwww = false;
        this.Wwwwwwwwwwwwwwwwwwww = 0.0f;
        this.Wwwwwwwwwwwwwwwwwww = 0.0f;
        this.Wwwwwwwwwwwwwwwwww = null;
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        this.Wwwwwwwwwwwwwwwwwwwwww = true;
        long duration = (long) (((this.Wwwwwwwwwwwwwwwwww.getDuration() / this.Wwwwwwwwwwwwwwwwwwwwwwwww) * this.Wwwwwwwwwwwwwwwwwwwwwwww) + this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
        this.Wwwwwwwwwwwwwwwwwwwwwww.removeMessages(0);
        this.Wwwwwwwwwwwwwwwwwwwwwww.sendEmptyMessageDelayed(0, duration);
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        this.Wwwwwwwwwwwwwwwwwwwwwww = new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            Field declaredField2 = ViewPager.class.getDeclaredField("sInterpolator");
            declaredField2.setAccessible(true);
            rv0 rv0Var = new rv0(getContext(), (Interpolator) declaredField2.get(null));
            this.Wwwwwwwwwwwwwwwwww = rv0Var;
            declaredField.set(this, rv0Var);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww) {
            if (actionMasked == 0 && this.Wwwwwwwwwwwwwwwwwwwwww) {
                this.Wwwwwwwwwwwwwwwwwwwww = true;
                this.Wwwwwwwwwwwwwwwwwwwwww = false;
                this.Wwwwwwwwwwwwwwwwwwwwwww.removeMessages(0);
            } else if (motionEvent.getAction() == 1 && this.Wwwwwwwwwwwwwwwwwwwww) {
                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
            }
        }
        int i = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww;
        if (i == 2 || i == 1) {
            this.Wwwwwwwwwwwwwwwwwwww = motionEvent.getX();
            if (motionEvent.getAction() == 0) {
                this.Wwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwww;
            }
            int currentItem = getCurrentItem();
            PagerAdapter adapter = getAdapter();
            int count = adapter == null ? 0 : adapter.getCount();
            if ((currentItem == 0 && this.Wwwwwwwwwwwwwwwwwww <= this.Wwwwwwwwwwwwwwwwwwww) || (currentItem == count - 1 && this.Wwwwwwwwwwwwwwwwwww >= this.Wwwwwwwwwwwwwwwwwwww)) {
                if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwww == 2) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                } else {
                    if (count > 1) {
                        setCurrentItem((count - currentItem) - 1, this.Wwwwwwwwwwwwwwwwwwwwwwwwww);
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return super.dispatchTouchEvent(motionEvent);
            }
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getDirection() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww == 0 ? 0 : 1;
    }

    public long getInterval() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    }

    public int getSlideBorderMode() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Wwwwwwwwwwwwwwwww = rawX;
            this.Wwwwwwwwwwwwwwww = rawY;
        } else if (action == 2) {
            if (Math.abs(rawX - this.Wwwwwwwwwwwwwwwww) < Math.abs(rawY - this.Wwwwwwwwwwwwwwww)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            getParent().requestDisallowInterceptTouchEvent(true);
            return super.onInterceptTouchEvent(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void setAutoScrollDurationFactor(double d) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwww = d;
    }

    public void setBorderAnimation(boolean z) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww = z;
    }

    public void setCycle(boolean z) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = z;
    }

    public void setDirection(int i) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
    }

    public void setInterval(long j) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = j;
    }

    public void setSlideBorderMode(int i) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww = i;
    }

    public void setStopScrollWhenTouch(boolean z) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = z;
    }

    public void setSwipeScrollDurationFactor(double d) {
        this.Wwwwwwwwwwwwwwwwwwwwwwww = d;
    }
}

