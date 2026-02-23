package com.xunmeng.pinduoduo.lego.v8.parser;

import com.xunmeng.el.v8.core.Parser;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u {
    public static Boolean a(Parser.Node node) {
        boolean z = true;
        if (node.t == 1) {
            return Boolean.valueOf(node.m);
        }
        if (node.toInt() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static Boolean b(com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        boolean z = true;
        if (ahVar.aF == 1) {
            return Boolean.valueOf(ahVar.aA);
        }
        if (ahVar.bt() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
