package com.xunmeng.pinduoduo.notificationbox.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.notificationbox.c.ao;
import com.xunmeng.pinduoduo.notificationbox.c.ap;
import com.xunmeng.pinduoduo.notificationbox.c.aq;
import com.xunmeng.pinduoduo.notificationbox.c.bb;
import com.xunmeng.pinduoduo.notificationbox.c.bc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18375a;
    private Map<Integer, a> e = new HashMap();

    public void b() {
        if (com.android.efix.d.c(new Object[0], this, f18375a, false, 10017).f1422a) {
            return;
        }
        l.I(this.e, 4, new bb());
        l.I(this.e, 5, new com.xunmeng.pinduoduo.notificationbox.c.a());
        l.I(this.e, 13, new ao());
        l.I(this.e, 20, new ap());
        l.I(this.e, 14, new aq());
        l.I(this.e, 16, new bc());
        l.I(this.e, 0, new com.xunmeng.pinduoduo.notificationbox.c.b(0));
        l.I(this.e, 1, new com.xunmeng.pinduoduo.notificationbox.c.b(1));
        l.I(this.e, 3, new com.xunmeng.pinduoduo.notificationbox.c.b(3));
        l.I(this.e, 6, new com.xunmeng.pinduoduo.notificationbox.c.b(6));
        l.I(this.e, 17, new com.xunmeng.pinduoduo.notificationbox.c.b(17, false));
        l.I(this.e, 18, new com.xunmeng.pinduoduo.notificationbox.c.e());
        l.I(this.e, 19, new com.xunmeng.pinduoduo.notificationbox.c.c(19));
    }

    public List<a> c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18375a, false, 10018);
        if (c.f1422a) {
            return (List) c.b;
        }
        return new ArrayList(this.e.values());
    }

    public a d(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18375a, false, 10019);
        if (c.f1422a) {
            return (a) c.b;
        }
        return (a) l.h(this.e, Integer.valueOf(i));
    }
}
