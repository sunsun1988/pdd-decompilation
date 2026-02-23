package com.xunmeng.pinduoduo.checkout_core_compat;

import android.text.TextUtils;
import com.aimi.android.common.build.a;
import com.xunmeng.di_framework.config.ISdkVersion;
import com.xunmeng.pinduoduo.adapter_sdk.BotLog;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CheckoutPlugin implements ISdkVersion {
    @Override // com.xunmeng.di_framework.config.ISdkVersion
    public List<String> getFileName() {
        return Collections.singletonList("checkout_plugin.apk");
    }

    @Override // com.xunmeng.di_framework.config.ISdkVersion
    public long sdkVersion() {
        return a.g;
    }

    @Override // com.xunmeng.di_framework.config.ISdkVersion
    public long supportMinVersion() {
        String str = "60500";
        String y = m.j().y("app_checkout_support_min_plugin_version", "60500");
        BotLog.i("CheckoutPlugin", "supportPluginVersion=" + y + ",defaultVal=60500");
        if (!TextUtils.isEmpty(y)) {
            str = y;
        }
        return b.f(str, 60500L);
    }
}
