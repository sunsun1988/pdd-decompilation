package com.xunmeng.pinduoduo.express.util;

import android.util.LruCache;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    private static LruCache<String, Pattern> c;

    public static LruCache<String, Pattern> a() {
        if (c == null) {
            c = new LruCache<>(5);
        }
        return c;
    }

    public static Pattern b(String str) {
        Pattern pattern = a().get(str);
        if (pattern == null) {
            Pattern compile = Pattern.compile(str);
            c.put(str, compile);
            return compile;
        }
        return pattern;
    }
}
