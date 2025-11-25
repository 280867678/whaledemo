package me.tvspark.view.fragment;

import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseFragment;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.wrapper.selectionLayout.SelectionLayout;
import me.tvspark.R;

/* loaded from: classes.dex */
public class ResourceFrameFragment extends BaseFragment {
    private ResourceContentFragment SF;
    @BindView(R.id.flyt_fragment)
    FrameLayout flytContent;
    @BindView(R.id.iv_search)
    ImageView ivSearch;
    @BindView(R.id.slOverall)
    SelectionLayout slOverall;
    @BindView(R.id.tv_search)
    TextView tvSearch;
    private int RB = 0;
    private boolean SD = false;
    private boolean SE = false;
    private List<String> list = new ArrayList<String>() { // from class: me.tvspark.view.fragment.ResourceFrameFragment.1
        {
            add("下载资源");
        }
    };

    @Override // me.tvspark.common.view.BaseFragment
    public final int cO() {
        return R.layout.fragment_resource_frame;
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final IPresenter cQ() {
        return null;
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!this.SD || !z || this.SF == null || this.SE) {
            return;
        }
        this.SE = true;
        this.SF.eK();
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.SD = true;
        this.slOverall.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(R.layout.layout_selection_gray, false, 14, this.RB, 0, this.list);
        this.slOverall.setOnSelectListener(new SelectionLayout.OnSelectListener() { // from class: me.tvspark.view.fragment.ResourceFrameFragment.2
            @Override // me.tvspark.utils.wrapper.selectionLayout.SelectionLayout.OnSelectListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, TextView textView) {
                ResourceFrameFragment.this.RB = i;
            }
        });
        this.tvSearch.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.view.fragment.ResourceFrameFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ResourceFrameFragment.this.RB == 0) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceFrameFragment.this.Fe, "", true, true);
                }
            }
        });
        this.ivSearch.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.view.fragment.ResourceFrameFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ResourceFrameFragment.this.RB == 0) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceFrameFragment.this.Fe, "", true, true);
                }
            }
        });
        FragmentTransaction beginTransaction = this.Fe.getSupportFragmentManager().beginTransaction();
        this.SF = ResourceContentFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("", false);
        beginTransaction.replace(R.id.flyt_fragment, this.SF);
        beginTransaction.commit();
    }
}
