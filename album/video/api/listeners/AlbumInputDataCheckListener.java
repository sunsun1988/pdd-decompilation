package com.xunmeng.pinduoduo.album.video.api.listeners;

import com.xunmeng.pinduoduo.album.video.api.entity.FaceSwapConfigPayload;
import com.xunmeng.pinduoduo.album.video.api.entity.UserInputData;
import com.xunmeng.pinduoduo.album.video.api.exception.AlbumEngineException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface AlbumInputDataCheckListener {
    void onDataEnable(FaceSwapConfigPayload faceSwapConfigPayload, UserInputData userInputData);

    void onDataInvalid(AlbumEngineException albumEngineException, UserInputData userInputData);
}
