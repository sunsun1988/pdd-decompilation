package com.xunmeng.pinduoduo.web.j;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes6.dex */
public final /* synthetic */ class j implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f25988a = new j();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return h.v((Map.Entry) obj, (Map.Entry) obj2);
    }

    private j() {
    }
}
