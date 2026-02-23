package com.xunmeng.pinduoduo.common.upload.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.upload.constants.UploadFileConstant;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d extends com.xunmeng.pinduoduo.common.upload.entity.a {
    public com.xunmeng.pinduoduo.common.upload.b.e bK;
    public boolean bL;
    public JSONObject bM;
    public UploadFileConstant.VideoPipelineUploadBoostType bN;
    public boolean bO;
    public String bP;
    public long bQ;
    private int cJ;
    private CountDownLatch cK;
    private String cL;
    private boolean cM;
    private String cN;
    private boolean cO;
    private com.xunmeng.pinduoduo.common.upload.b.g cP;
    private boolean cQ;
    private AtomicInteger cR;
    private boolean cS;
    private int cT;
    private int cU;
    private boolean cV;
    private boolean cW;
    private h cX;
    private boolean cY;
    private boolean cZ;
    private String da;
    private String db;
    private boolean dc;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        public long A;
        public com.xunmeng.pinduoduo.common.upload.b.g B;
        public JSONObject C;
        public boolean D;
        public boolean E;
        public Map<String, String> F;
        public String G;
        public String H;
        public Map<String, String> I;
        public Runnable J;
        public UploadFileConstant.VideoPipelineUploadBoostType K;
        public com.xunmeng.pinduoduo.common.upload.b.a L;

        /* renamed from: a  reason: collision with root package name */
        public int f13827a;
        private int av;
        public String b;
        public int c;
        public boolean d;
        public String e;
        public String f;
        public boolean g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public int m;
        public int n;
        public AtomicInteger o;
        public com.xunmeng.pinduoduo.common.upload.b.e p;
        public String q;
        public boolean r;
        public boolean s;
        public long t;
        public String u;
        public boolean v;
        public String w;
        public boolean x;
        public boolean y;
        public String z;

        public static a M() {
            return new a();
        }

        public d N() {
            return new d(this);
        }

        public a U(String str, String str2) {
            this.f = str;
            this.e = str2;
            return this;
        }

        public a af(Map<String, String> map) {
            HashMap hashMap;
            if (map == null) {
                hashMap = null;
            } else {
                hashMap = new HashMap(map);
            }
            this.F = hashMap;
            return this;
        }

        public a at(Map<String, String> map) {
            HashMap hashMap;
            if (map == null) {
                hashMap = new HashMap();
            } else {
                hashMap = new HashMap(map);
            }
            this.I = hashMap;
            return this;
        }

        private a() {
            this.f13827a = 0;
            this.b = GalerieService.APPID_C;
            this.d = false;
            this.e = com.pushsdk.a.d;
            this.f = com.pushsdk.a.d;
            this.g = false;
            this.av = 0;
            this.m = 2;
            this.n = 2;
            this.o = new AtomicInteger(0);
            this.v = false;
            this.x = false;
            this.C = new JSONObject();
        }

        private a(d dVar) {
            this.f13827a = 0;
            this.b = GalerieService.APPID_C;
            this.d = false;
            this.e = com.pushsdk.a.d;
            this.f = com.pushsdk.a.d;
            this.g = false;
            this.av = 0;
            this.m = 2;
            this.n = 2;
            this.o = new AtomicInteger(0);
            this.v = false;
            this.x = false;
            this.C = new JSONObject();
            this.f13827a = dVar.f13821a;
            this.b = dVar.b;
            this.c = dVar.c;
            this.d = dVar.d;
            this.e = dVar.e;
            this.f = dVar.g;
            this.g = dVar.f;
            this.h = dVar.i;
            this.i = dVar.j;
            this.j = dVar.k;
            this.k = dVar.m;
            this.l = dVar.n;
            this.m = dVar.u;
            this.n = dVar.v;
            this.p = dVar.bK;
            this.q = dVar.h;
            this.r = dVar.C;
            this.s = dVar.bL;
            this.t = p.c(dVar.B);
            this.C = dVar.bM;
            this.K = dVar.bN;
            this.y = dVar.bO;
            this.z = dVar.bP;
            this.A = dVar.bQ;
            this.u = dVar.V;
            this.v = dVar.H;
            this.w = dVar.I;
            this.x = dVar.N;
            this.D = dVar.z;
            this.E = dVar.A;
            this.F = dVar.y;
            this.G = dVar.D;
            this.H = dVar.E;
            this.I = dVar.F;
            this.J = dVar.G;
            this.L = dVar.W;
        }

        public a O(int i) {
            this.f13827a = i;
            return this;
        }

        public a P(String str) {
            this.b = str;
            return this;
        }

        public a Q(int i) {
            this.c = i;
            return this;
        }

        public a R(boolean z) {
            this.d = z;
            return this;
        }

        public a S(String str) {
            this.e = str;
            return this;
        }

        public a T(boolean z) {
            this.g = z;
            return this;
        }

        public a V(String str) {
            this.h = str;
            return this;
        }

        public a W(String str) {
            this.i = str;
            return this;
        }

        public a X(String str) {
            this.j = str;
            return this;
        }

        @Deprecated
        public a Y(String str) {
            this.k = str;
            return this;
        }

        public a Z(String str) {
            this.l = str;
            return this;
        }

        public a aa(int i) {
            this.m = i;
            return this;
        }

        public a ab(com.xunmeng.pinduoduo.common.upload.b.g gVar) {
            this.B = gVar;
            return this;
        }

        public a ac(JSONObject jSONObject) {
            this.C = jSONObject;
            return this;
        }

        public a ad(boolean z) {
            this.D = z;
            return this;
        }

        public a ae(boolean z) {
            this.E = z;
            return this;
        }

        public a ag(com.xunmeng.pinduoduo.common.upload.b.e eVar) {
            this.p = eVar;
            return this;
        }

        public a ah(String str) {
            this.q = str;
            return this;
        }

        public a ai(boolean z) {
            this.r = z;
            return this;
        }

        public a aj(boolean z) {
            this.s = z;
            return this;
        }

        public a ak(long j) {
            this.t = j;
            return this;
        }

        public a al(String str) {
            this.u = str;
            return this;
        }

        public a am(boolean z) {
            this.v = z;
            return this;
        }

        public a an(boolean z) {
            this.x = z;
            return this;
        }

        public a ao(boolean z) {
            this.y = z;
            return this;
        }

        public a ap(String str) {
            this.z = str;
            return this;
        }

        public a aq(long j) {
            this.A = j;
            return this;
        }

        public a ar(String str) {
            this.G = str;
            return this;
        }

        public a as(String str) {
            this.H = str;
            return this;
        }

        public a au(com.xunmeng.pinduoduo.common.upload.b.a aVar) {
            this.L = aVar;
            return this;
        }
    }

    public a bR() {
        return new a();
    }

    public int cn() {
        int i = this.cT + 1;
        this.cT = i;
        return i;
    }

    public int co() {
        int i = this.cU + 1;
        this.cU = i;
        return i;
    }

    private d(a aVar) {
        this.cR = new AtomicInteger(0);
        this.cT = 0;
        this.cU = 0;
        this.bM = new JSONObject();
        this.cX = new h();
        this.f13821a = aVar.f13827a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.g = aVar.f;
        this.f = aVar.g;
        this.i = aVar.h;
        this.j = aVar.i;
        if (!TextUtils.isEmpty(aVar.j)) {
            this.k = aVar.j;
        } else {
            this.k = com.xunmeng.pinduoduo.common.upload.c.i.a(aVar.h);
        }
        this.m = aVar.k;
        if (!TextUtils.isEmpty(aVar.l)) {
            this.aa = aVar.l;
            this.Z = true;
        } else {
            this.aa = com.pushsdk.a.d;
        }
        this.n = aVar.l;
        this.t = 0;
        this.u = aVar.m;
        this.v = aVar.n;
        this.w = aVar.o;
        this.bK = aVar.p;
        this.h = aVar.q;
        this.C = aVar.r;
        this.bL = aVar.s;
        this.V = aVar.u;
        if (!TextUtils.isEmpty(this.V)) {
            this.ac = true;
        }
        this.H = aVar.v;
        this.I = aVar.w;
        this.N = aVar.x;
        this.bO = aVar.y;
        this.bP = aVar.z;
        this.bQ = aVar.A;
        this.cP = aVar.B;
        this.bM = aVar.C;
        this.bN = aVar.K;
        this.y = aVar.F;
        this.z = aVar.D;
        this.A = aVar.E;
        this.B = Long.valueOf(aVar.t);
        this.D = aVar.G;
        this.E = aVar.H;
        this.F = aVar.I;
        this.G = aVar.J;
        this.W = aVar.L;
    }

    public com.xunmeng.pinduoduo.common.upload.b.e bS() {
        return this.bK;
    }

    public boolean bT() {
        return this.bL;
    }

    public int bU() {
        return this.cJ;
    }

    public CountDownLatch bW() {
        return this.cK;
    }

    public String bY() {
        return this.cL;
    }

    public String cA() {
        return this.db;
    }

    public boolean cD() {
        return this.cW;
    }

    public boolean cE() {
        return this.bO;
    }

    public String cF() {
        return this.bP;
    }

    public long cG() {
        return this.bQ;
    }

    public boolean cH() {
        return this.dc;
    }

    public boolean ca() {
        return this.cM;
    }

    public String cc() {
        return this.cN;
    }

    public boolean ce() {
        return this.cO;
    }

    public com.xunmeng.pinduoduo.common.upload.b.g cg() {
        return this.cP;
    }

    public UploadFileConstant.VideoPipelineUploadBoostType ch() {
        return this.bN;
    }

    public boolean ci() {
        return this.cQ;
    }

    public AtomicInteger ck() {
        return this.cR;
    }

    public boolean cl() {
        return this.cS;
    }

    public JSONObject cp() {
        return this.bM;
    }

    public boolean cq() {
        return this.cV;
    }

    public boolean cs() {
        return this.cY;
    }

    public String cu() {
        return this.da;
    }

    public h cw() {
        return this.cX;
    }

    public boolean cy() {
        return this.cZ;
    }

    public void bV(int i) {
        this.cJ = i;
    }

    public void bX(CountDownLatch countDownLatch) {
        this.cK = countDownLatch;
    }

    public void bZ(String str) {
        this.cL = str;
    }

    public void cB(String str) {
        this.db = str;
    }

    public void cC(boolean z) {
        this.cW = z;
    }

    public void cI(boolean z) {
        this.dc = z;
    }

    public void cb(boolean z) {
        this.cM = z;
    }

    public void cd(String str) {
        this.cN = str;
    }

    public void cf(boolean z) {
        this.cO = z;
    }

    public void cj(boolean z) {
        this.cQ = z;
    }

    public void cm(boolean z) {
        this.cS = z;
    }

    public void cr(boolean z) {
        this.cV = z;
    }

    public void ct(boolean z) {
        this.cY = z;
    }

    public void cv(String str) {
        this.da = str;
    }

    public void cx(h hVar) {
        this.cX = hVar;
    }

    public void cz(boolean z) {
        this.cZ = z;
    }
}
