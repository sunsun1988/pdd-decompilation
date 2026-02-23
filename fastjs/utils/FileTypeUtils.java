package com.xunmeng.pinduoduo.fastjs.utils;

import android.text.TextUtils;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FileTypeUtils {
    public static String c(String str) {
        int n;
        if (str == null || (n = com.xunmeng.pinduoduo.aop_defensor.l.n(str, 46)) == -1 || n < com.xunmeng.pinduoduo.aop_defensor.l.o(str, File.separator)) {
            return null;
        }
        String b = com.xunmeng.pinduoduo.aop_defensor.i.b(str, n + 1, com.xunmeng.pinduoduo.aop_defensor.l.m(str));
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        return b.toLowerCase();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public enum FileType {
        html("text/html"),
        js("application/javascript"),
        css("text/css"),
        json("text/json"),
        png("image/png", true),
        jpg("image/jpeg", true),
        jpeg("image/jpeg", true),
        webp("image/webp", true),
        ico("image/ico", true),
        bmp("image/bmp", true),
        gif("image/gif", true),
        nil(com.pushsdk.a.d, false);
        
        public boolean img;
        public String mimeType;

        FileType(String str) {
            this.mimeType = str;
        }

        FileType(String str, boolean z) {
            this.mimeType = str;
            this.img = z;
        }

        public boolean isImg() {
            return this.img;
        }
    }

    public static FileType b(String str) {
        FileType[] values;
        if (str == null) {
            return FileType.nil;
        }
        for (FileType fileType : FileType.values()) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, fileType.name())) {
                return fileType;
            }
        }
        return FileType.nil;
    }

    public static FileType a(String str) {
        return b(c(str));
    }
}
