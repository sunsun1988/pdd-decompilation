package com.xunmeng.pinduoduo.lego.v8.parser;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static Orientation a(int i) {
        if (i != 0) {
            if (i == 1) {
                return Orientation.H;
            }
            throw com.xunmeng.el.v8.function.d.c("OrientationParser", "Unknown enum value: " + i);
        }
        return Orientation.V;
    }
}
