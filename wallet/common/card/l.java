package com.xunmeng.pinduoduo.wallet.common.card;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;
import com.xunmeng.pinduoduo.wallet.common.network.Action;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public Integer f25495a;
    public a c;
    public CardEntity d;
    public boolean e;
    public Object f;
    private int l;
    public int b = 1;
    private String m = com.pushsdk.a.d;
    private int n = 0;
    private String o = com.pushsdk.a.d;
    private String p = com.pushsdk.a.d;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(int i, String str, int i2);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b {
        void c(CardEntity cardEntity, l lVar);

        void d(CardEntity cardEntity, l lVar);

        void e(String str, int i);
    }

    private void r(final String str, String str2, Integer num, int i, String str3, String str4, String str5, String str6, final b bVar) {
        com.xunmeng.pinduoduo.wallet.common.d.a.a().f(this.f, str, str2, num, i, this.f25495a, str3, str4, str5, str6, new com.xunmeng.pinduoduo.wallet.common.network.a<CardEntity>() { // from class: com.xunmeng.pinduoduo.wallet.common.card.l.1
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: d */
            public void onResponseErrorWithAction(int i2, HttpError httpError, CardEntity cardEntity, Action action) {
                int i3;
                Logger.logD("DDPay.BankIdPresenter", "onResponseError: " + i2, "0");
                l.this.e = false;
                String str7 = com.pushsdk.a.d;
                if (httpError != null) {
                    if (httpError.getError_msg() != null) {
                        str7 = httpError.getError_msg();
                    }
                    i3 = httpError.getError_code();
                } else {
                    i3 = -1;
                }
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.e(str7, i3);
                } else {
                    l.this.k(null, str, str7, i3);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: e */
            public void onResponseSuccess(int i2, CardEntity cardEntity) {
                l.this.e = false;
                if (cardEntity == null) {
                    onResponseErrorWithAction(i2, null, null, null);
                    return;
                }
                cardEntity.cardId = str;
                if (bVar != null) {
                    if (CardEntity.needCreditInput(cardEntity)) {
                        bVar.c(cardEntity, l.this);
                        return;
                    } else {
                        bVar.d(cardEntity, l.this);
                        return;
                    }
                }
                l.this.k(cardEntity, str, com.pushsdk.a.d, 0);
            }
        });
    }

    public void g(String str) {
        h(str, null, null, -1, null, null, null);
    }

    public void h(String str, String str2, Integer num, int i, String str3, String str4, String str5) {
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
        this.p = this.o;
        this.o = str;
        if (m >= 11 && m <= 19) {
            if (m < 12 && this.b == 3) {
                this.b = 2;
            }
            if (q()) {
                com.xunmeng.pinduoduo.wallet.common.network.j.b(this.f);
                String str6 = null;
                if (this.l == 1) {
                    str6 = "0";
                }
                this.e = true;
                r(str, str2, num, i, str3, str4, str6, str5, null);
            } else {
                CardEntity cardEntity = this.d;
                if (cardEntity != null) {
                    cardEntity.cardId = str;
                }
                k(this.d, str, com.pushsdk.a.d, 0);
            }
        } else {
            this.b = 1;
            this.m = com.pushsdk.a.d;
            this.n = 0;
        }
        s();
    }

    private boolean q() {
        if (this.b == 3 && !TextUtils.isEmpty(this.p) && com.xunmeng.pinduoduo.aop_defensor.l.m(this.p) >= 11 && !TextUtils.isEmpty(this.o) && com.xunmeng.pinduoduo.aop_defensor.l.m(this.o) >= 11 && TextUtils.equals(com.xunmeng.pinduoduo.aop_defensor.i.b(this.p, 0, 11), com.xunmeng.pinduoduo.aop_defensor.i.b(this.o, 0, 11))) {
            return false;
        }
        return true;
    }

    private void s() {
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(this.b, this.m, this.n);
        }
    }

    public boolean i() {
        if (this.b != 3) {
            return false;
        }
        return true;
    }

    public void k(CardEntity cardEntity, String str, String str2, int i) {
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(this.o, str)) {
            Logger.logI("DDPay.BankIdPresenter", "onCardEntity cardId not match " + str, "0");
            return;
        }
        this.d = cardEntity;
        if (cardEntity == null) {
            this.b = 1;
        } else {
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(this.o);
            if (m >= 12 && m <= 19) {
                this.b = 3;
            } else if (m >= 11 && m < 12) {
                this.b = 2;
            } else {
                this.b = 1;
            }
        }
        this.m = str2;
        this.n = i;
        s();
    }

    public l(int i) {
        this.l = 0;
        this.l = i;
    }

    public void j(String str, String str2, Integer num, int i, String str3, String str4, String str5, b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075DN", "0");
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075El", "0");
            return;
        }
        com.xunmeng.pinduoduo.wallet.common.network.j.b(this.f);
        r(str, str2, num, i, str3, str4, "1", str5, bVar);
    }
}
