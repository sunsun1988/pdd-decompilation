package com.xunmeng.pinduoduo.upload_base.entity;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.File;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class Size implements Serializable {
    public static com.android.efix.a efixTag = null;
    private static final long serialVersionUID = -2274886581513878934L;
    private int height;
    private long imageSize;
    private String localPath;
    private int width;

    public boolean isValidLocalFile() {
        e c = d.c(new Object[0], this, efixTag, false, 17954);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(this.localPath)) {
            return false;
        }
        return l.G(new File(this.localPath));
    }

    public String toString() {
        e c = d.c(new Object[0], this, efixTag, false, 17953);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "Size{width=" + this.width + ", height=" + this.height + ", imageSize=" + this.imageSize + ", localPath=" + this.localPath + '}';
    }

    public Size(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    public Size(String str) {
        this.localPath = str;
        this.width = CommandConfig.VIDEO_DUMP;
        this.height = CommandConfig.VIDEO_DUMP;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.localPath, options);
        if (options.outWidth > 0) {
            this.width = options.outWidth;
        }
        if (options.outHeight > 0) {
            this.height = options.outHeight;
        }
        int b = com.xunmeng.pinduoduo.upload_base.b.a.b(this.localPath);
        if (b == 90 || b == 270) {
            int i = this.width;
            this.width = this.height;
            this.height = i;
        }
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setImage_size(long j) {
        this.imageSize = j;
    }

    public void setLocalPath(String str) {
        this.localPath = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getHeight() {
        return this.height;
    }

    public long getImage_size() {
        return this.imageSize;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public int getWidth() {
        return this.width;
    }
}
