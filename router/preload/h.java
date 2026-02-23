package com.xunmeng.pinduoduo.router.preload;

import android.os.SystemClock;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonSyntaxException;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h<T> extends CMTCallback<T> implements b {
    private com.xunmeng.pinduoduo.basekit.http.c.a A;
    private volatile CommonCallback n;
    private Type p;
    private volatile T q;
    private volatile String r;
    private String s;
    private c t;
    private long v;
    private long w;
    private long x;
    private long y;
    private long z;
    private List<Runnable> o = new ArrayList(4);
    private volatile boolean u = false;

    private void B(CommonCallback commonCallback) {
        if (commonCallback instanceof c) {
            long j = this.x;
            if (j > 0) {
                ((c) commonCallback).l = j;
            }
        }
    }

    private void C(CommonCallback commonCallback) {
        if (commonCallback instanceof c) {
            long j = this.z;
            if (j > 0) {
                ((c) commonCallback).m = j;
            }
        }
    }

    private void D(c cVar) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(cVar.o, "start_request", Long.valueOf(this.v));
        com.xunmeng.pinduoduo.aop_defensor.l.I(cVar.o, "end_request", Long.valueOf(this.x));
        com.xunmeng.pinduoduo.aop_defensor.l.I(cVar.o, "start_response_success", Long.valueOf(this.z));
        com.xunmeng.pinduoduo.aop_defensor.l.I(cVar.o, "end_parse_json", Long.valueOf(this.y));
    }

    private void E(Runnable runnable) {
        if (this.n != null) {
            runnable.run();
        } else {
            this.o.add(runnable);
        }
    }

    @Override // com.xunmeng.pinduoduo.router.preload.b
    public void b() {
        HttpCall.cancel(this.s);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long e() {
        return this.w - this.v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(CommonCallback commonCallback) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("setRealCallback : ");
        if (this.q == null) {
            str = "replace callback";
        } else {
            str = "receive data";
        }
        sb.append(str);
        Logger.logI("CacheCallback", sb.toString(), "0");
        if (commonCallback instanceof c) {
            long j = this.v;
            if (j > 0) {
                ((c) commonCallback).k = j;
            }
        }
        B(commonCallback);
        if (this.q == null) {
            this.n = commonCallback;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.o);
            while (V.hasNext()) {
                ((Runnable) V.next()).run();
            }
            this.o.clear();
            this.u = true;
            return;
        }
        commonCallback.onPreCall();
        g(commonCallback);
    }

    public void g(CommonCallback commonCallback) {
        boolean z;
        if (commonCallback instanceof c) {
            c cVar = (c) commonCallback;
            cVar.p(this.q);
            StringBuilder sb = new StringBuilder();
            sb.append("continueCall ExtraInfo: ");
            if (this.A != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            Logger.logI("CacheCallback", sb.toString(), "0");
            if (this.A != null) {
                D(cVar);
                cVar.g(this.A);
            }
        }
        c cVar2 = this.t;
        if (cVar2 != null && !cVar2.n) {
            try {
                commonCallback.parseResponseStringWrapper(this.r);
            } catch (Throwable th) {
                Logger.e("CacheCallback", th);
            }
        }
        commonCallback.onResponseSuccess(CommandConfig.VIDEO_DUMP, (int) this.q, this.A);
        C(commonCallback);
        commonCallback.onEndCall();
        this.o.clear();
        this.u = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        this.n.onPreCall();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(int i, HttpError httpError, String str) {
        this.n.onErrorWithOriginResponse(i, httpError, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(int i, HttpError httpError) {
        this.n.onResponseError(i, httpError);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(Exception exc) {
        this.n.onFailure(exc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(int i, com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
        this.n.onResponseSuccess(i, (int) this.q, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m() {
        this.n.onEndCall();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
    public void onEndCall() {
        E(new Runnable(this) { // from class: com.xunmeng.pinduoduo.router.preload.i

            /* renamed from: a  reason: collision with root package name */
            private final h f20041a;

            @Override // java.lang.Runnable
            public void run() {
                this.f20041a.m();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20041a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
    public void onErrorWithOriginResponse(final int i, final HttpError httpError, final String str) {
        E(new Runnable(this, i, httpError, str) { // from class: com.xunmeng.pinduoduo.router.preload.m

            /* renamed from: a  reason: collision with root package name */
            private final h f20045a;
            private final int b;
            private final HttpError c;
            private final String d;

            @Override // java.lang.Runnable
            public void run() {
                this.f20045a.i(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20045a = this;
                this.b = i;
                this.c = httpError;
                this.d = str;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
    public void onFailure(final Exception exc) {
        E(new Runnable(this, exc) { // from class: com.xunmeng.pinduoduo.router.preload.k

            /* renamed from: a  reason: collision with root package name */
            private final h f20043a;
            private final Exception b;

            @Override // java.lang.Runnable
            public void run() {
                this.f20043a.k(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20043a = this;
                this.b = exc;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
    public void onPreCall() {
        E(new Runnable(this) { // from class: com.xunmeng.pinduoduo.router.preload.n

            /* renamed from: a  reason: collision with root package name */
            private final h f20046a;

            @Override // java.lang.Runnable
            public void run() {
                this.f20046a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20046a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
    public void onResponseError(final int i, final HttpError httpError) {
        E(new Runnable(this, i, httpError) { // from class: com.xunmeng.pinduoduo.router.preload.l

            /* renamed from: a  reason: collision with root package name */
            private final h f20044a;
            private final int b;
            private final HttpError c;

            @Override // java.lang.Runnable
            public void run() {
                this.f20044a.j(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20044a = this;
                this.b = i;
                this.c = httpError;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
    public void onResponseSuccess(final int i, T t, final com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
        boolean z;
        StringBuilder sb = new StringBuilder();
        sb.append("onResponseSuccess ExtraInfo: ");
        if (aVar != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        Logger.logI("CacheCallback", sb.toString(), "0");
        this.z = SystemClock.elapsedRealtime();
        if (this.n != null) {
            C(this.n);
            if ((this.n instanceof c) && aVar != null) {
                D((c) this.n);
                ((c) this.n).g(aVar);
            }
        }
        this.A = aVar;
        E(new Runnable(this, i, aVar) { // from class: com.xunmeng.pinduoduo.router.preload.j

            /* renamed from: a  reason: collision with root package name */
            private final h f20042a;
            private final int b;
            private final com.xunmeng.pinduoduo.basekit.http.c.a c;

            @Override // java.lang.Runnable
            public void run() {
                this.f20042a.l(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20042a = this;
                this.b = i;
                this.c = aVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
    public T parseResponseString(String str) throws Throwable {
        Object obj;
        Type type = this.p;
        if (!"class java.lang.String".equals(type.toString())) {
            if ("class org.json.JSONObject".equals(type.toString())) {
                obj = new JSONObject(str);
            } else if ("class org.json.JSONArray".equals(type.toString())) {
                obj = new JSONArray(str);
            } else {
                try {
                    return (T) JSONFormatUtils.getGson().fromJson(str, type);
                } catch (JsonSyntaxException e) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074I0\u0005\u0007%s\u0005\u0007%s", "0", str, type);
                    throw e;
                }
            }
            return obj;
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
    public T parseResponseStringWrapper(String str) throws Throwable {
        boolean z;
        StringBuilder sb = new StringBuilder();
        sb.append("parseResponseStringWrapper realCallback: ");
        sb.append(this.n);
        sb.append(" mRealCallbackSet: ");
        sb.append(this.u);
        sb.append(" responseStr: ");
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        Logger.logI("CacheCallback", sb.toString(), "0");
        this.x = SystemClock.elapsedRealtime();
        Logger.logI("CacheCallback", "parseResponseStringWrapper mRequestEndTime " + this.x, "0");
        this.r = str;
        if (this.n != null) {
            B(this.n);
            this.q = (T) this.n.parseResponseStringWrapper(str);
            this.y = SystemClock.elapsedRealtime();
        } else {
            c cVar = this.t;
            if (cVar != null && cVar.n) {
                try {
                    this.q = this.t.parseResponseStringWrapper(str);
                } catch (Exception e) {
                    Logger.e("CacheCallback", e);
                    throw e;
                }
            } else {
                this.q = (T) super.parseResponseStringWrapper(str);
            }
            this.y = SystemClock.elapsedRealtime();
            if (this.u) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Hz", "0");
                final CommonCallback commonCallback = this.n;
                this.n = null;
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Router).postAtFrontOfQueue("CacheCallback#parseResponseStringWrapper", new Runnable() { // from class: com.xunmeng.pinduoduo.router.preload.h.1
                    @Override // java.lang.Runnable
                    public void run() {
                        h.this.g(commonCallback);
                    }
                });
            }
        }
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Type type, String str, c cVar) {
        this.p = type;
        this.s = str;
        this.t = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.v = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        this.w = SystemClock.elapsedRealtime();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
    public void onResponseSuccess(int i, T t) {
    }

    @Override // com.xunmeng.pinduoduo.router.preload.b
    public String a() {
        return this.s;
    }
}
