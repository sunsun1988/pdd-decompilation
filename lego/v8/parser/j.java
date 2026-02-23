package com.xunmeng.pinduoduo.lego.v8.parser;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    public static TimingFunction a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return TimingFunction.EASE;
                    }
                    throw com.xunmeng.el.v8.function.d.c("TimingFunctionParser", "Unknown enum value: " + i);
                }
                return TimingFunction.EASE_OUT;
            }
            return TimingFunction.EASE_IN;
        }
        return TimingFunction.LINEAR;
    }
}
