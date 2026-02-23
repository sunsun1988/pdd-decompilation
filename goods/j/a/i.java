package com.xunmeng.pinduoduo.goods.j.a;

import android.view.View;
import com.xunmeng.android_ui.dialog.IDialog;

/* loaded from: classes4.dex */
public final /* synthetic */ class i implements IDialog.OnCreateViewListener {

    /* renamed from: a  reason: collision with root package name */
    static final IDialog.OnCreateViewListener f15977a = new i();

    private i() {
    }

    @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
    public void onCloseBtnClick(IDialog iDialog, View view) {
        com.xunmeng.android_ui.dialog.f.a(this, iDialog, view);
    }

    @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
    public void onCreateView(IDialog iDialog, View view) {
        d.j(iDialog, view);
    }
}
