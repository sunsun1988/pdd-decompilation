package com.xunmeng.pinduoduo.app_mall_video.d;

import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    public static void a(String str) {
        MessageCenter.getInstance().send(new Message0(str));
    }
}
