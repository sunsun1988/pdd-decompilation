package com.xunmeng.pinduoduo.wallet.common.keyboard.a;

import android.app.Activity;
import android.content.Context;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.wallet.common.keyboard.i;
import com.xunmeng.pinduoduo.wallet.common.keyboard.o;
import com.xunmeng.pinduoduo.wallet.common.keyboard.p;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d implements com.xunmeng.f.a.b.a {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.f.a.b.b f25560a;
    private Context e;
    private p f = null;

    private p g(Context context) {
        p pVar = new p(context, h());
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.wallet.common.keyboard.f_0");
        pVar.f25572a = new i() { // from class: com.xunmeng.pinduoduo.wallet.common.keyboard.a.d.1
            @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.i
            public void q(String str) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075GN", "0");
                if (d.this.f25560a != null) {
                    d.this.f25560a.a(str);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.i
            public void r() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075GU", "0");
                if (d.this.f25560a != null) {
                    d.this.f25560a.b();
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.i
            public void o(int i) {
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.i
            public void s() {
            }
        };
        return pVar;
    }

    @Override // com.xunmeng.f.a.b.a
    public void c() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075GS", "0");
        Context context = this.e;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075GT\u0005\u0007%s\u0005\u0007%s", "0", activity, Boolean.valueOf(activity.isFinishing()));
            if (activity.isFinishing()) {
                return;
            }
        }
        if (d()) {
            this.f.dismiss();
        }
    }

    @Override // com.xunmeng.f.a.b.a
    public boolean d() {
        p pVar = this.f;
        if (pVar != null && pVar.isShowing()) {
            return true;
        }
        return false;
    }

    private boolean h() {
        return AbTest.instance().isFlowControl("app_wallet_keyboard_secure_5880", false);
    }

    @Override // com.xunmeng.f.a.b.a
    public void b(Context context, com.xunmeng.f.a.b.b bVar) {
        if (!d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075GO", "0");
            this.e = context;
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075GP\u0005\u0007%s\u0005\u0007%s", "0", activity, Boolean.valueOf(activity.isFinishing()));
                if (activity.isFinishing()) {
                    return;
                }
            }
            if (this.f == null) {
                this.f = g(context);
                this.f25560a = bVar;
            }
            this.f.c(o.d(1));
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075GQ", "0");
    }
}
