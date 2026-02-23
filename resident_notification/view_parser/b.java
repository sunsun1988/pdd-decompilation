package com.xunmeng.pinduoduo.resident_notification.view_parser;

import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static Set<Character> b;

    public static boolean a(String str, int i) {
        int i2;
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) > 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1 && i >= 0) {
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
            char charAt = str.charAt(i);
            if (charAt >= 55296 && charAt <= 56319 && (i2 = i + 1) < m) {
                charAt = (char) (((charAt - 55296) * 1024) + 65536 + (str.charAt(i2) - 56320));
            }
            if (b.contains(Character.valueOf(charAt))) {
                return true;
            }
        }
        return false;
    }

    static {
        HashSet hashSet = new HashSet(1801);
        b = hashSet;
        c(hashSet, 127);
        c(b, 169);
        c(b, 174);
        c(b, 8205);
        c(b, 8252);
        c(b, 8265);
        c(b, 8419);
        c(b, 8482);
        c(b, 8505);
        d(b, 8596, 8601);
        d(b, 8617, 8618);
        d(b, 8986, 8987);
        c(b, 9000);
        c(b, 9096);
        c(b, 9167);
        d(b, 9193, 9203);
        d(b, 9208, 9210);
        c(b, 9410);
        d(b, 9642, 9643);
        c(b, 9654);
        c(b, 9664);
        d(b, 9723, 9726);
        d(b, 9728, 9733);
        d(b, 9735, 9746);
        d(b, 9748, 9861);
        d(b, 9872, 9989);
        d(b, 9992, 10002);
        c(b, 10004);
        c(b, 10006);
        c(b, 10013);
        c(b, 10017);
        c(b, 10024);
        d(b, 10035, 10036);
        c(b, 10052);
        c(b, 10055);
        c(b, 10060);
        c(b, 10062);
        d(b, 10067, 10069);
        c(b, 10071);
        d(b, 10083, 10087);
        d(b, 10133, 10135);
        c(b, 10145);
        c(b, 10160);
        c(b, 10175);
        d(b, 10548, 10549);
        d(b, 11013, 11015);
        d(b, 11035, 11036);
        c(b, 11088);
        c(b, 11093);
        c(b, 12336);
        c(b, 12349);
        c(b, 12951);
        c(b, 12953);
        d(b, 61440, 61483);
        d(b, 61488, 61587);
        d(b, 61600, 61614);
        d(b, 61617, 61631);
        d(b, 61633, 61647);
        d(b, 61649, 61685);
        c(b, 61743);
        d(b, 61808, 61809);
        d(b, 61822, 61823);
        c(b, 61838);
        d(b, 61841, 61850);
        d(b, 61926, 61951);
        d(b, 61953, 61954);
        c(b, 61978);
        c(b, 61999);
        d(b, 62002, 62010);
        d(b, 62032, 62033);
        d(b, 62048, 62053);
        d(b, 62208, 62781);
        d(b, 62790, 63055);
        d(b, 63104, 63188);
        d(b, 63200, 63212);
        d(b, 63216, 63225);
        d(b, 63445, 63448);
        d(b, 63760, 63802);
        d(b, 63804, 63806);
        d(b, 63808, 63813);
        d(b, 63815, 63856);
        d(b, 63859, 63862);
        c(b, 63866);
        d(b, 63868, 63906);
        d(b, 63920, 63929);
        d(b, 63936, 63938);
        d(b, 63952, 63999);
        d(b, 64096, 64109);
        d(b, 65038, 65039);
    }

    private static void c(Set<Character> set, int i) {
        if (set == null) {
            return;
        }
        set.add(Character.valueOf((char) i));
    }

    private static void d(Set<Character> set, int i, int i2) {
        if (set == null) {
            return;
        }
        while (i <= i2) {
            c(set, i);
            i++;
        }
    }
}
