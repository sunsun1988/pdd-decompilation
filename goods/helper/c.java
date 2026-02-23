package com.xunmeng.pinduoduo.goods.helper;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15884a = null;
    public static String b = "SHOWN_GOODS_NAME_TAG_TIPS_";
    public static String c = "BACK_KEEP_DIALOG_TIME";
    public static String d = "RETAIN_POP_SHOWN_TIMES";
    private static c p;

    public static c e() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f15884a, true, 7523);
        if (c2.f1422a) {
            return (c) c2.b;
        }
        if (p == null) {
            synchronized (c.class) {
                if (p == null) {
                    p = new c(new MMKVCompat.a(MMKVModuleSource.Goods, "goods_pdd_config").f());
                }
            }
        }
        return p;
    }

    public void f(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f15884a, false, 7536).f1422a) {
            return;
        }
        edit().putBoolean("show_prescription_pop", z).apply();
    }

    public String g() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f15884a, false, 21959);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return getString("show_go_front_tip", com.pushsdk.a.d);
    }

    public void h(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f15884a, false, 21960).f1422a) {
            return;
        }
        edit().putString("show_go_front_tip", str);
    }

    public boolean i() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f15884a, false, 7544);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return getBoolean("show_moments_education_tip", false);
    }

    public void j(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f15884a, false, 7548).f1422a) {
            return;
        }
        edit().putBoolean("show_moments_education_tip", z).apply();
    }

    public boolean k() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f15884a, false, 7551);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return getBoolean("is_close_bubble", false);
    }

    public void l(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f15884a, false, 7555).f1422a) {
            return;
        }
        edit().putInt(d, i).apply();
    }

    public int m() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f15884a, false, 7571);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        return getInt(d, 0);
    }

    public void n(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f15884a, false, 7574).f1422a) {
            return;
        }
        edit().putLong(c, j).apply();
    }

    public long o() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f15884a, false, 7576);
        if (c2.f1422a) {
            return ((Long) c2.b).longValue();
        }
        return getLong(c, 0L);
    }

    private c(com.xunmeng.pinduoduo.mmkv.a aVar) {
        super(aVar);
    }
}
