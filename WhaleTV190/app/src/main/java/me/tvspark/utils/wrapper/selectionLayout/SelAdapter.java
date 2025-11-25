package me.tvspark.utils.wrapper.selectionLayout;

import android.content.Context;
import androidx.core.content.ContextCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;
import me.tvspark.R;

/* loaded from: classes.dex */
public class SelAdapter extends BaseAdapter {
    int Oa = 0;
    Context context;
    List<String> list;

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public SelAdapter(Context context, List<String> list) {
        this.list = list;
        this.context = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.list != null) {
            return this.list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = LayoutInflater.from(this.context).inflate(R.layout.item_selection_view, (ViewGroup) null);
            viewHolder.Ob = (TextView) view2.findViewById(R.id.tvSelTitleItem);
            viewHolder.Oc = view2.findViewById(R.id.line);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.Ob.setText(this.list.get(i));
        viewHolder.Ob.setTextColor(ContextCompat.getColor(this.context, R.color.common_dropdown_text));
        if (i + 1 == this.list.size()) {
            viewHolder.Oc.setVisibility(4);
        }
        return view2;
    }

    /* loaded from: classes.dex */
    class ViewHolder {
        public TextView Ob;
        public View Oc;

        ViewHolder() {
        }
    }
}
