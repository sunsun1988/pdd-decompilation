package com.xunmeng.pinduoduo.web.modules.api_pre_request;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static String e() {
        return System.currentTimeMillis() + com.pushsdk.a.d;
    }

    public static String a() {
        return com.aimi.android.common.auth.b.g();
    }

    public static String b() {
        return com.aimi.android.common.auth.b.f();
    }

    public static String c() {
        return com.xunmeng.pinduoduo.basekit.a.b.b().e();
    }

    public static String d() {
        String uuid = UUID.randomUUID().toString();
        if (!TextUtils.isEmpty(uuid)) {
            String replace = uuid.replace("-", com.pushsdk.a.d);
            if (l.m(replace) > 10) {
                return com.xunmeng.pinduoduo.aop_defensor.i.b(replace, 0, 10);
            }
            return replace;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%010d", Integer.valueOf(new Random().nextInt(Integer.MAX_VALUE)));
    }
}
