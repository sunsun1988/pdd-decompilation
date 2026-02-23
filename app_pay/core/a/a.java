package com.xunmeng.pinduoduo.app_pay.core.a;

import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_pay.core.j;
import com.xunmeng.pinduoduo.app_pay.e;
import com.xunmeng.pinduoduo.app_pay.f;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.pay_core.c;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.g;
import com.xunmeng.pinduoduo.pay_core.paycheck.PayCheckReq;
import com.xunmeng.pinduoduo.pay_core.paycheck.PayCheckResp;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static void a(com.xunmeng.pinduoduo.pay_core.paycheck.b bVar, com.xunmeng.pinduoduo.pay_core.paycheck.a aVar) {
        int i;
        boolean z;
        PayResultInfo payResultInfo = bVar.b;
        HashMap hashMap = new HashMap();
        l.I(hashMap, "pay_check_time_start", DateUtil.getCurrentTime(BotDateUtil.FORMAT_DATE_TIME_SECOND));
        l.I(hashMap, "order_sn", bVar.f18913a);
        if (payResultInfo != null) {
            i = payResultInfo.getPaymentType();
        } else {
            i = -1;
        }
        l.I(hashMap, "payment_type", String.valueOf(i));
        if ((payResultInfo instanceof PayResult) && ((PayResult) payResultInfo).payActivityInPageStack) {
            z = true;
        } else {
            z = false;
        }
        l.I(hashMap, "pay_activity_in_page_stack", String.valueOf(z));
        d(bVar, 1, hashMap, aVar);
    }

    public static void b(PayCheckResp payCheckResp, final com.xunmeng.pinduoduo.pay_core.paycheck.b bVar, PayResultInfo payResultInfo, int i, final Map<String, String> map, final com.xunmeng.pinduoduo.pay_core.paycheck.a aVar) {
        boolean z;
        int i2;
        if (payCheckResp == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072aH", "0");
            aVar.f(new IllegalArgumentException("onPayCheckResponse with resp null"));
            e.k(60053, "接口返回空", map, payResultInfo);
            return;
        }
        boolean z2 = true;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072aI\u0005\u0007%s", "0", payCheckResp.toString());
        if (payResultInfo != null && payResultInfo.getPayResult() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (e(payCheckResp)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072aJ", "0");
            aVar.d(payCheckResp, true);
            if (!z) {
                e.l(60057, "支付结果失败，订单结果成功", map);
            }
        } else if (f(payCheckResp)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072aL", "0");
            aVar.d(payCheckResp, false);
            l.I(map, "pay_status", String.valueOf(payCheckResp.getPayStatus()));
            e.k(60056, "订单已退款", map, payResultInfo);
        } else {
            final int i3 = i + 1;
            int maxTime = payCheckResp.getMaxTime();
            if (i3 > maxTime) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072bn\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(maxTime), Integer.valueOf(i3));
                boolean z3 = payResultInfo instanceof PayResult;
                if (z3) {
                    ((PayResult) payResultInfo).actualPayCheckFailed = true;
                }
                aVar.d(payCheckResp, false);
                l.I(map, "max_times", String.valueOf(maxTime));
                if (payResultInfo != null) {
                    i2 = payResultInfo.getPaymentType();
                } else {
                    i2 = -1;
                }
                if (i2 != 5 && !c.a(i2)) {
                    if (i2 != -1) {
                        if ((z3 && ((PayResult) payResultInfo).payActivityInPageStack) ? false : false) {
                            e.k(60059, "多个PayActivity", map, payResultInfo);
                            return;
                        } else {
                            e.k(60054, "查询次数大于后端最大可查询次数", map, payResultInfo);
                            return;
                        }
                    }
                    return;
                }
                e.k(60058, "同步免密失败", map, payResultInfo);
                return;
            }
            int waitTime = payCheckResp.getWaitTime() * 1000;
            if (waitTime <= 0) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072bq", "0");
                aVar.d(payCheckResp, false);
                l.I(map, "delay", String.valueOf(waitTime));
                e.k(60055, "后端返回查询时间的等待时间异常", map, payResultInfo);
                return;
            }
            f.b("Pay.OrderPayChecker#onPayCheckResponse", new Runnable(bVar, i3, map, aVar) { // from class: com.xunmeng.pinduoduo.app_pay.core.a.b

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.pay_core.paycheck.b f7654a;
                private final int b;
                private final Map c;
                private final com.xunmeng.pinduoduo.pay_core.paycheck.a d;

                @Override // java.lang.Runnable
                public void run() {
                    a.c(this.f7654a, this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7654a = bVar;
                    this.b = i3;
                    this.c = map;
                    this.d = aVar;
                }
            }, waitTime);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(com.xunmeng.pinduoduo.pay_core.paycheck.b bVar, int i, Map map, com.xunmeng.pinduoduo.pay_core.paycheck.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072bX", "0");
        d(bVar, i, map, aVar);
    }

    private static void d(final com.xunmeng.pinduoduo.pay_core.paycheck.b bVar, final int i, final Map<String, String> map, final com.xunmeng.pinduoduo.pay_core.paycheck.a aVar) {
        Map<String, String> map2;
        String str;
        String str2 = bVar.f18913a;
        final PayResultInfo payResultInfo = bVar.b;
        int i2 = 2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072a2\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, payResultInfo, Integer.valueOf(i));
        if (!aVar.b()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072a3", "0");
            aVar.f(new IllegalStateException("query not available"));
            e.k(60049, "查询条件不满足", map, payResultInfo);
        } else if (i > 10) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072a4", "0");
            aVar.f(new IllegalArgumentException("over local max times"));
            e.k(60050, "查询次数大于本地最大可查询次数", map, payResultInfo);
        } else {
            Object c = aVar.c();
            if (payResultInfo != null) {
                int payResult = payResultInfo.getPayResult();
                if (payResult != 1) {
                    if (payResult == 2 || payResult == 3 || payResult == 4) {
                        i2 = 0;
                    }
                } else {
                    i2 = 1;
                }
            }
            if (payResultInfo != null) {
                map2 = payResultInfo.getExtra();
            } else {
                map2 = null;
            }
            PayParam payParam = bVar.c;
            PayCheckReq payCheckReq = new PayCheckReq();
            if (payParam != null) {
                if (map2 == null) {
                    map2 = new HashMap<>();
                }
                JSONObject prepayInfo = payParam.getPrepayInfo();
                if (prepayInfo != null) {
                    String c2 = com.xunmeng.pinduoduo.pay_core.f.c("Pay.OrderPayChecker", prepayInfo, "transaction_id", com.pushsdk.a.d, true);
                    if (TextUtils.isEmpty(c2)) {
                        str = com.xunmeng.pinduoduo.pay_core.f.c("Pay.OrderPayChecker", prepayInfo, "pay_transaction_id", com.pushsdk.a.d, true);
                    } else {
                        str = c2;
                    }
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    payCheckReq.transactionId = str;
                }
                l.I(map2, PayCheckReq.EXTRA_INFO_KEY_PAY_TICKET, payParam.getValueFromExtra("payTicket"));
                l.I(map2, PayCheckReq.EXTRA_INFO_KEY_PAY_APP_ID, String.valueOf(com.xunmeng.pinduoduo.pay_core.a.a(payParam.getPaymentType())));
            }
            payCheckReq.orderSn = str2;
            payCheckReq.times = i;
            payCheckReq.success = i2;
            payCheckReq.extraInfo = map2;
            payCheckReq.afterPayActivityTypes = Arrays.asList("inner_pay_score");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072aG\u0005\u0007%s", "0", JSONFormatUtils.toJson(payCheckReq));
            HttpCall.get().method("post").header(com.xunmeng.pinduoduo.aj.c.b()).url(j.e()).tag(c).params(JSONFormatUtils.toJson(payCheckReq)).callback(new g<PayCheckResp>() { // from class: com.xunmeng.pinduoduo.app_pay.core.a.a.1
                @Override // com.xunmeng.pinduoduo.pay_core.g
                public void c(int i3, HttpError httpError) {
                    String str3;
                    if (httpError != null) {
                        i3 = httpError.getError_code();
                    }
                    if (httpError != null) {
                        str3 = httpError.getError_msg();
                    } else {
                        str3 = null;
                    }
                    aVar.e(i3, str3);
                    l.I(map, "err_code", String.valueOf(i3));
                    l.I(map, "err_msg", str3);
                    e.k(60052, "接口返回错误", map, payResultInfo);
                }

                @Override // com.xunmeng.pinduoduo.pay_core.g
                public void d(Exception exc) {
                    String str3;
                    aVar.f(exc);
                    Map map3 = map;
                    if (exc != null) {
                        str3 = l.s(exc);
                    } else {
                        str3 = "exception null";
                    }
                    l.I(map3, "exception_msg", str3);
                    e.k(60051, "接口异常", map, payResultInfo);
                }

                @Override // com.xunmeng.pinduoduo.pay_core.g
                /* renamed from: i */
                public void e(int i3, PayCheckResp payCheckResp) {
                    a.b(payCheckResp, com.xunmeng.pinduoduo.pay_core.paycheck.b.this, payResultInfo, i, map, aVar);
                }
            }).build().execute();
        }
    }

    private static boolean e(PayCheckResp payCheckResp) {
        if (!TextUtils.isEmpty(payCheckResp.getGroupOrderId()) && payCheckResp.getPayStatus() == 2) {
            return true;
        }
        return false;
    }

    private static boolean f(PayCheckResp payCheckResp) {
        if (payCheckResp.getPayStatus() != 3 && payCheckResp.getPayStatus() != 4) {
            return false;
        }
        return true;
    }
}
