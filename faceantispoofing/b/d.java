package com.xunmeng.pinduoduo.faceantispoofing.b;

import android.content.Context;
import com.xunmeng.almighty.bean.AlmightyAiCode;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.faceantispoofing.almighty.FASQualityInfo;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d implements com.xunmeng.almighty.bean.f<AlmightyAiCode> {
    private Integer B;
    private int C;
    private int D;
    private int E;
    private int F;
    private boolean G;
    private boolean H;
    private int L;
    private int M;
    private int N;
    private com.xunmeng.pinduoduo.faceantispoofing.data.b O;
    private com.xunmeng.pinduoduo.faceantispoofing.c.d P;
    private long Q;
    private final PddHandler R;
    private boolean S;
    private boolean T;
    public com.xunmeng.pinduoduo.faceantispoofing.c.c b;
    private volatile boolean y;
    private com.xunmeng.pinduoduo.faceantispoofing.a.a z;
    private List<Integer> A = new ArrayList();
    private boolean I = true;
    private final Map<String, List<List<Float>>> J = new HashMap();
    private final Map<String, List<Integer>> K = new HashMap();
    private final Runnable U = new Runnable(this) { // from class: com.xunmeng.pinduoduo.faceantispoofing.b.e

        /* renamed from: a  reason: collision with root package name */
        private final d f14878a;

        @Override // java.lang.Runnable
        public void run() {
            this.f14878a.u();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f14878a = this;
        }
    };
    private final com.xunmeng.pinduoduo.faceantispoofing.almighty.e x = com.xunmeng.pinduoduo.faceantispoofing.almighty.e.k();

    public void o() {
        this.b = null;
        if (this.y) {
            this.y = false;
            this.x.h();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073pZ", "0");
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00073q0", "0");
    }

    private void V() {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073mk", "0");
        this.G = false;
        this.E = 0;
        com.xunmeng.pinduoduo.faceantispoofing.c.c cVar = this.b;
        if (cVar != null) {
            cVar.p(this.C);
        }
    }

    private void W(int i) {
        if (this.y) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073nW\u0005\u0007%d", "0", Integer.valueOf(i));
            this.x.d(i, new AlmightyCallback(this) { // from class: com.xunmeng.pinduoduo.faceantispoofing.b.g

                /* renamed from: a  reason: collision with root package name */
                private final d f14880a;

                @Override // com.xunmeng.almighty.bean.AlmightyCallback
                public void callback(Object obj) {
                    this.f14880a.s((com.xunmeng.almighty.bean.b) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14880a = this;
                }
            });
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00073nX", "0");
    }

    private void X(final com.xunmeng.almighty.bean.b bVar) {
        this.R.post("FaceAntiSpoofing.FaceAntiSpoofingManager#callbackSetTypeOnMainThread", new Runnable(this, bVar) { // from class: com.xunmeng.pinduoduo.faceantispoofing.b.h

            /* renamed from: a  reason: collision with root package name */
            private final d f14881a;
            private final com.xunmeng.almighty.bean.b b;

            @Override // java.lang.Runnable
            public void run() {
                this.f14881a.r(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14881a = this;
                this.b = bVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void v(final com.xunmeng.pinduoduo.faceantispoofing.almighty.a.a aVar) {
        this.R.post("FaceAntiSpoofing.FaceAntiSpoofingManager#callbackResultOnMainThread", new Runnable(this, aVar) { // from class: com.xunmeng.pinduoduo.faceantispoofing.b.j

            /* renamed from: a  reason: collision with root package name */
            private final d f14883a;
            private final com.xunmeng.pinduoduo.faceantispoofing.almighty.a.a b;

            @Override // java.lang.Runnable
            public void run() {
                this.f14883a.q(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14883a = this;
                this.b = aVar;
            }
        });
    }

    private boolean Z() {
        Integer num = this.B;
        if (num != null && (com.xunmeng.pinduoduo.aop_defensor.p.b(num) == 0 || com.xunmeng.pinduoduo.aop_defensor.p.b(this.B) == 3 || com.xunmeng.pinduoduo.aop_defensor.p.b(this.B) == 2)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void w() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073pB", "0");
        com.xunmeng.pinduoduo.faceantispoofing.c.c cVar = this.b;
        if (cVar != null) {
            cVar.k(this.C);
            if (this.E == this.D) {
                this.b.n(this.O);
            }
        }
    }

    private void ab() {
        this.x.g("fas_quality_info_reader", new AlmightyCallback(this) { // from class: com.xunmeng.pinduoduo.faceantispoofing.b.k

            /* renamed from: a  reason: collision with root package name */
            private final d f14884a;

            @Override // com.xunmeng.almighty.bean.AlmightyCallback
            public void callback(Object obj) {
                this.f14884a.p((com.xunmeng.almighty.bean.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14884a = this;
            }
        });
    }

    @Override // com.xunmeng.almighty.bean.c
    public void a() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073mB", "0");
        this.y = false;
        com.xunmeng.pinduoduo.faceantispoofing.c.d dVar = this.P;
        if (dVar != null) {
            dVar.f();
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073mC", "0");
        }
    }

    public void c(Context context, com.xunmeng.pinduoduo.faceantispoofing.a.a aVar, com.xunmeng.pinduoduo.faceantispoofing.c.d dVar) {
        this.z = aVar;
        this.Q = aVar.f14869a;
        this.P = dVar;
        com.xunmeng.pinduoduo.faceantispoofing.almighty.e eVar = this.x;
        if (eVar == null) {
            return;
        }
        eVar.a(context, 6, aVar.b, this);
    }

    @Override // com.xunmeng.almighty.bean.AlmightyCallback
    /* renamed from: d */
    public void callback(AlmightyAiCode almightyAiCode) {
        if (this.P == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073mU", "0");
            return;
        }
        if (almightyAiCode == AlmightyAiCode.SUCCESS) {
            this.y = true;
            this.P.g();
        } else {
            this.y = false;
            this.P.h(almightyAiCode.getValue());
        }
        Logger.logI("FaceAntiSpoofing.FaceAntiSpoofingManager", "face anti spoofing model ready: " + this.y, "0");
    }

    public void e(com.xunmeng.pinduoduo.faceantispoofing.data.a aVar) {
        if (this.y) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073mV", "0");
            this.E = 0;
            List<Integer> k = aVar.k();
            this.D = com.xunmeng.pinduoduo.aop_defensor.l.u(k);
            this.B = null;
            this.I = true;
            this.J.clear();
            this.K.clear();
            this.A = k;
            com.xunmeng.pinduoduo.faceantispoofing.almighty.a aVar2 = new com.xunmeng.pinduoduo.faceantispoofing.almighty.a();
            aVar2.f14872a = "init_action_param";
            aVar2.b = this.D;
            aVar2.c = this.z.f;
            aVar2.d = aVar.b;
            aVar2.e = aVar.g;
            aVar2.f = aVar.m();
            this.x.b(aVar2, new AlmightyCallback(this) { // from class: com.xunmeng.pinduoduo.faceantispoofing.b.f

                /* renamed from: a  reason: collision with root package name */
                private final d f14879a;

                @Override // com.xunmeng.almighty.bean.AlmightyCallback
                public void callback(Object obj) {
                    this.f14879a.t((com.xunmeng.almighty.bean.b) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14879a = this;
                }
            });
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00073nh", "0");
    }

    public void f() {
        if (this.y) {
            this.F = 0;
            this.H = false;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073nz", "0");
            this.x.c();
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00073nA", "0");
    }

    public void g() {
        Logger.logI("FaceAntiSpoofing.FaceAntiSpoofingManager", "[setType]: " + this.E, "0");
        if (this.E < com.xunmeng.pinduoduo.aop_defensor.l.u(this.A)) {
            this.G = true;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.A, this.E));
            this.C = b;
            W(b);
            h();
        }
    }

    public void h() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073of", "0");
        this.R.removeCallbacks(this.U);
        this.S = false;
        this.T = false;
        this.R.postDelayed("FaceAntiSpoofing.FaceAntiSpoofingManager#postTimeOutRunnable", this.U, this.Q);
    }

    public void i(String str, String str2) {
        if (this.y) {
            Logger.logI("FaceAntiSpoofing.FaceAntiSpoofingManager", "[setColor] color: " + str, "0");
            Logger.logI("FaceAntiSpoofing.FaceAntiSpoofingManager", "[setImagePath] image path: " + str2, "0");
            this.G = true;
            this.x.e(str, str2);
            this.H = true;
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00073oE", "0");
    }

    public void j(boolean z) {
        this.G = z;
        this.H = false;
    }

    public void k() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073p9", "0");
        this.R.removeCallbacks(this.U);
    }

    public void l(boolean z) {
        if (!z && this.S && this.T) {
            V();
        }
        this.S = z;
    }

    public void m(com.xunmeng.almighty.bean.e eVar) {
        if (this.y) {
            this.x.f(eVar, this.C, new AlmightyCallback(this) { // from class: com.xunmeng.pinduoduo.faceantispoofing.b.i

                /* renamed from: a  reason: collision with root package name */
                private final d f14882a;

                @Override // com.xunmeng.almighty.bean.AlmightyCallback
                public void callback(Object obj) {
                    this.f14882a.v((com.xunmeng.pinduoduo.faceantispoofing.almighty.a.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14882a = this;
                }
            });
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073pa", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(com.xunmeng.almighty.bean.a aVar) {
        Logger.logI("FaceAntiSpoofing.FaceAntiSpoofingManager", "[getQualityInfo] code: " + aVar.f1810a, "0");
        if (aVar.f1810a.f1811a == AlmightyAiCode.SUCCESS) {
            com.xunmeng.almighty.service.ai.a.a aVar2 = (com.xunmeng.almighty.service.ai.a.a) aVar.g();
            if (aVar2 instanceof com.xunmeng.almighty.service.ai.a.i) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073q1", "0");
                Object g = ((com.xunmeng.almighty.service.ai.a.i) aVar2).g();
                if (g instanceof FASQualityInfo) {
                    FASQualityInfo fASQualityInfo = (FASQualityInfo) g;
                    n(this.J, "brightness_list", fASQualityInfo.toList(fASQualityInfo.brightnessList));
                    n(this.J, "occlusion_list", fASQualityInfo.toList(fASQualityInfo.occlusionList));
                    n(this.J, "angle_list", fASQualityInfo.toList(fASQualityInfo.angleList));
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073q2", "0");
                }
            }
        }
        com.xunmeng.pinduoduo.faceantispoofing.data.b bVar = new com.xunmeng.pinduoduo.faceantispoofing.data.b();
        this.O = bVar;
        bVar.c = this.J;
        this.O.d = this.K;
        this.R.post("FaceAntiSpoofing.FaceAntiSpoofingManager#getQualityInfo", new Runnable(this) { // from class: com.xunmeng.pinduoduo.faceantispoofing.b.l

            /* renamed from: a  reason: collision with root package name */
            private final d f14885a;

            @Override // java.lang.Runnable
            public void run() {
                this.f14885a.w();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14885a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(com.xunmeng.pinduoduo.faceantispoofing.almighty.a.a aVar) {
        if (this.I) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073q3", "0");
            this.I = false;
        } else if (!this.G) {
        } else {
            if (this.b == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073q4", "0");
            } else if (this.E >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.A) && !this.b.r()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073q5", "0");
            } else if (aVar == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073q6", "0");
            } else if (aVar.b != this.C) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073q7", "0");
            } else {
                int i = aVar.f14873a;
                switch (i) {
                    case 0:
                        this.G = false;
                        this.E++;
                        n(this.K, "brightness_list", Integer.valueOf(this.L));
                        n(this.K, "occlusion_list", Integer.valueOf(this.M));
                        n(this.K, "angle_list", Integer.valueOf(this.N));
                        int i2 = this.E;
                        int i3 = this.D;
                        if (i2 == i3) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073q8", "0");
                            this.R.removeCallbacks(this.U);
                            ab();
                            break;
                        } else if (i2 < i3) {
                            g();
                            break;
                        } else {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073q9", "0");
                            break;
                        }
                    case 1:
                        Integer num = this.B;
                        if (num == null || com.xunmeng.pinduoduo.aop_defensor.p.b(num) != 1) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qa", "0");
                            this.b.m();
                            break;
                        }
                        break;
                    case 2:
                        if (Z()) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qb", "0");
                            this.b.l(this.C);
                            break;
                        }
                        break;
                    case 3:
                        Logger.logI("FaceAntiSpoofing.FaceAntiSpoofingManager", "color ok: " + this.H, "0");
                        if (this.H) {
                            int i4 = this.F + 1;
                            this.F = i4;
                            this.b.o(i4);
                        } else if (Z()) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qc", "0");
                            this.b.l(this.C);
                        }
                        this.H = false;
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        Integer num2 = this.B;
                        if (num2 == null || i != com.xunmeng.pinduoduo.aop_defensor.p.b(num2)) {
                            Logger.logI("FaceAntiSpoofing.FaceAntiSpoofingManager", "occlusion state: " + i, "0");
                            this.b.q(i);
                            if (i == 6) {
                                this.L = 1;
                                break;
                            } else if (i == 8) {
                                this.M = 1;
                                break;
                            } else if (i == 7) {
                                this.N = 1;
                                break;
                            }
                        }
                        break;
                }
                this.B = Integer.valueOf(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(com.xunmeng.almighty.bean.b bVar) {
        if (bVar.f1811a == AlmightyAiCode.SUCCESS) {
            com.xunmeng.pinduoduo.faceantispoofing.c.c cVar = this.b;
            if (cVar != null) {
                if (this.E == 0) {
                    cVar.i(this.C);
                }
                this.b.j(this.C);
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073qd", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(com.xunmeng.almighty.bean.b bVar) {
        Logger.logI("FaceAntiSpoofing.FaceAntiSpoofingManager", "[setType] almightyAiStatus: " + bVar, "0");
        X(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(com.xunmeng.almighty.bean.b bVar) {
        if (bVar.f1811a == AlmightyAiCode.SUCCESS) {
            g();
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073qz", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("time out");
        if (this.S) {
            str = " but pending";
        } else {
            str = com.pushsdk.a.d;
        }
        sb.append(str);
        Logger.logE("FaceAntiSpoofing.FaceAntiSpoofingManager", sb.toString(), "0");
        if (!this.S) {
            V();
        } else {
            this.T = true;
        }
    }

    public d(PddHandler pddHandler) {
        this.R = pddHandler;
    }

    public <T> void n(Map<String, List<T>> map, String str, T t) {
        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        if (list == null) {
            list = new ArrayList();
        }
        list.add(t);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, list);
    }
}
