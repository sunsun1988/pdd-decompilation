package com.xunmeng.pinduoduo.comment.model;

import com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCEffect.filter.FilterModel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends FilterModel {
    private String d;

    public static d c() {
        return new d(com.pushsdk.a.d, -1, com.pushsdk.a.d);
    }

    public void b(String str) {
        this.d = str;
    }

    public d() {
    }

    public String a() {
        return this.d;
    }

    public d(String str, int i) {
        super(str, i);
    }

    public d(String str, int i, String str2) {
        super(str, i, str2);
    }
}
