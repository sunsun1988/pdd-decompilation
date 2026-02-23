package com.xunmeng.pinduoduo.goods.holder.b;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes4.dex */
public final /* synthetic */ class w implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    static final View.OnLongClickListener f15943a = new w();

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        boolean performLongClick;
        performLongClick = ((ViewGroup) view.getParent()).performLongClick();
        return performLongClick;
    }

    private w() {
    }
}
