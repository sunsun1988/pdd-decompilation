package com.xunmeng.pinduoduo.sensitive_api.d;

import com.xunmeng.core.log.Logger;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static Process a(String str, String str2) throws IOException {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074MU\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        com.xunmeng.pinduoduo.sensitive_api.d.a.a.a("PddExecutor.exec", str2, str);
        return Runtime.getRuntime().exec(str);
    }

    public static Process b(String str, String[] strArr, String str2) throws IOException {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074MU\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        com.xunmeng.pinduoduo.sensitive_api.d.a.a.a("PddExecutor.exec-1", str2, str + " " + j(strArr));
        return Runtime.getRuntime().exec(str, strArr);
    }

    public static Process c(String str, String[] strArr, File file, String str2) throws IOException {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074MU\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        com.xunmeng.pinduoduo.sensitive_api.d.a.a.a("PddExecutor.exec-2", str2, str + " " + i(strArr, file));
        return Runtime.getRuntime().exec(str, strArr, file);
    }

    public static Process d(String[] strArr, String str) throws IOException {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Nn\u0005\u0007%s", "0", str);
        com.xunmeng.pinduoduo.sensitive_api.d.a.a.b("PddExecutor.exec-3", str, strArr, com.pushsdk.a.d);
        return Runtime.getRuntime().exec(strArr);
    }

    public static Process e(String[] strArr, String[] strArr2, File file, String str) throws IOException {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Nn\u0005\u0007%s", "0", str);
        com.xunmeng.pinduoduo.sensitive_api.d.a.a.b("PddExecutor.exec-5", str, strArr, i(strArr2, file));
        return Runtime.getRuntime().exec(strArr, strArr2, file);
    }

    public static ProcessBuilder f(List<String> list, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074NF\u0005\u0007%s", "0", str);
        com.xunmeng.pinduoduo.sensitive_api.d.a.a.c(com.xunmeng.pinduoduo.sensitive_api.d.a.a.d(str, "PddExecutor.createProcessBuilder"));
        return new ProcessBuilder(list);
    }

    public static ProcessBuilder g(String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074NP\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        com.xunmeng.pinduoduo.sensitive_api.d.a.a.c(com.xunmeng.pinduoduo.sensitive_api.d.a.a.d(str2, "PddExecutor.createProcessBuilder-1"));
        return new ProcessBuilder(str);
    }

    public static ProcessBuilder h(String str, String str2, String str3) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074NQ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, str3);
        com.xunmeng.pinduoduo.sensitive_api.d.a.a.c(com.xunmeng.pinduoduo.sensitive_api.d.a.a.d(str3, "PddExecutor.createProcessBuilder-2"));
        return new ProcessBuilder(str, str2);
    }

    private static String i(String[] strArr, File file) {
        StringBuilder sb = new StringBuilder();
        String str = " ";
        if (strArr != null && strArr.length > 0) {
            for (String str2 : strArr) {
                sb.append(" ");
                sb.append(str2);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j(strArr));
        sb2.append(" ");
        if (file != null) {
            str = file.getPath();
        }
        sb2.append(str);
        return sb2.toString();
    }

    private static String j(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                sb.append(" ");
                sb.append(str);
            }
        }
        return sb.toString();
    }
}
