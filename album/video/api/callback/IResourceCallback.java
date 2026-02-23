package com.xunmeng.pinduoduo.album.video.api.callback;

import com.xunmeng.pinduoduo.album.video.api.entity.EffectInfo;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface IResourceCallback {
    void onResult(boolean z, EffectInfo effectInfo);

    void onStepChanged(int i, String str);
}
