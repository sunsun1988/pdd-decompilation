package com.xunmeng.pinduoduo.album.plugin.support.service;

import com.xunmeng.pinduoduo.album.api.AlbumEngineFactory;

/* loaded from: classes3.dex */
public final /* synthetic */ class DefaultAlbumPreloadService$$Lambda$6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f6250a = new DefaultAlbumPreloadService$$Lambda$6();

    private DefaultAlbumPreloadService$$Lambda$6() {
    }

    @Override // java.lang.Runnable
    public void run() {
        AlbumEngineFactory.getVideoFilterSaveService().preloadResource();
    }
}
