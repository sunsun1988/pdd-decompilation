package com.xunmeng.pinduoduo.wallet.pay.internal.a;

import com.aimi.android.common.interfaces.TagFactory;
import com.xunmeng.pinduoduo.wallet.common.auth.status.ChallengeFactorResp;
import com.xunmeng.pinduoduo.wallet.pay.internal.a.c;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.InstallmentCardListResponse;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayInfoResult;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface d {
    void a(TagFactory tagFactory);

    void b(com.xunmeng.pinduoduo.arch.foundation.a.e<String> eVar);

    void c(c.p pVar, com.xunmeng.pinduoduo.wallet.common.network.a<PayInfoResult> aVar);

    void d(c.a aVar, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar2);

    void e(c.n nVar, a aVar);

    void f(c.n nVar, a aVar);

    void g(c.o oVar, a aVar);

    void h(c.i iVar, a aVar);

    void i(c.C0941c c0941c, a aVar);

    void j(c.k kVar, a aVar);

    void k(c.d dVar, com.xunmeng.pinduoduo.wallet.common.network.a<ChallengeFactorResp> aVar);

    void l(c.e eVar, a aVar);

    void m(c.h hVar, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar);

    void n(c.h hVar, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar);

    void o(c.l lVar, a aVar);

    void p(c.m mVar, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar);

    void q(c.g gVar, com.xunmeng.pinduoduo.wallet.common.network.a<InstallmentCardListResponse> aVar);

    void r(c.b bVar, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar);

    void s(c.f fVar, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar);
}
