package me.tvspark.utils.wrapper;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import androidx.annotation.Nullable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.LinearLayout;
import android.widget.TextView;
import me.tvspark.R;

/* loaded from: classes.dex */
public class ExpandableTextView extends LinearLayout implements View.OnClickListener {
    private static final String TAG = "ExpandableTextView";
    private OnExpandStateChangeListener LA;
    private SparseBooleanArray LB;
    protected TextView Lo;
    protected TextView Lp;
    private boolean Lq;
    private boolean Lr;
    private int Ls;
    private int Lt;
    private int Lu;
    private int Lv;
    private String Lw;
    private String Lx;
    private int Ly;
    private float Lz;
    private boolean mAnimating;
    private int mPosition;

    /* loaded from: classes.dex */
    public interface OnExpandStateChangeListener {
    }

    public ExpandableTextView(Context context) {
        this(context, null);
    }

    public ExpandableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Lr = true;
        this.Lw = "点击展开";
        this.Lx = "点击收起";
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet);
    }

    @TargetApi(11)
    public ExpandableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Lr = true;
        this.Lw = "点击展开";
        this.Lx = "点击收起";
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet);
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("ExpandableTextView only supports Vertical Orientation.");
        }
        super.setOrientation(i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ExpandCollapseAnimation expandCollapseAnimation;
        new StringBuilder("onClick() .... ").append(this.Lp.getVisibility() != 0);
        if (this.Lo.getLineCount() <= this.Lu) {
            return;
        }
        new StringBuilder("onClick() .... ").append(this.Lp.getVisibility() != 0);
        this.Lr = !this.Lr;
        this.Lp.setText(this.Lr ? this.Lw : this.Lx);
        if (this.LB != null) {
            this.LB.put(this.mPosition, this.Lr);
        }
        this.mAnimating = true;
        if (this.Lr) {
            expandCollapseAnimation = new ExpandCollapseAnimation(this, getHeight(), this.Ls);
        } else {
            expandCollapseAnimation = new ExpandCollapseAnimation(this, getHeight(), (getHeight() + this.Lt) - this.Lo.getHeight());
        }
        expandCollapseAnimation.setFillAfter(true);
        expandCollapseAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: me.tvspark.utils.wrapper.ExpandableTextView.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                ExpandableTextView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableTextView.this.Lo, ExpandableTextView.this.Lz);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                ExpandableTextView.this.clearAnimation();
                ExpandableTextView.this.mAnimating = false;
                if (ExpandableTextView.this.LA != null) {
                    OnExpandStateChangeListener unused = ExpandableTextView.this.LA;
                    boolean unused2 = ExpandableTextView.this.Lr;
                }
            }
        });
        clearAnimation();
        startAnimation(expandCollapseAnimation);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.mAnimating;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.Lo = (TextView) findViewById(R.id.expandable_text);
        this.Lo.setOnClickListener(this);
        this.Lp = (TextView) findViewById(R.id.expand_collapse);
        this.Lp.setText(this.Lr ? this.Lw : this.Lx);
        this.Lp.setOnClickListener(this);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        StringBuilder sb = new StringBuilder("onMeasure() .... ");
        sb.append(this.Lq);
        sb.append(" , ");
        sb.append(getVisibility() == 8);
        if (!this.Lq || getVisibility() == 8) {
            super.onMeasure(i, i2);
            return;
        }
        this.Lq = false;
        this.Lp.setVisibility(View.GONE);
        this.Lo.setMaxLines(Integer.MAX_VALUE);
        super.onMeasure(i, i2);
        StringBuilder sb2 = new StringBuilder("onMeasure() .... mTv.getLineCount() : ");
        sb2.append(this.Lo.getLineCount());
        sb2.append(" , ");
        sb2.append(this.Lu);
        new StringBuilder("onMeasure() .... (mTv.getLineCount() <= mMaxCollapsedLines) : ").append(this.Lo.getLineCount() <= this.Lu);
        if (this.Lo.getLineCount() <= this.Lu) {
            return;
        }
        TextView textView = this.Lo;
        this.Lt = textView.getLayout().getLineTop(textView.getLineCount()) + textView.getCompoundPaddingTop() + textView.getCompoundPaddingBottom();
        new StringBuilder("onMeasure() .... mTextHeightWithMaxLines : ").append(this.Lt);
        StringBuilder sb3 = new StringBuilder("onMeasure() .... mCollapsed : ");
        sb3.append(this.Lr);
        sb3.append(" , ");
        sb3.append(this.Lu);
        if (this.Lr) {
            this.Lo.setMaxLines(this.Lu);
        }
        this.Lp.setVisibility(View.VISIBLE);
        super.onMeasure(i, i2);
        if (this.Lr) {
            this.Lo.post(new Runnable() { // from class: me.tvspark.utils.wrapper.ExpandableTextView.2
                @Override // java.lang.Runnable
                public void run() {
                    ExpandableTextView.this.Lv = ExpandableTextView.this.getHeight() - ExpandableTextView.this.Lo.getHeight();
                    String unused = ExpandableTextView.TAG;
                    new StringBuilder("onMeasure() .... mMarginBetweenTxtAndBottom : ").append(ExpandableTextView.this.Lv);
                }
            });
            this.Ls = getMeasuredHeight();
        }
        new StringBuilder("onMeasure() .... mCollapsedHeight : ").append(this.Ls);
    }

    public void setOnExpandStateChangeListener(@Nullable OnExpandStateChangeListener onExpandStateChangeListener) {
        this.LA = onExpandStateChangeListener;
    }

    public void setText(@Nullable CharSequence charSequence) {
        this.Lq = true;
        this.Lo.setText(charSequence);
        setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Nullable
    public CharSequence getText() {
        return this.Lo == null ? "" : this.Lo.getText();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, me.tvspark.R.styleable.ExpandableTextView);
        this.Lu = obtainStyledAttributes.getInt(4, 8);
        this.Ly = obtainStyledAttributes.getInt(1, 300);
        this.Lz = obtainStyledAttributes.getFloat(0, 0.7f);
        obtainStyledAttributes.recycle();
        setOrientation(1);
        setVisibility(View.GONE);
    }

    /* loaded from: classes.dex */
    class ExpandCollapseAnimation extends Animation {
        private final int LD;
        private final int LF;
        private final View mTargetView;

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }

        public ExpandCollapseAnimation(View view, int i, int i2) {
            this.mTargetView = view;
            this.LD = i;
            this.LF = i2;
            setDuration(ExpandableTextView.this.Ly);
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f, Transformation transformation) {
            int i = (int) (((this.LF - this.LD) * f) + this.LD);
            ExpandableTextView.this.Lo.setMaxHeight(i - ExpandableTextView.this.Lv);
            if (Float.compare(ExpandableTextView.this.Lz, 1.0f) != 0) {
                ExpandableTextView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableTextView.this.Lo, ExpandableTextView.this.Lz + (f * (1.0f - ExpandableTextView.this.Lz)));
            }
            this.mTargetView.getLayoutParams().height = i;
            this.mTargetView.requestLayout();
        }

        @Override // android.view.animation.Animation
        public void initialize(int i, int i2, int i3, int i4) {
            super.initialize(i, i2, i3, i4);
        }
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view, float f) {
        if (Build.VERSION.SDK_INT >= 11) {
            view.setAlpha(f);
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f);
        alphaAnimation.setDuration(0L);
        alphaAnimation.setFillAfter(true);
        view.startAnimation(alphaAnimation);
    }
}
