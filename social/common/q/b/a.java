package com.xunmeng.pinduoduo.social.common.q.b;

import android.text.TextUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.common.util.MarmotErrorEvent;
import com.xunmeng.pinduoduo.social.common.util.ci;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static boolean c = ci.k();
    private final C0880a d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.common.q.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0880a {

        /* renamed from: a  reason: collision with root package name */
        public final MarmotErrorEvent f22091a;
        public String b;
        public String c;
        public int d;
        public String e;
        public String f;
        public int g;
        public String h;
        public String i;
        public String j;
        public final Map<String, String> k = new HashMap();
        public ErrorReportParams.ErrorType l;

        public C0880a m(String str, String str2) {
            l.I(this.k, str, str2);
            return this;
        }

        public C0880a n(String str, String str2) {
            if (str != null && str2 != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                return m(str, str2);
            }
            return this;
        }

        public void o() {
            new a(this).b();
        }

        public String toString() {
            return "Builder{marmotErrorEvent=" + this.f22091a + ", url='" + this.b + "', httpMethod='" + this.c + "', httpCode=" + this.d + ", errorMsg='" + this.e + "', pageSn=" + this.g + ", pageUrl='" + this.h + "', referPageName='" + this.i + "', referPageSn='" + this.j + "', payload=" + this.k + ", errorType=" + this.l + '}';
        }

        public C0880a(MarmotErrorEvent marmotErrorEvent) {
            this.f22091a = marmotErrorEvent;
        }
    }

    public static C0880a a(MarmotErrorEvent marmotErrorEvent) {
        return new C0880a(marmotErrorEvent);
    }

    public void b() {
        if (!c) {
            return;
        }
        ErrorReportParams.a aVar = new ErrorReportParams.a();
        aVar.q(30040);
        aVar.o(this.d.f22091a.getErrorCode());
        if (!TextUtils.isEmpty(this.d.e)) {
            aVar.p(this.d.e);
        } else {
            aVar.p(this.d.f22091a.getErrorDesc());
        }
        if (!TextUtils.isEmpty(this.d.f)) {
            aVar.t(this.d.f);
        }
        if (!TextUtils.isEmpty(this.d.b)) {
            aVar.l(this.d.b);
        }
        if (!TextUtils.isEmpty(this.d.c)) {
            aVar.n(this.d.c);
        }
        if (this.d.d != 0) {
            aVar.k(this.d.d);
        }
        if (this.d.g != 0) {
            aVar.u(this.d.g);
        }
        if (!TextUtils.isEmpty(this.d.h)) {
            aVar.v(this.d.h);
        }
        if (!TextUtils.isEmpty(this.d.i)) {
            aVar.x(this.d.i);
        }
        if (!TextUtils.isEmpty(this.d.j)) {
            aVar.y(this.d.j);
        }
        if (!this.d.k.isEmpty()) {
            aVar.B(this.d.k);
        }
        if (this.d.l != null) {
            aVar.j(this.d.l);
        }
        ITracker.PMMReport().errorReport(aVar.F());
    }

    private a(C0880a c0880a) {
        this.d = c0880a;
    }
}
