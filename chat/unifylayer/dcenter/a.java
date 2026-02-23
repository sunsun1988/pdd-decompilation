package com.xunmeng.pinduoduo.chat.unifylayer.dcenter;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.o;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.chat.api.foundation.a {
    private volatile Map<String, x> d = new ConcurrentHashMap();
    private volatile Map<String, t> e = new ConcurrentHashMap();

    public synchronized x b(String str) {
        x bVar;
        if (this.d.containsKey(str)) {
            return (x) l.h(this.d, str);
        }
        if (com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(str))) {
            bVar = new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.b(str);
        } else {
            bVar = new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.b(str);
        }
        l.I(this.d, str, bVar);
        return bVar;
    }

    public synchronized t c(String str) {
        t aVar;
        if (this.e.containsKey(str)) {
            return (t) l.h(this.e, str);
        }
        int g = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(str);
        if (com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().c(g)) {
            aVar = new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.a(str);
        } else if (g == 8) {
            aVar = new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.a(str);
        } else {
            aVar = new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a(str);
        }
        l.I(this.e, str, aVar);
        return aVar;
    }

    public static a a() {
        return (a) o.a(a.class);
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void l() {
        super.l();
    }
}
