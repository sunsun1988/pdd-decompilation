package com.xunmeng.pinduoduo.data_reporter.e;

import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.quickcall.f;
import java.io.IOException;
import okhttp3.ah;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.data_reporter.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0605a {
        void a(boolean z, int i, String str);
    }

    public static void a(String str, String str2, final InterfaceC0605a interfaceC0605a) {
        QuickCall.n(str).r(str2).E(false).L().w(new QuickCall.b<String>() { // from class: com.xunmeng.pinduoduo.data_reporter.e.a.1
            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(f<String> fVar) {
                boolean z = false;
                if (fVar != null) {
                    int b = fVar.b();
                    if (fVar.c() && b >= 200 && b < 300) {
                        z = true;
                    }
                    ah a2 = fVar.a();
                    InterfaceC0605a.this.a(z, b, a2 != null ? a2.r() : null);
                    return;
                }
                InterfaceC0605a.this.a(false, 0, null);
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(IOException iOException) {
                InterfaceC0605a.this.a(false, 0, null);
            }
        });
    }
}
