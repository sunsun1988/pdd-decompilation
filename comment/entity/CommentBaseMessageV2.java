package com.xunmeng.pinduoduo.comment.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.upload_base.entity.Size;
import com.xunmeng.pinduoduo.upload_base.interfaces.c;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommentBaseMessageV2 implements Serializable {
    private static final long serialVersionUID = -8173604421088194791L;
    public String bucket;
    public String content;
    public int coverImageHeight;
    public int coverImageWidth;
    public String coverLocalPath;
    public String coverUrl;
    public int duration;
    public String effectInfo;
    public boolean hasCompress;
    public String imageId;
    public String motionId;
    public String motionType;
    public String musicId;
    public Size size;
    public int status;
    public String stickerInfo;
    public int uploadErrorCode;
    public String uploadErrorMsg;
    public c uploadProgressCallback;
    public String url;
    public float videoSize;
    public String videoTime;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return TextUtils.equals(this.imageId, ((CommentBaseMessageV2) obj).imageId);
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.imageId;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = l.i(str);
        }
        int i4 = i * 31;
        String str2 = this.content;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.url;
        if (str3 != null) {
            i3 = l.i(str3);
        }
        return i5 + i3;
    }
}
