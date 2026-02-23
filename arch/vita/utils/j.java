package com.xunmeng.pinduoduo.arch.vita.utils;

import java.util.Collection;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j {
    public static String a(Collection<String> collection, String str) {
        if (collection != null && collection.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (String str2 : collection) {
                sb.append(",");
                sb.append(str2);
            }
            return sb.substring(com.xunmeng.pinduoduo.aop_defensor.l.m(","));
        }
        return str;
    }
}
