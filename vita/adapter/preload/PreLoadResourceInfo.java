package com.xunmeng.pinduoduo.vita.adapter.preload;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PreLoadResourceInfo implements Serializable {
    @SerializedName("comp_infos")
    List<PreLoadComponentInfo> componentInfos;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class PreLoadComponentInfo implements Serializable {
        @SerializedName("compName")
        private String compName;
        @SerializedName("exp_key")
        private String expKey;

        public String toString() {
            return "PreLoadComponentInfo{expKey='" + this.expKey + "', compName='" + this.compName + "'}";
        }

        public String getCompName() {
            return this.compName;
        }

        public String getExpKey() {
            return this.expKey;
        }
    }

    public String toString() {
        return "PreLoadResourceInfo{componentInfos=" + this.componentInfos + '}';
    }

    public List<PreLoadComponentInfo> getComponentInfos() {
        return this.componentInfos;
    }
}
