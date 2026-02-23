package com.xunmeng.pinduoduo.goods.d;

import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static String e;
    private static String f;
    private static String g;
    private static String h;

    public static String a() {
        if (e == null) {
            e = ImString.getString((int) R.string.goods_detail_char_full_comma);
        }
        return e;
    }

    public static String b() {
        if (f == null) {
            f = ImString.getString((int) R.string.goods_detail_char_mediate_dot);
        }
        return f;
    }

    public static String c() {
        if (g == null) {
            g = ImString.getString((int) R.string.goods_detail_char_half_colon);
        }
        return g;
    }

    public static String d() {
        if (h == null) {
            h = ImString.getString((int) R.string.goods_detail_char_half_semicolon);
        }
        return h;
    }
}
