package com.xunmeng.pinduoduo.web.j;

import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import java.util.Comparator;

/* loaded from: classes6.dex */
public final /* synthetic */ class k implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f25989a = new k();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int compareTo;
        compareTo = ((LocalComponentInfo) obj).uniqueName.compareTo(((LocalComponentInfo) obj2).uniqueName);
        return compareTo;
    }

    private k() {
    }
}
