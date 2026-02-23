package com.xunmeng.pinduoduo.h;

import com.xunmeng.pinduoduo.app_storage_cache_service.c;
import com.xunmeng.pinduoduo.app_storage_cache_service.d;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements c {
    @Override // com.xunmeng.pinduoduo.app_storage_cache_service.c
    public void a(final com.xunmeng.pinduoduo.arch.foundation.a.a<Object> aVar) {
        d.c(new com.xunmeng.pinduoduo.arch.foundation.a.a(aVar) { // from class: com.xunmeng.pinduoduo.h.b
            private final com.xunmeng.pinduoduo.arch.foundation.a.a b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                a.c(this.b, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = aVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(com.xunmeng.pinduoduo.arch.foundation.a.a aVar, Object obj) {
        com.xunmeng.pdd_av_foundation.pddplayerkit.d.c.a().e();
        ((TimelineService) Router.build("app_route_timeline_service").getModuleService(TimelineService.class)).deleteSocialCacheFile();
        aVar.a(obj);
    }
}
