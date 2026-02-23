package com.xunmeng.pinduoduo.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BaseMedia<T> {
    public String glidePath;
    public boolean isVideo;
    public String mId;
    public boolean mIsChecked;
    public boolean mIsSelectable = true;
    public boolean mIsSnapshot;
    public String mSize;
    public String parentPath;
    public String path;
    public long time;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseMedia baseMedia = (BaseMedia) obj;
        String str = this.path;
        return str != null && l.S(str, baseMedia.path);
    }

    public String getPath() {
        if (!TextUtils.isEmpty(this.path)) {
            return this.path;
        }
        return this.glidePath;
    }

    public long getSizeValue() {
        return b.b(this.mSize);
    }

    public String getUriPath() {
        return getPath();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T glidePath(String str) {
        this.glidePath = str;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T id(String str) {
        this.mId = str;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T isChecked(boolean z) {
        this.mIsChecked = z;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T isSelectable(boolean z) {
        this.mIsSelectable = z;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T isSnapshot(boolean z) {
        this.mIsSnapshot = z;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T isVideo(boolean z) {
        this.isVideo = z;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T parentPath(String str) {
        this.parentPath = str;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T path(String str) {
        this.path = str;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T size(String str) {
        this.mSize = str;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T time(long j) {
        this.time = j;
        return this;
    }
}
