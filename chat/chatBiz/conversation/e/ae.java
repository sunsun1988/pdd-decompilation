package com.xunmeng.pinduoduo.chat.chatBiz.conversation.e;

import com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ae {
    public static boolean a() {
        if (((TimelineService) Router.build("app_route_timeline_service").getModuleService(TimelineService.class)).getTimelineState() == 2) {
            return true;
        }
        return false;
    }

    public static boolean b() {
        return a();
    }
}
