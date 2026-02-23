package com.xunmeng.pinduoduo.popup.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DynamicParamConfigMap extends HashMap<String, DynamicParamConfig> {
    private static final String DEFAULT = "default";
    public static final String TAG = "Uni.DynamicParamConfigMap";

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    static class DynamicParamConfig {
        @SerializedName("almighty")
        private List<String> almightyKeys;
        @SerializedName("app_context")
        private List<String> appContext;
        @SerializedName("business_context")
        private List<String> businessContext;
        @SerializedName("mmkv")
        private List<String> mmkv;
        @SerializedName("module_service")
        private List<String> moduleServiceKeys;
        @SerializedName("multi_process_mmkv")
        private List<String> multiProcessMMKV;

        public List<String> getAlmightyKey() {
            List<String> list = this.almightyKeys;
            if (list == null) {
                return new ArrayList();
            }
            return list;
        }

        public List<String> getAppContext() {
            List<String> list = this.appContext;
            if (list == null) {
                return new ArrayList();
            }
            return list;
        }

        public List<String> getBusinessContext() {
            List<String> list = this.businessContext;
            if (list == null) {
                return new ArrayList();
            }
            return list;
        }

        public List<String> getMMKV() {
            List<String> list = this.mmkv;
            if (list == null) {
                return new ArrayList();
            }
            return list;
        }

        public List<String> getModuleServiceKey() {
            List<String> list = this.moduleServiceKeys;
            if (list == null) {
                return new ArrayList();
            }
            return list;
        }

        public List<String> getMultiProcessMMKV() {
            List<String> list = this.multiProcessMMKV;
            if (list == null) {
                return new ArrayList();
            }
            return list;
        }

        DynamicParamConfig() {
        }
    }

    public List<String> getAlmighty(String str) {
        DynamicParamConfig dynamicParamConfig = get("default");
        ArrayList arrayList = new ArrayList();
        if (dynamicParamConfig != null) {
            arrayList.addAll(dynamicParamConfig.getAlmightyKey());
        }
        DynamicParamConfig dynamicParamConfig2 = get(str);
        if (dynamicParamConfig2 != null) {
            arrayList.addAll(dynamicParamConfig2.getAlmightyKey());
        }
        return arrayList;
    }

    public List<String> getAppContext(String str) {
        DynamicParamConfig dynamicParamConfig = get("default");
        ArrayList arrayList = new ArrayList();
        if (dynamicParamConfig != null) {
            arrayList.addAll(dynamicParamConfig.getAppContext());
        }
        DynamicParamConfig dynamicParamConfig2 = get(str);
        if (dynamicParamConfig2 != null) {
            arrayList.addAll(dynamicParamConfig2.getAppContext());
        }
        return arrayList;
    }

    public List<String> getBusinessContext(String str) {
        DynamicParamConfig dynamicParamConfig = get("default");
        ArrayList arrayList = new ArrayList();
        if (dynamicParamConfig != null) {
            arrayList.addAll(dynamicParamConfig.getBusinessContext());
        }
        DynamicParamConfig dynamicParamConfig2 = get(str);
        if (dynamicParamConfig2 != null) {
            arrayList.addAll(dynamicParamConfig2.getBusinessContext());
        }
        return arrayList;
    }

    public List<String> getMMKV(String str) {
        DynamicParamConfig dynamicParamConfig = get("default");
        ArrayList arrayList = new ArrayList();
        if (dynamicParamConfig != null) {
            arrayList.addAll(dynamicParamConfig.getMMKV());
        }
        DynamicParamConfig dynamicParamConfig2 = get(str);
        if (dynamicParamConfig2 != null) {
            arrayList.addAll(dynamicParamConfig2.getMMKV());
        }
        return arrayList;
    }

    public List<String> getModuleService(String str) {
        DynamicParamConfig dynamicParamConfig = get("default");
        ArrayList arrayList = new ArrayList();
        if (dynamicParamConfig != null) {
            arrayList.addAll(dynamicParamConfig.getModuleServiceKey());
        }
        DynamicParamConfig dynamicParamConfig2 = get(str);
        if (dynamicParamConfig2 != null) {
            arrayList.addAll(dynamicParamConfig2.getModuleServiceKey());
        }
        return arrayList;
    }

    public List<String> getMultiProcessMMKV(String str) {
        DynamicParamConfig dynamicParamConfig = get("default");
        ArrayList arrayList = new ArrayList();
        if (dynamicParamConfig != null) {
            arrayList.addAll(dynamicParamConfig.getMultiProcessMMKV());
        }
        DynamicParamConfig dynamicParamConfig2 = get(str);
        if (dynamicParamConfig2 != null) {
            arrayList.addAll(dynamicParamConfig2.getMultiProcessMMKV());
        }
        return arrayList;
    }
}
