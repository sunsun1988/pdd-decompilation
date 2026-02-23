package com.xunmeng.pinduoduo.timeline.j;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.timeline.b.at;
import com.xunmeng.pinduoduo.timeline.entity.UgcEntity;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private static final int f23411a = ScreenUtil.dip2px(12.0f);
    private static final int b = ScreenUtil.dip2px(2.0f);
    private static final int c = ScreenUtil.dip2px(4.0f);
    private static final int d = ScreenUtil.dip2px(35.0f);
    private static final int e = ScreenUtil.dip2px(7.0f);
    private Context f;
    private Paint g;

    private boolean i(int i) {
        if (i != 11 && i != 15 && i != 14 && i != 12 && i != 13) {
            return false;
        }
        return true;
    }

    public a(Context context) {
        Paint paint = new Paint();
        this.g = paint;
        this.f = context;
        paint.setColor(android.support.v4.app.a.getColor(context, R.color.pdd_res_0x7f06022d));
        this.g.setAntiAlias(true);
    }

    private int h(View view, int i) {
        Object tag = view.getTag();
        if (i(i)) {
            return 26;
        }
        if (tag instanceof UgcEntity) {
            return ((UgcEntity) tag).getType();
        }
        return -10086;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        int i2;
        super.getItemOffsets(rect, view, recyclerView, state);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter == null) {
            return;
        }
        int itemCount = adapter.getItemCount();
        int i3 = f23411a;
        if (childAdapterPosition == 0) {
            i = b;
        } else if (childAdapterPosition == itemCount - 1) {
            i2 = c;
            i = 0;
            rect.set(i, 0, i2, i3);
        } else {
            i = 0;
        }
        i2 = 0;
        rect.set(i, 0, i2, i3);
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter == null) {
            return;
        }
        int i = -1;
        for (int i2 = 0; i2 < recyclerView.getChildCount(); i2++) {
            View childAt = recyclerView.getChildAt(i2);
            if (childAt != null) {
                float left = childAt.getLeft() - 0.5f;
                float f = left + 1.0f;
                float top = childAt.getTop() + e;
                float f2 = top + d;
                int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                int h = h(childAt, adapter.getItemViewType(childAdapterPosition));
                if (at.a(h) && h != i && childAdapterPosition != 0) {
                    canvas.drawRect(left, top, f, f2, this.g);
                }
                i = h;
            }
        }
    }
}
