package com.xunmeng.pinduoduo.wallet.common.auth.passwd;

import com.aimi.android.common.interfaces.TagFactory;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.wallet.common.auth.passwd.j;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g implements k {

    /* renamed from: a  reason: collision with root package name */
    public j.c f25432a;
    public boolean c;
    public String d;
    private final j.b s;
    private String u;
    private String v;
    private String w;
    private String x;
    private String y;
    private String t = com.pushsdk.a.d;
    public String b = com.pushsdk.a.d;
    public int e = 0;
    public int f = 0;
    private int z = 0;
    private final j.a A = new j.a() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.g.1
        @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.a
        public void b(int i, HttpError httpError, String str) {
            if (g.this.f25432a == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075CC\u0005\u0007%s", "0", Integer.valueOf(i));
                return;
            }
            g.this.f25432a.hideLoading();
            if (i == 1) {
                g.this.f25432a.G(false, str, g.this.f);
            } else if (g.this.c && httpError != null && httpError.getError_code() == 2000143) {
                g.this.f25432a.D(httpError.getError_code());
            } else {
                g.this.f25432a.E(str);
            }
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.a
        public void c(int i, JSONObject jSONObject) {
            j.c cVar = g.this.f25432a;
            String str = com.pushsdk.a.d;
            if (cVar == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075CD\u0005\u0007%s", "0", Integer.valueOf(i));
                return;
            }
            g.this.f25432a.hideLoading();
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            g.this.f25432a.C(null);
                            return;
                        }
                        return;
                    }
                    g.this.f25432a.B();
                    return;
                }
                if (jSONObject != null) {
                    str = jSONObject.optString("pay_token");
                }
                g.this.b = str;
                if (g.this.f == 3) {
                    g.this.e = 1;
                    g.this.f25432a.p();
                    return;
                }
                g.this.f25432a.G(true, str, g.this.f);
                return;
            }
            g.this.f25432a.A(jSONObject);
        }
    };

    @Override // com.xunmeng.pinduoduo.wallet.common.base.d
    public void q(boolean z) {
        this.f25432a = null;
    }

    public void g(String str) {
        Logger.logI("DDPay.PasswdPresenter", "setTradeId " + str, "0");
        this.u = str;
    }

    public void h(String str) {
        Logger.logI("DDPay.PasswdPresenter", "setBindId " + str, "0");
        this.v = str;
    }

    public void i(String str) {
        Logger.logI("DDPay.PasswdPresenter", "[setBizType] " + str, "0");
        this.x = str;
    }

    public void j(String str) {
        Logger.logI("DDPay.PasswdPresenter", "setPayToken " + str, "0");
        this.w = str;
    }

    public void k(int i) {
        Logger.logI("DDPay.PasswdPresenter", "setPasswd " + i, "0");
        j.c cVar = this.f25432a;
        if (cVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075CE", "0");
            return;
        }
        this.f = i;
        if (i != 0 && i != 2) {
            if (i == 3) {
                this.e = 3;
                cVar.F();
                return;
            }
            return;
        }
        this.e = 1;
        cVar.p();
    }

    public void n(int i) {
        Logger.logI("DDPay.PasswdPresenter", "verifyPasswd " + i, "0");
        j.c cVar = this.f25432a;
        if (cVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075CE", "0");
            return;
        }
        this.f = 1;
        this.e = 3;
        this.z = i;
        cVar.F();
    }

    public void o(String str) {
        Logger.logI("DDPay.PasswdPresenter", "passwd " + str, "0");
        if (this.f25432a == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075CE", "0");
            return;
        }
        int i = this.e;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    Logger.logI("DDPay.PasswdPresenter", "[passwd] unknown currentState " + this.e, "0");
                    return;
                }
                Logger.logI("DDPay.PasswdPresenter", "passwd verifyPasswd " + str, "0");
                this.f25432a.H();
                this.s.d(str, this.f, this.z, this.x, this.u, this.A);
                return;
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(this.t, str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Dc", "0");
                this.f25432a.H();
                int i2 = this.f;
                if (i2 != 0) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            Logger.logI("DDPay.PasswdPresenter", "[passwd] unknown curType " + this.f + " in CONFIRM_STATE", "0");
                            return;
                        }
                        this.s.b(str, this.b, this.u, this.A);
                        return;
                    }
                    this.s.c(str, this.u, this.w, this.y, this.A);
                    return;
                } else if (this.c) {
                    this.s.e(str, this.A);
                    return;
                } else {
                    this.s.a(str, this.u, this.w, this.v, this.d, this.f25432a.y(), this.A);
                    return;
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Dm", "0");
                this.e = 1;
                this.f25432a.z();
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075CL", "0");
        this.t = str;
        this.e = 2;
        this.f25432a.x();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.d
    @Deprecated
    /* renamed from: p */
    public void r(j.c cVar) {
        this.f25432a = cVar;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075DZ", "0");
    }

    public g(j.c cVar, TagFactory tagFactory) {
        this.f25432a = cVar;
        this.s = com.xunmeng.pinduoduo.wallet.common.d.a.b(tagFactory);
    }

    public void l(String str) {
        this.d = str;
    }

    public void m(String str) {
        this.y = str;
    }
}
