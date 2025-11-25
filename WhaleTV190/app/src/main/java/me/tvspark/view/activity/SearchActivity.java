package me.tvspark.view.activity;

import android.os.Bundle;
import android.support.design.widget.TabLayout;
import androidx.fragment.app.FragmentManager;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.Toolbar;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.BindView;
import com.stub.StubApp;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.adapter.MyViewPagerAdapter;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.common.view.BaseFragment;
import me.tvspark.data.sql.WebSourceIndexData;
import me.tvspark.model.WebSourceManager;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.view.fragment.HistoryFragment;
import me.tvspark.view.fragment.ResourceContentFragment;
import me.tvspark.view.fragment.SearchFragment;
import me.tvspark.R;
import org.litepal.crud.callback.FindMultiCallback;

/* loaded from: classes.dex */
public class SearchActivity extends BaseActivity {
    private MyFragmentPagerAdapter Qq;
    private HistoryFragment Qt;
    @BindView(R.id.et_search)
    EditText etSearch;
    @BindView(R.id.flyt_history)
    FrameLayout flytHistory;
    @BindView(R.id.iv_search)
    ImageView ivSearch;
    @BindView(R.id.tablayout)
    TabLayout tablayout;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.tv_channel)
    TextView tvChannel;
    @BindView(R.id.viewpager)
    ViewPager viewpager;
    private SparseArray<BaseFragment> Ee = new SparseArray<>();
    private List<String> Qr = new ArrayList();
    private List<String> Eo = new ArrayList();
    private boolean Qs = false;
    boolean Qu = true;
    private boolean Qv = true;
    private boolean Qw = false;

    static {
        StubApp.interface11(6581);
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_search;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final boolean cP() {
        return true;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final IPresenter cQ() {
        return null;
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public native void onCreate(Bundle bundle);

    /* renamed from: me.tvspark.view.activity.SearchActivity$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements View.OnClickListener {
        AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchActivity.this.Illlll(null);
        }
    }

    /* renamed from: me.tvspark.view.activity.SearchActivity$2  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass2 implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        AnonymousClass2() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable.toString())) {
                SearchActivity.this.tablayout.setVisibility(View.GONE);
                SearchActivity.this.viewpager.setVisibility(View.GONE);
                SearchActivity.this.flytHistory.setVisibility(View.VISIBLE);
                SearchActivity.this.Qu = true;
            }
        }
    }

    /* renamed from: me.tvspark.view.activity.SearchActivity$3  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass3 implements TextView.OnEditorActionListener {
        AnonymousClass3() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i == 3 || (keyEvent != null && keyEvent.getKeyCode() == 66)) {
                return SearchActivity.this.Illlll(null);
            }
            return false;
        }
    }

    private void Illllll(final String str) {
        this.Qs = true;
        final int[] iArr = {0};
        if (WebSourceManager.dj() != null) {
            this.Qr.add("下 载");
            this.Eo.add(WebSourceManager.dj().getWebSourceBaseUrl());
            this.Ee.put(iArr[0], ResourceContentFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, true));
            iArr[0] = iArr[0] + 1;
            this.tablayout.addTab(this.tablayout.newTab().setText(this.Qr.get(0)));
        }
        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FindMultiCallback<WebSourceIndexData>() { // from class: me.tvspark.view.activity.SearchActivity.4
            @Override // org.litepal.crud.callback.FindMultiCallback
            public void onFinish(List<WebSourceIndexData> list) {
                int i;
                if (list == null || list.isEmpty()) {
                    i = -1;
                } else {
                    String webSourceBaseUrl = WebSourceManager.dg() != null ? WebSourceManager.dg().getWebSourceBaseUrl() : "";
                    i = -1;
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        if (!SearchActivity.this.Qw && webSourceBaseUrl.equals(list.get(i2).getWebSourceBaseUrl())) {
                            i = iArr[0];
                        }
                        SearchActivity.this.Qr.add(list.get(i2).getWebSourceSiteName());
                        SearchActivity.this.Eo.add(list.get(i2).getWebSourceBaseUrl());
                        SearchActivity.this.Ee.put(iArr[0], SearchFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list.get(i2).getWebSearchUrl(), str, list.get(i2).getWebSourceBaseUrl(), list.get(i2).getHttpUserAgent(), list.get(i2).getImgReferer()));
                        SearchActivity.this.tablayout.addTab(SearchActivity.this.tablayout.newTab().setText(list.get(i2).getWebSourceSiteName()));
                        int[] iArr2 = iArr;
                        iArr2[0] = iArr2[0] + 1;
                    }
                }
                SearchActivity.this.Qq = new MyFragmentPagerAdapter(SearchActivity.this, SearchActivity.this.getSupportFragmentManager(), SearchActivity.this.Ee, (byte) 0);
                SearchActivity.this.viewpager.setOffscreenPageLimit(5);
                SearchActivity.this.viewpager.setAdapter(SearchActivity.this.Qq);
                SearchActivity.this.tablayout.setupWithViewPager(SearchActivity.this.viewpager);
                if (i != -1) {
                    SearchActivity.this.viewpager.setCurrentItem(i);
                }
            }
        });
    }

    public final boolean Illlll(String str) {
        if (this.etSearch == null) {
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            this.etSearch.setText(str);
            this.etSearch.setSelection(str.length());
        } else {
            str = this.etSearch.getText().toString();
        }
        if (TextUtils.isEmpty(str)) {
            Toast.makeText(this.Fe, "请输入搜索内容", 0).show();
            return false;
        }
        this.etSearch.clearFocus();
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.etSearch);
        this.tablayout.setVisibility(View.VISIBLE);
        this.viewpager.setVisibility(View.VISIBLE);
        this.flytHistory.setVisibility(View.GONE);
        this.Qu = false;
        if (this.Qt != null) {
            this.Qt.Illll(str);
        }
        if (!this.Qs) {
            Illllll(str);
            return true;
        }
        for (int i = 0; i < this.Ee.size(); i++) {
            if (this.Ee.valueAt(i) instanceof ResourceContentFragment) {
                ((ResourceContentFragment) this.Ee.valueAt(i)).Illl(str);
            } else if (this.Ee.valueAt(i) instanceof SearchFragment) {
                ((SearchFragment) this.Ee.valueAt(i)).Illl(str);
            }
        }
        return true;
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        try {
            this.etSearch.clearFocus();
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.etSearch);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.Qu && this.Qv) {
            this.tablayout.setVisibility(View.GONE);
            this.viewpager.setVisibility(View.GONE);
            this.flytHistory.setVisibility(View.VISIBLE);
            this.Qu = true;
            return;
        }
        finish();
    }

    /* loaded from: classes.dex */
    class MyFragmentPagerAdapter extends MyViewPagerAdapter {
        /* synthetic */ MyFragmentPagerAdapter(SearchActivity searchActivity, FragmentManager fragmentManager, SparseArray sparseArray, byte b) {
            this(fragmentManager, sparseArray);
        }

        private MyFragmentPagerAdapter(FragmentManager fragmentManager, SparseArray<BaseFragment> sparseArray) {
            super(fragmentManager, sparseArray);
        }

        @Override // android.support.v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return (CharSequence) SearchActivity.this.Qr.get(i);
        }
    }
}
