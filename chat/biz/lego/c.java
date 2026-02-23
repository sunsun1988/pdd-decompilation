package com.xunmeng.pinduoduo.chat.biz.lego;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.lego.ba;
import com.xunmeng.pinduoduo.chat.biz.lego.LegoReportHelper;
import com.xunmeng.pinduoduo.chat.biz.lego.c;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.d {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.lego.c$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends CMTCallback<LegoRequestResponseV2> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LegoReportHelper.LegoRecord f9253a;
        final /* synthetic */ com.xunmeng.pinduoduo.chat.foundation.baseComponent.b b;
        final /* synthetic */ String c;

        AnonymousClass1(LegoReportHelper.LegoRecord legoRecord, com.xunmeng.pinduoduo.chat.foundation.baseComponent.b bVar, String str) {
            this.f9253a = legoRecord;
            this.b = bVar;
            this.c = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonObject k(String str) {
            return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            c.this.b(this.c, this.b);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            c.this.b(this.c, this.b);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: e */
        public void onResponseSuccess(int i, LegoRequestResponseV2 legoRequestResponseV2) {
            long m;
            if (legoRequestResponseV2.isSuccess() && !m.a.a(legoRequestResponseV2).e()) {
                LegoReportHelper.LegoRecord legoRecord = this.f9253a;
                legoRecord.setValue(legoRecord.getDiffTime(System.currentTimeMillis()));
                LegoReportHelper.a(this.f9253a);
                m.a g = m.b.a(legoRequestResponseV2).g(q.f9525a);
                final a aVar = new a();
                aVar.f9254a = (String) g.g(r.f9526a).b();
                aVar.b = (String) g.g(aa.f9245a).b();
                aVar.c = (String) g.g(ab.f9246a).b();
                aVar.d = (String) g.g(ac.f9247a).b();
                aVar.e = (JsonObject) g.g(ad.f9248a).b();
                aVar.f = (String) g.g(ae.f9249a).b();
                aVar.g = (String) g.g(af.f9250a).b();
                String str = (String) g.g(ag.f9251a).b();
                if (!TextUtils.isEmpty(str)) {
                    m.a g2 = m.b.a(str).g(ah.f9252a);
                    aVar.h = (String) g2.g(s.f9527a).g(t.f9528a).c(com.pushsdk.a.d);
                    aVar.i = (String) g2.g(u.f9529a).g(v.f9530a).c(com.pushsdk.a.d);
                    aVar.j = (String) g2.g(w.f9531a).g(x.f9532a).c(com.pushsdk.a.d);
                }
                final com.xunmeng.pinduoduo.chat.foundation.baseComponent.b bVar = this.b;
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(bVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(bVar, aVar) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.y

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.chat.foundation.baseComponent.b f9533a;
                    private final c.a b;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        com.xunmeng.pinduoduo.chat.foundation.baseComponent.b bVar2 = (com.xunmeng.pinduoduo.chat.foundation.baseComponent.b) obj;
                        this.f9533a.h(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9533a = bVar;
                        this.b = aVar;
                    }
                });
                final com.xunmeng.pinduoduo.chat.foundation.baseComponent.b bVar2 = this.b;
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(bVar2, new com.xunmeng.pinduoduo.chat.api.foundation.c(bVar2) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.z

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.chat.foundation.baseComponent.b f9534a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        com.xunmeng.pinduoduo.chat.foundation.baseComponent.b bVar3 = (com.xunmeng.pinduoduo.chat.foundation.baseComponent.b) obj;
                        this.f9534a.f();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9534a = bVar2;
                    }
                });
                LegoReportHelper.LegoRecord legoRecord2 = new LegoReportHelper.LegoRecord("lego_template_bundle_size", this.c);
                if (aVar.b == null) {
                    m = 0;
                } else {
                    m = com.xunmeng.pinduoduo.aop_defensor.l.m(aVar.b);
                }
                legoRecord2.setValue(m);
                LegoReportHelper.a(legoRecord2);
                return;
            }
            c.this.b(this.c, this.b);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f9254a;
        public String b;
        public String c;
        public String d;
        public JsonObject e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public boolean k;
    }

    private a k(String str) {
        JsonObject a2 = ba.a(com.pushsdk.a.d, str);
        if (a2 != null && !a2.entrySet().isEmpty()) {
            a aVar = new a();
            aVar.f = (String) m.b.a(a2).g(j.f9447a).g(k.f9448a).b();
            aVar.b = (String) m.b.a(a2).g(l.f9449a).g(m.f9450a).b();
            aVar.c = (String) m.b.a(a2).g(n.f9522a).g(o.f9523a).b();
            aVar.d = (String) m.b.a(a2).g(p.f9524a).g(f.f9370a).b();
            aVar.k = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(a2).g(g.f9444a).g(h.f9445a).c(false));
            return aVar;
        }
        return null;
    }

    public void a(String str, String str2, com.xunmeng.pinduoduo.chat.foundation.baseComponent.b<a> bVar) {
        LegoReportHelper.LegoRecord legoRecord = new LegoReportHelper.LegoRecord("lego_api_take_time", str);
        try {
            HttpCall.get().method("POST").tag(null).params(str2).url(com.xunmeng.pinduoduo.chat.foundation.utils.n.j()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new AnonymousClass1(legoRecord, bVar, str)).build().execute();
        } catch (Exception e) {
            PLog.i("LegoTemplateModel", "request chat lego flavor error, ", e);
        }
    }

    public void b(String str, final com.xunmeng.pinduoduo.chat.foundation.baseComponent.b<a> bVar) {
        final a k = k(str);
        if (k != null && k.k) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(bVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(bVar, k) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.d

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.foundation.baseComponent.b f9311a;
                private final c.a b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    com.xunmeng.pinduoduo.chat.foundation.baseComponent.b bVar2 = (com.xunmeng.pinduoduo.chat.foundation.baseComponent.b) obj;
                    this.f9311a.h(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9311a = bVar;
                    this.b = k;
                }
            });
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(bVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(bVar) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.e

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.foundation.baseComponent.b f9369a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    com.xunmeng.pinduoduo.chat.foundation.baseComponent.b bVar2 = (com.xunmeng.pinduoduo.chat.foundation.baseComponent.b) obj;
                    this.f9369a.f();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9369a = bVar;
                }
            });
            return;
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(bVar, i.f9446a);
    }
}
