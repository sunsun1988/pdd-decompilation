package com.xunmeng.pinduoduo.web_url_handler;

import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class UnoDynamicUrlConfig implements Serializable {
    @SerializedName("host_switch_list")
    private LinkedTreeMap<String, List<SwitchRule>> hostSwitchList;
    @SerializedName("pdd_domain_list")
    private List<String> pddDomainList;
    @SerializedName("pdd_domain_list_extra")
    private List<String> pddDomainListExtra;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class SwitchRule implements Serializable {
        private String ab;
        private String host;

        public String toString() {
            return "SwitchRule{ab='" + this.ab + "', host='" + this.host + "'}";
        }

        public void setAb(String str) {
            this.ab = str;
        }

        public void setHost(String str) {
            this.host = str;
        }

        public String getAb() {
            return this.ab;
        }

        public String getHost() {
            return this.host;
        }
    }

    public String toString() {
        return "UnoDynamicUrlConfig{hostSwitchList=" + this.hostSwitchList + ", pddDomainList=" + this.pddDomainList + ", pddDomainListExtra=" + this.pddDomainListExtra + '}';
    }

    public void setHostSwitchList(LinkedTreeMap<String, List<SwitchRule>> linkedTreeMap) {
        this.hostSwitchList = linkedTreeMap;
    }

    public void setPddDomainList(List<String> list) {
        this.pddDomainList = list;
    }

    public void setPddDomainListExtra(List<String> list) {
        this.pddDomainListExtra = list;
    }

    UnoDynamicUrlConfig() {
    }

    public LinkedTreeMap<String, List<SwitchRule>> getHostSwitchList() {
        return this.hostSwitchList;
    }

    public List<String> getPddDomainList() {
        return this.pddDomainList;
    }

    public List<String> getPddDomainListExtra() {
        return this.pddDomainListExtra;
    }
}
