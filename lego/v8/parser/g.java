package com.xunmeng.pinduoduo.lego.v8.parser;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    public static TabGravity a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return TabGravity.CENTER;
                }
                throw com.xunmeng.el.v8.function.d.c("TabGravityParser", "Unknown enum value: " + i);
            }
            return TabGravity.TOP;
        }
        return TabGravity.BOTTOM;
    }
}
