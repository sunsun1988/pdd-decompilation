package com.xunmeng.pinduoduo.effectservice_cimpl.d;

import android.os.Build;
import android.util.Log;
import com.xunmeng.pinduoduo.effect_plgx.ELogger;
import com.xunmeng.pinduoduo.effect_plgx.External;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private static final String c = g.a("ZipUtils");
    private static final boolean d = com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_service_un_zip_68500", true);

    public static boolean b(String str, String str2, Charset charset) {
        ZipFile zipFile;
        InputStream inputStream;
        FileOutputStream fileOutputStream = null;
        try {
            if (charset == null) {
                zipFile = new ZipFile(new File(str));
            } else if (Build.VERSION.SDK_INT < 24) {
                return false;
            } else {
                zipFile = new ZipFile(new File(str), charset);
            }
            try {
                Enumeration<? extends ZipEntry> entries = zipFile.entries();
                inputStream = null;
                while (entries.hasMoreElements()) {
                    try {
                        try {
                            ZipEntry nextElement = entries.nextElement();
                            String name = nextElement.getName();
                            if (nextElement.isDirectory()) {
                                com.xunmeng.pinduoduo.app_storage.monitor.a.a(new File(str2 + File.separator + name.substring(0, name.length() - 1)), "com.xunmeng.pinduoduo.effectservice_cimpl.d.c_1#b");
                            } else {
                                File file = new File(str2 + File.separator + name);
                                if (!file.exists()) {
                                    File parentFile = file.getParentFile();
                                    if (parentFile != null) {
                                        com.xunmeng.pinduoduo.app_storage.monitor.a.a(parentFile, "com.xunmeng.pinduoduo.effectservice_cimpl.d.c_1#b");
                                    }
                                    StorageApi.a(file, "com.xunmeng.pinduoduo.effectservice_cimpl.d.c_1");
                                }
                                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                                try {
                                    byte[] bArr = new byte[1024];
                                    inputStream = zipFile.getInputStream(nextElement);
                                    while (true) {
                                        int read = inputStream.read(bArr);
                                        if (read == -1) {
                                            break;
                                        }
                                        fileOutputStream2.write(bArr, 0, read);
                                        fileOutputStream2.flush();
                                    }
                                    fileOutputStream2.close();
                                    inputStream.close();
                                    fileOutputStream = fileOutputStream2;
                                } catch (Exception e) {
                                    e = e;
                                    fileOutputStream = fileOutputStream2;
                                    ELogger logger = External.instance.logger();
                                    String str3 = c;
                                    logger.e(str3, "UnZipFolder failed " + Log.getStackTraceString(e));
                                    com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(e, str3);
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Exception e2) {
                                            ELogger logger2 = External.instance.logger();
                                            String str4 = c;
                                            logger2.e(str4, "UnZipFolder close error " + Log.getStackTraceString(e2));
                                            com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(e2, str4);
                                            return false;
                                        }
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (zipFile != null) {
                                        zipFile.close();
                                    }
                                    return false;
                                } catch (Throwable th) {
                                    th = th;
                                    fileOutputStream = fileOutputStream2;
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Exception e3) {
                                            ELogger logger3 = External.instance.logger();
                                            String str5 = c;
                                            logger3.e(str5, "UnZipFolder close error " + Log.getStackTraceString(e3));
                                            com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(e3, str5);
                                            throw th;
                                        }
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (zipFile != null) {
                                        zipFile.close();
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception e5) {
                        ELogger logger4 = External.instance.logger();
                        String str6 = c;
                        logger4.e(str6, "UnZipFolder close error " + Log.getStackTraceString(e5));
                        com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(e5, str6);
                        return true;
                    }
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                zipFile.close();
                return true;
            } catch (Exception e6) {
                e = e6;
                inputStream = null;
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
        } catch (Exception e7) {
            e = e7;
            zipFile = null;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            zipFile = null;
            inputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017e A[Catch: Exception -> 0x017a, TryCatch #6 {Exception -> 0x017a, blocks: (B:77:0x0176, B:81:0x017e, B:83:0x0183), top: B:93:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0183 A[Catch: Exception -> 0x017a, TRY_LEAVE, TryCatch #6 {Exception -> 0x017a, blocks: (B:77:0x0176, B:81:0x017e, B:83:0x0183), top: B:93:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.String r10, java.lang.String r11, java.nio.charset.Charset r12) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.effectservice_cimpl.d.c.a(java.lang.String, java.lang.String, java.nio.charset.Charset):boolean");
    }
}
