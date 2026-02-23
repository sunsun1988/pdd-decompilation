package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentTemplateResponse {
    @SerializedName("template_info_list")
    private List<MomentTemplateInfo> templateInfoList;

    public List<MomentTemplateInfo> getTemplateInfoList() {
        if (this.templateInfoList == null) {
            this.templateInfoList = new ArrayList(0);
        }
        return this.templateInfoList;
    }

    public void setTemplateInfoList(List<MomentTemplateInfo> list) {
        this.templateInfoList = list;
    }
}
