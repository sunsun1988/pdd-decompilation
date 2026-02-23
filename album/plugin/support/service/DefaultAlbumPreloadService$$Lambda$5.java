package com.xunmeng.pinduoduo.album.plugin.support.service;

import com.xunmeng.pinduoduo.album.plugin.support.codec.ECodec;

/* loaded from: classes3.dex */
public final /* synthetic */ class DefaultAlbumPreloadService$$Lambda$5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f6249a = new DefaultAlbumPreloadService$$Lambda$5();

    private DefaultAlbumPreloadService$$Lambda$5() {
    }

    @Override // java.lang.Runnable
    public void run() {
        new ECodec().mediaCodecSupport();
    }
}
