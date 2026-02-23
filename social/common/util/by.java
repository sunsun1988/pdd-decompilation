package com.xunmeng.pinduoduo.social.common.util;

import android.content.Context;
import android.graphics.Typeface;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class by {
    public static Typeface a(Context context) {
        Typeface b = com.xunmeng.pinduoduo.basekit.util.k.a(context).b();
        if (b == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000750F", "0");
            return Typeface.createFromAsset(context.getAssets(), "iconfont/iconfont.ttf");
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000751h", "0");
        return b;
    }
}
