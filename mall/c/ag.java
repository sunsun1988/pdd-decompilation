package com.xunmeng.pinduoduo.mall.c;

import com.xunmeng.core.ab.AbTest;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ag {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17441a;
    private static AtomicInteger i = new AtomicInteger(0);
    private static boolean j = false;
    private static boolean k = false;
    private static boolean l = false;
    private static boolean m = false;
    private static boolean n = false;

    public static void b() {
        if (com.android.efix.d.c(new Object[0], null, f17441a, true, 9138).f1422a) {
            return;
        }
        if (i.get() == 0) {
            j = AbTest.isTrue("ab_mall_enable_lego_order_list_6690", true);
            k = AbTest.isTrue("ab_mall_multi_page_offset_6750", true);
            l = AbTest.isTrue("ab_mall_enable_mmkv_opt_6870", false);
            m = AbTest.isTrue("ab_mall_new_model_get_instance_6880", true);
            n = AbTest.isTrue("ab_mall_new_style_7000", true);
        }
        i.getAndIncrement();
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f17441a, true, 9142);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i.get() > 0) {
            return k;
        }
        return false;
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f17441a, true, 9147);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i.get() > 0) {
            return j;
        }
        return false;
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f17441a, true, 9153);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i.get() > 0) {
            return l;
        }
        return false;
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f17441a, true, 9168);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i.get() > 0) {
            return m;
        }
        return false;
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f17441a, true, 9171);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i.get() > 0) {
            return n;
        }
        return false;
    }

    public static void h() {
        if (com.android.efix.d.c(new Object[0], null, f17441a, true, 9173).f1422a) {
            return;
        }
        i.decrementAndGet();
        if (i.get() == 0) {
            j = false;
            k = false;
            l = false;
            m = false;
            n = false;
        }
    }
}
