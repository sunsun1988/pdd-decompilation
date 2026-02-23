package com.xunmeng.pinduoduo.app_pay.core.cell;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.pay_core.common.ErrorInfo;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class d extends a {
    protected IPaymentService.a callback;
    BaseFragment mFragment;
    protected com.xunmeng.pinduoduo.pay_core.a.a mPayContext;
    com.xunmeng.pinduoduo.pay_core.common.b mPayInfo;
    PayParam mPayParam;

    abstract int getPeriod();

    void sendMessage(int i, int i2) {
        if (this.mPayParam != null && this.callback != null) {
            PayResult payResult = new PayResult();
            payResult.period = i;
            payResult.setPaymentType(this.mPayParam.getPaymentType());
            payResult.setPayResult(i2);
            this.callback.b(payResult);
            IPaymentService.a aVar = this.callback;
            if (aVar instanceof IPaymentService.b) {
                ((IPaymentService.b) aVar).h();
            }
        }
    }

    void sendMessage(int i, int i2, HttpError httpError, ErrorPayload errorPayload) {
        if (this.mPayParam != null && this.callback != null) {
            PayResult payResult = new PayResult();
            payResult.setPaymentType(this.mPayParam.getPaymentType());
            payResult.setPayResult(2);
            payResult.period = i;
            payResult.code = i2;
            if (httpError != null) {
                payResult.errorInfo = new ErrorInfo();
                payResult.errorInfo.setCode(httpError.getError_code());
                payResult.errorInfo.setMsg(httpError.getError_msg());
            }
            payResult.httpError = httpError;
            payResult.errorPayload = errorPayload;
            this.callback.b(payResult);
            IPaymentService.a aVar = this.callback;
            if (aVar instanceof IPaymentService.b) {
                ((IPaymentService.b) aVar).h();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(d dVar) {
        if (dVar != null) {
            this.mPayInfo = dVar.mPayInfo;
            this.mPayParam = dVar.mPayParam;
            this.callback = dVar.callback;
            this.mFragment = dVar.mFragment;
            this.mPayContext = dVar.mPayContext;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.a
    public void dispatch() {
        Logger.logI("PayCell", getClass().getSimpleName(), "0");
        super.dispatch();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void sendMessage(int i) {
        sendMessage(getPeriod(), i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void sendMessage(int i, HttpError httpError) {
        sendMessage(getPeriod(), i, httpError, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void sendMessage(int i, HttpError httpError, ErrorPayload errorPayload) {
        sendMessage(getPeriod(), i, httpError, errorPayload);
    }
}
