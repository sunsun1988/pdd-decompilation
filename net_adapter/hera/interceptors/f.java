package com.xunmeng.pinduoduo.net_adapter.hera.interceptors;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.net_adapter.AbstractMultiActiveAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f implements z {
    private static volatile boolean d;
    private static final AtomicBoolean e = new AtomicBoolean(false);
    private AbstractMultiActiveAdapter c;

    private static void f(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (dVar != null) {
            dVar.H = SystemClock.elapsedRealtime();
        }
    }

    private static void g(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        if (dVar != null) {
            dVar.J = SystemClock.elapsedRealtime();
        }
    }

    private static void h() {
        if (e.compareAndSet(false, true)) {
            d = TextUtils.equals("true", AbTest.optional().c("ab_exp_short_link_redirect_host_v2_66000", "false"));
            Logger.logI(com.pushsdk.a.d, "\u0005\u000749G\u0005\u0007%s", "0", Boolean.valueOf(d));
            AbTest.instance().staticRegisterExpKeyChangedListener("ab_exp_short_link_redirect_host_v2_66000", false, g.f18255a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01fc A[Catch: Exception -> 0x020a, TryCatch #0 {Exception -> 0x020a, blocks: (B:29:0x00e9, B:31:0x00f3, B:38:0x011b, B:42:0x0127, B:44:0x012b, B:46:0x0131, B:48:0x0139, B:47:0x0137, B:50:0x0143, B:52:0x014a, B:54:0x018a, B:56:0x01a7, B:61:0x01b4, B:65:0x01d5, B:69:0x01f6, B:53:0x0185, B:71:0x01fc, B:72:0x0200, B:33:0x00ff, B:35:0x0103, B:36:0x010e), top: B:84:0x00e9 }] */
    @Override // okhttp3.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.ah b(okhttp3.z.a r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 563
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.net_adapter.hera.interceptors.f.b(okhttp3.z$a):okhttp3.ah");
    }

    public f(AbstractMultiActiveAdapter abstractMultiActiveAdapter) {
        this.c = null;
        this.c = abstractMultiActiveAdapter;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void a() {
        d = TextUtils.equals("true", AbTest.optional().c("ab_exp_short_link_redirect_host_v2_66000", "false"));
        Logger.logI(com.pushsdk.a.d, "\u0005\u000749H\u0005\u0007%s", "0", Boolean.valueOf(d));
    }
}
