package com.xunmeng.pinduoduo.sensitive_api.storage;

import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class l {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a implements f {
        @Override // com.xunmeng.pinduoduo.sensitive_api.storage.d
        public File a(Context context, SceneType sceneType) {
            File file = new File(context.getFilesDir(), sceneType.getDir());
            j(file);
            return file;
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.storage.d
        public File b(Context context, SceneType sceneType) {
            File file = new File(context.getCacheDir(), sceneType.getDir());
            j(file);
            return file;
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.storage.d
        public File c(Context context, SceneType sceneType) {
            File file;
            if (Build.VERSION.SDK_INT >= 24) {
                file = context.getDataDir();
            } else {
                file = new File(context.getApplicationInfo().dataDir);
            }
            File file2 = new File(file, sceneType.getDir());
            j(file2);
            return file2;
        }

        private boolean j(File file) {
            if (!file.exists()) {
                return com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.sensitive_api.storage.StorageApiAdapter$DefaultStorage#mkdirs");
            }
            return true;
        }

        private boolean k(File file) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (File file2 : listFiles) {
                        k(file2);
                    }
                }
                return file.delete();
            } else if (file.exists() && !file.delete()) {
                return false;
            } else {
                return true;
            }
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.storage.f
        public boolean d(File file, String str) {
            return file.delete();
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.storage.f
        public boolean e(File file, String str) {
            return k(file);
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.storage.f
        public File g(String str) {
            return Environment.getExternalStorageDirectory();
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.storage.f
        public File h(String str, String str2) {
            return Environment.getExternalStoragePublicDirectory(str);
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.storage.f
        public Drawable i(WallpaperManager wallpaperManager, String str) {
            return wallpaperManager.getDrawable();
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.storage.f
        public String f(String str) {
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        static Class<f> f20570a;

        public static f b() {
            Class<f> cls = f20570a;
            if (cls != null) {
                try {
                    return cls.newInstance();
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
            return new a();
        }

        private static void c() {
            f20570a = m.class;
        }

        static {
            c();
        }
    }

    public static long[] g() {
        long[] jArr = new long[2];
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                if (Build.VERSION.SDK_INT >= 18) {
                    long blockSizeLong = statFs.getBlockSizeLong();
                    long blockCountLong = statFs.getBlockCountLong();
                    long availableBlocksLong = statFs.getAvailableBlocksLong();
                    jArr[0] = blockCountLong * blockSizeLong;
                    jArr[1] = blockSizeLong * availableBlocksLong;
                } else {
                    long blockSize = statFs.getBlockSize();
                    jArr[0] = statFs.getBlockCount() * blockSize;
                    jArr[1] = blockSize * statFs.getAvailableBlocks();
                }
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jArr;
    }

    public static File a(Context context, SceneType sceneType) {
        return b.b().a(context, sceneType);
    }

    public static File b(Context context, SceneType sceneType) {
        return b.b().b(context, sceneType);
    }

    public static File c(Context context, SceneType sceneType) {
        return b.b().c(context, sceneType);
    }

    public static boolean d(File file, String str) {
        return b.b().d(file, str);
    }

    public static void e(File file, String str) {
        b.b().e(file, str);
    }

    public static String f(String str) {
        return b.b().f(str);
    }
}
