package com.xunmeng.pinduoduo.common.track;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.b;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.util.ac;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.common.track.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0599a implements b {
        private final ErrorReportParams.a A;
        private final Map<String, String> z;

        @Override // com.xunmeng.core.track.api.b
        public void l() {
            this.A.B(this.z);
            ITracker.PMMReport().errorReport(this.A.F());
        }

        @Override // com.xunmeng.core.track.api.b
        /* renamed from: m */
        public C0599a a(String str) {
            this.A.l(str);
            return this;
        }

        @Override // com.xunmeng.core.track.api.b
        /* renamed from: n */
        public C0599a b(boolean z) {
            this.A.E(!z);
            return this;
        }

        @Override // com.xunmeng.core.track.api.b
        /* renamed from: p */
        public C0599a d(int i) {
            this.A.o(i);
            return this;
        }

        @Override // com.xunmeng.core.track.api.b
        /* renamed from: q */
        public C0599a e(int i) {
            this.A.q(i);
            return this;
        }

        @Override // com.xunmeng.core.track.api.b
        /* renamed from: r */
        public C0599a f(String str) {
            this.A.p(str);
            return this;
        }

        @Override // com.xunmeng.core.track.api.b
        /* renamed from: s */
        public C0599a g(Map<String, String> map) {
            try {
            } catch (Throwable th) {
                Logger.logW("PddReport.ErrorEventTrack", "Payload throw " + th.getMessage(), "0");
            }
            if (ac.c(map)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073cp", "0");
                return this;
            }
            this.z.putAll(map);
            return this;
        }

        @Override // com.xunmeng.core.track.api.b
        /* renamed from: t */
        public C0599a h(String str, String str2) {
            if (str != null && str2 != null) {
                this.z.put(str, str2);
            }
            return this;
        }

        @Override // com.xunmeng.core.track.api.b
        /* renamed from: u */
        public C0599a i(String str) {
            this.A.v(str);
            return this;
        }

        @Override // com.xunmeng.core.track.api.b
        /* renamed from: v */
        public C0599a j(String str) {
            this.A.m(str);
            return this;
        }

        @Override // com.xunmeng.core.track.api.b
        /* renamed from: w */
        public C0599a k(String str, String str2) {
            this.A.z(str, str2);
            return this;
        }

        public void y() {
            this.A.E(true);
            l();
        }

        private C0599a() {
            this.z = new HashMap();
            this.A = new ErrorReportParams.a();
        }

        @Override // com.xunmeng.core.track.api.b
        /* renamed from: o */
        public C0599a c(Context context) {
            return this;
        }

        public C0599a x(String str) {
            return this;
        }
    }

    public static C0599a a() {
        return new C0599a();
    }
}
