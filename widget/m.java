package com.xunmeng.pinduoduo.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class m extends RecyclerView.ItemDecoration {
    private int c;
    private int d;
    private int e;
    private ShapeDrawable f;

    public m(int i) {
        this(0, i, 0);
    }

    public m a(int i) {
        this.f.getPaint().setColor(i);
        return this;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
        int itemViewType;
        if (recyclerView != null && recyclerView.getAdapter() != null) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            int i2 = this.c;
            if ((recyclerView instanceof ProductListView) && (adapter instanceof BaseLoadingListAdapter) && ((itemViewType = adapter.getItemViewType(i)) == 9999 || itemViewType == 9998 || i == 1)) {
                i2 = 0;
            }
            rect.set(0, i2, 0, 0);
        }
    }

    public m(int i, int i2, int i3) {
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.d = i;
        this.c = i2;
        this.e = i3;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        this.f = shapeDrawable;
        shapeDrawable.setIntrinsicHeight(i2);
        a(-723724);
    }

    protected void b(Canvas canvas, RecyclerView recyclerView) {
        boolean z;
        int childAdapterPosition;
        int itemViewType;
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if ((recyclerView instanceof ProductListView) && adapter != null && (adapter instanceof BaseLoadingListAdapter)) {
            z = true;
        } else {
            z = false;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if ((!z || ((itemViewType = adapter.getItemViewType((childAdapterPosition = recyclerView.getChildAdapterPosition(childAt)))) != 9999 && itemViewType != 9998 && childAdapterPosition != 1)) && (i != 0 || childAt.getHeight() >= 2)) {
                int bottom = childAt.getBottom() + ((RecyclerView.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                this.f.setBounds(this.d + paddingLeft, bottom, width - this.e, this.f.getIntrinsicHeight() + bottom);
                this.f.draw(canvas);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        b(canvas, recyclerView);
    }
}
