package com.xunmeng.pinduoduo.chat.biz.recentImgPop;

import com.xunmeng.pinduoduo.sensitive_api.c;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RecentImageBean {
    public String imgUrl;
    public boolean isGlidePath;
    public long mTime;
    public c.a object;

    public RecentImageBean(long j, String str, boolean z) {
        this.mTime = j;
        this.imgUrl = str;
        this.isGlidePath = z;
    }
}
