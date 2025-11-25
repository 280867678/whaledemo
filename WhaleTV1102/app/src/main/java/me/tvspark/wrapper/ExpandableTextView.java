package me.tvspark.wrapper;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import me.tvspark.R;

/* loaded from: classes3.dex */
public class ExpandableTextView extends LinearLayout implements View.OnClickListener {
    public static final String Wwwwwwwwwwwwwwwww = ExpandableTextView.class.getSimpleName();
    public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww Wwwwwwwwwwwwwwwwww;
    public boolean Wwwwwwwwwwwwwwwwwww;
    public float Wwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwww;
    public String Wwwwwwwwwwwwwwwwwwwwww;
    public String Wwwwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwww;
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

    /* loaded from: classes3.dex */
    public interface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView, boolean z);
    }

    /* loaded from: classes3.dex */
    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww extends Animation {
        public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        public final View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view, int i, int i2) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = view;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = i2;
            setDuration(ExpandableTextView.this.Wwwwwwwwwwwwwwwwwwwww);
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            int i = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            int i2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            int i3 = (int) (((i - i2) * f) + i2);
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setMaxHeight(i3 - expandableTextView.Wwwwwwwwwwwwwwwwwwwwwwww);
            if (Float.compare(ExpandableTextView.this.Wwwwwwwwwwwwwwwwwwww, 1.0f) != 0) {
                ExpandableTextView expandableTextView2 = ExpandableTextView.this;
                TextView textView = expandableTextView2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                float f2 = expandableTextView2.Wwwwwwwwwwwwwwwwwwww;
                textView.setAlpha(((1.0f - f2) * f) + f2);
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getLayoutParams().height = i3;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.requestLayout();
        }

        @Override // android.view.animation.Animation
        public void initialize(int i, int i2, int i3, int i4) {
            super.initialize(i, i2, i3, i4);
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    /* loaded from: classes3.dex */
    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements Runnable {
        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.Wwwwwwwwwwwwwwwwwwwwwwww = expandableTextView.getHeight() - ExpandableTextView.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getHeight();
            String str = ExpandableTextView.Wwwwwwwwwwwwwwwww;
            int i = ExpandableTextView.this.Wwwwwwwwwwwwwwwwwwwwwwww;
        }
    }

    /* loaded from: classes3.dex */
    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements Animation.AnimationListener {
        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ExpandableTextView.this.clearAnimation();
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.Wwwwwwwwwwwwwwwwwww = false;
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = expandableTextView.Wwwwwwwwwwwwwwwwww;
            if (wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww != null) {
                wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(expandableTextView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, !expandableTextView.Wwwwwwwwwwwwwwwwwwwwwwwwwwww);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setAlpha(expandableTextView.Wwwwwwwwwwwwwwwwwwww);
        }
    }

    public ExpandableTextView(Context context) {
        this(context, null);
    }

    public ExpandableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = true;
        this.Wwwwwwwwwwwwwwwwwwwwwww = "点击展开";
        this.Wwwwwwwwwwwwwwwwwwwwww = "点击收起";
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet);
    }

    @TargetApi(11)
    public ExpandableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = true;
        this.Wwwwwwwwwwwwwwwwwwwwwww = "点击展开";
        this.Wwwwwwwwwwwwwwwwwwwwww = "点击收起";
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet);
    }

    @SuppressLint({"WrongConstant", "ResourceType"})
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ExpandableTextView);
        this.Wwwwwwwwwwwwwwwwwwwwwwwww = obtainStyledAttributes.getInt(4, 8);
        this.Wwwwwwwwwwwwwwwwwwwww = obtainStyledAttributes.getInt(1, 300);
        this.Wwwwwwwwwwwwwwwwwwww = obtainStyledAttributes.getFloat(0, 0.7f);
        obtainStyledAttributes.recycle();
        setOrientation(1);
        setVisibility(8);
    }

    @Nullable
    public CharSequence getText() {
        TextView textView = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        return textView == null ? "" : textView.getText();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getVisibility();
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getLineCount() <= this.Wwwwwwwwwwwwwwwwwwwwwwwww) {
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getVisibility();
        boolean z = !this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = z;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setText(z ? this.Wwwwwwwwwwwwwwwwwwwwwww : this.Wwwwwwwwwwwwwwwwwwwwww);
        this.Wwwwwwwwwwwwwwwwwww = true;
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww ? new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, getHeight(), this.Wwwwwwwwwwwwwwwwwwwwwwwwwww) : new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, getHeight(), (getHeight() + this.Wwwwwwwwwwwwwwwwwwwwwwwwww) - this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getHeight());
        wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setFillAfter(true);
        wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setAnimationListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww());
        clearAnimation();
        startAnimation(wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        TextView textView = (TextView) findViewById(R.id.expandable_text);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = textView;
        textView.setOnClickListener(this);
        TextView textView2 = (TextView) findViewById(R.id.expand_collapse);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = textView2;
        textView2.setText(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww ? this.Wwwwwwwwwwwwwwwwwwwwwww : this.Wwwwwwwwwwwwwwwwwwwwww);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setOnClickListener(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.Wwwwwwwwwwwwwwwwwww;
    }

    @SuppressLint("WrongConstant")
    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        getVisibility();
        if (!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww || getVisibility() == 8) {
            super.onMeasure(i, i2);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = false;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setVisibility(8);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setMaxLines(Integer.MAX_VALUE);
        super.onMeasure(i, i2);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getLineCount();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getLineCount();
        int i3 = this.Wwwwwwwwwwwwwwwwwwwwwwwww;
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getLineCount() <= this.Wwwwwwwwwwwwwwwwwwwwwwwww) {
            return;
        }
        TextView textView = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww = textView.getCompoundPaddingBottom() + textView.getCompoundPaddingTop() + textView.getLayout().getLineTop(textView.getLineCount());
        boolean z = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
        int i4 = this.Wwwwwwwwwwwwwwwwwwwwwwwww;
        if (z) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setMaxLines(i4);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setVisibility(0);
        super.onMeasure(i, i2);
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.post(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww());
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww = getMeasuredHeight();
        }
    }

    public void setOnExpandStateChangeListener(@Nullable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
        this.Wwwwwwwwwwwwwwwwww = wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("ExpandableTextView only supports Vertical Orientation.");
        }
        super.setOrientation(i);
    }

    @SuppressLint("WrongConstant")
    public void setText(@Nullable CharSequence charSequence) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = true;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setText(charSequence);
        setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }
}
