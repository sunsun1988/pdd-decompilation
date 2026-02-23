package com.xunmeng.pinduoduo.arch.config.internal.abexp;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddimagekit_android.utils.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.internal.util.i;
import com.xunmeng.pinduoduo.arch.config.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8184a;
    private AtomicBoolean d = new AtomicBoolean(false);
    private List<AbExpTrackConfigModel> e = new CopyOnWriteArrayList();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.config.internal.abexp.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0452a {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8185a;
        @SerializedName(k.f4219a)
        public String b;
        @SerializedName("v")
        public String c;
        @SerializedName("t")
        public String d;
        @SerializedName("d")
        public boolean e;
        @SerializedName("s")
        public int f;
        @SerializedName("vd")
        public String g;
        @SerializedName("e")
        public int h;
        @SerializedName("a")
        public String i;

        public static C0452a k(JSONObject jSONObject) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONObject}, null, f8185a, true, 4133);
            if (c.f1422a) {
                return (C0452a) c.b;
            }
            C0452a c0452a = new C0452a();
            c0452a.b = jSONObject.optString(k.f4219a);
            c0452a.c = jSONObject.optString("v");
            c0452a.d = jSONObject.optString("t");
            c0452a.e = jSONObject.optBoolean("d");
            c0452a.f = jSONObject.optInt("s");
            c0452a.g = jSONObject.optString("vd");
            c0452a.h = jSONObject.optInt("e");
            c0452a.i = jSONObject.optString("a");
            return c0452a;
        }

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8185a, false, 4136);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "ABExpItem{key='" + this.b + "', value='" + this.c + "', tag='" + this.d + "', delete=" + this.e + ", strategy=" + this.f + ", valueDigest='" + this.g + "', encrypt=" + this.h + ", versionLimit='" + this.i + "'}";
        }

        public void j(String str, String str2) {
            this.b = str;
            this.c = str2;
        }
    }

    private List<AbExpTrackConfigModel> f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8184a, false, 4139);
        if (c.f1422a) {
            return (List) c.b;
        }
        String t = m.j().t("ab_center.new_report_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(t)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072mR", "0");
            return this.e;
        }
        try {
            c(t);
            if (!this.d.get()) {
                m.j().m("ab_center.new_report_config", false, new com.xunmeng.pinduoduo.arch.config.e() { // from class: com.xunmeng.pinduoduo.arch.config.internal.abexp.a.1
                    public static com.android.efix.a b;

                    @Override // com.xunmeng.pinduoduo.arch.config.e
                    public void a(String str, String str2, String str3) {
                        if (!com.android.efix.d.c(new Object[]{str, str2, str3}, this, b, false, 4130).f1422a && str3 != null) {
                            a.this.c(str3);
                        }
                    }
                });
                this.d.set(true);
            }
            if (this.e == null) {
                this.e = new CopyOnWriteArrayList();
            }
        } catch (Exception e) {
            Logger.e("PinRC.ABExpPairs", "parseAbExpTrackNewConfig exception", e);
        }
        return this.e;
    }

    public List<AbExpTrackConfigModel> b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8184a, false, 4135);
        if (c.f1422a) {
            return (List) c.b;
        }
        List<AbExpTrackConfigModel> list = this.e;
        if (list != null && !list.isEmpty()) {
            return this.e;
        }
        return f();
    }

    public void c(String str) {
        String str2;
        if (com.android.efix.d.c(new Object[]{str}, this, f8184a, false, 4142).f1422a) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (com.xunmeng.pinduoduo.arch.config.e.g.b()) {
            this.e = i.b(str);
            str2 = "ab_exp_track_new_config_by_json_reader";
        } else {
            this.e = (List) com.xunmeng.pinduoduo.arch.config.internal.util.a.b(str, new TypeToken<List<AbExpTrackConfigModel>>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpPairs$2
            }.getType());
            str2 = "ab_exp_track_new_config_by_gson";
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", str2);
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "costTime", Long.valueOf(currentTimeMillis2));
        com.xunmeng.pinduoduo.arch.config.internal.util.d.n(10465L, hashMap, null, hashMap2);
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8186a;
        @SerializedName("a")
        public int b = 1;
        @SerializedName("b")
        public List<String> c;
        @SerializedName("c")
        public C0452a d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public static b e(C0452a c0452a) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{c0452a}, null, f8186a, true, 4132);
            if (c.f1422a) {
                return (b) c.b;
            }
            return new b(c0452a);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static b f(String str) {
            C0452a c0452a;
            com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f8186a, true, 4134);
            if (c.f1422a) {
                return (b) c.b;
            }
            try {
                JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
                JSONObject optJSONObject = a2.optJSONObject("c");
                if (optJSONObject != null) {
                    c0452a = C0452a.k(optJSONObject);
                } else {
                    c0452a = null;
                }
                b bVar = new b(c0452a);
                bVar.b = a2.optInt("a");
                JSONArray optJSONArray = a2.optJSONArray("b");
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    int length = optJSONArray.length();
                    bVar.c = new ArrayList();
                    for (int i = 0; i < length; i++) {
                        bVar.c.add(optJSONArray.getString(i));
                    }
                }
                return bVar;
            } catch (JSONException e) {
                Logger.e("PinRC.ABExpPairs", "fromJson", e);
                return null;
            }
        }

        b(C0452a c0452a) {
            this.d = c0452a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(List<String> list) {
            this.c = list;
        }
    }
}
