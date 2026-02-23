package com.xunmeng.pinduoduo.arch.vita.k;

import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.b;
import com.xunmeng.pinduoduo.arch.vita.n.m;
import com.xunmeng.pinduoduo.arch.vita.n.t;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b implements t {
    private com.xunmeng.pinduoduo.arch.vita.b d;
    private m e;
    private Map<String, a> f = new HashMap();

    private void g() {
        com.xunmeng.pinduoduo.arch.vita.b bVar = this.d;
        if (bVar == null) {
            return;
        }
        String b = bVar.b("component.version_control", "{}");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Bo\u0005\u0007%s", "0", b);
        Map<String, a> map = (Map) JSONFormatUtils.c(b, new TypeToken<Map<String, a>>() { // from class: com.xunmeng.pinduoduo.arch.vita.k.b_2$1
        });
        if (map != null) {
            this.f = map;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Bp\u0005\u0007%s", "0", map);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.t
    public boolean a(String str, String str2) {
        return b(str, str2, com.aimi.android.common.build.a.h);
    }

    public boolean b(String str, String str2, String str3) {
        a aVar = (a) l.h(this.f, str);
        if (aVar != null) {
            boolean b = aVar.b(str2, str3);
            if (!b) {
                this.e.d(str, 33);
            }
            return b;
        }
        return true;
    }

    public b(com.xunmeng.pinduoduo.arch.vita.b bVar, m mVar) {
        if (bVar == null) {
            return;
        }
        this.d = bVar;
        this.e = mVar;
        g();
        this.d.e("component.version_control", false, new b.a(this) { // from class: com.xunmeng.pinduoduo.arch.vita.k.c
            private final b b;

            @Override // com.xunmeng.pinduoduo.arch.vita.b.a
            public void a(String str, String str2) {
                this.b.c(str, str2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str, String str2) {
        g();
    }
}
