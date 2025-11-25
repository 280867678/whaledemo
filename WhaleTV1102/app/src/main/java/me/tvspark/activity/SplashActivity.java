package me.tvspark.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.Manifest;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.alibaba.fastjson.JSON;
import com.bumptech.glide.Glide;
import com.jaeger.library.StatusBarUtil;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import butterknife.BindView;
import butterknife.ButterKnife;
import me.tvspark.CApplication;
import me.tvspark.R;
import me.tvspark.data.bean.VersionParcel;
import me.tvspark.encrypt.Jiemi;
import me.tvspark.utils.CountDownTimerUtil;
import permissions.dispatcher.NeedsPermission;
import permissions.dispatcher.RuntimePermissions;

// 必须的注解，它用来注册一个Activity或Fragment使他们可以处理权限
@RuntimePermissions
public class SplashActivity extends AppCompatActivity {
    public boolean OH = false;
    @BindView(R.id.splash_container1)
    public RelativeLayout container1;
    @BindView(R.id.iv_splash)
    public ImageView ivSplash;
    @BindView(R.id.tv_skip_view)
    public TextView tvSkipView;
    @BindView(R.id.tv_version)
    public TextView tvVersion;
    private CountDownTimerUtil NP = new CountDownTimerUtil(6000) {
        /* class me.tvspark.view.activity.DataActivity.AnonymousClass5 */

        @Override // me.tvspark.utils.CountDownTimerUtil
        public final void onFinish() {
            cancel();
            next();
        }

        @Override // me.tvspark.utils.CountDownTimerUtil
        public final void onTick(long j) {
            if (!isFinishing()) {
                long j2 = j / 1000;
                StringBuilder sb = new StringBuilder("SplashADTick ");
                sb.append(j);
                sb.append("ms");
                tvSkipView.setText(String.format("点击跳过 %d", Long.valueOf(j2)));
                if (j2 == 1) {
                    cancel();
                    next();
                    return;
                }
                return;
            }
            cancel();
            NP = null;
        }
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        //        设置状态栏全透明
        StatusBarUtil.setTransparent(SplashActivity.this);
        ButterKnife.bind(this);
        ImageView imageView = new ImageView(SplashActivity.this);
//        https://img.zmtc.com/2019/0726/20190726090744436.jpg
//        https://img.zmtc.com/2019/0726/20190726090746137.jpg

        Glide.with(imageView.getContext()).load("https://img.zmtc.com/2019/0726/20190726090747211.jpg").into(imageView);
        this.container1.addView(imageView);
        eG();
        OkGo.<String>get(CApplication.CHECK_VERSION_URL).execute(new StringCallback() {
            @Override
            public void onSuccess(Response<String> response) {
                final String str = response.body();
                String data = Jiemi.str2Decrypt(str);
                final VersionParcel versionParcel = (VersionParcel) JSON.parseObject(data, VersionParcel.class);
                if (versionParcel != null) {
                    CApplication.versionParcel = versionParcel;
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        /* class me.tvspark.presenter.ConfPresenterImpl.AnonymousClass1.AnonymousClass1 */

                        public void run() {
//                            TextView t = new TextView(SplashActivity.this);
//                            t.setText(data);
//                            container1.addView(t);

                        }
                    });
                }
            }
        });

    }

    @Override // android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback, android.support.v4.app.FragmentActivity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
//        DataActivityPermissionsDispatcher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, i, iArr);
        SplashActivityPermissionsDispatcher.onRequestPermissionsResult(this, i, iArr);
//        showDialog();

    }

    @NeedsPermission({Manifest.permission.READ_EXTERNAL_STORAGE,Manifest.permission.WRITE_EXTERNAL_STORAGE})
    public final void eG() {

        this.ivSplash.setVisibility(View.VISIBLE);
        this.tvSkipView.setVisibility(View.VISIBLE);
        this.ivSplash.setOnClickListener(new View.OnClickListener() {
            /* class me.tvspark.view.activity.DataActivity.AnonymousClass1 */

            public void onClick(View view) {
                startActivity(new Intent(SplashActivity.this, HomeActivity.class));
//                ActivityJump.Wwwwwwwwwwwwwwwwwwww(Fe, SPUtils.Illllllllllllllllllllllll(SPUtils.DataKey.JQ));
            }
        });
//        ImageLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, SPUtils.Illllllllllllllllllllllll(SPUtils.DataKey.JP), this.ivSplash, "none");
        if (this.NP != null) {
            this.NP.cancel();
            this.NP.dV();
        }
        this.tvSkipView.setOnClickListener(new View.OnClickListener() {
            /* class me.tvspark.view.activity.DataActivity.AnonymousClass2 */

            public void onClick(View view) {
                next();
            }
        });
    }
    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity
    public void onResume() {
        super.onResume();
        if (this.OH) {
            next();
        }
        this.OH = true;
    }

    public void next() {
        if (this.OH) {
            if (this.NP != null) {
                this.NP.cancel();
                this.NP = null;
            }
//            if (AppUtils.O00(this.Fe)) {
////                System.exit(0);
//                Toast.makeText(SplashActivity.this,"SplashActivity 123 AppUtils.O00(this.Fe",Toast.LENGTH_LONG).show();
//            } else  {
            startActivity(new Intent(SplashActivity.this, HomeActivity.class));
            finish();
//            }
        } else {
            this.OH = true;
        }
    }
}