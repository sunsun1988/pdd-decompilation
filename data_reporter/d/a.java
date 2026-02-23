package com.xunmeng.pinduoduo.data_reporter.d;

import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private int e = 300;
    private int f = 20480;
    private InterfaceC0604a g = new InterfaceC0604a() { // from class: com.xunmeng.pinduoduo.data_reporter.d.a.1
        @Override // com.xunmeng.pinduoduo.data_reporter.d.a.InterfaceC0604a
        public int a(int i) {
            if (i <= 5) {
                return 1000;
            }
            if (i <= 10) {
                return 5000;
            }
            return StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT;
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.data_reporter.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0604a {
        int a(int i);
    }

    public void d(InterfaceC0604a interfaceC0604a) {
        this.g = interfaceC0604a;
    }

    public int a() {
        return this.e;
    }

    public int b() {
        return this.f;
    }

    public InterfaceC0604a c() {
        return this.g;
    }
}
