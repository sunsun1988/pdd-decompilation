package com.xunmeng.pinduoduo.image_search.new_version.localFocus;

import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.util.concurrent.CountDownLatch;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u extends com.xunmeng.pinduoduo.av.a {
    private final com.xunmeng.pinduoduo.image_search.entity.i h;
    private int i;
    private com.xunmeng.pinduoduo.image_search.entity.f k;
    private com.xunmeng.pinduoduo.image_search.e.a l;
    private PddHandler m;
    private Runnable n;

    public u(com.xunmeng.pinduoduo.image_search.entity.i iVar, com.xunmeng.pinduoduo.image_search.entity.f fVar, com.xunmeng.pinduoduo.image_search.e.a aVar, int i) {
        super("LocalFocusSnapshotTask");
        this.h = iVar;
        this.l = aVar;
        this.k = fVar;
        this.i = i;
    }

    private void o() {
        Runnable runnable;
        PddHandler pddHandler = this.m;
        if (pddHandler != null && (runnable = this.n) != null) {
            pddHandler.removeCallbacks(runnable);
        }
    }

    private void p() {
        com.xunmeng.pinduoduo.image_search.entity.f fVar = this.k;
        if (fVar != null && fVar.B()) {
            p.b().h(true);
            PLog.logI("Pdd.LocalFocusSnapshotTask", "image_search__processImage start workByteBuffer data to upload with: " + this.k.toString(), "0");
            final CountDownLatch countDownLatch = new CountDownLatch(2);
            PLog.logI("Pdd.LocalFocusSnapshotTask", "scan yuv data:" + this.i, "0");
            try {
                p.b().d(this.i, this.k, new com.xunmeng.pinduoduo.arch.foundation.a.a(this, countDownLatch) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.w
                    private final u b;
                    private final CountDownLatch c;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.e(this.c, (com.xunmeng.almighty.service.ai.c.a) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = countDownLatch;
                    }
                });
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073KS", "0");
                countDownLatch.countDown();
                try {
                    countDownLatch.await();
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073LW", "0");
                    p.b().h(false);
                    return;
                } catch (InterruptedException e) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073Mr\u0005\u0007%s", "0", Log.getStackTraceString(e));
                    return;
                }
            } catch (Throwable th) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073KS", "0");
                countDownLatch.countDown();
                throw th;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Kb", "0");
    }

    private void q(final com.xunmeng.pinduoduo.image_search.entity.i iVar, final int i) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.l, new com.xunmeng.pinduoduo.chat.api.foundation.c(iVar, i) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.x

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.image_search.entity.i f16588a;
            private final int b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((com.xunmeng.pinduoduo.image_search.e.a) obj).b(this.f16588a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16588a = iVar;
                this.b = i;
            }
        });
    }

    public void a(PddHandler pddHandler) {
        this.m = pddHandler;
        if (pddHandler != null) {
            Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.v

                /* renamed from: a  reason: collision with root package name */
                private final u f16578a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16578a.y();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16578a = this;
                }
            };
            this.n = runnable;
            pddHandler.postDelayed("LFSTask#delayCancel", runnable, 1500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(CountDownLatch countDownLatch, ImageSearchOutput imageSearchOutput) {
        boolean z;
        boolean z2;
        boolean z3;
        try {
            int focusStatus = imageSearchOutput.getFocusStatus();
            if ((focusStatus & 1) > 0) {
                z = true;
            } else {
                z = false;
            }
            if ((focusStatus & 8) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((focusStatus & 16) > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073MZ\u0005\u0007%s", "0", Integer.valueOf(imageSearchOutput.getFocusStatus()));
            this.h.j(imageSearchOutput);
            if (z3) {
                q(this.h, 12);
            } else if (z) {
                q(this.h, 9);
            } else if (z2) {
                q(this.h, 13);
            } else {
                q(this.h, 10);
            }
        } finally {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Nu", "0");
            countDownLatch.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.av.a
    public void j() {
        if (this.m != null) {
            this.k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.av.a
    /* renamed from: c */
    public Object[] b(Object[] objArr) {
        try {
            o();
            p();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.crash.core.a.l().v(e);
            Logger.e("Pdd.LocalFocusSnapshotTask", e);
        }
        return new Object[0];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(final CountDownLatch countDownLatch, com.xunmeng.almighty.service.ai.c.a aVar) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(n.a(aVar), new com.xunmeng.pinduoduo.chat.api.foundation.c(this, countDownLatch) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.y

            /* renamed from: a  reason: collision with root package name */
            private final u f16589a;
            private final CountDownLatch b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f16589a.f(this.b, (ImageSearchOutput) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16589a = this;
                this.b = countDownLatch;
            }
        });
    }
}
