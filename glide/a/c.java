package com.xunmeng.pinduoduo.glide.a;

import android.util.Pair;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements com.xunmeng.basiccomponent.cdn.f.c {
    @Override // com.xunmeng.basiccomponent.cdn.f.c
    public com.xunmeng.basiccomponent.cdn.f.a b() {
        String str;
        if (com.xunmeng.pinduoduo.glide.config.c.c().h()) {
            Pair<com.xunmeng.basiccomponent.cdn.f.a, String> u = com.xunmeng.pinduoduo.glide.e.a.u();
            if (u != null && u.first != null) {
                return (com.xunmeng.basiccomponent.cdn.f.a) u.first;
            }
            if (u != null && u.second != null) {
                str = (String) u.second;
                return new com.xunmeng.pinduoduo.glide.b.f(str);
            }
        }
        str = "okhttp_for_pnet_no_hit_gray";
        return new com.xunmeng.pinduoduo.glide.b.f(str);
    }
}
