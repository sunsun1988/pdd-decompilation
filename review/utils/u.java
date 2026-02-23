package com.xunmeng.pinduoduo.review.utils;

import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class u implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<View.OnClickListener> f19898a;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f19898a.get();
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public u(View.OnClickListener onClickListener) {
        this.f19898a = new WeakReference<>(onClickListener);
    }
}
