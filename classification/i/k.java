package com.xunmeng.pinduoduo.classification.i;

import com.xunmeng.pinduoduo.classification.entity.PrimaryClassification;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k extends Trackable<PrimaryClassification> {
    private int b;

    public k(PrimaryClassification primaryClassification, int i, String str) {
        super(primaryClassification, str);
        this.b = i;
    }

    public int a() {
        return this.b;
    }
}
