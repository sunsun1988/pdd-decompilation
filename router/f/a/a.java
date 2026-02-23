package com.xunmeng.pinduoduo.router.f.a;

import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.config.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.bolts.j;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements d {
    private static volatile a d;

    /* renamed from: a  reason: collision with root package name */
    public List<b> f20013a;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class c {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public List<String> f20017a;
    }

    public static a b() {
        if (d == null) {
            synchronized (a.class) {
                if (d == null) {
                    d = new a();
                }
            }
        }
        return d;
    }

    public void c(ForwardProps forwardProps) {
        boolean z;
        JSONObject jSONObject;
        String url = forwardProps.getUrl();
        if (this.f20013a != null && !TextUtils.isEmpty(url)) {
            Iterator V = l.V(this.f20013a);
            while (V.hasNext()) {
                b bVar = (b) V.next();
                if (bVar != null && bVar.f20016a != null && bVar.b != null) {
                    c cVar = bVar.f20016a;
                    if (cVar.f20017a != null && cVar.f20017a.contains(forwardProps.getType())) {
                        Uri a2 = r.a(url);
                        if (a2.isHierarchical()) {
                            Uri.Builder clearQuery = a2.buildUpon().clearQuery();
                            HashMap hashMap = new HashMap();
                            for (String str : a2.getQueryParameterNames()) {
                                l.K(hashMap, str, q.a(a2, str));
                            }
                            try {
                                if (forwardProps.getProps() != null) {
                                    jSONObject = k.a(forwardProps.getProps());
                                } else {
                                    jSONObject = new JSONObject();
                                }
                            } catch (JSONException e) {
                                JSONObject jSONObject2 = new JSONObject();
                                Logger.e("Router.QueryRewrite", e);
                                jSONObject = jSONObject2;
                            }
                            Iterator V2 = l.V(bVar.b);
                            while (V2.hasNext()) {
                                C0815a c0815a = (C0815a) V2.next();
                                if (c0815a != null && !TextUtils.isEmpty(c0815a.b) && (TextUtils.isEmpty(c0815a.f20015a) || AbTest.instance().isFlowControl(c0815a.f20015a, false))) {
                                    if (!TextUtils.isEmpty(c0815a.c)) {
                                        l.K(hashMap, c0815a.b, c0815a.c);
                                        try {
                                            jSONObject.put(c0815a.b, c0815a.c);
                                        } catch (JSONException e2) {
                                            Logger.e("Router.QueryRewrite", e2);
                                        }
                                    } else {
                                        hashMap.remove(c0815a.b);
                                        jSONObject.remove(c0815a.b);
                                    }
                                }
                            }
                            for (Map.Entry entry : hashMap.entrySet()) {
                                clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                            }
                            Logger.logI("Router.QueryRewrite", "before props: " + forwardProps, "0");
                            forwardProps.setUrl(clearQuery.toString());
                            forwardProps.setProps(jSONObject.toString());
                            Logger.logI("Router.QueryRewrite", "after props: " + forwardProps, "0");
                            return;
                        }
                    }
                }
            }
            return;
        }
        Object[] objArr = new Object[2];
        if (this.f20013a != null) {
            z = true;
        } else {
            z = false;
        }
        objArr[0] = Boolean.valueOf(z);
        objArr[1] = url;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074HT\u0005\u0007%s\u0005\u0007%s", "0", objArr);
    }

    @Override // com.xunmeng.core.config.d
    public void onConfigChanged(String str, String str2, String str3) {
        if (l.R("router.query_rewrite_config", str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Hr", "0");
            e();
        }
    }

    private a() {
        e();
        Configuration.getInstance().registerListener("router.query_rewrite_config", this);
    }

    private void e() {
        final String configuration = Configuration.getInstance().getConfiguration("router.query_rewrite_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(configuration)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074HF", "0");
            return;
        }
        Logger.logI("Router.QueryRewrite", "resetConfig: " + configuration, "0");
        com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.Router, "QueryRewrite#resetConfig#fromJson2List", new Callable<List<b>>() { // from class: com.xunmeng.pinduoduo.router.f.a.a.2
            @Override // java.util.concurrent.Callable
            /* renamed from: c */
            public List<b> call() {
                return JSONFormatUtils.fromJson2List(configuration, b.class);
            }
        }).g("QueryRewrite#resetConfig#getResult", new j<List<b>, Void>() { // from class: com.xunmeng.pinduoduo.router.f.a.a.1
            @Override // com.xunmeng.pinduoduo.bolts.j
            /* renamed from: c */
            public Void a(com.xunmeng.pinduoduo.bolts.b<List<b>> bVar) {
                a.this.f20013a = bVar.l();
                return null;
            }
        });
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.router.f.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static class C0815a {
        @SerializedName("ab")

        /* renamed from: a  reason: collision with root package name */
        public String f20015a;
        @SerializedName("key")
        public String b;
        @SerializedName("value")
        public String c;

        private C0815a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("rule")

        /* renamed from: a  reason: collision with root package name */
        public c f20016a;
        @SerializedName("query")
        public List<C0815a> b;

        private b() {
        }
    }
}
