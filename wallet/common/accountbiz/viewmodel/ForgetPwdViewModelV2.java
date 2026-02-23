package com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel;

import android.os.Bundle;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BoundCardVerifyFragment;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;
import com.xunmeng.pinduoduo.wallet.common.card.entity.d;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ForgetPwdViewModelV2 extends BaseForgetPwdViewModel {
    private BoundCardVerifyFragment.a I;
    private String J;
    private boolean K;
    private boolean L;

    private void M() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ch", "0");
        f().getChannel("event_show_select_card_page").postValue(new Object());
    }

    private void N() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ci", "0");
        e().n(new CardEntity());
        f().getChannel("event_show_fill_card_page").postValue(new Object());
    }

    public void A(CardEntity cardEntity) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Cl", "0");
        e().n(cardEntity);
        f().getChannel("event_show_fill_user_info_page").postValue(new Object());
    }

    public void B(d dVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Cm", "0");
        e().m(dVar);
        q();
    }

    public void y(BoundCardVerifyFragment.a aVar, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Cj", "0");
        this.K = true;
        this.I = aVar;
        this.J = str;
        f().getChannel("event_show_fill_card_page").postValue(new Object());
    }

    public void z(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ck", "0");
        this.K = false;
        this.J = str;
        this.I = null;
        e().n(null);
        f().getChannel("event_show_fill_card_page").postValue(new Object());
    }

    public CardEntity E() {
        return e().h;
    }

    public void x() {
        String str;
        Bundle bundle = a().w;
        boolean z = true;
        z = (bundle == null || bundle.getInt("extra_key_bound_card_statue", 0) != 1) ? false : false;
        if (bundle != null) {
            str = bundle.getString("extra_key_card_user_name");
        } else {
            str = null;
        }
        this.J = str;
        if (z) {
            M();
        } else {
            N();
        }
    }

    public void G(boolean z) {
        this.L = z;
    }

    public BoundCardVerifyFragment.a C() {
        return this.I;
    }

    public String D() {
        return this.J;
    }

    public boolean F() {
        return this.K;
    }

    public boolean H() {
        return this.L;
    }
}
