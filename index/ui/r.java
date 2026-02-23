package com.xunmeng.pinduoduo.index.ui;

import android.text.TextUtils;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r implements com.xunmeng.pinduoduo.index.a.b.e {
    private String X;
    private String Y;
    private boolean aa;
    private boolean ab;
    private String aj;
    private Integer ak;
    private boolean an;
    private String ao;
    private String ap;
    private boolean aq;
    private boolean ar;
    private boolean as;
    private String V = com.pushsdk.a.d;
    private String W = com.pushsdk.a.d;
    private int Z = 0;
    private boolean ac = false;
    private boolean ad = false;
    private boolean ae = false;
    private boolean af = true;
    private boolean ag = false;
    private long ah = 0;
    private long ai = 0;
    private long al = 0;
    private int am = 0;

    public boolean U(List<Integer> list) {
        if (list == null) {
            this.ar = false;
        } else {
            try {
                this.ar = list.contains(Integer.valueOf(this.V));
            } catch (NumberFormatException unused) {
                this.ar = false;
            }
        }
        return this.ar;
    }

    public Integer L() {
        if (this.ak == null) {
            com.xunmeng.pinduoduo.home.base.util.b.b("index_req_action_type_is_null", "reqActionType is null");
            this.ak = 6;
        }
        return this.ak;
    }

    public String O() {
        if (!TextUtils.isEmpty(this.ao)) {
            return this.ao;
        }
        if (!TextUtils.isEmpty(this.ap)) {
            return this.ap;
        }
        return this.V + "_";
    }

    public void A(long j) {
        this.ah = j;
    }

    public void C(boolean z) {
        this.ae = z;
    }

    public void E(long j) {
        this.ai = j;
    }

    public void G(long j) {
        this.al = j;
    }

    public void I(int i) {
        this.am = i;
    }

    public void K(String str) {
        this.aj = str;
    }

    public void M(String str) {
        this.ao = str;
    }

    public void P(String str) {
        this.ap = str;
    }

    public void R(boolean z) {
        this.an = z;
    }

    public void T(String str) {
        this.W = str;
    }

    @Override // com.xunmeng.pinduoduo.index.a.b.e
    public void e(Integer num) {
        this.ak = num;
    }

    public void g(boolean z) {
        this.aq = z;
    }

    public void j(boolean z) {
        this.as = z;
    }

    public void k(String str) {
        this.V = str;
    }

    public void m(String str) {
        this.X = str;
    }

    public void n(String str) {
        this.Y = str;
    }

    public void o(int i) {
        this.Z = i;
    }

    public void q(boolean z) {
        this.aa = z;
    }

    public void s(boolean z) {
        this.ab = z;
    }

    public void u(boolean z) {
        this.ac = z;
    }

    public void w(boolean z) {
        this.ad = z;
    }

    public void z(boolean z) {
        this.ag = z;
    }

    public long B() {
        return this.ah;
    }

    public long D() {
        return this.ai;
    }

    public long F() {
        return this.al;
    }

    public int H() {
        return this.am;
    }

    public String J() {
        return this.aj;
    }

    public String N() {
        return this.ap;
    }

    public boolean Q() {
        return this.an;
    }

    public String S() {
        return this.W;
    }

    @Override // com.xunmeng.pinduoduo.index.a.b.e
    public boolean a() {
        return this.ae;
    }

    @Override // com.xunmeng.pinduoduo.index.a.b.e
    public int b() {
        return this.Z;
    }

    @Override // com.xunmeng.pinduoduo.index.a.b.e
    public String c() {
        return this.V;
    }

    @Override // com.xunmeng.pinduoduo.index.a.b.e
    public String d() {
        return this.Y;
    }

    public boolean f() {
        return this.aq;
    }

    public boolean h() {
        return this.ar;
    }

    public boolean i() {
        return this.as;
    }

    public String l() {
        return this.X;
    }

    public boolean p() {
        return this.aa;
    }

    public boolean r() {
        return this.ab;
    }

    public boolean t() {
        return this.ac;
    }

    public boolean v() {
        return this.ad;
    }

    public boolean x() {
        return this.af;
    }

    public boolean y() {
        return this.ag;
    }
}
