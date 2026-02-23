package com.xunmeng.pinduoduo.chat.mallsdk.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatIcon implements Serializable {
    @SerializedName("height")
    private int height;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String url;
    @SerializedName("width")
    private int width;

    public ChatIcon(String str) {
        this.url = str;
    }

    public ChatIcon(String str, int i, int i2) {
        this.url = str;
        this.height = i2;
        this.width = i;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public ChatIcon() {
    }

    public int getHeight() {
        return this.height;
    }

    public String getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }
}
