package me.tvspark.utils.wrapper.dialog;

import android.app.Activity;
import android.app.Dialog;
import androidx.annotation.CallSuper;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import  androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.CApplication;
import me.tvspark.data.bean.GenreParcel;
import me.tvspark.data.sql.WebSourceIndexData;
import me.tvspark.model.WebSourceManager;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.SPUtils;
import me.tvspark.R;
import org.litepal.crud.callback.FindMultiCallback;

/* loaded from: classes.dex */
public class DialogLines {
    private View MH;
    private Dialog MI;
    private Activity MJ;
    private List<GenreParcel> MK = new ArrayList();
    private int ML = -1;
    private int MM = 0;
    @BindView(R.id.llyt_change_conf_url)
    LinearLayout llytChangeConfUrl;
    @BindView(R.id.rv_file)
    RecyclerView rvFile;
    @BindView(R.id.tv_add)
    TextView tvAdd;
    @BindView(R.id.tv_cancel)
    TextView tvCancel;
    @BindView(R.id.tv_ok)
    TextView tvOk;

    /* loaded from: classes.dex */
    public class LineListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {



        public LineListAdapter() {
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (DialogLines.this.MK == null) {
                return 0;
            }
            return DialogLines.this.MK.size();
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_line_list, viewGroup, false));
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
            GenreParcel genreParcel = (GenreParcel) DialogLines.this.MK.get(i);
            ViewHolder viewHolder2 = (ViewHolder) viewHolder;
            viewHolder2.tvTitle.setText(genreParcel.getName());
            viewHolder2.tvUrl.setText(genreParcel.getLink());
            if (DialogLines.this.ML != -1) {
                if (i == DialogLines.this.ML) {
                    viewHolder2.tvTitle.setTextColor(ContextCompat.getColor(DialogLines.this.MJ, R.color.colorPrimary));
                    viewHolder2.tvCheck.setVisibility(View.VISIBLE);
                } else {
                    viewHolder2.tvTitle.setTextColor(ContextCompat.getColor(DialogLines.this.MJ, R.color.text_black));
                    viewHolder2.tvCheck.setVisibility(View.GONE);
                }
            } else if (genreParcel.isAppLine()) {
                viewHolder2.tvTitle.setTextColor(ContextCompat.getColor(DialogLines.this.MJ, R.color.colorPrimary));
                viewHolder2.tvCheck.setVisibility(View.VISIBLE);
            } else {
                viewHolder2.tvTitle.setTextColor(ContextCompat.getColor(DialogLines.this.MJ, R.color.text_black));
                viewHolder2.tvCheck.setVisibility(View.GONE);
            }
            if (i == DialogLines.this.MK.size() - 1) {
                viewHolder2.viewLine.setVisibility(View.GONE);
            } else {
                viewHolder2.viewLine.setVisibility(View.VISIBLE);
            }
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.utils.wrapper.dialog.DialogLines.LineListAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (((GenreParcel) DialogLines.this.MK.get(i)).isAppLine()) {
                        DialogLines.this.ML = -1;
                        DialogLines.this.tvOk.setText("当前");
                        DialogLines.this.tvOk.setTextColor(ContextCompat.getColor(DialogLines.this.MJ, R.color.text_black));
                    } else {
                        DialogLines.this.ML = i;
                        DialogLines.this.tvOk.setText("切换");
                        DialogLines.this.tvOk.setTextColor(ContextCompat.getColor(DialogLines.this.MJ, R.color.colorPrimary));
                    }
                    LineListAdapter.this.notifyDataSetChanged();
                }
            });
        }

        /* loaded from: classes.dex */
        public class ViewHolder extends RecyclerView.ViewHolder {
            @BindView(R.id.tv_check)
            TextView tvCheck;
            @BindView(R.id.tv_title)
            TextView tvTitle;
            @BindView(R.id.tv_url)
            TextView tvUrl;
            @BindView(R.id.view_line)
            View viewLine;

            public ViewHolder(View view) {
                super(view);
                ButterKnife.bind(this, view);
            }
        }
    }

    public DialogLines(Activity activity) {
        this.MJ = activity;
        this.MH = LayoutInflater.from(activity).inflate(R.layout.dialog_lines, (ViewGroup) null);
        ButterKnife.bind(this, this.MH);
        this.MI = new Dialog(activity, R.style.Dialog_style);
        this.MI.requestWindowFeature(1);
        this.MI.setContentView(this.MH);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity);
        linearLayoutManager.setOrientation(1);
        this.rvFile.setLayoutManager(linearLayoutManager);
        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FindMultiCallback<WebSourceIndexData>() { // from class: me.tvspark.utils.wrapper.dialog.DialogLines.1
            @Override // org.litepal.crud.callback.FindMultiCallback
            public void onFinish(List<WebSourceIndexData> list) {
                if (list != null) {
                    for (int i = 0; i < list.size(); i++) {
                        GenreParcel genreParcel = new GenreParcel(list.get(i).getWebSourceSiteName(), list.get(i).getWebSourceBaseUrl());
                        if (list.get(i).getWebSourceBaseUrl().equals(CApplication.WEB_SOURCE_URL)) {
                            genreParcel.setAppLine(true);
                            DialogLines.this.MM = i;
                        }
                        DialogLines.this.MK.add(genreParcel);
                    }
                }
                if (!DialogLines.this.MK.isEmpty()) {
                    DialogLines.this.rvFile.setAdapter(new LineListAdapter());
                    DialogLines.this.rvFile.hasFixedSize();
                    DialogLines.this.rvFile.scrollToPosition(DialogLines.this.MM);
                    DialogLines.this.rvFile.setVisibility(View.VISIBLE);
                    DialogLines.this.llytChangeConfUrl.setVisibility(View.GONE);
                    return;
                }
                DialogLines.this.rvFile.setVisibility(View.GONE);
                DialogLines.this.llytChangeConfUrl.setVisibility(View.VISIBLE);
            }
        });
    }

    public final DialogLines er() {
        if (!this.MI.isShowing()) {
            this.MI.setCanceledOnTouchOutside(true);
            this.MI.setCancelable(true);
            this.MI.show();
            Window window = this.MI.getWindow();
            window.setWindowAnimations(R.style.BotomInOutDialogStyle);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
            window.setContentView(this.MH);
        }
        return this;
    }

    private void dismiss() {
        if (this.MI == null || !this.MI.isShowing()) {
            return;
        }
        this.MI.dismiss();
    }

    @OnClick({R.id.tv_ok, R.id.tv_cancel, R.id.tv_add, R.id.tv_change_conf_url})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.tv_add) {
            dismiss();
            ActivityJump.O0000000000(this.MJ);
        } else if (id == R.id.tv_cancel) {
            dismiss();
        } else if (id == R.id.tv_change_conf_url) {
            WebSourceManager.df();
            CApplication.initConfUrl(true);
            Toast.makeText(this.MJ, "配置切换重启中", 1).show();
            ActivityJump.O0000(this.MJ);
        } else if (id != R.id.tv_ok) {
        } else {
            if (this.ML == -1) {
                dismiss();
                return;
            }
            SPUtils.OO00000(this.MJ);
            WebSourceManager.df();
            CApplication.WEB_SOURCE_URL = this.MK.get(this.ML).getLink();
            SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JK, CApplication.WEB_SOURCE_URL);
            Toast.makeText(this.MJ, "线路切换重启中", 1).show();
            ActivityJump.O0000(this.MJ);
        }
    }
}
