package com.xunmeng.pinduoduo.notificationbox.c;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ap extends com.xunmeng.pinduoduo.notificationbox.a.a<com.xunmeng.pinduoduo.notificationbox.g.ab> {
    public static com.android.efix.a e;

    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    /* renamed from: f */
    public com.xunmeng.pinduoduo.notificationbox.g.ab b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup}, this, e, false, 10041);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.notificationbox.g.ab) c.b;
        }
        return new com.xunmeng.pinduoduo.notificationbox.g.ab(this.f18373a.d, com.xunmeng.pinduoduo.notificationbox.a.b.d(layoutInflater, viewGroup, R.layout.pdd_res_0x7f0c0392, false));
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    /* renamed from: g */
    public void c(com.xunmeng.pinduoduo.notificationbox.g.ab abVar, NotificationItem notificationItem) {
        if (com.android.efix.d.c(new Object[]{abVar, notificationItem}, this, e, false, 10042).f1422a) {
            return;
        }
        abVar.t(notificationItem, this.f18373a.c, this.f18373a.b);
    }
}
