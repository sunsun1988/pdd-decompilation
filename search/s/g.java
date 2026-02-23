package com.xunmeng.pinduoduo.search.s;

import java.util.Comparator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g implements Comparator<com.xunmeng.pinduoduo.search.f.a> {
    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(com.xunmeng.pinduoduo.search.f.a aVar, com.xunmeng.pinduoduo.search.f.a aVar2) {
        if (aVar != null && aVar2 != null) {
            return aVar.e() - aVar2.e();
        }
        return 0;
    }
}
