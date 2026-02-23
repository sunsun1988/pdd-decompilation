package com.xunmeng.pinduoduo.fastjs.autodowngrade;

import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import java.util.Comparator;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f14901a = new b();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return a.f((ExceptionBean) obj, (ExceptionBean) obj2);
    }

    private b() {
    }
}
