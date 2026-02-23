package com.xunmeng.pinduoduo.wallet.common.foreign;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.arch.lifecycle.f;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.wallet.common.card.m;
import com.xunmeng.pinduoduo.wallet.common.foreign.entity.ForeignBindResult;
import com.xunmeng.pinduoduo.wallet.common.util.p;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ForeignBindHandler extends m implements f, MessageReceiver {
    private ForeignBindResult mBindResult;
    private b mForeignBindListener;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.mForeignBindListener = null;
        MessageCenter.getInstance().unregister(this);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.m
    protected boolean hitWebBindPage(String str) {
        String str2;
        if (TextUtils.isEmpty(this.mWebBindLink)) {
            str2 = p.f();
        } else {
            str2 = this.mWebBindLink;
        }
        if (str != null && str.contains(str2)) {
            return true;
        }
        return false;
    }

    public boolean onActivityResult(int i, int i2, Intent intent) {
        if (i == 1003) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ha", "0");
            b bVar = this.mForeignBindListener;
            if (bVar != null) {
                bVar.a(this.mBindResult);
                return true;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Hb", "0");
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (l.R("onExternalBankCardStatusChange", message0.name)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Gm\u0005\u0007%s", "0", message0.payload.toString());
            ForeignBindResult foreignBindResult = (ForeignBindResult) JSONFormatUtils.fromJson(message0.payload, ForeignBindResult.class);
            this.mBindResult = foreignBindResult;
            if (foreignBindResult == null) {
                this.mBindResult = new ForeignBindResult();
            }
            if (this.mWebBindBizId != null && l.R(this.mWebBindBizId, this.mBindResult.foreignBizId) && this.mForeignBindListener != null) {
                int i = this.mBindResult.bindStatus;
                if (i != 2 && i != 3) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Gu\u0005\u0007%s", "0", Integer.valueOf(i));
                    return;
                }
                b bVar = this.mForeignBindListener;
                this.mForeignBindListener = null;
                bVar.a(this.mBindResult);
                removeTopWebBindPage();
                return;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Gv\u0005\u0007%s\u0005\u0007%s", "0", this.mWebBindBizId, this.mBindResult.bizId);
        }
    }

    public void registerAndForward(Context context, a aVar, b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075H9", "0");
        this.mWebBindBizId = aVar.g();
        this.mForeignBindListener = bVar;
        this.mWebBindLink = aVar.m();
        this.mBindResult = null;
        aVar.j(context, 1003);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        MessageCenter.getInstance().register(this, "onExternalBankCardStatusChange");
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.m
    protected String TAG() {
        return "DDPay.ForeignBindCardHandler";
    }
}
