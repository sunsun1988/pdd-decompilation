package com.xunmeng.pinduoduo.app_favorite_mall.e;

import android.arch.lifecycle.ViewModelProviders;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.apm.ArrivalApmViewModel;
import com.xunmeng.pinduoduo.app_favorite_mall.b.c;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallsResponse;
import com.xunmeng.pinduoduo.app_favorite_mall.f.aa;
import com.xunmeng.pinduoduo.app_favorite_mall.f.g;
import com.xunmeng.pinduoduo.app_favorite_mall.f.p;
import com.xunmeng.pinduoduo.app_favorite_mall.f.s;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.ao.a<FavoriteMallInfo, com.xunmeng.pinduoduo.app_favorite_mall.entity.a, c.b> implements com.xunmeng.pinduoduo.app_favorite_mall.b.a, c.a {
    public static com.android.efix.a i;
    private final int Y;
    private int Z;
    private Bundle aa;
    private String ab;
    private boolean ac;
    private boolean ad;
    private boolean ae;
    private int af;
    private HttpError ag;
    public boolean j;
    public JsonObject k;
    public boolean l;

    private void ah(String str, Object obj, HashMap<String, String> hashMap) {
        if (com.android.efix.d.c(new Object[]{str, obj, hashMap}, this, i, false, 3823).f1422a) {
            return;
        }
        PLog.logI("ArrivalGeneratePresenterV2", "refresh isRefresh=" + this.ac, "0");
        if (this.ac) {
            return;
        }
        e(true);
        HttpCall.Builder callback = HttpCall.get().method("POST").tag(obj).url(str).header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(new com.xunmeng.pinduoduo.router.preload.c<com.xunmeng.pinduoduo.app_favorite_mall.entity.b>() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.e.a.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7380a;

            @Override // com.xunmeng.pinduoduo.router.preload.c, com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public com.xunmeng.pinduoduo.app_favorite_mall.entity.b parseResponseString(String str2) throws Throwable {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str2}, this, f7380a, false, 3808);
                if (c.f1422a) {
                    return (com.xunmeng.pinduoduo.app_favorite_mall.entity.b) c.b;
                }
                if (a.this.j) {
                    a.this.o(CommandConfig.VIDEO_DUMP, str2);
                }
                return (com.xunmeng.pinduoduo.app_favorite_mall.entity.b) super.parseResponseString(str2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i2, com.xunmeng.pinduoduo.app_favorite_mall.entity.b bVar, com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
                FragmentActivity activity;
                if (com.android.efix.d.c(new Object[]{new Integer(i2), bVar, aVar}, this, f7380a, false, 3810).f1422a) {
                    return;
                }
                super.onResponseSuccess(i2, (int) bVar, aVar);
                c.b x = a.this.x();
                try {
                    if (p.x() && (x instanceof Fragment) && aVar != null && aVar.d() != 0 && (activity = ((Fragment) x).getActivity()) != null) {
                        ((ArrivalApmViewModel) ViewModelProviders.of(activity).get(ArrivalApmViewModel.class)).c(aVar.d());
                    }
                } catch (Throwable th) {
                    Logger.e("ArrivalGeneratePresenterV2", th);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i2, com.xunmeng.pinduoduo.app_favorite_mall.entity.b bVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), bVar}, this, f7380a, false, 3812).f1422a) {
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u000724z", "0");
                com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar = null;
                if (bVar != null) {
                    aVar = com.xunmeng.pinduoduo.app_favorite_mall.f.d.b(bVar);
                }
                a.this.l = true;
                a.this.s(aVar);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f7380a, false, 3817).f1422a) {
                    return;
                }
                super.onEndCall();
                a.this.e(false);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                String str2;
                c.b bVar;
                if (com.android.efix.d.c(new Object[]{exc}, this, f7380a, false, 3814).f1422a) {
                    return;
                }
                super.onFailure(exc);
                StringBuilder sb = new StringBuilder();
                sb.append("onFailure e=");
                if (exc != null) {
                    str2 = l.s(exc);
                } else {
                    str2 = com.pushsdk.a.d;
                }
                sb.append(str2);
                PLog.logI("ArrivalGeneratePresenterV2", sb.toString(), "0");
                if (p.j()) {
                    a.this.C(true, -1, null);
                    a.this.q();
                    return;
                }
                com.xunmeng.pinduoduo.app_favorite_mall.entity.a p = a.this.p();
                if (p != null) {
                    a.this.t(p);
                    return;
                }
                a.this.e(false);
                if (a.this.U != null && (bVar = (c.b) a.this.U.get()) != null) {
                    bVar.x(-1);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                String str2;
                if (com.android.efix.d.c(new Object[]{new Integer(i2), httpError}, this, f7380a, false, 3816).f1422a) {
                    return;
                }
                super.onResponseError(i2, httpError);
                StringBuilder sb = new StringBuilder();
                sb.append("onResponseError httpError=");
                if (httpError != null) {
                    str2 = httpError.getError_msg();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                sb.append(str2);
                PLog.logI("ArrivalGeneratePresenterV2", sb.toString(), "0");
                if (p.j()) {
                    a.this.C(false, i2, httpError);
                    a.this.q();
                    return;
                }
                com.xunmeng.pinduoduo.app_favorite_mall.entity.a p = a.this.p();
                if (p != null) {
                    a.this.t(p);
                    return;
                }
                a.this.e(false);
                c.b x = a.this.x();
                if (x != null) {
                    x.y(i2, httpError);
                }
            }
        });
        Bundle bundle = this.aa;
        if (bundle == null) {
            callback.build().execute();
        } else {
            com.xunmeng.pinduoduo.router.preload.d.b(bundle, callback);
        }
    }

    public void D() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 3849).f1422a) {
            return;
        }
        this.S.clear();
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.a
    public void K(com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar) {
        c.b bVar;
        if (com.android.efix.d.c(new Object[]{aVar}, this, i, false, 3845).f1422a) {
            return;
        }
        if (aVar != null) {
            t(aVar);
            return;
        }
        e(false);
        if (x() != null && this.U != null && (bVar = (c.b) this.U.get()) != null) {
            if (this.ae) {
                bVar.x(-1);
            } else {
                bVar.y(this.af, this.ag);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.c.a
    public void a(Object obj, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, i, false, 3819).f1422a) {
            return;
        }
        m(obj, z, this.ab, z2);
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.c.a
    public void b(Object obj) {
        if (com.android.efix.d.c(new Object[]{obj}, this, i, false, 3820).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000724B", "0");
        c.b bVar = (c.b) this.U.get();
        if (bVar == null) {
            return;
        }
        String str = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/light/mall/integration/refresh";
        HashMap<String, String> hashMap = new HashMap<>(2);
        l.K(hashMap, "list_id", this.ab);
        if (bVar.u()) {
            l.K(hashMap, "source_type", String.valueOf(com.xunmeng.pinduoduo.app_favorite_mall.d.b.a().b()));
        } else {
            l.K(hashMap, "source_type", String.valueOf(com.xunmeng.pinduoduo.app_favorite_mall.d.b.a().b()));
        }
        HttpCall.get().method("POST").tag(obj).url(str).retryCnt(10).header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(new CMTCallback<com.xunmeng.pinduoduo.app_favorite_mall.entity.a>() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.e.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7379a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar) {
                c.b x;
                if (!com.android.efix.d.c(new Object[]{new Integer(i2), aVar}, this, f7379a, false, 3803).f1422a && (x = a.this.x()) != null) {
                    x.v(aVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f7379a, false, 3807).f1422a) {
                    return;
                }
                super.onFailure(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), httpError}, this, f7379a, false, 3806).f1422a) {
                    return;
                }
                super.onResponseError(i2, httpError);
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.c.a
    public void c(Object obj) {
        int i2;
        if (com.android.efix.d.c(new Object[]{obj}, this, i, false, 3831).f1422a) {
            return;
        }
        PLog.logI("ArrivalGeneratePresenterV2", "loadMore isRefreshing=" + this.ac + ",isRecMallMode=" + this.ad, "0");
        if (this.ac) {
            return;
        }
        if (this.Q < 2 && p.d()) {
            try {
                aa.a(s.a());
            } catch (Exception e) {
                aa.a(l.s(e));
                PLog.logE("ArrivalGeneratePresenterV2", "loadMore" + l.s(e), "0");
            }
        } else if (x() == null) {
        } else {
            String str = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/light/feeds/integration/list/render";
            JsonObject jsonObject = new JsonObject();
            if (this.Q == 2) {
                i2 = this.Z;
            } else {
                i2 = this.Z + (this.Y * (this.Q - 2));
            }
            jsonObject.addProperty("offset", String.valueOf(i2));
            jsonObject.addProperty("count", String.valueOf(this.Y));
            jsonObject.addProperty("list_id", this.ab);
            if (this.ad) {
                jsonObject.addProperty("list_type", "2");
            } else {
                jsonObject.addProperty("list_type", "1");
                jsonObject.add("transmission", this.k);
                if (this.k == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u000725b", "0");
                }
            }
            HttpCall.get().method("POST").tag(obj).url(str).header(com.xunmeng.pinduoduo.aj.c.b()).params(jsonObject.toString()).callback(new CMTCallback<com.xunmeng.pinduoduo.app_favorite_mall.entity.a>() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.e.a.4

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f7383a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public com.xunmeng.pinduoduo.app_favorite_mall.entity.a parseResponseString(String str2) throws Throwable {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{str2}, this, f7383a, false, 3809);
                    if (c.f1422a) {
                        return (com.xunmeng.pinduoduo.app_favorite_mall.entity.a) c.b;
                    }
                    try {
                        com.xunmeng.pinduoduo.app_favorite_mall.entity.b bVar = (com.xunmeng.pinduoduo.app_favorite_mall.entity.b) new Gson().fromJson(str2, (Class<Object>) com.xunmeng.pinduoduo.app_favorite_mall.entity.b.class);
                        if (bVar == null) {
                            return null;
                        }
                        return com.xunmeng.pinduoduo.app_favorite_mall.f.d.b(bVar);
                    } catch (Exception unused) {
                        PLog.logE(com.pushsdk.a.d, "\u0005\u0007250\u0005\u0007%s\u0005\u0007%s", "0", str2, com.xunmeng.pinduoduo.app_favorite_mall.entity.a.class);
                        return null;
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i3, com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i3), aVar}, this, f7383a, false, 3811).f1422a) {
                        return;
                    }
                    a.H(a.this);
                    if (aVar != null) {
                        a.this.k = aVar.B();
                        List<FavoriteMallInfo> c = com.xunmeng.pinduoduo.app_favorite_mall.entity.a.c(aVar);
                        CollectionUtils.removeDuplicate(c);
                        CollectionUtils.removeDuplicate(a.this.S, c);
                        if (c != null) {
                            a.this.S.addAll(c);
                        }
                    }
                    c.b x = a.this.x();
                    if (x != null) {
                        x.N(i3, aVar, a.this.d(aVar));
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    c.b bVar;
                    if (com.android.efix.d.c(new Object[]{exc}, this, f7383a, false, 3813).f1422a) {
                        return;
                    }
                    super.onFailure(exc);
                    if (a.this.U != null && (bVar = (c.b) a.this.U.get()) != null) {
                        bVar.t(-1);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i3, HttpError httpError) {
                    c.b bVar;
                    if (com.android.efix.d.c(new Object[]{new Integer(i3), httpError}, this, f7383a, false, 3815).f1422a) {
                        return;
                    }
                    super.onResponseError(i3, httpError);
                    if (a.this.U != null && (bVar = (c.b) a.this.U.get()) != null) {
                        bVar.t(i3);
                    }
                }
            }).build().execute();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.c.a
    public boolean d(com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, i, false, 3837);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean D = com.xunmeng.pinduoduo.app_favorite_mall.entity.f.D(aVar);
        if (aVar != null) {
            if (D) {
                FavoriteMallsResponse l = aVar.l();
                if (l != null) {
                    return l.isHasMore();
                }
            } else {
                FavoriteMallsResponse a2 = aVar.a();
                if (a2 != null) {
                    return a2.isHasMore();
                }
            }
        }
        return false;
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, i, false, 3833).f1422a) {
            return;
        }
        X();
    }

    @Override // com.xunmeng.pinduoduo.ao.a, com.xunmeng.pinduoduo.app_favorite_mall.b.c.a
    public void e(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, i, false, 3842).f1422a) {
            return;
        }
        super.e(z);
        this.ac = z;
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.c.a
    public void f(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, i, false, 3834).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = com.xunmeng.pinduoduo.t.a.u();
        }
        this.ab = str;
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.c.a
    public void h() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 3828).f1422a) {
            return;
        }
        g.a();
    }

    public void m(Object obj, boolean z, String str, boolean z2) {
        if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0), str, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, i, false, 3821).f1422a) {
            return;
        }
        n(obj, z, str, z2, null);
    }

    public void n(Object obj, boolean z, String str, boolean z2, HashMap<String, String> hashMap) {
        if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0), str, new Byte(z2 ? (byte) 1 : (byte) 0), hashMap}, this, i, false, 3822).f1422a) {
            return;
        }
        if (((c.b) this.U.get()) == null && !z) {
            return;
        }
        String str2 = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/light/feeds/integration/render";
        HashMap<String, String> hashMap2 = new HashMap<>(8);
        l.K(hashMap2, "offset", "0");
        l.K(hashMap2, "count", com.pushsdk.a.d + this.Z);
        l.K(hashMap2, "list_id", str);
        if (z2) {
            l.K(hashMap2, "refresh_type", "1");
        }
        l.K(hashMap2, "source_type", String.valueOf(com.xunmeng.pinduoduo.app_favorite_mall.d.b.a().b()));
        if (hashMap != null && !hashMap.isEmpty()) {
            hashMap2.putAll(hashMap);
        }
        ah(str2, obj, hashMap2);
    }

    public void o(int i2, String str) {
        JSONObject optJSONObject;
        if (com.android.efix.d.c(new Object[]{new Integer(i2), str}, this, i, false, 3824).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject a2 = k.a(str);
            JSONObject optJSONObject2 = a2.optJSONObject("feeds");
            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("context")) != null) {
                optJSONObject.remove("new_feeds_num");
                optJSONObject.remove("new_feeds_content");
            }
            final String jSONObject = a2.toString();
            if (TextUtils.isEmpty(jSONObject)) {
                return;
            }
            ThreadPool.getInstance().computeTask(ThreadBiz.Search, "ArrivalGeneratePresenterV2#saveListDiscCache", new Runnable(jSONObject) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.e.b

                /* renamed from: a  reason: collision with root package name */
                private final String f7384a;

                @Override // java.lang.Runnable
                public void run() {
                    com.aimi.android.common.util.c.f1119a.put(MD5Utils.digest(g.b()), this.f7384a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7384a = jSONObject;
                }
            });
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public com.xunmeng.pinduoduo.app_favorite_mall.entity.a p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, i, false, 3825);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.app_favorite_mall.entity.a) c.b;
        }
        if (!this.j) {
            return null;
        }
        String str = com.aimi.android.common.util.c.f1119a.get(MD5Utils.digest(g.b()));
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return com.xunmeng.pinduoduo.app_favorite_mall.f.d.a(str);
    }

    public void q() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 3826).f1422a) {
            return;
        }
        r(this);
    }

    public void r(final com.xunmeng.pinduoduo.app_favorite_mall.b.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, i, false, 3827).f1422a || !this.j) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Search, "ArrivalGeneratePresenterV2#getListDataDiscCache01", new Runnable() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.e.a.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7381a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f7381a, false, 3805).f1422a || com.xunmeng.pinduoduo.app_favorite_mall.d.a.f7377a.m() != null) {
                    return;
                }
                String str = com.aimi.android.common.util.c.f1119a.get(MD5Utils.digest(g.b()));
                final com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar2 = null;
                if (!TextUtils.isEmpty(str)) {
                    aVar2 = com.xunmeng.pinduoduo.app_favorite_mall.f.d.a(str);
                }
                com.xunmeng.pinduoduo.app_favorite_mall.d.a.f7377a.l(aVar2);
                if (aVar != null) {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("ArrivalGeneratePresenterV2#getListDataDiscCache02", new Runnable() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.e.a.3.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f7382a;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (com.android.efix.d.c(new Object[0], this, f7382a, false, 3804).f1422a) {
                                return;
                            }
                            aVar.K(aVar2);
                        }
                    });
                }
            }
        });
    }

    public void s(com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar) {
        c.b x;
        if (com.android.efix.d.c(new Object[]{aVar}, this, i, false, 3829).f1422a || (x = x()) == null) {
            return;
        }
        e(false);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000724z", "0");
        this.Q = 2;
        this.S.clear();
        if (aVar != null) {
            this.ad = com.xunmeng.pinduoduo.app_favorite_mall.entity.a.D(aVar);
            this.k = aVar.B();
            List<FavoriteMallInfo> c = com.xunmeng.pinduoduo.app_favorite_mall.entity.a.c(aVar);
            CollectionUtils.removeDuplicate(c);
            CollectionUtils.removeDuplicate(this.S, c);
            if (c != null) {
                this.S.addAll(c);
            }
            x.M(CommandConfig.VIDEO_DUMP, aVar, d(aVar));
            return;
        }
        x.x(-1);
    }

    public void t(com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, i, false, 3830).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000724Y", "0");
        s(aVar);
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: w */
    public void attachView(c.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, i, false, 3832).f1422a) {
            return;
        }
        W(bVar);
    }

    public c.b x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, i, false, 3839);
        if (c.f1422a) {
            return (c.b) c.b;
        }
        if (this.U == null) {
            return null;
        }
        return (c.b) this.U.get();
    }

    public a(c.b bVar, Bundle bundle) {
        super(bVar, com.xunmeng.pinduoduo.app_favorite_mall.entity.a.class);
        int i2;
        if (p.w()) {
            i2 = 10;
        } else {
            i2 = 20;
        }
        this.Y = i2;
        this.ab = com.pushsdk.a.d;
        this.j = p.c();
        this.ad = false;
        this.l = false;
        this.Z = 5;
        this.aa = bundle;
        this.V = false;
    }

    static /* synthetic */ int H(a aVar) {
        int i2 = aVar.Q + 1;
        aVar.Q = i2;
        return i2;
    }

    public void C(boolean z, int i2, HttpError httpError) {
        this.ae = z;
        this.af = i2;
        this.ag = httpError;
    }

    public void A(boolean z) {
        this.ad = z;
    }

    public void v(int i2) {
        this.Q = i2;
    }

    public void z(JsonObject jsonObject) {
        this.k = jsonObject;
    }

    public boolean B() {
        return this.l;
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.c.a
    public String g() {
        return this.ab;
    }

    public int u() {
        return this.Q;
    }

    public JsonObject y() {
        return this.k;
    }
}
