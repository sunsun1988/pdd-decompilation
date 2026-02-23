package com.xunmeng.pinduoduo.app_dynamic_view.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_dynamic_view.e.c;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class DynamicTemplateEntity implements Serializable {
    @SerializedName("config_info")
    private JsonElement configInfo;
    @SerializedName("file_info")
    private JsonElement fileInfo;
    @SerializedName("module_associated_info")
    private JsonElement moduleAssociatedInfo;
    @SerializedName("module_info")
    private JsonElement moduleInfo;
    @SerializedName("module_sn")
    private String moduleSn;
    @SerializedName("page_info")
    private JsonElement pageInfo;
    @SerializedName("template_associated_info")
    private JsonElement templateAssociatedInfo;
    @SerializedName("template_info")
    private JsonElement templateInfo;
    @SerializedName("template_sn")
    private String templateSn;
    @SerializedName("file_url")
    private String templateUrl;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DynamicTemplateEntity dynamicTemplateEntity = (DynamicTemplateEntity) obj;
        return q.a(this.moduleSn, dynamicTemplateEntity.moduleSn) && q.a(this.templateSn, dynamicTemplateEntity.templateSn) && q.a(this.pageInfo, dynamicTemplateEntity.pageInfo) && q.a(this.configInfo, dynamicTemplateEntity.configInfo) && q.a(this.moduleInfo, dynamicTemplateEntity.moduleInfo) && q.a(this.moduleAssociatedInfo, dynamicTemplateEntity.moduleAssociatedInfo) && q.a(this.templateAssociatedInfo, dynamicTemplateEntity.templateAssociatedInfo) && q.a(this.templateInfo, dynamicTemplateEntity.templateInfo) && q.a(this.fileInfo, dynamicTemplateEntity.fileInfo) && q.a(this.templateUrl, dynamicTemplateEntity.templateUrl);
    }

    public String getPageId() {
        return c.a(this.pageInfo, "page_id");
    }

    public String getTemplateContent() {
        return c.a(this.fileInfo, "template_content");
    }

    public String getTemplateLegoVersion() {
        return c.a(this.fileInfo, "lego_version");
    }

    public String getTemplateType() {
        return c.a(this.fileInfo, "template_type");
    }

    public int hashCode() {
        return q.c(this.moduleSn, this.templateSn, this.pageInfo, this.configInfo, this.moduleInfo, this.moduleAssociatedInfo, this.templateAssociatedInfo, this.templateInfo, this.fileInfo, this.templateUrl);
    }

    public boolean isRpMode() {
        return l.R("1", c.a(this.fileInfo, "rp_mode"));
    }

    public String toString() {
        return "DynamicTemplateEntity{moduleSn='" + this.moduleSn + "', templateSn='" + this.templateSn + "', pageInfo=" + this.pageInfo + ", configInfo=" + this.configInfo + ", moduleInfo=" + this.moduleInfo + ", moduleAssociatedInfo=" + this.moduleAssociatedInfo + ", templateAssociatedInfo=" + this.templateAssociatedInfo + ", templateInfo=" + this.templateInfo + ", fileInfo=" + this.fileInfo + ", templateUrl='" + this.templateUrl + "'}";
    }

    public void setConfigInfo(JsonElement jsonElement) {
        this.configInfo = jsonElement;
    }

    public void setFileInfo(JsonElement jsonElement) {
        this.fileInfo = jsonElement;
    }

    public void setModuleAssociatedInfo(JsonElement jsonElement) {
        this.moduleAssociatedInfo = jsonElement;
    }

    public void setModuleInfo(JsonElement jsonElement) {
        this.moduleInfo = jsonElement;
    }

    public void setModuleSn(String str) {
        this.moduleSn = str;
    }

    public void setPageInfo(JsonElement jsonElement) {
        this.pageInfo = jsonElement;
    }

    public void setTemplateAssociatedInfo(JsonElement jsonElement) {
        this.templateAssociatedInfo = jsonElement;
    }

    public void setTemplateInfo(JsonElement jsonElement) {
        this.templateInfo = jsonElement;
    }

    public void setTemplateSn(String str) {
        this.templateSn = str;
    }

    public void setTemplateUrl(String str) {
        this.templateUrl = str;
    }

    public JsonElement getConfigInfo() {
        return this.configInfo;
    }

    public JsonElement getFileInfo() {
        return this.fileInfo;
    }

    public JsonElement getModuleAssociatedInfo() {
        return this.moduleAssociatedInfo;
    }

    public JsonElement getModuleInfo() {
        return this.moduleInfo;
    }

    public String getModuleSn() {
        return this.moduleSn;
    }

    public JsonElement getPageInfo() {
        return this.pageInfo;
    }

    public JsonElement getTemplateAssociatedInfo() {
        return this.templateAssociatedInfo;
    }

    public JsonElement getTemplateInfo() {
        return this.templateInfo;
    }

    public String getTemplateSn() {
        return this.templateSn;
    }

    public String getTemplateUrl() {
        return this.templateUrl;
    }
}
