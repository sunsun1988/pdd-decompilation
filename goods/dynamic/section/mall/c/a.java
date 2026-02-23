package com.xunmeng.pinduoduo.goods.dynamic.section.mall.c;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.goods.model.ae;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a extends RecyclerView.ViewHolder implements View.OnAttachStateChangeListener {
    public abstract void a(ae aeVar, com.xunmeng.pinduoduo.goods.dynamic.section.mall.b.a aVar);

    public abstract int b();

    public a(View view) {
        super(view);
        view.addOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }

    public void c() {
    }

    public void d() {
    }
}
