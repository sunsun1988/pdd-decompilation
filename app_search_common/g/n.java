package com.xunmeng.pinduoduo.app_search_common.g;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_search_common.g.n;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.aa;
import okhttp3.ab;
import okhttp3.af;
import okhttp3.ag;
import okhttp3.ah;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public boolean f7806a;
    private ag k;
    private String l;
    private Object m;
    private Map<String, String> n;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_search_common.g.n$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements QuickCall.b<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CommonCallback f7807a;

        AnonymousClass1(CommonCallback commonCallback) {
            this.f7807a = commonCallback;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void d(Object obj, CommonCallback commonCallback, int i, String str) {
            if (obj != null) {
                if (i == 299) {
                    i = CommandConfig.VIDEO_DUMP;
                }
                commonCallback.onResponseSuccess(i, obj);
            } else {
                PLog.logE("Pdd.SearchUploadFormDataModel", "response bean is null url:" + str, "0");
                commonCallback.onFailure(new IOException("response bean is null"));
            }
            commonCallback.onEndCall();
        }

        @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
        public void onFailure(final IOException iOException) {
            if (iOException != null && iOException.getMessage() != null && iOException.getMessage().contains("Canceled")) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072gB", "0");
                return;
            }
            final CommonCallback commonCallback = this.f7807a;
            Runnable runnable = new Runnable(commonCallback, iOException) { // from class: com.xunmeng.pinduoduo.app_search_common.g.r

                /* renamed from: a  reason: collision with root package name */
                private final CommonCallback f7812a;
                private final IOException b;

                @Override // java.lang.Runnable
                public void run() {
                    n.AnonymousClass1.c(this.f7812a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7812a = commonCallback;
                    this.b = iOException;
                }
            };
            if (n.this.f7806a) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("UploadFormDataModel#onFailure", runnable);
            } else {
                runnable.run();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void c(CommonCallback commonCallback, IOException iOException) {
            commonCallback.onFailure(iOException);
            commonCallback.onEndCall();
        }

        @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
        public void onResponse(com.xunmeng.pinduoduo.arch.quickcall.f<String> fVar) {
            String httpUrl;
            String h;
            ah a2 = fVar.a();
            if (a2 != null) {
                if (a2.n().j() == null) {
                    httpUrl = "null";
                } else {
                    httpUrl = a2.n().j().toString();
                }
                final String str = httpUrl;
                if (fVar.h() == null) {
                    if (fVar.i() == null) {
                        h = com.pushsdk.a.d;
                    } else {
                        h = fVar.i();
                    }
                } else {
                    h = fVar.h();
                }
                String str2 = h;
                final int b = fVar.b();
                if (fVar.c()) {
                    try {
                        final Object parseResponseStringWrapper = this.f7807a.parseResponseStringWrapper(str2);
                        final CommonCallback commonCallback = this.f7807a;
                        Runnable runnable = new Runnable(parseResponseStringWrapper, commonCallback, b, str) { // from class: com.xunmeng.pinduoduo.app_search_common.g.q

                            /* renamed from: a  reason: collision with root package name */
                            private final Object f7811a;
                            private final CommonCallback b;
                            private final int c;
                            private final String d;

                            @Override // java.lang.Runnable
                            public void run() {
                                n.AnonymousClass1.d(this.f7811a, this.b, this.c, this.d);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f7811a = parseResponseStringWrapper;
                                this.b = commonCallback;
                                this.c = b;
                                this.d = str;
                            }
                        };
                        if (n.this.f7806a) {
                            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("UploadFormDataModel#onResponse", runnable);
                        } else {
                            runnable.run();
                        }
                        return;
                    } catch (Throwable unused) {
                        n.this.e(a2.n(), str, b, str2, this.f7807a, false);
                        return;
                    }
                }
                n.this.e(a2.n(), str, b, str2, this.f7807a, true);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        public String b;
        public Map<String, String> e;
        public Object c = "Pdd.SearchUploadFormDataModel";
        public boolean d = false;

        /* renamed from: a  reason: collision with root package name */
        public final ab.a f7808a = new ab.a().a(ab.h);

        public a i(String str, String str2) {
            this.f7808a.b(str, str2);
            return this;
        }

        public a j(String str, byte[] bArr) {
            return k(str, bArr, "image/jpeg", ".jpg");
        }

        public a l(String str, String str2, String str3, String str4) {
            ag o = ag.o(aa.b(str3), new File(str2));
            this.f7808a.c(str, com.aimi.android.common.auth.b.g() + "_" + System.currentTimeMillis() + str4, o);
            return this;
        }

        public a m(String str, String str2) {
            if (this.e == null) {
                this.e = new HashMap(4);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.e, str, str2);
            return this;
        }

        public n n() {
            return new n(this);
        }

        public a k(String str, byte[] bArr, String str2, String str3) {
            ag m = ag.m(aa.b(str2), bArr);
            this.f7808a.c(str, com.aimi.android.common.auth.b.g() + "_" + System.currentTimeMillis() + str3, m);
            return this;
        }

        public a f(String str) {
            this.b = str;
            return this;
        }

        public a g(Object obj) {
            this.c = obj;
            return this;
        }

        public a h(boolean z) {
            this.d = z;
            return this;
        }
    }

    public <T> void d(CommonCallback<T> commonCallback) {
        c(commonCallback, false);
    }

    public static a b() {
        return new a();
    }

    public static void g() {
        h("Pdd.SearchUploadFormDataModel");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void i(int i, af afVar) {
        Message0 message0 = new Message0(BotMessageConstants.LOGIN_TOKEN_EXPIRED);
        message0.put("code", Integer.valueOf(i));
        message0.put("request", afVar);
        MessageCenter.getInstance().send(message0);
    }

    private <T> QuickCall.b<String> p(CommonCallback<T> commonCallback) {
        return new AnonymousClass1(commonCallback);
    }

    public <T> void c(CommonCallback<T> commonCallback, boolean z) {
        String l = com.xunmeng.pinduoduo.basekit.http.b.a.k().l(com.aimi.android.common.http.policy.a.b().e(this.l));
        QuickCall.n(l).u(this.k).p(o()).E(z).C(commonCallback instanceof CMTCallback).z(this.m).L().w(p(commonCallback));
    }

    public <T> void e(final af afVar, final String str, final int i, final String str2, final CommonCallback<T> commonCallback, final boolean z) {
        final HttpError httpError = (HttpError) JSONFormatUtils.fromJson(str2, HttpError.class);
        Runnable runnable = new Runnable(this, httpError, str, i, z, afVar, commonCallback, str2) { // from class: com.xunmeng.pinduoduo.app_search_common.g.o

            /* renamed from: a  reason: collision with root package name */
            private final n f7809a;
            private final HttpError b;
            private final String c;
            private final int d;
            private final boolean e;
            private final af f;
            private final CommonCallback g;
            private final String h;

            @Override // java.lang.Runnable
            public void run() {
                this.f7809a.j(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7809a = this;
                this.b = httpError;
                this.c = str;
                this.d = i;
                this.e = z;
                this.f = afVar;
                this.g = commonCallback;
                this.h = str2;
            }
        };
        if (this.f7806a) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("UploadFormDataModel#onErrorCallback", runnable);
        } else {
            runnable.run();
        }
    }

    public String f() {
        ah a2;
        String str = com.pushsdk.a.d;
        try {
            com.xunmeng.pinduoduo.arch.quickcall.f v = QuickCall.n(com.xunmeng.pinduoduo.basekit.http.b.a.k().l(com.aimi.android.common.http.policy.a.b().e(this.l))).u(this.k).p(o()).E(false).C(true).z(this.m).L().v(String.class);
            if (v != null && v.c()) {
                return (String) v.h();
            }
            if (v == null) {
                return com.pushsdk.a.d;
            }
            if (v.h() == 0) {
                if (v.i() != null) {
                    str = v.i();
                }
            } else {
                str = (String) v.h();
            }
            HttpError httpError = (HttpError) JSONFormatUtils.fromJson(str, HttpError.class);
            if (httpError != null && (a2 = v.a()) != null) {
                q(a2.n(), httpError.getError_code(), false);
            }
            PLog.logE("Pdd.SearchUploadFormDataModel", "upload data failed " + str, "0");
            return str;
        } catch (Exception e) {
            PLog.e("Pdd.SearchUploadFormDataModel", "upload data error ", e);
            return com.pushsdk.a.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(HttpError httpError, String str, int i, boolean z, af afVar, CommonCallback commonCallback, String str2) {
        boolean z2 = true;
        if (httpError != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072gS\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", str, Integer.valueOf(i), httpError.toString());
            if (z) {
                if (!str.contains("apistatic") && i != 299) {
                    z2 = false;
                }
                q(afVar, httpError.getError_code(), z2);
            }
            commonCallback.onErrorWithOriginResponse(i, httpError, str2);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072gT\u0005\u0007%s\u0005\u0007%d", "0", str, Integer.valueOf(i));
            commonCallback.onFailure(new IOException("code " + i + ", but HttpError Parse Failed"));
        }
        commonCallback.onEndCall();
    }

    public n(a aVar) {
        this.l = aVar.b;
        this.k = aVar.f7808a.e();
        this.m = aVar.c;
        this.f7806a = aVar.d;
        this.n = aVar.e;
    }

    private Map<String, String> o() {
        HashMap<String, String> b = com.xunmeng.pinduoduo.aj.c.b();
        if (b == null) {
            b = new HashMap<>(4);
        }
        Map<String, String> map = this.n;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : this.n.entrySet()) {
                if (entry != null) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(b, key, value);
                    }
                }
            }
        }
        return b;
    }

    private void q(final af afVar, final int i, boolean z) {
        if (i == 40001 || i == 406001) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072gG\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", afVar.j().toString(), Integer.valueOf(i), Boolean.valueOf(z));
            if (z && com.xunmeng.pinduoduo.apollo.a.l().s("ab_ignore_downgrade_response_40001_4850", true)) {
                return;
            }
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("UploadFormDataModel#sendLoginApiMessage", new Runnable(i, afVar) { // from class: com.xunmeng.pinduoduo.app_search_common.g.p

                /* renamed from: a  reason: collision with root package name */
                private final int f7810a;
                private final af b;

                @Override // java.lang.Runnable
                public void run() {
                    n.i(this.f7810a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7810a = i;
                    this.b = afVar;
                }
            });
        }
    }

    public static void h(Object obj) {
        HttpCall.cancel(obj);
    }
}
