package com.xunmeng.pinduoduo.chat.mallsdk.d;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static String a(String str) {
        if (!TextUtils.isEmpty(str) && l.m(str) > 2) {
            String b = i.b(str, 0, 2);
            return b + "***";
        }
        return str;
    }
}
