package com.xunmeng.pinduoduo.album.api.listeners;

import com.xunmeng.pinduoduo.album.video.api.entity.PreviewPayload;
import com.xunmeng.pinduoduo.album.video.api.exception.AlbumEngineException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface IPreviewStatusListener {
    void onError(AlbumEngineException albumEngineException);

    void onFirstFrame();

    void onPrepared(PreviewPayload previewPayload);
}
