package com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice;

import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private final com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.a.a c = new com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.a.a();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.a$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b f11872a;

        AnonymousClass1(com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar) {
            this.f11872a = bVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
        /* renamed from: c */
        public void g(final JSONObject jSONObject) {
            if (this.f11872a != null) {
                if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_remove_http_callback_fail_filter_5120", true)) {
                    ThreadPool threadPool = ThreadPool.getInstance();
                    ThreadBiz threadBiz = ThreadBiz.Chat;
                    final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar = this.f11872a;
                    threadPool.computeTask(threadBiz, "NetworkService#onSuccess", new Runnable(bVar, jSONObject) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.b

                        /* renamed from: a  reason: collision with root package name */
                        private final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b f11874a;
                        private final JSONObject b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f11874a.g(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f11874a = bVar;
                            this.b = jSONObject;
                        }
                    });
                } else if (!com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.a.b.a(jSONObject)) {
                    if (!jSONObject.has("response") || !l.R("faq_list", jSONObject.optString("response"))) {
                        a.this.b(jSONObject);
                        ThreadPool threadPool2 = ThreadPool.getInstance();
                        ThreadBiz threadBiz2 = ThreadBiz.Chat;
                        final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar2 = this.f11872a;
                        threadPool2.computeTask(threadBiz2, "NetworkService#onSuccess", new Runnable(bVar2) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.c

                            /* renamed from: a  reason: collision with root package name */
                            private final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b f11875a;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f11875a.f(-11, "request error");
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f11875a = bVar2;
                            }
                        });
                    }
                } else {
                    com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("chat_tag_prefix:NetworkService", "httpRequest response reslut success" + jSONObject);
                    ThreadPool threadPool3 = ThreadPool.getInstance();
                    ThreadBiz threadBiz3 = ThreadBiz.Chat;
                    final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar3 = this.f11872a;
                    threadPool3.computeTask(threadBiz3, "NetworkService#onSuccess", new Runnable(bVar3, jSONObject) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.d

                        /* renamed from: a  reason: collision with root package name */
                        private final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b f11876a;
                        private final JSONObject b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f11876a.g(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f11876a = bVar3;
                            this.b = jSONObject;
                        }
                    });
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b
        public void f(final int i, final String str) {
            if (this.f11872a != null) {
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.Chat;
                final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar = this.f11872a;
                threadPool.computeTask(threadBiz, "NetworkService#onError", new Runnable(bVar, i, str) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.e

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b f11877a;
                    private final int b;
                    private final String c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f11877a.f(this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11877a = bVar;
                        this.b = i;
                        this.c = str;
                    }
                });
            }
        }
    }

    public int a(JSONObject jSONObject, com.xunmeng.pinduoduo.chat.mallsdk.interfaces.b bVar) {
        return this.c.a(jSONObject, new AnonymousClass1(bVar));
    }

    public void b(JSONObject jSONObject) {
        String jSONObject2;
        HashMap hashMap = new HashMap();
        if (jSONObject == null) {
            jSONObject2 = "response is null";
        } else {
            jSONObject2 = jSONObject.toString();
        }
        l.K(hashMap, "responseMessage", jSONObject2);
        com.xunmeng.pinduoduo.common.track.a.a().f("chat_http_request_report").e(h.c("30007")).d(-1).g(hashMap).l();
    }
}
