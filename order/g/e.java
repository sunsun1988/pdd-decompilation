package com.xunmeng.pinduoduo.order.g;

import android.arch.lifecycle.ViewModelProviders;
import android.support.v4.app.FragmentActivity;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.order.OrderFragment;
import com.xunmeng.pinduoduo.order.entity.OrderItem;
import com.xunmeng.pinduoduo.order.entity.OrderViewModel;
import com.xunmeng.pinduoduo.order.entity.k;
import com.xunmeng.pinduoduo.order.entity.o;
import com.xunmeng.pinduoduo.order.entity.r;
import com.xunmeng.pinduoduo.order.utils.ad;
import com.xunmeng.pinduoduo.order.view.g;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends a implements d {
    public g F;
    public CMTCallback<k> G;

    public void I(final OrderFragment orderFragment, int i, int i2, String str) {
        String q;
        FragmentActivity activity;
        OrderViewModel orderViewModel = new OrderViewModel();
        if (orderFragment != null && (activity = orderFragment.getActivity()) != null) {
            orderViewModel = (OrderViewModel) ViewModelProviders.of(activity).get(OrderViewModel.class);
        }
        if (orderViewModel.c()) {
            q = com.xunmeng.pinduoduo.order.utils.a.s();
        } else {
            q = com.xunmeng.pinduoduo.order.utils.a.q();
        }
        final boolean z = true;
        if (i != 1) {
            z = false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "search");
            jSONObject.put("page", String.valueOf(i));
            jSONObject.put("size", String.valueOf(i2));
            jSONObject.put("key_word", str);
            jSONObject.put("pay_extend_map", ad.a());
        } catch (JSONException e) {
            Logger.e("OrderSearchPresenterImpl", e);
        }
        this.G = new CMTCallback<k>() { // from class: com.xunmeng.pinduoduo.order.g.e.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i3, k kVar) {
                if ((!com.xunmeng.pinduoduo.order.utils.a.i() || this == e.this.G) && e.this.F != null && orderFragment.isAdded()) {
                    com.xunmeng.pinduoduo.order.utils.a.aw(z, i3, kVar, e.this.F);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public k parseResponseStringWrapper(String str2) throws Throwable {
                JSONObject jSONObject2;
                k kVar = (k) super.parseResponseStringWrapper(str2);
                try {
                    jSONObject2 = new JSONObject(str2);
                } catch (JSONException e2) {
                    jSONObject2 = new JSONObject();
                    Logger.e("OrderSearchPresenterImpl", e2);
                }
                JSONArray optJSONArray = jSONObject2.optJSONArray("orders");
                if (kVar != null && kVar.b != null && kVar.b.size() > 0 && optJSONArray != null) {
                    for (int i3 = 0; i3 < kVar.b.size(); i3++) {
                        OrderItem orderItem = kVar.b.get(i3);
                        if (orderItem != null) {
                            Object opt = optJSONArray.opt(i3);
                            if (opt instanceof JSONObject) {
                                orderItem.X = (JSONObject) opt;
                            }
                        }
                    }
                }
                return kVar;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if ((!com.xunmeng.pinduoduo.order.utils.a.i() || this == e.this.G) && e.this.F != null && orderFragment.isAdded()) {
                    if (z) {
                        e.this.F.p(-1, null, 3);
                    } else {
                        e.this.F.p(-1, null, 6);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                if ((!com.xunmeng.pinduoduo.order.utils.a.i() || this == e.this.G) && e.this.F != null && orderFragment.isAdded()) {
                    if (z) {
                        e.this.F.p(i3, null, 3);
                    } else {
                        e.this.F.p(i3, null, 6);
                    }
                }
            }
        };
        HttpCall.get().tag(orderFragment.requestTag()).url(q).method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(this.G).build().execute();
    }

    public void J(final OrderFragment orderFragment, final String str) {
        HttpCall.get().method("get").tag(orderFragment.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.I(str)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<OrderItem>() { // from class: com.xunmeng.pinduoduo.order.g.e.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, OrderItem orderItem) {
                if (e.this.F != null && orderFragment.isAdded()) {
                    e.this.F.e(orderItem, str);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (e.this.F != null && orderFragment.isAdded()) {
                    e.this.F.e(null, str);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (e.this.F != null && orderFragment.isAdded()) {
                    e.this.F.e(null, str);
                }
            }
        }).build().execute();
    }

    public void K(final OrderFragment orderFragment) {
        HttpCall.get().method("GET").tag(orderFragment.requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.A()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<r>() { // from class: com.xunmeng.pinduoduo.order.g.e.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, r rVar) {
                int i2;
                String str;
                List<o> b;
                if (rVar != null && (b = rVar.b()) != null) {
                    i2 = l.u(b);
                } else {
                    i2 = 0;
                }
                if (rVar != null) {
                    str = rVar.f18782a;
                } else {
                    str = com.pushsdk.a.d;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074gJ\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i2), str);
                if (orderFragment.isAdded() && e.this.F != null && rVar != null) {
                    e.this.F.g(rVar);
                }
            }
        }).build().execute();
    }

    public e(OrderFragment orderFragment) {
        super(orderFragment);
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: H */
    public void attachView(g gVar) {
        this.F = gVar;
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
    }
}
