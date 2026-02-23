package com.xunmeng.pinduoduo.chat.datasdk.sdk.model;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BaseMessage {
    protected String bucket;
    protected String content;
    protected Size size;
    protected String url;

    public Size getSize() {
        if (this.size == null) {
            this.size = new Size(0, 0);
        }
        return this.size;
    }

    public void setBucket(String str) {
        this.bucket = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getBucket() {
        return this.bucket;
    }

    public String getContent() {
        return this.content;
    }

    public String getUrl() {
        return this.url;
    }
}
