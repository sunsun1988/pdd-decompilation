package com.xunmeng.pinduoduo.arch.config.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.config.b.f;
import com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker;
import com.xunmeng.pinduoduo.arch.config.internal.c;
import com.xunmeng.pinduoduo.arch.config.internal.util.h;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import java.io.IOException;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements f<ABExpWorker.a> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8130a;
    QuickCall b;

    @Override // com.xunmeng.pinduoduo.arch.config.b.f
    public void c(final f.a<ABExpWorker.a> aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f8130a, false, 20894).f1422a) {
            return;
        }
        this.b.w(new QuickCall.b<ABExpWorker.a>() { // from class: com.xunmeng.pinduoduo.arch.config.b.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8131a;

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(IOException iOException) {
                if (com.android.efix.d.c(new Object[]{iOException}, this, f8131a, false, 20904).f1422a) {
                    return;
                }
                aVar.b(iOException);
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(com.xunmeng.pinduoduo.arch.quickcall.f<ABExpWorker.a> fVar) {
                if (com.android.efix.d.c(new Object[]{fVar}, this, f8131a, false, 20900).f1422a) {
                    return;
                }
                if (fVar == null) {
                    aVar.b(new IOException("response is null"));
                } else {
                    aVar.a(new g(fVar.h(), fVar.c(), fVar.a(), fVar.i()));
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.arch.config.b.f
    public void d() {
        if (com.android.efix.d.c(new Object[0], this, f8130a, false, 20898).f1422a) {
            return;
        }
        this.b.A();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Qm", "0");
    }

    public a(com.xunmeng.pinduoduo.arch.foundation.a.e<String> eVar, List<String> list, long j, boolean z, long j2, c.a aVar) {
        this.b = h.b(eVar, list, j, z, j2, aVar);
    }
}
