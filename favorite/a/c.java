package com.xunmeng.pinduoduo.favorite.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static int d(int i, int i2) {
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            if (i != 3) {
                return i2;
            }
            return 0;
        }
        return 2;
    }

    public static int e(int i, int i2) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return i2;
                }
                return 8;
            }
            return 3;
        }
        return 1;
    }

    public static String a(int i, String str) {
        if (i != 0) {
            if (i != 1) {
                return str;
            }
            return "favorite_mall_update_time";
        }
        return "favorite_goods_update_time";
    }

    public static String b(int i, String str, String str2, Map<String, String> map) {
        String str3;
        if (i != 0) {
            if (i != 1) {
                return str2;
            }
            return com.xunmeng.pinduoduo.t.a.s(str);
        } else if (a.a()) {
            String str4 = com.pushsdk.a.d;
            if (map != null) {
                str4 = StringUtil.getNonNullString((String) l.h(map, "page_sn"));
                str3 = StringUtil.getNonNullString((String) l.h(map, "page_el_sn"));
            } else {
                str3 = com.pushsdk.a.d;
            }
            return b.a(str, str4, str3);
        } else {
            return com.xunmeng.pinduoduo.t.a.f(str);
        }
    }

    public static String c(int i, String str) {
        if (i != 0) {
            if (i != 1) {
                return str;
            }
            return "mall_id";
        }
        return "goods_id";
    }

    public static int f(int i, int i2) {
        if (i != 0) {
            if (i == 1) {
                return 2;
            }
            if (i != 2) {
                return i2;
            }
            return 7;
        }
        return 0;
    }

    public static String g(int i, String str, String str2) {
        if (i != 0) {
            if (i != 1) {
                return str2;
            }
            return com.xunmeng.pinduoduo.t.a.e(str);
        }
        return com.xunmeng.pinduoduo.t.a.d(str);
    }
}
