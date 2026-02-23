package com.xunmeng.pinduoduo.app_default_home.request;

import com.xunmeng.router.Router;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class h {
    public static IHomePageRequest a() {
        return (IHomePageRequest) Router.build("homepage_request").getGlobalService(IHomePageRequest.class);
    }
}
