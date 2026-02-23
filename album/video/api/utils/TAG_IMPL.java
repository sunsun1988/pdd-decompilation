package com.xunmeng.pinduoduo.album.video.api.utils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class TAG_IMPL {
    public static String build(String str) {
        if (!str.startsWith("effect.")) {
            return "effect.video_album_api." + str;
        }
        return str;
    }
}
