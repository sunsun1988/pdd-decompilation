package com.xunmeng.pinduoduo.goods.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class af extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private ShapeDrawable f16257a = new ShapeDrawable(new RectShape());
    private final int b;
    private final int c;

    public af() {
        int dip2px = ScreenUtil.dip2px(0.5f);
        this.b = dip2px;
        this.c = ScreenUtil.dip2px(10.0f);
        this.f16257a.setIntrinsicHeight(dip2px);
        this.f16257a.getPaint().setColor(335544320);
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getChildAdapterPosition(view) == 0) {
            return;
        }
        rect.set(0, this.b, 0, 0);
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (recyclerView.getChildAdapterPosition(childAt) != 0) {
                int top = childAt.getTop();
                ShapeDrawable shapeDrawable = this.f16257a;
                int i2 = this.c;
                shapeDrawable.setBounds(paddingLeft + i2, top - this.b, width - i2, top);
                this.f16257a.draw(canvas);
                if (i < 4 && i == childCount - 1) {
                    int bottom = childAt.getBottom();
                    ShapeDrawable shapeDrawable2 = this.f16257a;
                    int i3 = this.c;
                    shapeDrawable2.setBounds(paddingLeft + i3, bottom, width - i3, this.b + bottom);
                    this.f16257a.draw(canvas);
                }
            }
        }
    }
}
