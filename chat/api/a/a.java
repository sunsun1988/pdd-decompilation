package com.xunmeng.pinduoduo.chat.api.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.AudioManager;
import android.media.ExifInterface;
import android.media.RingtoneManager;
import android.os.Vibrator;
import android.util.Log;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.entity.im.GifConfig;
import com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.IGlobalNotificationService;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.io.FileOutputStream;
import java.io.IOException;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static com.xunmeng.pinduoduo.chat.api.entity.im.a m;
    private static GifConfig n;

    private static int o(int i) {
        if (i != 3) {
            if (i != 6) {
                if (i != 8) {
                    return 0;
                }
                return 270;
            }
            return 90;
        }
        return 180;
    }

    private static void p() {
        try {
            RingtoneManager.getRingtone(NewBaseApplication.getContext(), RingtoneManager.getDefaultUri(2)).play();
        } catch (Throwable th) {
            PLog.e("Pdd.ImHelper", "sound ", th);
        }
    }

    public static com.xunmeng.pinduoduo.chat.api.entity.im.a a() {
        if (m == null) {
            m = new com.xunmeng.pinduoduo.chat.api.entity.im.a();
        }
        return m;
    }

    public static GifConfig c() {
        if (n == null) {
            n = new GifConfig();
        }
        return n;
    }

    public static void f(GlobalEntity globalEntity, com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a aVar) {
        ((IGlobalNotificationService) Router.build("IGlobalNotificationService").getGlobalService(IGlobalNotificationService.class)).sendShowGlobalNotificationMsg(globalEntity, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.graphics.Bitmap] */
    public static Bitmap j(Bitmap bitmap, String str) {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                    try {
                        fileOutputStream = 100;
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2);
                        fileOutputStream2.close();
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        PLog.logE("Pdd.ImHelper", Log.getStackTraceString(e), "0");
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                            fileOutputStream = fileOutputStream;
                        }
                        return bitmap;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e2) {
                                PLog.logE("Pdd.ImHelper", Log.getStackTraceString(e2), "0");
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (IOException e4) {
                PLog.logE("Pdd.ImHelper", Log.getStackTraceString(e4), "0");
            }
            return bitmap;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void k(TextView textView, TextView textView2, int i, String str) {
        if (textView != null && textView2 != null) {
            textView.setSingleLine(false);
            textView.setMaxLines(1);
            l.O(textView, str);
            textView2.setVisibility(8);
            if (com.aimi.android.common.auth.b.K()) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        String str2 = ImString.get(R.string.chat_state_disconnected);
                        textView2.setVisibility(0);
                        l.O(textView2, str2);
                        return;
                    }
                    return;
                }
                String str3 = ImString.get(R.string.chat_state_syncing);
                textView2.setVisibility(0);
                l.O(textView2, str3);
            }
        }
    }

    public static void b(com.xunmeng.pinduoduo.chat.api.entity.im.a aVar) {
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_delete_config_6100", true)) {
            m = aVar;
        }
    }

    public static int e(String str) {
        if (c.a(str)) {
            try {
                return o(new ExifInterface(str).getAttributeInt("Orientation", 1));
            } catch (Exception e) {
                PLog.logE("Pdd.ImHelper", Log.getStackTraceString(e), "0");
            }
        }
        return 0;
    }

    public static void g() {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "Pdd.ImHelper#soundAndVibrate", b.f8950a);
    }

    public static void h() {
        try {
            Vibrator vibrator = (Vibrator) NewBaseApplication.getContext().getSystemService("vibrator");
            if (vibrator != null) {
                com.xunmeng.pinduoduo.sensitive_api.o.a.c(vibrator, new long[]{100, 200}, -1, "com.xunmeng.pinduoduo.chat.api.helper.ImHelper");
            }
        } catch (Throwable th) {
            PLog.e("Pdd.ImHelper", "vibrate ", th);
        }
    }

    public static Bitmap i(String str, BitmapFactory.Options options) {
        try {
            Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
            try {
                int e = e(str);
                if (e != 0) {
                    Matrix matrix = new Matrix();
                    matrix.preRotate(e);
                    Bitmap createBitmap = Bitmap.createBitmap(decodeFile, 0, 0, decodeFile.getWidth(), decodeFile.getHeight(), matrix, true);
                    if (createBitmap != null) {
                        decodeFile.recycle();
                        return createBitmap;
                    }
                    return decodeFile;
                }
                return decodeFile;
            } catch (Throwable unused) {
                return decodeFile;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l() {
        boolean z;
        boolean z2;
        com.xunmeng.pinduoduo.chat.api.c.d b = com.xunmeng.pinduoduo.chat.api.c.a.a().b();
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_notification_follow_system_5640", true)) {
            int ringerMode = ((AudioManager) l.P(NewBaseApplication.getContext(), "audio")).getRingerMode();
            if (ringerMode != 2 && ringerMode != 1) {
                z = false;
            } else {
                z = true;
            }
            if (ringerMode == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072QA\u0005\u0007%d", "0", Integer.valueOf(ringerMode));
        } else {
            z = true;
            z2 = true;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072QZ\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(b.f8954a), Boolean.valueOf(b.b));
        if (b.f8954a && z) {
            h();
        }
        if (b.b && z2) {
            p();
        }
    }

    public static void d(GifConfig gifConfig) {
        n = gifConfig;
    }
}
