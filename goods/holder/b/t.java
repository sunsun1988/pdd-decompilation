package com.xunmeng.pinduoduo.goods.holder.b;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes4.dex */
public final /* synthetic */ class t implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    static final View.OnLongClickListener f15940a = new t();

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        boolean performLongClick;
        performLongClick = ((ViewGroup) view.getParent()).performLongClick();
        return performLongClick;
    }

    private t() {
    }
}
