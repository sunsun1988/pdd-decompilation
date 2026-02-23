package com.xunmeng.pinduoduo.app_pay;

import android.text.TextUtils;
import com.aimi.android.hybrid.module.AMNotification;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.pay_core.biz.PayBiz;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static boolean a(int i) {
        if (i != 6 && i != 5 && i != 51 && i != 53) {
            return false;
        }
        return true;
    }

    public static void c(BaseFragment baseFragment, PayParam payParam) {
        if (baseFragment != null && payParam != null) {
            if (!a.b()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072dT", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072dU", "0");
            ITracker.event().with(baseFragment).subOp("pay_order").append("order_sn", payParam.getOrderSn()).append("goods_id", payParam.getValueFromExtra("goods_id")).append("group_order_id", payParam.getValueFromExtra("group_order_id")).append("order_amount", payParam.getValueFromExtra("order_amount")).append("track_info", payParam.getValueFromExtra("track_info")).append("pay_app_id", com.xunmeng.pinduoduo.pay_core.a.a(payParam.getPaymentType())).op(IEventTrack.Op.EVENT).track();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072dk", "0");
    }

    public static void d(PayParam payParam, PayResult payResult) {
        int i;
        if (!payResult.orderPaid) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072e6", "0");
            return;
        }
        Message0 message0 = new Message0(BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION);
        message0.put("order_sn", payParam.getOrderSn());
        if (payResult.orderPaid) {
            i = 2;
        } else {
            i = 0;
        }
        message0.put("pay_status", Integer.valueOf(i));
        MessageCenter.getInstance().send(message0, a.G());
        AMNotification.get().broadcast(BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION, message0.payload);
    }

    public static boolean e(PayBiz payBiz) {
        if (payBiz != PayBiz.ORDER && payBiz != PayBiz.LIVE_RECHARGE && payBiz != PayBiz.ORDER_CONFIRM_RECEIPT) {
            return false;
        }
        return true;
    }

    public static Map<String, String> g(Message0 message0) {
        JSONObject jSONObject = message0.payload;
        HashMap hashMap = new HashMap();
        if (jSONObject != null) {
            String e = com.xunmeng.pinduoduo.pay_core.f.e("Pay.PayBizUtil", jSONObject, "alipay_raw_error");
            if (!TextUtils.isEmpty(e)) {
                l.I(hashMap, "alipay_raw_error", e);
                String[] k = l.k(e, ",");
                int length = k.length;
                if (length > 0) {
                    l.I(hashMap, "alipay_error_type", k[0]);
                }
                if (length > 1) {
                    l.I(hashMap, "alipay_error_name", k[1]);
                }
                if (length > 2) {
                    l.I(hashMap, "alipay_error_stack", k[2]);
                }
            }
        }
        return hashMap;
    }

    public static void b() {
        int e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.aimi.android.common.e.d.a().i("jsCommonKey_order_paid_times", "0"), 0);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072da\u0005\u0007%s", "0", Integer.valueOf(e));
        com.aimi.android.common.e.d.a().l().putString("jsCommonKey_order_paid_times", String.valueOf(e + 1)).apply();
        if (AbTest.instance().isFlowControl("ab_app_pay_drop_afterpayed_5020", false)) {
            com.aimi.android.common.e.d.a().A("1");
        }
    }

    public static int f(PayParam payParam, PayResult payResult) {
        int i = 3;
        if (payParam.getPaymentType() == 10) {
            int payResultCode = payResult.getPayResultCode();
            int ddPayOpenCancelDecisionFlag = payParam.getDdPayOpenCancelDecisionFlag();
            int ddPayCancelDecisionFlag = payParam.getDdPayCancelDecisionFlag();
            if (payResultCode == 2022110301) {
                i = 4;
            } else if (payResultCode != -201 || ddPayOpenCancelDecisionFlag != 1) {
                if (payResult.getPayResult() == 3) {
                    if (ddPayCancelDecisionFlag == 1) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                }
            }
            Logger.logI("Pay.PayBizUtil", "[sGetDDPayFailGuideType] result: " + i, "0");
            return i;
        }
        i = 0;
        Logger.logI("Pay.PayBizUtil", "[sGetDDPayFailGuideType] result: " + i, "0");
        return i;
    }
}
