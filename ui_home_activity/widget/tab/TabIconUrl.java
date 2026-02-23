package com.xunmeng.pinduoduo.ui_home_activity.widget.tab;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TabIconUrl {
    private String gifUrl;
    private String imageUrl;

    public boolean isValid() {
        if (TextUtils.isEmpty(this.imageUrl) && TextUtils.isEmpty(this.gifUrl)) {
            return false;
        }
        return true;
    }

    public TabIconUrl(String str, String str2) {
        this.imageUrl = str;
        this.gifUrl = str2;
    }

    public boolean containsUrl(String str) {
        if (!TextUtils.isEmpty(str) && (TextUtils.equals(this.imageUrl, str) || TextUtils.equals(this.gifUrl, str))) {
            return true;
        }
        return false;
    }

    public void setGifUrl(String str) {
        this.gifUrl = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public TabIconUrl() {
    }

    public String getGifUrl() {
        return this.gifUrl;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }
}
