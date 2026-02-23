package com.xunmeng.pinduoduo.process_stats;

import com.xunmeng.pdd_av_foundation.pddimagekit_android.utils.e$$ExternalSynthetic0;
import java.util.Comparator;

/* loaded from: classes5.dex */
public final /* synthetic */ class d implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f19578a = new d();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int m0;
        m0 = e$$ExternalSynthetic0.m0(((TaskRecord) obj2).times, ((TaskRecord) obj).times);
        return m0;
    }

    private d() {
    }
}
