package com.xunmeng.pinduoduo.notificationbox.entity;

import java.util.Comparator;

/* loaded from: classes5.dex */
public final /* synthetic */ class c implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f18468a = new c();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return NotificationItem.lambda$getComparator$0$NotificationItem((NotificationItem) obj, (NotificationItem) obj2);
    }

    private c() {
    }
}
