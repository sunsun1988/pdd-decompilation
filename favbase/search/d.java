package com.xunmeng.pinduoduo.favbase.search;

import android.view.View;
import com.xunmeng.android_ui.dialog.IDialog;

/* loaded from: classes4.dex */
public final /* synthetic */ class d implements IDialog.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    static final IDialog.OnClickListener f15223a = new d();

    private d() {
    }

    @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
    public void onClick(IDialog iDialog, View view) {
        SearchHistoryFragment.I(iDialog, view);
    }
}
