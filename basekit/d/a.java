package com.xunmeng.pinduoduo.basekit.d;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.util.g;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static String b(Context context, String str) {
        BufferedReader bufferedReader = null;
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    } catch (Exception e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        Logger.e("FileUtils", e);
                        g.d(bufferedReader);
                        return sb.toString();
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        g.d(bufferedReader);
                        throw th;
                    }
                }
                g.d(bufferedReader2);
            } catch (Exception e2) {
                e = e2;
            }
            return sb.toString();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String a(String str) {
        Exception e;
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str)));
            while (true) {
                try {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        g.d(bufferedReader2);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    Logger.e("FileUtils", e);
                    g.d(bufferedReader);
                    return sb.toString();
                }
            }
        } catch (Exception e3) {
            e = e3;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            g.d(bufferedReader2);
            throw th;
        }
        g.d(bufferedReader);
        return sb.toString();
    }

    public static boolean d(File file) {
        if (file != null && l.G(file)) {
            return true;
        }
        return false;
    }

    public static boolean e(File file) {
        if (file != null && file.isFile()) {
            return true;
        }
        return false;
    }

    public static boolean f(File file) {
        if (file != null && file.length() > 0) {
            return true;
        }
        return false;
    }

    public static boolean c(File file) {
        if (d(file) && e(file) && f(file)) {
            return true;
        }
        return false;
    }
}
