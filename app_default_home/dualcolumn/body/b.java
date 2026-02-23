package com.xunmeng.pinduoduo.app_default_home.dualcolumn.body;

import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.android_ui.c implements com.xunmeng.pinduoduo.app_default_home.holder.b {
    private boolean J;

    @Override // com.xunmeng.pinduoduo.app_default_home.holder.b
    public void setGrayMode(boolean z) {
        if (this.J != z) {
            this.J = z;
            com.xunmeng.pinduoduo.home.base.util.f.d(this.itemView, z);
        }
    }

    public b(View view, int i, int i2) {
        super(view, i, i2);
    }
}
