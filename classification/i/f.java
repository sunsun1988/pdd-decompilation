package com.xunmeng.pinduoduo.classification.i;

import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends Trackable<com.xunmeng.pinduoduo.classification.entity.i> {
    private int d;
    private String e;

    public f(com.xunmeng.pinduoduo.classification.entity.i iVar, String str, int i) {
        super(iVar, str);
        this.d = i;
    }

    public void c(String str) {
        this.e = str;
    }

    public int a() {
        return this.d;
    }

    public String b() {
        return this.e;
    }
}
