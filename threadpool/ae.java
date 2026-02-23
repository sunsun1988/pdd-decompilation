package com.xunmeng.pinduoduo.threadpool;

import com.xunmeng.pinduoduo.threadpool.ad;

/* loaded from: classes.dex */
public abstract /* synthetic */ class ae {
    public static ad a() {
        if (ad.a.f22806a != null) {
            try {
                return ad.a.f22806a.newInstance();
            } catch (Exception e) {
                throw new RuntimeException("PddChoreographer build fail:" + e.getCause());
            }
        }
        return new m();
    }
}
