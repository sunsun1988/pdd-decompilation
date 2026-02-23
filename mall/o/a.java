package com.xunmeng.pinduoduo.mall.o;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends SimpleHolder<com.xunmeng.pinduoduo.mall.filter.f> {

    /* renamed from: a  reason: collision with root package name */
    public TextView f17811a;
    protected final int b;
    protected final int c;
    private View h;

    public void e(String str, boolean z) {
        int i;
        TextView textView = this.f17811a;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
            TextView textView2 = this.f17811a;
            if (z) {
                i = this.c;
            } else {
                i = this.b;
            }
            textView2.setTextColor(i);
        }
    }

    public void f(boolean z) {
        int i;
        View view = this.h;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.mall.c.o.a(view, i);
    }

    public void g(int i) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.itemView.getLayoutParams();
        layoutParams.width = i;
        this.itemView.setLayoutParams(layoutParams);
    }

    public a(View view) {
        super(view);
        this.f17811a = (TextView) findById(R.id.title);
        this.h = findById(R.id.pdd_res_0x7f09134b);
        this.b = view.getResources().getColor(R.color.pdd_res_0x7f060361);
        this.c = view.getResources().getColor(R.color.pdd_res_0x7f060351);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: d */
    public void bindData(com.xunmeng.pinduoduo.mall.filter.f fVar) {
        boolean z;
        super.bindData(fVar);
        if (fVar == null) {
            return;
        }
        String displayText = fVar.getDisplayText();
        if (!fVar.g() && !fVar.isTemporarySelected()) {
            z = false;
        } else {
            z = true;
        }
        e(displayText, z);
    }
}
