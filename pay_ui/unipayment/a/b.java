package com.xunmeng.pinduoduo.pay_ui.unipayment.a;

import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.core.j;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pay_core.channel.PayChannelsResult;
import com.xunmeng.pinduoduo.pay_core.common.ErrorInfo;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.g;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.pay_core.unipayment.c;
import com.xunmeng.pinduoduo.pay_core.unipayment.c.a;
import com.xunmeng.pinduoduo.pay_core.unipayment.item.d;
import com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.e;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements com.xunmeng.pinduoduo.pay_core.unipayment.c.a {
    public c b;
    private BaseFragment c;
    private com.xunmeng.pinduoduo.pay_core.channel.b d;

    private void e(com.xunmeng.pinduoduo.pay_core.channel.b bVar, g gVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074hA", "0");
        HttpCall.get().method("post").url(j.g()).header(com.xunmeng.pinduoduo.aj.c.b()).params(JSONFormatUtils.toJson(bVar)).callback(gVar).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.pay_core.unipayment.c.a
    public void a(final a.InterfaceC0770a interfaceC0770a) {
        View view = this.c.getView();
        if (this.c.isAdded() && view != null) {
            final IPaymentService.a aVar = this.b.i;
            final LoadingViewHolder loadingViewHolder = new LoadingViewHolder();
            loadingViewHolder.showLoading(view);
            e(this.d, new g<PayChannelsResult>() { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.a.b.1
                @Override // com.xunmeng.pinduoduo.pay_core.g
                public void c(int i, HttpError httpError) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074i2\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), String.valueOf(httpError));
                    loadingViewHolder.hideLoading();
                    if (aVar != null) {
                        PayResult payResult = new PayResult();
                        payResult.setPayResult(2);
                        payResult.period = 8;
                        payResult.code = i;
                        payResult.httpError = httpError;
                        if (httpError != null) {
                            payResult.errorInfo = new ErrorInfo();
                            payResult.errorInfo.setCode(httpError.getError_code());
                            payResult.errorInfo.setMsg(httpError.getError_msg());
                        }
                        aVar.b(payResult);
                    }
                }

                @Override // com.xunmeng.pinduoduo.pay_core.g
                public void d(Exception exc) {
                    Logger.e("Pay.QueryChannelsDataSource", exc);
                    loadingViewHolder.hideLoading();
                    if (aVar != null) {
                        PayResult payResult = new PayResult();
                        payResult.setPayResult(2);
                        payResult.period = 8;
                        aVar.b(payResult);
                    }
                }

                @Override // com.xunmeng.pinduoduo.pay_core.g
                /* renamed from: h */
                public void e(int i, PayChannelsResult payChannelsResult) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074hv", "0");
                    if (payChannelsResult == null) {
                        c(0, null);
                        return;
                    }
                    loadingViewHolder.hideLoading();
                    List<d> c = e.c(com.xunmeng.pinduoduo.pay_core.channel.a.a(payChannelsResult), null, b.this.b);
                    if (TextUtils.isEmpty(b.this.b.y()) && payChannelsResult.result != null && !TextUtils.isEmpty(payChannelsResult.result.payTicket)) {
                        b.this.b.o(payChannelsResult.result.payTicket);
                    }
                    interfaceC0770a.a(c);
                }
            });
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074hz", "0");
    }

    public b(BaseFragment baseFragment, com.xunmeng.pinduoduo.pay_core.channel.b bVar, c cVar) {
        this.c = baseFragment;
        this.d = bVar;
        this.b = cVar;
    }
}
