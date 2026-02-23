package com.xunmeng.pinduoduo.walletapi;

import android.content.Context;
import android.content.Intent;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface WalletApiService extends ModuleService {
    b getWalletLoading(Context context);

    void handleIntent(Intent intent, a aVar);

    boolean sendPayRequest(Context context, com.xunmeng.pinduoduo.walletapi.a.a aVar);
}
