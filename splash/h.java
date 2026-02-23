package com.xunmeng.pinduoduo.splash;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.translink.response.TransLinkResponse;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h implements com.xunmeng.pinduoduo.translink.b.a {
    private com.xunmeng.pinduoduo.chat.api.foundation.c<a> e;
    private a f = new a();

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f22726a;
        public int b = -1;
    }

    private void g() {
        if (this.e != null && this.f.b != -1) {
            this.e.accept(this.f);
            Logger.logI("Splash.TransLinkCallback", "go: " + this.f, "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000755Z\u0005\u0007%s\u0005\u0007%s", "0", this.e, Integer.valueOf(this.f.b));
    }

    public void a(String str) {
        this.f.f22726a = str;
    }

    public void b(com.xunmeng.pinduoduo.chat.api.foundation.c<a> cVar) {
        this.e = cVar;
        g();
    }

    @Override // com.xunmeng.pinduoduo.translink.b.a
    public void c(TransLinkResponse transLinkResponse) {
        this.f.b = 0;
        if (transLinkResponse != null) {
            this.f.f22726a = transLinkResponse.getUrl();
            Logger.logI("Splash.TransLinkCallback", "onSuccess url: " + transLinkResponse.getUrl(), "0");
        }
        g();
    }

    @Override // com.xunmeng.pinduoduo.translink.b.a
    public void d(String str) {
        Logger.logI("Splash.TransLinkCallback", "onFailure due to: " + str, "0");
        this.f.b = 1;
        g();
    }
}
