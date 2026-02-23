package com.xunmeng.pinduoduo.chat.datasdk.sdk.model;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.entity.chat.BaseInfo;
import java.io.File;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class Size implements BaseInfo, Serializable {
    private static final long serialVersionUID = -2274886581513878934L;
    private int height;
    private long image_size;
    private String image_url;
    private String localPath;
    private String originLocalPath;
    private int width;

    public boolean isValidLocalFile() {
        if (!TextUtils.isEmpty(this.localPath)) {
            return l.G(new File(this.localPath));
        }
        return false;
    }

    public String toString() {
        return "Size{width=" + this.width + ", height=" + this.height + ", image_size=" + this.image_size + ", localPath='" + this.localPath + "', image_url='" + this.image_url + "'}";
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
        int e = com.xunmeng.pinduoduo.chat.api.a.a.e(this.localPath);
        if (e == 90 || e == 270) {
            int i = this.width;
            this.width = this.height;
            this.height = i;
        }
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setImage_size(long j) {
        this.image_size = j;
    }

    public void setImage_url(String str) {
        this.image_url = str;
    }

    public void setLocalPath(String str) {
        this.localPath = str;
    }

    public void setOriginLocalPath(String str) {
        this.originLocalPath = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getHeight() {
        return this.height;
    }

    public long getImage_size() {
        return this.image_size;
    }

    public String getImage_url() {
        return this.image_url;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public String getOriginLocalPath() {
        return this.originLocalPath;
    }

    public int getWidth() {
        return this.width;
    }
}
