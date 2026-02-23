package com.xunmeng.pinduoduo.wallet_api;

import android.app.Activity;
import android.content.Intent;
import com.xunmeng.pinduoduo.opensdk.b;
import com.xunmeng.pinduoduo.opensdk.c;
import com.xunmeng.pinduoduo.wallet_api.interfaces.IDDPOpenSDKService;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements c {
    @Override // com.xunmeng.pinduoduo.opensdk.c
    public void a(Activity activity, int i, Intent intent, b bVar) {
        ((IDDPOpenSDKService) Router.build("module_service_ddp_opensdk").getModuleService(IDDPOpenSDKService.class)).payAuth(activity, i, intent, bVar);
    }
}
