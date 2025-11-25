package me.tvspark.utils.wrapper.selectionLayout;

import android.content.Context;
import androidx.core.content.ContextCompat;
import android.support.v7.widget.ListPopupWindow;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.utils.ViewUtil;
import me.tvspark.R;

/* loaded from: classes.dex */
public class SelectionLayout extends LinearLayout {
    private LinearLayout Oe;
    private int Of;
    private OnSelectListener Og;
    private boolean Oh;
    private Context mContext;

    /* loaded from: classes.dex */
    public interface OnSelectListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, TextView textView);
    }

    public SelectionLayout(Context context) {
        this(context, null);
    }

    public SelectionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SelectionLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Oe = this;
        this.mContext = context;
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, boolean z, int i2, int i3, int i4, List<String>... listArr) {
        this.Oh = z;
        this.Of = i4;
        for (int i5 = 0; i5 <= 0; i5++) {
            List<String> list = listArr[0];
            ChildView childView = new ChildView(this, this.mContext, i);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
            layoutParams.weight = 1.0f;
            childView.setLayoutParams(layoutParams);
            childView.setGravity(17);
            ChildView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(childView, z, list, i3);
            childView.setTag(0);
            float f = i2;
            if (childView.tvTitle != null) {
                childView.tvTitle.setTextSize(1, f);
            }
            addView(childView);
        }
    }

    /* loaded from: classes.dex */
    class ChildView extends LinearLayout implements View.OnClickListener, AdapterView.OnItemClickListener {
        private LinearLayout Oi;
        private LinearLayout Oj;
        private ImageView Ok;
        private List<String> Ol;
        private SelAdapter Om;
        Animation On;
        Animation Oo;
        LinearInterpolator Op;
        LinearInterpolator Oq;
        private Context context;
        private boolean isOpen;
        private ListPopupWindow mListPopupWindow;
        TextView tvTitle;

        public ChildView(SelectionLayout selectionLayout, Context context, int i) {
            this(selectionLayout, context, i, (byte) 0);
        }

        private ChildView(SelectionLayout selectionLayout, Context context, int i, byte b) {
            this(context, i, (char) 0);
        }

        private ChildView(Context context, int i, char c) {
            super(context, null, 0);
            this.isOpen = false;
            this.Ol = new ArrayList();
            this.On = AnimationUtils.loadAnimation(SelectionLayout.this.mContext, R.anim.roate_0_180);
            this.Oo = AnimationUtils.loadAnimation(SelectionLayout.this.mContext, R.anim.roate_180_360);
            this.Op = new LinearInterpolator();
            this.Oq = new LinearInterpolator();
            this.Oi = (LinearLayout) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(i, this);
            this.context = context;
            this.Ok = (ImageView) findViewById(R.id.ivSelArrow);
            this.Ok.setScaleType(ImageView.ScaleType.MATRIX);
            this.tvTitle = (TextView) findViewById(R.id.tvSelTitle);
            this.Oj = (LinearLayout) findViewById(R.id.layout);
            this.Oj.setOnClickListener(this);
            this.On.setInterpolator(this.Op);
            this.On.setFillAfter(true);
            this.Oo.setInterpolator(this.Oq);
            this.Oo.setFillAfter(true);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.isOpen) {
                this.Ok.startAnimation(this.Oo);
                if (this.mListPopupWindow != null && this.mListPopupWindow.isShowing()) {
                    this.mListPopupWindow.dismiss();
                }
                this.isOpen = false;
                return;
            }
            this.Ok.startAnimation(this.On);
            if (this.mListPopupWindow == null) {
                this.mListPopupWindow = new ListPopupWindow(SelectionLayout.this.mContext);
                this.Om = new SelAdapter(SelectionLayout.this.mContext, this.Ol);
                this.mListPopupWindow.setAdapter(this.Om);
                this.mListPopupWindow.setWidth(-2);
                this.mListPopupWindow.setHeight(-2);
                this.mListPopupWindow.setAnchorView(this.Oi);
                if (SelectionLayout.this.Of != 0) {
                    this.mListPopupWindow.setHorizontalOffset(ViewUtil.dpToPx(SelectionLayout.this.Of));
                }
                this.mListPopupWindow.setBackgroundDrawable(ContextCompat.getDrawable(SelectionLayout.this.mContext, R.drawable.shape_drop_down));
                this.mListPopupWindow.setOnItemClickListener(this);
                this.mListPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: me.tvspark.utils.wrapper.selectionLayout.SelectionLayout.ChildView.1
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public void onDismiss() {
                        ChildView.this.Ok.startAnimation(ChildView.this.Oo);
                        ChildView.this.isOpen = false;
                    }
                });
                this.mListPopupWindow.setModal(true);
            }
            this.mListPopupWindow.show();
            this.isOpen = true;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            SelAdapter selAdapter = this.Om;
            selAdapter.Oa = i;
            selAdapter.notifyDataSetChanged();
            if (SelectionLayout.this.Oh) {
                TextView textView = this.tvTitle;
                textView.setText(this.Ol.get(i) + "更新");
            } else {
                this.tvTitle.setText(this.Ol.get(i));
            }
            if (SelectionLayout.this.Og != null) {
                OnSelectListener onSelectListener = SelectionLayout.this.Og;
                ((Integer) getTag()).intValue();
                this.Ol.get(i);
                onSelectListener.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i, this.tvTitle);
            }
            this.mListPopupWindow.dismiss();
        }

        static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChildView childView, boolean z, List list, int i) {
            if (list == null || list.isEmpty()) {
                return;
            }
            childView.Ol.addAll(list);
            if (z) {
                TextView textView = childView.tvTitle;
                textView.setText(((String) list.get(i)) + "更新");
                return;
            }
            childView.tvTitle.setText((CharSequence) list.get(i));
            childView.tvTitle.setPadding(SelectionLayout.Il(childView.context), 0, 0, 0);
        }
    }

    public void setOnSelectListener(OnSelectListener onSelectListener) {
        this.Og = onSelectListener;
    }

    public static int Il(Context context) {
        return (int) ((context.getResources().getDisplayMetrics().density * 10.0f) + 0.5f);
    }
}
