package com.xunmeng.pinduoduo.app_lego;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f7510a = new b();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return a.az((Map.Entry) obj, (Map.Entry) obj2);
    }

    private b() {
    }
}
