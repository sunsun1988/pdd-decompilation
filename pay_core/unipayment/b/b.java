package com.xunmeng.pinduoduo.pay_core.unipayment.b;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pay_core.unipayment.item.d;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public d f18914a;
    private List<d> p = new LinkedList();
    private List<d> q = new LinkedList();
    private List<d> r = new LinkedList();
    public boolean b = false;
    public JSONObject c = new JSONObject();
    private a s = new a(this);

    public void e(List<d> list) {
        LinkedList linkedList = new LinkedList();
        this.p = linkedList;
        if (list != null) {
            linkedList.addAll(list);
        }
    }

    public void f(d dVar) {
        this.f18914a = dVar;
        if (dVar != null) {
            dVar.j = true;
        }
    }

    public boolean j() {
        if (l.u(this.r) > 0) {
            return true;
        }
        return false;
    }

    public void k(List<d> list) {
        this.s.a(list, null);
    }

    public void l(List<d> list, Integer num) {
        this.s.a(list, num);
    }

    public void m(List<d> list) {
        this.s.b(list);
    }

    public void n(d dVar) {
        this.s.c(dVar);
    }

    public void o() {
        this.s.d();
    }

    public List<d> d() {
        return this.p;
    }

    public boolean g() {
        return this.b;
    }

    public List<d> h() {
        return this.q;
    }

    public List<d> i() {
        return this.r;
    }
}
