package com.xunmeng.pinduoduo.basekit.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class o {
    public static String a(String str) {
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public static Boolean b(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool;
    }

    public static <T> Set<T> c(Set<T> set) {
        if (set == null) {
            return new HashSet();
        }
        return set;
    }

    public static <K, V> Map<K, V> d(Map<K, V> map) {
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    public static <T> List<T> e(List<T> list) {
        if (list == null) {
            return new ArrayList(0);
        }
        return list;
    }
}
