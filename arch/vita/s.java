package com.xunmeng.pinduoduo.arch.vita;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes3.dex */
public final /* synthetic */ class s implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f8586a = new s();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return VitaManagerImpl.am((Map.Entry) obj, (Map.Entry) obj2);
    }

    private s() {
    }
}
