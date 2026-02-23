package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsDynamicSection {
    @SerializedName("api")
    protected g api;
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
    protected JsonObject data;
    private transient LegoSection legoSection;
    @SerializedName("reuse_section_id")
    protected String reUseSectionId;
    private transient Object sectionData;
    @SerializedName("section_id")
    protected String sectionId;
    @SerializedName("template")
    protected com.xunmeng.pinduoduo.goods.helper.b template;
    @SerializedName("track_list")
    protected List<h> trackList;
    @SerializedName("auto_refresh_disable")
    protected boolean autoRefreshDisable = false;
    protected boolean allowImprTrack = true;

    public boolean getAutoRefreshDisable() {
        if (this.autoRefreshDisable && com.xunmeng.pinduoduo.goods.a.b.g()) {
            return true;
        }
        return false;
    }

    public LegoSection getLegoSection2() {
        String str;
        if (this.legoSection == null) {
            LegoSection legoSection = new LegoSection();
            this.legoSection = legoSection;
            legoSection.setSectionId(this.sectionId);
            this.legoSection.setData(this.data);
            LegoSection legoSection2 = this.legoSection;
            com.xunmeng.pinduoduo.goods.helper.b bVar = this.template;
            String str2 = com.pushsdk.a.d;
            if (bVar == null) {
                str = com.pushsdk.a.d;
            } else {
                str = bVar.b;
            }
            legoSection2.setTemplate(str);
            LegoSection legoSection3 = this.legoSection;
            com.xunmeng.pinduoduo.goods.helper.b bVar2 = this.template;
            if (bVar2 != null) {
                str2 = bVar2.f15883a;
            }
            legoSection3.setTemplateId(str2);
        }
        return this.legoSection;
    }

    public <T> T getSectionData(Class<T> cls) {
        if (this.sectionData == null) {
            parseDataOnce(cls);
        }
        return (T) com.xunmeng.pinduoduo.goods.util.c.a(this.sectionData, cls);
    }

    public String getSectionId() {
        String str = this.sectionId;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public <T> void parseDataOnce(Class<T> cls) {
        if (this.data == null) {
            return;
        }
        synchronized (this) {
            if (this.sectionData == null) {
                this.sectionData = JSONFormatUtils.fromJson(this.data, cls);
            }
        }
    }

    public void setData(JsonObject jsonObject) {
        this.data = jsonObject;
        LegoSection legoSection = this.legoSection;
        if (legoSection != null) {
            legoSection.setData(jsonObject);
        }
    }

    public void setAllowImprTrack(boolean z) {
        this.allowImprTrack = z;
    }

    public void setSectionId(String str) {
        this.sectionId = str;
    }

    public void setTemplate(com.xunmeng.pinduoduo.goods.helper.b bVar) {
        this.template = bVar;
    }

    public void setTrackList(List<h> list) {
        this.trackList = list;
    }

    public boolean getAllowImprTrack() {
        return this.allowImprTrack;
    }

    public g getApi() {
        return this.api;
    }

    public JsonObject getData() {
        return this.data;
    }

    public String getReUseSectionId() {
        return this.reUseSectionId;
    }

    public com.xunmeng.pinduoduo.goods.helper.b getTemplate() {
        return this.template;
    }

    public List<h> getTrackList() {
        return this.trackList;
    }
}
