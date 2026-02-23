package com.xunmeng.pinduoduo.effectservice.c;

import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectData;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface e {
    void onDownLoadFailed(VideoEffectData videoEffectData, int i);

    void onDownLoadSucc(VideoEffectData videoEffectData);

    void onProgress(VideoEffectData videoEffectData, int i);
}
