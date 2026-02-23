package com.xunmeng.pinduoduo.sensitive_api_impl.storage;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {
    private final String u = "com.xunmeng.pinduoduo.sensitive_api_impl.storage.ExternalStorage";
    private final List<String> v = Arrays.asList("screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "截屏");
    private File w = null;
    private String x = null;

    public static boolean n(File file) {
        try {
            String absolutePath = file.getAbsolutePath();
            if (o(absolutePath)) {
                return false;
            }
            return absolutePath.startsWith(a());
        } catch (Exception e) {
            Logger.e("SAPDDStorage", e);
            return false;
        }
    }

    private File C(StorageApi.Params params, String str) {
        String str2;
        if (TextUtils.isEmpty(params.m)) {
            str2 = System.currentTimeMillis() + str;
        } else {
            str2 = params.m;
        }
        if (params.k) {
            return new File(d(params.l), str2);
        }
        return new File(c(params.l), str2);
    }

    private String D(StorageApi.Params params) {
        if (!TextUtils.isEmpty(params.i)) {
            return params.i;
        }
        if (params.g == StorageApi.Params.FileType.IMAGE) {
            return ".jpg";
        }
        if (params.g == StorageApi.Params.FileType.VIDEO) {
            return ".mp4";
        }
        return com.pushsdk.a.d;
    }

    private com.xunmeng.pinduoduo.sensitive_api.storage.j E(StorageApi.Params params, File file) {
        boolean d;
        com.xunmeng.pinduoduo.sensitive_api.storage.j jVar = new com.xunmeng.pinduoduo.sensitive_api.storage.j();
        if (file == null) {
            jVar.f20569a = null;
            jVar.b = 3;
            return jVar;
        }
        int i = params.f20560a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            d = false;
                        } else {
                            d = h.h(params.n, file);
                        }
                    } else {
                        d = h.c(params.e, params.f, params.h, file);
                    }
                } else {
                    d = h.e(params.d, file);
                }
            } else {
                d = h.f(params.c, file);
            }
        } else {
            d = h.d(params.b, file);
        }
        if (d && params.j) {
            if (params.g == StorageApi.Params.FileType.IMAGE) {
                jVar.c = z(file);
            } else if (params.g == StorageApi.Params.FileType.VIDEO) {
                A(file);
            }
        }
        if (d) {
            jVar.f20569a = file.getAbsolutePath();
            jVar.b = 0;
        } else {
            jVar.f20569a = null;
            jVar.b = 3;
        }
        return jVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void l(String str, String str2, String str3, String str4) {
        if (e.f20599a.l(str3)) {
            Logger.e("SAPDDStorage", new Throwable(str2));
        } else {
            k.a(str, str2, str3, str4, F(str3), true);
        }
    }

    public static boolean o(String str) {
        if (!str.startsWith("/data/data/com.xunmeng.pinduoduo/") && !str.startsWith("/data/user/0/com.xunmeng.pinduoduo/") && !str.startsWith(b())) {
            return false;
        }
        return true;
    }

    private File y() {
        try {
            return com.xunmeng.pinduoduo.sensitive_api.storage.b.c(Environment.DIRECTORY_DCIM);
        } catch (Throwable th) {
            Logger.logE("SAPDDStorage", Log.getStackTraceString(th), "0");
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Os", "0");
            return new File(com.xunmeng.pinduoduo.sensitive_api.storage.b.b(), "DCIM");
        }
    }

    public File c(SceneType sceneType) {
        return new File(y().getPath() + File.separator + "Pindd", sceneType.getDir());
    }

    public File d(SceneType sceneType) {
        return new File(y().getPath(), "Camera");
    }

    public com.xunmeng.pinduoduo.sensitive_api.storage.j g(StorageApi.Params params) {
        String str;
        String str2 = y().getPath() + File.separator + "sdp" + File.separator + "caches" + File.separator + t();
        if (TextUtils.isEmpty(params.m)) {
            str = System.currentTimeMillis() + D(params);
        } else {
            str = params.m;
        }
        return E(params, new File(str2, str));
    }

    public FileWriter s(File file, boolean z, String str) throws IOException {
        if (file != null && n(file)) {
            String absolutePath = file.getAbsolutePath();
            if (!f.a().c(absolutePath, str)) {
                G("500", absolutePath, str);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074QF\u0005\u0007%s\u0005\u0007%s", "0", str, absolutePath);
                return new FileWriter(file, z);
            }
            G("501", absolutePath, str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074QE\u0005\u0007%s\u0005\u0007%s", "0", str, absolutePath);
            throw new IOException("intercept create File in External directory");
        }
        return new FileWriter(file, z);
    }

    private String A(File file) {
        Context context = NewBaseApplication.getContext();
        if (context == null) {
            return null;
        }
        Uri c = l.c(context, file.getAbsolutePath());
        if (c != null) {
            return c.toString();
        }
        return com.pushsdk.a.d;
    }

    private boolean B(File file) {
        if (!file.exists()) {
            return com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.sensitive_api_impl.storage.f_5#e");
        }
        return true;
    }

    private static String F(String str) {
        int lastIndexOf;
        if (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf("/")) < 0) {
            return com.pushsdk.a.d;
        }
        return str.substring(0, lastIndexOf);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a() {
        return com.xunmeng.pinduoduo.sensitive_api.storage.b.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String b() {
        return NewBaseApplication.getContext().getFilesDir().getParentFile().getAbsolutePath();
    }

    private String z(File file) {
        Uri b;
        Context context = NewBaseApplication.getContext();
        if (context == null) {
            return null;
        }
        if (l.d()) {
            b = l.a(context, file.getAbsolutePath());
        } else {
            l.a(context, file.getAbsolutePath());
            b = l.b(context, file.getAbsolutePath());
        }
        if (b != null) {
            return b.toString();
        }
        return com.pushsdk.a.d;
    }

    public boolean e(StorageApi.Params params) {
        return C(params, D(params)).exists();
    }

    public boolean f(StorageApi.Params params) {
        File C = C(params, D(params));
        if (C.exists()) {
            params.m = com.pushsdk.a.d;
            C = C(params, D(params));
        }
        boolean z = false;
        if (params.f20560a == 0) {
            return false;
        }
        int i = params.f20560a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            z = h.h(params.n, C);
                        }
                    } else {
                        z = h.c(params.e, params.f, params.h, C);
                    }
                } else {
                    z = h.e(params.d, C);
                }
            } else {
                z = h.f(params.c, C);
            }
        } else {
            z = h.d(params.b, C);
        }
        if (z && params.j) {
            if (params.g == StorageApi.Params.FileType.IMAGE) {
                String z2 = z(C);
                Logger.logI("SAPDDStorage", "refreshAlbum result:" + z2 + " , file size:" + C.length(), "0");
            } else if (params.g == StorageApi.Params.FileType.VIDEO) {
                String A = A(C);
                Logger.logI("SAPDDStorage", "refreshAlbumVideo result:" + A + " , file size:" + C.length(), "0");
            }
        }
        return z;
    }

    public void h() {
        SceneType[] values;
        for (SceneType sceneType : SceneType.values()) {
            Logger.logI("SAPDDStorage", "clean cache dir:" + sceneType, "0");
            i(StorageApi.p(sceneType));
        }
    }

    boolean i(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    i(file2);
                }
            }
            return file.delete();
        } else if (file.exists() && !file.delete()) {
            return false;
        } else {
            return true;
        }
    }

    public String j(SceneType sceneType) {
        File c = c(sceneType);
        B(c);
        return c.getAbsolutePath();
    }

    public boolean k(File file, String str) {
        if (n(file)) {
            String absolutePath = file.getAbsolutePath();
            String format = String.format("%s delete ExternalFile %s", str, absolutePath);
            if (c.a()) {
                k.f("15", format, absolutePath, str, com.pushsdk.a.d);
                if (!com.aimi.android.common.build.a.f883a) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074OG\u0005\u0007%s", "0", format);
                    return false;
                }
                throw new RuntimeException(format);
            } else if (e.f20599a.j(absolutePath)) {
                l("4", String.format("intercept %s delete external media file %s", str, absolutePath), absolutePath, str);
                return false;
            } else {
                k.f("0", format, absolutePath, str, com.pushsdk.a.d);
            }
        }
        return file.delete();
    }

    public boolean m(File file, String str) {
        boolean n = n(file);
        e eVar = e.f20599a;
        String absolutePath = file.getAbsolutePath();
        if (n) {
            if (c.b()) {
                String format = String.format("intercept %s delete ExternalFile %s", str, absolutePath);
                k.f(GalerieService.APPID_C, format, absolutePath, str, com.pushsdk.a.d);
                Logger.logE("SAPDDStorage", format, "0");
                return false;
            } else if (eVar.j(absolutePath)) {
                l("2", String.format("intercept %s delete external media file %s", str, absolutePath), absolutePath, str);
                return false;
            } else if (eVar.h(absolutePath, str)) {
                String format2 = String.format("%s delete ExternalFile %s in WhiteList", str, absolutePath);
                Logger.logE("SAPDDStorage", format2, "0");
                k.f("1", format2, absolutePath, str, com.pushsdk.a.d);
            } else {
                String format3 = String.format("intercept %s delete ExternalFile %s", str, absolutePath);
                Logger.logE("SAPDDStorage", format3, "0");
                if (!com.aimi.android.common.build.a.f883a) {
                    k.f(GalerieService.APPID_C, format3, absolutePath, str, com.pushsdk.a.d);
                    return false;
                }
                throw new RuntimeException(format3);
            }
        } else if (c.c() && eVar.k(absolutePath) && eVar.j(absolutePath) && !eVar.l(absolutePath)) {
            l("5", String.format("%s delete sensitive media file %s", str, absolutePath), absolutePath, str);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074OY\u0005\u0007%s", "0", file.getAbsolutePath());
        return file.delete();
    }

    public boolean p(File file, String str) {
        if (n(file)) {
            String format = String.format("%s delete ExternalFile %s", str, file.getAbsolutePath());
            Logger.logE("SAPDDStorage", format, "0");
            if (!com.xunmeng.pinduoduo.sensitive_api.e.b.c()) {
                k.f("300", format, file.getAbsolutePath(), str, com.pushsdk.a.d);
                return false;
            }
            throw new RuntimeException(format);
        }
        boolean i = i(file);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Pd\u0005\u0007%s\u0005\u0007%s", "0", file.getAbsolutePath(), Boolean.valueOf(i));
        return i;
    }

    public boolean q(File file, String str) throws IOException {
        if (!n(file)) {
            return file.createNewFile();
        }
        String absolutePath = file.getAbsolutePath();
        if (!f.a().c(absolutePath, str)) {
            G("520", absolutePath, str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Q9\u0005\u0007%s\u0005\u0007%s", "0", str, absolutePath);
            return file.createNewFile();
        }
        G("521", absolutePath, str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074PO\u0005\u0007%s\u0005\u0007%s", "0", str, absolutePath);
        throw new IOException("intercept create File in External directory");
    }

    public boolean r(File file, File file2, String str) {
        if (!n(file) && !n(file2)) {
            return file.renameTo(file2);
        }
        String absolutePath = file.getAbsolutePath();
        String absolutePath2 = file2.getAbsolutePath();
        if (f.a().b(absolutePath, absolutePath2, str)) {
            k.c("601", absolutePath, absolutePath2, str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qa\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, absolutePath, absolutePath2);
            return false;
        }
        k.c("600", absolutePath, absolutePath2, str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qn\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, absolutePath, absolutePath2);
        return file.renameTo(file2);
    }

    public String t() {
        return Configuration.getInstance().getConfiguration("sensitive_api.share_dynamic_path_6020", "image");
    }

    private void G(String str, String str2, String str3) {
        k.b(str, str2, str3);
    }
}
