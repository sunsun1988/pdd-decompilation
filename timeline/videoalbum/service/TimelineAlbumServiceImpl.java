package com.xunmeng.pinduoduo.timeline.videoalbum.service;

import com.xunmeng.pinduoduo.timeline.extension.constant.timelinealbum.ClassifyBizType;
import com.xunmeng.pinduoduo.timeline.extension.constant.timelinealbum.ClassifyMode;
import com.xunmeng.pinduoduo.timeline.extension.constant.timelinealbum.vo.PhotoClassifyResult;
import com.xunmeng.pinduoduo.timeline.extension.entity.AlbumMediaInfo;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineAlbumService;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TimelineAlbumServiceImpl implements TimelineAlbumService {
    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineAlbumService
    public void classifyPhoto(ClassifyMode classifyMode, ClassifyBizType classifyBizType, String str, ModuleServiceCallback<List<PhotoClassifyResult>> moduleServiceCallback) {
        com.xunmeng.pinduoduo.timeline.videoalbum.c.a d = com.xunmeng.pinduoduo.timeline.videoalbum.c.a.d();
        moduleServiceCallback.getClass();
        d.e(classifyMode, classifyBizType, str, a.b(moduleServiceCallback));
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineAlbumService
    @Deprecated
    public void classifyPhoto(ClassifyMode classifyMode, ClassifyBizType classifyBizType, List<AlbumMediaInfo> list, ModuleServiceCallback<List<PhotoClassifyResult>> moduleServiceCallback) {
        com.xunmeng.pinduoduo.timeline.videoalbum.c.a d = com.xunmeng.pinduoduo.timeline.videoalbum.c.a.d();
        moduleServiceCallback.getClass();
        d.f(classifyMode, classifyBizType, list, b.b(moduleServiceCallback));
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineAlbumService
    @Deprecated
    public void preloadPhotoTagModel(ClassifyBizType classifyBizType) {
        com.xunmeng.pinduoduo.timeline.videoalbum.c.a.d().j(classifyBizType);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineAlbumService
    @Deprecated
    public void stopClassifyPhoto(ClassifyBizType classifyBizType) {
        com.xunmeng.pinduoduo.timeline.videoalbum.c.a.d().g(classifyBizType);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineAlbumService
    public boolean isSubComponentReady(String str) {
        return false;
    }
}
