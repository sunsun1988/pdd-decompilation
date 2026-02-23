package com.xunmeng.pinduoduo.order.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.order.OrderFragment;
import com.xunmeng.pinduoduo.order.entity.OrderItem;
import com.xunmeng.pinduoduo.order.entity.l;
import com.xunmeng.pinduoduo.order.utils.ab;
import com.xunmeng.pinduoduo.order.utils.ae;
import com.xunmeng.pinduoduo.order.utils.w;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayMethodInfo;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends IPaymentService.b {
    public BaseFragment e;
    private final String i = "OrderPayInfoCallback";
    private OrderItem j;
    private com.xunmeng.pinduoduo.pay_core.common.b k;

    private boolean l(int i) {
        l lVar;
        OrderItem orderItem = this.j;
        if (orderItem != null && orderItem.x != null && !this.j.x.isEmpty() && (lVar = (l) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j.x, 0)) != null) {
            int i2 = lVar.i;
            List<Integer> m = m(this.j.M);
            if (i2 == 24 && m != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(m);
                while (V.hasNext()) {
                    Integer num = (Integer) V.next();
                    if (num != null && PayMethod.isAlternativeType(i, p.b(num))) {
                        n();
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
        return true;
    }

    private List<Integer> m(PayMethodInfo payMethodInfo) {
        ArrayList arrayList = new ArrayList();
        if (payMethodInfo != null && payMethodInfo.payChannelList != null && com.xunmeng.pinduoduo.aop_defensor.l.u(payMethodInfo.payChannelList) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(payMethodInfo.payChannelList);
            while (V.hasNext()) {
                PayChannel payChannel = (PayChannel) V.next();
                if (payChannel != null && !payChannel.signed) {
                    arrayList.add(Integer.valueOf(com.xunmeng.pinduoduo.pay_core.common.a.a(payChannel.appId)));
                }
            }
        }
        return arrayList;
    }

    private void n() {
        BaseFragment baseFragment = this.e;
        if (baseFragment != null && baseFragment.isAdded()) {
            h();
            AlertDialogHelper.build(this.e.getActivity()).confirm(ImString.get(R.string.app_order_payment_not_signed_confirm)).title(ImString.get(R.string.app_order_payment_not_signed_title)).content(ImString.get(R.string.app_order_payment_not_signed_content)).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.view.f.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            }).onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.view.f.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (f.this.e != null && f.this.e.getActivity() != null) {
                        RouterService.getInstance().go(f.this.e.getActivity(), com.xunmeng.pinduoduo.order.utils.a.S(), null);
                    }
                }
            }).show();
        }
    }

    private boolean o(PayResult payResult) {
        Context context;
        String str;
        int i = 0;
        if (payResult.period != 8) {
            return false;
        }
        Context context2 = null;
        if (payResult.errorAction == -8) {
            BaseFragment baseFragment = this.e;
            if (baseFragment != null) {
                context2 = baseFragment.getContext();
            }
            ab.a(context2, ImString.getString((int) R.string.app_order_none_pay_channel));
            return true;
        }
        BaseFragment baseFragment2 = this.e;
        if (baseFragment2 != null) {
            context = baseFragment2.getContext();
        } else {
            context = null;
        }
        OrderItem orderItem = this.j;
        if (orderItem != null) {
            str = orderItem.d;
        } else {
            str = com.pushsdk.a.d;
        }
        BaseFragment baseFragment3 = this.e;
        if (baseFragment3 instanceof OrderFragment) {
            i = ((OrderFragment) baseFragment3).K;
        }
        ae.a(context, str, i, null);
        return true;
    }

    private void p(int i, OrderItem orderItem, PayResult payResult) {
        Context context;
        boolean z;
        BaseFragment baseFragment = this.e;
        if (baseFragment != null && baseFragment.isAdded() && (context = this.e.getContext()) != null) {
            if (payResult.period == 4 && payResult.errorPayload != null && r(payResult.errorPayload)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074hm", "0");
                if (com.xunmeng.pinduoduo.order.utils.a.c()) {
                    z = w.c(i);
                } else if (i != 41003 && i != 45402) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    BaseFragment baseFragment2 = this.e;
                    if (baseFragment2 instanceof OrderFragment) {
                        ((OrderFragment) baseFragment2).P();
                    }
                    q(i, payResult);
                    return;
                } else if (f(context, payResult)) {
                    return;
                }
            }
            g(i, payResult);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074hl", "0");
    }

    private void q(final int i, final PayResult payResult) {
        final Context context;
        OrderItem orderItem = this.j;
        String str = com.pushsdk.a.d;
        if (orderItem != null && orderItem.d != null) {
            str = this.j.d;
        }
        int i2 = -1;
        BaseFragment baseFragment = this.e;
        if (baseFragment instanceof OrderFragment) {
            i2 = ((OrderFragment) baseFragment).R().f18724a;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("order_sn", str);
            jSONObject.put("page_from", i2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        BaseFragment baseFragment2 = this.e;
        if (baseFragment2 != null) {
            context = baseFragment2.getContext();
        } else {
            context = null;
        }
        if (context instanceof Activity) {
            j.w().b(com.xunmeng.pinduoduo.order.utils.a.aB()).c("sell_out_alert").d(jSONObject.toString()).l().r(new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.order.view.f.3
                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject2) {
                    if (jSONObject2.optInt("use_old") == 1) {
                        Log.i("OrderPayInfoCallback", jSONObject2.optInt("use_old") + com.pushsdk.a.d);
                        if (f.this.f(context, payResult)) {
                            return;
                        }
                        f.this.g(i, payResult);
                    }
                }
            }).A((Activity) context);
        }
    }

    private void s(ErrorPayload errorPayload) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "error_payload", errorPayload.toString());
        ITracker.error().e(30024).d(7).f(ImString.getString((int) R.string.app_order_track_error_pay_load)).g(hashMap).l();
    }

    private static void t(int i, int i2) {
        HashMap hashMap = new HashMap(16);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", "prepay");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.ERRPR_CODE, String.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "payment_type", String.valueOf(i2));
        ITracker.error().e(30024).d(30016).f("prepay error").g(hashMap).l();
    }

    private void u(String str) {
        BaseFragment baseFragment = this.e;
        if (baseFragment != null && baseFragment.isAdded()) {
            AlertDialogHelper.build(this.e.getContext()).title(str).content(ImString.getString((int) R.string.app_order_refresh_order_status)).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.view.f.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            }).confirm().show();
        }
    }

    private void v(String str) {
        BaseFragment baseFragment = this.e;
        if (baseFragment != null && baseFragment.isAdded()) {
            AlertDialogHelper.build(this.e.getContext()).title(str).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.view.f.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            }).confirm().show();
        }
    }

    private void w() {
        String str;
        Message0 message0 = new Message0(BotMessageConstants.ORDER_PAY_STATUS);
        message0.put("extra", new PayResult());
        OrderItem orderItem = this.j;
        if (orderItem != null) {
            str = orderItem.d;
        } else {
            str = com.pushsdk.a.d;
        }
        message0.put("orderSn", str);
        BaseFragment baseFragment = this.e;
        if (baseFragment != null) {
            baseFragment.onReceive(message0);
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
    public boolean a(com.xunmeng.pinduoduo.pay_core.common.b bVar) {
        this.k = bVar;
        return l(bVar.f18894a);
    }

    public boolean f(Context context, PayResult payResult) {
        com.xunmeng.pinduoduo.pay_core.error.a aVar = new com.xunmeng.pinduoduo.pay_core.error.a();
        aVar.c(Arrays.asList(ErrorPayload.STYLE_NOTHING, ErrorPayload.STYLE_TOAST, ErrorPayload.STYLE_ALERT));
        if (aVar.e(context, payResult.code, payResult.errorPayload)) {
            return true;
        }
        s(payResult.errorPayload);
        return false;
    }

    public void g(int i, PayResult payResult) {
        com.xunmeng.pinduoduo.common.a.a aVar = new com.xunmeng.pinduoduo.common.a.a(i);
        String c = aVar.c();
        Context context = null;
        if (i == 42006) {
            BaseFragment baseFragment = this.e;
            if (baseFragment != null) {
                context = baseFragment.getContext();
            }
            ab.a(context, c);
        } else if (aVar.d()) {
            if (i == 45008) {
                u(c);
            } else {
                v(c);
            }
            t(i, payResult.getPaymentType());
        } else if (i > 0) {
            if (!TextUtils.isEmpty(c)) {
                BaseFragment baseFragment2 = this.e;
                if (baseFragment2 != null) {
                    context = baseFragment2.getContext();
                }
                ab.a(context, c);
            }
            t(i, payResult.getPaymentType());
        }
    }

    public f(BaseFragment baseFragment, OrderItem orderItem) {
        this.e = baseFragment;
        this.j = orderItem;
    }

    private boolean r(ErrorPayload errorPayload) {
        ErrorPayload.ErrorView errorView = errorPayload.getErrorView();
        if (errorView != null) {
            if (errorView.getOnShow() != null || errorView.getOnConfirm() != null) {
                s(errorPayload);
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
    public void b(PayResult payResult) {
        String str;
        if (o(payResult)) {
            return;
        }
        OrderItem orderItem = this.j;
        if (orderItem != null) {
            str = orderItem.d;
        } else {
            str = com.pushsdk.a.d;
        }
        Message0 message0 = new Message0(BotMessageConstants.ORDER_PAY_STATUS);
        message0.put("extra", payResult);
        message0.put("orderSn", str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074h4\u0005\u0007%s", "0", String.valueOf(payResult));
        BaseFragment baseFragment = this.e;
        if (baseFragment != null) {
            baseFragment.onReceive(message0);
        }
        HttpError httpError = payResult.httpError;
        if (httpError != null) {
            Logger.logE("OrderPayInfoCallback", "httpError: " + httpError.toString(), "0");
            OrderItem orderItem2 = this.j;
            if (orderItem2 != null && orderItem2.x != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.j.x) > 0) {
                l lVar = (l) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j.x, 0);
                if (lVar != null) {
                    this.j.P = lVar.i;
                }
                if (httpError.getError_code() == 42001 || httpError.getError_code() == 42007 || httpError.getError_code() == 42006 || com.xunmeng.pinduoduo.common.a.a.e(httpError.getError_code())) {
                    h();
                }
                p(httpError.getError_code(), this.j, payResult);
            }
        } else if (com.xunmeng.pinduoduo.common.a.a.e(payResult.code)) {
            Logger.logE("OrderPayInfoCallback", "payResult.code: " + payResult.code, "0");
            h();
        } else if (payResult.code != 0) {
            Logger.logE("OrderPayInfoCallback", "payResult.code: !=0 " + payResult.code, "0");
            ab.a(this.e.getActivity(), ImString.getString((int) R.string.app_order_net_has_problem_check_net));
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.b
    public void h() {
        super.h();
        w();
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
    public void d(int i, com.xunmeng.pinduoduo.pay_core.common.b bVar) {
        super.d(i, bVar);
    }
}
