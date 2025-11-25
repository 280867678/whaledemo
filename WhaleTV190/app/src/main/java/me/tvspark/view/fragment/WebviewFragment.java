package me.tvspark.view.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import butterknife.BindView;
import butterknife.OnClick;
import com.tencent.smtt.sdk.WebView;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.common.view.BaseWebFragment;
import me.tvspark.R;

/* loaded from: classes.dex */
public class WebviewFragment extends BaseWebFragment {
    private boolean QA = true;
    private String QB;
    @BindView(R.id.iv_back)
    ImageView ivBack;
    @BindView(R.id.iv_forward)
    ImageView ivForward;
    @BindView(R.id.pbar)
    ProgressBar pBar;
    @BindView(R.id.webView)
    public WebView webView;

    @Override // me.tvspark.common.view.BaseFragment
    public final int cO() {
        return R.layout.fragment_webview;
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final IPresenter cQ() {
        return null;
    }

    public static WebviewFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, boolean z) {
        WebviewFragment webviewFragment = new WebviewFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_string", str);
        bundle.putBoolean("key_boolean", z);
        webviewFragment.setArguments(bundle);
        return webviewFragment;
    }

    @Override // me.tvspark.common.view.BaseWebFragment
    public final boolean cX() {
        return this.QA;
    }

    @Override // me.tvspark.common.view.BaseWebFragment, me.tvspark.common.view.BaseFragment
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.QB = getArguments().getString("key_string");
        this.QA = getArguments().getBoolean("key_boolean");
        loadUrl(this.QB);
    }

    @Override // me.tvspark.common.view.BaseWebFragment
    public final WebView cS() {
        return this.webView;
    }

    @Override // me.tvspark.common.view.BaseWebFragment
    public final void Kkkkkkkkkkkkkk(int i) {
        if (i == 100) {
            this.pBar.setVisibility(4);
            return;
        }
        this.pBar.setVisibility(View.VISIBLE);
        this.pBar.setProgress(i);
    }

    @Override // me.tvspark.common.view.BaseWebFragment
    public final void Wwww(String str) {
        eL();
        this.QB = str;
    }

    @Override // me.tvspark.common.view.BaseWebFragment
    public final void Www(String str) {
        eL();
        this.QB = str;
    }

    @OnClick({R.id.iv_back, R.id.iv_forward, R.id.iv_refresh, R.id.iv_close})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.iv_back) {
            if (this.webView.canGoBack()) {
                this.webView.goBack();
            }
        } else if (id == R.id.iv_close) {
            if (getActivity() instanceof BaseActivity) {
                getActivity().finish();
            }
        } else if (id == R.id.iv_forward) {
            if (this.webView.canGoForward()) {
                this.webView.goForward();
            }
        } else if (id != R.id.iv_refresh) {
        } else {
            this.webView.stopLoading();
            loadUrl(this.QB);
        }
    }

    private void eL() {
        if (this.webView == null) {
            return;
        }
        if (this.webView.canGoBack()) {
            this.ivBack.setClickable(true);
            this.ivBack.setImageResource(R.mipmap.ic_back_dark);
        } else {
            this.ivBack.setClickable(false);
            this.ivBack.setImageResource(R.mipmap.ic_back);
        }
        if (this.webView.canGoForward()) {
            this.ivForward.setClickable(true);
            this.ivForward.setImageResource(R.mipmap.ic_forward_dark);
            return;
        }
        this.ivForward.setClickable(false);
        this.ivForward.setImageResource(R.mipmap.ic_forward);
    }
}
