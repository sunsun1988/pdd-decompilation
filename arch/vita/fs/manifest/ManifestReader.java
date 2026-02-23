package com.xunmeng.pinduoduo.arch.vita.fs.manifest;

import com.xunmeng.core.log.Logger;
import java.io.File;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ManifestReader {
    public static Set<String> a(File file, String str, String str2) {
        if (file == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072xg", "0");
            return new HashSet(0);
        }
        Set<String> b = b(file, str, str2);
        if (b == null) {
            return new HashSet(0);
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf A[Catch: all -> 0x0170, TryCatch #1 {all -> 0x0170, blocks: (B:4:0x0025, B:6:0x002b, B:8:0x0037, B:10:0x003d, B:12:0x0049, B:14:0x004f, B:17:0x0057, B:21:0x0067, B:22:0x006b, B:42:0x00b8, B:55:0x00ea, B:57:0x00fd, B:59:0x0103, B:45:0x00bf, B:48:0x00c6, B:51:0x00cd, B:53:0x00d1, B:29:0x0085, B:30:0x0096, B:33:0x009a, B:34:0x00ab), top: B:69:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fd A[Catch: all -> 0x0170, TryCatch #1 {all -> 0x0170, blocks: (B:4:0x0025, B:6:0x002b, B:8:0x0037, B:10:0x003d, B:12:0x0049, B:14:0x004f, B:17:0x0057, B:21:0x0067, B:22:0x006b, B:42:0x00b8, B:55:0x00ea, B:57:0x00fd, B:59:0x0103, B:45:0x00bf, B:48:0x00c6, B:51:0x00cd, B:53:0x00d1, B:29:0x0085, B:30:0x0096, B:33:0x009a, B:34:0x00ab), top: B:69:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0102  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.HashSet, java.util.Set, java.util.Set<java.lang.String>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.Set<java.lang.String> b(java.io.File r13, java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.arch.vita.fs.manifest.ManifestReader.b(java.io.File, java.lang.String, java.lang.String):java.util.Set");
    }

    private static ManifestParseException c(String str, String str2) {
        ManifestParseException manifestParseException = new ManifestParseException(str);
        manifestParseException.mark = str2;
        return manifestParseException;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class ManifestParseException extends Exception {
        public String compUniqueName;
        public String compVersion;
        public File manifestFile;
        public String mark;

        public ManifestParseException(String str) {
            super(str);
        }
    }
}
