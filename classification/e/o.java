package com.xunmeng.pinduoduo.classification.e;

import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o<T> extends SimpleHolder<T> {
    protected Context k;
    protected View.OnClickListener l;

    public void m(View.OnClickListener onClickListener) {
        this.l = onClickListener;
        this.itemView.setOnClickListener(onClickListener);
    }

    public o(View view) {
        super(view);
        this.k = view.getContext();
    }

    public o(View view, View.OnClickListener onClickListener) {
        super(view);
        this.k = view.getContext();
        m(onClickListener);
    }
}
