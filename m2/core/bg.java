package com.xunmeng.pinduoduo.m2.core;

import com.xunmeng.pinduoduo.lego.debug.ILegoDebugServiceCore;
import xmg.mobilebase.lego.c_m2.VMState;
import xmg.mobilebase.lego.c_m2.VMTValue;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bg {
    private static final ILegoDebugServiceCore h = com.xunmeng.pinduoduo.lego.v8.e.a.b().c();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static a f17267a;
        public com.xunmeng.pinduoduo.m2.core.a b = new com.xunmeng.pinduoduo.m2.core.a();
        public boolean c = false;
        public boolean d = false;
        public int e = 0;
        public boolean f = false;

        public static a g() {
            a aVar = new a();
            f17267a = aVar;
            return aVar;
        }

        private a() {
        }
    }

    public static void a(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ILegoDebugServiceCore iLegoDebugServiceCore;
        if (!fVar.r.c && (iLegoDebugServiceCore = h) != null) {
            boolean e = iLegoDebugServiceCore.e(true, fVar.r);
            if (e) {
                iLegoDebugServiceCore.d("0", 1002, 2, fVar.r);
            }
            ar.f(e, fVar);
            return;
        }
        ar.f(false, fVar);
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ILegoDebugServiceCore iLegoDebugServiceCore;
        if (fVar.r.c && (iLegoDebugServiceCore = h) != null) {
            iLegoDebugServiceCore.d("0", 1002, 3, fVar.r);
            iLegoDebugServiceCore.g(cVar, fVar);
            iLegoDebugServiceCore.c(fVar.r);
            iLegoDebugServiceCore.e(false, fVar.r);
            ar.f(true, fVar);
            return;
        }
        ar.f(false, fVar);
    }

    public static void f(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ILegoDebugServiceCore iLegoDebugServiceCore;
        if (fVar.r.c && (iLegoDebugServiceCore = h) != null) {
            if (ar.m(fVar) < 1) {
                ar.f(false, fVar);
                return;
            }
            ah n = ar.n(0, fVar);
            if (!n.bw()) {
                ar.f(false, fVar);
                return;
            }
            iLegoDebugServiceCore.d("0", n.bt(), 3, fVar.r);
            fVar.r.e--;
            if (fVar.r.e == 0) {
                iLegoDebugServiceCore.e(fVar.r.f, fVar.r);
            }
            ar.f(true, fVar);
            return;
        }
        ar.f(false, fVar);
    }

    public static void g(String str, int i, int i2, a aVar) {
        ILegoDebugServiceCore iLegoDebugServiceCore = h;
        if (iLegoDebugServiceCore != null) {
            iLegoDebugServiceCore.d(str, i, i2, aVar);
        }
    }

    public static VMTValue c(VMState vMState, VMTValue[] vMTValueArr) {
        vMState.startCpuProfile();
        return VMTValue.E(vMState);
    }

    public static VMTValue d(VMState vMState, VMTValue[] vMTValueArr) {
        vMState.stopCpuProfile();
        h.h(vMState.getContext());
        return VMTValue.E(vMState);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ILegoDebugServiceCore iLegoDebugServiceCore;
        if (ar.m(fVar) >= 1 && (iLegoDebugServiceCore = h) != null) {
            ah n = ar.n(0, fVar);
            if (!n.bw()) {
                ar.f(false, fVar);
                return;
            }
            int bt = n.bt();
            if (fVar.r.e == 0) {
                fVar.r.f = fVar.r.c;
            }
            boolean e = iLegoDebugServiceCore.e(true, fVar.r);
            if (e) {
                fVar.r.e++;
                iLegoDebugServiceCore.d("0", bt, 2, fVar.r);
                iLegoDebugServiceCore.f(true, fVar.r);
            }
            ar.f(e, fVar);
            return;
        }
        ar.f(false, fVar);
    }
}
