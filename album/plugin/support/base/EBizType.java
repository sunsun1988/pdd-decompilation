package com.xunmeng.pinduoduo.album.plugin.support.base;

import com.xunmeng.pinduoduo.effect.base.api.support.def.EffectBiz;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EBizType {
    public static final String UNKNOWN_BIZCODE = "UNKNOWN";
    public static final String PXQ_MAGIC_VALUE = EffectBiz.PXQ.MAGIC.VALUE;
    public static final String PXQ_ONE_CLICK_VALUE = EffectBiz.PXQ.ONE_CLICK.VALUE;
    public static final String PXQ_ALBUM_VALUE = EffectBiz.PXQ.ALBUM.VALUE;
    public static final String LIVE_DEFAULT_VALUE = EffectBiz.LIVE.DEFAULT.VALUE;

    public static String buildCustomEffectBiz(String str, String str2) {
        return EffectBiz.a(str, str2);
    }

    public static String getBizCodeFromEffectBiz(String str) {
        return EffectBiz.b(str);
    }

    public static String getSceneFromEffectBiz(String str) {
        return EffectBiz.c(str);
    }
}
