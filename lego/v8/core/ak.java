package com.xunmeng.pinduoduo.lego.v8.core;

import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface ak {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements ak {
        private Map<String, Long> d = new HashMap();
        private Map<String, Long> e = new HashMap();

        @Override // com.xunmeng.pinduoduo.lego.v8.core.ak
        public void a(String str, String str2, boolean z) {
            Map<String, Long> map;
            long j;
            if (z) {
                map = this.e;
            } else {
                map = this.d;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.h(map, str2) != null) {
                j = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str2));
            } else {
                j = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, str2, Long.valueOf(j + 1));
        }

        @Override // com.xunmeng.pinduoduo.lego.v8.core.ak
        public Map<String, Long> b() {
            return this.d;
        }

        @Override // com.xunmeng.pinduoduo.lego.v8.core.ak
        public Map<String, Long> c() {
            return this.e;
        }
    }

    void a(String str, String str2, boolean z);

    Map<String, Long> b();

    Map<String, Long> c();
}
