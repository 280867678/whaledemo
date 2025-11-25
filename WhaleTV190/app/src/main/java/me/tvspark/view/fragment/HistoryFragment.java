package me.tvspark.view.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.zhy.view.flowlayout.TagAdapter;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseFragment;
import me.tvspark.data.sql.SPData;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.wrapper.AdViewBanner;
import me.tvspark.view.activity.SearchActivity;
import me.tvspark.R;
import org.litepal.crud.callback.FindCallback;

/* loaded from: classes.dex */
public class HistoryFragment extends BaseFragment {
    private AdViewBanner MX;
    private TagAdapter<String> Rh;
    @BindView(R.id.flyt_banner)
    FrameLayout flytBanner;
    @BindView(R.id.iv_del)
    ImageView ivDel;
    @BindView(R.id.tags)
    TagFlowLayout tags;
    private int MAX = 20;
    private List<String> Ri = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface HistoryCallback {
        void Wwwwwwwwwwwwwwwwwwwwwww(List<String> list);
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final int cO() {
        return R.layout.fragment_history;
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final IPresenter cQ() {
        return null;
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new HistoryCallback() { // from class: me.tvspark.view.fragment.HistoryFragment.1
            @Override // me.tvspark.view.fragment.HistoryFragment.HistoryCallback
            public final void Wwwwwwwwwwwwwwwwwwwwwww(List<String> list) {
                HistoryFragment.this.Ri.addAll(list);
                HistoryFragment.this.Rh = new TagAdapter<String>(HistoryFragment.this.Ri) { // from class: me.tvspark.view.fragment.HistoryFragment.1.1
                    @Override // com.zhy.view.flowlayout.TagAdapter
                    public final /* synthetic */ View Wwwwwwwwwwwwwwwww(String str) {
                        View inflate = LayoutInflater.from(HistoryFragment.this.Fe).inflate(R.layout.item_flowlayout_hot, (ViewGroup) HistoryFragment.this.tags, false);
                        ((TextView) inflate.findViewById(R.id.tv_name)).setText(str);
                        return inflate;
                    }
                };
                HistoryFragment.this.tags.setAdapter(HistoryFragment.this.Rh);
            }
        });
        this.tags.setOnTagClickListener(new TagFlowLayout.OnTagClickListener() { // from class: me.tvspark.view.fragment.HistoryFragment.2
            @Override // com.zhy.view.flowlayout.TagFlowLayout.OnTagClickListener
            public final boolean Kkkkkkkkkkkkkkkkkkkkkkkkkk(int i) {
                String str = (String) HistoryFragment.this.Ri.get(i);
                if (HistoryFragment.this.getActivity() instanceof SearchActivity) {
                    ((SearchActivity) HistoryFragment.this.getActivity()).Illlll(str);
                    return true;
                }
                return true;
            }
        });
        this.ivDel.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.view.fragment.HistoryFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LitePalUtils.Kkk("");
                HistoryFragment.this.Ri.clear();
                HistoryFragment.this.Rh.bv();
            }
        });
        SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JN);
        this.MX = new AdViewBanner(this.Fe);
        AdViewBanner adViewBanner = this.MX;
        adViewBanner.Li = "1106432147";
        adViewBanner.Lj = "2010056552805617";
        adViewBanner.ek();
        this.flytBanner.addView(this.MX);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final HistoryCallback historyCallback) {
        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FindCallback<SPData>() { // from class: me.tvspark.view.fragment.HistoryFragment.4
            @Override // org.litepal.crud.callback.FindCallback
            public /* synthetic */ void onFinish(SPData sPData) {
                List<String> arrayList;
                SPData sPData2 = sPData;
                if (sPData2 != null && !TextUtils.isEmpty(sPData2.getSearchHistory())) {
                    arrayList = (List) JSON.parseObject(sPData2.getSearchHistory(), new TypeReference<List<String>>() { // from class: me.tvspark.view.fragment.HistoryFragment.4.1
                    }, new Feature[0]);
                } else {
                    arrayList = new ArrayList<>();
                }
                if (historyCallback != null) {
                    historyCallback.Wwwwwwwwwwwwwwwwwwwwwww(arrayList);
                }
            }
        });
    }

    public final void Illll(final String str) {
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new HistoryCallback() { // from class: me.tvspark.view.fragment.HistoryFragment.5
            @Override // me.tvspark.view.fragment.HistoryFragment.HistoryCallback
            public final void Wwwwwwwwwwwwwwwwwwwwwww(List<String> list) {
                if (list.isEmpty()) {
                    list.add(str);
                } else {
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        if (TextUtils.equals(str, it.next())) {
                            it.remove();
                        }
                    }
                    list.add(0, str);
                }
                int size = list.size();
                if (size > HistoryFragment.this.MAX) {
                    while (true) {
                        size--;
                        if (size < HistoryFragment.this.MAX) {
                            break;
                        }
                        list.remove(size);
                    }
                }
                if (HistoryFragment.this.Rh != null) {
                    HistoryFragment.this.Ri.clear();
                    HistoryFragment.this.Ri.addAll(list);
                    TagAdapter tagAdapter = HistoryFragment.this.Rh;
                    tagAdapter.sv = HistoryFragment.this.Ri;
                    tagAdapter.bv();
                }
                LitePalUtils.Kkk(JSON.toJSONString(list));
            }
        });
    }
}
