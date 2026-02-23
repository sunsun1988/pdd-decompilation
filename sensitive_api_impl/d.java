package com.xunmeng.pinduoduo.sensitive_api_impl;

import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    private static com.xunmeng.pinduoduo.sensitive_api_impl.i.a c;

    public static com.xunmeng.pinduoduo.sensitive_api_impl.i.a b() {
        if (c == null) {
            c = (com.xunmeng.pinduoduo.sensitive_api_impl.i.a) JSONFormatUtils.fromJson(Configuration.getInstance().getConfiguration("app_sa.vibrator_long_manager", "{\"time_threshold\":400,\"intercept_ab\":\"sensitive_api_intercept_long_vibrate_6780\",\"white_list\":{\"com.xunmeng.pinduoduo.shake.ui.ShakePopupTemplate\":[400]},\"ignore_list\":[\"com.xunmeng.pinduoduo.base_pinbridge.AMDevice\"]}"), com.xunmeng.pinduoduo.sensitive_api_impl.i.a.class);
        }
        if (c == null) {
            c = new com.xunmeng.pinduoduo.sensitive_api_impl.i.a();
        }
        return c;
    }

    public static long a() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("app_sa.app_list_cold_time", "72"), 72L) * 3600 * 1000;
    }
}
