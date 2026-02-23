package com.xunmeng.pinduoduo.lego.v8.f;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.lego.v8.f.a;
import com.xunmeng.pinduoduo.m2.core.ah;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public double[] f16868a;
        public double b;
        public double c;
    }

    public static double[] a(List<HashMap<Parser.Node, Parser.Node>> list, double d, double d2) {
        double[] dArr = new double[16];
        com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr);
        double[] dArr2 = new double[16];
        HashMap hashMap = new HashMap();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            for (Map.Entry entry : ((Map) V.next()).entrySet()) {
                if (((Parser.Node) entry.getKey()).toInt() == 84) {
                    for (Map.Entry<Parser.Node, Parser.Node> entry2 : ((Parser.Node) entry.getValue()).getHashMap().entrySet()) {
                        l.I(hashMap, Integer.valueOf(entry2.getKey().toInt()), Double.valueOf(entry2.getValue().c()));
                    }
                }
            }
        }
        double e = p.e((Double) d(hashMap, 183, Double.valueOf(0.0d)));
        double e2 = p.e((Double) d(hashMap, 184, Double.valueOf(0.0d)));
        double e3 = p.e((Double) d(hashMap, 185, Double.valueOf(0.0d)));
        com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr2);
        com.xunmeng.pinduoduo.lego.v8.f.a.r(dArr2, e, e2, e3);
        com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, dArr2);
        double e4 = p.e((Double) d(hashMap, Integer.valueOf((int) TDnsSourceType.kDSourceProxy), Double.valueOf(d)));
        double[] dArr3 = new double[16];
        com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr3);
        com.xunmeng.pinduoduo.lego.v8.f.a.q(dArr3, e4 - d, p.e((Double) d(hashMap, 257, Double.valueOf(d2))) - d2);
        com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, dArr3);
        double[] d3 = com.xunmeng.pinduoduo.lego.v8.f.a.d(dArr3);
        double e5 = p.e((Double) d(hashMap, 188, Double.valueOf(0.0d)));
        if (e5 != 0.0d) {
            com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr2);
            com.xunmeng.pinduoduo.lego.v8.f.a.s(dArr2, com.xunmeng.pinduoduo.lego.v8.f.a.m(e5));
            com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, dArr2);
        }
        double e6 = p.e((Double) d(hashMap, 189, Double.valueOf(0.0d)));
        if (e6 != 0.0d) {
            com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr2);
            com.xunmeng.pinduoduo.lego.v8.f.a.t(dArr2, com.xunmeng.pinduoduo.lego.v8.f.a.m(e6));
            com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, dArr2);
        }
        double e7 = p.e((Double) d(hashMap, 190, Double.valueOf(0.0d)));
        if (e7 != 0.0d) {
            com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr2);
            com.xunmeng.pinduoduo.lego.v8.f.a.u(dArr2, com.xunmeng.pinduoduo.lego.v8.f.a.m(e7));
            com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, dArr2);
        }
        double e8 = p.e((Double) d(hashMap, 186, Double.valueOf(1.0d)));
        double e9 = p.e((Double) d(hashMap, 187, Double.valueOf(1.0d)));
        com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr2);
        com.xunmeng.pinduoduo.lego.v8.f.a.o(dArr2, e8);
        com.xunmeng.pinduoduo.lego.v8.f.a.p(dArr2, e9);
        com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, dArr2);
        com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, d3);
        return dArr;
    }

    public static double[] b(List<HashMap<ah, ah>> list, double d, double d2) {
        double[] dArr = new double[16];
        com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr);
        double[] dArr2 = new double[16];
        HashMap hashMap = new HashMap();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            for (Map.Entry entry : ((Map) V.next()).entrySet()) {
                if (((ah) entry.getKey()).bt() == 84) {
                    for (Map.Entry<ah, ah> entry2 : ((ah) entry.getValue()).aP().entrySet()) {
                        l.I(hashMap, Integer.valueOf(entry2.getKey().bt()), Double.valueOf(entry2.getValue().br()));
                    }
                }
            }
        }
        double e = p.e((Double) d(hashMap, 183, Double.valueOf(0.0d)));
        double e2 = p.e((Double) d(hashMap, 184, Double.valueOf(0.0d)));
        double e3 = p.e((Double) d(hashMap, 185, Double.valueOf(0.0d)));
        com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr2);
        com.xunmeng.pinduoduo.lego.v8.f.a.r(dArr2, e, e2, e3);
        com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, dArr2);
        double e4 = p.e((Double) d(hashMap, Integer.valueOf((int) TDnsSourceType.kDSourceProxy), Double.valueOf(d)));
        double[] dArr3 = new double[16];
        com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr3);
        com.xunmeng.pinduoduo.lego.v8.f.a.q(dArr3, e4 - d, p.e((Double) d(hashMap, 257, Double.valueOf(d2))) - d2);
        com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, dArr3);
        double[] d3 = com.xunmeng.pinduoduo.lego.v8.f.a.d(dArr3);
        double e5 = p.e((Double) d(hashMap, 188, Double.valueOf(0.0d)));
        if (e5 != 0.0d) {
            com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr2);
            com.xunmeng.pinduoduo.lego.v8.f.a.s(dArr2, com.xunmeng.pinduoduo.lego.v8.f.a.m(e5));
            com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, dArr2);
        }
        double e6 = p.e((Double) d(hashMap, 189, Double.valueOf(0.0d)));
        if (e6 != 0.0d) {
            com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr2);
            com.xunmeng.pinduoduo.lego.v8.f.a.t(dArr2, com.xunmeng.pinduoduo.lego.v8.f.a.m(e6));
            com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, dArr2);
        }
        double e7 = p.e((Double) d(hashMap, 190, Double.valueOf(0.0d)));
        if (e7 != 0.0d) {
            com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr2);
            com.xunmeng.pinduoduo.lego.v8.f.a.u(dArr2, com.xunmeng.pinduoduo.lego.v8.f.a.m(e7));
            com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, dArr2);
        }
        double e8 = p.e((Double) d(hashMap, 186, Double.valueOf(1.0d)));
        double e9 = p.e((Double) d(hashMap, 187, Double.valueOf(1.0d)));
        com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr2);
        com.xunmeng.pinduoduo.lego.v8.f.a.o(dArr2, e8);
        com.xunmeng.pinduoduo.lego.v8.f.a.p(dArr2, e9);
        com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, dArr2);
        com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr, dArr, d3);
        return dArr;
    }

    public static HashMap<Parser.Node, Parser.Node> c(List<a> list) {
        double[] dArr = new double[16];
        com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr);
        for (int i = 0; i < l.u(list); i++) {
            if (i == 0) {
                dArr = ((a) l.y(list, 0)).f16868a;
            } else {
                a aVar = (a) l.y(list, i - 1);
                a aVar2 = (a) l.y(list, i);
                double[] dArr2 = new double[16];
                com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr2);
                com.xunmeng.pinduoduo.lego.v8.f.a.q(dArr2, aVar.b - aVar2.b, aVar.c - aVar2.c);
                double[] d = com.xunmeng.pinduoduo.lego.v8.f.a.d(dArr2);
                double[] dArr3 = new double[16];
                com.xunmeng.pinduoduo.lego.v8.f.a.n(dArr3);
                com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr3, dArr3, dArr2);
                com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr3, dArr3, dArr);
                com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr3, dArr3, d);
                com.xunmeng.pinduoduo.lego.v8.f.a.a(dArr3, dArr3, aVar2.f16868a);
                dArr = dArr3;
            }
        }
        a.C0703a c0703a = new a.C0703a();
        c0703a.f();
        com.xunmeng.pinduoduo.lego.v8.f.a.b(dArr, c0703a);
        HashMap<Parser.Node, Parser.Node> hashMap = new HashMap<>();
        l.K(hashMap, new Parser.Node(183L), new Parser.Node((float) l.e(c0703a.d, 0)));
        l.K(hashMap, new Parser.Node(184L), new Parser.Node((float) l.e(c0703a.d, 1)));
        l.K(hashMap, new Parser.Node(190L), new Parser.Node((float) l.e(c0703a.e, 2)));
        l.K(hashMap, new Parser.Node(188L), new Parser.Node((float) l.e(c0703a.e, 0)));
        l.K(hashMap, new Parser.Node(189L), new Parser.Node((float) l.e(c0703a.e, 1)));
        l.K(hashMap, new Parser.Node(186L), new Parser.Node((float) l.e(c0703a.b, 0)));
        l.K(hashMap, new Parser.Node(187L), new Parser.Node((float) l.e(c0703a.b, 1)));
        return hashMap;
    }

    private static <K, V> V d(Map<K, V> map, K k, V v) {
        V v2 = (V) l.h(map, k);
        if (v2 == null) {
            return v;
        }
        return v2;
    }
}
