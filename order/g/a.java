package com.xunmeng.pinduoduo.order.g;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.order.OrderFragment;
import com.xunmeng.pinduoduo.order.entity.OrderItem;
import com.xunmeng.pinduoduo.order.entity.OrderViewModel;
import com.xunmeng.pinduoduo.order.utils.ab;
import com.xunmeng.pinduoduo.order.utils.ad;
import com.xunmeng.pinduoduo.order.utils.ae;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.pay_core.error.i;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.pinduoduo.order.d.c {
    private String F;
    private String[] G;
    private String H;
    protected BaseFragment t;
    public List<String> u;
    public boolean v;

    private String K(OrderItem orderItem, String str) {
        JSONObject jSONObject = null;
        try {
            if (orderItem.X == null) {
                jSONObject = k.a(JSONFormatUtils.toJson(orderItem));
            } else {
                jSONObject = orderItem.X;
                jSONObject.put("avatars", true);
            }
            if (TextUtils.isEmpty(str)) {
                str = com.pushsdk.a.d;
            }
            JSONObject a2 = k.a(str);
            Iterator<String> keys = a2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject.put(next, a2.opt(next));
            }
        } catch (JSONException e) {
            Logger.e("OrderListButtonPresenter", e);
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return jSONObject.toString();
    }

    public void w() {
        this.v = true;
    }

    private void I() {
        BaseFragment baseFragment = this.t;
        if (baseFragment instanceof PDDFragment) {
            ((PDDFragment) baseFragment).showLoading(com.pushsdk.a.d, true, LoadingType.TRANSPARENT.name);
        }
    }

    public void A(com.xunmeng.pinduoduo.order.entity.k kVar, Object obj) {
        Message0 message0 = new Message0("message_constant_order_update");
        message0.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, kVar);
        message0.put("payload", obj);
        MessageCenter.getInstance().send(message0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void B(String str) {
        Message0 message0 = new Message0("message_constant_order_remove");
        message0.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, str);
        MessageCenter.getInstance().send(message0);
    }

    public void C() {
        BaseFragment baseFragment = this.t;
        if (baseFragment instanceof PDDFragment) {
            ((PDDFragment) baseFragment).hideLoading();
        }
    }

    public StringBuilder D(StringBuilder sb, JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                sb.append("&");
                String next = keys.next();
                sb.append(next);
                sb.append("=");
                sb.append(com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, next));
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074gB", "0");
        }
        return sb;
    }

    public void E(OrderItem orderItem, JSONObject jSONObject) {
        ForwardProps url2ForwardProps;
        String at = com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, BaseFragment.EXTRA_KEY_PUSH_URL);
        if (!TextUtils.isEmpty(at) && (url2ForwardProps = RouterService.getInstance().url2ForwardProps(at)) != null) {
            q(jSONObject);
            com.xunmeng.pinduoduo.router.e.a(this.t.getContext(), J(orderItem, url2ForwardProps), null);
            i(orderItem.d);
        }
        try {
            EventTrackSafetyUtils.with(this.t.getContext()).pageElSn(h.c(k.a(jSONObject.optString("metricInfo")).optString("page_el_sn"))).click().track();
        } catch (JSONException unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074hc", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void a(OrderItem orderItem) {
        BaseFragment baseFragment = this.t;
        if (baseFragment instanceof OrderFragment) {
            ((OrderFragment) baseFragment).N(orderItem);
        }
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void b(final OrderItem orderItem, final String str) {
        BaseFragment baseFragment;
        if (orderItem != null && !TextUtils.isEmpty(orderItem.d) && (baseFragment = this.t) != null && baseFragment.isAdded()) {
            HttpCall.get().method("post").tag(this.t.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.G(orderItem.d, true)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.order.g.a.11
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, String str2) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_lang_cancel_success));
                        a.this.i(orderItem.d);
                        if (!l.R(com.pushsdk.a.d, str)) {
                            RouterService.getInstance().go(a.this.t.getContext(), str, null);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onErrorWithOriginResponse(int i, HttpError httpError, String str2) {
                    ErrorPayload errorPayload;
                    int i2;
                    if (a.this.t != null && a.this.t.isAdded()) {
                        Logger.logI("OrderListButtonPresenter", "cancelOrder originResp: " + str2, "0");
                        i iVar = (i) JSONFormatUtils.fromJson(str2, i.class);
                        if (iVar != null) {
                            errorPayload = iVar.f18909a;
                        } else {
                            errorPayload = null;
                        }
                        com.xunmeng.pinduoduo.pay_core.error.a aVar = new com.xunmeng.pinduoduo.pay_core.error.a();
                        aVar.c(Arrays.asList(ErrorPayload.STYLE_NOTHING, ErrorPayload.STYLE_TOAST, ErrorPayload.STYLE_ALERT));
                        if (a.this.t.getContext() != null) {
                            Context context = a.this.t.getContext();
                            if (httpError != null) {
                                i2 = httpError.getError_code();
                            } else {
                                i2 = -1;
                            }
                            if (!aVar.e(context, i2, errorPayload)) {
                                onResponseError(i, httpError);
                                return;
                            }
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074gs", "0");
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_cancel_order_fail));
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (a.this.t != null && a.this.t.isAdded() && httpError != null) {
                        String error_msg = httpError.getError_msg();
                        if (!TextUtils.isEmpty(error_msg)) {
                            ab.a(a.this.t.getContext(), error_msg);
                        }
                    }
                }
            }).build().execute();
        }
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void c(final OrderItem orderItem) {
        String str;
        JSONObject jSONObject = new JSONObject();
        String str2 = com.pushsdk.a.d;
        if (orderItem != null) {
            try {
                str = orderItem.d;
            } catch (JSONException e) {
                Logger.e("OrderListButtonPresenter", e);
            }
        } else {
            str = com.pushsdk.a.d;
        }
        jSONObject.put("order_sn", str);
        if (orderItem != null) {
            str2 = orderItem.k;
        }
        jSONObject.put("group_order_id", str2);
        jSONObject.put("close_group_type", 5);
        HttpCall.get().method("POST").tag(this.t.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.T()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.order.g.a.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_msg_close_group));
                    a.this.i(orderItem.d);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_no_network));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String str3;
                if (a.this.t != null && a.this.t.isAdded()) {
                    if (httpError != null) {
                        str3 = new com.xunmeng.pinduoduo.common.a.a(httpError.getError_code()).c();
                    } else {
                        str3 = null;
                    }
                    if (httpError != null && httpError.getError_code() == 42502) {
                        str3 = ImString.get(R.string.app_order_cancel_failed);
                        a.this.i(orderItem.d);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        ab.a(a.this.t.getContext(), str3);
                    } else {
                        onFailure(null);
                    }
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void d(final OrderItem orderItem) {
        if (!TextUtils.isEmpty(orderItem.d) && this.t.isAdded()) {
            HttpCall.get().method("post").tag(this.t.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.O(orderItem.d)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.order.g.a.16
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, String str) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        JSONObject jSONObject = null;
                        try {
                            jSONObject = k.a(str);
                        } catch (JSONException e) {
                            Logger.e("OrderListButtonPresenter", e);
                        }
                        if (a.this.x(jSONObject, "extend_result", this)) {
                            ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_lang_extend_reception_success));
                            a.this.i(orderItem.d);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                    ErrorPayload errorPayload;
                    int i2;
                    if (a.this.t != null && a.this.t.isAdded()) {
                        Logger.logI("OrderListButtonPresenter", "extendReception originResp: " + str, "0");
                        i iVar = (i) JSONFormatUtils.fromJson(str, i.class);
                        if (iVar != null) {
                            errorPayload = iVar.f18909a;
                        } else {
                            errorPayload = null;
                        }
                        com.xunmeng.pinduoduo.pay_core.error.a aVar = new com.xunmeng.pinduoduo.pay_core.error.a();
                        aVar.c(Arrays.asList(ErrorPayload.STYLE_NOTHING, ErrorPayload.STYLE_TOAST, ErrorPayload.STYLE_ALERT));
                        if (a.this.t.getContext() != null) {
                            Context context = a.this.t.getContext();
                            if (httpError != null) {
                                i2 = httpError.getError_code();
                            } else {
                                i2 = -1;
                            }
                            if (!aVar.e(context, i2, errorPayload)) {
                                onResponseError(i, httpError);
                                return;
                            }
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074gV", "0");
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_operation_fail));
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                            ab.a(a.this.t.getContext(), httpError.getError_msg());
                        } else {
                            ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_operation_fail));
                        }
                    }
                }
            }).build().execute();
        }
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void f(final OrderItem orderItem) {
        JSONObject jSONObject = new JSONObject();
        if (orderItem == null) {
            return;
        }
        try {
            jSONObject.put("parent_order_sn", orderItem.d);
            jSONObject.put("anonymous", orderItem.T);
        } catch (JSONException e) {
            Logger.e("OrderListButtonPresenter", e);
        }
        HttpCall.get().method("POST").tag(this.t.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.M()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.order.g.a.12
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                if (a.this.t != null && a.this.t.isAdded() && a.this.x(jSONObject2, "result", this)) {
                    ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_toast_delete_order_success));
                    a.this.B(orderItem.d);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public JSONObject parseResponseStringWrapper(String str) throws Throwable {
                Logger.logI("OrderListButtonPresenter", "deleteOrderCombine： " + str, "0");
                return (JSONObject) super.parseResponseStringWrapper(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                ErrorPayload errorPayload;
                int i2;
                if (a.this.t != null && a.this.t.isAdded()) {
                    Logger.logI("OrderListButtonPresenter", "deleteOrderCombine originResp: " + str, "0");
                    i iVar = (i) JSONFormatUtils.fromJson(str, i.class);
                    if (iVar != null) {
                        errorPayload = iVar.f18909a;
                    } else {
                        errorPayload = null;
                    }
                    com.xunmeng.pinduoduo.pay_core.error.a aVar = new com.xunmeng.pinduoduo.pay_core.error.a();
                    aVar.c(Arrays.asList(ErrorPayload.STYLE_NOTHING, ErrorPayload.STYLE_TOAST, ErrorPayload.STYLE_ALERT));
                    if (a.this.t.getContext() != null) {
                        Context context = a.this.t.getContext();
                        if (httpError != null) {
                            i2 = httpError.getError_code();
                        } else {
                            i2 = -1;
                        }
                        if (!aVar.e(context, i2, errorPayload)) {
                            onResponseError(i, httpError);
                            return;
                        }
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074gr", "0");
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_delete_order_fail));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (a.this.t != null && a.this.t.isAdded() && httpError != null) {
                    String error_msg = httpError.getError_msg();
                    if (TextUtils.isEmpty(error_msg)) {
                        error_msg = ImString.get(R.string.app_order_delete_order_fail);
                    }
                    ab.a(a.this.t.getContext(), error_msg);
                    Logger.logI("OrderListButtonPresenter", "orderCombine delete errorMsg: " + httpError, "0");
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void h(JSONObject jSONObject) {
        BaseFragment baseFragment = this.t;
        if (baseFragment != null && baseFragment.isAdded()) {
            String at = com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, "order_sn");
            if (jSONObject.optInt("order_deleted") == 1) {
                B(at);
            } else {
                i(at);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void i(final String str) {
        String q;
        String str2;
        if (this.t != null && !TextUtils.isEmpty(str)) {
            OrderViewModel orderViewModel = new OrderViewModel();
            FragmentActivity activity = this.t.getActivity();
            if (activity != null) {
                orderViewModel = (OrderViewModel) ViewModelProviders.of(activity).get(OrderViewModel.class);
            }
            if (orderViewModel.c()) {
                q = com.xunmeng.pinduoduo.order.utils.a.r();
            } else {
                q = com.xunmeng.pinduoduo.order.utils.a.q();
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (orderViewModel.c()) {
                    str2 = "refresh";
                } else {
                    str2 = "search";
                }
                jSONObject.put("type", str2);
                jSONObject.put("key_word", str);
                jSONObject.put("pay_extend_map", ad.a());
            } catch (JSONException e) {
                Logger.e("OrderListButtonPresenter", e);
            }
            HttpCall.get().tag(this.t.requestTag()).url(q).method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<com.xunmeng.pinduoduo.order.entity.k>() { // from class: com.xunmeng.pinduoduo.order.g.a.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, com.xunmeng.pinduoduo.order.entity.k kVar) {
                    if (kVar != null && kVar.b != null && l.u(kVar.b) != 0 && a.this.t.isAdded()) {
                        a.this.z(kVar);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public com.xunmeng.pinduoduo.order.entity.k parseResponseStringWrapper(String str3) throws Throwable {
                    String str4;
                    if (a.this.t instanceof OrderFragment) {
                        str4 = com.xunmeng.pinduoduo.order.utils.a.ag(((OrderFragment) a.this.t).K);
                    } else {
                        str4 = com.pushsdk.a.d;
                    }
                    Logger.logI("OrderListButtonPresenter", "updateOrderSeparate orderSn:" + str + ", orderType:" + str4 + ", response:" + str3, "0");
                    return (com.xunmeng.pinduoduo.order.entity.k) super.parseResponseStringWrapper(str3);
                }
            }).build().execute();
        }
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void j(final OrderItem orderItem) {
        String str;
        JSONObject jSONObject = null;
        if (orderItem.J != null && orderItem.J.f18730a != null && orderItem.J.f18730a.extra != null) {
            try {
                jSONObject = k.a(orderItem.J.f18730a.extra.toString());
                jSONObject.put("orderSn", orderItem.d);
                jSONObject.put(Consts.PAGE_SOURCE, "APP");
                if (l.R("exchange_resend_express_info", orderItem.J.f18730a.type)) {
                    jSONObject.put("shipping_id", com.xunmeng.pinduoduo.basekit.commonutil.b.a(orderItem.J.f18730a.ershippingId));
                    jSONObject.put("tracking_number", orderItem.J.f18730a.erTrackingNumber);
                    jSONObject.put("scene_type", 10);
                }
            } catch (JSONException e) {
                Logger.e("OrderListButtonPresenter", e);
            }
        }
        HttpCall.Builder header = HttpCall.get().method("POST").tag(this.t.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.B()).header(com.xunmeng.pinduoduo.aj.c.b());
        if (jSONObject != null) {
            str = jSONObject.toString();
        } else {
            str = "{\"orderSn\":\"" + orderItem.d + "\",\"source\": \"APP\"}";
        }
        header.params(str).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.order.g.a.17
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public JSONObject parseResponseStringWrapper(String str2) throws Throwable {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074gO\u0005\u0007%s\u0005\u0007%s", "0", orderItem.d, str2);
                return (JSONObject) super.parseResponseStringWrapper(str2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                JSONObject optJSONObject;
                if (a.this.t != null && a.this.t.isAdded() && jSONObject2.optBoolean("success") && (optJSONObject = jSONObject2.optJSONObject("result")) != null) {
                    String at = com.xunmeng.pinduoduo.order.utils.a.at(optJSONObject, "info");
                    if (orderItem.J != null && orderItem.J.f18730a != null) {
                        if (!TextUtils.isEmpty(at)) {
                            orderItem.J.f18730a.message = at;
                        }
                        orderItem.J.f18730a.action = optJSONObject.optInt("required_actions");
                    }
                    com.xunmeng.pinduoduo.order.entity.k kVar = new com.xunmeng.pinduoduo.order.entity.k();
                    kVar.b = new ArrayList(1);
                    kVar.b.add(orderItem);
                    a.this.A(kVar, (byte) 2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                super.onEndCall();
                if (orderItem.J != null && orderItem.J.f18730a != null) {
                    orderItem.J.f18730a.endRequest = true;
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onPreCall() {
                super.onPreCall();
                if (orderItem.J != null && orderItem.J.f18730a != null) {
                    orderItem.J.f18730a.endRequest = false;
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void k(OrderItem.l lVar, final com.xunmeng.pinduoduo.arch.foundation.a.a<OrderItem.l> aVar) {
        if (lVar.c != null && !TextUtils.isEmpty(lVar.c.f18742a)) {
            HttpCall.Builder tag = HttpCall.get().method("POST").tag(this.t.requestTag());
            tag.url(com.xunmeng.pinduoduo.t.a.a() + com.xunmeng.pinduoduo.order.utils.a.as(lVar.c.f18742a)).header(com.xunmeng.pinduoduo.aj.c.b()).params(lVar.c.b).callback(new CMTCallback<OrderItem.l>() { // from class: com.xunmeng.pinduoduo.order.g.a.18
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public OrderItem.l parseResponseStringWrapper(String str) throws Throwable {
                    Logger.logI("OrderListButtonPresenter", "requestCommonAction: " + str, "0");
                    return (OrderItem.l) super.parseResponseStringWrapper(str);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, OrderItem.l lVar2) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        if (lVar2 != null && a.this.u.contains(String.valueOf(lVar2.f18737a))) {
                            aVar.a(lVar2);
                        } else {
                            onFailure(null);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_no_network));
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                            ab.a(a.this.t.getContext(), httpError.getError_msg());
                        } else {
                            onFailure(null);
                        }
                    }
                }
            }).build().execute();
        }
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void n(final OrderItem orderItem, final com.xunmeng.pinduoduo.arch.foundation.a.a<JSONObject> aVar) {
        JSONObject jSONObject = new JSONObject();
        if (orderItem.Y() && orderItem.b != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator V = l.V(orderItem.b);
            while (V.hasNext()) {
                OrderItem.k kVar = (OrderItem.k) V.next();
                if (kVar != null && !TextUtils.isEmpty(kVar.f18736a)) {
                    jSONArray.put(kVar.f18736a);
                }
            }
            try {
                jSONObject.putOpt("order_sn_list", jSONArray);
                jSONObject.putOpt("parent_order_sn", orderItem.d);
            } catch (JSONException e) {
                Logger.i("OrderListButtonPresenter", e);
            }
        } else {
            try {
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put(orderItem.d);
                jSONObject.putOpt("order_sn_list", jSONArray2);
            } catch (JSONException e2) {
                Logger.i("OrderListButtonPresenter", e2);
            }
        }
        I();
        HttpCall.get().method("POST").tag(this.t.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.F()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.order.g.a.5
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public JSONObject parseResponseStringWrapper(String str) throws Throwable {
                Logger.logI("OrderListButtonPresenter", "confirmReceiptCombine: " + str, "0");
                return (JSONObject) super.parseResponseStringWrapper(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                if (!a.this.t.isAdded()) {
                    return;
                }
                if (jSONObject2 == null) {
                    onFailure(null);
                    return;
                }
                a.this.i(orderItem.d);
                if (jSONObject2.optInt("type") == 2) {
                    String at = com.xunmeng.pinduoduo.order.utils.a.at(jSONObject2, "msg");
                    if (!TextUtils.isEmpty(at)) {
                        JSONObject optJSONObject = jSONObject2.optJSONObject("jump_map");
                        if (optJSONObject != null) {
                            long optLong = optJSONObject.optLong("hold");
                            final String at2 = com.xunmeng.pinduoduo.order.utils.a.at(optJSONObject, BaseFragment.EXTRA_KEY_PUSH_URL);
                            com.xunmeng.pinduoduo.api.order.c.a.b(a.this.t.getActivity(), at, new Runnable() { // from class: com.xunmeng.pinduoduo.order.g.a.5.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (a.this.t != null && a.this.t.isAdded()) {
                                        RouterService.getInstance().go(a.this.t.getActivity(), at2, null);
                                    }
                                }
                            }, optLong);
                        } else {
                            ab.a(a.this.t.getContext(), at);
                        }
                    }
                }
                com.xunmeng.pinduoduo.arch.foundation.a.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(jSONObject2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_no_network));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String str;
                if (a.this.t != null && a.this.t.isAdded()) {
                    if (httpError != null) {
                        str = new com.xunmeng.pinduoduo.common.a.a(httpError.getError_code()).c();
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        ab.a(a.this.t.getContext(), str);
                    } else {
                        onFailure(null);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                super.onEndCall();
                a.this.C();
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void o(OrderItem orderItem, final com.xunmeng.pinduoduo.arch.foundation.a.a<JSONObject> aVar) {
        JSONObject jSONObject = new JSONObject();
        if (orderItem.Y() && orderItem.b != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator V = l.V(orderItem.b);
            while (V.hasNext()) {
                OrderItem.k kVar = (OrderItem.k) V.next();
                if (kVar != null && !TextUtils.isEmpty(kVar.f18736a)) {
                    jSONArray.put(kVar.f18736a);
                }
            }
            try {
                jSONObject.putOpt("order_sn_list", jSONArray);
                jSONObject.putOpt("parent_order_sn", orderItem.d);
            } catch (JSONException e) {
                Logger.i("OrderListButtonPresenter", e);
            }
        } else {
            try {
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put(orderItem.d);
                jSONObject.putOpt("order_sn_list", jSONArray2);
            } catch (JSONException e2) {
                Logger.i("OrderListButtonPresenter", e2);
            }
        }
        I();
        HttpCall.get().method("POST").tag(this.t.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.E()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.order.g.a.6
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public JSONObject parseResponseStringWrapper(String str) throws Throwable {
                Logger.logI("OrderListButtonPresenter", "confirmReceiptTextCombine: " + str, "0");
                return (JSONObject) super.parseResponseStringWrapper(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                if (!a.this.t.isAdded()) {
                    return;
                }
                if (jSONObject2 == null) {
                    onFailure(null);
                } else {
                    aVar.a(jSONObject2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_no_network));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String str;
                if (a.this.t != null && a.this.t.isAdded()) {
                    if (httpError != null) {
                        str = new com.xunmeng.pinduoduo.common.a.a(httpError.getError_code()).c();
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        ab.a(a.this.t.getContext(), str);
                    } else {
                        onFailure(null);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                super.onEndCall();
                a.this.C();
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void p(OrderItem.l lVar, final Map<String, String> map) {
        final OrderItem.q qVar = lVar.c;
        if (qVar != null && !TextUtils.isEmpty(qVar.c)) {
            I();
            HttpCall.get().method("POST").tag(this.t.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.J()).params(qVar.b).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.order.g.a.7
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        String at = com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, "take_success_msg");
                        String at2 = com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, Consts.ERROR_MSG);
                        JSONObject optJSONObject = jSONObject.optJSONObject("url_param_map");
                        String str = qVar.c;
                        if (!TextUtils.isEmpty(str)) {
                            final StringBuilder D = a.this.D(new StringBuilder(str), optJSONObject);
                            String z = com.xunmeng.pinduoduo.order.utils.a.z();
                            if (TextUtils.isEmpty(z)) {
                                z = "1500";
                            }
                            long f = com.xunmeng.pinduoduo.basekit.commonutil.b.f(z, 1500L);
                            if (!TextUtils.isEmpty(at)) {
                                com.xunmeng.pinduoduo.api.order.c.a.b((FragmentActivity) a.this.t.getContext(), at, new Runnable() { // from class: com.xunmeng.pinduoduo.order.g.a.7.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (a.this.t != null && a.this.t.isAdded()) {
                                            RouterService.getInstance().go(a.this.t.getContext(), D.toString(), map);
                                        }
                                    }
                                }, f);
                            } else if (!TextUtils.isEmpty(at2)) {
                                com.xunmeng.pinduoduo.api.order.c.a.b((FragmentActivity) a.this.t.getContext(), at2, new Runnable() { // from class: com.xunmeng.pinduoduo.order.g.a.7.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (a.this.t != null && a.this.t.isAdded()) {
                                            RouterService.getInstance().go(a.this.t.getContext(), D.toString(), map);
                                        }
                                    }
                                }, f);
                            }
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_no_network));
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        Logger.logI("OrderListButtonPresenter", "Repurchase Receive Coupon Error, httpError is:" + httpError, "0");
                        if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                            ab.a(a.this.t.getContext(), httpError.getError_msg());
                        } else {
                            onFailure(null);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onEndCall() {
                    super.onEndCall();
                    a.this.C();
                }
            }).build().execute();
        }
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void q(JSONObject jSONObject) {
        if (jSONObject.optInt("popupButtonType") == 3) {
            String optString = jSONObject.optString("extraUrl");
            JSONObject optJSONObject = jSONObject.optJSONObject("params");
            String ac = com.xunmeng.pinduoduo.order.utils.a.ac(optString);
            if (!TextUtils.isEmpty(optString) && optJSONObject != null) {
                HttpCall.get().method("POST").tag(this.t.getTag()).url(ac).header(com.xunmeng.pinduoduo.aj.c.b()).params(optJSONObject.toString()).callback(new CMTCallback<Boolean>() { // from class: com.xunmeng.pinduoduo.order.g.a.8
                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                    /* renamed from: b */
                    public void onResponseSuccess(int i, Boolean bool) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074gw", "0");
                    }
                }).build().execute();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void r(final OrderItem orderItem, final JSONObject jSONObject) {
        if (jSONObject.optInt("popupButtonType") == 2) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("order_sn", orderItem.d);
            } catch (JSONException e) {
                Logger.e("OrderListButtonPresenter", e);
            }
            HttpCall.get().url(com.xunmeng.pinduoduo.order.utils.a.aa()).tag(this.t.requestTag()).method("POST").params(jSONObject2.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.order.g.a.9
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public JSONObject parseResponseStringWrapper(String str) throws Throwable {
                    Logger.logI("OrderListButtonPresenter", "queryPriceMatching orderSn:" + orderItem.d + ", responseStr:" + str, "0");
                    return (JSONObject) super.parseResponseStringWrapper(str);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: e */
                public void onResponseSuccess(int i, JSONObject jSONObject3) {
                    if (jSONObject3 != null && jSONObject3.optBoolean("success")) {
                        a.this.E(orderItem, jSONObject);
                    } else {
                        ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_im_err_no_network));
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    Logger.e("OrderListButtonPresenter", "query price matching: ", exc);
                    ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_im_err_no_network));
                }
            }).build().execute();
            return;
        }
        E(orderItem, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void s(OrderItem.l lVar, final OrderItem orderItem, final com.xunmeng.pinduoduo.order.d.a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("order_sn", orderItem.d);
        } catch (JSONException e) {
            Logger.e("OrderListButtonPresenter", e);
        }
        HttpCall.get().method("POST").tag(this.t.getTag()).url(com.xunmeng.pinduoduo.order.utils.a.ab()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.order.g.a.10
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                String str = com.pushsdk.a.d;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074gv", "0");
                if (jSONObject2 != null && jSONObject2.opt("pop_up") != null) {
                    str = jSONObject2.opt("pop_up").toString();
                }
                if (TextUtils.isEmpty(str)) {
                    aVar.a();
                } else if (jSONObject2 != null && a.this.t != null && a.this.t.getActivity() != null) {
                    j.w().b(com.xunmeng.pinduoduo.order.utils.a.aD()).c("cancel_grouping_order_popup_view").d(str).j().s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.order.g.a.10.2
                        @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                        public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar2, int i2, String str2) {
                            super.b(aVar2, i2, str2);
                            HashMap hashMap = new HashMap();
                            l.I(hashMap, "errorCode", String.valueOf(i2));
                            l.I(hashMap, "errorMsg", str2);
                            l.I(hashMap, "orderSn", orderItem.d);
                            ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30024")).d(40001).f("OrderListButtonPresenter#queryCancelGroupingOrderPopup:cancel_grouping_order_popup_view").g(hashMap).l();
                        }
                    }).r(new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.order.g.a.10.1
                        @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                        public void a(JSONObject jSONObject3) {
                            if (jSONObject3 != null && jSONObject3.optInt("type") == 11) {
                                aVar.a();
                            }
                        }
                    }).A(a.this.t.getActivity());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    aVar.a();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    aVar.a();
                }
            }
        }).build().execute();
    }

    public void y(String str, final com.xunmeng.pinduoduo.api.order.b.a aVar, final com.xunmeng.pinduoduo.arch.foundation.a.a<com.xunmeng.pinduoduo.api.order.a.c> aVar2) {
        BaseFragment baseFragment;
        if (!TextUtils.isEmpty(aVar.f6445a) && (baseFragment = this.t) != null && baseFragment.isAdded()) {
            HttpCall.get().method("POST").tag(this.t.requestTag()).url(str).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<com.xunmeng.pinduoduo.api.order.a.b>() { // from class: com.xunmeng.pinduoduo.order.g.a.15
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public com.xunmeng.pinduoduo.api.order.a.b parseResponseStringWrapper(String str2) throws Throwable {
                    Logger.logI("OrderListButtonPresenter", "confirmShipmentOrder: " + str2, "0");
                    return (com.xunmeng.pinduoduo.api.order.a.b) super.parseResponseStringWrapper(str2);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: e */
                public void onResponseSuccess(int i, final com.xunmeng.pinduoduo.api.order.a.b bVar) {
                    if (a.this.t != null && a.this.t.isAdded() && bVar != null) {
                        if (bVar.f != null) {
                            com.xunmeng.pinduoduo.api.order.a.c cVar = new com.xunmeng.pinduoduo.api.order.a.c();
                            cVar.f6444a = bVar.f;
                            aVar2.a(cVar);
                            if (!a.this.v) {
                                a.this.i(aVar.f6445a);
                                return;
                            }
                            return;
                        } else if (bVar.c == 2) {
                            com.xunmeng.pinduoduo.api.order.a.c cVar2 = new com.xunmeng.pinduoduo.api.order.a.c();
                            cVar2.b = true;
                            aVar2.a(cVar2);
                            String str2 = bVar.d;
                            Context context = a.this.t.getContext();
                            if (TextUtils.isEmpty(str2)) {
                                str2 = ImString.get(R.string.app_order_confirm_shipment_success);
                            }
                            ab.a(context, str2);
                            if (!a.this.v) {
                                a.this.i(aVar.f6445a);
                                return;
                            }
                            return;
                        } else {
                            String str3 = bVar.f6441a;
                            FragmentActivity activity = a.this.t.getActivity();
                            if (TextUtils.isEmpty(str3)) {
                                str3 = ImString.get(R.string.app_order_receive_tip);
                            }
                            com.xunmeng.pinduoduo.api.order.c.a.b(activity, str3, new Runnable() { // from class: com.xunmeng.pinduoduo.order.g.a.15.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    boolean z;
                                    if (a.this.t != null && a.this.t.isAdded()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    Logger.logI("OrderListButtonPresenter", "fragment Invalid:" + z, "0");
                                    if (z) {
                                        return;
                                    }
                                    try {
                                        if (!a.this.v) {
                                            a.this.i(aVar.f6445a);
                                        }
                                        String str4 = bVar.e;
                                        if (!TextUtils.isEmpty(str4)) {
                                            RouterService.getInstance().go(a.this.t.getActivity(), str4, null);
                                        } else {
                                            ae.b(a.this.t.getContext(), aVar);
                                        }
                                    } catch (Exception e) {
                                        Logger.e("OrderListButtonPresenter", e);
                                    }
                                }
                            }, 1500L);
                            aVar2.a(new com.xunmeng.pinduoduo.api.order.a.c());
                            return;
                        }
                    }
                    aVar2.a(new com.xunmeng.pinduoduo.api.order.a.c());
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_net_has_problem_check_net));
                        aVar2.a(new com.xunmeng.pinduoduo.api.order.a.c());
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (a.this.t != null && a.this.t.isAdded()) {
                        if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                            ab.a(a.this.t.getContext(), httpError.getError_msg());
                        } else {
                            ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_net_has_problem_check_net));
                        }
                        aVar2.a(new com.xunmeng.pinduoduo.api.order.a.c());
                    }
                }
            }).build().execute();
        }
    }

    public void z(com.xunmeng.pinduoduo.order.entity.k kVar) {
        Message0 message0 = new Message0("message_constant_order_update");
        message0.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, kVar);
        MessageCenter.getInstance().send(message0);
    }

    public a(BaseFragment baseFragment) {
        String configuration = Configuration.getInstance().getConfiguration("order.order_button_21_type", "1,6,11,17");
        this.F = configuration;
        String[] k = l.k(configuration != null ? configuration : "1,6,11,17", ",");
        this.G = k;
        this.u = Arrays.asList(k);
        this.v = false;
        this.H = com.xunmeng.pinduoduo.order.utils.a.x();
        this.t = baseFragment;
    }

    private ForwardProps J(OrderItem orderItem, ForwardProps forwardProps) {
        String url = forwardProps.getUrl();
        if (l.R("web", forwardProps.getType()) && !TextUtils.isEmpty(url) && url != null && !url.contains("://")) {
            int indexOf = url.indexOf("?");
            int i = 1;
            i = (!url.startsWith("/") || l.m(url) <= 1) ? 0 : 0;
            if (indexOf == -1) {
                indexOf = l.m(url);
            }
            if (this.H.contains(com.xunmeng.pinduoduo.aop_defensor.i.b(url, i, indexOf))) {
                forwardProps.setProps(K(orderItem, forwardProps.getProps()));
            }
        }
        return forwardProps;
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void e(final OrderItem orderItem) {
        HttpCall.get().method("post").tag(this.t.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.L(orderItem.d, orderItem.T)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.order.g.a.13
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, String str) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    JSONObject jSONObject = null;
                    try {
                        jSONObject = k.a(str);
                    } catch (JSONException e) {
                        Logger.e("OrderListButtonPresenter", e);
                    }
                    if (a.this.x(jSONObject, "result", this)) {
                        ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_toast_delete_order_success));
                        a.this.B(orderItem.d);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public String parseResponseStringWrapper(String str) throws Throwable {
                Logger.logI("OrderListButtonPresenter", "deleteOrder： " + str, "0");
                return (String) super.parseResponseStringWrapper(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                ErrorPayload errorPayload;
                int i2;
                if (a.this.t != null && a.this.t.isAdded()) {
                    Logger.logI("OrderListButtonPresenter", "deleteOrder originResp: " + str, "0");
                    i iVar = (i) JSONFormatUtils.fromJson(str, i.class);
                    if (iVar != null) {
                        errorPayload = iVar.f18909a;
                    } else {
                        errorPayload = null;
                    }
                    com.xunmeng.pinduoduo.pay_core.error.a aVar = new com.xunmeng.pinduoduo.pay_core.error.a();
                    aVar.c(Arrays.asList(ErrorPayload.STYLE_NOTHING, ErrorPayload.STYLE_TOAST, ErrorPayload.STYLE_ALERT));
                    if (a.this.t.getContext() != null) {
                        Context context = a.this.t.getContext();
                        if (httpError != null) {
                            i2 = httpError.getError_code();
                        } else {
                            i2 = -1;
                        }
                        if (!aVar.e(context, i2, errorPayload)) {
                            onResponseError(i, httpError);
                            return;
                        }
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074gq", "0");
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_delete_order_fail));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (a.this.t != null && a.this.t.isAdded() && httpError != null) {
                    String error_msg = httpError.getError_msg();
                    if (TextUtils.isEmpty(error_msg)) {
                        error_msg = ImString.get(R.string.app_order_delete_order_fail);
                    }
                    ab.a(a.this.t.getContext(), error_msg);
                    Logger.logI("OrderListButtonPresenter", "order delete errorMsg: " + httpError, "0");
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void g(final OrderItem orderItem) {
        HttpCall.get().method("post").tag(this.t.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.N(orderItem.d)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.order.g.a.14
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public JSONObject parseResponseStringWrapper(String str) throws Throwable {
                Logger.logI("OrderListButtonPresenter", "urgedOrder: " + str, "0");
                return (JSONObject) super.parseResponseStringWrapper(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    FragmentActivity activity = a.this.t.getActivity();
                    if (jSONObject != null && activity != null) {
                        int optInt = jSONObject.optInt("type");
                        JSONObject optJSONObject = jSONObject.optJSONObject("elastic_info");
                        String at = com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, BaseFragment.EXTRA_KEY_PUSH_URL);
                        if (optInt == 1 && optJSONObject != null) {
                            com.xunmeng.pinduoduo.popup.local.a aVar = new com.xunmeng.pinduoduo.popup.local.a();
                            aVar.setUrl(com.xunmeng.pinduoduo.order.utils.a.at(optJSONObject, "template_id"));
                            aVar.setData(com.xunmeng.pinduoduo.order.utils.a.at(optJSONObject, EditAndPublishJsService.LEGO_REQUEST_NAME_DATA));
                            j.B(activity, aVar);
                        } else if (optInt == 2 && !TextUtils.isEmpty(at)) {
                            RouterService.getInstance().go(a.this.t.getContext(), at, null);
                        } else {
                            JSONObject optJSONObject2 = jSONObject.optJSONObject(ErrorPayload.STYLE_TOAST);
                            if (optJSONObject2 != null) {
                                ab.a(a.this.t.getContext(), com.xunmeng.pinduoduo.order.utils.a.at(optJSONObject2, "message"));
                            } else {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00074gp", "0");
                            }
                        }
                    }
                    a.this.i(orderItem.d);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                ErrorPayload errorPayload;
                int i2;
                if (a.this.t != null && a.this.t.isAdded()) {
                    Logger.logI("OrderListButtonPresenter", "urgedOrder originResp: " + str, "0");
                    i iVar = (i) JSONFormatUtils.fromJson(str, i.class);
                    if (iVar != null) {
                        errorPayload = iVar.f18909a;
                    } else {
                        errorPayload = null;
                    }
                    com.xunmeng.pinduoduo.pay_core.error.a aVar = new com.xunmeng.pinduoduo.pay_core.error.a();
                    aVar.c(Arrays.asList(ErrorPayload.STYLE_NOTHING, ErrorPayload.STYLE_TOAST, ErrorPayload.STYLE_ALERT));
                    if (a.this.t.getContext() != null) {
                        Context context = a.this.t.getContext();
                        if (httpError != null) {
                            i2 = httpError.getError_code();
                        } else {
                            i2 = -1;
                        }
                        if (!aVar.e(context, i2, errorPayload)) {
                            onResponseError(i, httpError);
                            return;
                        }
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074gP", "0");
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_operation_fail));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (a.this.t != null && a.this.t.isAdded() && httpError != null) {
                    com.xunmeng.pinduoduo.common.a.a aVar = new com.xunmeng.pinduoduo.common.a.a(httpError.getError_code());
                    if (aVar.f()) {
                        String c = aVar.c();
                        if (!TextUtils.isEmpty(c)) {
                            ab.a(a.this.t.getContext(), c);
                            return;
                        }
                        return;
                    }
                    String error_msg = httpError.getError_msg();
                    if (TextUtils.isEmpty(error_msg)) {
                        error_msg = ImString.get(R.string.app_order_operation_fail);
                    }
                    ab.a(a.this.t.getContext(), error_msg);
                    Logger.logI("OrderListButtonPresenter", "urge order errorMsg: " + httpError, "0");
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void l(final OrderItem orderItem, final boolean z) {
        HttpCall.get().method("GET").tag(this.t.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.C(orderItem.k)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.order.g.a.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                int i2;
                if (a.this.t != null && a.this.t.isAdded()) {
                    Message0 message0 = new Message0("message_update_unreceived_tab");
                    if (com.xunmeng.pinduoduo.order.utils.c.B() && jSONObject != null && jSONObject.optInt("floating_and_jump_cp_test_type") == 1 && orderItem.x != null && !orderItem.x.isEmpty()) {
                        message0.put("goods_id", ((com.xunmeng.pinduoduo.order.entity.l) l.y(orderItem.x, 0)).f18765a);
                        message0.put("type", 1);
                    } else {
                        if (z) {
                            i2 = R.string.app_order_msg_direct_auto_free_group;
                        } else {
                            i2 = R.string.app_order_msg_free_group;
                        }
                        ab.a(a.this.t.getContext(), ImString.get(i2));
                    }
                    a.this.i(orderItem.d);
                    message0.put("orderSn", orderItem.d);
                    MessageCenter.getInstance().send(message0);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                ErrorPayload errorPayload;
                int i2;
                if (a.this.t != null && a.this.t.isAdded()) {
                    Logger.logI("OrderListButtonPresenter", "freeGroup originResp: " + str, "0");
                    i iVar = (i) JSONFormatUtils.fromJson(str, i.class);
                    if (iVar != null) {
                        errorPayload = iVar.f18909a;
                    } else {
                        errorPayload = null;
                    }
                    com.xunmeng.pinduoduo.pay_core.error.a aVar = new com.xunmeng.pinduoduo.pay_core.error.a();
                    aVar.c(Arrays.asList(ErrorPayload.STYLE_NOTHING, ErrorPayload.STYLE_TOAST, ErrorPayload.STYLE_ALERT));
                    if (a.this.t.getContext() != null) {
                        Context context = a.this.t.getContext();
                        if (httpError != null) {
                            i2 = httpError.getError_code();
                        } else {
                            i2 = -1;
                        }
                        if (!aVar.e(context, i2, errorPayload)) {
                            onResponseError(i, httpError);
                            return;
                        }
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074gy", "0");
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_free_group_fail));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String str;
                if (a.this.t != null && a.this.t.isAdded()) {
                    if (httpError != null) {
                        str = httpError.getError_msg();
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        ab.a(a.this.t.getContext(), str);
                    } else {
                        onFailure(null);
                    }
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.order.d.c
    public void m(OrderItem orderItem, final com.xunmeng.pinduoduo.arch.foundation.a.a<JSONObject> aVar) {
        HttpCall.Builder header = HttpCall.get().method("POST").tag(this.t.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.D((String) l.h(this.t.getPageContext(), "page_sn"))).header(com.xunmeng.pinduoduo.aj.c.b());
        header.params("{\"order_sn\":\"" + orderItem.d + "\"}").callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.order.g.a.4
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (!a.this.t.isAdded()) {
                    return;
                }
                if (jSONObject == null) {
                    onFailure(null);
                } else {
                    aVar.a(jSONObject);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (a.this.t != null && a.this.t.isAdded()) {
                    ab.a(a.this.t.getContext(), ImString.get(R.string.app_order_try_again));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String str;
                if (a.this.t != null && a.this.t.isAdded()) {
                    if (httpError != null) {
                        str = httpError.getError_msg();
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        ab.a(a.this.t.getContext(), str);
                    } else {
                        onFailure(null);
                    }
                }
            }
        }).build().execute();
    }

    public boolean x(JSONObject jSONObject, String str, CMTCallback cMTCallback) {
        if (com.xunmeng.pinduoduo.order.utils.a.l()) {
            if (jSONObject == null) {
                cMTCallback.onFailure(null);
                return false;
            } else if (!jSONObject.optBoolean(str)) {
                HttpError httpError = new HttpError();
                httpError.setError_code(jSONObject.optInt(Consts.ERRPR_CODE));
                httpError.setError_msg(com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, Consts.ERROR_MSG));
                cMTCallback.onErrorWithOriginResponse(0, httpError, jSONObject.toString());
                return false;
            } else {
                return true;
            }
        }
        return true;
    }
}
