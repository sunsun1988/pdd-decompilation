package com.xunmeng.pinduoduo.order.e;

import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.order.OrderFragment;
import com.xunmeng.pinduoduo.order.entity.OrderItem;
import com.xunmeng.pinduoduo.order.entity.l;
import com.xunmeng.pinduoduo.pay_core.biz.PayBiz;
import com.xunmeng.pinduoduo.pay_core.common.PayUIParam;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public void a(OrderFragment orderFragment, JSONObject jSONObject, IPaymentService iPaymentService) {
        OrderItem orderItem = new OrderItem();
        orderItem.d = jSONObject.optString("order_sn");
        orderItem.f = jSONObject.optLong("display_amount");
        l lVar = new l();
        lVar.f18765a = jSONObject.optString("goods_id");
        lVar.c = jSONObject.optInt("goods_number");
        orderItem.x = new ArrayList();
        orderItem.x.add(lVar);
        b(orderFragment, orderItem, iPaymentService);
    }

    public void b(OrderFragment orderFragment, OrderItem orderItem, IPaymentService iPaymentService) {
        PayUIParam payUIParam = new PayUIParam();
        payUIParam.setPayBiz(PayBiz.ORDER);
        payUIParam.setOrderSn(orderItem.d);
        payUIParam.setAmount(orderItem.f);
        try {
            JSONArray jSONArray = new JSONArray();
            if (orderItem.x != null) {
                for (l lVar : orderItem.x) {
                    if (lVar != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("goods_id", lVar.f18765a);
                        jSONObject.put("goods_number", lVar.c);
                        jSONArray.put(jSONObject);
                    }
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("goods_list", jSONArray);
            jSONObject2.put("amount", orderItem.f);
            payUIParam.addExtra("track_info", jSONObject2.toString());
        } catch (Exception e) {
            Logger.logW("OrderPaymentDialog", Log.getStackTraceString(e), "0");
        }
        iPaymentService.payWithUniPaymentDialog(orderFragment, payUIParam, new com.xunmeng.pinduoduo.order.view.f(orderFragment, orderItem));
    }

    public void c(OrderFragment orderFragment, OrderItem orderItem, IPaymentService iPaymentService, JSONObject jSONObject) {
        String optString = jSONObject.optString("repay_order_sn", com.pushsdk.a.d);
        PayUIParam payUIParam = new PayUIParam();
        payUIParam.setPayBiz(PayBiz.ORDER_CONFIRM_RECEIPT);
        payUIParam.setOrderSn(optString);
        payUIParam.setAmount(orderItem.f);
        iPaymentService.payWithUniPaymentDialog(orderFragment, payUIParam, new com.xunmeng.pinduoduo.order.view.a(orderFragment, orderItem, jSONObject));
    }

    public void d(OrderFragment orderFragment, IPaymentService iPaymentService) {
        if (!orderFragment.isAdded()) {
            return;
        }
        com.xunmeng.pinduoduo.pay_core.unipayment.b.c(iPaymentService);
    }
}
