package com.xunmeng.pinduoduo.sku;

import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m {
    public static List<String> a() {
        return JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("goods.sku_checkout_error_pay_intercept", null), String.class);
    }
}
