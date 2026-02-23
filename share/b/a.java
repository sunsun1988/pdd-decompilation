package com.xunmeng.pinduoduo.share.b;

import android.graphics.Bitmap;
import android.support.v4.app.Fragment;
import android.text.SpannableString;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.share.ah;
import com.xunmeng.pinduoduo.share.ai;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public Map<String, String> A;
    public SpannableString B;
    public SpannableString C;
    public Map<String, String> D;
    public String E;
    public String F;
    public int G;
    public C0851a H;
    public long I;
    public int J;
    public boolean K;
    public boolean L;
    public boolean O;
    public String P;
    public String Q;
    public int R;
    public String S;
    public JSONArray T;
    public Set<String> U;
    public String V;
    public ah W;

    /* renamed from: a  reason: collision with root package name */
    public String f20724a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public Fragment g;
    public b h;
    public boolean i;
    public JSONObject j;
    public JSONObject k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public Bitmap q;
    public String r;
    public String s;
    public String t;
    public int u;
    public String v;
    public String w;
    public String x;
    public Map<String, String> z;
    public boolean y = true;
    public boolean M = false;
    public boolean N = false;
    public int X = 0;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.share.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0851a {

        /* renamed from: a  reason: collision with root package name */
        public String f20725a;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public String f20726a;
        public String b;
        public String c;
    }

    public static a Y(a aVar, ai aiVar) {
        if (aVar == null) {
            aVar = new a();
        }
        if (aiVar == null) {
            return aVar;
        }
        aVar.f20724a = aiVar.f20709a;
        aVar.b = aiVar.b;
        aVar.c = aiVar.c;
        aVar.f = aiVar.f;
        aVar.d = aiVar.d;
        aVar.e = aiVar.e;
        aVar.g = aiVar.h;
        if (aiVar.g != null) {
            b bVar = new b();
            bVar.f20726a = aiVar.g.f20711a;
            bVar.b = aiVar.g.b;
            bVar.c = aiVar.g.c;
            aVar.h = bVar;
        }
        aVar.i = aiVar.i;
        aVar.j = aiVar.j;
        aVar.k = aiVar.k;
        aVar.Q = aiVar.l;
        aVar.T = aiVar.m;
        aVar.l = aiVar.n;
        aVar.m = aiVar.o;
        aVar.n = aiVar.p;
        aVar.o = aiVar.q;
        aVar.p = aiVar.r;
        aVar.q = aiVar.s;
        aVar.r = aiVar.t;
        aVar.s = aiVar.u;
        aVar.t = aiVar.v;
        aVar.u = aiVar.y;
        aVar.v = aiVar.z;
        aVar.w = aiVar.A;
        aVar.x = aiVar.B;
        aVar.y = aiVar.C;
        aVar.z = aiVar.D;
        aVar.A = aiVar.E;
        aVar.B = aiVar.F;
        aVar.C = aiVar.G;
        aVar.D = aiVar.H;
        aVar.G = aiVar.K;
        aVar.O = aiVar.M;
        aVar.P = aiVar.N;
        if (aiVar.L != null) {
            C0851a c0851a = new C0851a();
            aVar.H = c0851a;
            c0851a.f20725a = aiVar.L.f20710a;
        }
        aVar.J = aiVar.O;
        aVar.K = aiVar.P;
        aVar.L = aiVar.Q;
        aVar.M = aiVar.R;
        aVar.N = aiVar.S;
        aVar.I = aiVar.T;
        aVar.E = aiVar.I;
        aVar.F = aiVar.J;
        return aVar;
    }

    public static ai Z(a aVar) {
        ai y = new ai.d().y();
        if (aVar == null) {
            return y;
        }
        y.f20709a = aVar.f20724a;
        y.b = aVar.b;
        y.c = aVar.c;
        y.d = aVar.d;
        y.e = aVar.e;
        y.f = aVar.f;
        y.h = aVar.g;
        if (aVar.h != null) {
            ai.c cVar = new ai.c();
            cVar.f20711a = aVar.h.f20726a;
            cVar.b = aVar.h.b;
            cVar.c = aVar.h.c;
            y.g = cVar;
        }
        y.i = aVar.i;
        y.j = aVar.j;
        y.k = aVar.k;
        y.l = aVar.Q;
        y.m = aVar.T;
        y.n = aVar.l;
        y.o = aVar.m;
        y.p = aVar.n;
        y.q = aVar.o;
        y.r = aVar.p;
        y.s = aVar.q;
        y.t = aVar.r;
        y.u = aVar.s;
        y.v = aVar.t;
        y.y = aVar.u;
        y.z = aVar.v;
        y.A = aVar.w;
        y.B = aVar.x;
        y.C = aVar.y;
        y.D = aVar.z;
        y.E = aVar.A;
        y.F = aVar.B;
        y.G = aVar.C;
        y.H = aVar.D;
        y.K = aVar.G;
        if (aVar.H != null) {
            y.L = new ai.a();
            y.L.f20710a = aVar.H.f20725a;
        }
        y.M = aVar.O;
        y.N = aVar.P;
        y.O = aVar.J;
        y.P = aVar.K;
        y.Q = aVar.L;
        y.R = aVar.M;
        y.S = aVar.N;
        y.T = aVar.I;
        y.I = aVar.E;
        y.J = aVar.F;
        return y;
    }

    public JSONObject aa() {
        JSONObject jSONObject = new JSONObject();
        ab(jSONObject, "title", this.l);
        ab(jSONObject, "desc", this.m);
        ab(jSONObject, "share_url", this.o);
        ab(jSONObject, "image", this.p);
        ab(jSONObject, "thumbnail", this.n);
        ab(jSONObject, "mini_object_path", this.w);
        try {
            C0851a c0851a = this.H;
            if (c0851a != null && !TextUtils.isEmpty(c0851a.f20725a)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(PayChannel.IconContentVO.TYPE_TEXT, this.H.f20725a);
                jSONObject.put("copy_to_clipboard", jSONObject2);
            }
            jSONObject.put("open_type", this.G);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void ab(JSONObject jSONObject, String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject.put(str, str2);
            } catch (Exception unused) {
            }
        }
    }
}
