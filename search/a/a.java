package com.xunmeng.pinduoduo.search.a;

import com.xunmeng.almighty.al.api.AlmightyClientService;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.almighty.bean.f;
import com.xunmeng.almighty.container.ContainerCode;
import com.xunmeng.core.log.Logger;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static final AlmightyClientService c = (AlmightyClientService) Router.build("module_service_almighty_client").getModuleService(AlmightyClientService.class);

    public static void a(final String str) {
        AlmightyClientService almightyClientService;
        if (Router.hasRoute("module_service_almighty_client") && (almightyClientService = c) != null) {
            Logger.logI("search.AlmightyClientServicePluginUtils", str + " to start plugin ", "0");
            almightyClientService.startOptionalPlugin(str, new f<ContainerCode>() { // from class: com.xunmeng.pinduoduo.search.a.a.1
                @Override // com.xunmeng.almighty.bean.c
                public void a() {
                    Logger.logI("search.AlmightyClientServicePluginUtils", str + "startOptionalPlugin::onDownload", "0");
                }

                @Override // com.xunmeng.almighty.bean.AlmightyCallback
                /* renamed from: c */
                public void callback(ContainerCode containerCode) {
                    if (containerCode != null) {
                        Logger.logI("search.AlmightyClientServicePluginUtils", str + "startOptionalPlugin::callback code" + containerCode.getValue(), "0");
                        return;
                    }
                    Logger.logI("search.AlmightyClientServicePluginUtils", str + "startOptionalPlugin::callback null", "0");
                }
            });
        }
    }

    public static void b(String str) {
        AlmightyClientService almightyClientService;
        if (Router.hasRoute("module_service_almighty_client") && (almightyClientService = c) != null) {
            Logger.logI("search.AlmightyClientServicePluginUtils", str + " to start plugin false", "0");
            almightyClientService.stopOptionalPlugin(str, new AlmightyCallback<Boolean>() { // from class: com.xunmeng.pinduoduo.search.a.a.2
                @Override // com.xunmeng.almighty.bean.AlmightyCallback
                /* renamed from: a */
                public void callback(Boolean bool) {
                    Logger.logI("search.AlmightyClientServicePluginUtils", "stopOptionalPlugin：callback" + bool, "0");
                }
            });
            return;
        }
        Logger.logI("search.AlmightyClientServicePluginUtils", str + "stopOptionalPlugin is null or has no router", "0");
    }
}
