package com.xunmeng.pinduoduo.app_subjects.general;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends RecyclerView.ItemDecoration {
    private int c;
    private int d;
    private int e;
    private int f;
    private boolean g = false;

    private void h(Rect rect, RecyclerView recyclerView, int i) {
        int i2;
        int i3;
        if (i == 0) {
            i2 = this.c;
        } else {
            i2 = this.f;
        }
        if (recyclerView.getAdapter() != null && i == recyclerView.getAdapter().getItemCount() - 1) {
            i3 = this.c;
        } else {
            i3 = 0;
        }
        rect.set(i2, 0, i3, 0);
    }

    public void a(int i) {
        this.c = i;
        this.d = i;
        this.f = i;
    }

    public b(Context context) {
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        Resources resources = context.getResources();
        double dimension = resources.getDimension(R.dimen.pdd_res_0x7f080137);
        Double.isNaN(dimension);
        this.c = (int) (dimension + 0.5d);
        double dimension2 = resources.getDimension(R.dimen.pdd_res_0x7f080138);
        Double.isNaN(dimension2);
        this.d = (int) (dimension2 + 0.5d);
        double dimension3 = resources.getDimension(R.dimen.pdd_res_0x7f080135);
        Double.isNaN(dimension3);
        this.e = (int) (dimension3 + 0.5d);
        double dimension4 = resources.getDimension(R.dimen.pdd_res_0x7f080134);
        Double.isNaN(dimension4);
        this.f = (int) (dimension4 + 0.5d);
    }

    private void i(Rect rect, RecyclerView recyclerView, int i) {
        int itemCount;
        int itemViewType;
        int i2;
        int i3;
        if (recyclerView.getAdapter() == null) {
            itemCount = 0;
        } else {
            itemCount = recyclerView.getAdapter().getItemCount();
        }
        if (itemCount == 1) {
            i2 = this.c;
            i3 = i2;
        } else {
            if (recyclerView.getAdapter() == null) {
                itemViewType = -1;
            } else {
                itemViewType = recyclerView.getAdapter().getItemViewType(i);
            }
            if (i == 0) {
                i2 = this.c;
            } else if (itemViewType == 0) {
                i2 = this.d;
            } else if (itemViewType == 1) {
                i2 = this.e;
            } else {
                i2 = this.d;
            }
            if (i == itemCount - 1) {
                i3 = this.c;
            } else {
                i3 = 0;
            }
        }
        rect.set(i2, 0, i3, 0);
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == -1) {
            return;
        }
        if (this.g) {
            h(rect, recyclerView, childAdapterPosition);
        } else {
            i(rect, recyclerView, childAdapterPosition);
        }
    }

    public void b(boolean z) {
        this.g = z;
    }
}
