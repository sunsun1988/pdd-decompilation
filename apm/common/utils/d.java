package com.xunmeng.pinduoduo.apm.common.utils;

import android.content.Context;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a implements InterfaceC0363d {
        private b c;
        private c d;

        @Override // com.xunmeng.pinduoduo.apm.common.utils.d.InterfaceC0363d
        public boolean a(String str) {
            if (this.d == null) {
                return false;
            }
            b bVar = this.c;
            if (bVar == null || bVar.a(str)) {
                this.d.a(str);
                return true;
            }
            return true;
        }

        public a(b bVar, c cVar) {
            this.c = bVar;
            this.d = cVar;
        }

        public a() {
        }

        @Override // com.xunmeng.pinduoduo.apm.common.utils.d.InterfaceC0363d
        public c b() {
            return this.d;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface b {
        boolean a(String str);
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface c {
        void a(String str);

        Object b();

        String c();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.common.utils.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0363d {
        boolean a(String str);

        c b();
    }

    public static String d(String str) {
        return e(str, false);
    }

    public static String g(Context context, String str) {
        InputStream inputStream = null;
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
        } catch (IOException e) {
            ThrowableExtension.printStackTrace(e);
        }
        try {
            try {
                inputStream = context.getAssets().open(str);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                }
            } catch (Exception e2) {
                ThrowableExtension.printStackTrace(e2);
                if (inputStream != null) {
                    inputStream.close();
                }
            }
            if (inputStream != null) {
                inputStream.close();
            }
            return sb.toString();
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    ThrowableExtension.printStackTrace(e3);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x002e -> B:65:0x0050). Please submit an issue!!! */
    public static long k(File file, File file2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        long j = 0;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (IOException e) {
            ThrowableExtension.printStackTrace(e);
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
                j += read;
            }
            fileOutputStream.flush();
            try {
                fileInputStream.close();
            } catch (IOException e2) {
                ThrowableExtension.printStackTrace(e2);
            }
            fileOutputStream.close();
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            try {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Common.FileUtils", "copy file fail.", th);
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e3) {
                        ThrowableExtension.printStackTrace(e3);
                    }
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                return j;
            } catch (Throwable th4) {
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e4) {
                        ThrowableExtension.printStackTrace(e4);
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e5) {
                        ThrowableExtension.printStackTrace(e5);
                    }
                }
                throw th4;
            }
        }
        return j;
    }

    public static boolean a(byte[] bArr, File file) {
        FileOutputStream fileOutputStream;
        if (bArr != null && file != null) {
            FileOutputStream fileOutputStream2 = null;
            try {
                if (!file.exists()) {
                    File parentFile = file.getParentFile();
                    if (parentFile != null && !parentFile.exists()) {
                        com.xunmeng.pinduoduo.app_storage.monitor.a.a(parentFile, "com.xunmeng.pinduoduo.apm.common.utils.FileUtils#writeBytesToFile");
                    }
                    file.createNewFile();
                }
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
            }
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                fileOutputStream.flush();
                try {
                    fileOutputStream.close();
                } catch (IOException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                try {
                    com.xunmeng.pinduoduo.apm.common.b.h("Papm", "writeBytesToFile fail", th);
                    return false;
                } finally {
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e2) {
                            ThrowableExtension.printStackTrace(e2);
                        }
                    }
                }
            }
        }
        com.xunmeng.pinduoduo.apm.common.b.g("Papm", "writeBytesToFile bytes is empty or file is null.");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public static String e(String str, boolean z) {
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        ?? r1 = 0;
        r1 = 0;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Exception e) {
                e = e;
                bufferedReader = null;
                fileInputStream = null;
            } catch (Throwable th) {
                th = th;
                fileInputStream = null;
            }
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                        if (z) {
                            sb.append("\n");
                        }
                    } catch (Exception e2) {
                        e = e2;
                        com.xunmeng.pinduoduo.apm.common.b.e("Papm.Common.FileUtils", "readStringFromFile error", e);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                ThrowableExtension.printStackTrace(e3);
                            }
                        }
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e4) {
                                ThrowableExtension.printStackTrace(e4);
                            }
                        }
                        return null;
                    }
                }
                String sb2 = sb.toString();
                try {
                    bufferedReader.close();
                } catch (IOException e5) {
                    ThrowableExtension.printStackTrace(e5);
                }
                try {
                    fileInputStream.close();
                } catch (IOException e6) {
                    ThrowableExtension.printStackTrace(e6);
                }
                return sb2;
            } catch (Exception e7) {
                e = e7;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                if (r1 != 0) {
                    try {
                        r1.close();
                    } catch (IOException e8) {
                        ThrowableExtension.printStackTrace(e8);
                    }
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e9) {
                        ThrowableExtension.printStackTrace(e9);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r1 = str;
        }
    }

    public static String f(File file) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[8192];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    messageDigest.update(bArr, 0, read);
                } else {
                    String replace = String.format("%32s", new BigInteger(1, messageDigest.digest()).toString(16)).replace(' ', '0');
                    fileInputStream.close();
                    return replace;
                }
            }
        } catch (Exception unused) {
            return UUID.randomUUID().toString().replace("-", com.pushsdk.a.d);
        }
    }

    public static List<String> h(File file, int i) {
        ArrayList arrayList = new ArrayList();
        m(file, arrayList, i);
        return arrayList;
    }

    public static void i(File file) {
        File[] listFiles;
        if (file == null || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (file2 != null) {
                if (file2.isDirectory()) {
                    i(file2);
                } else {
                    file2.delete();
                }
            }
        }
        file.delete();
    }

    public static void j(File file) {
        if (file != null) {
            try {
                if (!file.isDirectory() && file.exists()) {
                    file.delete();
                }
            } catch (Exception unused) {
                com.xunmeng.pinduoduo.apm.common.b.k("Papm.Common.FileUtils", "deleteFile error!", file);
            }
        }
    }

    public static void l(String str, InterfaceC0363d interfaceC0363d) {
        String readLine;
        if (str != null && interfaceC0363d != null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
                do {
                    readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                } while (interfaceC0363d.a(readLine));
                bufferedReader.close();
                return;
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Common.FileUtils", "forEachLine", th);
                return;
            }
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Common.FileUtils", "forEachLine: param not legal! return!");
    }

    public static boolean b(String str, File file) {
        if (!TextUtils.isEmpty(str) && file != null) {
            return a(str.getBytes(), file);
        }
        com.xunmeng.pinduoduo.apm.common.b.g("Papm", "writeBytesToFile str is empty or file is null.");
        return false;
    }

    public static byte[] c(File file) {
        byte[] bArr = new byte[(int) file.length()];
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            fileInputStream.read(bArr);
            fileInputStream.close();
            return bArr;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    private static void m(File file, List<String> list, int i) {
        if (file.isDirectory() && i > 0) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return;
            }
            for (File file2 : listFiles) {
                if (file2 != null) {
                    m(file2, list, i - 1);
                }
            }
            return;
        }
        list.add(com.xunmeng.pinduoduo.aop_defensor.l.H(file));
    }
}
