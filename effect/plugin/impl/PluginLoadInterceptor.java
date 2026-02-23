package com.xunmeng.pinduoduo.effect.plugin.impl;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.di_framework.config.IInterceptor;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.router.ModuleService;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PluginLoadInterceptor implements IInterceptor, ModuleService {
    public static com.android.efix.a efixTag;
    private final String TAG = com.xunmeng.pinduoduo.effect.e_component.a.b.a("PluginLoadInterceptor_" + l.q(this));

    private List<a> loadRemoteConfig(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 21769);
        if (c.f1422a) {
            return (List) c.b;
        }
        Configuration configuration = Configuration.getInstance();
        String configuration2 = configuration.getConfiguration("video_album.effect_load_plugin_rule_" + str, null);
        if (configuration2 != null) {
            try {
                return JSONFormatUtils.fromJson2List(configuration2, a.class);
            } catch (Exception e) {
                com.xunmeng.pinduoduo.effect.e_component.c.a.e().g(e);
            }
        }
        return null;
    }

    @Override // com.xunmeng.di_framework.config.IInterceptor
    public boolean intercept(com.xunmeng.di_framework.info.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, efixTag, false, 21766);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        String str = this.TAG;
        Logger.logI(str, "intercept plugin:" + aVar, "0");
        List<a> loadRemoteConfig = loadRemoteConfig(aVar.c);
        if (loadRemoteConfig != null) {
            Iterator V = l.V(loadRemoteConfig);
            while (V.hasNext()) {
                a aVar2 = (a) V.next();
                if (TextUtils.equals(aVar2.f14510a, aVar.b)) {
                    return aVar2.b;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("version")

        /* renamed from: a  reason: collision with root package name */
        public String f14510a;
        @SerializedName("state")
        boolean b;

        a() {
        }
    }
}
