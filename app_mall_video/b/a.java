package com.xunmeng.pinduoduo.app_mall_video.b;

import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static void a() {
        b(-1);
    }

    public static void b(int i) {
        Message0 message0 = new Message0("MESSAGE_BROWSER_VIDEO_START");
        message0.put("identify", Integer.valueOf(i));
        MessageCenter.getInstance().send(message0);
    }

    public static void c(String str) {
        Message0 message0 = new Message0(str);
        message0.put("release_time", Long.valueOf(System.currentTimeMillis()));
        MessageCenter.getInstance().send(message0);
    }
}
