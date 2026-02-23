package com.xunmeng.pinduoduo.share.web;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class s {
    public static int a() {
        int i;
        try {
            i = Integer.parseInt(com.xunmeng.pinduoduo.apollo.a.l().y("share.async_image_timeout", "5"));
        } catch (Exception e) {
            Logger.e("AppShare.WebShareConfig", e);
            i = 5;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074SK\u0005\u0007%d", "0", Integer.valueOf(i));
        return i;
    }
}
