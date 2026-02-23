package com.xunmeng.pinduoduo.timeline.extension.interfaces;

import com.xunmeng.router.Router;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class d {
    public static ISocialComponentService a() {
        return (ISocialComponentService) Router.build("Router.ISocialComponentService").getModuleService(ISocialComponentService.class);
    }
}
