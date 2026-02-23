package com.xunmeng.pinduoduo.app_push_unify.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_push_base.utils.ThreadCheckUtils;
import com.xunmeng.pinduoduo.chat.api.service.messagebox.IMsgboxExternalService;
import com.xunmeng.pinduoduo.push.h;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static void a(final String str) {
        ThreadCheckUtils.threadPoolAddTask(new Runnable() { // from class: com.xunmeng.pinduoduo.app_push_unify.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                ((IMsgboxExternalService) Router.build("route_app_chat_message_box_service").getModuleService(IMsgboxExternalService.class)).updatePushNotificationReadStatusByCid(str, 1);
                h.d().c();
            }
        });
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072fh", "0");
    }

    public static void b(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072fL", "0");
    }
}
