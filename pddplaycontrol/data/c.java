package com.xunmeng.pinduoduo.pddplaycontrol.data;

import java.util.Comparator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final /* synthetic */ class c implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f19025a = new c();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return b.X((LivePlayUrlEntity) obj, (LivePlayUrlEntity) obj2);
    }

    private c() {
    }
}
