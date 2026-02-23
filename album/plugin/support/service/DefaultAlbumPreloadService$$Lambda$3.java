package com.xunmeng.pinduoduo.album.plugin.support.service;

import com.xunmeng.effect_core_api.foundation.d;
import com.xunmeng.pinduoduo.album.plugin.support.engine.EAssetsToSdcard;

/* loaded from: classes3.dex */
public final /* synthetic */ class DefaultAlbumPreloadService$$Lambda$3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f6247a = new DefaultAlbumPreloadService$$Lambda$3();

    private DefaultAlbumPreloadService$$Lambda$3() {
    }

    @Override // java.lang.Runnable
    public void run() {
        EAssetsToSdcard.init(d.a().APP_TOOLS().a());
    }
}
