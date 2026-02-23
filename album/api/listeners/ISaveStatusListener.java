package com.xunmeng.pinduoduo.album.api.listeners;

import com.xunmeng.pinduoduo.album.video.api.exception.AlbumEngineException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface ISaveStatusListener {
    void onPrepared(boolean z);

    void onSaveCancel(AlbumEngineException albumEngineException);

    void onSaveComplete(boolean z, AlbumEngineException albumEngineException);

    void onSaveProgress(float f);

    void onSaveStart();
}
