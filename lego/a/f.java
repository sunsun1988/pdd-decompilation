package com.xunmeng.pinduoduo.lego.a;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public String f16740a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public boolean h;

    public void i(int i, String str) {
        switch (i) {
            case 0:
                this.f16740a = str;
                return;
            case 1:
                this.b = str;
                return;
            case 2:
                this.c = str;
                return;
            case 3:
                this.d = str;
                return;
            case 4:
                this.e = str;
                return;
            case 5:
                this.f = str;
                return;
            case 6:
                this.h = l.R("1", str);
                return;
            case 7:
                this.g = str;
                return;
            default:
                com.xunmeng.pinduoduo.lego.log.d.b("M2Bundle", "unknown key" + i);
                return;
        }
    }
}
