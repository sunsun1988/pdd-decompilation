package com.xunmeng.pinduoduo.effectservice_cimpl.entity;

import com.google.gson.annotations.Expose;
import com.xunmeng.pinduoduo.effectservice.c.f;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EffectLocalRes {
    private int OMSBizType;
    @Expose(deserialize = false, serialize = false)
    private transient List<f> downloadListenerList;
    private int id;
    private boolean isCallbackInCurrentThread = false;
    private String path;
    private int status;
    private long tabId;
    private String url;
    private String zipPath;
    private float zipSize;

    public void addDownloadListener(f fVar) {
        if (fVar != null) {
            getDownloadListenerList().add(fVar);
        }
    }

    public List<f> getDownloadListenerList() {
        if (this.downloadListenerList == null) {
            this.downloadListenerList = new CopyOnWriteArrayList();
        }
        return this.downloadListenerList;
    }

    public void setZipPath(String str) {
        this.zipPath = str;
        this.zipSize = ((float) new File(str).length()) / 1024.0f;
    }

    public void setCallbackInCurrentThread(boolean z) {
        this.isCallbackInCurrentThread = z;
    }

    public void setDownloadListenerList(List<f> list) {
        this.downloadListenerList = list;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setOMSBizType(int i) {
        this.OMSBizType = i;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTabId(long j) {
        this.tabId = j;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public int getId() {
        return this.id;
    }

    public int getOMSBizType() {
        return this.OMSBizType;
    }

    public String getPath() {
        return this.path;
    }

    public int getStatus() {
        return this.status;
    }

    public long getTabId() {
        return this.tabId;
    }

    public String getUrl() {
        return this.url;
    }

    public String getZipPath() {
        return this.zipPath;
    }

    public float getZipSize() {
        return this.zipSize;
    }

    public boolean isCallbackInCurrentThread() {
        return this.isCallbackInCurrentThread;
    }
}
