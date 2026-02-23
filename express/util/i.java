package com.xunmeng.pinduoduo.express.util;

import android.view.View;
import com.xunmeng.android_ui.dialog.IDialog;

/* loaded from: classes4.dex */
public final /* synthetic */ class i implements IDialog.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    static final IDialog.OnClickListener f14818a = new i();

    private i() {
    }

    @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
    public void onClick(IDialog iDialog, View view) {
        iDialog.dismiss();
    }
}
