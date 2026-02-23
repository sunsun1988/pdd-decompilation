package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class LegoTemplateData {
    @SerializedName("lego_module")
    private LegoModule legoModule;
    @SerializedName("template_hash")
    private String templateHash;
    @SerializedName("template_name")
    private String templateName;

    public boolean isUseBypassData() {
        LegoModule legoModule = this.legoModule;
        if (legoModule != null && legoModule.isUseBypassData()) {
            return true;
        }
        return false;
    }

    public boolean isUseLegoTemplate() {
        LegoModule legoModule = this.legoModule;
        if (legoModule != null && legoModule.isUseLegoTemplate()) {
            return true;
        }
        return false;
    }

    public LegoTemplateData(String str, String str2) {
        this.templateName = str;
        this.templateHash = str2;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class LegoModule {
        @SerializedName("use_bypass_data")
        private boolean useBypassData;
        @SerializedName("use_lego_template")
        private boolean useLegoTemplate;

        public void setUseBypassData(boolean z) {
            this.useBypassData = z;
        }

        public void setUseLegoTemplate(boolean z) {
            this.useLegoTemplate = z;
        }

        public boolean isUseBypassData() {
            return this.useBypassData;
        }

        public boolean isUseLegoTemplate() {
            return this.useLegoTemplate;
        }
    }

    public void setLegoModule(LegoModule legoModule) {
        this.legoModule = legoModule;
    }

    public void setTemplateHash(String str) {
        this.templateHash = str;
    }

    public void setTemplateName(String str) {
        this.templateName = str;
    }

    public LegoModule getLegoModule() {
        return this.legoModule;
    }

    public String getTemplateHash() {
        return this.templateHash;
    }

    public String getTemplateName() {
        return this.templateName;
    }
}
