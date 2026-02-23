package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BaseTextItemBean {
    public static final int TYPE_IMAGE = 100;
    public static final int TYPE_LINK = 2;
    public static final int TYPE_NORMAL = 0;
    public static final int TYPE_STROKE_BG = 1;
    public static final int TYPE_TIMER = 4;
    @SerializedName("bg_color")
    private String bgColor;
    @SerializedName("display_type")
    private int displayType;
    @SerializedName("font_color")
    private String fontColor;
    @SerializedName("font_size")
    private int fontSize;
    @SerializedName("height")
    private int height;
    @SerializedName("link")
    private String link;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private String text;
    @SerializedName("toast_items")
    private List<q> toastItemEntityList;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String url;
    @SerializedName("width")
    private int width;

    public String getFontColor() {
        return StringUtil.getNonNullString(this.fontColor);
    }

    public String getLink() {
        return StringUtil.getNonNullString(this.link);
    }

    public String getText() {
        return StringUtil.getNonNullString(this.text);
    }

    public List<q> getToastItemEntityList() {
        if (this.toastItemEntityList == null) {
            this.toastItemEntityList = new ArrayList();
        }
        return this.toastItemEntityList;
    }

    public String getUrl() {
        return StringUtil.getNonNullString(this.url);
    }

    public void setFontSize(int i) {
        this.fontSize = i;
    }

    public int getDisplayType() {
        return this.displayType;
    }

    public int getFontSize() {
        return this.fontSize;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }
}
