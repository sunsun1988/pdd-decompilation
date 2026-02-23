package com.xunmeng.pinduoduo.fastjs.utils;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    public static byte[] a(FastJsWebView fastJsWebView, String str) {
        if (!TextUtils.isEmpty(str) && fastJsWebView != null) {
            return fastJsWebView.Q(str);
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00073sn", "0");
        return null;
    }
}
