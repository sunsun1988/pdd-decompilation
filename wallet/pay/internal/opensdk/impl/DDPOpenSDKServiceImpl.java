package com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.impl;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.opensdk.AuthResp;
import com.xunmeng.pinduoduo.opensdk.b;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.widget.dialog.e;
import com.xunmeng.pinduoduo.wallet_api.entity.PayReq;
import com.xunmeng.pinduoduo.wallet_api.interfaces.IDDPOpenSDKService;
import com.xunmeng.router.Router;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class DDPOpenSDKServiceImpl implements IDDPOpenSDKService {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$showPayAuthFailedDialog$0$DDPOpenSDKServiceImpl(b bVar, View view) {
        com.xunmeng.pinduoduo.wallet_api.entity.a aVar = new com.xunmeng.pinduoduo.wallet_api.entity.a();
        aVar.f18616a = -1;
        aVar.d(new Bundle());
        bVar.c(-201, "check auth failed");
    }

    public void showPayAuthFailedDialog(Activity activity, String str, final b bVar) {
        View.OnClickListener onClickListener = new View.OnClickListener(bVar) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.impl.a

            /* renamed from: a  reason: collision with root package name */
            private final b f25868a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DDPOpenSDKServiceImpl.lambda$showPayAuthFailedDialog$0$DDPOpenSDKServiceImpl(this.f25868a, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25868a = bVar;
            }
        };
        e.a(activity).showCloseBtn(true).confirm(ImString.getString((int) R.string.wallet_common_err_known)).content(str).onConfirm(onClickListener).setOnCloseBtnClickListener(onClickListener).create().show();
    }

    private PayReq createPayReq(Intent intent) {
        Bundle n = j.n(intent);
        if (n == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075MX", "0");
            return null;
        }
        PayReq payReq = new PayReq();
        payReq.fromBundle(n);
        return payReq;
    }

    public String getErrorMsg(AuthResp authResp) {
        String string = ImString.getString((int) R.string.wallet_pay_pay_auth_failed_dialog_content);
        List asList = Arrays.asList(101, 102, 103, Integer.valueOf((int) ErrorCode.EVENT_TRANSFER_ERROR), Integer.valueOf((int) ConversationInfo.CONVERSATION_SUB_TYPE_MALL));
        if (authResp != null && !asList.contains(Integer.valueOf(authResp.return_code)) && authResp.return_msg != null && l.m(authResp.return_msg) != 0) {
            return authResp.return_msg;
        }
        return string;
    }

    @Override // com.xunmeng.pinduoduo.wallet_api.interfaces.IDDPOpenSDKService
    public void payAuth(final Activity activity, final int i, Intent intent, final b bVar) {
        final PayReq createPayReq = createPayReq(intent);
        if (createPayReq == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075MG", "0");
            WalletMarmot.d(WalletMarmot.MarmotError.OPEN_SDK_AUTH_ERROR).l();
            showPayAuthFailedDialog(activity, ImString.getString((int) R.string.wallet_pay_pay_auth_failed_dialog_content), bVar);
            return;
        }
        if (!activity.isFinishing()) {
            com.xunmeng.pinduoduo.wallet.pay.internal.ui.j.g(activity);
        }
        new com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.a.a(createPayReq, new com.xunmeng.pinduoduo.wallet_api.interfaces.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.impl.DDPOpenSDKServiceImpl.1
            @Override // com.xunmeng.pinduoduo.wallet_api.interfaces.a
            public void f(AuthResp authResp) {
                if (!bVar.b(authResp)) {
                    com.xunmeng.pinduoduo.wallet.pay.internal.ui.j.f();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075N5", "0");
                    HashMap hashMap = new HashMap();
                    l.I(hashMap, "sdk_version", createPayReq.sdkVersion);
                    WalletMarmot.d(WalletMarmot.MarmotError.OPEN_SDK_AUTH_ERROR).g(hashMap).l();
                    DDPOpenSDKServiceImpl dDPOpenSDKServiceImpl = DDPOpenSDKServiceImpl.this;
                    dDPOpenSDKServiceImpl.showPayAuthFailedDialog(activity, dDPOpenSDKServiceImpl.getErrorMsg(authResp), bVar);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putSerializable("__ddp_pay_req__", createPayReq);
                Router.build("DDPayEntryActivity").with(bundle).requestCode(i).go(activity);
            }
        }).a();
    }
}
