package com.xunmeng.pinduoduo.album.plugin.support.service;

import com.xunmeng.pinduoduo.album.plugin.support.engine.EngineApi;

/* loaded from: classes3.dex */
public final /* synthetic */ class DefaultAlbumPreloadService$$Lambda$1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f6245a = new DefaultAlbumPreloadService$$Lambda$1();

    private DefaultAlbumPreloadService$$Lambda$1() {
    }

    @Override // java.lang.Runnable
    public void run() {
        EngineApi.preloadSo();
    }
}
