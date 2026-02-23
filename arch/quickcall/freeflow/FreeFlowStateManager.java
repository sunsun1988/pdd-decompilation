package com.xunmeng.pinduoduo.arch.quickcall.freeflow;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.net_interface.hera.c;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class FreeFlowStateManager {
    private static FreeFlowStateManager i;

    /* renamed from: a  reason: collision with root package name */
    public FreeFlowStateEnmu f8411a = FreeFlowStateEnmu.UNKNOW;
    public String b = com.pushsdk.a.d;
    private a j = new a() { // from class: com.xunmeng.pinduoduo.arch.quickcall.freeflow.FreeFlowStateManager.1
    };
    public CopyOnWriteArrayList<b> c = new CopyOnWriteArrayList<>();

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b {
        void a(FreeFlowStateEnmu freeFlowStateEnmu, String str);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum FreeFlowStateEnmu {
        UNKNOW(-1),
        NO_FREEFLOW(0),
        FREEFLOW(1);
        
        private int value;

        FreeFlowStateEnmu(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static FreeFlowStateManager e() {
        if (i == null) {
            synchronized (FreeFlowStateManager.class) {
                if (i == null) {
                    i = new FreeFlowStateManager();
                }
            }
        }
        return i;
    }

    public void d(a aVar) {
        if (aVar != null) {
            this.j = aVar;
        }
    }

    public void h(final FreeFlowStateEnmu freeFlowStateEnmu, final String str) {
        c.a().post("FreeFlowStateManager#updateFreeFlowState", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.freeflow.FreeFlowStateManager.2
            @Override // java.lang.Runnable
            public void run() {
                if (FreeFlowStateManager.this.f8411a == freeFlowStateEnmu && TextUtils.equals(FreeFlowStateManager.this.b, str)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072rj\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(freeFlowStateEnmu.getValue()), str);
                    return;
                }
                FreeFlowStateManager.this.f8411a = freeFlowStateEnmu;
                FreeFlowStateManager.this.b = str;
                Iterator<b> it = FreeFlowStateManager.this.c.iterator();
                while (it.hasNext()) {
                    b next = it.next();
                    if (next != null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ri\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(FreeFlowStateManager.this.f8411a.getValue()), FreeFlowStateManager.this.b);
                        next.a(FreeFlowStateManager.this.f8411a, FreeFlowStateManager.this.b);
                    }
                }
            }
        });
    }

    public FreeFlowStateEnmu f() {
        return this.f8411a;
    }

    public String g() {
        return this.b;
    }
}
