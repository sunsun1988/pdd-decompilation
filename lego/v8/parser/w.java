package com.xunmeng.pinduoduo.lego.v8.parser;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class w {
    public static TextUtils.TruncateAt a(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return TextUtils.TruncateAt.END;
            }
            return TextUtils.TruncateAt.MIDDLE;
        }
        return TextUtils.TruncateAt.START;
    }
}
