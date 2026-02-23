package com.xunmeng.pinduoduo.timeline.extension.selection;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SelectorCeilingModuleBuilder implements Serializable {
    private int drawRes;
    private String iconAfterTitle;
    private List<String> moduleFriendScids;
    private String moduleFriends;
    private String moduleFriendsCacheKey;
    private String onClickShowText;
    private int shrinkSize;
    private String titleWord;

    public List<String> getModuleFriendScids() {
        if (this.moduleFriendScids == null) {
            this.moduleFriendScids = new ArrayList(0);
        }
        return this.moduleFriendScids;
    }

    public SelectorCeilingModuleBuilder setModuleFriends(List<?> list) {
        this.moduleFriends = JSONFormatUtils.toJson(list);
        return this;
    }

    public SelectorCeilingModuleBuilder setDrawRes(int i) {
        this.drawRes = i;
        return this;
    }

    public void setIconAfterTitle(String str) {
        this.iconAfterTitle = str;
    }

    public SelectorCeilingModuleBuilder setModuleFriendScids(List<String> list) {
        this.moduleFriendScids = list;
        return this;
    }

    public void setModuleFriendsCacheKey(String str) {
        this.moduleFriendsCacheKey = str;
    }

    public void setOnClickShowText(String str) {
        this.onClickShowText = str;
    }

    public void setShrinkSize(int i) {
        this.shrinkSize = i;
    }

    public SelectorCeilingModuleBuilder setTitleWord(String str) {
        this.titleWord = str;
        return this;
    }

    public int getDrawRes() {
        return this.drawRes;
    }

    public String getIconAfterTitle() {
        return this.iconAfterTitle;
    }

    public String getModuleFriends() {
        return this.moduleFriends;
    }

    public String getModuleFriendsCacheKey() {
        return this.moduleFriendsCacheKey;
    }

    public String getOnClickShowText() {
        return this.onClickShowText;
    }

    public int getShrinkSize() {
        return this.shrinkSize;
    }

    public String getTitleWord() {
        return this.titleWord;
    }
}
