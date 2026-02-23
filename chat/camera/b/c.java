package com.xunmeng.pinduoduo.chat.camera.b;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.aimi.android.common.util.g;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static final Object e = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    public static String c(Bitmap bitmap, String str) {
        StringBuilder sb;
        FileOutputStream fileOutputStream;
        boolean isRecycled;
        if (bitmap == null) {
            return com.pushsdk.a.d;
        }
        File file = new File(str);
        if (!l.G(file)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072TF\u0005\u0007%s", "0", l.H(file));
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    isRecycled = bitmap.isRecycled();
                    if (!isRecycled) {
                        bitmap.recycle();
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream2 = fileOutputStream;
                    PLog.logE("chat_camera_FileUtil", "saveImage " + e.getMessage(), "0");
                    fileOutputStream2 = fileOutputStream2;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                            fileOutputStream2 = fileOutputStream2;
                        } catch (IOException e3) {
                            e = e3;
                            sb = new StringBuilder();
                            sb.append("close ");
                            sb.append(e.getMessage());
                            PLog.logE("chat_camera_FileUtil", sb.toString(), "0");
                            return file.getAbsolutePath();
                        }
                    }
                    return file.getAbsolutePath();
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e4) {
                            PLog.logE("chat_camera_FileUtil", "close " + e4.getMessage(), "0");
                        }
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
            }
            try {
                fileOutputStream.close();
                fileOutputStream2 = isRecycled;
            } catch (IOException e6) {
                e = e6;
                sb = new StringBuilder();
                sb.append("close ");
                sb.append(e.getMessage());
                PLog.logE("chat_camera_FileUtil", sb.toString(), "0");
                return file.getAbsolutePath();
            }
            return file.getAbsolutePath();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean matches = str.matches(ImString.getString((int) R.string.app_chat_camera_internal_path_reg));
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Tv\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(matches));
        return matches;
    }

    public static void b(final String str) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "FileUtil#deleteCachePath", new Runnable(str) { // from class: com.xunmeng.pinduoduo.chat.camera.b.d

            /* renamed from: a  reason: collision with root package name */
            private final String f9737a;

            @Override // java.lang.Runnable
            public void run() {
                c.d(this.f9737a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9737a = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(String str) {
        if (TextUtils.isEmpty(str) || !com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_camera_delete_cache_media_5500", true)) {
            return;
        }
        synchronized (e) {
            if (a(str) && g.c(str)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072U2\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(StorageApi.a.a(new File(str), "com.xunmeng.pinduoduo.chat.camera.util.FileUtil")));
            }
        }
    }
}
