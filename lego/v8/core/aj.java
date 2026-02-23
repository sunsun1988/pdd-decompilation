package com.xunmeng.pinduoduo.lego.v8.core;

import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.e;
import com.xunmeng.pinduoduo.lego.v8.node.Node;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aj {
    private static volatile aj d;

    public static aj a() {
        if (d == null) {
            synchronized (aj.class) {
                if (d == null) {
                    d = new aj();
                }
            }
        }
        return d;
    }

    public com.xunmeng.pinduoduo.lego.v8.component.a b(int i, c cVar, Node node) {
        a.InterfaceC0700a a2 = ag.a(i);
        if (a2 != null) {
            return a2.b(cVar, node);
        }
        return null;
    }

    public com.xunmeng.pinduoduo.lego.v8.component.a c(String str, c cVar, Node node) {
        e.a bi = cVar.bi(str);
        if (bi != null) {
            return bi.b(cVar, node);
        }
        return null;
    }

    private aj() {
    }
}
