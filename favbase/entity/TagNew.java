package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.favbase.n.n;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class TagNew extends Goods.TagEntity implements n.c {
    @SerializedName("click_text_color")
    private String clickTextColor;
    @SerializedName("display_type")
    private int displayType;
    @SerializedName("link")
    private String link;

    @Override // com.xunmeng.pinduoduo.favbase.n.n.c
    public String desc() {
        return getText();
    }

    @Override // com.xunmeng.pinduoduo.favbase.n.n.c
    public String getBackgroundColor() {
        return getBgColor();
    }

    @Override // com.xunmeng.pinduoduo.favbase.n.n.c
    public int getIconHeight() {
        return getTagImageHeight();
    }

    @Override // com.xunmeng.pinduoduo.favbase.n.n.c
    public String getIconUrl() {
        return getTagImageUrl();
    }

    @Override // com.xunmeng.pinduoduo.favbase.n.n.c
    public int getIconWidth() {
        return getTagImageWidth();
    }

    @Override // com.xunmeng.pinduoduo.favbase.n.n.c
    public int getTagType() {
        return getType();
    }

    public void setDesc(String str) {
        setText(str);
    }

    @Override // com.xunmeng.pinduoduo.favbase.n.n.c
    public int getDisplayType() {
        return this.displayType;
    }

    @Override // com.xunmeng.pinduoduo.favbase.n.n.c
    public String getLink() {
        return this.link;
    }

    @Override // com.xunmeng.pinduoduo.favbase.n.n.c
    public String getTextClickColor() {
        return this.clickTextColor;
    }
}
