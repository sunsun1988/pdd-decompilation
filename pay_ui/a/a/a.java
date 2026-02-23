package com.xunmeng.pinduoduo.pay_ui.a.a;

import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_pay.f;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f18919a;
    public final InterfaceC0771a b;
    public boolean d;
    public int c = 3;
    public final Runnable e = new Runnable() { // from class: com.xunmeng.pinduoduo.pay_ui.a.a.a.1
        @Override // java.lang.Runnable
        public void run() {
            if (!a.this.d) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074hJ", "0");
            } else if (a.h(a.this) > 0) {
                l.O(a.this.f18919a, ImString.getString(R.string.app_pay_guide_wx_credit_with_timer, Integer.valueOf(a.this.c)));
                f.b("Pay.TimerUtil#timer", a.this.e, 1000L);
            } else {
                l.O(a.this.f18919a, ImString.getString((int) R.string.app_pay_guide_wx_credit));
                a.this.b.a();
            }
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.pay_ui.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0771a {
        void a();
    }

    public void f() {
        this.d = true;
        l.O(this.f18919a, ImString.getString(R.string.app_pay_guide_wx_credit_with_timer, Integer.valueOf(this.c)));
        f.c(this.e);
        f.b("Pay.TimerUtil#timer", this.e, 1000L);
    }

    public void g() {
        this.d = false;
        f.c(this.e);
    }

    static /* synthetic */ int h(a aVar) {
        int i = aVar.c - 1;
        aVar.c = i;
        return i;
    }

    public a(TextView textView, InterfaceC0771a interfaceC0771a) {
        this.f18919a = textView;
        this.b = interfaceC0771a;
    }
}
