package com.xunmeng.pinduoduo.wallet.common.fastbind;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.arch.lifecycle.f;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.wallet.common.card.m;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.util.o;
import com.xunmeng.pinduoduo.wallet.common.util.p;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class FastBindHandler extends m implements f, MessageReceiver {
    private String mBankCode;
    private d mFastBindListener;

    public boolean onActivityResult(int i, int i2, Intent intent) {
        if (i == 1002) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075GI", "0");
            d dVar = this.mFastBindListener;
            if (dVar != null) {
                dVar.b(String.valueOf(this.mWebBindBizId), 0);
                return true;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075GJ", "0");
            return true;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.mFastBindListener = null;
        MessageCenter.getInstance().unregister(this);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.m
    protected boolean hitWebBindPage(String str) {
        String str2;
        if (TextUtils.isEmpty(this.mWebBindLink)) {
            str2 = e.f25543a;
        } else {
            str2 = this.mWebBindLink;
        }
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_wallet_fast_bind_remove_page_extra_match_5750", true);
        if (str != null) {
            if (str.contains(str2)) {
                return true;
            }
            if (isFlowControl && str.contains(p.e())) {
                return true;
            }
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add("onWalletFastBindResult");
        arrayList.add("onWalletFastBindFail");
        MessageCenter.getInstance().register(this, arrayList);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        String str;
        if (l.R("onWalletFastBindResult", message0.name)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fh\u0005\u0007%s", "0", message0.payload.toString());
            com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar = (com.xunmeng.pinduoduo.wallet.common.card.entity.e) JSONFormatUtils.fromJson(message0.payload, com.xunmeng.pinduoduo.wallet.common.card.entity.e.class);
            if (eVar != null && this.mWebBindBizId != null && l.R(this.mWebBindBizId, eVar.bizId) && this.mFastBindListener != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075FR", "0");
                d dVar = this.mFastBindListener;
                this.mFastBindListener = null;
                if (!TextUtils.isEmpty(eVar.bindId)) {
                    dVar.c(eVar);
                }
                removeTopWebBindPage();
                return;
            }
            Object[] objArr = new Object[2];
            objArr[0] = this.mWebBindBizId;
            if (eVar != null) {
                str = eVar.bizId;
            } else {
                str = "null result";
            }
            objArr[1] = str;
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075FS\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        } else if (l.R("onWalletFastBindFail", message0.name) && message0.payload != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075G5\u0005\u0007%s", "0", message0.payload.toString());
            String optString = message0.payload.optString("biz_id");
            int optInt = message0.payload.optInt("type", 0);
            if (this.mWebBindBizId != null && l.R(this.mWebBindBizId, optString) && this.mFastBindListener != null) {
                HashMap hashMap = new HashMap(4);
                l.I(hashMap, "biz_id", this.mWebBindBizId);
                l.I(hashMap, "action_type", String.valueOf(optInt));
                l.I(hashMap, "bank_code", this.mBankCode);
                WalletMarmot.d(WalletMarmot.MarmotError.FAST_BIND_3RD_WEB_ABORT).g(hashMap).l();
                this.mFastBindListener.b(this.mWebBindBizId, optInt);
                this.mFastBindListener = null;
            }
        }
    }

    public void forward(Context context, a aVar) {
        this.mWebBindLink = aVar.m();
        if (aVar.d != null && o.f()) {
            HashMap hashMap = new HashMap(2);
            l.I(hashMap, "biz_id", this.mWebBindBizId);
            l.I(hashMap, "bank_code", this.mBankCode);
            WalletMarmot.d(WalletMarmot.MarmotError.FAST_BIND_NOT_JUMP_WHEN_RESTORE).g(hashMap).l();
            return;
        }
        aVar.j(context, 1002);
    }

    public void register(a aVar, d dVar) {
        this.mWebBindBizId = aVar.g();
        this.mFastBindListener = dVar;
        this.mBankCode = aVar.n();
    }

    public void registerAndForward(Context context, a aVar, d dVar) {
        register(aVar, dVar);
        forward(context, aVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.m
    protected String TAG() {
        return "DDPay.FastBindHandler";
    }
}
