package com.xunmeng.pinduoduo.lego.v8.parser;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l {
    public static WordBreak a(int i) {
        if (i != 0) {
            if (i == 1) {
                return WordBreak.BREAK_ALL;
            }
            throw com.xunmeng.el.v8.function.d.c("WordBreakParser", "Unknown enum value: " + i);
        }
        return WordBreak.BREAK_WORD;
    }
}
