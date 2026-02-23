package com.xunmeng.pinduoduo.album.video.api.services;

import com.xunmeng.pinduoduo.album.video.api.utils.RouterUtils;
import com.xunmeng.router.Router;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class AlbumPreloadService$$CC {
    public static AlbumPreloadService getInstance$$STATIC$$() {
        return (AlbumPreloadService) RouterUtils.checkedValidRouterService((AlbumPreloadService) Router.build("DefaultAlbumPreloadService").getModuleService(AlbumPreloadService.class));
    }
}
