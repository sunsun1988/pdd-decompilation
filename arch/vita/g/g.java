package com.xunmeng.pinduoduo.arch.vita.g;

import com.xunmeng.pinduoduo.arch.vita.utils.q;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g implements f {
    @Override // com.xunmeng.pinduoduo.arch.vita.g.f
    public void a(long j, long j2, long j3) {
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91409L, q.a("type", "migrateSum").c(), null, null, q.a("totalCount", Long.valueOf(j)).b("oldCount", Long.valueOf(j2)).b("migrateCount", Long.valueOf(j3)).c());
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g.f
    public void b(String str, String str2, String str3, String str4) {
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91409L, q.a("type", "migrateResult").b("compName", str).b("result", str2).b("failType", str4).c(), q.a("version", str3).c(), null, null);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g.f
    public void c(String str, String str2, String str3, String str4) {
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91409L, q.a("type", "update").b("compName", str).b("mode", str2).c(), q.a("oldVersion", str3).b("newVersion", str4).c(), null, null);
    }
}
