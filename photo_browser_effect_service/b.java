package com.xunmeng.pinduoduo.photo_browser_effect_service;

import com.xunmeng.router.Router;

/* loaded from: classes5.dex */
public abstract /* synthetic */ class b {
    public static IEffectViewService a(String str) {
        IEffectViewService iEffectViewService = (IEffectViewService) Router.build("IEffectViewService").getModuleService(IEffectViewService.class);
        iEffectViewService.setBusinessId(str);
        return iEffectViewService;
    }
}
