package com.xunmeng.pinduoduo.web.prerender;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.meepo.core.base.Page;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class s {
    private Page j;
    private boolean m = false;
    private volatile int l = 0;
    private boolean k = PreRenderUtil.d();

    public boolean b() {
        return p(4);
    }

    private void n() {
        Bundle arguments = this.j.l().getArguments();
        String fragment = this.j.l().toString();
        if (arguments != null && !TextUtils.isEmpty(arguments.getString("PRE_RENDER_STATUS"))) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000761Y\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", fragment, arguments.toString(), Boolean.valueOf(arguments.getBoolean("USE_PRE_RENDER")), arguments.getString("PRE_RENDER_STATUS"));
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000761X\u0005\u0007%s", "0", fragment);
        }
    }

    private boolean o() {
        Page page;
        if (!this.k || (page = this.j) == null || page.l() == null || !a.a(this.j.l())) {
            return false;
        }
        return !TextUtils.equals(a.c(this.j.l()), "pre_render_show");
    }

    private boolean p(int i) {
        Page page;
        boolean z = false;
        if (this.k && (page = this.j) != null && page.l() != null) {
            if (!a.a(this.j.l()) || this.m || !TextUtils.equals(a.c(this.j.l()), "pre_render_show")) {
                return false;
            }
            if ((this.l | i) != this.l) {
                z = true;
            }
            if (z) {
                this.l = i | this.l;
            }
        }
        return z;
    }

    public boolean c() {
        return p(8);
    }

    public boolean e() {
        Fragment l = this.j.l();
        if (a.e(l, "pre_render_show") && !l.g().p(l)) {
            PLog.logI("PreRenderLifecycle", "interceptOnResume remove : " + l, "0");
            PreRenderUtil.s(l);
        }
        return o();
    }

    public boolean i(String str, String str2) {
        boolean d = a.d(this.j.l(), "pre_render_ready_show");
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007620\u0005\u0007%b", "0", Boolean.valueOf(d));
        if (d) {
            return true;
        }
        if (a.e(this.j.l(), "pre_render_show") && l.g().p(this.j.l())) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007621", "0");
            l.g().n();
            PreRenderUtil.j(str, str2, 9);
        }
        return false;
    }

    public s(Page page) {
        this.j = page;
    }

    public boolean a(Bundle bundle) {
        n();
        if (bundle != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000761l", "0");
            this.m = true;
        }
        boolean p = p(2);
        if (p) {
            PreRenderUtil.p(this.j);
            PreRenderUtil.n(this.j, "nativePageCreate");
        }
        return p;
    }

    public boolean d() {
        return o();
    }

    public boolean f() {
        return o();
    }

    public boolean g() {
        return o();
    }

    public boolean h() {
        return o();
    }
}
