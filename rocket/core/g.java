package com.xunmeng.pinduoduo.rocket.core;

import java.util.Comparator;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g implements Comparator<c> {
    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(c cVar, c cVar2) {
        if (cVar2.j && !cVar.j) {
            return 1;
        }
        if (!cVar2.j && cVar.j) {
            return -1;
        }
        return cVar2.h - cVar.h;
    }
}
