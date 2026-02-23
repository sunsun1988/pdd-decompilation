package com.xunmeng.pinduoduo.image_search.entity;

import com.xunmeng.pinduoduo.image_search.entity.box.ImageSearchBox;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    private String I;
    private String L;
    private int O;
    private String P;
    private int Q;
    private int R;
    private String S;
    private String T;
    private com.xunmeng.pinduoduo.image_search.j.j U;
    private ImageSearchBox V;
    private ImageSearchResponse W;
    private int J = 1;
    private boolean K = true;
    private boolean M = true;
    private boolean N = false;

    public static j a() {
        return new j();
    }

    public boolean f() {
        if ((this.R & 15) != 0) {
            return true;
        }
        return false;
    }

    public boolean q() {
        if (this.J != 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "SearchQuery{sort='" + this.I + "', searchPage=" + this.J + ", showLoading=" + this.K + ", imageUrl='" + this.L + "', isFirstSearch=" + this.M + ", fromViewfinder=" + this.N + ", requestId=" + this.O + ", flip='" + this.P + "', from=" + this.R + ", dataModel=" + this.U + ", captureFocusBox=" + this.V + '}';
    }

    public String u() {
        String str = this.I;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public boolean h() {
        if (f() && this.R != 4) {
            return true;
        }
        return false;
    }

    public j A(int i) {
        this.O = i;
        return this;
    }

    public j C(ImageSearchBox imageSearchBox) {
        this.V = imageSearchBox;
        return this;
    }

    public j E(ImageSearchResponse imageSearchResponse) {
        this.W = imageSearchResponse;
        return this;
    }

    public j H(String str) {
        this.T = str;
        return this;
    }

    public j c(String str) {
        this.L = str;
        return this;
    }

    public j e(int i) {
        this.Q = i;
        return this;
    }

    public j i(int i) {
        this.R = i;
        return this;
    }

    public j j(String str) {
        this.S = str;
        return this;
    }

    public j l(boolean z) {
        this.M = z;
        return this;
    }

    public j n(com.xunmeng.pinduoduo.image_search.j.j jVar) {
        this.U = jVar;
        return this;
    }

    public j o(int i) {
        this.J = i;
        return this;
    }

    public j s(boolean z) {
        this.K = z;
        return this;
    }

    public j t(String str) {
        this.I = str;
        return this;
    }

    public void w(String str) {
        this.P = str;
    }

    public j y(boolean z) {
        this.N = z;
        return this;
    }

    public ImageSearchBox B() {
        return this.V;
    }

    public ImageSearchResponse D() {
        return this.W;
    }

    public String F() {
        return this.S;
    }

    public String G() {
        return this.T;
    }

    public String b() {
        return this.L;
    }

    public int d() {
        return this.Q;
    }

    public int g() {
        return this.R;
    }

    public boolean k() {
        return this.M;
    }

    public com.xunmeng.pinduoduo.image_search.j.j m() {
        return this.U;
    }

    public int p() {
        return this.J;
    }

    public boolean r() {
        return this.K;
    }

    public String v() {
        return this.P;
    }

    public boolean x() {
        return this.N;
    }

    public int z() {
        return this.O;
    }
}
