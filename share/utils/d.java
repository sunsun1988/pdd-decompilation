package com.xunmeng.pinduoduo.share.utils;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.share.aj;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    public static void c(aj ajVar) {
        Message0 message0 = new Message0("onShareResult");
        message0.put("payload", JSONFormatUtils.toJson(ajVar));
        MessageCenter.getInstance().send(message0);
    }

    public static aj d(Message0 message0) {
        aj ajVar;
        try {
            ajVar = (aj) JSONFormatUtils.fromJson(message0.payload.getString("payload"), aj.class);
        } catch (Exception e) {
            Logger.e("AppShare.ShareEventUtil", e);
            ajVar = null;
        }
        if (ajVar == null) {
            return aj.h(1);
        }
        return ajVar;
    }

    public static void a(MessageReceiver messageReceiver) {
        MessageCenter.getInstance().register(messageReceiver, "onShareResult");
    }

    public static void b(MessageReceiver messageReceiver) {
        MessageCenter.getInstance().unregister(messageReceiver, "onShareResult");
    }
}
