package me.tvspark.adapter;

import android.content.Context;
import android.content.DialogInterface;
import androidx.annotation.CallSuper;
import androidx.annotation.CallSuper;
//import androidx.core.internal.view.SupportMenu;
import androidx.annotation.UiThread;
import androidx.appcompat.app.AlertDialog;
import androidx.core.internal.view.SupportMenu;
import  androidx.recyclerview.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.R;

/* loaded from: classes.dex */
public class ParsingAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static int Eq = 0;
    public static int Er = 1;
    public static int Es = 2;
    public static int Et = 3;
    public static int Eu = 4;
    public int Ep;
    private OnItemClickListener Ev;
    private Context mContext;
    private String Ew = "嗅探失败，【点我】去网页观看";
    private String Ex = "嗅探失败，【点我】尝试重新嗅探";
    public String Ey = "嗅探失败，【点我】搜索其他网站播放";
    public String Ez = "嗅探到疑似视频地址 ";
    public List<String> Eo = new ArrayList();

    /* loaded from: classes.dex */
    public interface OnItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, String str);
    }



    public ParsingAdapter(Context context, OnItemClickListener onItemClickListener) {
        this.mContext = context;
        this.Ev = onItemClickListener;
    }

    public final void Kkkkkkkkkkkkkkkk(int i) {
        this.Ep = i;
        this.Eo.clear();
        if (i == Es) {
            this.Eo.add(this.Ex);
        } else if (i == Eu) {
            this.Eo.add(this.Ew);
        } else {
            this.Eo.add(this.Ey);
        }
        notifyDataSetChanged();
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String str) {
        this.Ep = Eq;
        if (z) {
            this.Eo.clear();
        }
        if (!TextUtils.isEmpty(str)) {
            if (!this.Eo.isEmpty() && this.Eo.get(this.Eo.size() - 1).equals("......")) {
                this.Eo.set(this.Eo.size() - 1, str);
                this.Eo.add("......");
            } else {
                this.Eo.add(str);
                this.Eo.add("......");
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.Eo == null) {
            return 0;
        }
        return this.Eo.size();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.Ep;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == Er) {
            return new EditHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_parsing_edit, viewGroup, false));
        }
        if (i == Es) {
            return new RetryEndHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_parsing_retry_end, viewGroup, false));
        }
        if (i == Et) {
            return new RetryEndHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_parsing_retry_end, viewGroup, false));
        }
        if (i == Eu) {
            return new RetryEndHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_parsing_retry_end, viewGroup, false));
        }
        return new ParsingHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_parsing_list, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(final RecyclerView.ViewHolder viewHolder, int i) {
        if (this.Ep == Er) {
            String str = this.Eo.get(i);
            if (i == 0) {
                EditHolder editHolder = (EditHolder) viewHolder;
                editHolder.tvTitle.setVisibility(View.VISIBLE);
                editHolder.tvM3U8.setVisibility(View.GONE);
                editHolder.tvTitle.setText(str);
                editHolder.tvTitle.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.ParsingAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("如下几种链接中类似于红色标注部分为正确播放地址，请参考删除非红色标注部分\n\n1、http://xxx=");
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("http://xxx");
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan((int) SupportMenu.CATEGORY_MASK), 0, spannableStringBuilder2.length(), 33);
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        spannableStringBuilder.append((CharSequence) "\n2、");
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("http://xxx.m3u8?xxx");
                        spannableStringBuilder3.setSpan(new ForegroundColorSpan((int) SupportMenu.CATEGORY_MASK), 0, spannableStringBuilder3.length(), 33);
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder3);
                        spannableStringBuilder.append((CharSequence) "\n3、");
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("http://xxx.mp4?xxx");
                        spannableStringBuilder4.setSpan(new ForegroundColorSpan((int) SupportMenu.CATEGORY_MASK), 0, spannableStringBuilder4.length(), 33);
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder4);
                        spannableStringBuilder.append((CharSequence) "\n4、");
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("http://xxx.m3u8");
                        spannableStringBuilder5.setSpan(new ForegroundColorSpan((int) SupportMenu.CATEGORY_MASK), 0, spannableStringBuilder5.length(), 33);
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder5);
                        spannableStringBuilder.append((CharSequence) "\n5、");
                        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder("http://xxx.mp4");
                        spannableStringBuilder6.setSpan(new ForegroundColorSpan((int) SupportMenu.CATEGORY_MASK), 0, spannableStringBuilder6.length(), 33);
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder6);
                        new AlertDialog.Builder(ParsingAdapter.this.mContext).setTitle("规则").setMessage(spannableStringBuilder).setPositiveButton("了解", new DialogInterface.OnClickListener() { // from class: me.tvspark.adapter.ParsingAdapter.1.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i2) {
                                dialogInterface.dismiss();
                            }
                        }).create().show();
                    }
                });
                return;
            }
            EditHolder editHolder2 = (EditHolder) viewHolder;
            editHolder2.tvTitle.setVisibility(View.GONE);
            editHolder2.tvM3U8.setVisibility(View.VISIBLE);
            editHolder2.tvM3U8.setText(str);
            editHolder2.tvM3U8.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.ParsingAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ParsingAdapter.this.Ev != null) {
                        ParsingAdapter.this.Ev.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParsingAdapter.this.Ep, ((EditHolder) viewHolder).tvM3U8.getText().toString());
                    }
                }
            });
        } else if (this.Ep == Es || this.Ep == Et || this.Ep == Eu) {
            final String str2 = this.Eo.get(i);
            RetryEndHolder retryEndHolder = (RetryEndHolder) viewHolder;
            retryEndHolder.tvTitle.setText(str2);
            retryEndHolder.tvTitle.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.ParsingAdapter.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ParsingAdapter.this.Ev != null) {
                        ParsingAdapter.this.Ev.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParsingAdapter.this.Ep, str2);
                    }
                }
            });
        } else {
            ((ParsingHolder) viewHolder).tvTitle.setText(this.Eo.get(i));
        }
    }

    /* loaded from: classes.dex */
    public class EditHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.tv_m3u8)
        TextView tvM3U8;
        @BindView(R.id.tv_title)
        TextView tvTitle;

        public EditHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }

    /* loaded from: classes.dex */
    public class ParsingHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.tv_title)
        TextView tvTitle;

        public ParsingHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }

    /* loaded from: classes.dex */
    public class RetryEndHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.tv_title)
        TextView tvTitle;

        public RetryEndHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }
}
