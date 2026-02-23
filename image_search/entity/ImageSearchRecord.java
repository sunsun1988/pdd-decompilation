package com.xunmeng.pinduoduo.image_search.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageSearchRecord {
    private String date;
    private String filePath;
    private boolean newEncrypted = true;
    private String sourcePath;
    private String url;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageSearchRecord imageSearchRecord = (ImageSearchRecord) obj;
        String str = this.date;
        if (str == null ? imageSearchRecord.date != null : !l.R(str, imageSearchRecord.date)) {
            return false;
        }
        String str2 = this.url;
        if (str2 == null ? imageSearchRecord.url != null : !l.R(str2, imageSearchRecord.url)) {
            return false;
        }
        String str3 = this.filePath;
        String str4 = imageSearchRecord.filePath;
        if (str3 != null) {
            return l.R(str3, str4);
        }
        return str4 == null;
    }

    public static ImageSearchRecord createFromMessage(i iVar) {
        ImageSearchRecord imageSearchRecord = new ImageSearchRecord(DateUtil.longToString(iVar.q(), "yyyy年MM月dd日"));
        imageSearchRecord.filePath = iVar.s();
        imageSearchRecord.url = iVar.getUrl();
        imageSearchRecord.sourcePath = iVar.getContent();
        return imageSearchRecord;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.date;
        int i3 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        String str2 = this.url;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.filePath;
        if (str3 != null) {
            i3 = l.i(str3);
        }
        return i5 + i3;
    }

    public boolean isDate() {
        if (!TextUtils.isEmpty(this.url) && !TextUtils.isEmpty(this.filePath)) {
            return false;
        }
        return true;
    }

    public boolean isValid() {
        if (this.date != null && this.url != null && this.newEncrypted && com.aimi.android.common.util.g.c(this.filePath)) {
            return true;
        }
        return false;
    }

    public String toString() {
        String str = this.filePath;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public ImageSearchRecord updateDate(long j) {
        this.date = DateUtil.longToString(j, "yyyy年MM月dd日");
        return this;
    }

    public ImageSearchRecord(String str) {
        this.date = str;
    }

    public String getDate() {
        return this.date;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public String getSourcePath() {
        return this.sourcePath;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isNewEncrypted() {
        return this.newEncrypted;
    }
}
