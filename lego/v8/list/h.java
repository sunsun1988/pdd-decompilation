package com.xunmeng.pinduoduo.lego.v8.list;

import android.text.TextUtils;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    public static void a(String str, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.dependency.a.g().z(cVar, str);
    }

    public static String b() {
        String uuid = UUID.randomUUID().toString();
        if (!TextUtils.isEmpty(uuid)) {
            String replace = uuid.replace("-", com.pushsdk.a.d);
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(replace) > 10) {
                return com.xunmeng.pinduoduo.aop_defensor.i.b(replace, 0, 10);
            }
            return replace;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%010d", Integer.valueOf(new Random().nextInt(Integer.MAX_VALUE)));
    }
}
