package com.xunmeng.pinduoduo.common.upload.c;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.log.Logger;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {
    private static final Map<String, String> e;

    static {
        HashMap hashMap = new HashMap();
        e = hashMap;
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "jpg", "image/jpeg");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "jpeg", "image/jpeg");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "png", "image/png");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "gif", "image/gif");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "bmp", "image/bmp");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "txt", "text/plain");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "aac", "audio/aac");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "amr", "audio/amr");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mp4", "video/mp4");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "json", "application/json");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pdf", "application/pdf");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "zip", "application/zip");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rar", "application/x-rar");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "7z", "application/x-7z-compressed");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mp3", "audio/mp3");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "asf", "video/x-ms-asf");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "asx", "video/x-ms-asf");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "avi", "video/avi");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IVF", "video/x-ivf");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "m1v", "video/x-mpeg");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "m2v", "video/x-mpeg");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "m4e", "video/mpeg4");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "movie", "video/x-sgi-movie");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mp2v", "video/mpeg");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mpa", "video/x-mpg");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mpe", "video/x-mpeg");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mpeg", "video/mpg");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mpg", "video/mpg");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mps", "video/x-mpeg");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mpv", "video/mpg");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mpv2", "video/mpeg");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rv", "video/vnd.rn-realvideo");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "wm", "video/x-ms-wm");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "wmv", "video/x-ms-wmv");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "wmx", "video/x-ms-wmx");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "wvx", "video/x-ms-wvx");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "qt", "video/quicktime");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mov", "video/quicktime");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "flv", "video/x-flv");
    }

    public static String c(byte[] bArr) {
        int i;
        if (bArr.length > 0) {
            try {
                int length = bArr.length;
                if (length >= 2) {
                    i = (((bArr[0] & 255) | 0) << 8) | (bArr[1] & 255);
                    Logger.logD("Galerie.Upload.MediaTypeHelper", "currentCheckNum:" + i, "0");
                    if (i == 65496) {
                        return "image/jpeg";
                    }
                    if (i == 16973) {
                        return "image/bmp";
                    }
                } else {
                    i = 0;
                }
                if (length >= 4) {
                    int i2 = bArr[2] & 255;
                    i = (bArr[3] & 255) | ((i2 | (i << 8)) << 8);
                    Logger.logD("Galerie.Upload.MediaTypeHelper", "currentCheckNum:" + i, "0");
                    if (i == -1991225785) {
                        return "image/png";
                    }
                }
                if (length >= 6 && i == 1195984440) {
                    int i3 = (bArr[5] & 255) | (((bArr[4] & 255) | 0) << 8);
                    Logger.logI("Galerie.Upload.MediaTypeHelper", "checkNumTemp:" + i3, "0");
                    if (i3 == 14177 || i3 == 14689) {
                        return "image/gif";
                    }
                }
                Logger.logI("Galerie.Upload.MediaTypeHelper", "cannot find mediaType, currentCheckNum:" + i, "0");
            } catch (Exception e2) {
                Logger.logE("Galerie.Upload.MediaTypeHelper", "inputStream error:" + e2, "0");
                return null;
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073e0", "0");
        }
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0034: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:11:0x0034 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String d(java.lang.String r7) {
        /*
            java.lang.String r0 = "Galerie.Upload.MediaTypeHelper"
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            r2 = 0
            java.lang.String r3 = "0"
            if (r1 != 0) goto L5c
            r1 = 6
            byte[] r1 = new byte[r1]
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            int r7 = r4.read(r1)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            r5.<init>()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            java.lang.String r6 = "inputStream read length:"
            r5.append(r6)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            r5.append(r7)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            java.lang.String r7 = r5.toString()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            com.xunmeng.core.log.Logger.logD(r0, r7, r3)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            r4.close()     // Catch: java.lang.Exception -> L2e
        L2e:
            java.lang.String r7 = c(r1)
            return r7
        L33:
            r7 = move-exception
            r2 = r4
            goto L56
        L36:
            r7 = move-exception
            goto L3c
        L38:
            r7 = move-exception
            goto L56
        L3a:
            r7 = move-exception
            r4 = r2
        L3c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L33
            r1.<init>()     // Catch: java.lang.Throwable -> L33
            java.lang.String r5 = "inputStream error:"
            r1.append(r5)     // Catch: java.lang.Throwable -> L33
            r1.append(r7)     // Catch: java.lang.Throwable -> L33
            java.lang.String r7 = r1.toString()     // Catch: java.lang.Throwable -> L33
            com.xunmeng.core.log.Logger.logE(r0, r7, r3)     // Catch: java.lang.Throwable -> L33
            if (r4 == 0) goto L55
            r4.close()     // Catch: java.lang.Exception -> L55
        L55:
            return r2
        L56:
            if (r2 == 0) goto L5b
            r2.close()     // Catch: java.lang.Exception -> L5b
        L5b:
            throw r7
        L5c:
            java.lang.String r7 = ""
            java.lang.String r0 = "\u0005\u00073ev"
            com.xunmeng.core.log.Logger.logI(r7, r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.upload.c.i.d(java.lang.String):java.lang.String");
    }

    public static String a(String str) {
        int o;
        if (!TextUtils.isEmpty(str) && (o = com.xunmeng.pinduoduo.aop_defensor.l.o(str, ".")) != -1 && o < com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1) {
            String a2 = com.xunmeng.pinduoduo.aop_defensor.i.a(str, o + 1);
            Map<String, String> map = e;
            if (map.containsKey(a2)) {
                String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, a2);
                Logger.logI("Galerie.Upload.MediaTypeHelper", "mediaTypeHelper:" + str2, "0");
                return str2;
            }
        }
        return TitanApiRequest.OCTET_STREAM;
    }

    public static String b(String str) {
        int o;
        if (!TextUtils.isEmpty(str) && (o = com.xunmeng.pinduoduo.aop_defensor.l.o(str, ".")) != -1 && o < com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1) {
            String a2 = com.xunmeng.pinduoduo.aop_defensor.i.a(str, o + 1);
            Map<String, String> map = e;
            if (map.containsKey(a2)) {
                String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, a2);
                Logger.logI("Galerie.Upload.MediaTypeHelper", "mediaTypeHelper:" + str2, "0");
                return str2;
            }
        }
        return "image/jpeg";
    }
}
