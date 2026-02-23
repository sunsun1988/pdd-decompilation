package com.xunmeng.pinduoduo.wallet.common.accountbiz.a;

import com.xunmeng.pinduoduo.wallet.common.auth.passwd.NoSecretNewStyleVO;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;
import com.xunmeng.pinduoduo.wallet.common.card.o;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h extends a {
    public String j;
    public int k;
    public NoSecretNewStyleVO l;
    public final o.c i = com.xunmeng.pinduoduo.wallet.common.d.a.a();
    public com.xunmeng.pinduoduo.wallet.common.card.entity.d g = new com.xunmeng.pinduoduo.wallet.common.card.entity.d();
    public CardEntity h = new CardEntity();

    public void m(com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar) {
        if (dVar != null) {
            this.g = dVar;
        }
    }

    public void n(CardEntity cardEntity) {
        if (cardEntity != null) {
            this.h = cardEntity;
        }
    }

    public void o(String str, o.a aVar) {
        this.i.b(f(), this.h, this.g, this.f25318a.b, null, this.f25318a.z(), this.f25318a.C(), str, aVar);
    }

    public void p(String str, String str2, o.b bVar) {
        this.i.e(f(), this.j, str, str2, this.f25318a.z(), bVar);
    }
}
