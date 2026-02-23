package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward.dialog.a;

import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private Map<String, e> b;

    public e a(int i, int i2) {
        if (i2 != -1) {
            return (e) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b, c(i, i2));
        }
        Map<String, e> map = this.b;
        return (e) com.xunmeng.pinduoduo.aop_defensor.l.h(map, com.pushsdk.a.d + i);
    }

    private String c(int i, int i2) {
        return com.pushsdk.a.d + i + "|" + i2;
    }

    public b() {
        HashMap hashMap = new HashMap();
        this.b = hashMap;
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "0", new o());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, "1", new f());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, "5", new c());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, "53", new d());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, c(0, 0), new d());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, c(0, 2), new d());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, "63", new n());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, "14", new p());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, "64", new g());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, "67", new a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, "71", new m());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, "42", new h());
    }
}
