package com.xunmeng.pinduoduo.arch.vita.model;

import java.io.Serializable;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class DownloadResponseV2 implements Serializable {
    private String appData;
    private long currentSize;
    private int errorCode;
    private String errorMsg;
    private String fileName;
    private String fileSavePath;
    private boolean fromBreakpoint;
    private Map<String, String> headers;
    private String id;
    private boolean isAutoCallbackToUIThread;
    private long lastModification;
    private int responseCode;
    private int retryCount;
    private int status;
    private long totalCost;
    private long totalSize;
    private String url;

    public String getId() {
        String str = this.id;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public DownloadResponseV2 setAppData(String str) {
        this.appData = str;
        return this;
    }

    public DownloadResponseV2 setAutoCallbackToUIThread(boolean z) {
        this.isAutoCallbackToUIThread = z;
        return this;
    }

    public DownloadResponseV2 setCurrentSize(long j) {
        this.currentSize = j;
        return this;
    }

    public DownloadResponseV2 setErrorCode(int i) {
        this.errorCode = i;
        return this;
    }

    public DownloadResponseV2 setErrorMsg(String str) {
        this.errorMsg = str;
        return this;
    }

    public DownloadResponseV2 setFileName(String str) {
        this.fileName = str;
        return this;
    }

    public DownloadResponseV2 setFileSavePath(String str) {
        this.fileSavePath = str;
        return this;
    }

    public DownloadResponseV2 setFromBreakpoint(boolean z) {
        this.fromBreakpoint = z;
        return this;
    }

    public DownloadResponseV2 setHeaders(Map<String, String> map) {
        this.headers = map;
        return this;
    }

    public DownloadResponseV2 setId(String str) {
        this.id = str;
        return this;
    }

    public DownloadResponseV2 setLastModification(long j) {
        this.lastModification = j;
        return this;
    }

    public DownloadResponseV2 setResponseCode(int i) {
        this.responseCode = i;
        return this;
    }

    public DownloadResponseV2 setRetryCount(int i) {
        this.retryCount = i;
        return this;
    }

    public DownloadResponseV2 setStatus(int i) {
        this.status = i;
        return this;
    }

    public DownloadResponseV2 setTotalCost(long j) {
        this.totalCost = j;
        return this;
    }

    public DownloadResponseV2 setTotalSize(long j) {
        this.totalSize = j;
        return this;
    }

    public DownloadResponseV2 setUrl(String str) {
        this.url = str;
        return this;
    }

    public String getAppData() {
        return this.appData;
    }

    public long getCurrentSize() {
        return this.currentSize;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getFileSavePath() {
        return this.fileSavePath;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public long getLastModification() {
        return this.lastModification;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public int getStatus() {
        return this.status;
    }

    public long getTotalCost() {
        return this.totalCost;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isAutoCallbackToUIThread() {
        return this.isAutoCallbackToUIThread;
    }

    public boolean isFromBreakpoint() {
        return this.fromBreakpoint;
    }
}
