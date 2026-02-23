package com.xunmeng.pinduoduo.timeline.g;

import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.g.c;
import com.xunmeng.pinduoduo.timeline.g.k;
import com.xunmeng.pinduoduo.timeline.g.l;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c extends k {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.g.c$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements l.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f23238a;
        final /* synthetic */ k.a b;

        AnonymousClass1(int i, k.a aVar) {
            this.f23238a = i;
            this.b = aVar;
        }

        @Override // com.xunmeng.pinduoduo.timeline.g.l.a
        public void d() {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cg", "0");
            EventTrackSafetyUtils.with(c.this.j).pageElSn(544253).append("privacy_strategy", this.f23238a).impr().track();
        }

        @Override // com.xunmeng.pinduoduo.timeline.g.l.a
        public void e(final com.xunmeng.pinduoduo.timeline.a.k kVar) {
            EventTrackSafetyUtils.with(c.this.j).pageElSn(480521).append("privacy_strategy", this.f23238a).click().track();
            TimelineInternalService timelineInternalService = c.this.l;
            PDDFragment pDDFragment = c.this.g;
            final k.a aVar = this.b;
            l.d(timelineInternalService, pDDFragment, 1, new l.d(this, kVar, aVar) { // from class: com.xunmeng.pinduoduo.timeline.g.e
                private final c.AnonymousClass1 b;
                private final com.xunmeng.pinduoduo.timeline.a.k c;
                private final k.a d;

                @Override // com.xunmeng.pinduoduo.timeline.g.l.d
                public void a(boolean z) {
                    this.b.g(this.c, this.d, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = kVar;
                    this.d = aVar;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.timeline.g.l.a
        public void f() {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cJ", "0");
            EventTrackSafetyUtils.with(c.this.j).pageElSn(537877).append("privacy_strategy", this.f23238a).click().track();
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(c.this.j).f(f.b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(com.xunmeng.pinduoduo.timeline.a.k kVar, k.a aVar, boolean z) {
            PLog.logI("TIMELINE_NEW_CHECKER.PrivacyDialogProcessor", "onTransformPublish success is " + z, "0");
            if (c.this.s() && z) {
                kVar.dismiss();
                c.this.o();
                if (aVar != null) {
                    aVar.a(j.e(c.this.m, 2));
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.g.k
    public void b(final k.a aVar, int i) {
        if (i == 3 || i == 1) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "MomentsFragment#showPrivacyDialog", new Runnable(this, aVar) { // from class: com.xunmeng.pinduoduo.timeline.g.d

                /* renamed from: a  reason: collision with root package name */
                private final c f23239a;
                private final k.a b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23239a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23239a = this;
                    this.b = aVar;
                }
            }, 300L);
        }
        if (aVar != null) {
            aVar.a(j.d(i));
        }
    }

    private void d(k.a aVar) {
        l.e(this.j, new AnonymousClass1(com.xunmeng.pinduoduo.timeline.service.a.a().h(), aVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(k.a aVar) {
        if (s()) {
            d(aVar);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cm", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public c(PDDFragment pDDFragment, JSONObject jSONObject, FrameLayout frameLayout, TimelineInternalService timelineInternalService) {
        super(pDDFragment, jSONObject, frameLayout, timelineInternalService);
    }

    @Override // com.xunmeng.pinduoduo.timeline.g.k
    public void a(k.a aVar) {
    }
}
