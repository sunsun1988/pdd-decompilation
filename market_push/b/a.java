package com.xunmeng.pinduoduo.market_push.b;

import com.xunmeng.core.log.Logger;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.market_push.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static class C0735a implements com.xunmeng.pinduoduo.market_push.c.a {
        private String e;
        private String f;
        private String g;

        @Override // com.xunmeng.pinduoduo.market_push.c.a
        public void a() {
            b(null);
        }

        @Override // com.xunmeng.pinduoduo.market_push.c.a
        public void c(String str) {
            d(str, null);
        }

        public void b(Map<String, String> map) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Zu", "0");
        }

        public void d(String str, Map<String, String> map) {
            Logger.logI("iceMsgH", "failMsg " + str, "0");
        }

        public C0735a(com.xunmeng.pinduoduo.market_push.a.a aVar) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.e = aVar.f;
            this.f = aVar.f18112a;
            this.g = aVar.b;
        }
    }

    public static com.xunmeng.pinduoduo.market_push.c.a a(com.xunmeng.pinduoduo.market_push.a.a aVar) {
        return new C0735a(aVar);
    }
}
