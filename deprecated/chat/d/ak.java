package com.xunmeng.pinduoduo.deprecated.chat.d;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ak extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private final Drawable f13943a;
    private final Drawable b;
    private final RecyclerView.Adapter c;
    private final int d;
    private boolean e;

    public ak(RecyclerView.Adapter adapter) {
        this(adapter, false);
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
        if (i != 0) {
            rect.set(0, this.d, 0, 0);
        } else {
            rect.set(0, 0, 0, 0);
        }
    }

    public ak(RecyclerView.Adapter adapter, boolean z) {
        this.f13943a = new ColorDrawable(com.xunmeng.pinduoduo.aop_defensor.h.a("#14000000"));
        this.b = NewBaseApplication.getContext().getResources().getDrawable(R.drawable.pdd_res_0x7f0704b5);
        this.d = 1;
        this.c = adapter;
        this.e = z;
    }

    private void f(Canvas canvas, RecyclerView recyclerView) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int paddingLeft = recyclerView.getPaddingLeft();
        if (this.e) {
            paddingLeft += ScreenUtil.dip2px(20.0f);
        }
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        boolean z5 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            int itemViewType = this.c.getItemViewType(childAdapterPosition);
            if (childAdapterPosition != 0 && !z5) {
                if (itemViewType == 716) {
                    this.b.setBounds(paddingLeft, childAt.getTop() - this.d, width, childAt.getTop());
                    this.b.draw(canvas);
                } else {
                    if (itemViewType == 714) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (itemViewType == 715) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z6 = z | z2;
                    if (itemViewType == 717) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z7 = z6 | z3;
                    if (itemViewType == 718) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z7 | z4) {
                        this.f13943a.setBounds(paddingLeft, childAt.getTop() - this.d, width, childAt.getTop());
                        this.f13943a.draw(canvas);
                    } else {
                        this.f13943a.setBounds(paddingLeft, childAt.getTop() - this.d, width, childAt.getTop());
                        this.f13943a.draw(canvas);
                    }
                }
            }
            if (itemViewType == 719) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        f(canvas, recyclerView);
    }
}
