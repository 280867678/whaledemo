package me.tvspark.utils.wrapper;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class RoundImageView extends AppCompatImageView {
    private final RectF LR;
    private float LS;
    private final Paint LU;
    private final Paint LV;

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.LR = new RectF();
        this.LS = 6.0f;
        this.LU = new Paint();
        this.LV = new Paint();
        init();
    }

    public RoundImageView(Context context) {
        super(context);
        this.LR = new RectF();
        this.LS = 6.0f;
        this.LU = new Paint();
        this.LV = new Paint();
        init();
    }

    private void init() {
        this.LU.setAntiAlias(true);
        this.LU.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.LV.setAntiAlias(true);
        this.LV.setColor(-1);
        this.LS *= getResources().getDisplayMetrics().density;
    }

    public void setRectAdius(float f) {
        this.LS = f;
        invalidate();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.LR.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.LR, this.LV, 31);
        canvas.drawRoundRect(this.LR, this.LS, this.LS, this.LV);
        canvas.saveLayer(this.LR, this.LU, 31);
        super.draw(canvas);
        canvas.restore();
    }
}
