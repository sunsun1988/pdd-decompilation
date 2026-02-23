package com.xunmeng.pinduoduo.lego.v8.view;

import android.content.Context;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoView extends InternalLegoView implements com.xunmeng.pinduoduo.lego.service.m, InternalLegoView.a {
    public static com.android.efix.a J;
    protected long K;

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.lego.v8.d f16961a;
    private boolean aj;
    private n ak;
    private int al;
    private float b;
    private float c;
    private float d;
    private float e;
    private float h;

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView
    public void A(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, J, false, 8705).f1422a) {
            return;
        }
        if (this.ak != null && z) {
            getLegoContext().bt(this.ak);
        }
        getLegoContext().bg(this.f16961a.j(), this.f16961a.i(), this.f16961a);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView
    public com.xunmeng.pinduoduo.lego.v8.core.c getLegoContext() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, J, false, 8704);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.lego.v8.core.c) c.b;
        }
        return super.getLegoContext();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView, com.xunmeng.pinduoduo.lego.service.m
    public void i(String str, String str2) throws Exception {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, J, false, 8707).f1422a) {
            return;
        }
        this.f16961a.h(str2);
        this.f16961a.k();
        this.f16961a.l(com.xunmeng.pinduoduo.lego.v8.utils.k.a());
        long a2 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
        try {
            super.i(str, str2);
            long a3 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
            com.xunmeng.pinduoduo.lego.v8.utils.k.r("LegoView", this.f16961a.i());
            getLegoContext().al();
            getLegoContext().N = this.K;
            this.K = 0L;
            getLegoContext().bz().a(this.f16961a.i());
            getLegoContext().bz().b(this.f16961a.j());
            getLegoContext().bg(this.f16961a.j(), this.f16961a.i(), this.f16961a);
            getLegoContext().bz().n(new com.xunmeng.pinduoduo.lego.v8.d.e());
            this.f16961a.o(a2, this.b, com.xunmeng.pinduoduo.lego.v8.utils.k.a() - a3, getLegoContext());
        } catch (Exception e) {
            this.f16961a.m(e, a2);
            throw e;
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView, com.xunmeng.pinduoduo.lego.service.m
    public void j(String str) throws Exception {
        if (com.android.efix.d.c(new Object[]{str}, this, J, false, 8708).f1422a) {
            return;
        }
        this.f16961a.k();
        this.f16961a.l(com.xunmeng.pinduoduo.lego.v8.utils.k.a());
        long a2 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
        try {
            super.j(str);
            long a3 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
            com.xunmeng.pinduoduo.lego.v8.utils.k.r("LegoView", this.f16961a.i());
            getLegoContext().al();
            getLegoContext().N = this.K;
            this.K = 0L;
            getLegoContext().bz().a(this.f16961a.i());
            getLegoContext().bz().b(this.f16961a.j());
            getLegoContext().bg(this.f16961a.j(), this.f16961a.i(), this.f16961a);
            getLegoContext().bz().n(new com.xunmeng.pinduoduo.lego.v8.d.e());
            n aE = getLegoContext().aE();
            if (aE != null) {
                aE.f16755a = true;
            }
            this.f16961a.o(a2, this.b, com.xunmeng.pinduoduo.lego.v8.utils.k.a() - a3, getLegoContext());
        } catch (Exception e) {
            this.f16961a.m(e, a2);
            throw e;
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.a
    public void p(float f) {
        if (com.android.efix.d.c(new Object[]{new Float(f)}, this, J, false, 8712).f1422a) {
            return;
        }
        this.b = f;
        int i = this.al + 1;
        this.al = i;
        if (i > 1) {
            this.f16961a.t();
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView, com.xunmeng.pinduoduo.lego.service.m
    public void setConfig(n nVar) {
        if (com.android.efix.d.c(new Object[]{nVar}, this, J, false, 8706).f1422a) {
            return;
        }
        this.ak = nVar;
        if (nVar != null) {
            nVar.f16755a = true;
            com.xunmeng.pinduoduo.lego.v8.d dVar = this.f16961a;
            if (dVar != null) {
                dVar.g(nVar.f());
            }
            if (getLegoContext() != null) {
                getLegoContext().bt(nVar);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView
    public void B(String str) throws Exception {
        String str2;
        String str3;
        if (com.android.efix.d.c(new Object[]{str}, this, J, false, 8711).f1422a) {
            return;
        }
        try {
            super.B(str);
            if (com.xunmeng.pinduoduo.m2.core.a.X()) {
                if (!this.aj) {
                    this.aj = true;
                    if (com.xunmeng.pinduoduo.m2.core.a.p()) {
                        if (getLegoContext() != null && com.xunmeng.pinduoduo.m2.core.a.o()) {
                            this.f16961a.p(getLegoContext());
                        }
                    } else if (getLegoContext() != null && getLegoContext().db()) {
                        this.f16961a.q(getLegoContext().aq());
                    }
                    this.f16961a.r(this.c, this.d, this.e, this.h, getLegoContext());
                    return;
                }
                return;
            }
            if (com.xunmeng.pinduoduo.m2.core.a.p()) {
                if (getLegoContext() != null && com.xunmeng.pinduoduo.m2.core.a.o()) {
                    this.f16961a.p(getLegoContext());
                }
            } else if (getLegoContext() != null && getLegoContext().db()) {
                this.f16961a.q(getLegoContext().aq());
            }
            this.f16961a.r(this.c, this.d, this.e, this.h, getLegoContext());
        } catch (Exception e) {
            com.xunmeng.pinduoduo.lego.v8.core.c legoContext = getLegoContext();
            if (str == null) {
                str2 = "data is null";
            } else {
                str2 = str;
            }
            if (legoContext != null && legoContext.cf() != null) {
                str3 = legoContext.cf().c.w();
            } else {
                str3 = com.pushsdk.a.d;
            }
            this.f16961a.s(legoContext, 1002, "render view error", e, this.c, this.d, this.e, this.h, "too long", str2, str3);
            ThrowableExtension.printStackTrace(e);
            throw e;
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView, com.xunmeng.pinduoduo.lego.service.m
    public void l(JsonObject jsonObject) throws Exception {
        String jsonObject2;
        String str;
        if (com.android.efix.d.c(new Object[]{jsonObject}, this, J, false, 8709).f1422a) {
            return;
        }
        try {
            super.l(jsonObject);
            if (com.xunmeng.pinduoduo.m2.core.a.X()) {
                if (!this.aj) {
                    this.aj = true;
                    if (com.xunmeng.pinduoduo.m2.core.a.p()) {
                        if (getLegoContext() != null && com.xunmeng.pinduoduo.m2.core.a.o()) {
                            this.f16961a.p(getLegoContext());
                        }
                    } else if (getLegoContext() != null && getLegoContext().db()) {
                        this.f16961a.q(getLegoContext().aq());
                    }
                    this.f16961a.r(this.c, this.d, this.e, this.h, getLegoContext());
                    return;
                }
                return;
            }
            if (com.xunmeng.pinduoduo.m2.core.a.p()) {
                if (getLegoContext() != null && com.xunmeng.pinduoduo.m2.core.a.o()) {
                    this.f16961a.p(getLegoContext());
                }
            } else if (getLegoContext() != null && getLegoContext().db()) {
                this.f16961a.q(getLegoContext().aq());
            }
            this.f16961a.r(this.c, this.d, this.e, this.h, getLegoContext());
        } catch (Exception e) {
            com.xunmeng.pinduoduo.lego.v8.core.c legoContext = getLegoContext();
            if (jsonObject == null) {
                jsonObject2 = "data is null";
            } else {
                jsonObject2 = jsonObject.toString();
            }
            String str2 = jsonObject2;
            if (legoContext != null && legoContext.cf() != null) {
                str = legoContext.cf().c.w();
            } else {
                str = com.pushsdk.a.d;
            }
            this.f16961a.s(legoContext, 1002, "render view error", e, this.c, this.d, this.e, this.h, "too long", str2, str);
            ThrowableExtension.printStackTrace(e);
            throw e;
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView, com.xunmeng.pinduoduo.lego.service.m
    public void m(JSONObject jSONObject) throws Exception {
        String jSONObject2;
        String str;
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, J, false, 8710).f1422a) {
            return;
        }
        try {
            super.m(jSONObject);
            if (com.xunmeng.pinduoduo.m2.core.a.X()) {
                if (!this.aj) {
                    this.aj = true;
                    if (com.xunmeng.pinduoduo.m2.core.a.p()) {
                        if (getLegoContext() != null && com.xunmeng.pinduoduo.m2.core.a.o()) {
                            this.f16961a.p(getLegoContext());
                        }
                    } else if (getLegoContext() != null && getLegoContext().db()) {
                        this.f16961a.q(getLegoContext().aq());
                    }
                    this.f16961a.r(this.c, this.d, this.e, this.h, getLegoContext());
                    return;
                }
                return;
            }
            if (com.xunmeng.pinduoduo.m2.core.a.p()) {
                if (getLegoContext() != null && com.xunmeng.pinduoduo.m2.core.a.o()) {
                    this.f16961a.p(getLegoContext());
                }
            } else if (getLegoContext() != null && getLegoContext().db()) {
                this.f16961a.q(getLegoContext().aq());
            }
            this.f16961a.r(this.c, this.d, this.e, this.h, getLegoContext());
        } catch (Exception e) {
            com.xunmeng.pinduoduo.lego.v8.core.c legoContext = getLegoContext();
            if (jSONObject == null) {
                jSONObject2 = "data is null";
            } else {
                jSONObject2 = jSONObject.toString();
            }
            String str2 = jSONObject2;
            if (legoContext != null && legoContext.cf() != null) {
                str = legoContext.cf().c.w();
            } else {
                str = com.pushsdk.a.d;
            }
            this.f16961a.s(legoContext, 1002, "render view error", e, this.c, this.d, this.e, this.h, "too long", str2, str);
            ThrowableExtension.printStackTrace(e);
            throw e;
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.a
    public void q(float f, float f2) {
        this.c = f;
        this.d = f2;
    }

    public LegoView(Context context, ILegoModuleService.Biz biz, String str) {
        super(context);
        this.b = -1.0f;
        this.c = -1.0f;
        this.d = -1.0f;
        this.e = -1.0f;
        this.h = -1.0f;
        this.al = 0;
        com.xunmeng.pinduoduo.lego.v8.d dVar = new com.xunmeng.pinduoduo.lego.v8.d(context, biz, str);
        this.f16961a = dVar;
        dVar.e();
        setListener(this);
        t();
    }

    public void L(long j) {
        this.K = j;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.a
    public void r(float f) {
        this.e = f;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.a
    public void s(float f) {
        this.h = f;
    }
}
