package com.xunmeng.pinduoduo.album.api.interfaces;

import com.xunmeng.pinduoduo.album.video.api.callback.IResourceCallback;
import com.xunmeng.pinduoduo.album.video.api.entity.UserInputData;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface IResourceMaterialLoad {
    boolean inMaterialWhiteList(String str);

    boolean isAlbumPluginReady();

    boolean isAlgoModelResourceReady(List<String> list);

    void preloadAlbumResource(int i, int i2, UserInputData userInputData);

    void preloadAlgoModelResource(List<String> list);

    void preloadMaterialResource(int i, int i2);

    void prepareResource(UserInputData userInputData, IResourceCallback iResourceCallback);

    void setBizType(String str);

    void setTimeoutS(long j);

    void setUseKirby(boolean z);

    void stop();
}
