package com.xunmeng.pinduoduo.msg_base_resource.util;

import android.app.Application;
import android.app.PddActivityThread;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.os.Build;
import android.os.Vibrator;
import android.provider.Settings;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static final long[] j = {0, 100, 100, 90, 20, 90};

    public static void b(int i) {
        c(i, 0);
    }

    public static boolean g() {
        int i;
        try {
            i = Settings.System.getInt(com.xunmeng.pinduoduo.sa.e.c.a(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.msg_base_resource.util.MsgBizUtil"), "airplane_mode_on", 0);
        } catch (Exception e) {
            Logger.e("LFS.MsgBizUtil", "isAirPlaneMode ", e);
            i = 0;
        }
        return i == 1;
    }

    public static String d(byte[] bArr) {
        try {
            return new String(com.xunmeng.pinduoduo.basekit.commonutil.a.a(bArr));
        } catch (Throwable th) {
            Logger.e("LFS.MsgBizUtil", "encode fail: ", th);
            return null;
        }
    }

    public static String h(List<String> list, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator V = l.V(list);
        int i = 0;
        while (V.hasNext()) {
            String str2 = (String) V.next();
            if (i != 0) {
                sb.append(str);
            }
            sb.append(str2);
            i++;
        }
        return sb.toString();
    }

    public static String i() {
        ArrayList arrayList = new ArrayList();
        int screenState = ScreenUtil.getScreenState();
        if (screenState == 1) {
            arrayList.add("1");
        } else if (screenState == 0) {
            arrayList.add("2");
        } else if (screenState == 2) {
            if (PddActivityThread.getApplication().getResources().getConfiguration().orientation == 2) {
                arrayList.add(GalerieService.APPID_C);
            }
            arrayList.add("4");
        }
        return h(arrayList, "&");
    }

    private static boolean k() {
        Application application = PddActivityThread.getApplication();
        try {
            if (Build.VERSION.SDK_INT >= 17 && Settings.Global.getInt(com.xunmeng.pinduoduo.sa.e.c.a(application, "com.xunmeng.pinduoduo.msg_base_resource.util.MsgBizUtil"), "zen_mode") == 1) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007422", "0");
                return true;
            }
        } catch (Exception e) {
            Logger.e("LFS.MsgBizUtil", "isSilentMode error", e);
        }
        AudioManager audioManager = (AudioManager) l.P(application, "audio");
        if (audioManager == null) {
            return false;
        }
        int ringerMode = audioManager.getRingerMode();
        Logger.logI("LFS.MsgBizUtil", "isSilentMode: " + ringerMode, "0");
        boolean shouldVibrate = audioManager.shouldVibrate(0);
        boolean shouldVibrate2 = audioManager.shouldVibrate(1);
        Logger.logI("LFS.MsgBizUtil", "playRing: ringMode=" + ringerMode + ", shouldVibrate=" + shouldVibrate + ", " + shouldVibrate2, "0");
        if (ringerMode == 0) {
            return true;
        }
        return false;
    }

    public static boolean a() {
        com.xunmeng.pinduoduo.chat.api.c.d b = com.xunmeng.pinduoduo.chat.api.c.a.a().b();
        if (b != null && !b.f8954a) {
            return false;
        }
        return true;
    }

    public static void c(int i, int i2) {
        if (!a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742d", "0");
            return;
        }
        long[] jArr = null;
        if (i == 1) {
            jArr = j;
        }
        if (jArr == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742e\u0005\u0007%d", "0", Integer.valueOf(i));
        } else if (b.d() && k()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742f", "0");
        } else {
            Vibrator vibrator = (Vibrator) PddActivityThread.getApplication().getSystemService("vibrator");
            if (vibrator != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000742g\u0005\u0007%d", "0", Integer.valueOf(i));
                try {
                    if (Build.VERSION.SDK_INT >= 21) {
                        com.xunmeng.pinduoduo.sensitive_api.o.a.d(vibrator, jArr, -1, new AudioAttributes.Builder().setContentType(4).setUsage(5).build(), "com.xunmeng.pinduoduo.msg_base_resource.util.MsgBizUtil");
                    } else {
                        com.xunmeng.pinduoduo.sensitive_api.o.a.c(vibrator, jArr, -1, "com.xunmeng.pinduoduo.msg_base_resource.util.MsgBizUtil");
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public static boolean e() {
        return com.xunmeng.pinduoduo.market_ad_common.util.a.a().d();
    }

    public static boolean f() {
        return com.xunmeng.pinduoduo.app_status.c.a();
    }
}
