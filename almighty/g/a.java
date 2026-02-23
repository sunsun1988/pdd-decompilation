package com.xunmeng.pinduoduo.almighty.g;

import com.xunmeng.almighty.l.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.almighty.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private static class C0340a implements com.xunmeng.almighty.jsapi.b.a {
        private final Map<String, Integer> b;

        C0340a(Map<String, Integer> map) {
            HashMap hashMap = new HashMap();
            this.b = hashMap;
            if (map != null && !map.isEmpty()) {
                hashMap.putAll(map);
            }
        }

        @Override // com.xunmeng.almighty.jsapi.b.a
        public boolean a(String str) {
            Integer num;
            if (i.a(str) || (num = (Integer) l.h(this.b, str)) == null || p.b(num) == 0) {
                return false;
            }
            return true;
        }
    }

    public static com.xunmeng.almighty.jsapi.b.a a(String str) {
        return new C0340a(com.xunmeng.d.a.a.a.a(str));
    }
}
