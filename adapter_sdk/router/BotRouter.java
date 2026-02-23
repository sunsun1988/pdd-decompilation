package com.xunmeng.pinduoduo.adapter_sdk.router;

import android.net.Uri;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotRouter {
    public static IBotRouter build(Uri uri) {
        return new a(uri);
    }

    public static IBotRouter build(String str) {
        Uri a2;
        if (str == null) {
            a2 = null;
        } else {
            a2 = r.a(str);
        }
        return new a(a2);
    }

    public static boolean hasRoute(String str) {
        return Router.hasRoute(str);
    }
}
