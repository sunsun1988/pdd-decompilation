package com.xunmeng.pinduoduo.base_pinbridge;

import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import android.os.Debug;
import android.os.PowerManager;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.n;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Locale;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMDevice extends com.aimi.android.hybrid.f.c {
    public static com.android.efix.a efixTag;
    private Context mContext = NewBaseApplication.getContext();
    private final String path = "com.xunmeng.pinduoduo.base_pinbridge.AMDevice";
    private boolean abNoVibWhenMute = AbTest.isTrue("ab_no_vib_when_mute_68400", true);

    private long getAvailableMemory() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 4730);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (Build.VERSION.SDK_INT < 16) {
            return -1L;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) l.P(this.mContext, "activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    private long getCurrentAppUsedMemory() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 4731);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return Debug.getPss() * 1024;
    }

    private long getTotalMemory() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 4729);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (Build.VERSION.SDK_INT < 16) {
            return -1L;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) l.P(this.mContext, "activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    private boolean isMuteMode(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, efixTag, false, 4735);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return context != null && ((AudioManager) l.P(context, "audio")).getRingerMode() == 0;
    }

    @JsInterface
    public void deviceInfo(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        int i;
        int i2;
        DisplayMetrics displayMetrics;
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 4722).f1422a) {
            return;
        }
        Context context = NewBaseApplication.getContext();
        View view = null;
        if (context == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        int displayWidth = ScreenUtil.getDisplayWidth();
        int displayHeight = ScreenUtil.getDisplayHeight();
        if (bridgeRequest.getJsCore() instanceof View) {
            view = (View) bridgeRequest.getJsCore();
        }
        if (view != null) {
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        } else {
            i = 0;
            i2 = 0;
        }
        String systemName = DeviceUtil.getSystemName();
        String phoneModel = DeviceUtil.getPhoneModel();
        String uuid = DeviceUtil.getUUID(context);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", displayWidth);
        jSONObject.put("height", displayHeight);
        jSONObject.put("webviewWidth", i);
        jSONObject.put("webviewHeight", i2);
        jSONObject.put("systemName", systemName);
        jSONObject.put("phoneModel", phoneModel);
        jSONObject.put("manufactuer", Build.MANUFACTURER);
        if (AbTest.isTrue("ab_amdevice_return_serial_number_69900", false)) {
            jSONObject.put("serialNumber", com.xunmeng.pinduoduo.sensitive_api.j.c.k("com.xunmeng.pinduoduo.base_pinbridge.AMDevice"));
        }
        jSONObject.put("uuid", uuid);
        jSONObject.put("deviceName", com.xunmeng.pinduoduo.basekit.commonutil.c.b());
        jSONObject.put("brand", Build.BRAND);
        boolean u = RomOsUtil.u();
        jSONObject.put("isHarmonyUI", u);
        if (u) {
            jSONObject.put("harmonyUIVersion", RomOsUtil.v());
        }
        jSONObject.put("rom", RomOsUtil.j());
        jSONObject.put("romVersion", RomOsUtil.k());
        WindowManager windowManager = (WindowManager) l.P(context, "window");
        if (Build.VERSION.SDK_INT >= 17 && windowManager != null) {
            windowManager.getDefaultDisplay().getRealMetrics(new DisplayMetrics());
            jSONObject.put("xdpi", displayMetrics.xdpi);
            jSONObject.put("ydpi", displayMetrics.ydpi);
        }
        StringBuilder sb = new StringBuilder();
        if (Build.VERSION.SDK_INT >= 21) {
            for (String str : Build.SUPPORTED_ABIS) {
                sb.append(str);
                sb.append(" ");
            }
        } else {
            sb = new StringBuilder(Build.CPU_ABI + " " + Build.CPU_ABI2);
        }
        String sb2 = sb.toString();
        if (!TextUtils.isEmpty(sb2)) {
            jSONObject.put("cpuAbi", sb2);
        }
        jSONObject.put("is64Process", n.j());
        if (AbTest.instance().isFlowControl("ab_amdevice_sdkint_6110", true)) {
            jSONObject.put("sdk_int", Build.VERSION.SDK_INT);
        }
        if (AbTest.isTrue("ab_am_device_language_67900", true)) {
            jSONObject.put("language", Locale.getDefault().toString());
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void getAndroidId(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 4733).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Jp\u0005\u0007%s", "0", e);
        if (TextUtils.isEmpty(e)) {
            String p = com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.base_pinbridge.AMDevice");
            jSONObject.put("android_id", p);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072JA\u0005\u0007%s", "0", p);
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void getBatteryInfo(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 4726).f1422a) {
            return;
        }
        iCommonCallBack.invoke(0, getBattery());
    }

    @JsInterface
    public void getFontInfo(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 4728).f1422a) {
            return;
        }
        Context context = NewBaseApplication.getContext();
        JSONObject jSONObject = new JSONObject();
        if (context == null) {
            iCommonCallBack.invoke(60000, jSONObject);
            return;
        }
        if (AbTest.isTrue("ab_am_device_font_scale_6990", true)) {
            jSONObject.put("font_scale", context.getResources().getConfiguration().fontScale);
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void getMemoryInfo(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 4727).f1422a) {
            return;
        }
        if (Build.VERSION.SDK_INT < 16) {
            iCommonCallBack.invoke(60000, new JSONObject());
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("total", getTotalMemory());
        jSONObject.put("free", getAvailableMemory());
        jSONObject.put("used", getCurrentAppUsedMemory());
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void getToken(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 4734).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072JX\u0005\u0007%s", "0", e);
        if (TextUtils.isEmpty(e)) {
            String p = com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.base_pinbridge.AMDevice");
            Random random = new Random(System.currentTimeMillis());
            String m = com.xunmeng.pinduoduo.secure_interface.d.a().m((random.nextLong() + "|" + p).getBytes());
            jSONObject.put("token", m);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072K8\u0005\u0007%s", "0", m);
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void netSpeedInfo(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 4723).f1422a) {
            return;
        }
        com.xunmeng.basiccomponent.a.b j = com.xunmeng.basiccomponent.a.b.j();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("wifi", j.d);
        jSONObject.put("mobile", j.f2309a);
        jSONObject.put("total", j.g);
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void vibrateLong(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 4725).f1422a) {
            return;
        }
        if (this.abNoVibWhenMute && isMuteMode(bridgeRequest.getContext())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072HW", "0");
            iCommonCallBack.invoke(0, null);
            return;
        }
        Vibrator vibrator = (Vibrator) l.P(bridgeRequest.getJsCore().getContext(), "vibrator");
        if (vibrator != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072IT", "0");
            com.xunmeng.pinduoduo.sensitive_api.o.a.a(vibrator, 400L, "com.xunmeng.pinduoduo.base_pinbridge.AMDevice");
            iCommonCallBack.invoke(0, null);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072J6", "0");
        iCommonCallBack.invoke(60000, null);
    }

    @JsInterface
    public void vibrateShort(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        long j;
        int i;
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 4724).f1422a) {
            return;
        }
        if (this.abNoVibWhenMute && isMuteMode(bridgeRequest.getContext())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072HW", "0");
            iCommonCallBack.invoke(0, null);
            return;
        }
        Vibrator vibrator = (Vibrator) l.P(bridgeRequest.getJsCore().getContext(), "vibrator");
        if (vibrator != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Il", "0");
            JSONObject data = bridgeRequest.getData();
            long j2 = 15;
            if (data != null) {
                j = data.optLong("vibrate_time");
                i = data.optInt("vibrate_amplitude");
            } else {
                j = 15;
                i = 0;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                if (j > 0) {
                    j2 = j;
                }
                com.xunmeng.pinduoduo.sensitive_api.o.a.e(vibrator, com.xunmeng.pinduoduo.sensitive_api.o.a.g(j2, (i < 1 || i > 255) ? -1 : -1, "com.xunmeng.pinduoduo.base_pinbridge.AMDevice"), "com.xunmeng.pinduoduo.base_pinbridge.AMDevice");
            } else {
                com.xunmeng.pinduoduo.sensitive_api.o.a.a(vibrator, 15L, "com.xunmeng.pinduoduo.base_pinbridge.AMDevice");
            }
            iCommonCallBack.invoke(0, null);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Iy", "0");
        iCommonCallBack.invoke(60000, null);
    }

    private JSONObject getBattery() throws JSONException {
        boolean z;
        int i;
        boolean z2;
        PowerManager powerManager;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 4732);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        Context context = NewBaseApplication.getContext();
        JSONObject jSONObject = new JSONObject();
        try {
            Intent registerReceiver = new ContextWrapper(context).registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver != null) {
                int intExtra = registerReceiver.getIntExtra("status", -1);
                i = (registerReceiver.getIntExtra("level", -1) * 100) / registerReceiver.getIntExtra("scale", -1);
                if (intExtra != 2 && intExtra != 5) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
                i = 0;
            }
        } catch (Throwable th) {
            th = th;
            z = false;
            i = 0;
        }
        try {
            powerManager = (PowerManager) context.getSystemService("power");
        } catch (Throwable th2) {
            th = th2;
            PLog.e("AMDevice", th);
            z2 = false;
            jSONObject.put("level", Math.max(i, 0));
            jSONObject.put("isLowPowerMode", z2);
            jSONObject.put("isCharging", z);
            PLog.logD("AMDevice", "getBattery : " + jSONObject, "0");
            return jSONObject;
        }
        if (powerManager != null && Build.VERSION.SDK_INT >= 21) {
            z2 = powerManager.isPowerSaveMode();
            jSONObject.put("level", Math.max(i, 0));
            jSONObject.put("isLowPowerMode", z2);
            jSONObject.put("isCharging", z);
            PLog.logD("AMDevice", "getBattery : " + jSONObject, "0");
            return jSONObject;
        }
        z2 = false;
        jSONObject.put("level", Math.max(i, 0));
        jSONObject.put("isLowPowerMode", z2);
        jSONObject.put("isCharging", z);
        PLog.logD("AMDevice", "getBattery : " + jSONObject, "0");
        return jSONObject;
    }
}
