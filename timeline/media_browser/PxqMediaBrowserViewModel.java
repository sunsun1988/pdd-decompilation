package com.xunmeng.pinduoduo.timeline.media_browser;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModel;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.timeline.big_image.BigPageExtraResp;
import com.xunmeng.pinduoduo.timeline.big_imge.BigPageExtraReq;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PxqMediaBrowserViewModel extends ViewModel {
    private final TimelineInternalService f = new TimelineInternalServiceImpl();
    private android.arch.lifecycle.j<com.xunmeng.pinduoduo.social.common.vo.a<com.xunmeng.pinduoduo.social.common.vo.b<BigPageExtraResp>>> h = new android.arch.lifecycle.j<>();
    private final cj g = new cj();

    public void b(List<BigPageExtraReq> list) {
        final LiveData<com.xunmeng.pinduoduo.social.common.vo.b<BigPageExtraResp>> a2 = this.g.a(list);
        this.h.a(a2, new Observer(this, a2) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.ch

            /* renamed from: a  reason: collision with root package name */
            private final PxqMediaBrowserViewModel f23530a;
            private final LiveData b;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f23530a.e(this.b, (com.xunmeng.pinduoduo.social.common.vo.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23530a = this;
                this.b = a2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(LiveData liveData, com.xunmeng.pinduoduo.social.common.vo.b bVar) {
        this.h.setValue(new com.xunmeng.pinduoduo.social.common.vo.a<>(bVar));
        this.h.b(liveData);
    }

    public void c(String str, String str2, String str3, long j) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            this.f.markTimelineInteractionRead(str, str2, str3, j, null, ci.f23531a);
        }
    }

    public LiveData<com.xunmeng.pinduoduo.social.common.vo.a<com.xunmeng.pinduoduo.social.common.vo.b<BigPageExtraResp>>> a() {
        return this.h;
    }
}
