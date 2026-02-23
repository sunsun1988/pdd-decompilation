package com.xunmeng.pinduoduo.favbase.n;

import com.xunmeng.pinduoduo.favbase.model.SortModel;
import java.util.Comparator;

/* loaded from: classes4.dex */
public final /* synthetic */ class y implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f15213a = new y();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return x.f((SortModel) obj, (SortModel) obj2);
    }

    private y() {
    }
}
