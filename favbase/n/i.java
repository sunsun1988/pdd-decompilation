package com.xunmeng.pinduoduo.favbase.n;

import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15200a;
    private com.xunmeng.pinduoduo.mmkv.a f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final i f15201a = new i();
    }

    public static void b(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, null, f15200a, true, 6668).f1422a) {
            return;
        }
        g().h().putLong("KEY_YELLOW_HOLDER_TOAST_SHOW_TIME", j);
    }

    public static long c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15200a, true, 6671);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return g().h().e("KEY_YELLOW_HOLDER_TOAST_SHOW_TIME");
    }

    public static void d(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, null, f15200a, true, 6673).f1422a) {
            return;
        }
        String j2 = j(j);
        g().h().putInt(j2, g().h().d(j2) + 1);
    }

    public static boolean e(long j, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j), new Integer(i)}, null, f15200a, true, 6676);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        long d = g().h().d(j(j));
        if (d == 0) {
            i();
        }
        if (d >= i) {
            return false;
        }
        return true;
    }

    private com.xunmeng.pinduoduo.mmkv.a h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15200a, false, 6663);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.mmkv.a) c.b;
        }
        if (this.f == null) {
            this.f = new MMKVCompat.a(MMKVModuleSource.HX, "app_goods_favorite").e().f();
        }
        return this.f;
    }

    private static void i() {
        String[] i;
        if (!com.android.efix.d.c(new Object[0], null, f15200a, true, 6680).f1422a && (i = g().h().i()) != null && i.length != 0) {
            for (String str : i) {
                if (str.contains("KEY_GO_GOODS_DETAIL_OPEN_SKU_COUNT_")) {
                    g().h().remove(str);
                }
            }
        }
    }

    private static String j(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, null, f15200a, true, 6684);
        if (c.f1422a) {
            return (String) c.b;
        }
        int day = DateUtil.getDay(j);
        return "KEY_GO_GOODS_DETAIL_OPEN_SKU_COUNT_" + com.aimi.android.common.auth.b.g() + "_" + day;
    }

    private i() {
    }

    private static i g() {
        return a.f15201a;
    }
}
