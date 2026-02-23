package com.xunmeng.pinduoduo.arch.config.logic;

import com.xunmeng.basiccomponent.cdn.d;
import com.xunmeng.basiccomponent.cdn.f.e;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.quickcall.f;
import okhttp3.ah;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements com.xunmeng.basiccomponent.cdn.f.a {
    @Override // com.xunmeng.basiccomponent.cdn.f.a
    public byte[] c(String str, e eVar) throws Exception {
        return new byte[0];
    }

    @Override // com.xunmeng.basiccomponent.cdn.f.a
    public ah b(String str, e eVar) throws Exception {
        f v;
        if (eVar != null && eVar.m() != null && eVar.m().size() > 0) {
            v = QuickCall.o(str).p(eVar.m()).L().v(ah.class);
        } else {
            v = QuickCall.o(str).L().v(ah.class);
        }
        if (v == null) {
            return null;
        }
        return v.a();
    }

    @Override // com.xunmeng.basiccomponent.cdn.f.a
    public void e(String str, d.a aVar, com.xunmeng.basiccomponent.cdn.a aVar2) {
        com.xunmeng.basiccomponent.cdn.f.b.a(this, str, aVar, aVar2);
    }

    static {
        com.xunmeng.basiccomponent.cdn.f.b.b();
    }

    @Override // com.xunmeng.basiccomponent.cdn.f.a
    public void d() {
    }

    @Override // com.xunmeng.basiccomponent.cdn.f.a
    public void f() {
    }
}
