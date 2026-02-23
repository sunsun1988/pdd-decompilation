package com.xunmeng.pinduoduo.upload.jsapi;

import android.text.TextUtils;
import android.util.Base64;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.common.upload.entity.d;
import com.xunmeng.pinduoduo.common.upload.entity.e;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.upload.jsapi.JSUploader;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSUploader extends com.aimi.android.hybrid.f.c {
    public ConcurrentHashMap<String, com.xunmeng.pinduoduo.common.upload.entity.d> b = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, com.xunmeng.pinduoduo.common.upload.entity.e> c = new ConcurrentHashMap<>();
    private CopyOnWriteArrayList<String> d = new CopyOnWriteArrayList<>();
    public PddHandler e = ThreadPool.getInstance().getMainHandler(ThreadBiz.Network);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.upload.jsapi.JSUploader$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.common.upload.b.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f25128a;
        final /* synthetic */ ICommonCallBack e;
        final /* synthetic */ boolean f;
        final /* synthetic */ ICommonCallBack g;
        final /* synthetic */ boolean h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void m(ICommonCallBack iCommonCallBack, JSONObject jSONObject) {
            iCommonCallBack.invoke(0, jSONObject);
            PLog.logI("JSUploader", "finish now thread:" + Thread.currentThread().getName(), "0");
        }

        @Override // com.xunmeng.pinduoduo.common.upload.b.e
        public void b(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075uj\u0005\u0007%s", "0", this.f25128a);
        }

        @Override // com.xunmeng.pinduoduo.common.upload.b.e
        public void d(int i, String str, com.xunmeng.pinduoduo.common.upload.entity.d dVar, String str2) {
            if (this.g == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075uv", "0");
                JSUploader.this.b.remove(this.f25128a);
                return;
            }
            if (!TextUtils.isEmpty(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("tid", this.f25128a);
                    jSONObject.put("success", true);
                    jSONObject.put("download_url", str2);
                    if (this.h) {
                        jSONObject.put("vid", dVar.cc());
                    }
                    final JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", jSONObject);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075uw\u0005\u0007%s\u0005\u0007%s", "0", this.f25128a, jSONObject2.toString());
                    if (this.f) {
                        PddHandler pddHandler = JSUploader.this.e;
                        final ICommonCallBack iCommonCallBack = this.g;
                        pddHandler.post("JSUploader#fileUpload", new Runnable(iCommonCallBack, jSONObject2) { // from class: com.xunmeng.pinduoduo.upload.jsapi.i

                            /* renamed from: a  reason: collision with root package name */
                            private final ICommonCallBack f25138a;
                            private final JSONObject b;

                            @Override // java.lang.Runnable
                            public void run() {
                                JSUploader.AnonymousClass1.m(this.f25138a, this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f25138a = iCommonCallBack;
                                this.b = jSONObject2;
                            }
                        });
                    } else {
                        this.g.invoke(0, jSONObject2);
                    }
                } catch (JSONException e) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ux\u0005\u0007%s\u0005\u0007%s", "0", this.f25128a, e.getMessage());
                    if (this.f) {
                        PddHandler pddHandler2 = JSUploader.this.e;
                        final ICommonCallBack iCommonCallBack2 = this.g;
                        pddHandler2.post("JSUploader#fileUpload", new Runnable(iCommonCallBack2) { // from class: com.xunmeng.pinduoduo.upload.jsapi.j

                            /* renamed from: a  reason: collision with root package name */
                            private final ICommonCallBack f25139a;

                            @Override // java.lang.Runnable
                            public void run() {
                                JSUploader.AnonymousClass1.l(this.f25139a);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f25139a = iCommonCallBack2;
                            }
                        });
                    } else {
                        this.g.invoke(60000, null);
                    }
                }
            } else {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("tid", this.f25128a);
                    jSONObject3.put("success", false);
                    jSONObject3.put(Consts.ERRPR_CODE, i);
                    final JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("result", jSONObject3);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075uy\u0005\u0007%s\u0005\u0007%s", "0", this.f25128a, jSONObject4.toString());
                    if (this.f) {
                        PddHandler pddHandler3 = JSUploader.this.e;
                        final ICommonCallBack iCommonCallBack3 = this.g;
                        pddHandler3.post("JSUploader#fileUpload", new Runnable(iCommonCallBack3, jSONObject4) { // from class: com.xunmeng.pinduoduo.upload.jsapi.k

                            /* renamed from: a  reason: collision with root package name */
                            private final ICommonCallBack f25140a;
                            private final JSONObject b;

                            @Override // java.lang.Runnable
                            public void run() {
                                JSUploader.AnonymousClass1.k(this.f25140a, this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f25140a = iCommonCallBack3;
                                this.b = jSONObject4;
                            }
                        });
                    } else {
                        this.g.invoke(60000, jSONObject4);
                    }
                } catch (JSONException e2) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ux\u0005\u0007%s\u0005\u0007%s", "0", this.f25128a, e2.getMessage());
                    if (this.f) {
                        PddHandler pddHandler4 = JSUploader.this.e;
                        final ICommonCallBack iCommonCallBack4 = this.g;
                        pddHandler4.post("JSUploader#fileUpload", new Runnable(iCommonCallBack4) { // from class: com.xunmeng.pinduoduo.upload.jsapi.l

                            /* renamed from: a  reason: collision with root package name */
                            private final ICommonCallBack f25141a;

                            @Override // java.lang.Runnable
                            public void run() {
                                JSUploader.AnonymousClass1.j(this.f25141a);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f25141a = iCommonCallBack4;
                            }
                        });
                    } else {
                        this.g.invoke(60000, null);
                    }
                }
            }
            JSUploader.this.b.remove(this.f25128a);
        }

        AnonymousClass1(String str, ICommonCallBack iCommonCallBack, boolean z, ICommonCallBack iCommonCallBack2, boolean z2) {
            this.f25128a = str;
            this.e = iCommonCallBack;
            this.f = z;
            this.g = iCommonCallBack2;
            this.h = z2;
        }

        @Override // com.xunmeng.pinduoduo.common.upload.b.e
        public void c(long j, long j2, com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
            if (this.e == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075uk", "0");
                return;
            }
            final JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("tid", this.f25128a);
                jSONObject2.put("uploaded_size", j);
                jSONObject2.put("file_size", j2);
                jSONObject.put("result", jSONObject2);
                if (this.f) {
                    PddHandler pddHandler = JSUploader.this.e;
                    final ICommonCallBack iCommonCallBack = this.e;
                    pddHandler.post("JSUploader#fileUpload", new Runnable(iCommonCallBack, jSONObject) { // from class: com.xunmeng.pinduoduo.upload.jsapi.g

                        /* renamed from: a  reason: collision with root package name */
                        private final ICommonCallBack f25136a;
                        private final JSONObject b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f25136a.invoke(0, this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f25136a = iCommonCallBack;
                            this.b = jSONObject;
                        }
                    });
                } else {
                    this.e.invoke(0, jSONObject);
                }
            } catch (JSONException e) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075uu\u0005\u0007%s\u0005\u0007%s", "0", this.f25128a, e.getMessage());
                if (this.f) {
                    PddHandler pddHandler2 = JSUploader.this.e;
                    final ICommonCallBack iCommonCallBack2 = this.e;
                    pddHandler2.post("JSUploader#fileUpload", new Runnable(iCommonCallBack2) { // from class: com.xunmeng.pinduoduo.upload.jsapi.h

                        /* renamed from: a  reason: collision with root package name */
                        private final ICommonCallBack f25137a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f25137a.invoke(60000, null);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f25137a = iCommonCallBack2;
                        }
                    });
                    return;
                }
                this.e.invoke(60000, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void j(ICommonCallBack iCommonCallBack) {
            iCommonCallBack.invoke(60000, null);
            PLog.logI("JSUploader", "finish now thread:" + Thread.currentThread().getName(), "0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void k(ICommonCallBack iCommonCallBack, JSONObject jSONObject) {
            iCommonCallBack.invoke(60000, jSONObject);
            PLog.logI("JSUploader", "finish now thread:" + Thread.currentThread().getName(), "0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void l(ICommonCallBack iCommonCallBack) {
            iCommonCallBack.invoke(60000, null);
            PLog.logI("JSUploader", "finish now thread:" + Thread.currentThread().getName(), "0");
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.upload.jsapi.JSUploader$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.common.upload.b.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f25129a;
        final /* synthetic */ ICommonCallBack b;
        final /* synthetic */ boolean c;
        final /* synthetic */ ICommonCallBack d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void i(ICommonCallBack iCommonCallBack, JSONObject jSONObject) {
            iCommonCallBack.invoke(0, jSONObject);
            PLog.logI("JSUploader", "finish now thread:" + Thread.currentThread().getName(), "0");
        }

        @Override // com.xunmeng.pinduoduo.common.upload.b.f
        public void onStart(com.xunmeng.pinduoduo.common.upload.entity.e eVar) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ub\u0005\u0007%s", "0", this.f25129a);
        }

        AnonymousClass2(String str, ICommonCallBack iCommonCallBack, boolean z, ICommonCallBack iCommonCallBack2) {
            this.f25129a = str;
            this.b = iCommonCallBack;
            this.c = z;
            this.d = iCommonCallBack2;
        }

        @Override // com.xunmeng.pinduoduo.common.upload.b.f
        public void onFinish(int i, String str, com.xunmeng.pinduoduo.common.upload.entity.e eVar, com.xunmeng.pinduoduo.common.upload.entity.c cVar) {
            if (this.d == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075uC", "0");
                JSUploader.this.c.remove(this.f25129a);
                return;
            }
            if (cVar != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("tid", this.f25129a);
                    jSONObject.put("success", true);
                    jSONObject.put("download_url", cVar.j());
                    jSONObject.put("width", cVar.k());
                    jSONObject.put("height", cVar.l());
                    jSONObject.put("etag", cVar.m());
                    final JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", jSONObject);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075uw\u0005\u0007%s\u0005\u0007%s", "0", this.f25129a, jSONObject2.toString());
                    if (this.c) {
                        PddHandler pddHandler = JSUploader.this.e;
                        final ICommonCallBack iCommonCallBack = this.d;
                        pddHandler.post("JSUploader#imageUpload", new Runnable(iCommonCallBack, jSONObject2) { // from class: com.xunmeng.pinduoduo.upload.jsapi.o

                            /* renamed from: a  reason: collision with root package name */
                            private final ICommonCallBack f25144a;
                            private final JSONObject b;

                            @Override // java.lang.Runnable
                            public void run() {
                                JSUploader.AnonymousClass2.i(this.f25144a, this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f25144a = iCommonCallBack;
                                this.b = jSONObject2;
                            }
                        });
                    } else {
                        this.d.invoke(0, jSONObject2);
                    }
                } catch (JSONException e) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075uD\u0005\u0007%s\u0005\u0007%s", "0", this.f25129a, e.getMessage());
                    if (this.c) {
                        PddHandler pddHandler2 = JSUploader.this.e;
                        final ICommonCallBack iCommonCallBack2 = this.d;
                        pddHandler2.post("JSUploader#imageUpload", new Runnable(iCommonCallBack2) { // from class: com.xunmeng.pinduoduo.upload.jsapi.p

                            /* renamed from: a  reason: collision with root package name */
                            private final ICommonCallBack f25145a;

                            @Override // java.lang.Runnable
                            public void run() {
                                JSUploader.AnonymousClass2.h(this.f25145a);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f25145a = iCommonCallBack2;
                            }
                        });
                    } else {
                        this.d.invoke(60000, null);
                    }
                }
            } else {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("tid", this.f25129a);
                    jSONObject3.put("success", false);
                    jSONObject3.put(Consts.ERRPR_CODE, i);
                    final JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("result", jSONObject3);
                    if (this.c) {
                        PddHandler pddHandler3 = JSUploader.this.e;
                        final ICommonCallBack iCommonCallBack3 = this.d;
                        pddHandler3.post("JSUploader#imageUpload", new Runnable(iCommonCallBack3, jSONObject4) { // from class: com.xunmeng.pinduoduo.upload.jsapi.q

                            /* renamed from: a  reason: collision with root package name */
                            private final ICommonCallBack f25146a;
                            private final JSONObject b;

                            @Override // java.lang.Runnable
                            public void run() {
                                JSUploader.AnonymousClass2.g(this.f25146a, this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f25146a = iCommonCallBack3;
                                this.b = jSONObject4;
                            }
                        });
                    } else {
                        this.d.invoke(60000, jSONObject4);
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075uy\u0005\u0007%s\u0005\u0007%s", "0", this.f25129a, jSONObject4.toString());
                } catch (JSONException e2) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075uD\u0005\u0007%s\u0005\u0007%s", "0", this.f25129a, e2.getMessage());
                    if (this.c) {
                        PddHandler pddHandler4 = JSUploader.this.e;
                        final ICommonCallBack iCommonCallBack4 = this.d;
                        pddHandler4.post("JSUploader#imageUpload", new Runnable(iCommonCallBack4) { // from class: com.xunmeng.pinduoduo.upload.jsapi.r

                            /* renamed from: a  reason: collision with root package name */
                            private final ICommonCallBack f25147a;

                            @Override // java.lang.Runnable
                            public void run() {
                                JSUploader.AnonymousClass2.f(this.f25147a);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f25147a = iCommonCallBack4;
                            }
                        });
                    } else {
                        this.d.invoke(60000, null);
                    }
                }
            }
            JSUploader.this.c.remove(this.f25129a);
        }

        @Override // com.xunmeng.pinduoduo.common.upload.b.f
        public void onProgressChange(long j, long j2, com.xunmeng.pinduoduo.common.upload.entity.e eVar) {
            if (this.b == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075uc", "0");
                return;
            }
            final JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("tid", this.f25129a);
                jSONObject2.put("uploaded_size", j);
                jSONObject2.put("file_size", j2);
                jSONObject.put("result", jSONObject2);
                if (this.c) {
                    PddHandler pddHandler = JSUploader.this.e;
                    final ICommonCallBack iCommonCallBack = this.b;
                    pddHandler.post("JSUploader#imageUpload", new Runnable(iCommonCallBack, jSONObject) { // from class: com.xunmeng.pinduoduo.upload.jsapi.m

                        /* renamed from: a  reason: collision with root package name */
                        private final ICommonCallBack f25142a;
                        private final JSONObject b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f25142a.invoke(0, this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f25142a = iCommonCallBack;
                            this.b = jSONObject;
                        }
                    });
                } else {
                    this.b.invoke(0, jSONObject);
                }
            } catch (JSONException e) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ud\u0005\u0007%s\u0005\u0007%s", "0", this.f25129a, e.getMessage());
                if (this.c) {
                    PddHandler pddHandler2 = JSUploader.this.e;
                    final ICommonCallBack iCommonCallBack2 = this.b;
                    pddHandler2.post("JSUploader#imageUpload", new Runnable(iCommonCallBack2) { // from class: com.xunmeng.pinduoduo.upload.jsapi.n

                        /* renamed from: a  reason: collision with root package name */
                        private final ICommonCallBack f25143a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f25143a.invoke(60000, null);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f25143a = iCommonCallBack2;
                        }
                    });
                    return;
                }
                this.b.invoke(60000, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(ICommonCallBack iCommonCallBack) {
            iCommonCallBack.invoke(60000, null);
            PLog.logI("JSUploader", "finish now thread:" + Thread.currentThread().getName(), "0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void g(ICommonCallBack iCommonCallBack, JSONObject jSONObject) {
            iCommonCallBack.invoke(60000, jSONObject);
            PLog.logI("JSUploader", "finish now thread:" + Thread.currentThread().getName(), "0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void h(ICommonCallBack iCommonCallBack) {
            iCommonCallBack.invoke(60000, null);
            PLog.logI("JSUploader", "finish now thread:" + Thread.currentThread().getName(), "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$cancel$4$JSUploader(ICommonCallBack iCommonCallBack) {
        iCommonCallBack.invoke(0, null);
        PLog.logI("JSUploader", "cancel now thread:" + Thread.currentThread().getName(), "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$fileUpload$0$JSUploader(ICommonCallBack iCommonCallBack, JSONObject jSONObject) {
        iCommonCallBack.invoke(0, jSONObject);
        PLog.logI("JSUploader", "all now thread:" + Thread.currentThread().getName(), "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$imageUpload$2$JSUploader(ICommonCallBack iCommonCallBack, JSONObject jSONObject) {
        iCommonCallBack.invoke(0, jSONObject);
        PLog.logI("JSUploader", "all now thread:" + Thread.currentThread().getName(), "0");
    }

    private com.xunmeng.pinduoduo.common.upload.b.e a(ICommonCallBack<JSONObject> iCommonCallBack, ICommonCallBack<JSONObject> iCommonCallBack2, String str, boolean z, boolean z2) {
        return new AnonymousClass1(str, iCommonCallBack, z, iCommonCallBack2, z2);
    }

    private com.xunmeng.pinduoduo.common.upload.b.f a(ICommonCallBack<JSONObject> iCommonCallBack, ICommonCallBack<JSONObject> iCommonCallBack2, String str, boolean z) {
        return new AnonymousClass2(str, iCommonCallBack, z, iCommonCallBack2);
    }

    @JsInterface
    public void cancel(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        boolean z;
        PLog.logI("JSUploader", "cancel request:" + bridgeRequest.toString(), "0");
        boolean optBoolean = bridgeRequest.optBoolean("callback_main", false);
        PLog.logI("JSUploader", "callback main:" + optBoolean, "0");
        String optString = bridgeRequest.optString("tid", com.pushsdk.a.d);
        boolean z2 = true;
        if (this.b.containsKey(optString)) {
            com.xunmeng.pinduoduo.common.upload.entity.d dVar = (com.xunmeng.pinduoduo.common.upload.entity.d) com.xunmeng.pinduoduo.aop_defensor.l.g(this.b, optString);
            if (dVar != null) {
                GalerieService.getInstance().cancelAsyncUpload(dVar);
                this.b.remove(optString);
                PLog.logI("JSUploader", "cancel task:" + optString, "0");
                z = true;
            } else {
                z = false;
            }
            this.d.remove(optString);
        } else {
            z = false;
        }
        if (this.c.containsKey(optString)) {
            com.xunmeng.pinduoduo.common.upload.entity.e eVar = (com.xunmeng.pinduoduo.common.upload.entity.e) com.xunmeng.pinduoduo.aop_defensor.l.g(this.c, optString);
            if (eVar != null) {
                GalerieService.getInstance().cancelAsyncUpload(eVar);
                this.c.remove(optString);
                PLog.logI("JSUploader", "cancel image task:" + optString, "0");
            } else {
                z2 = z;
            }
            this.d.remove(optString);
            z = z2;
        }
        if (z) {
            PLog.logI("JSUploader", "cancel success:" + optString, "0");
            if (optBoolean) {
                this.e.post("JSUploader#cancel", new Runnable(iCommonCallBack) { // from class: com.xunmeng.pinduoduo.upload.jsapi.e

                    /* renamed from: a  reason: collision with root package name */
                    private final ICommonCallBack f25134a;

                    @Override // java.lang.Runnable
                    public void run() {
                        JSUploader.lambda$cancel$4$JSUploader(this.f25134a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25134a = iCommonCallBack;
                    }
                });
                return;
            } else {
                iCommonCallBack.invoke(0, null);
                return;
            }
        }
        PLog.logI("JSUploader", "cancel failed, not found task: " + optString, "0");
        if (optBoolean) {
            this.e.post("JSUploader#cancel", new Runnable(iCommonCallBack) { // from class: com.xunmeng.pinduoduo.upload.jsapi.f

                /* renamed from: a  reason: collision with root package name */
                private final ICommonCallBack f25135a;

                @Override // java.lang.Runnable
                public void run() {
                    JSUploader.lambda$cancel$5$JSUploader(this.f25135a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25135a = iCommonCallBack;
                }
            });
        } else {
            iCommonCallBack.invoke(60000, null);
        }
    }

    @JsInterface
    public void fileUpload(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) throws JSONException {
        boolean z;
        PLog.logI("JSUploader", "upload request:" + bridgeRequest.toString(), "0");
        boolean optBoolean = bridgeRequest.optBoolean("create_media", false);
        String optString = bridgeRequest.optString("external_signature", null);
        String optString2 = bridgeRequest.optString("specific_upload_host", null);
        boolean optBoolean2 = bridgeRequest.optBoolean("callback_main", false);
        PLog.logI("JSUploader", "callback main:" + optBoolean2, "0");
        String optString3 = bridgeRequest.optString("bucket_tag");
        String optString4 = bridgeRequest.optString("access_token");
        boolean optBoolean3 = bridgeRequest.optBoolean("need_auth");
        String optString5 = bridgeRequest.optString("file_path");
        boolean optBoolean4 = bridgeRequest.optBoolean("auto_cancel", false);
        String optString6 = bridgeRequest.optString("media_type");
        int optInt = bridgeRequest.optInt("retry_count");
        int optInt2 = bridgeRequest.optInt("url_sign");
        ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("progress_receiver");
        ICommonCallBack<JSONObject> optBridgeCallback2 = bridgeRequest.optBridgeCallback("complete_receiver");
        String str = StringUtil.get32UUID();
        com.xunmeng.pinduoduo.common.upload.b.e a2 = a(optBridgeCallback, optBridgeCallback2, str, optBoolean2, optBoolean);
        boolean z2 = true;
        if (optInt2 == 1) {
            z = true;
        } else {
            z = false;
        }
        if (optInt2 != 2) {
            z2 = false;
        }
        if (TextUtils.isEmpty(optString4) && optBoolean3) {
            optString4 = com.aimi.android.common.auth.b.f();
            PLog.logI("JSUploader", "need auth, get token:" + com.xunmeng.pinduoduo.net_base.hera.a.b.a(optString4), "0");
        }
        com.xunmeng.pinduoduo.common.upload.entity.d N = d.a.M().S(optString4).ag(a2).W(optString3).X(optString6).V(optString5).aa(optInt).al(optString).Z(optString2).ae(z).ad(z2).N();
        com.xunmeng.pinduoduo.aop_defensor.l.J(this.b, str, N);
        PLog.logI("JSUploader", "map add uuid:" + str, "0");
        if (optBoolean4) {
            this.d.add(str);
        }
        if (!TextUtils.isEmpty(str)) {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", str);
            if (optBoolean2) {
                this.e.post("JSUploader#fileUpload", new Runnable(iCommonCallBack, jSONObject) { // from class: com.xunmeng.pinduoduo.upload.jsapi.a

                    /* renamed from: a  reason: collision with root package name */
                    private final ICommonCallBack f25130a;
                    private final JSONObject b;

                    @Override // java.lang.Runnable
                    public void run() {
                        JSUploader.lambda$fileUpload$0$JSUploader(this.f25130a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25130a = iCommonCallBack;
                        this.b = jSONObject;
                    }
                });
            } else {
                iCommonCallBack.invoke(0, jSONObject);
            }
            if (!optBoolean) {
                GalerieService.getInstance().asyncUpload(N);
                return;
            } else {
                GalerieService.getInstance().asyncVideoUpload(N);
                return;
            }
        }
        PLog.logI("JSUploader", "upload req id is " + str + " , start failed.", "0");
        if (optBoolean2) {
            this.e.post("JSUploader#fileUpload", new Runnable(iCommonCallBack) { // from class: com.xunmeng.pinduoduo.upload.jsapi.b

                /* renamed from: a  reason: collision with root package name */
                private final ICommonCallBack f25131a;

                @Override // java.lang.Runnable
                public void run() {
                    JSUploader.lambda$fileUpload$1$JSUploader(this.f25131a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25131a = iCommonCallBack;
                }
            });
        } else {
            iCommonCallBack.invoke(60000, null);
        }
    }

    @JsInterface
    public void imageUpload(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) throws JSONException {
        boolean z;
        PLog.logI("JSUploader", "image request:" + bridgeRequest.toString(), "0");
        String optString = bridgeRequest.optString("external_signature", null);
        String optString2 = bridgeRequest.optString("specific_upload_host", null);
        String optString3 = bridgeRequest.optString("image_data_base64", null);
        byte[] bArr = new byte[0];
        if (!TextUtils.isEmpty(optString3)) {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                bArr = Base64.decode(optString3, 0);
                PLog.logI("JSUploader", "parse base64 cost:" + (System.currentTimeMillis() - currentTimeMillis), "0");
            } catch (Exception unused) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075tu", "0");
            }
        }
        boolean optBoolean = bridgeRequest.optBoolean("callback_main", false);
        PLog.logI("JSUploader", "callback main:" + optBoolean, "0");
        String optString4 = bridgeRequest.optString("bucket_tag");
        String optString5 = bridgeRequest.optString("access_token");
        boolean optBoolean2 = bridgeRequest.optBoolean("need_auth");
        String optString6 = bridgeRequest.optString("file_path");
        boolean optBoolean3 = bridgeRequest.optBoolean("auto_cancel", false);
        String optString7 = bridgeRequest.optString("media_type");
        int optInt = bridgeRequest.optInt("retry_count");
        int optInt2 = bridgeRequest.optInt("url_sign");
        ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("progress_receiver");
        byte[] bArr2 = bArr;
        ICommonCallBack<JSONObject> optBridgeCallback2 = bridgeRequest.optBridgeCallback("complete_receiver");
        String str = StringUtil.get32UUID();
        com.xunmeng.pinduoduo.common.upload.b.f a2 = a(optBridgeCallback, optBridgeCallback2, str, optBoolean);
        boolean z2 = true;
        if (optInt2 != 1) {
            z2 = false;
        }
        if (optInt2 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (TextUtils.isEmpty(optString5) && optBoolean2) {
            optString5 = com.aimi.android.common.auth.b.f();
            PLog.logI("JSUploader", "need auth, get token:" + com.xunmeng.pinduoduo.net_base.hera.a.b.a(optString5), "0");
        }
        com.xunmeng.pinduoduo.common.upload.entity.e J = e.a.I().K(optString5).T(a2).N(optString4).O(optString7).M(optString6).Q(optInt).W(optString).P(optString2).R(bArr2).Y(z2).X(z).J();
        com.xunmeng.pinduoduo.aop_defensor.l.J(this.c, str, J);
        PLog.logI("JSUploader", "image map add uuid:" + str, "0");
        if (optBoolean3) {
            this.d.add(str);
        }
        if (!TextUtils.isEmpty(str)) {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", str);
            if (optBoolean) {
                this.e.post("JSUploader#imageUpload", new Runnable(iCommonCallBack, jSONObject) { // from class: com.xunmeng.pinduoduo.upload.jsapi.c

                    /* renamed from: a  reason: collision with root package name */
                    private final ICommonCallBack f25132a;
                    private final JSONObject b;

                    @Override // java.lang.Runnable
                    public void run() {
                        JSUploader.lambda$imageUpload$2$JSUploader(this.f25132a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25132a = iCommonCallBack;
                        this.b = jSONObject;
                    }
                });
            } else {
                iCommonCallBack.invoke(0, jSONObject);
            }
            GalerieService.getInstance().asyncUpload(J);
            return;
        }
        PLog.logI("JSUploader", "image upload req id is " + str + " , start failed.", "0");
        if (optBoolean) {
            this.e.post("JSUploader#imageUpload", new Runnable(iCommonCallBack) { // from class: com.xunmeng.pinduoduo.upload.jsapi.d

                /* renamed from: a  reason: collision with root package name */
                private final ICommonCallBack f25133a;

                @Override // java.lang.Runnable
                public void run() {
                    JSUploader.lambda$imageUpload$3$JSUploader(this.f25133a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25133a = iCommonCallBack;
                }
            });
        } else {
            iCommonCallBack.invoke(60000, null);
        }
    }

    @Override // com.aimi.android.hybrid.f.c, com.aimi.android.hybrid.f.a
    public void onDestroy() {
        com.xunmeng.pinduoduo.common.upload.entity.e eVar;
        com.xunmeng.pinduoduo.common.upload.entity.d dVar;
        Iterator<String> it = this.d.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (this.b.containsKey(next) && (dVar = (com.xunmeng.pinduoduo.common.upload.entity.d) com.xunmeng.pinduoduo.aop_defensor.l.g(this.b, next)) != null) {
                GalerieService.getInstance().cancelAsyncUpload(dVar);
                this.b.remove(next);
                this.d.remove(next);
                PLog.logI("JSUploader", "onDestroy:cancel task:" + next, "0");
            }
            if (this.c.containsKey(next) && (eVar = (com.xunmeng.pinduoduo.common.upload.entity.e) com.xunmeng.pinduoduo.aop_defensor.l.g(this.c, next)) != null) {
                GalerieService.getInstance().cancelAsyncUpload(eVar);
                this.c.remove(next);
                this.d.remove(next);
                PLog.logI("JSUploader", "onDestroy:cancel image task:" + next, "0");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$cancel$5$JSUploader(ICommonCallBack iCommonCallBack) {
        iCommonCallBack.invoke(60000, null);
        PLog.logI("JSUploader", "cancel now thread:" + Thread.currentThread().getName(), "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$fileUpload$1$JSUploader(ICommonCallBack iCommonCallBack) {
        iCommonCallBack.invoke(60000, null);
        PLog.logI("JSUploader", "all now thread:" + Thread.currentThread().getName(), "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$imageUpload$3$JSUploader(ICommonCallBack iCommonCallBack) {
        iCommonCallBack.invoke(60000, null);
        PLog.logI("JSUploader", "all now thread:" + Thread.currentThread().getName(), "0");
    }
}
