package com.xunmeng.pinduoduo.search.fragment;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class EventTrackInfoModel extends ViewModel {
    private static String J;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20175a;
    private final MutableLiveData<String> A = new MutableLiveData<>();
    private final MutableLiveData<String> B = new MutableLiveData<>();
    private final MutableLiveData<String> C = new MutableLiveData<>();
    private final MutableLiveData<String> D = new MutableLiveData<>();
    private final MutableLiveData<String> E = new MutableLiveData<>();
    private final MutableLiveData<String> F = new MutableLiveData<>();
    private final MutableLiveData<String> G = new MutableLiveData<>();
    private final MutableLiveData<String> H = new MutableLiveData<>();
    private final MutableLiveData<String> I = new MutableLiveData<>();

    public void b(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f20175a, false, 22736).f1422a) {
            return;
        }
        this.A.setValue(str);
    }

    public void c(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f20175a, false, 22738).f1422a) {
            return;
        }
        this.B.setValue(str);
    }

    public void d(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f20175a, false, 22744).f1422a) {
            return;
        }
        this.C.setValue(str);
    }

    public void e(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f20175a, false, 22752).f1422a) {
            return;
        }
        this.D.setValue(str);
    }

    public void f(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f20175a, false, 22753).f1422a) {
            return;
        }
        this.F.setValue(str);
    }

    public void g(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f20175a, false, 22755).f1422a) {
            return;
        }
        this.G.setValue(str);
    }

    public String h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20175a, false, 22760);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.A.getValue();
    }

    public String i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20175a, false, 22761);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.B.getValue();
    }

    public String j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20175a, false, 22762);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.C.getValue();
    }

    public String k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20175a, false, 22765);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.E.getValue();
    }

    public void l(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f20175a, false, 22767).f1422a) {
            return;
        }
        this.E.setValue(str);
    }

    public String m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20175a, false, 22768);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.F.getValue();
    }

    public String n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20175a, false, 22769);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.G.getValue();
    }

    public void q(LifecycleOwner lifecycleOwner, Observer<String> observer) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner, observer}, this, f20175a, false, 22771).f1422a) {
            return;
        }
        this.A.observe(lifecycleOwner, observer);
    }

    public void r(LifecycleOwner lifecycleOwner, Observer<String> observer) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner, observer}, this, f20175a, false, 22774).f1422a) {
            return;
        }
        this.C.observe(lifecycleOwner, observer);
    }

    public void s(LifecycleOwner lifecycleOwner, Observer<String> observer) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner, observer}, this, f20175a, false, 22776).f1422a) {
            return;
        }
        this.B.observe(lifecycleOwner, observer);
    }

    public void t(LifecycleOwner lifecycleOwner, Observer<String> observer) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner, observer}, this, f20175a, false, 22778).f1422a) {
            return;
        }
        this.D.observe(lifecycleOwner, observer);
    }

    public void u(LifecycleOwner lifecycleOwner, Observer<String> observer) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner, observer}, this, f20175a, false, 22787).f1422a) {
            return;
        }
        this.E.observe(lifecycleOwner, observer);
    }

    public void v(LifecycleOwner lifecycleOwner, Observer<String> observer) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner, observer}, this, f20175a, false, 22788).f1422a) {
            return;
        }
        this.F.observe(lifecycleOwner, observer);
    }

    public void w(LifecycleOwner lifecycleOwner, Observer<String> observer) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner, observer}, this, f20175a, false, 22789).f1422a) {
            return;
        }
        this.G.observe(lifecycleOwner, observer);
    }

    public void x(LifecycleOwner lifecycleOwner, Observer<String> observer) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner, observer}, this, f20175a, false, 22790).f1422a) {
            return;
        }
        this.H.observe(lifecycleOwner, observer);
    }

    public void y(LifecycleOwner lifecycleOwner, Observer<String> observer) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner, observer}, this, f20175a, false, 22793).f1422a) {
            return;
        }
        this.I.observe(lifecycleOwner, observer);
    }

    public void z(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f20175a, false, 22796).f1422a) {
            return;
        }
        this.I.setValue(str);
    }

    public static void p(String str) {
        J = str;
    }

    public static String o() {
        return J;
    }
}
