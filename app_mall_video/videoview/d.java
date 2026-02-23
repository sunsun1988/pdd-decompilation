package com.xunmeng.pinduoduo.app_mall_video.videoview;

import android.text.TextUtils;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.i;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements Transformation {
    private String b;

    public d(String str) {
        a(str);
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str) && (str.contains("[transform_with_ad]") || str.contains("[transform_with_mall_tag]"))) {
            str = "EmptyTransform";
        }
        this.b = str;
    }

    @Override // com.bumptech.glide.load.Transformation
    public i transform(i iVar, int i, int i2) {
        return iVar;
    }

    @Override // com.bumptech.glide.load.Transformation
    public String getId() {
        return this.b;
    }
}
