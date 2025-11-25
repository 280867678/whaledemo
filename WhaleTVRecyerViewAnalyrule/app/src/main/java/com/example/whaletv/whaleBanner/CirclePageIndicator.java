package com.example.whaletv.whaleBanner;


import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.viewpager.widget.ViewPager;

import com.example.whaletv.R;


/* loaded from: classes3.dex */
public class CirclePageIndicator extends View implements PageIndicator {
    public boolean Wwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwww;
    public float Wwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwww;
    public boolean Wwwwwwwwwwwwwwwwwww;
    public boolean Wwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwww;
    public float Wwwwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwwwwww;
    public ViewPager.OnPageChangeListener Wwwwwwwwwwwwwwwwwwwwwwwwww;
    public ViewPager Wwwwwwwwwwwwwwwwwwwwwwwwwww;
    public final Paint Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public final Paint Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public final Paint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

    /* loaded from: classes3.dex */
    public static class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww extends View.BaseSavedState {
        public static final Parcelable.Creator<Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww> CREATOR = new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

        /* loaded from: classes3.dex */
        public static class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements Parcelable.Creator<Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww> {
            @Override // android.os.Parcelable.Creator
            public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww createFromParcel(Parcel parcel) {
                return new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww[] newArray(int i) {
                return new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww[i];
            }
        }

        public /* synthetic */ Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
            super(parcel);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = parcel.readInt();
        }

        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
        }
    }

    public CirclePageIndicator(Context context) {
        this(context, null);
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.vpiCirclePageIndicatorStyle);
    }

    @SuppressLint("ResourceType")
    public CirclePageIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new Paint(1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = new Paint(1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = new Paint(1);
        this.Wwwwwwwwwwwwwwwww = -1.0f;
        this.Wwwwwwwwwwwwwwww = -1;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = resources.getColor(R.color.default_circle_indicator_page_color);
        int color2 = resources.getColor(R.color.default_circle_indicator_fill_color);
        int integer = resources.getInteger(R.integer.default_circle_indicator_orientation);
        int color3 = resources.getColor(R.color.default_circle_indicator_stroke_color);
        float dimension = resources.getDimension(R.dimen.default_circle_indicator_stroke_width);
        float dimension2 = resources.getDimension(R.dimen.default_circle_indicator_radius);
        boolean z = resources.getBoolean(R.bool.default_circle_indicator_centered);
        boolean z2 = resources.getBoolean(R.bool.default_circle_indicator_snap);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CirclePageIndicator, i, 0);
        this.Wwwwwwwwwwwwwwwwwwww = obtainStyledAttributes.getBoolean(2, z);
        this.Wwwwwwwwwwwwwwwwwwwww = obtainStyledAttributes.getInt(0, integer);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setStyle(Paint.Style.FILL);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setColor(obtainStyledAttributes.getColor(4, color));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.setStyle(Paint.Style.STROKE);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.setColor(obtainStyledAttributes.getColor(7, color3));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.setStrokeWidth(obtainStyledAttributes.getDimension(8, dimension));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww.setStyle(Paint.Style.FILL);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww.setColor(obtainStyledAttributes.getColor(3, color2));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = obtainStyledAttributes.getDimension(5, dimension2);
        this.Wwwwwwwwwwwwwwwwwww = obtainStyledAttributes.getBoolean(6, z2);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.Wwwwwwwwwwwwwwwwww = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
    }

    public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) ((this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww * 2.0f) + getPaddingTop() + getPaddingBottom() + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i) {
        ViewPager viewPager;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824 || (viewPager = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww) == null) {
            return size;
        }
        int count = viewPager.getAdapter().getCount();
        float paddingRight = getPaddingRight() + getPaddingLeft();
        float f = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        int i2 = (int) (((count - 1) * f) + (count * 2 * f) + paddingRight + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(i2, size) : i2;
    }

    public int getFillColor() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww.getColor();
    }

    public int getOrientation() {
        return this.Wwwwwwwwwwwwwwwwwwwww;
    }

    public int getPageColor() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getColor();
    }

    public float getRadius() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    }

    public int getStrokeColor() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.getColor();
    }

    public float getStrokeWidth() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.getStrokeWidth();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int count;
        int height;
        int paddingTop;
        int paddingBottom;
        int paddingLeft;
        float f;
        super.onDraw(canvas);
        ViewPager viewPager = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww;
        if (viewPager == null || (count = viewPager.getAdapter().getCount()) == 0) {
            return;
        }
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwww >= count) {
            setCurrentItem(count - 1);
            return;
        }
        if (this.Wwwwwwwwwwwwwwwwwwwww == 0) {
            height = getWidth();
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
            paddingLeft = getPaddingTop();
        } else {
            height = getHeight();
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
            paddingLeft = getPaddingLeft();
        }
        float f2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        float f3 = 3.0f * f2;
        float f4 = paddingLeft + f2;
        float f5 = paddingTop + f2;
        if (this.Wwwwwwwwwwwwwwwwwwww) {
            f5 += (((height - paddingTop) - paddingBottom) / 2.0f) - ((count * f3) / 2.0f);
        }
        float f6 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.getStrokeWidth() > 0.0f) {
            f6 -= this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.getStrokeWidth() / 2.0f;
        }
        for (int i = 0; i < count; i++) {
            float f7 = (i * f3) + f5;
            if (this.Wwwwwwwwwwwwwwwwwwwww == 0) {
                f = f4;
            } else {
                f = f7;
                f7 = f4;
            }
            if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getAlpha() > 0) {
                canvas.drawCircle(f7, f, f6, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
            }
            float f8 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            if (f6 != f8) {
                canvas.drawCircle(f7, f, f8, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww);
            }
        }
        float f9 = (this.Wwwwwwwwwwwwwwwwwww ? this.Wwwwwwwwwwwwwwwwwwwwwwww : this.Wwwwwwwwwwwwwwwwwwwwwwwww) * f3;
        if (!this.Wwwwwwwwwwwwwwwwwww) {
            f9 += this.Wwwwwwwwwwwwwwwwwwwwwww * f3;
        }
        float f10 = f5 + f9;
        if (this.Wwwwwwwwwwwwwwwwwwwww == 0) {
            f10 = f4;
            f4 = f10;
        }
        canvas.drawCircle(f4, f10, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2;
        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2;
        if (this.Wwwwwwwwwwwwwwwwwwwww == 0) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i);
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i2);
        } else {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i);
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i2);
        }
        setMeasuredDimension(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        this.Wwwwwwwwwwwwwwwwwwwwww = i;
        ViewPager.OnPageChangeListener onPageChangeListener = this.Wwwwwwwwwwwwwwwwwwwwwwwwww;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwww = i;
        this.Wwwwwwwwwwwwwwwwwwwwwww = f;
        invalidate();
        ViewPager.OnPageChangeListener onPageChangeListener = this.Wwwwwwwwwwwwwwwwwwwwwwwwww;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i, f, i2);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        if (this.Wwwwwwwwwwwwwwwwwww || this.Wwwwwwwwwwwwwwwwwwwwww == 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwww = i;
            this.Wwwwwwwwwwwwwwwwwwwwwwww = i;
            invalidate();
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.Wwwwwwwwwwwwwwwwwwwwwwwwww;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) parcelable;
        super.onRestoreInstanceState(wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getSuperState());
        int i = wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        this.Wwwwwwwwwwwwwwwwwwwwwwwww = i;
        this.Wwwwwwwwwwwwwwwwwwwwwwww = i;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(super.onSaveInstanceState());
        wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwww;
        return wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x;
        if (super.onTouchEvent(motionEvent)) {
            return true;
        }
        ViewPager viewPager = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww;
        if (viewPager == null || viewPager.getAdapter().getCount() == 0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x2 = MotionEventCompat.getX(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.Wwwwwwwwwwwwwwww));
                    float f = x2 - this.Wwwwwwwwwwwwwwwww;
                    if (!this.Wwwwwwwwwwwwwww && Math.abs(f) > this.Wwwwwwwwwwwwwwwwww) {
                        this.Wwwwwwwwwwwwwww = true;
                    }
                    if (this.Wwwwwwwwwwwwwww) {
                        this.Wwwwwwwwwwwwwwwww = x2;
                        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwww.isFakeDragging() || this.Wwwwwwwwwwwwwwwwwwwwwwwwwww.beginFakeDrag()) {
                            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww.fakeDragBy(f);
                        }
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                        this.Wwwwwwwwwwwwwwwww = MotionEventCompat.getX(motionEvent, actionIndex);
                        this.Wwwwwwwwwwwwwwww = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                    } else if (action == 6) {
                        int actionIndex2 = MotionEventCompat.getActionIndex(motionEvent);
                        if (MotionEventCompat.getPointerId(motionEvent, actionIndex2) == this.Wwwwwwwwwwwwwwww) {
                            this.Wwwwwwwwwwwwwwww = MotionEventCompat.getPointerId(motionEvent, actionIndex2 == 0 ? 1 : 0);
                        }
                        x = MotionEventCompat.getX(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.Wwwwwwwwwwwwwwww));
                    }
                }
                return true;
            }
            if (!this.Wwwwwwwwwwwwwww) {
                int count = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww.getAdapter().getCount();
                float width = getWidth();
                float f2 = width / 2.0f;
                float f3 = width / 6.0f;
                if (this.Wwwwwwwwwwwwwwwwwwwwwwwww > 0 && motionEvent.getX() < f2 - f3) {
                    if (action != 3) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww.setCurrentItem(this.Wwwwwwwwwwwwwwwwwwwwwwwww - 1);
                    }
                    return true;
                } else if (this.Wwwwwwwwwwwwwwwwwwwwwwwww < count - 1 && motionEvent.getX() > f2 + f3) {
                    if (action != 3) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww.setCurrentItem(this.Wwwwwwwwwwwwwwwwwwwwwwwww + 1);
                    }
                    return true;
                }
            }
            this.Wwwwwwwwwwwwwww = false;
            this.Wwwwwwwwwwwwwwww = -1;
            if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwww.isFakeDragging()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww.endFakeDrag();
            }
            return true;
        }
        this.Wwwwwwwwwwwwwwww = MotionEventCompat.getPointerId(motionEvent, 0);
        x = motionEvent.getX();
        this.Wwwwwwwwwwwwwwwww = x;
        return true;
    }

    public void setCentered(boolean z) {
        this.Wwwwwwwwwwwwwwwwwwww = z;
        invalidate();
    }

    public void setCurrentItem(int i) {
        ViewPager viewPager = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        viewPager.setCurrentItem(i);
        this.Wwwwwwwwwwwwwwwwwwwwwwwww = i;
        invalidate();
    }

    public void setFillColor(int i) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww.setColor(i);
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww = onPageChangeListener;
    }

    public void setOrientation(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("Orientation must be either HORIZONTAL or VERTICAL.");
        }
        this.Wwwwwwwwwwwwwwwwwwwww = i;
        requestLayout();
    }

    public void setPageColor(int i) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setColor(i);
        invalidate();
    }

    public void setRadius(float f) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = f;
        invalidate();
    }

    public void setSnap(boolean z) {
        this.Wwwwwwwwwwwwwwwwwww = z;
        invalidate();
    }

    public void setStrokeColor(int i) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.setColor(i);
        invalidate();
    }

    public void setStrokeWidth(float f) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.setStrokeWidth(f);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww = viewPager;
        viewPager.setOnPageChangeListener(this);
        invalidate();
    }
}
