package com.xunmeng.pinduoduo.wallet.common.auth.status;

import com.xunmeng.pinduoduo.wallet.common.auth.status.bean.AuthBiometricResponse;
import com.xunmeng.pinduoduo.wallet.common.auth.status.bean.QueryAuthModeResponse;
import com.xunmeng.pinduoduo.wallet.common.auth.status.bean.c;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface a {
    void a(com.xunmeng.pinduoduo.wallet.common.network.a<ChallengeFactorResp> aVar);

    void b(String str, com.xunmeng.pinduoduo.wallet.common.network.a<QueryAuthModeResponse> aVar);

    void c(com.xunmeng.pinduoduo.wallet.common.auth.status.bean.a aVar, com.xunmeng.pinduoduo.wallet.common.network.a<AuthBiometricResponse> aVar2);

    void d(c cVar, com.xunmeng.pinduoduo.wallet.common.network.a<AuthBiometricResponse> aVar);
}
