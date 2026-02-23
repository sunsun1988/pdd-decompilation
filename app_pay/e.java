package com.xunmeng.pinduoduo.app_pay;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<Integer, Integer> f7697a;
    public static final Map<Integer, Integer> b;
    public static final Map<Integer, Integer> c;
    public static final Map<Integer, Integer> d;
    public static final Map<Integer, Integer> e;

    static {
        HashMap hashMap = new HashMap();
        f7697a = hashMap;
        HashMap hashMap2 = new HashMap();
        b = hashMap2;
        HashMap hashMap3 = new HashMap();
        c = hashMap3;
        HashMap hashMap4 = new HashMap();
        d = hashMap4;
        HashMap hashMap5 = new HashMap();
        e = hashMap5;
        l.I(hashMap, 1, 60001);
        l.I(hashMap, 2, 60002);
        l.I(hashMap, 3, 60003);
        l.I(hashMap, 5, 60004);
        l.I(hashMap, 7, 60005);
        l.I(hashMap, 8, 60006);
        l.I(hashMap, 11, 60007);
        l.I(hashMap, 17, 60094);
        l.I(hashMap, 9, 60008);
        l.I(hashMap, 10, 60009);
        l.I(hashMap, 14, 60010);
        l.I(hashMap, 15, 60081);
        l.I(hashMap2, 1, 60011);
        l.I(hashMap2, 2, 60012);
        l.I(hashMap2, 3, 60013);
        l.I(hashMap2, 5, 60014);
        l.I(hashMap2, 7, 60015);
        l.I(hashMap2, 8, 60016);
        l.I(hashMap2, 11, 60017);
        l.I(hashMap2, 17, 60093);
        l.I(hashMap2, 9, 60018);
        l.I(hashMap2, 10, 60019);
        l.I(hashMap2, 14, 60020);
        l.I(hashMap2, 15, 60082);
        l.I(hashMap3, 2, 60021);
        l.I(hashMap3, 3, 60022);
        l.I(hashMap3, 9, 60023);
        l.I(hashMap4, 2, 60024);
        l.I(hashMap4, 3, 60025);
        l.I(hashMap4, 9, 60026);
        l.I(hashMap4, 10, 60027);
        l.I(hashMap5, 2, 60029);
        l.I(hashMap5, 5, 60030);
        l.I(hashMap5, 10, 60031);
        l.I(hashMap5, 12, 60032);
        l.I(hashMap5, 17, 60085);
    }

    public static void f(int i, Map<String, String> map) {
        int i2;
        Integer num = (Integer) l.h(f7697a, Integer.valueOf(i));
        if (num != null) {
            i2 = p.b(num);
        } else {
            i2 = 60000;
        }
        l(i2, "支付取消", map);
    }

    public static void g(int i, Map<String, String> map) {
        int i2;
        Integer num = (Integer) l.h(b, Integer.valueOf(i));
        if (num != null) {
            i2 = p.b(num);
        } else {
            i2 = 60000;
        }
        l(i2, "SDK返回支付失败", map);
    }

    public static void h(int i, Map<String, String> map) {
        int i2;
        Integer num = (Integer) l.h(c, Integer.valueOf(i));
        if (num != null) {
            i2 = p.b(num);
        } else {
            i2 = 60000;
        }
        l(i2, "未安装应用", map);
    }

    public static void i(int i, boolean z, Map<String, String> map) {
        int i2;
        if (z) {
            l(60028, "唤起SDK时参数异常", map);
            return;
        }
        Integer num = (Integer) l.h(d, Integer.valueOf(i));
        if (num != null) {
            i2 = p.b(num);
        } else {
            i2 = 60000;
        }
        l(i2, "唤起SDK失败", map);
    }

    public static void j(int i, Map<String, String> map) {
        int i2;
        Integer num = (Integer) l.h(e, Integer.valueOf(i));
        if (num != null) {
            i2 = p.b(num);
        } else {
            i2 = 60000;
        }
        l(i2, "免密支付失败", map);
    }

    public static void k(int i, String str, Map<String, String> map, PayResultInfo payResultInfo) {
        if (payResultInfo != null && payResultInfo.getPayResult() == 1) {
            l(i, str, map);
        }
    }

    public static void l(int i, String str, Map<String, String> map) {
        com.xunmeng.core.track.api.b f = ITracker.error().e(30084).d(i).f(str);
        if (map != null) {
            f.g(map);
        }
        f.l();
    }
}
