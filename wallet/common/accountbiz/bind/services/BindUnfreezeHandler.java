package com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.services;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.OnLifecycleEvent;
import android.arch.lifecycle.ViewModel;
import android.arch.lifecycle.f;
import android.content.Context;
import android.net.Uri;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel.BindBankCardViewModel;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardBindInfo;
import com.xunmeng.pinduoduo.wallet.common.widget.dialog.e;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class BindUnfreezeHandler extends ViewModel implements f {
    public final MutableLiveData<Boolean> liveAccountFreeze = new MutableLiveData<>();
    private BindBankCardViewModel mViewModel;
    private String unFreezeBizId;
    private MessageReceiver unfreezeReceiver;

    private void tryShowAccountFreezeDialog(final Context context, boolean z) {
        final CardBindInfo cardBindInfo;
        String freezeBindCardTxt;
        String freezeBankCardBtn;
        BindBankCardViewModel bindBankCardViewModel = this.mViewModel;
        if (bindBankCardViewModel != null) {
            cardBindInfo = bindBankCardViewModel.b.getValue();
        } else {
            cardBindInfo = null;
        }
        if (cardBindInfo != null && context != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075AU", "0");
            AlertDialogHelper.Builder a2 = e.a(context);
            if (z) {
                freezeBindCardTxt = cardBindInfo.getFreezeModRealNameTxt();
            } else {
                freezeBindCardTxt = cardBindInfo.getFreezeBindCardTxt();
            }
            AlertDialogHelper.Builder cancel = a2.content(freezeBindCardTxt).cancel();
            if (z) {
                freezeBankCardBtn = cardBindInfo.getFreezeModRealNameBtn();
            } else {
                freezeBankCardBtn = cardBindInfo.getFreezeBankCardBtn();
            }
            cancel.confirm(freezeBankCardBtn).onConfirm(new View.OnClickListener(this, cardBindInfo, context) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.services.a

                /* renamed from: a  reason: collision with root package name */
                private final BindUnfreezeHandler f25377a;
                private final CardBindInfo b;
                private final Context c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25377a.lambda$tryShowAccountFreezeDialog$0$BindUnfreezeHandler(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25377a = this;
                    this.b = cardBindInfo;
                    this.c = context;
                }
            }).show();
            if (this.unfreezeReceiver == null) {
                this.unfreezeReceiver = new MessageReceiver(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.services.b

                    /* renamed from: a  reason: collision with root package name */
                    private final BindUnfreezeHandler f25378a;

                    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
                    public void onReceive(Message0 message0) {
                        this.f25378a.lambda$tryShowAccountFreezeDialog$1$BindUnfreezeHandler(message0);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25378a = this;
                    }
                };
                MessageCenter.getInstance().register(this.unfreezeReceiver, "onWalletUserAccountStatus");
            }
        }
    }

    public boolean isAccountFreeze() {
        return Boolean.TRUE.equals(this.liveAccountFreeze.getValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$tryShowAccountFreezeDialog$1$BindUnfreezeHandler(Message0 message0) {
        JSONObject jSONObject;
        boolean z;
        if (l.R("onWalletUserAccountStatus", message0.name) && (jSONObject = message0.payload) != null) {
            if (TextUtils.equals(this.unFreezeBizId, jSONObject.optString("unfreeze_biz_id"))) {
                int optInt = jSONObject.optInt("unfreeze");
                MutableLiveData<Boolean> mutableLiveData = this.liveAccountFreeze;
                if (optInt == 0) {
                    z = true;
                } else {
                    z = false;
                }
                mutableLiveData.setValue(Boolean.valueOf(z));
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Bl", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$tryShowAccountFreezeDialog$0$BindUnfreezeHandler(CardBindInfo cardBindInfo, Context context, View view) {
        this.unFreezeBizId = String.valueOf(System.currentTimeMillis());
        RouterService.getInstance().go(context, new Uri.Builder().path(cardBindInfo.getFreezeUrl()).appendQueryParameter("unfreeze_biz_id", this.unFreezeBizId).build().toString(), null);
    }

    public void onAttach(Fragment fragment, BindBankCardViewModel bindBankCardViewModel) {
        fragment.getLifecycle().a(this);
        this.mViewModel = bindBankCardViewModel;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        MessageCenter.getInstance().unregister(this.unfreezeReceiver);
    }

    public boolean tryUnfreeze(Context context, boolean z) {
        if (isAccountFreeze()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075AT", "0");
            tryShowAccountFreezeDialog(context, z);
            return true;
        }
        return false;
    }
}
