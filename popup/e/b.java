package com.xunmeng.pinduoduo.popup.e;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.popup.e.a;
import com.xunmeng.pinduoduo.popup.e.b;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.network.PopupResponse;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ac;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.popup.e.b$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends CMTCallback<PopupResponse> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.popup.network.b f19410a;
        final /* synthetic */ a.AbstractC0786a b;

        AnonymousClass1(com.xunmeng.pinduoduo.popup.network.b bVar, a.AbstractC0786a abstractC0786a) {
            this.f19410a = bVar;
            this.b = abstractC0786a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: d */
        public PopupResponse parseResponseString(String str) throws Throwable {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00074rP", "0");
            this.f19410a.g().b().b("RECEIVED_API_RESPONSE");
            return (PopupResponse) super.parseResponseString(str);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: e */
        public void onResponseSuccess(int i, final PopupResponse popupResponse) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00074rQ", "0");
            this.f19410a.g().b().b("RESPONSE_DESERIALIZE_FINISH");
            if (ac.a(popupResponse.getList())) {
                j.q().d("响应", this.f19410a.u(), this.f19410a.m(), "没有弹窗要展示");
            } else {
                Iterator V = l.V(popupResponse.getList());
                while (V.hasNext()) {
                    ((PopupEntity) V.next()).setPopupSession(this.f19410a.g().a());
                }
            }
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Popup;
            final com.xunmeng.pinduoduo.popup.network.b bVar = this.f19410a;
            final a.AbstractC0786a abstractC0786a = this.b;
            threadPool.uiTask(threadBiz, "PopupClientImpl#onResponseSuccess", new Runnable(bVar, abstractC0786a, popupResponse) { // from class: com.xunmeng.pinduoduo.popup.e.c

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.popup.network.b f19411a;
                private final a.AbstractC0786a b;
                private final PopupResponse c;

                @Override // java.lang.Runnable
                public void run() {
                    b.AnonymousClass1.h(this.f19411a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19411a = bVar;
                    this.b = abstractC0786a;
                    this.c = popupResponse;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(final Exception exc) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074rR", "0");
            com.xunmeng.pinduoduo.popup.l.a q = j.q();
            String u = this.f19410a.u();
            String m = this.f19410a.m();
            q.g("响应", u, m, "请求异常:" + l.s(exc));
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Popup;
            final a.AbstractC0786a abstractC0786a = this.b;
            final com.xunmeng.pinduoduo.popup.network.b bVar = this.f19410a;
            threadPool.uiTask(threadBiz, "PopupClientImpl#onFailure", new Runnable(abstractC0786a, bVar, exc) { // from class: com.xunmeng.pinduoduo.popup.e.d

                /* renamed from: a  reason: collision with root package name */
                private final a.AbstractC0786a f19412a;
                private final com.xunmeng.pinduoduo.popup.network.b b;
                private final Exception c;

                @Override // java.lang.Runnable
                public void run() {
                    a.AbstractC0786a abstractC0786a2 = this.f19412a;
                    com.xunmeng.pinduoduo.popup.network.b bVar2 = this.b;
                    Exception exc2 = this.c;
                    abstractC0786a2.c(bVar2, "failure: " + l.s(exc2));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19412a = abstractC0786a;
                    this.b = bVar;
                    this.c = exc;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(final int i, HttpError httpError) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074sn", "0");
            com.xunmeng.pinduoduo.popup.l.a q = j.q();
            String u = this.f19410a.u();
            String m = this.f19410a.m();
            q.g("响应", u, m, "弹窗请求异常, 请求错误码:" + i);
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Popup;
            final a.AbstractC0786a abstractC0786a = this.b;
            final com.xunmeng.pinduoduo.popup.network.b bVar = this.f19410a;
            threadPool.uiTask(threadBiz, "PopupClientImpl#onResponseError", new Runnable(abstractC0786a, bVar, i) { // from class: com.xunmeng.pinduoduo.popup.e.e

                /* renamed from: a  reason: collision with root package name */
                private final a.AbstractC0786a f19413a;
                private final com.xunmeng.pinduoduo.popup.network.b b;
                private final int c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19413a.c(this.b, "response error, code: " + this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19413a = abstractC0786a;
                    this.b = bVar;
                    this.c = i;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void h(com.xunmeng.pinduoduo.popup.network.b bVar, a.AbstractC0786a abstractC0786a, PopupResponse popupResponse) {
            if (bVar.p()) {
                abstractC0786a.c(bVar, "request has cancel");
            } else {
                abstractC0786a.b(bVar, popupResponse);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.e.a
    public void a(com.xunmeng.pinduoduo.popup.network.b bVar, a.AbstractC0786a abstractC0786a) {
        j.q().h(2, bVar, "发起弹窗请求");
        bVar.g().b().b("PREPARE_REQUEST_PARAMS_FINISH");
        HttpCall.get().method(bVar.n()).params(bVar.a().toString()).url(bVar.o()).tag(bVar.l()).header(com.xunmeng.pinduoduo.aj.c.b()).callbackOnMain(false).callback(new AnonymousClass1(bVar, abstractC0786a)).build().execute();
    }
}
