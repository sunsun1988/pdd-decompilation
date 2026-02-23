package com.xunmeng.pinduoduo.chat.unifylayer.util;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Size;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static boolean a(Size size) {
        if (size != null && size.getWidth() > 0 && size.getHeight() > 0) {
            return Math.min(size.getWidth(), size.getHeight()) <= 1080 || size.getImage_size() * 1024 < com.xunmeng.pinduoduo.chat.api.a.a.a().f8957a;
        }
        return false;
    }
}
