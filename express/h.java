package com.xunmeng.pinduoduo.express;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    static final DialogInterface.OnDismissListener f14805a = new h();

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        ExpressMapFragmentWithWeb.D(dialogInterface);
    }

    private h() {
    }
}
