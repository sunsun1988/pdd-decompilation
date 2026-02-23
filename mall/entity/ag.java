package com.xunmeng.pinduoduo.mall.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ag {
    private List<aq> A;
    private List<Object> B;

    /* renamed from: a  reason: collision with root package name */
    public q f17561a;
    public PromotionDialogCouponInfo b;
    private MallCombinationInfo x;
    private aj y;
    private List<aq> z;
    private boolean u = false;
    private boolean v = false;
    private boolean w = false;
    private boolean C = false;
    private int D = -1;

    public void j(MallCombinationInfo mallCombinationInfo) {
        MallCombinationInfo.n memberCouponInfo;
        this.x = mallCombinationInfo;
        if (mallCombinationInfo != null && (memberCouponInfo = mallCombinationInfo.getMemberCouponInfo()) != null) {
            o(memberCouponInfo.a(), memberCouponInfo.b(), memberCouponInfo.c());
        }
    }

    public List<aq> n() {
        if (this.A == null) {
            this.A = new ArrayList();
        }
        return this.A;
    }

    public void o(String str, String str2, List<aq> list) {
        List<aq> list2;
        this.A = list;
        if (!TextUtils.isEmpty(str) && (list2 = this.A) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
            while (V.hasNext()) {
                aq aqVar = (aq) V.next();
                if (aqVar != null) {
                    aqVar.setCellTitle(str);
                    aqVar.setDialogTitle(str2);
                }
            }
        }
    }

    public boolean t() {
        if (this.u && this.v) {
            return true;
        }
        return false;
    }

    public void d(int i) {
        this.D = i;
    }

    public void e(boolean z) {
        this.u = z;
    }

    public void g(boolean z) {
        this.C = z;
    }

    public void h(boolean z) {
        this.v = z;
    }

    public void l(aj ajVar) {
        this.y = ajVar;
    }

    public void q(List<Object> list) {
        this.B = list;
    }

    public void s(boolean z) {
        this.w = z;
    }

    public int c() {
        return this.D;
    }

    public boolean f() {
        return this.C;
    }

    public MallCombinationInfo i() {
        return this.x;
    }

    public aj k() {
        return this.y;
    }

    public List<aq> m() {
        return this.z;
    }

    public List<Object> p() {
        return this.B;
    }

    public boolean r() {
        return this.w;
    }
}
