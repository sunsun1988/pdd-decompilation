package com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel;

import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.ViewModel;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.a.b;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardBindInfo;
import com.xunmeng.pinduoduo.wallet.common.card.rec.c;
import com.xunmeng.pinduoduo.wallet.common.card.rec.d;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BindBankCardViewModel extends ViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final MutableLiveData<Boolean> f25409a = new MutableLiveData<>();
    public final MutableLiveData<CardBindInfo> b = new MutableLiveData<>();
    public final MutableLiveData<d> c = new MutableLiveData<>();
    public final b d = new b();
    public com.xunmeng.pinduoduo.popup.highlayer.a.b e = null;

    public void f(Object obj, String str) {
        this.f25409a.setValue(Boolean.TRUE);
        this.d.e(obj, str, new com.xunmeng.pinduoduo.wallet.common.network.a<CardBindInfo>() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel.BindBankCardViewModel.1
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseErrorWithAction(int i, HttpError httpError, CardBindInfo cardBindInfo, Action action) {
                Logger.logE("DDPay.BindBankCardViewModel", "[requestBindBankCardInfo] error with code: " + i, "0");
                BindBankCardViewModel.this.f25409a.setValue(Boolean.FALSE);
                BindBankCardViewModel.this.b.setValue(null);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseSuccess(int i, CardBindInfo cardBindInfo) {
                BindBankCardViewModel.this.f25409a.setValue(Boolean.FALSE);
                if (cardBindInfo != null) {
                    CollectionUtils.removeNull(cardBindInfo.getFastBankInfoList());
                }
                BindBankCardViewModel.this.b.setValue(cardBindInfo);
            }
        });
    }

    public void g(Object obj) {
        this.d.d(obj, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel.BindBankCardViewModel.2
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                Logger.logE("DDPay.BindBankCardViewModel", "[requestRetainPopupInfo] error with code: " + i, "0");
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (jSONObject == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00075Cq", "0");
                } else if (BindBankCardViewModel.this.e == null) {
                    BindBankCardViewModel.this.e = com.xunmeng.pinduoduo.wallet.common.e.b.a(jSONObject);
                } else {
                    BindBankCardViewModel.this.e.e(jSONObject);
                }
            }
        });
    }

    public void h(Object obj) {
        this.d.f(obj, new c.b() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel.BindBankCardViewModel.3
            @Override // com.xunmeng.pinduoduo.wallet.common.card.rec.c.b
            public void b(List<d> list) {
                d dVar;
                MutableLiveData<d> mutableLiveData = BindBankCardViewModel.this.c;
                if (list != null && !list.isEmpty()) {
                    dVar = (d) l.y(list, 0);
                } else {
                    dVar = null;
                }
                mutableLiveData.setValue(dVar);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.card.rec.c.InterfaceC0933c
            public void c(HttpError httpError) {
                Logger.logE("DDPay.BindBankCardViewModel", "[requestRecPhoneInfo] error:" + httpError, "0");
                BindBankCardViewModel.this.c.setValue(null);
            }
        });
    }
}
