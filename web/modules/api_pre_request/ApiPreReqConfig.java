package com.xunmeng.pinduoduo.web.modules.api_pre_request;

import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ApiPreReqConfig {
    Map<String, ApiPreReqPageConfig> pageConfigMap;

    public void setPageConfigMap(Map<String, ApiPreReqPageConfig> map) {
        this.pageConfigMap = map;
    }

    public Map<String, ApiPreReqPageConfig> getPageConfigMap() {
        return this.pageConfigMap;
    }
}
