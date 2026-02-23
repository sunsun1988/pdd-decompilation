package com.xunmeng.pinduoduo.util;

import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.entity.IAd;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f25192a;

    public static boolean b(IAd iAd) {
        JsonElement ad;
        return (iAd == null || (ad = iAd.getAd()) == null || ad.isJsonNull()) ? false : true;
    }

    public static boolean c(int i) {
        return i == 1;
    }
}
