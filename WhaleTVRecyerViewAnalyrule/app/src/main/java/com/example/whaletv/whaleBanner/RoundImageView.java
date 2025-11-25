package com.example.whaletv.whaleBanner;


import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: classes3.dex */
public class RoundImageView extends AppCompatImageView {
    public final Paint Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public final Paint Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public final RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

    public RoundImageView(Context context) {
        super(context);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new RectF();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = 6.0f;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = new Paint();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = new Paint();
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new RectF();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = 6.0f;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = new Paint();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = new Paint();
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.setAntiAlias(true);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww.setAntiAlias(true);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww.setColor(-1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww *= getResources().getDisplayMetrics().density;
    }

    @SuppressLint("WrongConstant")
    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww, 31);
        RectF rectF = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        float f = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        canvas.drawRoundRect(rectF, f, f, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww);
        canvas.saveLayer(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww, 31);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    public void setRectAdius(float f) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = f;
        invalidate();
    }
}

