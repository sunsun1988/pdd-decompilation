package com.xunmeng.pinduoduo.basiccomponent.pquic;

import com.xunmeng.pinduoduo.basiccomponent.pquic.report.PQuicConnectProfile;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private static a e = new a() { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.d.1
        @Override // com.xunmeng.pinduoduo.basiccomponent.pquic.d.a
        public void c(PQuicConnectProfile pQuicConnectProfile) {
        }

        @Override // com.xunmeng.pinduoduo.basiccomponent.pquic.d.a
        public void d(int i) {
        }

        @Override // com.xunmeng.pinduoduo.basiccomponent.pquic.d.a
        public boolean b() {
            return true;
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        boolean b();

        void c(PQuicConnectProfile pQuicConnectProfile);

        void d(int i);
    }

    public static boolean b() {
        return e.b();
    }

    public static void c(PQuicConnectProfile pQuicConnectProfile) {
        e.c(pQuicConnectProfile);
    }

    public static void d(int i) {
        e.d(i);
    }

    public static void a(a aVar) {
        e = aVar;
    }
}
