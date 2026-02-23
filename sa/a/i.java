package com.xunmeng.pinduoduo.sa.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i implements com.xunmeng.pinduoduo.sensitive_api.m.a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, com.xunmeng.pinduoduo.sensitive_api.m.a> f20057a;

    @Override // com.xunmeng.pinduoduo.sensitive_api.m.a
    public boolean b(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.sensitive_api.m.a aVar = (com.xunmeng.pinduoduo.sensitive_api.m.a) l.h(this.f20057a, str);
        if (aVar != null) {
            return aVar.b(str, str2, str3);
        }
        if (!com.aimi.android.common.build.a.f883a) {
            return false;
        }
        throw new RuntimeException("cannot find Interceptor for permType:" + str);
    }

    public i() {
        HashMap hashMap = new HashMap();
        this.f20057a = hashMap;
        l.I(hashMap, "14", new j());
        l.I(hashMap, "access_album", new a());
        l.I(hashMap, "4", new g());
        l.I(hashMap, "1", new b());
        l.I(hashMap, "5", new e());
        l.I(hashMap, "7", new d());
        l.I(hashMap, "0", new c());
    }
}
