package com.xunmeng.pinduoduo.comment.impl;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.album.video.api.services.AlbumPreloadService$$CC;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_comment_api.service.ICommentService;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.effect.base.api.support.def.EffectBiz;
import com.xunmeng.pinduoduo.effectservice.c.f;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectData;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectTabData;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectTabResult;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommentServiceImplV2 implements ICommentService {
    public VideoEffectData getValidData(VideoEffectTabResult videoEffectTabResult) {
        VideoEffectTabData videoEffectTabData;
        List<VideoEffectData> materials;
        VideoEffectData videoEffectData;
        if (videoEffectTabResult == null) {
            return null;
        }
        List<VideoEffectTabData> result = videoEffectTabResult.getResult();
        if (result.isEmpty() || (videoEffectTabData = (VideoEffectTabData) l.y(result, 0)) == null || (materials = videoEffectTabData.getMaterials()) == null || materials.isEmpty() || (videoEffectData = (VideoEffectData) l.y(materials, 0)) == null || TextUtils.isEmpty(videoEffectData.getResourceUrl())) {
            return null;
        }
        return videoEffectData;
    }

    @Override // com.xunmeng.pinduoduo.app_comment_api.service.ICommentService
    public void preload() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000739X", "0");
        if (com.xunmeng.pinduoduo.comment.f.a.x() && !DateUtil.isToday(com.xunmeng.pinduoduo.comment_base.c.a.a().h())) {
            com.xunmeng.pinduoduo.comment_base.c.a.a().i(TimeStamp.getRealLocalTimeV2());
            ThreadPool.getInstance().computeTask(ThreadBiz.Comment, "CommentServiceImpl#preloadEffectFilter", new Runnable() { // from class: com.xunmeng.pinduoduo.comment.impl.CommentServiceImplV2.1
                @Override // java.lang.Runnable
                public void run() {
                    final com.xunmeng.pinduoduo.effectservice.service.b a2 = com.xunmeng.pinduoduo.effectservice.service.a.a();
                    a2.loadTabIdList(29, com.xunmeng.pdd_av_foundation.chris_api.b.f3546a.getEffectSdkVersion(), 0L, new com.xunmeng.pinduoduo.effectservice.c.a<VideoEffectTabResult>() { // from class: com.xunmeng.pinduoduo.comment.impl.CommentServiceImplV2.1.1
                        @Override // com.xunmeng.pinduoduo.effectservice.c.a
                        /* renamed from: c */
                        public void onResponseSuccess(int i, VideoEffectTabResult videoEffectTabResult) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u000739U", "0");
                            final VideoEffectData validData = CommentServiceImplV2.this.getValidData(videoEffectTabResult);
                            if (validData == null) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u000739V", "0");
                                a2.stopService();
                                return;
                            }
                            a2.loadResource(validData.getResourceUrl(), validData.getTabId(), validData.getId(), new f.a() { // from class: com.xunmeng.pinduoduo.comment.impl.CommentServiceImplV2.1.1.1
                                @Override // com.xunmeng.pinduoduo.effectservice.c.f
                                public void onDownLoadFailed(String str, int i2) {
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073aj\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d", "0", Integer.valueOf(validData.getId()), str, Integer.valueOf(i2));
                                    a2.removeListener(this);
                                    a2.stopService();
                                }

                                @Override // com.xunmeng.pinduoduo.effectservice.c.f
                                public void onDownLoadSucc(String str, String str2) {
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u000739T\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(validData.getId()), validData.getResourceUrl(), str, str2);
                                    a2.removeListener(this);
                                    a2.stopService();
                                }

                                @Override // com.xunmeng.pinduoduo.effectservice.c.f
                                public void onProgress(String str, int i2) {
                                }
                            });
                        }

                        @Override // com.xunmeng.pinduoduo.effectservice.c.a
                        public void onResponseError(int i, String str) {
                            Logger.logI("CommentServiceImplV2", "preloadEffectFilter onResponseError:" + str, "0");
                            a2.stopService();
                        }
                    });
                    if (com.xunmeng.pinduoduo.comment.f.a.y()) {
                        AlbumPreloadService$$CC.getInstance$$STATIC$$().preload(EffectBiz.EVALUATION.DEFAULT.VALUE);
                    }
                }
            });
        }
    }
}
