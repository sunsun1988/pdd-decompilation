package com.xunmeng.pinduoduo.address.lbs.location;

import android.util.Pair;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final /* synthetic */ class k implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f6159a = new k();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int l;
        l = j.l((Pair) obj, (Pair) obj2);
        return l;
    }

    private k() {
    }
}
