package com.xunmeng.pinduoduo.album.album_algo.a;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "effect.album_algo.";
        }
        if (str.startsWith("effect.album_algo.")) {
            return str;
        }
        return "effect.album_algo." + str;
    }
}
