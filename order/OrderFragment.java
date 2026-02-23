package com.xunmeng.pinduoduo.order;

import android.arch.lifecycle.ViewModelProviders;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.order.a.a;
import com.xunmeng.pinduoduo.order.c.g;
import com.xunmeng.pinduoduo.order.e.b;
import com.xunmeng.pinduoduo.order.e.c;
import com.xunmeng.pinduoduo.order.entity.OrderItem;
import com.xunmeng.pinduoduo.order.entity.OrderViewModel;
import com.xunmeng.pinduoduo.order.entity.k;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class OrderFragment extends PDDTabChildFragment implements IDataLoaderStateListener {
    public a J;
    public int K;
    protected boolean L;

    /* renamed from: a  reason: collision with root package name */
    private IPaymentService f18633a;
    private c b;

    public abstract void onPullRefresh();

    public abstract com.xunmeng.pinduoduo.order.d.c x();

    public abstract boolean y();

    private c f() {
        if (this.b == null) {
            this.b = new c();
        }
        return this.b;
    }

    public void M(Message0 message0) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074fl", "0");
        if (!isAdded()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074fz", "0");
            return;
        }
        JSONObject jSONObject = message0.payload;
        if (jSONObject == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074fA", "0");
            return;
        }
        int optInt = jSONObject.optInt("page_tab", 0);
        if (optInt != g.D(this)) {
            Logger.logI("OrderFragment", "[goToRepay] pageTab is not equal. pageTab:" + optInt + " getPageTab:" + g.D(this), "0");
            return;
        }
        String optString = jSONObject.optString("order_sn", com.pushsdk.a.d);
        if (TextUtils.isEmpty(optString)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074fW", "0");
            return;
        }
        a aVar = this.J;
        if (aVar != null) {
            OrderItem V = aVar.V(optString);
            if (V != null) {
                f().c(this, V, Q(), jSONObject);
                return;
            }
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074fX", "0");
    }

    public IPaymentService Q() {
        if (this.f18633a == null) {
            this.f18633a = (IPaymentService) Router.build(IPaymentService.NAME).getModuleService(IPaymentService.class);
        }
        return this.f18633a;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        char c;
        a aVar;
        Logger.logI("OrderFragment", "order list receive message name:" + message0.name + " ,payload: " + message0.payload + ", mOrderType: " + this.K, "0");
        String str = message0.name;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int i = l.i(str);
        if (i != -1930740456) {
            if (i == -1834975907 && l.R(str, "message_constant_order_update")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (l.R(str, "message_constant_order_remove")) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1 && (aVar = this.J) != null) {
                aVar.D(com.xunmeng.pinduoduo.order.utils.a.at(message0.payload, EditAndPublishJsService.LEGO_REQUEST_NAME_DATA));
                return;
            }
            return;
        }
        k kVar = (k) message0.payload.opt(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
        Object opt = message0.payload.opt("payload");
        if (kVar != null && kVar.b != null) {
            FragmentActivity activity = getActivity();
            OrderViewModel orderViewModel = new OrderViewModel();
            if (activity != null) {
                orderViewModel = (OrderViewModel) ViewModelProviders.of(activity).get(OrderViewModel.class);
            }
            if (orderViewModel.c()) {
                ArrayList arrayList = new ArrayList();
                HashMap hashMap = new HashMap();
                Iterator V = l.V(kVar.b);
                while (V.hasNext()) {
                    OrderItem orderItem = (OrderItem) V.next();
                    if (orderItem != null) {
                        OrderItem.e eVar = orderItem.J;
                        if (this.J != null && eVar != null && !TextUtils.isEmpty(eVar.b)) {
                            if (this.J.H(eVar.b) > -1) {
                                List arrayList2 = new ArrayList();
                                if (hashMap.containsKey(eVar.b)) {
                                    arrayList2 = (List) l.h(hashMap, eVar.b);
                                }
                                if (arrayList2 != null) {
                                    arrayList2.add(orderItem);
                                }
                                l.I(hashMap, eVar.b, arrayList2);
                            } else {
                                arrayList.add(orderItem);
                            }
                        } else {
                            arrayList.add(orderItem);
                        }
                    }
                }
                d(arrayList, opt);
                e(hashMap, opt);
            } else {
                d(kVar.b, opt);
            }
            if (this instanceof OrderCategoryFragment) {
                OrderCategoryFragment orderCategoryFragment = (OrderCategoryFragment) this;
                orderCategoryFragment.m();
                if (com.xunmeng.pinduoduo.order.utils.c.r()) {
                    orderCategoryFragment.n();
                }
            }
        }
    }

    private void d(List<OrderItem> list, Object obj) {
        if (l.u(list) == 0) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            OrderItem orderItem = (OrderItem) V.next();
            if (orderItem != null && this.J != null) {
                if (orderItem.H != null && l.u(orderItem.H) > 0) {
                    String ag = com.xunmeng.pinduoduo.order.utils.a.ag(this.K);
                    if (!TextUtils.isEmpty(ag) && !orderItem.H.contains(ag)) {
                        this.J.D(orderItem.d);
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eY", "0");
                        this.J.E(orderItem, obj, null);
                    }
                } else {
                    this.J.E(orderItem, obj, null);
                }
            }
        }
    }

    private void e(Map<String, List<OrderItem>> map, Object obj) {
        List<OrderItem> list;
        if (l.M(map) == 0) {
            return;
        }
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str) && (list = (List) l.h(map, str)) != null && l.u(list) != 0 && this.J != null) {
                List<String> list2 = ((OrderItem) l.y(list, 0)).H;
                if (list2 != null && l.u(list2) > 0) {
                    String ag = com.xunmeng.pinduoduo.order.utils.a.ag(this.K);
                    if (!TextUtils.isEmpty(ag) && !list2.contains(ag)) {
                        this.J.D(str);
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eY", "0");
                        this.J.F(list, obj, null);
                    }
                } else {
                    this.J.F(list, obj, null);
                }
            }
        }
    }

    public void N(OrderItem orderItem) {
        if (!isAdded()) {
            return;
        }
        f().b(this, orderItem, Q());
    }

    public void O(JSONObject jSONObject) {
        if (!isAdded()) {
            return;
        }
        f().a(this, jSONObject, Q());
    }

    public void P() {
        if (!isAdded()) {
            return;
        }
        f().d(this, Q());
    }

    public b R() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof OrderListFragment) {
            return ((OrderListFragment) parentFragment).b;
        }
        if (this instanceof OrderSearchFragment) {
            return ((OrderSearchFragment) this).d;
        }
        throw new IllegalStateException("getParentFragment illegal:" + parentFragment);
    }

    public boolean T() {
        if ((getParentFragment() instanceof OrderListFragment) || (this instanceof OrderSearchFragment)) {
            return true;
        }
        return false;
    }

    public boolean U() {
        return t_();
    }

    public JSONObject getExtraHttpParams() {
        return com.xunmeng.android_ui.smart_list.interfacecs.c.d(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        registerEvent("message_constant_order_update", "message_constant_order_remove");
    }

    public void S(boolean z) {
        this.L = z;
    }

    public void goTopViewVisible(boolean z) {
        com.xunmeng.android_ui.smart_list.interfacecs.c.c(this, z);
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener
    public void onLoadMoreState(boolean z) {
        com.xunmeng.android_ui.smart_list.interfacecs.c.a(this, z);
    }

    public void onRefreshState(boolean z) {
    }
}
