package com.xunmeng.pinduoduo.wallet.common.bean;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RichTextItemData implements Serializable {
    @SerializedName("bold")
    public boolean bold;
    @SerializedName("color")
    public String color;
    @SerializedName("color_pressed")
    public String colorPressed;
    @SerializedName("font")
    public int font;
    @SerializedName("font_size")
    public int fontSize;
    @SerializedName("height")
    public int height;
    @SerializedName("type")
    public int type;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    public String url;
    @SerializedName("value")
    public String value;
    @SerializedName("width")
    public int width;
}
