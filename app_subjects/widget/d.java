package com.xunmeng.pinduoduo.app_subjects.widget;

import android.content.Context;
import android.support.v7.widget.aa;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends aa {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.aa
    public int k(int i) {
        return Math.min(super.k(i) * 2, 60);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.aa
    public int l(int i) {
        return Math.min(super.l(i) * 3, 150);
    }

    public d(Context context) {
        super(context);
    }
}
