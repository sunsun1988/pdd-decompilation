package com.xunmeng.pinduoduo.timeline.extension.badge.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class EntranceBriefElement {
    @SerializedName("avatar_list")
    private List<String> avatarList;
    @SerializedName("avatar_offset")
    private float avatarOffset;
    @SerializedName("avatar_size")
    private int avatarSize;
    @SerializedName("bg_color")
    private String bgColor;
    @SerializedName("font_color")
    private String fontColor;
    @SerializedName("font_size")
    private int fontSize;
    @SerializedName("font_weight")
    private String fontWeight;
    @SerializedName("height")
    private int height;
    @SerializedName("image_height")
    private int imageHeight;
    @SerializedName("image_url")
    private String imageUrl;
    @SerializedName("image_width")
    private int imageWidth;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private String text;
    @SerializedName("type")
    private String type;
    @SerializedName("width")
    private int width;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EntranceBriefElement entranceBriefElement = (EntranceBriefElement) obj;
        String str = this.imageUrl;
        if (str == null ? entranceBriefElement.imageUrl != null : !l.R(str, entranceBriefElement.imageUrl)) {
            return false;
        }
        if (this.imageWidth != entranceBriefElement.imageWidth || this.imageHeight != entranceBriefElement.imageHeight) {
            return false;
        }
        List<String> list = this.avatarList;
        if (list == null ? entranceBriefElement.avatarList != null : !list.equals(entranceBriefElement.avatarList)) {
            return false;
        }
        if (this.avatarOffset != entranceBriefElement.avatarOffset) {
            return false;
        }
        String str2 = this.text;
        if (str2 == null ? entranceBriefElement.text != null : !l.R(str2, entranceBriefElement.text)) {
            return false;
        }
        if (this.fontSize != entranceBriefElement.fontSize) {
            return false;
        }
        String str3 = this.fontColor;
        if (str3 == null ? entranceBriefElement.fontColor != null : !l.R(str3, entranceBriefElement.fontColor)) {
            return false;
        }
        String str4 = this.bgColor;
        if (str4 == null ? entranceBriefElement.bgColor != null : !l.R(str4, entranceBriefElement.bgColor)) {
            return false;
        }
        if (this.width != entranceBriefElement.width || this.height != entranceBriefElement.height) {
            return false;
        }
        String str5 = this.type;
        String str6 = entranceBriefElement.type;
        if (str5 != null) {
            return l.R(str5, str6);
        }
        return str6 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str = this.type;
        int i6 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i7 = i * 31;
        String str2 = this.imageUrl;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i8 = (((((i7 + i2) * 31) + this.imageWidth) * 31) + this.imageHeight) * 31;
        List<String> list = this.avatarList;
        if (list != null) {
            i3 = list.hashCode();
        } else {
            i3 = 0;
        }
        int i9 = ((int) (((i8 + i3) * 31) + this.avatarOffset)) * 31;
        String str3 = this.text;
        if (str3 != null) {
            i4 = l.i(str3);
        } else {
            i4 = 0;
        }
        int i10 = (((i9 + i4) * 31) + this.fontSize) * 31;
        String str4 = this.fontColor;
        if (str4 != null) {
            i5 = l.i(str4);
        } else {
            i5 = 0;
        }
        int i11 = (i10 + i5) * 31;
        String str5 = this.bgColor;
        if (str5 != null) {
            i6 = l.i(str5);
        }
        return ((((i11 + i6) * 31) + this.width) * 31) + this.height;
    }

    public void setAvatarList(List<String> list) {
        this.avatarList = list;
    }

    public void setAvatarOffset(float f) {
        this.avatarOffset = f;
    }

    public void setAvatarSize(int i) {
        this.avatarSize = i;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setFontColor(String str) {
        this.fontColor = str;
    }

    public void setFontSize(int i) {
        this.fontSize = i;
    }

    public void setFontWeight(String str) {
        this.fontWeight = str;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setImageHeight(int i) {
        this.imageHeight = i;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setImageWidth(int i) {
        this.imageWidth = i;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public List<String> getAvatarList() {
        return this.avatarList;
    }

    public float getAvatarOffset() {
        return this.avatarOffset;
    }

    public int getAvatarSize() {
        return this.avatarSize;
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public String getFontColor() {
        return this.fontColor;
    }

    public int getFontSize() {
        return this.fontSize;
    }

    public String getFontWeight() {
        return this.fontWeight;
    }

    public int getHeight() {
        return this.height;
    }

    public int getImageHeight() {
        return this.imageHeight;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public int getImageWidth() {
        return this.imageWidth;
    }

    public String getText() {
        return this.text;
    }

    public String getType() {
        return this.type;
    }

    public int getWidth() {
        return this.width;
    }
}
