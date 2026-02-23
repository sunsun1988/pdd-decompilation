package com.xunmeng.pinduoduo.adapter_sdk.download;

import com.xunmeng.basiccomponent.irisinterface.downloader.e;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotIrisCallerInfo {
    private e irisCallerInfo;

    public String getAppData() {
        return this.irisCallerInfo.f;
    }

    public String getBusiness() {
        return this.irisCallerInfo.g;
    }

    public long getCurrentBytes() {
        return this.irisCallerInfo.h;
    }

    public String getFileName() {
        return this.irisCallerInfo.e;
    }

    public String getFilepath() {
        return this.irisCallerInfo.d;
    }

    public String getId() {
        return this.irisCallerInfo.f2419a;
    }

    public long getLastModification() {
        return this.irisCallerInfo.j;
    }

    public int getStatus() {
        return this.irisCallerInfo.b;
    }

    public long getTotalBytes() {
        return this.irisCallerInfo.i;
    }

    public String getUrl() {
        return this.irisCallerInfo.c;
    }

    public String toString() {
        return this.irisCallerInfo.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BotIrisCallerInfo(e eVar) {
        this.irisCallerInfo = eVar;
    }
}
