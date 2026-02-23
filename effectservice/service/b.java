package com.xunmeng.pinduoduo.effectservice.service;

import com.xunmeng.pinduoduo.effectservice.c.d;
import com.xunmeng.pinduoduo.effectservice.c.e;
import com.xunmeng.pinduoduo.effectservice.c.f;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectData;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectTabResult;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface b {
    void cancelAllDownload();

    void checkIn240MakupWhiteList(int i, d dVar);

    void fetchDeviceLevel(String str, String str2, d dVar);

    void fetchEffectFilterUrl(long j, long j2, int i, com.xunmeng.pinduoduo.effectservice.c.a<com.xunmeng.pinduoduo.effectservice.entity.c> aVar);

    int getDeviceLevel();

    int getDeviceLevel(long j);

    int getDeviceLevelSync(String str, String str2) throws InterruptedException;

    String getEffectLocalPath(String str);

    String getWhiteResourceLocalPath(int i);

    void initService();

    void loadBeautyResourceByBizType(int i, int i2);

    void loadEffectFilterById(long j, long j2, int i, f fVar);

    void loadEffectsList(long j, int i, int i2, int i3, com.xunmeng.pinduoduo.effectservice.c.a<com.xunmeng.pinduoduo.effectservice.entity.c> aVar);

    void loadResource(int i, VideoEffectData videoEffectData, e eVar);

    void loadResource(VideoEffectData videoEffectData, e eVar);

    void loadResource(String str, long j, int i, f fVar);

    void loadResourceAsync(int i, VideoEffectData videoEffectData, e eVar);

    void loadResourceAync(String str, long j, int i, f fVar);

    @Deprecated
    void loadTabIdList(int i, int i2, long j, com.xunmeng.pinduoduo.effectservice.c.a<VideoEffectTabResult> aVar);

    @Deprecated
    void loadTabIdList(int i, int i2, long j, boolean z, String str, String str2, long j2, com.xunmeng.pinduoduo.effectservice.c.a<VideoEffectTabResult> aVar);

    @Deprecated
    void loadTabIdList(int i, int i2, long j, boolean z, String str, String str2, com.xunmeng.pinduoduo.effectservice.c.a<VideoEffectTabResult> aVar);

    void loadTabIdList(com.xunmeng.pinduoduo.effectservice.d.b bVar);

    @Deprecated
    void loadTabIdListCached(int i, int i2, long j, long j2, com.xunmeng.pinduoduo.effectservice.c.a<VideoEffectTabResult> aVar);

    @Deprecated
    void loadTabIdListCached(int i, int i2, long j, com.xunmeng.pinduoduo.effectservice.c.a<VideoEffectTabResult> aVar);

    @Deprecated
    void loadTabIdListCached(int i, int i2, long j, String str, String str2, long j2, com.xunmeng.pinduoduo.effectservice.c.a<VideoEffectTabResult> aVar);

    @Deprecated
    void loadTabIdListCached(int i, int i2, long j, String str, String str2, com.xunmeng.pinduoduo.effectservice.c.a<VideoEffectTabResult> aVar);

    String queryLocalResPathWithData(VideoEffectData videoEffectData);

    void removeAllListener();

    void removeListener(f fVar);

    int requestChangeFaceAbAuth();

    int requestChangeFaceAuth();

    void stopService();
}
