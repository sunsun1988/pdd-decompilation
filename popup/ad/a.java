package com.xunmeng.pinduoduo.popup.ad;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static long f19371a = -1;

    public static boolean b() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f19371a < 500) {
            return true;
        }
        f19371a = currentTimeMillis;
        return false;
    }
}
