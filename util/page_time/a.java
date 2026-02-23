package com.xunmeng.pinduoduo.util.page_time;

import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private int i;
    private int j;
    private int k;

    public void g() {
        h(null);
    }

    private boolean l() {
        if (this.i > 0 && this.j > 0) {
            return true;
        }
        return false;
    }

    public a f(long j) {
        if (l()) {
            long r = g.c().r(this.i);
            long q = g.c().q(this.i);
            long s = g.c().s(this.i);
            g.c().u(this.i, this.j, "page_create", j);
            if (q > 0 && r > 0 && r > q) {
                g.c().u(this.i, this.j, "unified_router", (j + q) - r);
            } else {
                g.c().u(this.i, this.j, "unified_router", j);
            }
            if (s > 0 && r > 0 && s > r) {
                g.c().u(this.i, this.j, "page_display", (j + s) - r);
            } else {
                g.c().u(this.i, this.j, "page_display", j);
            }
            return this;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Fragment fragment) {
        if (fragment != null) {
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                this.i = l.q(activity);
            }
            this.j = fragment.hashCode();
        }
    }

    public a b(String str) {
        if (l()) {
            g.c().u(this.i, this.j, str, SystemClock.elapsedRealtime());
        }
        return this;
    }

    public a c(String str, long j) {
        if (l()) {
            g.c().u(this.i, this.j, str, j);
        }
        return this;
    }

    public a d(String str, float f) {
        if (l()) {
            g.c().v(this.i, this.j, str, f);
        }
        return this;
    }

    public a e(String str, String str2) {
        if (l()) {
            g.c().w(this.i, this.j, str, str2);
        }
        return this;
    }

    public void h(Map<String, String> map) {
        if (l()) {
            g.c().x(this.k, this.i, this.j, map);
        }
    }

    public a a(int i) {
        this.k = i;
        return this;
    }
}
