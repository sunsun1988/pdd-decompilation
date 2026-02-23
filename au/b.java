package com.xunmeng.pinduoduo.au;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static boolean d;
    private static final ArrayList<a> e = new ArrayList<>();

    public static void a(a aVar) {
        ArrayList<a> arrayList = e;
        synchronized (arrayList) {
            arrayList.add(aVar);
        }
    }

    public static void b(a aVar) {
        ArrayList<a> arrayList = e;
        synchronized (arrayList) {
            arrayList.remove(aVar);
        }
    }

    public static void c(boolean z) {
        if (d) {
            return;
        }
        d = true;
        g(z);
    }

    private static ArrayList<a> f() {
        ArrayList<a> arrayList;
        ArrayList<a> arrayList2 = e;
        synchronized (arrayList2) {
            arrayList = new ArrayList<>(arrayList2);
        }
        return arrayList;
    }

    private static void g(boolean z) {
        Iterator W = l.W(f());
        while (W.hasNext()) {
            ((a) W.next()).a(z);
        }
    }
}
