package com.xunmeng.pinduoduo.chat.timeline.group.base;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final /* synthetic */ class j implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    static final DialogInterface.OnDismissListener f12954a = new j();

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        MomentsBaseSettingFragment.q(dialogInterface);
    }

    private j() {
    }
}
