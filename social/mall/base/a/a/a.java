package com.xunmeng.pinduoduo.social.mall.base.a.a;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.social.mall.base.a.b.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a<T extends com.xunmeng.pinduoduo.social.mall.base.a.b.a> extends b {
    protected T k;

    protected abstract void d(T t);

    public final void l(T t) {
        if (t == null) {
            return;
        }
        this.k = t;
        d(t);
    }

    public a(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
    }
}
