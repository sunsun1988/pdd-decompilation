package com.xunmeng.pinduoduo.upload_base.entity;

import com.android.efix.d;
import com.android.efix.e;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static com.android.efix.a efixTag;
    protected String bucket;
    protected String content;
    protected Size size;
    protected String url;

    public Size getSize() {
        e c = d.c(new Object[0], this, efixTag, false, 17949);
        if (c.f1422a) {
            return (Size) c.b;
        }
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
