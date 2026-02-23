package com.xunmeng.pinduoduo.mall.filter;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.mall.entity.MallPageGoods;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    private f A;
    private MallPageGoods.FilterBarsInfo r;
    private String x;
    private f z;
    private List<f> s = new ArrayList();
    private List<f> t = new ArrayList();
    private boolean u = false;
    private String v = "0";
    private String w = "default";
    private boolean y = false;

    public void a(MallPageGoods.FilterBarsInfo filterBarsInfo) {
        if (filterBarsInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.u(filterBarsInfo.getSortInfoList()) != 0) {
            this.r = filterBarsInfo;
            b(filterBarsInfo.getSortInfoList(), filterBarsInfo.getSizeFilterInfoList());
        }
    }

    public void b(List<f> list, List<f> list2) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.t) != 0) {
            B(list2);
        } else {
            this.t.clear();
            this.t.addAll(list2);
        }
        this.s.clear();
        this.s.addAll(list);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            f fVar = (f) V.next();
            if (fVar.d() == 3) {
                fVar.i(this.u);
            }
            if (fVar.d() == 5) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.l());
                while (V2.hasNext()) {
                    f fVar2 = (f) V2.next();
                    if (fVar2.m() && !TextUtils.isEmpty(fVar2.f())) {
                        this.v = fVar2.f();
                        this.z = fVar2;
                    } else if (fVar2.n() && !TextUtils.isEmpty(fVar2.f())) {
                        this.x = fVar2.f();
                        this.A = fVar2;
                    }
                }
            }
            List<f> l = fVar.l();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(l) > 0) {
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(l);
                while (true) {
                    if (V3.hasNext()) {
                        f fVar3 = (f) V3.next();
                        if (fVar3.g()) {
                            this.w = fVar3.f();
                            break;
                        }
                    }
                }
            } else if (fVar.g()) {
                this.w = fVar.f();
            }
        }
        Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
        while (V4.hasNext()) {
            f fVar4 = (f) V4.next();
            List<f> l2 = fVar4.l();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(l2) > 0) {
                Iterator V5 = com.xunmeng.pinduoduo.aop_defensor.l.V(l2);
                while (true) {
                    if (!V5.hasNext()) {
                        break;
                    } else if (((f) V5.next()).g()) {
                        fVar4.k(true);
                        break;
                    }
                }
            }
        }
    }

    public String c() {
        String str = this.w;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.s);
        while (V.hasNext()) {
            f fVar = (f) V.next();
            List<f> l = fVar.l();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(l) > 0) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(l);
                while (true) {
                    if (V2.hasNext()) {
                        f fVar2 = (f) V2.next();
                        if (fVar2.isTemporarySelected()) {
                            str = fVar2.f();
                            break;
                        }
                    }
                }
            } else if (fVar.isTemporarySelected()) {
                str = fVar.f();
            }
        }
        if (TextUtils.isEmpty(str)) {
            return "default";
        }
        return str;
    }

    public String d() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.t);
        while (V.hasNext()) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(((f) V.next()).l());
            while (V2.hasNext()) {
                f fVar = (f) V2.next();
                if (fVar.isTemporarySelected() || fVar.g()) {
                    stringBuffer.append(";");
                    stringBuffer.append(fVar.f());
                }
            }
        }
        if (stringBuffer.length() > 0) {
            stringBuffer.deleteCharAt(0);
        }
        return stringBuffer.toString();
    }

    public void e() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.t);
        while (V.hasNext()) {
            f fVar = (f) V.next();
            fVar.setTemporarySelected(false);
            fVar.commitSelected(true);
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.l());
            while (V2.hasNext()) {
                f fVar2 = (f) V2.next();
                fVar2.setTemporarySelected(false);
                fVar2.commitSelected(true);
            }
        }
    }

    public void f(f fVar) {
        if (!this.y && fVar != null && 5 == fVar.d()) {
            this.y = true;
            List<f> l = fVar.l();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(l);
            while (V.hasNext()) {
                f fVar2 = (f) V.next();
                if (fVar2.m()) {
                    fVar2.o(false);
                } else {
                    fVar2.o(true);
                }
                if (fVar2.n()) {
                    fVar2.p(false);
                } else {
                    fVar2.p(true);
                }
            }
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(l);
            while (V2.hasNext()) {
                f fVar3 = (f) V2.next();
                if (fVar3.m()) {
                    this.z = fVar3;
                    this.v = fVar3.f();
                }
                if (fVar3.n()) {
                    this.A = fVar3;
                    this.x = fVar3.f();
                }
            }
        }
    }

    public f h() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.s);
        while (V.hasNext()) {
            f fVar = (f) V.next();
            if (fVar.d() == 5) {
                return fVar;
            }
        }
        return null;
    }

    private void B(List<f> list) {
        boolean z;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            f fVar = (f) V.next();
            int indexOf = this.t.indexOf(fVar);
            if (indexOf >= 0) {
                List<f> l = ((f) com.xunmeng.pinduoduo.aop_defensor.l.y(this.t, indexOf)).l();
                List<f> l2 = fVar.l();
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(l) == com.xunmeng.pinduoduo.aop_defensor.l.u(l2)) {
                    for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(l); i++) {
                        f fVar2 = (f) com.xunmeng.pinduoduo.aop_defensor.l.y(l2, i);
                        boolean g = fVar2.g();
                        fVar2.setTemporarySelected(((f) com.xunmeng.pinduoduo.aop_defensor.l.y(l, i)).isTemporarySelected());
                        if (g && fVar2.isTemporarySelected()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        fVar2.k(z);
                    }
                }
            }
        }
        this.t.clear();
        this.t.addAll(list);
    }

    public void g(String str) {
        boolean z;
        f h = h();
        if (h != null && !TextUtils.isEmpty(str)) {
            List<f> l = h.l();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(l);
            while (true) {
                if (V.hasNext()) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, ((f) V.next()).f())) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (!z) {
                return;
            }
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(l);
            while (V2.hasNext()) {
                f fVar = (f) V2.next();
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, fVar.f())) {
                    fVar.o(true);
                    fVar.p(false);
                    this.z = fVar;
                    this.v = fVar.f();
                } else {
                    fVar.o(false);
                    fVar.p(true);
                    this.A = fVar;
                    this.x = fVar.f();
                }
            }
        }
    }

    public void l(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.v = str;
        }
    }

    public void n(boolean z) {
        this.u = z;
    }

    public void q(boolean z) {
        this.y = z;
    }

    public List<f> i() {
        return this.s;
    }

    public List<f> j() {
        return this.t;
    }

    public String k() {
        return this.v;
    }

    public boolean m() {
        return this.u;
    }

    public f o() {
        return this.z;
    }

    public f p() {
        return this.A;
    }
}
