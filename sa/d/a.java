package com.xunmeng.pinduoduo.sa.d;

import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static final Map<String, String> c;
    private static final Map<String, String> d;

    static {
        HashMap hashMap = new HashMap();
        c = hashMap;
        HashMap hashMap2 = new HashMap();
        d = hashMap2;
        l.I(hashMap, "12", "system_alert_window");
        l.I(hashMap, "6", "access_clipboard");
        l.I(hashMap, "15", "access_wake_lock");
        l.I(hashMap, "16", "access_clipboard_api");
        l.I(hashMap, "11", "alarm_manager");
        l.I(hashMap, "7", "camera");
        l.I(hashMap, "0", "record_audio");
        l.I(hashMap, "1", "read_external_storage");
        l.I(hashMap, "14", "access_vibrator");
        l.I(hashMap, "17", "type_face");
        l.I(hashMap, "4", "read_phone_state");
        l.I(hashMap, "5", "access_fine_location");
        l.I(hashMap, "8", "bluetooth");
        l.I(hashMap, "13", "volume_control");
        l.I(hashMap, GalerieService.APPID_C, "sensor");
        l.I(hashMap, GalerieService.APPID_OTHERS, "read_applist");
        l.I(hashMap2, "67", "startPreview");
        l.I(hashMap2, "13", "registerListener");
        l.I(hashMap2, "41", "isWorldPhone");
        l.I(hashMap2, "75", "createRfcommSocketToServiceRecord");
        l.I(hashMap2, "60", "getText");
        l.I(hashMap2, GalerieService.APPID_C, "getContentUri");
        l.I(hashMap2, "82", "getInstalledModules");
        l.I(hashMap2, "1", "stop");
        l.I(hashMap2, "4", "getExternalStorageDirectory");
        l.I(hashMap2, "54", "addProximityAlert");
        l.I(hashMap2, "98", "getConfiguredNetworks");
        l.I(hashMap2, "85", "setInexactRepeating");
        l.I(hashMap2, "55", "getCellLocation");
        l.I(hashMap2, "94", "acquire");
        l.I(hashMap2, "31", "getLine1Number");
        l.I(hashMap2, "44", "getVoiceMailAlphaTag");
        l.I(hashMap2, "38", "getPreferredOpportunisticDataSubscription");
        l.I(hashMap2, "83", "set");
        l.I(hashMap2, "68", "openCamera");
        l.I(hashMap2, "30", "getSubscriberId");
        l.I(hashMap2, "21", "getGroupIdLevel1");
        l.I(hashMap2, "46", "getNai");
        l.I(hashMap2, "103", "peekFastDrawable");
        l.I(hashMap2, "28", "getDeviceId");
        l.I(hashMap2, "102", "getDrawable");
        l.I(hashMap2, "7", "getExternalFilesDirs");
        l.I(hashMap2, "40", "isMultiSimSupported");
        l.I(hashMap2, "47", "getDefaultSmsSubscriptionId");
        l.I(hashMap2, "84", "setRepeating");
        l.I(hashMap2, "50", "getOAIDSync");
        l.I(hashMap2, "24", "getActiveSubscriptionInfo");
        l.I(hashMap2, GalerieService.APPID_OTHERS, "getExternalMediaDirs");
        l.I(hashMap2, "9", "getExternalCacheDirs");
        l.I(hashMap2, "29", "getMeid");
        l.I(hashMap2, "16", "doesSwitchMultiSimConfigTriggerReboot");
        l.I(hashMap2, "27", "getImei");
        l.I(hashMap2, "14", "getDataNetworkType");
        l.I(hashMap2, "73", "startDiscovery");
        l.I(hashMap2, "66", "addPrimaryClipChangedListener");
        l.I(hashMap2, "34", "requestCellInfoUpdate");
        l.I(hashMap2, "63", "setPrimaryClip");
        l.I(hashMap2, "80", "getInstalledPackages");
        l.I(hashMap2, "74", "listenUsingRfcommWithServiceRecord");
        l.I(hashMap2, "33", "getSimSerialNumber");
        l.I(hashMap2, "45", "getVoiceMailNumber");
        l.I(hashMap2, "2", GestureAction.ACTION_START);
        l.I(hashMap2, "97", "startScan");
        l.I(hashMap2, "32", "getServiceState");
        l.I(hashMap2, "89", "setStreamVolume");
        l.I(hashMap2, "62", "setText");
        l.I(hashMap2, "61", "clearPrimaryClip");
        l.I(hashMap2, "88", com.pushsdk.a.c);
        l.I(hashMap2, "19", "getEmergencyNumberList");
        l.I(hashMap2, "69", "enable");
        l.I(hashMap2, "107", "init");
        l.I(hashMap2, "58", "getPrimaryClip");
        l.I(hashMap2, "104", "getWallpaperFile");
        l.I(hashMap2, "51", "requestLocationUpdates");
        l.I(hashMap2, "12", "getDefaultSensor");
        l.I(hashMap2, "71", "isEnabled");
        l.I(hashMap2, "36", "getHardwareAddress");
        l.I(hashMap2, "52", "requestSingleUpdate");
        l.I(hashMap2, "105", "getInetAddresses");
        l.I(hashMap2, "65", "hasPrimaryClip");
        l.I(hashMap2, "49", "getOAID");
        l.I(hashMap2, "15", "canChangeDtmfToneLength");
        l.I(hashMap2, "91", "adjustStreamVolume");
        l.I(hashMap2, "92", "adjustVolume");
        l.I(hashMap2, "43", "getVisualVoicemailPackageName");
        l.I(hashMap2, "17", "getCarrierConfig");
        l.I(hashMap2, "95", "setKeepScreenOn");
        l.I(hashMap2, "81", "getInstalledApplications");
        l.I(hashMap2, "6", "getExternalFilesDir");
        l.I(hashMap2, "100", "killProcess");
        l.I(hashMap2, "101", "getFastDrawable");
        l.I(hashMap2, "59", "getPrimaryClipDescription");
        l.I(hashMap2, "87", "addView");
        l.I(hashMap2, "64", "hasText");
        l.I(hashMap2, "76", "getProfileConnectionState");
        l.I(hashMap2, "26", "getActiveSubscriptionInfoCount");
        l.I(hashMap2, "70", "disable");
        l.I(hashMap2, "37", "getNetworkType");
        l.I(hashMap2, "42", "isActiveSubscriptionId");
        l.I(hashMap2, "93", "vibrate");
        l.I(hashMap2, "8", "getExternalCacheDir");
        l.I(hashMap2, "57", "listen");
        l.I(hashMap2, "72", "getBondedDevices");
        l.I(hashMap2, "20", "getForbiddenPlmns");
        l.I(hashMap2, "99", "getTitle");
        l.I(hashMap2, "5", "getExternalStoragePublicDirectory");
        l.I(hashMap2, "106", "createFromFile");
        l.I(hashMap2, "53", "getLastKnownLocation");
        l.I(hashMap2, "0", "startRecording");
        l.I(hashMap2, "23", "getOpportunisticSubscriptions");
        l.I(hashMap2, "35", "getMacAddress");
        l.I(hashMap2, "39", "getVoiceNetworkType");
        l.I(hashMap2, "18", "getDeviceSoftwareVersion");
        l.I(hashMap2, "56", "getAllCellInfo");
        l.I(hashMap2, "96", "getScanResults");
        l.I(hashMap2, "90", "adjustSuggestedStreamVolume");
        l.I(hashMap2, "25", "getActiveSubscriptionInfoForSimSlotIndex");
        l.I(hashMap2, "22", "getActiveSubscriptionInfoList");
        l.I(hashMap2, "86", "setAlarmClock");
        l.I(hashMap2, "48", "getSerial");
    }

    public static String a(String str) {
        String str2 = (String) l.h(c, str);
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str2;
    }

    public static String b(String str) {
        String str2 = (String) l.h(d, str);
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str2;
    }
}
