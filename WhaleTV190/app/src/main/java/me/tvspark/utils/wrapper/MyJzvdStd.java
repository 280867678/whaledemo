package me.tvspark.utils.wrapper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.provider.Settings;
import androidx.core.content.ContextCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import cn.jzvd.JZDataSource;
import cn.jzvd.JZMediaManager;
import cn.jzvd.JZUtils;
import cn.jzvd.JzvdStd;
import me.tvspark.utils.NetworkUtil;
import me.tvspark.R;

/* loaded from: classes.dex */
public class MyJzvdStd extends JzvdStd {
    private TextView LG;
    private TextView LH;
    private TextView LI;
    private int LJ;
    private ImageView LK;
    private CallBack LL;
    private BroadcastReceiver LM;
    private Context context;

    /* loaded from: classes.dex */
    public interface CallBack {
        void Illlllllllllll();

        void Kkkkkkkkkkkkkkkkkkkk();

        void Kkkkkkkkkkkkkkkkkkkkkk();

        void Kkkkkkkkkkkkkkkkkkkkkkkkk();

        void en();
    }

    private static float Kkkkkkkkkkk(int i) {
        if (i == 0) {
            return 0.8f;
        }
        if (i == 1) {
            return 1.0f;
        }
        if (i == 2) {
            return 1.25f;
        }
        if (i == 3) {
            return 1.5f;
        }
        return i == 4 ? 2.0f : 0.0f;
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public int getLayoutId() {
        return R.layout.layout_my_jzvd_std;
    }

    public MyJzvdStd(Context context) {
        super(context);
        this.LJ = 1;
        this.LM = new BroadcastReceiver() { // from class: me.tvspark.utils.wrapper.MyJzvdStd.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                MyJzvdStd.this.em();
            }
        };
        this.context = context;
    }

    public MyJzvdStd(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.LJ = 1;
        this.LM = new BroadcastReceiver() { // from class: me.tvspark.utils.wrapper.MyJzvdStd.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                MyJzvdStd.this.em();
            }
        };
        this.context = context;
    }

    public void setCallBack(CallBack callBack) {
        this.LL = callBack;
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public final void init(Context context) {
        super.init(context);
        this.LG = (TextView) findViewById(R.id.tv_speed);
        this.LG.setOnClickListener(this);
        this.Sssssssssss.setVisibility(View.GONE);
        this.LH = (TextView) findViewById(R.id.battery_txt);
        this.LK = (ImageView) findViewById(R.id.net_img);
        this.LK.setVisibility(View.GONE);
        this.LI = (TextView) findViewById(R.id.tv_error_change_play);
        this.LI.setOnClickListener(this);
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == R.id.fullscreen) {
            if (this.IIllllllll == 2) {
                this.Sssssssssss.setVisibility(View.GONE);
            } else {
                this.Sssssssssss.setVisibility(View.VISIBLE);
            }
        } else if (id == R.id.tv_error_change_play) {
            if (this.LL != null) {
                this.LL.en();
            }
        } else if (id != R.id.tv_speed) {
        } else {
            try {
                if (this.LJ == 4) {
                    this.LJ = 0;
                } else {
                    this.LJ++;
                }
                JZMediaManager.setSpeed(Kkkkkkkkkkk(this.LJ));
                this.LG.setText("x" + Kkkkkkkkkkk(this.LJ) + "倍速");
                this.Illlllllllllllllllllllllll.Illllllllllllllllllllllllll[0] = Integer.valueOf(this.LJ);
            } catch (Throwable unused) {
                Toast.makeText(this.context, "倍速播放错误", 0).show();
            }
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.IIllllllll == 2) {
            this.Sssssssssss.setVisibility(View.VISIBLE);
        } else {
            this.Sssssssssss.setVisibility(View.GONE);
        }
    }

    @Override // cn.jzvd.JzvdStd
    public final void Illllllllllllllllllllll() {
        super.Illllllllllllllllllllll();
        TextView textView = this.LH;
        textView.setText(Llllll + "%");
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int streamMaxVolume;
        int id = view.getId();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (id != R.id.surface_container) {
            if (id == R.id.bottom_seek_progress) {
                switch (motionEvent.getAction()) {
                    case 0:
                        Illllllllll();
                        break;
                    case 1:
                        Illlllllllll();
                        break;
                }
            }
        } else {
            switch (motionEvent.getAction()) {
                case 0:
                    StringBuilder sb = new StringBuilder("onTouch surfaceContainer actionDown [");
                    sb.append(hashCode());
                    sb.append("] ");
                    this.O00 = true;
                    this.O0 = x;
                    this.OO000000000 = y;
                    this.OO00000000 = false;
                    this.OO0000000 = false;
                    this.OO000000 = false;
                    break;
                case 1:
                    StringBuilder sb2 = new StringBuilder("onTouch surfaceContainer actionUp [");
                    sb2.append(hashCode());
                    sb2.append("] ");
                    this.O00 = false;
                    Kkkkk();
                    Kkkk();
                    Kkk();
                    if (this.OO0000000) {
                        onEvent(12);
                        JZMediaManager.seekTo(this.OO00);
                        long duration = getDuration();
                        long j = this.OO00 * 100;
                        if (duration == 0) {
                            duration = 1;
                        }
                        int i = (int) (j / duration);
                        this.IIlllll.setProgress(i);
                        this.QQOO.setProgress(i);
                    }
                    if (this.OO00000000) {
                        onEvent(11);
                    }
                    Kkkkkkkkkkkkk();
                    if (!this.OO0000000 && !this.OO00000000) {
                        onEvent(102);
                        Illllllllllllllllllllllll();
                    }
                    Illlllllllll();
                    break;
                case 2:
                    StringBuilder sb3 = new StringBuilder("onTouch surfaceContainer actionMove [");
                    sb3.append(hashCode());
                    sb3.append("] ");
                    float f = x - this.O0;
                    float f2 = y - this.OO000000000;
                    float abs = Math.abs(f);
                    float abs2 = Math.abs(f2);
                    if (this.IIllllllll == 2 && !this.OO0000000 && !this.OO00000000 && !this.OO000000 && (abs > 80.0f || abs2 > 80.0f)) {
                        Kkkkkkkkkkkk();
                        if (abs >= 80.0f) {
                            if (this.currentState != 7) {
                                this.OO0000000 = true;
                                this.OO00000 = getCurrentPositionWhenPlaying();
                            }
                        } else if (this.O0 < this.O00000 * 0.5f) {
                            this.OO000000 = true;
                            WindowManager.LayoutParams attributes = JZUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getContext()).getAttributes();
                            if (attributes.screenBrightness < 0.0f) {
                                try {
                                    this.OO000 = Settings.System.getInt(getContext().getContentResolver(), "screen_brightness");
                                    new StringBuilder("current system brightness: ").append(this.OO000);
                                } catch (Settings.SettingNotFoundException e) {
                                    e.printStackTrace();
                                }
                            } else {
                                this.OO000 = attributes.screenBrightness * 255.0f;
                                new StringBuilder("current activity brightness: ").append(this.OO000);
                            }
                        } else {
                            this.OO00000000 = true;
                            this.OO0000 = this.mAudioManager.getStreamVolume(3);
                        }
                    }
                    if (this.OO0000000) {
                        long duration2 = getDuration();
                        this.OO00 = (int) (((float) this.OO00000) + ((((float) duration2) * f) / (this.O00000 * 20)));
                        if (this.OO00 > duration2) {
                            this.OO00 = duration2;
                        }
                        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, JZUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.OO00), this.OO00, JZUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(duration2), duration2);
                    }
                    if (this.OO00000000) {
                        f2 = -f2;
                        this.mAudioManager.setStreamVolume(3, this.OO0000 + ((int) (((this.mAudioManager.getStreamMaxVolume(3) * f2) * 3.0f) / this.O0000)), 0);
                        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-f2, (int) (((this.OO0000 * 100) / streamMaxVolume) + (((f2 * 3.0f) * 100.0f) / this.O0000)));
                    }
                    if (this.OO000000) {
                        float f3 = -f2;
                        WindowManager.LayoutParams attributes2 = JZUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getContext()).getAttributes();
                        float f4 = (int) (((f3 * 255.0f) * 3.0f) / this.O0000);
                        if ((this.OO000 + f4) / 255.0f >= 1.0f) {
                            attributes2.screenBrightness = 1.0f;
                        } else if ((this.OO000 + f4) / 255.0f <= 0.0f) {
                            attributes2.screenBrightness = 0.01f;
                        } else {
                            attributes2.screenBrightness = (this.OO000 + f4) / 255.0f;
                        }
                        JZUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getContext()).setAttributes(attributes2);
                        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww((int) (((this.OO000 * 100.0f) / 255.0f) + (((f3 * 3.0f) * 100.0f) / this.O0000)));
                        break;
                    }
                    break;
            }
        }
        return false;
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JZDataSource jZDataSource, int i) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jZDataSource, i);
        if (this.IIllllllll == 2) {
            this.LG.setVisibility(View.VISIBLE);
        } else {
            this.LG.setVisibility(View.GONE);
        }
        if (jZDataSource.Illllllllllllllllllllllllll == null) {
            jZDataSource.Illllllllllllllllllllllllll = new Object[]{Integer.valueOf(this.LJ)};
        } else {
            this.LJ = ((Integer) jZDataSource.Illllllllllllllllllllllllll[0]).intValue();
        }
        TextView textView = this.LG;
        textView.setText("x" + Kkkkkkkkkkk(this.LJ) + "倍速");
    }

    public final void em() {
        if (NetworkUtil.OO00000000(this.context) == 0) {
            this.LK.setBackgroundResource(R.mipmap.ic_net_none);
        } else if (NetworkUtil.OO0000000(this.context).equals("WIFI")) {
            this.LK.setBackgroundResource(R.mipmap.ic_net_wifi);
        } else if (NetworkUtil.OO0000000(this.context).equals("4G")) {
            this.LK.setBackgroundResource(R.mipmap.ic_net_4g);
        } else {
            this.LK.setBackgroundResource(R.mipmap.ic_net_3g);
        }
    }

    @Override // cn.jzvd.Jzvd
    public final void Wwww() {
        if (this.IIllllllll == 2) {
            StringBuilder sb = new StringBuilder("startVideo [");
            sb.append(hashCode());
            sb.append("] ");
            try {
                Kkkkkkkkkkkkkkkkk();
                Kkkkkkkkkkkkkkkk();
                ((AudioManager) getContext().getSystemService("audio")).requestAudioFocus(Ill, 3, 2);
                JZUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getContext()).getWindow().addFlags(128);
                JZMediaManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Illlllllllllllllllllllllll);
                JZMediaManager.Wwwwwwwwwwwwwwww().Illllllllllllllllllll = this.Illllllllllllllllllll;
                Kkkkkkkkkkkkkkkkkkkkkkkkk();
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        super.Wwww();
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public final void Kkkkkkkkkkkkkkkkkkk() {
        if (this.IIllllllll == 2) {
            Kkkkkkkkkkkkkkkkkkkk();
        } else {
            super.Kkkkkkkkkkkkkkkkkkk();
        }
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int i) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, i);
        this.Ooo.setProgressDrawable(ContextCompat.getDrawable(this.context, R.drawable.myjz_dialog_progress));
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i);
        this.Lllllllll.setProgressDrawable(ContextCompat.getDrawable(this.context, R.drawable.myjz_dialog_progress));
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, String str, long j, String str2, long j2) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, str, j, str2, j2);
        this.Oooooooo.setProgressDrawable(ContextCompat.getDrawable(this.context, R.drawable.myjz_dialog_progress));
        this.Ooooooo.setTextColor(ContextCompat.getColor(this.context, R.color.colorPrimary));
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public final void Kkkkkkkkkkkkkkkkkkkkkkkkkk() {
        super.Kkkkkkkkkkkkkkkkkkkkkkkkkk();
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public final void Kkkkkkkkkkkkkkkkkkkkkkkkk() {
        super.Kkkkkkkkkkkkkkkkkkkkkkkkk();
        if (this.LL != null) {
            this.LL.Kkkkkkkkkkkkkkkkkkkkkkkkk();
        }
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public final void Kkkkkkkkkkkkkkkkkkkkkkk() {
        super.Kkkkkkkkkkkkkkkkkkkkkkk();
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public final void Kkkkkkkkkkkkkkkkkkkkkk() {
        super.Kkkkkkkkkkkkkkkkkkkkkk();
        if (this.LL != null) {
            this.LL.Kkkkkkkkkkkkkkkkkkkkkk();
        }
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public final void Kkkkkkkkkkkkkkkkkkkkk() {
        super.Kkkkkkkkkkkkkkkkkkkkk();
    }

    @Override // cn.jzvd.JzvdStd, cn.jzvd.Jzvd
    public final void Kkkkkkkkkkkkkkkkkkkk() {
        super.Kkkkkkkkkkkkkkkkkkkk();
        if (this.LL != null) {
            this.LL.Kkkkkkkkkkkkkkkkkkkk();
        }
    }

    @Override // cn.jzvd.JzvdStd
    public final void Illllllllllllllllllll() {
        super.Illllllllllllllllllll();
    }

    @Override // cn.jzvd.JzvdStd
    public final void Illlllllllllllllllll() {
        super.Illlllllllllllllllll();
    }

    @Override // cn.jzvd.JzvdStd
    public final void Illllllllllllllllll() {
        super.Illllllllllllllllll();
    }

    @Override // cn.jzvd.JzvdStd
    public final void Illlllllllllllllll() {
        super.Illlllllllllllllll();
    }

    @Override // cn.jzvd.JzvdStd
    public final void Illllllllllllllll() {
        super.Illllllllllllllll();
    }

    @Override // cn.jzvd.JzvdStd
    public final void Illlllllllllllll() {
        super.Illlllllllllllll();
    }

    @Override // cn.jzvd.JzvdStd
    public final void Illllllllllllll() {
        super.Illllllllllllll();
    }

    @Override // cn.jzvd.JzvdStd
    public final void Illlllllllllll() {
        super.Illlllllllllll();
        if (this.LL != null) {
            this.LL.Illlllllllllll();
        }
    }

    @Override // cn.jzvd.Jzvd
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, int i2) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i, i2);
    }

    @Override // cn.jzvd.Jzvd
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, int i2) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i, i2);
    }

    @Override // cn.jzvd.Jzvd
    public final void Kkkkkkkkkk() {
        super.Kkkkkkkkkk();
    }

    @Override // cn.jzvd.Jzvd
    public final void Kkkkkkkkk() {
        super.Kkkkkkkkk();
    }
}
