package me.tvspark.dialog;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.litepal.LitePal;
import org.litepal.crud.callback.FindMultiCallback;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import me.tvspark.CApplication;
import me.tvspark.R;
import me.tvspark.activity.SplashActivity;
import me.tvspark.data.bean.GenreParcel;
import me.tvspark.data.sql.WebSourceIndexData;
import me.tvspark.fragment.MainFragment;
import me.tvspark.module.WebSourceManager;
import me.tvspark.utils.SPUtils;

public class DialogLines {
    @BindView(R.id.flyt_banner)
    public FrameLayout flytBanner;
    @BindView(R.id.llyt_change_conf_url)
    public LinearLayout llytChangeConfUrl;
    @BindView(R.id.rv_file)
    public RecyclerView rvFile;
    @BindView(R.id.tv_ok)
    public TextView tvOk;
    public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww Wwwwwwwwwwwwwwwwwwwwwwwww;


    public int Wwwwwwwwwwwwwwwwwwwwwwwwwww = -1;
    public  int index;
    public List<GenreParcel> listGen = new ArrayList();
    public LineListAdapter adapter;
    public Activity activity;



    public class LineListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        public class ViewHolder extends RecyclerView.ViewHolder {
            @BindView(R.id.iv_check)
            public ImageView ivCheck;
            @BindView(R.id.tv_del)
            public TextView tvDel;
            @BindView(R.id.tv_title)
            public TextView tvTitle;
            @BindView(R.id.tv_url)
            public TextView tvUrl;
            @BindView(R.id.iv_line)
            public ImageView viewLine;

            public ViewHolder(LineListAdapter lineListAdapter, View view) {
                super(view);
                ButterKnife.bind(this, view);
                this.viewLine.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
            }
        }



        public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements View.OnClickListener {
            public final /* synthetic */ int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            public final /* synthetic */ GenreParcel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

            public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenreParcel genreParcel, int i) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = genreParcel;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogLines dialogLines = DialogLines.this;
                if (Wwwwwwwwwwwwwwwwwwwwwwwww != null) {
                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();

                    Wwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogLines.this, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
                }
            }
        }

        /* loaded from: classes3.dex */
        public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements View.OnClickListener {
            public final /* synthetic */ int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

            public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {

                int i;
                if (listGen.get(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww).isAppLine()) {

                    Wwwwwwwwwwwwwwwwwwwwwwwwwww = -1;
                    tvOk.setText("当前");



                    i = R.color.text_black;
                } else {

                    Wwwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                    tvOk.setText("切换");
                    i = R.color.colorPrimary;
                }
                tvOk.setTextColor(ContextCompat.getColor(activity, i));
                notifyDataSetChanged();
            }
        }

        public LineListAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<GenreParcel> list = listGen;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            GenreParcel genreParcel = listGen.get(i);
            ViewHolder viewHolder2 = (ViewHolder) viewHolder;
            viewHolder2.tvTitle.setText(genreParcel.getName());
            viewHolder2.tvUrl.setText(genreParcel.getLink());
            DialogLines dialogLines = DialogLines.this;
            int i2 = Wwwwwwwwwwwwwwwwwwwwwwwwwww;
            if (i2 == -1) {
                if (genreParcel.isAppLine()) {
                    viewHolder2.tvTitle.setTextColor(ContextCompat.getColor(activity, R.color.colorPrimary));
                    viewHolder2.ivCheck.setVisibility(View.VISIBLE);
                } else {
                    viewHolder2.tvTitle.setTextColor(ContextCompat.getColor(activity, R.color.text_black));
                    viewHolder2.ivCheck.setVisibility(View.GONE);
                }
            } else if (i == i2) {
                viewHolder2.tvTitle.setTextColor(ContextCompat.getColor(activity, R.color.colorPrimary));
                viewHolder2.ivCheck.setVisibility(View.VISIBLE);
            } else {
                viewHolder2.tvTitle.setTextColor(ContextCompat.getColor(activity, R.color.text_black));
                viewHolder2.ivCheck.setVisibility(View.GONE);
            }
            if (genreParcel.isCustom()) {
                viewHolder2.tvDel.setVisibility(View.VISIBLE);
                int i3 = i + 1;
                if (i3 < listGen.size() && !listGen.get(i3).isCustom()) {
                    viewHolder2.viewLine.setVisibility(View.VISIBLE);
                    viewHolder2.viewLine.setBackground(ContextCompat.getDrawable(activity, R.drawable.view_dotted_line));
                    viewHolder.itemView.setOnClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i));
                    ((ViewHolder) viewHolder).tvDel.setOnClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(genreParcel, i));
                }
            } else {
                viewHolder2.tvDel.setVisibility(View.GONE);
            }
            viewHolder2.viewLine.setVisibility(View.GONE);
            viewHolder.itemView.setOnClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i));
            ((ViewHolder) viewHolder).tvDel.setOnClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(genreParcel, i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new ViewHolder(this, dpVx(viewGroup, (int) R.layout.item_line_list, viewGroup, false));
        }
    }
    public static View dpVx(ViewGroup viewGroup, int i, ViewGroup viewGroup2, boolean z) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup2, z);
    }

    Dialog dialog;
    View inflate;
    public DialogLines(Activity activity, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
        this.activity = activity;
        this.Wwwwwwwwwwwwwwwwwwwwwwwww = wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
         inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_lines, (ViewGroup) null);
        ButterKnife.bind(this, inflate);
        dialog = new Dialog(activity, R.style.Dialog_style);
        dialog.requestWindowFeature(1);
        dialog.setContentView(inflate);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity);
        linearLayoutManager.setOrientation(RecyclerView.VERTICAL);
        this.rvFile.setLayoutManager(linearLayoutManager);
        LitePal.order("serialNumber asc").findAsync(WebSourceIndexData.class).listen(new FindMultiCallback<WebSourceIndexData>() {
            @Override
            public void onFinish(List<WebSourceIndexData> list) {
                if (list != null) {
                    for (int i = 0; i < list.size(); i++) {
                        GenreParcel genreParcel = new GenreParcel(list.get(i).getWebSourceSiteName(), list.get(i).getWebSourceBaseUrl(), list.get(i).getAppVer(), list.get(i).isCustom());
                        if (list.get(i).getWebSourceBaseUrl().equals(CApplication.WEB_SOURCE_URL)) {
                            genreParcel.setAppLine(true);
                            index = i;
                        }
                        listGen.add(genreParcel);
                    }
                }
                if (listGen.isEmpty()) {
                    rvFile.setVisibility(View.GONE);
                    llytChangeConfUrl.setVisibility(View.VISIBLE);
                    return;
                }

                adapter = new DialogLines.LineListAdapter();
                rvFile.setAdapter(adapter);
                rvFile.hasFixedSize();
                rvFile.setVisibility(View.VISIBLE);
               llytChangeConfUrl.setVisibility(View.GONE);
            }
        });

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
//        Dialog dialog = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.dialog.dismiss();
    }
    public interface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogLines dialogLines, GenreParcel genreParcel, int i);
    }

    public DialogLines show() {
        if (!this.dialog.isShowing()) {
            this.dialog.setCanceledOnTouchOutside(true);
            this.dialog.setCancelable(true);
            this.dialog.show();
            Window window = this.dialog.getWindow();
            window.setWindowAnimations(R.style.BotomInOutDialogStyle);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = Gravity.BOTTOM;
            attributes.width = this.activity.getWindowManager().getDefaultDisplay().getWidth();
            attributes.height = (int) (this.activity.getWindowManager().getDefaultDisplay().getHeight() * 0.95d);
            window.setAttributes(attributes);
            window.setContentView(this.inflate);
            this.dialog.getWindow().clearFlags(131080);
            this.dialog.getWindow().setSoftInputMode(18);
        }
        return this;
    }






    @OnClick({R.id.tv_ok, R.id.tv_cancel, R.id.tv_add, R.id.tv_change_conf_url})
    public void onViewClicked(View view) {
        Toast.makeText(activity, ""+view.getId(), Toast.LENGTH_SHORT).show();
        switch (view.getId()) {
            case R.id.tv_add /* 2131362602 */:
//                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
//                IntentUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww);
                return;
            case R.id.tv_cancel /* 2131362608 */:
                break;
            case R.id.tv_change_conf_url /* 2131362612 */:
//                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
//                IntentUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww);
                return;
            case R.id.tv_ok /* 2131362665 */:
                int i = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww;
                if (i != -1) {
//                    if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i).getAppVer() > 248) {
//                        Toast.makeText(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww, "此网站只适配最新版APP，请更新APP！", 1).show();
//                        return;
//                    } else {
                        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwww);
//                        return;
//                    }
                }
                break;
            default:
                return;
        }
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
    }

    @SuppressLint("WrongConstant")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i) {
        if (i == -1) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.listGen.size()) {
                    break;
                } else if (!this.listGen.get(i2).isCustom()) {
                    i = i2;
                    break;
                } else {
                    i2++;
                }
            }
        }
        SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.activity);
        WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
        String link = this.listGen.get(i).getLink();
        CApplication.WEB_SOURCE_URL = link;
        SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("cur_url_index", link);
        SPUtils.editor.putString("cur_url_index", link);
        boolean b=SPUtils.editor.commit();
        Toast.makeText(activity, "网站切换重启中"+b, Toast.LENGTH_LONG).show();
//        IntentUtil.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww);
        Intent intent = new Intent(activity, SplashActivity.class);
        intent.setFlags(268468224);
        activity.startActivity(intent);
    }

}
