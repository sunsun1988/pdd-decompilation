package com.xunmeng.pinduoduo.comment.m;

import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends Trackable<String> {
    private final String c;
    private final String d;

    public b(String str, String str2) {
        super(str + "_" + str2);
        this.c = str2;
        this.d = str;
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.d;
    }
}
