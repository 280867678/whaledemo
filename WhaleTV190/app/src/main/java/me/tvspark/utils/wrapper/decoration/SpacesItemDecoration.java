package me.tvspark.utils.wrapper.decoration;

import android.graphics.Rect;
import  androidx.recyclerview.widget.RecyclerView;
import android.view.View;

/* loaded from: classes.dex */
public class SpacesItemDecoration extends RecyclerView.ItemDecoration {
    private int MG;
    private int orientation = 0;

    public SpacesItemDecoration(int i) {
        this.MG = i;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.orientation == 0) {
            rect.top = this.MG;
            rect.bottom = this.MG;
            if (recyclerView.getChildLayoutPosition(view) == 0) {
                rect.left = this.MG;
            } else {
                rect.left = 0;
            }
            rect.right = this.MG;
        } else if (this.orientation == 1) {
            if (recyclerView.getChildLayoutPosition(view) == 0) {
                rect.top = this.MG;
            } else {
                rect.top = 0;
            }
            rect.bottom = this.MG;
            rect.left = this.MG;
            rect.right = this.MG;
        }
    }
}
