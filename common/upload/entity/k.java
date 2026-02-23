package com.xunmeng.pinduoduo.common.upload.entity;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public static final k f13834a = a.h().p();
    private int k;
    private String l;
    private int m;
    private String n;
    private Exception o;
    private int p;
    private String q;
    private String r;
    private HashMap<String, List<String>> s;
    private int t;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f13835a = -1;
        public String b = com.pushsdk.a.d;
        public int c = 0;
        public String d = com.pushsdk.a.d;
        public Exception e = new Exception("default exception");
        public String f = "not yet upload";
        public HashMap<String, List<String>> g = null;

        public static a h() {
            return new a();
        }

        public a j(String str) {
            if (str != null) {
                this.b = str;
            }
            return this;
        }

        public a l(String str) {
            if (str != null) {
                this.d = str;
            }
            return this;
        }

        public a m(Exception exc) {
            if (exc != null) {
                this.e = exc;
            }
            return this;
        }

        public a n(String str) {
            if (str != null) {
                this.f = str;
            }
            return this;
        }

        public k p() {
            return new k(this);
        }

        private a() {
        }

        public a i(int i) {
            this.f13835a = i;
            return this;
        }

        public a k(int i) {
            this.c = i;
            return this;
        }

        public a o(HashMap<String, List<String>> hashMap) {
            this.g = hashMap;
            return this;
        }
    }

    public Exception g() {
        Exception exc = this.o;
        if (exc == null) {
            return new Exception("recover exception");
        }
        return exc;
    }

    public boolean i() {
        if (this.s != null) {
            return true;
        }
        return false;
    }

    public String toString() {
        String exc;
        StringBuilder sb = new StringBuilder();
        sb.append("UploadErrorEntity{errorCode=");
        sb.append(this.k);
        sb.append(", errorMsg='");
        sb.append(this.l);
        sb.append('\'');
        sb.append(", resCode=");
        sb.append(this.m);
        sb.append('\'');
        sb.append(", resMsg=");
        sb.append(this.n);
        sb.append('\'');
        sb.append(", exception=");
        Exception exc2 = this.o;
        if (exc2 == null) {
            exc = com.pushsdk.a.d;
        } else {
            exc = exc2.toString();
        }
        sb.append(exc);
        sb.append('\'');
        sb.append(", linkUrl=");
        sb.append(this.r);
        sb.append('\'');
        sb.append(", preReSolveIps='");
        sb.append(this.s);
        sb.append('\'');
        sb.append('}');
        return sb.toString();
    }

    private k(a aVar) {
        this.k = aVar.f13835a;
        this.l = aVar.b;
        this.m = aVar.c;
        this.n = aVar.d;
        Exception exc = aVar.e;
        this.o = exc;
        this.p = com.xunmeng.pinduoduo.common.upload.c.g.a(exc);
        this.r = aVar.f;
        this.s = aVar.g;
        try {
            if (!TextUtils.isEmpty(aVar.d) && aVar.d.startsWith("{") && this.k != 0) {
                JSONObject jSONObject = new JSONObject(aVar.d);
                JSONObject optJSONObject = jSONObject.optJSONObject("result");
                if (optJSONObject != null) {
                    this.t = optJSONObject.optInt(Consts.ERRPR_CODE, 0);
                } else {
                    this.t = jSONObject.optInt(Consts.ERRPR_CODE, 0);
                }
            }
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073cI", "0");
        }
        this.q = this.l + ", {responseCode:" + this.m + ", exceptionCode:" + com.xunmeng.pinduoduo.common.upload.c.g.a(this.o) + ", bodyErrorMsg:" + this.n + "}";
    }

    private k() {
    }

    public int b() {
        return this.k;
    }

    public String c() {
        return this.l;
    }

    public int d() {
        return this.m;
    }

    public String e() {
        return this.n;
    }

    public int f() {
        return this.t;
    }

    public String h() {
        return this.r;
    }

    public String j() {
        return this.q;
    }
}
