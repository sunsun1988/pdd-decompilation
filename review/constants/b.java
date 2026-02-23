package com.xunmeng.pinduoduo.review.constants;

import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static String c;
    private static String d;

    public static String a() {
        if (c == null) {
            c = ImString.getString((int) R.string.app_review_char_full_comma);
        }
        return c;
    }

    public static String b() {
        if (d == null) {
            d = ImString.getString((int) R.string.app_review_char_full_colon);
        }
        return d;
    }
}
