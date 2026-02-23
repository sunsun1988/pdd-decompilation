package com.xunmeng.pinduoduo.base_pinbridge;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import com.aimi.android.common.callback.ICommonCallBack;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j implements com.xunmeng.pinduoduo.permission.scene_manager.c {
    Fragment c;
    ICommonCallBack d;
    String e;

    @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
    public void a(boolean z) {
        if (z) {
            h.u(this.c, this.d, this.e);
            return;
        }
        this.d.invoke(60000, null);
        FragmentActivity activity = this.c.getActivity();
        if (activity != null) {
            h.f8711a = android.support.v4.app.a.k(activity, "android.permission.READ_CONTACTS");
            h.k(h.f8711a);
        }
    }

    public j(Fragment fragment, ICommonCallBack iCommonCallBack, String str) {
        this.c = fragment;
        this.d = iCommonCallBack;
        this.e = str;
    }

    @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
    public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
        com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
    }
}
