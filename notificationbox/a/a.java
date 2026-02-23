package com.xunmeng.pinduoduo.notificationbox.a;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.notificationbox.a.b;
import com.xunmeng.pinduoduo.notificationbox.au;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a<VH extends b> {

    /* renamed from: a  reason: collision with root package name */
    public au f18373a;

    public abstract VH b(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public abstract void c(VH vh, NotificationItem notificationItem);

    public int d(NotificationItem notificationItem, i iVar) {
        return -1;
    }
}
