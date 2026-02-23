package com.xunmeng.pinduoduo.notificationbox.c;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ao extends com.xunmeng.pinduoduo.notificationbox.a.a<com.xunmeng.pinduoduo.notificationbox.g.b> {
    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    /* renamed from: f */
    public void c(com.xunmeng.pinduoduo.notificationbox.g.b bVar, NotificationItem notificationItem) {
        bVar.t(notificationItem, this.f18373a.c, this.f18373a.b);
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    /* renamed from: e */
    public com.xunmeng.pinduoduo.notificationbox.g.b b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new com.xunmeng.pinduoduo.notificationbox.g.b(this.f18373a.d, com.xunmeng.pinduoduo.notificationbox.a.b.d(layoutInflater, viewGroup, R.layout.pdd_res_0x7f0c0392, false));
    }
}
