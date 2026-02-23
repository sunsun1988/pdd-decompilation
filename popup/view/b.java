package com.xunmeng.pinduoduo.popup.view;

import java.util.Comparator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements Comparator<a> {
    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(a aVar, a aVar2) {
        if (aVar.getDisplayType() == 1 && aVar2.getDisplayType() == 0) {
            return -1;
        }
        if (aVar.getDisplayType() == 0 && aVar2.getDisplayType() == 1) {
            return 1;
        }
        return aVar.getPriority() - aVar2.getPriority();
    }
}
