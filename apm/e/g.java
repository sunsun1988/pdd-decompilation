package com.xunmeng.pinduoduo.apm.e;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g implements com.xunmeng.pinduoduo.apm.common.b.f {
    public static com.android.efix.a e;
    public static final g f = new g();

    @Override // com.xunmeng.pinduoduo.apm.common.b.f
    public boolean a(StringBuilder sb) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{sb}, this, e, false, 3220);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!d.x().D()) {
            d.x().G("looper_monitor_not_init", null);
            return false;
        }
        sb.append(d.x().v(true));
        return true;
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.f
    public boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, e, false, 3222);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return d.x().B();
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.f
    public String c(String str, long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Long(j)}, this, e, false, 3225);
        if (c.f1422a) {
            return (String) c.b;
        }
        return d.x().w(str, j);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.f
    public void d(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, e, false, 3226).f1422a) {
            return;
        }
        d.x().G(str, str2);
    }
}
