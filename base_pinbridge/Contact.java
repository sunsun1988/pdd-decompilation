package com.xunmeng.pinduoduo.base_pinbridge;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class Contact implements Serializable {
    public String mobile;
    public String name;

    public String getMd5() {
        String str = this.mobile;
        if (l.m(str) > 4) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, l.m(str) - 4);
        }
        String c = com.xunmeng.pinduoduo.web_util.d.c(com.xunmeng.pinduoduo.aop_defensor.h.h("%s@%s", this.name, str));
        if (l.m(c) == 32) {
            return com.xunmeng.pinduoduo.aop_defensor.i.b(c, 12, 20);
        }
        return c;
    }

    public Contact(String str, String str2) {
        this.name = str;
        this.mobile = str2;
    }
}
