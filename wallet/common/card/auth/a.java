package com.xunmeng.pinduoduo.wallet.common.card.auth;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.wallet.common.auth.status.bean.b;
import com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BaseBioAuthBizService;
import com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BioAuthBizService;
import com.xunmeng.pinduoduo.wallet.common.card.j;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements BaseBioAuthBizService.a {
    private final FragmentActivity d;
    private final j.b e;
    private final BioAuthInfo f = new BioAuthInfo();
    private final Runnable g;

    private void h() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075En", "0");
        Runnable runnable = this.g;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BaseBioAuthBizService.a
    public void a(int i, String str) {
        this.f.payToken = str;
        this.e.l = this.f;
        h();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BaseBioAuthBizService.a
    public void b(FragmentActivity fragmentActivity, boolean z, String str) {
        this.f.needReopenFingerprint = z;
        this.f.verifyTip = str;
        this.e.l = this.f;
        h();
    }

    public void c() {
        if (!l.R("BIND_CARD", this.e.f25493a)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075DL", "0");
            h();
        } else if (!AbTest.instance().isFlowControl("ab_wallet_bind_card_bio_auth_5980", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075DM", "0");
            h();
        } else if (this.e.o()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Em", "0");
            h();
        } else {
            b bVar = new b();
            bVar.f25448a = String.valueOf(this.e.b);
            bVar.b = this.e.h;
            new BioAuthBizService(this.d, this, bVar).authenticate("ADD_CARD_PAGE");
        }
    }

    public a(Fragment fragment, Context context, j.b bVar, Runnable runnable) {
        FragmentActivity fragmentActivity;
        if (fragment != null && fragment.isAdded()) {
            fragmentActivity = fragment.getActivity();
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null && (context instanceof FragmentActivity)) {
            fragmentActivity = (FragmentActivity) context;
        }
        this.d = fragmentActivity;
        this.e = bVar;
        this.g = runnable;
    }
}
