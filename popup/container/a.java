package com.xunmeng.pinduoduo.popup.container;

import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private final UniPopupContainer c;
    private final List<l> d = new ArrayList();

    public a(UniPopupContainer uniPopupContainer, int[] iArr) {
        this.c = uniPopupContainer;
        for (int i : iArr) {
            l lVar = new l("FloatHighLayerVisibilityController", 1, o.f(i));
            lVar.r(Integer.MAX_VALUE);
            this.d.add(lVar);
        }
    }

    public UniPopupContainer a() {
        return this.c;
    }

    public List<l> b() {
        return this.d;
    }
}
