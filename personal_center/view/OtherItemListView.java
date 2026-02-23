package com.xunmeng.pinduoduo.personal_center.view;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.SimpleItemAnimator;
import android.util.AttributeSet;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OtherItemListView extends RecyclerView {
    private void a() {
        setNestedScrollingEnabled(false);
        RecyclerView.e itemAnimator = getItemAnimator();
        if (itemAnimator instanceof SimpleItemAnimator) {
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        }
        setItemViewCacheSize(0);
    }

    public OtherItemListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public OtherItemListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
