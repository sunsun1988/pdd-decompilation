package com.xunmeng.pinduoduo.wallet.pay.internal.installments;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.ViewModel;
import android.text.TextUtils;
import com.aimi.android.common.interfaces.TagFactory;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.base.services.LiveDataBus;
import com.xunmeng.pinduoduo.wallet.common.card.o;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.InstallmentCardListResponse;
import com.xunmeng.pinduoduo.wallet.pay.internal.installments.q;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SelectInstallmentCreditCardViewModel extends ViewModel {

    /* renamed from: a  reason: collision with root package name */
    public LiveDataBus f25840a = new LiveDataBus();
    private q i = new q();
    public MutableLiveData<InstallmentCardListResponse> b = new MutableLiveData<>();
    public com.xunmeng.pinduoduo.wallet.common.base.f c = new com.xunmeng.pinduoduo.wallet.common.base.f(this.f25840a);

    public void d(LiveDataBus liveDataBus) {
        this.f25840a = liveDataBus;
        this.c = new com.xunmeng.pinduoduo.wallet.common.base.f(liveDataBus);
    }

    public void e(TagFactory tagFactory) {
        this.i.a(tagFactory);
    }

    public void f(q.a aVar) {
        this.i.b(aVar);
        this.c.a();
        this.i.c(new com.xunmeng.pinduoduo.wallet.common.network.a<InstallmentCardListResponse>() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.installments.SelectInstallmentCreditCardViewModel.1
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseSuccess(int i, InstallmentCardListResponse installmentCardListResponse) {
                SelectInstallmentCreditCardViewModel.this.c.c();
                if (installmentCardListResponse == null) {
                    SelectInstallmentCreditCardViewModel.this.b.postValue(null);
                    SelectInstallmentCreditCardViewModel.this.f25840a.getChannel("EVENT_SELECT_INSTALLMENT_CARD_ERROR_TIP", String.class).postValue(ImString.getString((int) R.string.wallet_common_err_network));
                    return;
                }
                SelectInstallmentCreditCardViewModel.this.b.postValue(installmentCardListResponse);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseErrorWithAction(int i, HttpError httpError, InstallmentCardListResponse installmentCardListResponse, Action action) {
                String str = null;
                SelectInstallmentCreditCardViewModel.this.b.postValue(null);
                if (httpError != null) {
                    str = httpError.getError_msg();
                }
                if (TextUtils.isEmpty(str)) {
                    str = ImString.getString((int) R.string.wallet_common_err_network);
                }
                SelectInstallmentCreditCardViewModel.this.f25840a.getChannel("EVENT_SELECT_INSTALLMENT_CARD_ERROR_TIP", String.class).postValue(str);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.a, com.xunmeng.pinduoduo.wallet.common.network.i
            public void onFailure(Exception exc) {
                SelectInstallmentCreditCardViewModel.this.b.postValue(null);
                SelectInstallmentCreditCardViewModel.this.f25840a.getChannel("EVENT_SELECT_INSTALLMENT_CARD_ERROR_TIP", String.class).postValue(ImString.getString((int) R.string.wallet_common_err_network));
            }
        });
    }

    public void g(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075M8", "0");
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075M9", "0");
            return;
        }
        this.c.b();
        this.i.d(str, new o.b() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.installments.SelectInstallmentCreditCardViewModel.2
            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.b
            public void d(int i, HttpError httpError, Action action) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075M6\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), httpError, action);
                SelectInstallmentCreditCardViewModel.this.c.c();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.b
            public void c(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar) {
                String str2;
                SelectInstallmentCreditCardViewModel.this.c.c();
                LiveDataBus.BusLiveData channel = SelectInstallmentCreditCardViewModel.this.f25840a.getChannel("EVENT_SELECT_INSTALLMENT_FAST_BIND_SUCCESS", String.class);
                if (eVar != null) {
                    str2 = eVar.bindId;
                } else {
                    str2 = null;
                }
                channel.postValue(str2);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.b
            public void f() {
                SelectInstallmentCreditCardViewModel.this.c.c();
                SelectInstallmentCreditCardViewModel.this.f25840a.getChannel("EVENT_SELECT_INSTALLMENT_FAST_BIND_FAILED").postValue(new Object());
            }
        });
    }

    public LiveData<InstallmentCardListResponse> h() {
        return this.b;
    }
}
