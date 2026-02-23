package com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.SyncDataItem;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.IMsgArriveService;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static volatile boolean b;
    private static volatile boolean c;

    public static void a(SyncDataItem syncDataItem) {
        if (syncDataItem != null) {
            d();
        }
        if (syncDataItem != null && syncDataItem.seq_type != 1 && syncDataItem.seq_type != 100 && syncDataItem.seq_type != 101) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.c("InitModuleOnMsgArrive", "initByMsgArrive, data " + syncDataItem.toString());
            e();
        }
    }

    private static void d() {
        if (b) {
            return;
        }
        b = true;
        try {
            ((IMsgArriveService) Router.build("route_app_mallchat_msg_arrive_service").getModuleService(IMsgArriveService.class)).onMsgArrive();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.d("InitModuleOnMsgArrive", "InitModuleOnMsgArrive onMallChatMsgArrive Exception " + l.s(e));
        }
    }

    private static void e() {
        if (c) {
            return;
        }
        c = true;
        try {
            ((IMsgArriveService) Router.build("route_app_datasdk_msg_arrive_service").getModuleService(IMsgArriveService.class)).onMsgArrive();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.d("InitModuleOnMsgArrive", "InitModuleOnMsgArrive onDataSdkMsgArrive Exception " + l.s(e));
        }
    }
}
