package com.xunmeng.pinduoduo.app_favorite_mall.d;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static a f7377a = new a();
    private long A;
    private boolean B;
    private String C;
    private com.xunmeng.pinduoduo.app_favorite_mall.entity.a D;
    private com.xunmeng.pinduoduo.app_favorite_mall.entity.a E;
    private boolean F;
    private String G;
    private int H;
    private int I = 0;
    private boolean J;
    private boolean K;
    private boolean L;
    private int y;
    private int z;

    private boolean M() {
        return TextUtils.equals(this.G, com.aimi.android.common.auth.b.g());
    }

    public void k(com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar) {
        this.D = aVar;
        this.G = com.aimi.android.common.auth.b.g();
    }

    private a() {
    }

    public boolean t() {
        if (M() && this.B && this.D != null && com.xunmeng.pinduoduo.app_apm_page.apm.a.a() - this.A <= 180000 && this.I > ScreenUtil.getDisplayHeight() && !this.K) {
            return true;
        }
        return false;
    }

    public void c(int i) {
        this.y = i;
    }

    public void e(int i) {
        this.z = i;
    }

    public void f(long j) {
        this.A = j;
    }

    public void g(boolean z) {
        this.B = z;
    }

    public void i(String str) {
        this.C = str;
    }

    public void l(com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar) {
        this.E = aVar;
    }

    public void o(boolean z) {
        this.F = z;
    }

    public void q(int i) {
        this.H = i;
    }

    public void s(int i) {
        this.I = i;
    }

    public void u(boolean z) {
        this.J = z;
    }

    public void w(boolean z) {
        this.K = z;
    }

    public void x(boolean z) {
        this.L = z;
    }

    public int b() {
        return this.y;
    }

    public int d() {
        return this.z;
    }

    public String h() {
        return this.C;
    }

    public com.xunmeng.pinduoduo.app_favorite_mall.entity.a j() {
        return this.D;
    }

    public com.xunmeng.pinduoduo.app_favorite_mall.entity.a m() {
        return this.E;
    }

    public boolean n() {
        return this.F;
    }

    public int p() {
        return this.H;
    }

    public int r() {
        return this.I;
    }

    public boolean v() {
        return this.J;
    }
}
