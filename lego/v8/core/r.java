package com.xunmeng.pinduoduo.lego.v8.core;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.el.v8.function.Functions;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r implements ab {
    private final com.xunmeng.pinduoduo.mmkv.a f;

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ab
    public String a(int i) {
        String[] i2 = this.f.i();
        if (i2 != null && i >= 0 && i < i2.length) {
            return i2[i];
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ab
    public String b(String str) {
        if (!this.f.contains(str)) {
            return null;
        }
        return this.f.getString(str, null);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ab
    public void c(String str, String str2) {
        this.f.edit().putString(str, str2).apply();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ab
    public void d(String str) {
        this.f.edit().remove(str).apply();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ab
    public void e() {
        this.f.edit().clear().apply();
    }

    public r(c cVar) {
        String node = Functions.M(Arrays.asList(Functions.fE(null, cVar.cf().c, cVar), new Parser.Node("origin")), cVar.cf().c, cVar).toString();
        String str = "lego_localStorage_" + node.replace("/", "_").replace(":", "_");
        this.f = com.xunmeng.pinduoduo.ag.a.a(str, "Lego");
        PLog.logI("LegoV8.storage", "mmkv module id: " + str, "0");
    }
}
