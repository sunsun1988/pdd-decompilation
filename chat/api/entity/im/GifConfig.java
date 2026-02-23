package com.xunmeng.pinduoduo.chat.api.entity.im;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class GifConfig {
    private String domain;

    public String getDomain() {
        if (TextUtils.isEmpty(this.domain)) {
            this.domain = "https://im-emoticon.pinduoduo.com/emotion_pack/";
        }
        return this.domain;
    }
}
