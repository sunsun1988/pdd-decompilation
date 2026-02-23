package com.xunmeng.pinduoduo.web.meepo.extension;

import android.os.Bundle;
import android.webkit.WebResourceRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.event.OnCreateEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnPagePullToRefreshEvent;
import com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent;
import com.xunmeng.pinduoduo.web.base.JsApiInvokeRecord;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class HybridModuleMonitorSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnCreateEvent, OnPagePullToRefreshEvent, ShouldOverrideUrlLoadingEvent {
    private com.aimi.android.hybrid.b.a hybrid;
    public long id = System.currentTimeMillis();

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnCreateEvent
    public void onCreate(Bundle bundle) {
        this.hybrid.o(new com.aimi.android.hybrid.h.a() { // from class: com.xunmeng.pinduoduo.web.meepo.extension.HybridModuleMonitorSubscriber.1
            @Override // com.aimi.android.hybrid.h.a
            public void b(com.aimi.android.hybrid.b.a aVar, com.aimi.android.hybrid.h.c cVar, int i, JSONObject jSONObject) {
                if (com.xunmeng.pinduoduo.web.j.h.a().r()) {
                    com.xunmeng.pinduoduo.web.j.h.a().g(HybridModuleMonitorSubscriber.this.page, new JsApiInvokeRecord(HybridModuleMonitorSubscriber.this.id, cVar.c, i, jSONObject));
                }
            }

            @Override // com.aimi.android.hybrid.h.a
            public void d(com.aimi.android.hybrid.b.a aVar, com.aimi.android.hybrid.h.c cVar) {
                if (com.xunmeng.pinduoduo.web.j.h.a().r()) {
                    Logger.logD(com.pushsdk.a.d, "\u0005\u00075Un\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(cVar.c), cVar.f1159a, cVar.b);
                    com.xunmeng.pinduoduo.web.j.h.a().g(HybridModuleMonitorSubscriber.this.page, new JsApiInvokeRecord(HybridModuleMonitorSubscriber.this.id, cVar.c, cVar.f1159a, cVar.b, cVar.r()));
                }
            }

            @Override // com.aimi.android.hybrid.h.a
            public void f(com.aimi.android.hybrid.b.a aVar, com.aimi.android.hybrid.h.c cVar) {
                long q = cVar.q() - cVar.p();
                if (com.xunmeng.pinduoduo.web.j.h.a().r()) {
                    com.xunmeng.pinduoduo.web.j.h.a().g(HybridModuleMonitorSubscriber.this.page, new JsApiInvokeRecord(HybridModuleMonitorSubscriber.this.id, cVar.c, q));
                }
            }

            @Override // com.aimi.android.hybrid.h.a
            public void c(com.aimi.android.hybrid.b.a aVar, com.aimi.android.hybrid.h.c cVar, int i, JSONObject jSONObject) {
                com.aimi.android.hybrid.h.b.e(this, aVar, cVar, i, jSONObject);
            }

            @Override // com.aimi.android.hybrid.h.a
            public void e(com.aimi.android.hybrid.b.a aVar, com.aimi.android.hybrid.h.c cVar) {
                com.aimi.android.hybrid.h.b.b(this, aVar, cVar);
            }

            @Override // com.aimi.android.hybrid.h.a
            public void g(com.aimi.android.hybrid.b.a aVar, com.aimi.android.hybrid.h.c cVar, Throwable th) {
                com.aimi.android.hybrid.h.b.d(this, aVar, cVar, th);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
        this.hybrid = this.page.t();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPagePullToRefreshEvent
    public void onPagePullToRefresh() {
        this.id = System.currentTimeMillis();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent
    public boolean shouldOverrideUrlLoading(WebResourceRequest webResourceRequest) {
        this.id = System.currentTimeMillis();
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent
    public boolean shouldOverrideUrlLoading(String str) {
        this.id = System.currentTimeMillis();
        return false;
    }
}
