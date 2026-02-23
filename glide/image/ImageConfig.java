package com.xunmeng.pinduoduo.glide.image;

import com.xunmeng.pinduoduo.glide.config.model.GlideOptimizeParams;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageConfig {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    enum SingletonEnum {
        INSTANCE;
        
        private ImageConfig instance = new ImageConfig();

        SingletonEnum() {
        }
    }

    public static ImageConfig a() {
        if (SingletonEnum.INSTANCE.instance == null) {
            SingletonEnum.INSTANCE.instance = new ImageConfig();
        }
        return SingletonEnum.INSTANCE.instance;
    }

    public int b() {
        return GlideOptimizeParams.getInstance().getDefaultImageQuality();
    }

    private ImageConfig() {
    }

    public String toString() {
        return com.pushsdk.a.d;
    }
}
