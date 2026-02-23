package com.xunmeng.pinduoduo.timeline.remindlist.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.rich.entity.Content;
import com.xunmeng.pinduoduo.rich.entity.MiddleModuleItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MiddleModuleData {
    @SerializedName("bottom_content")
    private Content bottomContent;
    private Content content;
    @SerializedName("sub_title")
    private List<MiddleModuleItem> subTitle;
    private long timestamp;
    private MiddleModuleItem title;
    @SerializedName("title_suffix")
    private List<TitleTag> titleSuffix;

    public List<MiddleModuleItem> getSubTitle() {
        if (this.subTitle == null) {
            this.subTitle = new ArrayList(0);
        }
        return this.subTitle;
    }

    public void setBottomContent(Content content) {
        this.bottomContent = content;
    }

    public void setContent(Content content) {
        this.content = content;
    }

    public void setSubTitle(List<MiddleModuleItem> list) {
        this.subTitle = list;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setTitle(MiddleModuleItem middleModuleItem) {
        this.title = middleModuleItem;
    }

    public void setTitleSuffix(List<TitleTag> list) {
        this.titleSuffix = list;
    }

    public Content getBottomContent() {
        return this.bottomContent;
    }

    public Content getContent() {
        return this.content;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public MiddleModuleItem getTitle() {
        return this.title;
    }

    public List<TitleTag> getTitleSuffix() {
        return this.titleSuffix;
    }
}
