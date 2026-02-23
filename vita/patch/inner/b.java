package com.xunmeng.pinduoduo.vita.patch.inner;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.Gson;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.vita.patch.b.c;
import com.xunmeng.pinduoduo.vita.patch.b.d;
import com.xunmeng.pinduoduo.vita.patch.exception.IllegalZipFormatException;
import com.xunmeng.pinduoduo.vita.patch.exception.VitaPatchIOException;
import com.xunmeng.pinduoduo.vita.patch.exception.VitaPatchSecureException;
import com.xunmeng.pinduoduo.vita.patch.exception.ZipPatchException;
import com.xunmeng.pinduoduo.vita.patch.inner.Md5Checker;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import xmg.mobilebase.sevenfaith.lzma.CorruptedInputException;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private String e;
    private final com.xunmeng.pinduoduo.vita.patch.inner.a h;
    private com.xunmeng.pinduoduo.vita.patch.a.a i;
    private long f = -1;
    private Md5Checker g = null;
    private final Map<String, Md5Checker.Md5Pack> j = new HashMap();

    private File n(InputStream inputStream, InputStream inputStream2, InputStream inputStream3, String str, String str2, String str3, int i) throws IOException, ZipPatchException {
        String str4;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        Md5Checker.Md5Pack md5Pack;
        if (str.endsWith(".diff")) {
            a aVar = new a(str);
            if (l.R(com.pushsdk.a.d, aVar.b)) {
                str4 = str3 + File.separator + aVar.e;
            } else {
                str4 = str3 + File.separator + aVar.b + File.separator + aVar.e;
            }
            File file = new File(str4);
            FileOutputStream fileOutputStream2 = null;
            if (this.g != null && l.G(file)) {
                try {
                    if (str4.endsWith(".new")) {
                        if (com.pushsdk.a.d.equals(aVar.b)) {
                            str4 = aVar.e;
                        } else {
                            str4 = aVar.b + File.separator + aVar.e;
                        }
                    }
                    if (this.g.md5PackMap != null) {
                        md5Pack = (Md5Checker.Md5Pack) l.h(this.g.md5PackMap, str4);
                    } else {
                        md5Pack = null;
                    }
                    if (md5Pack != null && md5Pack.length == file.length() && c.e(md5Pack.md5, com.xunmeng.pinduoduo.vita.patch.b.b.f(file))) {
                        if (!AbTest.instance().isFlowControl("ab_vita_patch_skip_old_file_5890", true)) {
                            return null;
                        }
                        return file;
                    }
                } catch (Throwable th) {
                    ThrowableExtension.printStackTrace(th);
                }
            }
            File file2 = new File(str2 + File.separator + aVar.b + File.separator + aVar.d);
            if (l.G(file2)) {
                this.f = file2.length();
                try {
                    if (!l.G(file)) {
                        xmg.mobilebase.sevenfaith.b.a.b(file);
                    }
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        fileInputStream = new FileInputStream(file2);
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = null;
                }
                try {
                    xmg.mobilebase.b.a.b(fileInputStream, inputStream, inputStream2, inputStream3, fileOutputStream, file2);
                    c.a(fileOutputStream);
                    c.a(fileInputStream);
                    return file;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream2 = fileOutputStream;
                    c.a(fileOutputStream2);
                    c.a(fileInputStream);
                    throw th;
                }
            }
            this.f = 0L;
            throw new FileNotFoundException();
        }
        File file3 = new File(str3 + File.separator + str);
        m(inputStream, file3);
        return file3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f25237a;
        String b;
        String c;
        String d;
        String e;

        a(String str) {
            if (!d.b(str) && str.endsWith(".diff")) {
                this.f25237a = i.a(str, l.o(str, File.separator) + 1);
                this.b = com.pushsdk.a.d;
                if (l.o(str, File.separator) >= 0) {
                    this.b = i.b(str, 0, l.o(str, File.separator));
                }
                String str2 = this.f25237a;
                String b = i.b(str2, 0, l.o(str2, "."));
                this.c = b;
                this.d = i.b(b, 0, l.m(b) / 2);
                String str3 = this.c;
                this.e = i.a(str3, (l.m(str3) / 2) + 1);
            }
        }
    }

    private InputStream k(File file, int i, String str) throws FileNotFoundException, VitaPatchSecureException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        if (i == 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075ye", "0");
            try {
                long currentTimeMillis = System.currentTimeMillis();
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                byte[] d = this.h.d(str);
                if (d != null && d.length > 0) {
                    cipher.init(2, new SecretKeySpec(Arrays.copyOfRange(d, 0, 16), "AES"), new IvParameterSpec(new byte[16]));
                    CipherInputStream cipherInputStream = new CipherInputStream(bufferedInputStream, cipher);
                    com.xunmeng.pinduoduo.vita.patch.a.a aVar = this.i;
                    if (aVar != null) {
                        aVar.b(System.currentTimeMillis() - currentTimeMillis);
                    }
                    return cipherInputStream;
                }
                throw new VitaPatchSecureException("Empty normalSecureKey");
            } catch (Exception e) {
                Logger.e("Vita.Patcher", h.h("buildInput failed, IOException %s", l.s(e)), e);
                throw new VitaPatchSecureException(l.s(e));
            }
        }
        return bufferedInputStream;
    }

    private void l(File file, String str) throws IOException {
        String str2;
        Md5Checker.Md5Pack md5Pack;
        if (file == null) {
            return;
        }
        if (file.getName().endsWith(".md5checker")) {
            Md5Checker md5Checker = (Md5Checker) c.b(new Gson(), com.xunmeng.pinduoduo.vita.patch.b.a.a(file), Md5Checker.class);
            if (md5Checker != null) {
                this.g = md5Checker;
            }
        }
        if (str.endsWith(".diff")) {
            a aVar = new a(str);
            if (c.e(aVar.d, aVar.e)) {
                if (c.d(aVar.b)) {
                    str2 = aVar.e;
                } else {
                    str2 = aVar.b + File.separator + aVar.e;
                }
                Map<String, Md5Checker.Md5Pack> map = this.j;
                Md5Checker md5Checker2 = this.g;
                if (md5Checker2 != null && md5Checker2.md5PackMap != null) {
                    md5Pack = (Md5Checker.Md5Pack) l.h(this.g.md5PackMap, str2);
                } else {
                    md5Pack = null;
                }
                l.I(map, str2, md5Pack);
            }
        }
    }

    private void m(InputStream inputStream, File file) throws IOException {
        FileOutputStream fileOutputStream;
        if (inputStream != null && file != null) {
            String str = l.H(file) + ".temp";
            File file2 = new File(str);
            if (!l.G(file2) || StorageApi.a.a(file2, "com.xunmeng.pinduoduo.vita.patch.inner.a_0")) {
                FileOutputStream fileOutputStream2 = null;
                try {
                    File file3 = new File(str);
                    if (!l.G(file3)) {
                        xmg.mobilebase.sevenfaith.b.a.b(file3);
                    }
                    fileOutputStream = new FileOutputStream(file3);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                    fileOutputStream.flush();
                    xmg.mobilebase.sevenfaith.b.a.a(fileOutputStream);
                    if (l.G(file2)) {
                        if (l.G(file) && file.length() > 0) {
                            if (StorageApi.a.a(file, "com.xunmeng.pinduoduo.vita.patch.inner.a_0")) {
                                StorageApi.b(file2, file, "com.xunmeng.pinduoduo.vita.patch.inner.a_0");
                                return;
                            }
                            return;
                        }
                        StorageApi.b(file2, file, "com.xunmeng.pinduoduo.vita.patch.inner.a_0");
                        return;
                    }
                    throw new IOException("Fail to write patched temp file");
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    xmg.mobilebase.sevenfaith.b.a.a(fileOutputStream2);
                    throw th;
                }
            }
            return;
        }
        throw new IOException("in or newFile is null");
    }

    public void b(String str, String str2, String str3, int i, String str4) throws VitaPatchIOException, FileNotFoundException, IllegalZipFormatException, VitaPatchSecureException, ZipPatchException {
        xmg.mobilebase.sevenfaith.b bVar;
        xmg.mobilebase.sevenfaith.b bVar2;
        IOException iOException;
        Object obj;
        File file = new File(str2);
        if (l.G(file) && file.length() > 0) {
            if (str != null && str3 != null) {
                xmg.mobilebase.sevenfaith.b bVar3 = null;
                try {
                    try {
                        try {
                            xmg.mobilebase.sevenfaith.b bVar4 = new xmg.mobilebase.sevenfaith.b(k(file, i, str4));
                            try {
                                xmg.mobilebase.sevenfaith.b bVar5 = new xmg.mobilebase.sevenfaith.b(k(file, i, str4));
                                try {
                                    xmg.mobilebase.sevenfaith.b bVar6 = new xmg.mobilebase.sevenfaith.b(k(file, i, str4));
                                    try {
                                        long currentTimeMillis = System.currentTimeMillis();
                                        while (true) {
                                            xmg.mobilebase.sevenfaith.c a2 = bVar4.a();
                                            if (a2 == null) {
                                                break;
                                            }
                                            String b = a2.b();
                                            if (!a2.c() && !b.contains("../")) {
                                                bVar5.a();
                                                bVar6.a();
                                                this.e = b;
                                                xmg.mobilebase.sevenfaith.b bVar7 = bVar6;
                                                xmg.mobilebase.sevenfaith.b bVar8 = bVar5;
                                                try {
                                                    l(n(bVar4, bVar5, bVar6, b, str, str3, i), b);
                                                    bVar6 = bVar7;
                                                    bVar5 = bVar8;
                                                } catch (ZipPatchException e) {
                                                    e = e;
                                                    Logger.e("Vita.Patcher", h.h("applyZipPatch failed, ZipPatchException %s", e.getMessage()), e);
                                                    e.setFileInfo(this.e, this.f);
                                                    throw e;
                                                } catch (CorruptedInputException e2) {
                                                    e = e2;
                                                    Logger.e("Vita.Patcher", h.h("applyZipPatch failed, CorruptedInputException %s", e.getMessage()), e);
                                                    throw new IllegalZipFormatException();
                                                } catch (IOException e3) {
                                                    e = e3;
                                                    iOException = e;
                                                    Logger.e("Vita.Patcher", h.h("applyZipPatch failed, IOException %s", iOException.getMessage()), iOException);
                                                    throw new VitaPatchIOException(iOException, this.e, this.f, i, str4);
                                                }
                                            }
                                        }
                                        xmg.mobilebase.sevenfaith.b bVar9 = bVar6;
                                        xmg.mobilebase.sevenfaith.b bVar10 = bVar5;
                                        com.xunmeng.pinduoduo.vita.patch.a.a aVar = this.i;
                                        if (aVar != null) {
                                            aVar.c(System.currentTimeMillis() - currentTimeMillis);
                                        }
                                        c.a(bVar4);
                                        c.a(bVar10);
                                        c.a(bVar9);
                                    } catch (ZipPatchException e4) {
                                        e = e4;
                                    } catch (CorruptedInputException e5) {
                                        e = e5;
                                    } catch (IOException e6) {
                                        e = e6;
                                    } catch (Throwable th) {
                                        th = th;
                                        bVar2 = bVar6;
                                        bVar = bVar5;
                                        bVar3 = bVar4;
                                        c.a(bVar3);
                                        c.a(bVar);
                                        c.a(bVar2);
                                        throw th;
                                    }
                                } catch (ZipPatchException e7) {
                                    e = e7;
                                } catch (CorruptedInputException e8) {
                                    e = e8;
                                } catch (IOException e9) {
                                    iOException = e9;
                                } catch (Throwable th2) {
                                    th = th2;
                                    bVar = bVar5;
                                    bVar2 = null;
                                }
                            } catch (ZipPatchException e10) {
                                e = e10;
                            } catch (CorruptedInputException e11) {
                                e = e11;
                            } catch (IOException e12) {
                                iOException = e12;
                                obj = null;
                                Logger.e("Vita.Patcher", h.h("applyZipPatch failed, IOException %s", iOException.getMessage()), iOException);
                                throw new VitaPatchIOException(iOException, this.e, this.f, i, str4);
                            } catch (Throwable th3) {
                                th = th3;
                                bVar2 = null;
                                bVar = null;
                            }
                        } catch (ZipPatchException e13) {
                            e = e13;
                        } catch (CorruptedInputException e14) {
                            e = e14;
                        } catch (IOException e15) {
                            iOException = e15;
                            obj = null;
                        } catch (Throwable th4) {
                            th = th4;
                            bVar2 = null;
                            bVar = null;
                            c.a(bVar3);
                            c.a(bVar);
                            c.a(bVar2);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } else {
                throw new IllegalArgumentException("oldPath or newPath can not be null");
            }
        } else {
            throw new FileNotFoundException("7z diff not found");
        }
    }

    public void c(String str, String str2, String str3, int i, String str4) throws VitaPatchIOException, FileNotFoundException, VitaPatchSecureException, ZipPatchException {
        ZipInputStream zipInputStream;
        ZipInputStream zipInputStream2;
        int i2;
        IOException iOException;
        ZipInputStream zipInputStream3;
        ZipInputStream zipInputStream4;
        File file = new File(str2);
        if (l.G(file) && file.length() > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            ZipInputStream zipInputStream5 = null;
            try {
                try {
                    ZipInputStream zipInputStream6 = new ZipInputStream(k(file, i, str4));
                    try {
                        ZipInputStream zipInputStream7 = new ZipInputStream(k(file, i, str4));
                        try {
                            ZipInputStream zipInputStream8 = new ZipInputStream(k(file, i, str4));
                            while (true) {
                                try {
                                    ZipEntry nextEntry = zipInputStream6.getNextEntry();
                                    if (nextEntry == null) {
                                        break;
                                    }
                                    String name = nextEntry.getName();
                                    if (!nextEntry.isDirectory() && !name.contains("../")) {
                                        zipInputStream7.getNextEntry();
                                        zipInputStream8.getNextEntry();
                                        this.e = name;
                                        zipInputStream = zipInputStream8;
                                        zipInputStream2 = zipInputStream7;
                                        zipInputStream4 = zipInputStream6;
                                        i2 = 1;
                                        try {
                                            l(n(zipInputStream6, zipInputStream7, zipInputStream8, name, str, str3, i), name);
                                            zipInputStream8 = zipInputStream;
                                            zipInputStream7 = zipInputStream2;
                                            zipInputStream6 = zipInputStream4;
                                        } catch (ZipPatchException e) {
                                            e = e;
                                            zipInputStream5 = zipInputStream4;
                                            try {
                                                Object[] objArr = new Object[i2];
                                                objArr[0] = e.getMessage();
                                                Logger.e("Vita.Patcher", h.h("applyZipPatchMemOpt failed, ZipPatchException %s", objArr), e);
                                                e.setFileInfo(this.e, this.f);
                                                throw e;
                                            } catch (Throwable th) {
                                                th = th;
                                                c.a(zipInputStream5);
                                                c.a(zipInputStream2);
                                                c.a(zipInputStream);
                                                throw th;
                                            }
                                        } catch (IOException e2) {
                                            e = e2;
                                            iOException = e;
                                            Object[] objArr2 = new Object[i2];
                                            objArr2[0] = iOException.getMessage();
                                            Logger.e("Vita.Patcher", h.h("applyZipPatchMemOpt failed, ZipPatchException %s", objArr2), iOException);
                                            throw new VitaPatchIOException(iOException, this.e, this.f, i, str4);
                                        }
                                    }
                                } catch (ZipPatchException e3) {
                                    e = e3;
                                    zipInputStream = zipInputStream8;
                                    zipInputStream2 = zipInputStream7;
                                    zipInputStream4 = zipInputStream6;
                                    i2 = 1;
                                } catch (IOException e4) {
                                    e = e4;
                                    i2 = 1;
                                } catch (Throwable th2) {
                                    th = th2;
                                    zipInputStream = zipInputStream8;
                                    zipInputStream2 = zipInputStream7;
                                    zipInputStream3 = zipInputStream6;
                                    zipInputStream5 = zipInputStream3;
                                    c.a(zipInputStream5);
                                    c.a(zipInputStream2);
                                    c.a(zipInputStream);
                                    throw th;
                                }
                            }
                            zipInputStream = zipInputStream8;
                            zipInputStream2 = zipInputStream7;
                            zipInputStream4 = zipInputStream6;
                            i2 = 1;
                            com.xunmeng.pinduoduo.vita.patch.a.a aVar = this.i;
                            if (aVar != null) {
                                aVar.c(System.currentTimeMillis() - currentTimeMillis);
                            }
                            c.a(zipInputStream4);
                            c.a(zipInputStream2);
                            c.a(zipInputStream);
                        } catch (ZipPatchException e5) {
                            e = e5;
                            zipInputStream2 = zipInputStream7;
                            zipInputStream4 = zipInputStream6;
                            i2 = 1;
                            zipInputStream = null;
                        } catch (IOException e6) {
                            i2 = 1;
                            iOException = e6;
                        } catch (Throwable th3) {
                            th = th3;
                            zipInputStream2 = zipInputStream7;
                            zipInputStream3 = zipInputStream6;
                            zipInputStream = null;
                        }
                    } catch (ZipPatchException e7) {
                        e = e7;
                        zipInputStream4 = zipInputStream6;
                        i2 = 1;
                        zipInputStream = null;
                        zipInputStream2 = null;
                    } catch (IOException e8) {
                        i2 = 1;
                        iOException = e8;
                    } catch (Throwable th4) {
                        th = th4;
                        zipInputStream3 = zipInputStream6;
                        zipInputStream = null;
                        zipInputStream2 = null;
                    }
                } catch (ZipPatchException e9) {
                    e = e9;
                    i2 = 1;
                    zipInputStream = null;
                    zipInputStream2 = null;
                } catch (IOException e10) {
                    i2 = 1;
                    iOException = e10;
                } catch (Throwable th5) {
                    th = th5;
                    zipInputStream = null;
                    zipInputStream2 = null;
                    c.a(zipInputStream5);
                    c.a(zipInputStream2);
                    c.a(zipInputStream);
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } else {
            throw new FileNotFoundException("zip diff not found");
        }
    }

    public void d(String str, String str2, String str3, int i, String str4) throws VitaPatchIOException, FileNotFoundException, IllegalZipFormatException, VitaPatchSecureException, ZipPatchException {
        xmg.mobilebase.brotli.d dVar;
        xmg.mobilebase.brotli.d dVar2;
        IOException iOException;
        Object obj;
        File file = new File(str2);
        if (l.G(file) && file.length() > 0) {
            if (str != null && str3 != null) {
                xmg.mobilebase.brotli.d dVar3 = null;
                try {
                    try {
                        try {
                            xmg.mobilebase.brotli.d dVar4 = new xmg.mobilebase.brotli.d(k(file, i, str4));
                            try {
                                xmg.mobilebase.brotli.d dVar5 = new xmg.mobilebase.brotli.d(k(file, i, str4));
                                try {
                                    xmg.mobilebase.brotli.d dVar6 = new xmg.mobilebase.brotli.d(k(file, i, str4));
                                    try {
                                        long currentTimeMillis = System.currentTimeMillis();
                                        while (true) {
                                            xmg.mobilebase.brotli.c a2 = dVar4.a();
                                            if (a2 == null) {
                                                break;
                                            }
                                            String a3 = a2.a();
                                            dVar5.a();
                                            dVar6.a();
                                            if (!a2.b() && !a3.contains("../")) {
                                                this.e = a3;
                                                xmg.mobilebase.brotli.d dVar7 = dVar6;
                                                xmg.mobilebase.brotli.d dVar8 = dVar5;
                                                try {
                                                    l(n(dVar4, dVar5, dVar6, a3, str, str3, i), a3);
                                                    dVar6 = dVar7;
                                                    dVar5 = dVar8;
                                                } catch (ZipPatchException e) {
                                                    e = e;
                                                    Logger.e("Vita.Patcher", h.h("applyBrPatchMemOpt failed, ZipPatchException %s", e.getMessage()), e);
                                                    e.setFileInfo(this.e, this.f);
                                                    throw e;
                                                } catch (CorruptedInputException e2) {
                                                    e = e2;
                                                    Logger.e("Vita.Patcher", h.h("applyBrPatchMemOpt failed, CorruptedInputException %s", e.getMessage()), e);
                                                    throw new IllegalZipFormatException();
                                                } catch (IOException e3) {
                                                    e = e3;
                                                    iOException = e;
                                                    Logger.e("Vita.Patcher", h.h("applyBrPatchMemOpt failed, IOException %s", iOException.getMessage()), iOException);
                                                    throw new VitaPatchIOException(iOException, this.e, this.f, i, str4);
                                                }
                                            }
                                        }
                                        xmg.mobilebase.brotli.d dVar9 = dVar6;
                                        xmg.mobilebase.brotli.d dVar10 = dVar5;
                                        com.xunmeng.pinduoduo.vita.patch.a.a aVar = this.i;
                                        if (aVar != null) {
                                            aVar.c(System.currentTimeMillis() - currentTimeMillis);
                                        }
                                        c.a(dVar4);
                                        c.a(dVar10);
                                        c.a(dVar9);
                                    } catch (ZipPatchException e4) {
                                        e = e4;
                                    } catch (CorruptedInputException e5) {
                                        e = e5;
                                    } catch (IOException e6) {
                                        e = e6;
                                    } catch (Throwable th) {
                                        th = th;
                                        dVar2 = dVar6;
                                        dVar = dVar5;
                                        dVar3 = dVar4;
                                        c.a(dVar3);
                                        c.a(dVar);
                                        c.a(dVar2);
                                        throw th;
                                    }
                                } catch (ZipPatchException e7) {
                                    e = e7;
                                } catch (CorruptedInputException e8) {
                                    e = e8;
                                } catch (IOException e9) {
                                    iOException = e9;
                                } catch (Throwable th2) {
                                    th = th2;
                                    dVar = dVar5;
                                    dVar2 = null;
                                }
                            } catch (ZipPatchException e10) {
                                e = e10;
                            } catch (CorruptedInputException e11) {
                                e = e11;
                            } catch (IOException e12) {
                                iOException = e12;
                                obj = null;
                                Logger.e("Vita.Patcher", h.h("applyBrPatchMemOpt failed, IOException %s", iOException.getMessage()), iOException);
                                throw new VitaPatchIOException(iOException, this.e, this.f, i, str4);
                            } catch (Throwable th3) {
                                th = th3;
                                dVar2 = null;
                                dVar = null;
                            }
                        } catch (ZipPatchException e13) {
                            e = e13;
                        } catch (CorruptedInputException e14) {
                            e = e14;
                        } catch (IOException e15) {
                            iOException = e15;
                            obj = null;
                        } catch (Throwable th4) {
                            th = th4;
                            dVar2 = null;
                            dVar = null;
                            c.a(dVar3);
                            c.a(dVar);
                            c.a(dVar2);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } else {
                throw new IllegalArgumentException("oldPath or newPath can not be null");
            }
        } else {
            throw new FileNotFoundException("br diff not found");
        }
    }

    public b(com.xunmeng.pinduoduo.vita.patch.inner.a aVar) {
        this.h = aVar;
    }

    public void a(com.xunmeng.pinduoduo.vita.patch.a.a aVar) {
        this.i = aVar;
    }
}
