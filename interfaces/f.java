package com.xunmeng.pinduoduo.interfaces;

import com.xunmeng.router.Router;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class f {
    public static IAvGalleryService a() {
        return (IAvGalleryService) Router.build("av_gallery").getGlobalService(IAvGalleryService.class);
    }
}
