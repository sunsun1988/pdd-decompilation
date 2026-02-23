package com.xunmeng.pinduoduo.secure.c;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.ActivityManager;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.CellIdentityNr;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthNr;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.secure.SecureNative;
import com.xunmeng.pinduoduo.secure.ab;
import com.xunmeng.pinduoduo.secure.d.g;
import com.xunmeng.pinduoduo.sensitive_api.j;
import com.xunmeng.pinduoduo.sensitive_api.p;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static b i;
    private JSONArray j = new JSONArray();
    private JSONArray k = new JSONArray();
    private String l = com.pushsdk.a.d;
    private Location m = null;

    private void s(JSONObject jSONObject, Context context, boolean z) {
        int i2;
        String str = "0";
        JSONObject jSONObject2 = null;
        if (!z) {
            byte[] b = com.xunmeng.pinduoduo.secure.d.b.b(context, "p29_info");
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(b != null ? b.length : -1);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074P5\u0005\u0007%s", "0", objArr);
            if (b != null) {
                try {
                    jSONObject2 = k.a(new String(b));
                } catch (JSONException unused) {
                }
            }
        } else {
            try {
                if (com.xunmeng.pinduoduo.secure.d.a.o()) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject2 = SecureNative.ale(context, i2);
                if (jSONObject2 != null) {
                    byte[] bytes = jSONObject2.toString().getBytes();
                    com.xunmeng.pinduoduo.secure.d.b.a(context, "p29_info", bytes);
                    Object[] objArr2 = new Object[1];
                    if (bytes != null) {
                        r0 = bytes.length;
                    }
                    objArr2[0] = Integer.valueOf(r0);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074P7\u0005\u0007%s", "0", objArr2);
                }
            } catch (Throwable th) {
                Logger.logE("Pdd.IAO", "appendP29 SecureNative.ale err:" + th, "0");
            }
        }
        if (jSONObject2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074PE", "0");
            return;
        }
        String optString = jSONObject2.optString("p29");
        String optString2 = jSONObject2.optString("p30");
        try {
            jSONObject.put("p29", optString);
            jSONObject.put("p30", optString2);
            if (!z) {
                str = "1";
            }
            jSONObject.put("p72", str);
        } catch (JSONException unused2) {
        }
    }

    private int z() {
        File[] listFiles;
        try {
            File file = new File("/sys/devices/system/cpu/");
            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles(new FilenameFilter() { // from class: com.xunmeng.pinduoduo.secure.c.b.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    return str.matches("cpu\\d+");
                }
            })) != null) {
                return listFiles.length;
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    private String A() {
        FileReader fileReader;
        String readLine;
        String str = "N/A";
        try {
            fileReader = new FileReader("/proc/stat");
            readLine = new BufferedReader(fileReader).readLine();
        } catch (IOException unused) {
        }
        if (TextUtils.isEmpty(readLine)) {
            return "N/A";
        }
        String[] k = l.k(readLine, "\\s+");
        long j = 0;
        for (int i2 = 1; i2 < k.length; i2++) {
            try {
                j += Long.parseLong(k[i2]);
            } catch (RuntimeException unused2) {
            }
        }
        double parseLong = j - Long.parseLong(k[4]);
        double d = j;
        Double.isNaN(d);
        Double.isNaN(parseLong);
        str = new DecimalFormat("#.##%").format(parseLong / (d + 0.0d));
        fileReader.close();
        return str;
    }

    private JSONArray B(int i2) {
        JSONArray jSONArray = new JSONArray();
        for (int i3 = 0; i3 < i2; i3++) {
            String C = C(i3);
            String D = D(i3);
            String E = E(i3);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("maxFreq", C);
                jSONObject.put("minFreq", D);
                jSONObject.put("curFreq", E);
                jSONArray.put(jSONObject);
            } catch (JSONException unused) {
            }
        }
        return jSONArray;
    }

    private static String C(int i2) {
        String readLine;
        File file = new File("/sys/devices/system/cpu/cpu" + i2 + "/cpufreq/cpuinfo_max_freq");
        String str = "N/A";
        if (!l.G(file)) {
            return "N/A";
        }
        try {
            FileReader fileReader = new FileReader(file);
            if (!TextUtils.isEmpty(new BufferedReader(fileReader).readLine())) {
                str = l.l(readLine) + "Hz";
            }
            fileReader.close();
        } catch (IOException unused) {
        }
        return str;
    }

    private static String D(int i2) {
        String readLine;
        File file = new File("/sys/devices/system/cpu/cpu" + i2 + "/cpufreq/cpuinfo_min_freq");
        String str = "N/A";
        if (!l.G(file)) {
            return "N/A";
        }
        try {
            FileReader fileReader = new FileReader(file);
            if (!TextUtils.isEmpty(new BufferedReader(fileReader).readLine())) {
                str = l.l(readLine) + "Hz";
            }
            fileReader.close();
        } catch (IOException unused) {
        }
        return str;
    }

    private String E(int i2) {
        String readLine;
        File file = new File("/sys/devices/system/cpu/cpu" + i2 + "/cpufreq/scaling_cur_freq");
        String str = "N/A";
        if (!l.G(file)) {
            return "N/A";
        }
        try {
            FileReader fileReader = new FileReader(file);
            if (!TextUtils.isEmpty(new BufferedReader(fileReader).readLine())) {
                str = l.l(readLine) + "Hz";
            }
            fileReader.close();
        } catch (IOException unused) {
        }
        return str;
    }

    private JSONObject F(Context context, int i2) {
        JSONObject jSONObject = new JSONObject();
        SensorManager sensorManager = (SensorManager) l.P(context, "sensor");
        if (sensorManager == null) {
            return jSONObject;
        }
        Sensor a2 = p.a(sensorManager, i2, "com.xunmeng.pinduoduo.secure.old.a_1");
        if (a2 == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("name", a2.getName());
            jSONObject.put("vendor", a2.getVendor());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private JSONObject G(Context context) {
        AudioManager audioManager = (AudioManager) l.P(context, "audio");
        JSONObject jSONObject = new JSONObject();
        if (audioManager == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("system", audioManager.getStreamVolume(1));
            jSONObject.put("voiceCall", audioManager.getStreamVolume(0));
            jSONObject.put("ring", audioManager.getStreamVolume(2));
            jSONObject.put("alarm", audioManager.getStreamVolume(4));
            jSONObject.put("music", audioManager.getStreamVolume(3));
            jSONObject.put("notification", audioManager.getStreamVolume(5));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static b a() {
        if (i == null) {
            i = new b();
        }
        return i;
    }

    private String o(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                String format = String.format("%s:%s:%s:%s:%s", telephonyManager.getSimOperatorName(), com.xunmeng.pinduoduo.sensitive_api.j.c.n(context, "com.xunmeng.pinduoduo.secure.InfoAppend"), com.xunmeng.pinduoduo.sensitive_api.j.c.m(context, "com.xunmeng.pinduoduo.secure.InfoAppend"), Integer.valueOf(telephonyManager.getPhoneType()), telephonyManager.getSimCountryIso());
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ny\u0005\u0007%s", "0", format);
                return com.xunmeng.pinduoduo.secure.d.a.d(format);
            }
        } catch (Exception e) {
            Logger.e("Pdd.IAO", "getOperatorInfo exception:%s", e);
        }
        return com.pushsdk.a.d;
    }

    private String p(Context context) {
        String str;
        try {
            Signature[] signatureArr = com.xunmeng.pinduoduo.aop_defensor.d.a(context.getPackageManager(), context.getPackageName(), 64).signatures;
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074O2\u0005\u0007%s", "0", Integer.valueOf(signatureArr.length));
            str = com.pushsdk.a.d;
            for (Signature signature : signatureArr) {
                try {
                    String a2 = com.xunmeng.pinduoduo.secure.d.f.a(((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(signature.toByteArray()))).getEncoded());
                    if (a2 == null) {
                        a2 = com.pushsdk.a.d;
                    }
                    str = str + a2 + ";";
                } catch (Exception e) {
                    e = e;
                    Logger.e("Pdd.IAO", "getCertMd5ListByPkg exception:%s", e);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074O3\u0005\u0007%s", "0", str);
                    return str;
                }
            }
        } catch (Exception e2) {
            e = e2;
            str = com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074O3\u0005\u0007%s", "0", str);
        return str;
    }

    private String q(Context context) {
        String str;
        String str2;
        String str3;
        int size;
        String str4;
        Iterator<CellInfo> it;
        int i2;
        int i3;
        String str5;
        String sb;
        String str6;
        String str7;
        int i4;
        String str8;
        int i5;
        int latitude;
        String str9;
        int longitude;
        int basestationId;
        int networkId;
        JSONArray jSONArray;
        int systemId;
        String str10;
        String str11;
        String str12;
        int i6;
        String str13;
        String str14;
        int i7;
        String str15;
        String str16;
        int i8;
        String str17;
        String str18;
        int i9;
        int i10;
        int i11;
        String str19;
        int i12;
        String sb2;
        int i13;
        String str20;
        int i14;
        int i15;
        int pci;
        int i16;
        int i17;
        int i18;
        long j;
        int i19;
        int i20;
        String str21;
        String sb3;
        b bVar = this;
        String str22 = "0";
        String str23 = com.pushsdk.a.d;
        bVar.j = new JSONArray();
        boolean z = true;
        try {
            try {
            } catch (Exception unused) {
                str = "0";
                str3 = com.pushsdk.a.d;
                str2 = str3;
            }
        } catch (Exception unused2) {
        }
        if (!ab.f20514a.d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074O5", "0");
            return com.pushsdk.a.d;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            return com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.permission.scene_manager.a b = com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("meta").b("android.permission.ACCESS_FINE_LOCATION");
        if (Build.VERSION.SDK_INT >= 23 && com.xunmeng.pinduoduo.permission.scene_manager.f.a(b) != f.a.d) {
            return com.pushsdk.a.d;
        }
        JSONArray jSONArray2 = new JSONArray();
        if (Build.VERSION.SDK_INT >= 17) {
            List<CellInfo> c = j.c(telephonyManager, "com.xunmeng.pinduoduo.secure.old.a_1");
            Object[] objArr = new Object[1];
            if (c == null) {
                size = -1;
            } else {
                size = c.size();
            }
            objArr[0] = Integer.valueOf(size);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Oy\u0005\u0007%s", "0", objArr);
            if (c == null) {
                return com.pushsdk.a.d;
            }
            Iterator<CellInfo> it2 = c.iterator();
            str3 = com.pushsdk.a.d;
            while (it2.hasNext()) {
                try {
                    try {
                        CellInfo next = it2.next();
                        JSONObject jSONObject = new JSONObject();
                        if (next.isRegistered()) {
                            try {
                                jSONObject.put("is_connected", z);
                            } catch (Exception unused3) {
                                str = str22;
                                str2 = str23;
                                Logger.logI(str2, "\u0005\u00074OA\u0005\u0007%s", str, str3);
                                return com.xunmeng.pinduoduo.secure.d.a.d(str3);
                            }
                        }
                        if (next instanceof CellInfoGsm) {
                            try {
                                jSONObject.put("strType", "gsm");
                                it = it2;
                                int cid = ((CellInfoGsm) next).getCellIdentity().getCid();
                                int lac = ((CellInfoGsm) next).getCellIdentity().getLac();
                                jSONObject.put("cid", cid);
                                jSONObject.put("lac", lac);
                                i2 = cid;
                                i3 = lac;
                                if (Build.VERSION.SDK_INT >= 28) {
                                    str5 = ((CellInfoGsm) next).getCellIdentity().getMccString();
                                    sb = ((CellInfoGsm) next).getCellIdentity().getMncString();
                                    jSONObject.put("mcc", str5);
                                    jSONObject.put("mnc", sb);
                                    str = str22;
                                } else {
                                    str5 = ((CellInfoGsm) next).getCellIdentity().getMcc() + str23;
                                    StringBuilder sb4 = new StringBuilder();
                                    str = str22;
                                    try {
                                        sb4.append(((CellInfoGsm) next).getCellIdentity().getMnc());
                                        sb4.append(str23);
                                        sb = sb4.toString();
                                        jSONObject.put("mcc", str5);
                                        jSONObject.put("mnc", sb);
                                    } catch (Exception unused4) {
                                        str2 = str23;
                                        Logger.logI(str2, "\u0005\u00074OA\u0005\u0007%s", str, str3);
                                        return com.xunmeng.pinduoduo.secure.d.a.d(str3);
                                    }
                                }
                                CellSignalStrengthGsm cellSignalStrength = ((CellInfoGsm) next).getCellSignalStrength();
                                String str24 = str5;
                                int dbm = cellSignalStrength.getDbm();
                                int level = cellSignalStrength.getLevel();
                                jSONObject.put("dbm", dbm);
                                jSONObject.put("level", level);
                                str6 = sb;
                                str7 = "gsm";
                                i4 = dbm;
                                str8 = str24;
                                i5 = level;
                            } catch (Exception unused5) {
                                str = str22;
                            }
                        } else {
                            str = str22;
                            it = it2;
                            str8 = str23;
                            str7 = str8;
                            str6 = str7;
                            i2 = 0;
                            i4 = 0;
                            i3 = 0;
                            i5 = 0;
                        }
                        try {
                            if (next instanceof CellInfoCdma) {
                                try {
                                    jSONObject.put("strType", "cdma");
                                    latitude = ((CellInfoCdma) next).getCellIdentity().getLatitude();
                                    str9 = str8;
                                    longitude = ((CellInfoCdma) next).getCellIdentity().getLongitude();
                                    basestationId = ((CellInfoCdma) next).getCellIdentity().getBasestationId();
                                    networkId = ((CellInfoCdma) next).getCellIdentity().getNetworkId();
                                    jSONArray = jSONArray2;
                                    systemId = ((CellInfoCdma) next).getCellIdentity().getSystemId();
                                    str10 = str3;
                                } catch (Exception unused6) {
                                    str2 = str23;
                                    Logger.logI(str2, "\u0005\u00074OA\u0005\u0007%s", str, str3);
                                    return com.xunmeng.pinduoduo.secure.d.a.d(str3);
                                }
                                try {
                                    int dbm2 = ((CellInfoCdma) next).getCellSignalStrength().getDbm();
                                    str11 = str23;
                                    try {
                                        int level2 = ((CellInfoCdma) next).getCellSignalStrength().getLevel();
                                        str12 = "mnc";
                                        jSONObject.put("latitude", latitude);
                                        jSONObject.put("longtitude", longitude);
                                        jSONObject.put("basestationId", basestationId);
                                        jSONObject.put("networkId", networkId);
                                        jSONObject.put("systemId", systemId);
                                        jSONObject.put("dbm", dbm2);
                                        jSONObject.put("level", level2);
                                        i4 = dbm2;
                                        i5 = level2;
                                        i6 = basestationId;
                                        str7 = "cdma";
                                    } catch (Exception unused7) {
                                        str3 = str10;
                                        str2 = str11;
                                    }
                                } catch (Exception unused8) {
                                    str2 = str23;
                                    str3 = str10;
                                    Logger.logI(str2, "\u0005\u00074OA\u0005\u0007%s", str, str3);
                                    return com.xunmeng.pinduoduo.secure.d.a.d(str3);
                                }
                            } else {
                                str11 = str23;
                                str9 = str8;
                                jSONArray = jSONArray2;
                                str10 = str3;
                                str12 = "mnc";
                                networkId = 0;
                                latitude = 0;
                                i6 = 0;
                                longitude = 0;
                                systemId = 0;
                            }
                            try {
                                if (Build.VERSION.SDK_INT >= 18 && (next instanceof CellInfoWcdma)) {
                                    jSONObject.put("strType", "wcdma");
                                    int cid2 = ((CellInfoWcdma) next).getCellIdentity().getCid();
                                    int lac2 = ((CellInfoWcdma) next).getCellIdentity().getLac();
                                    jSONObject.put("cid", cid2);
                                    jSONObject.put("lac", lac2);
                                    if (Build.VERSION.SDK_INT >= 28) {
                                        str16 = ((CellInfoWcdma) next).getCellIdentity().getMccString();
                                        String mncString = ((CellInfoWcdma) next).getCellIdentity().getMncString();
                                        jSONObject.put("mcc", str16);
                                        i2 = cid2;
                                        str14 = str12;
                                        jSONObject.put(str14, mncString);
                                        i20 = lac2;
                                        str21 = "wcdma";
                                        sb3 = mncString;
                                        str13 = str11;
                                    } else {
                                        i2 = cid2;
                                        str14 = str12;
                                        StringBuilder sb5 = new StringBuilder();
                                        sb5.append(((CellInfoWcdma) next).getCellIdentity().getMcc());
                                        str13 = str11;
                                        sb5.append(str13);
                                        str16 = sb5.toString();
                                        i20 = lac2;
                                        StringBuilder sb6 = new StringBuilder();
                                        str21 = "wcdma";
                                        sb6.append(((CellInfoWcdma) next).getCellIdentity().getMnc());
                                        sb6.append(str13);
                                        sb3 = sb6.toString();
                                        jSONObject.put("mcc", str16);
                                        jSONObject.put(str14, sb3);
                                    }
                                    int psc = ((CellInfoWcdma) next).getCellIdentity().getPsc();
                                    str15 = sb3;
                                    jSONObject.put("psc", psc);
                                    int dbm3 = ((CellInfoWcdma) next).getCellSignalStrength().getDbm();
                                    i8 = psc;
                                    int level3 = ((CellInfoWcdma) next).getCellSignalStrength().getLevel();
                                    jSONObject.put("dbm", dbm3);
                                    jSONObject.put("level", level3);
                                    str17 = str21;
                                    i5 = level3;
                                    int i21 = i20;
                                    i4 = dbm3;
                                    i7 = i21;
                                } else {
                                    str13 = str11;
                                    str14 = str12;
                                    i7 = i3;
                                    str15 = str6;
                                    str16 = str9;
                                    i8 = 0;
                                    str17 = str7;
                                }
                                try {
                                    str18 = str16;
                                    if (next instanceof CellInfoLte) {
                                        try {
                                            jSONObject.put("strType", "lte");
                                            int ci = ((CellInfoLte) next).getCellIdentity().getCi();
                                            i9 = systemId;
                                            int tac = ((CellInfoLte) next).getCellIdentity().getTac();
                                            i10 = networkId;
                                            jSONObject.put("ci", ci);
                                            jSONObject.put("tac", tac);
                                            i11 = tac;
                                            if (Build.VERSION.SDK_INT >= 28) {
                                                str19 = ((CellInfoLte) next).getCellIdentity().getMccString();
                                                sb2 = ((CellInfoLte) next).getCellIdentity().getMncString();
                                                jSONObject.put("mcc", str19);
                                                jSONObject.put(str14, sb2);
                                                i12 = ci;
                                            } else {
                                                str19 = ((CellInfoLte) next).getCellIdentity().getMcc() + str13;
                                                StringBuilder sb7 = new StringBuilder();
                                                i12 = ci;
                                                sb7.append(((CellInfoLte) next).getCellIdentity().getMnc());
                                                sb7.append(str13);
                                                sb2 = sb7.toString();
                                                jSONObject.put("mcc", str19);
                                                jSONObject.put(str14, sb2);
                                            }
                                            int dbm4 = ((CellInfoLte) next).getCellSignalStrength().getDbm();
                                            String str25 = str19;
                                            int level4 = ((CellInfoLte) next).getCellSignalStrength().getLevel();
                                            jSONObject.put("dbm", dbm4);
                                            jSONObject.put("level", level4);
                                            i13 = dbm4;
                                            str20 = "lte";
                                            str18 = str25;
                                            str15 = sb2;
                                            i14 = level4;
                                        } catch (Exception unused9) {
                                            str2 = str13;
                                            str3 = str10;
                                            Logger.logI(str2, "\u0005\u00074OA\u0005\u0007%s", str, str3);
                                            return com.xunmeng.pinduoduo.secure.d.a.d(str3);
                                        }
                                    } else {
                                        i10 = networkId;
                                        i9 = systemId;
                                        i13 = i4;
                                        i14 = i5;
                                        str20 = str17;
                                        i11 = 0;
                                        i12 = 0;
                                    }
                                    i15 = i14;
                                } catch (Exception unused10) {
                                    str2 = str13;
                                }
                                try {
                                    try {
                                        try {
                                            if (Build.VERSION.SDK_INT >= 29) {
                                                try {
                                                    if (next instanceof CellInfoNr) {
                                                        jSONObject.put("strType", "nr");
                                                        pci = ((CellIdentityNr) ((CellInfoNr) next).getCellIdentity()).getPci();
                                                        int i22 = longitude;
                                                        long nci = ((CellIdentityNr) ((CellInfoNr) next).getCellIdentity()).getNci();
                                                        int tac2 = ((CellIdentityNr) ((CellInfoNr) next).getCellIdentity()).getTac();
                                                        str2 = str13;
                                                        try {
                                                            String mccString = ((CellIdentityNr) ((CellInfoNr) next).getCellIdentity()).getMccString();
                                                            i16 = i6;
                                                            String mncString2 = ((CellIdentityNr) ((CellInfoNr) next).getCellIdentity()).getMncString();
                                                            i17 = i22;
                                                            int dbm5 = ((CellSignalStrengthNr) ((CellInfoNr) next).getCellSignalStrength()).getDbm();
                                                            int level5 = ((CellSignalStrengthNr) ((CellInfoNr) next).getCellSignalStrength()).getLevel();
                                                            i18 = latitude;
                                                            jSONObject.put("pci", pci);
                                                            jSONObject.put("nci", nci);
                                                            jSONObject.put("tac", tac2);
                                                            jSONObject.put("mcc", mccString);
                                                            jSONObject.put(str14, mncString2);
                                                            jSONObject.put("dbm", dbm5);
                                                            jSONObject.put("level", level5);
                                                            str15 = mncString2;
                                                            j = nci;
                                                            i13 = dbm5;
                                                            i19 = level5;
                                                            i11 = tac2;
                                                            str18 = mccString;
                                                            str20 = "nr";
                                                            StringBuilder sb8 = new StringBuilder();
                                                            str4 = str10;
                                                            sb8.append(str4);
                                                            sb8.append(String.format("%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s", str20, Integer.valueOf(i2), Integer.valueOf(i7), str18, str15, Integer.valueOf(i18), Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(i10), Integer.valueOf(i9), Integer.valueOf(i8), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(pci), Long.valueOf(j), Integer.valueOf(i13), Integer.valueOf(i19)));
                                                            sb8.append(";");
                                                            str3 = sb8.toString();
                                                            JSONArray jSONArray3 = jSONArray;
                                                            jSONArray3.put(jSONObject);
                                                            jSONArray2 = jSONArray3;
                                                            it2 = it;
                                                            str22 = str;
                                                            str23 = str2;
                                                            z = true;
                                                            bVar = this;
                                                        } catch (Exception unused11) {
                                                            str3 = str10;
                                                            Logger.logI(str2, "\u0005\u00074OA\u0005\u0007%s", str, str3);
                                                            return com.xunmeng.pinduoduo.secure.d.a.d(str3);
                                                        }
                                                    }
                                                } catch (Exception unused12) {
                                                    str2 = str13;
                                                }
                                            }
                                            jSONArray3.put(jSONObject);
                                            jSONArray2 = jSONArray3;
                                            it2 = it;
                                            str22 = str;
                                            str23 = str2;
                                            z = true;
                                            bVar = this;
                                        } catch (Exception unused13) {
                                            Logger.logI(str2, "\u0005\u00074OA\u0005\u0007%s", str, str3);
                                            return com.xunmeng.pinduoduo.secure.d.a.d(str3);
                                        }
                                        sb8.append(str4);
                                        sb8.append(String.format("%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s:%s", str20, Integer.valueOf(i2), Integer.valueOf(i7), str18, str15, Integer.valueOf(i18), Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(i10), Integer.valueOf(i9), Integer.valueOf(i8), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(pci), Long.valueOf(j), Integer.valueOf(i13), Integer.valueOf(i19)));
                                        sb8.append(";");
                                        str3 = sb8.toString();
                                        JSONArray jSONArray32 = jSONArray;
                                    } catch (Exception unused14) {
                                        str3 = str4;
                                        Logger.logI(str2, "\u0005\u00074OA\u0005\u0007%s", str, str3);
                                        return com.xunmeng.pinduoduo.secure.d.a.d(str3);
                                    }
                                    StringBuilder sb82 = new StringBuilder();
                                    str4 = str10;
                                } catch (Exception unused15) {
                                    str4 = str10;
                                    str3 = str4;
                                    Logger.logI(str2, "\u0005\u00074OA\u0005\u0007%s", str, str3);
                                    return com.xunmeng.pinduoduo.secure.d.a.d(str3);
                                }
                                i18 = latitude;
                                i16 = i6;
                                i17 = longitude;
                                str2 = str13;
                                i19 = i15;
                                pci = 0;
                                j = 0;
                            } catch (Exception unused16) {
                                str4 = str10;
                                str2 = str11;
                            }
                        } catch (Exception unused17) {
                            str2 = str23;
                            Logger.logI(str2, "\u0005\u00074OA\u0005\u0007%s", str, str3);
                            return com.xunmeng.pinduoduo.secure.d.a.d(str3);
                        }
                    } catch (Exception unused18) {
                        str = str22;
                    }
                } catch (Exception unused19) {
                    str = str22;
                    str2 = str23;
                }
            }
            str = str22;
            str2 = str23;
            str4 = str3;
            try {
                bVar.j = jSONArray2;
            } catch (Exception unused20) {
            }
            str3 = str4;
            Logger.logI(str2, "\u0005\u00074OA\u0005\u0007%s", str, str3);
            return com.xunmeng.pinduoduo.secure.d.a.d(str3);
        }
        str = "0";
        str2 = com.pushsdk.a.d;
        str3 = str2;
        Logger.logI(str2, "\u0005\u00074OA\u0005\u0007%s", str, str3);
        return com.xunmeng.pinduoduo.secure.d.a.d(str3);
    }

    private String r(Context context) {
        String str;
        Intent intent = new Intent();
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.APP_MARKET");
        List<ResolveInfo> c = com.xunmeng.pinduoduo.sensitive_api.d.c(context.getPackageManager(), intent, 0, "com.xunmeng.pinduoduo.secure.old.a_1");
        if (c == null || l.u(c) == 0) {
            return com.pushsdk.a.d;
        }
        Iterator V = l.V(c);
        String str2 = com.pushsdk.a.d;
        while (V.hasNext()) {
            try {
                str = ((ResolveInfo) V.next()).activityInfo.packageName;
            } catch (Exception unused) {
                str = com.pushsdk.a.d;
            }
            if (!TextUtils.isEmpty(str)) {
                str2 = str2 + str + ";";
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074P4\u0005\u0007%s", "0", str2);
        return str2;
    }

    private String t(Context context) {
        String str;
        com.xunmeng.pinduoduo.permission.scene_manager.a b;
        List<ScanResult> h;
        this.k = new JSONArray();
        if (!ab.f20514a.d()) {
            return com.pushsdk.a.d;
        }
        try {
            b = com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("meta").b("android.permission.ACCESS_FINE_LOCATION");
        } catch (Exception e) {
            e = e;
            str = com.pushsdk.a.d;
        }
        if ((Build.VERSION.SDK_INT < 23 || com.xunmeng.pinduoduo.permission.scene_manager.f.a(b) == f.a.d) && (h = j.h((WifiManager) context.getSystemService("wifi"), "com.xunmeng.pinduoduo.secure.old.a_1")) != null && !h.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            str = com.pushsdk.a.d;
            for (ScanResult scanResult : h) {
                try {
                    if (!TextUtils.isEmpty(scanResult.SSID)) {
                        str = str + com.xunmeng.pinduoduo.secure.d.a.d(scanResult.SSID) + "|" + scanResult.BSSID + "|" + scanResult.level + ";";
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("ssid", com.xunmeng.pinduoduo.secure.d.a.d(scanResult.SSID));
                        jSONObject.put("bssid", scanResult.BSSID);
                        jSONObject.put("level", scanResult.level);
                        jSONArray.put(jSONObject);
                    }
                } catch (Exception e2) {
                    e = e2;
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074PG\u0005\u0007%s", "0", e.toString());
                    return str;
                }
            }
            this.k = jSONArray;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074PF\u0005\u0007%s", "0", str);
            return str;
        }
        return com.pushsdk.a.d;
    }

    private String u(Context context) {
        String str;
        if (!TextUtils.isEmpty(this.l)) {
            return this.l;
        }
        if (!ab.f20514a.d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074PH", "0");
            return com.pushsdk.a.d;
        }
        Location location = this.m;
        try {
            com.xunmeng.pinduoduo.permission.scene_manager.a b = com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("meta").b("android.permission.ACCESS_COARSE_LOCATION");
            if (Build.VERSION.SDK_INT >= 23 && com.xunmeng.pinduoduo.permission.scene_manager.f.a(b) != f.a.d) {
                return com.pushsdk.a.d;
            }
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            Iterator<String> it = locationManager.getAllProviders().iterator();
            while (it.hasNext() && (location = j.b(locationManager, it.next(), "com.xunmeng.pinduoduo.secure.old.a_1")) == null) {
            }
            if (location != null) {
                this.m = location;
                String format = String.format("%s,%s", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()));
                try {
                    this.l = format;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074PJ\u0005\u0007%s", "0", format);
                    return format;
                } catch (Exception e) {
                    str = format;
                    e = e;
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074Qh\u0005\u0007%s", "0", e.toString());
                    return str;
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qg", "0");
            return com.pushsdk.a.d;
        } catch (Exception e2) {
            e = e2;
            str = com.pushsdk.a.d;
        }
    }

    private String v(Context context) {
        String str;
        try {
            String str2 = com.xunmeng.pinduoduo.aop_defensor.d.a(context.getPackageManager(), context.getPackageName(), 0).applicationInfo.sourceDir;
            File[] listFiles = new File(new File(str2).getParent() + "/lib/arm").listFiles();
            if (listFiles != null) {
                String str3 = "arm:";
                for (File file : listFiles) {
                    str3 = str3 + file.getName() + ";";
                }
                str = str3 + "|";
            } else {
                str = com.pushsdk.a.d;
            }
            File[] listFiles2 = new File(new File(str2).getParent() + "/lib/arm64").listFiles();
            if (listFiles2 != null) {
                str = str + "arm64:";
                for (File file2 : listFiles2) {
                    str = str + file2.getName() + ";";
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074QM\u0005\u0007%s", "0", str);
            return str;
        } catch (Exception e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Rk\u0005\u0007%s", "0", e.toString());
            return com.pushsdk.a.d;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0079 -> B:17:0x008b). Please submit an issue!!! */
    private boolean w(Context context, JSONObject jSONObject) {
        if (!n("pm_class", jSONObject)) {
            return false;
        }
        try {
            Class<?> cls = Class.forName("android.app.ApplicationPackageManager");
            PackageManager packageManager = context.getPackageManager();
            Field declaredField = cls.getDeclaredField("mPM");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(packageManager);
            String name = obj.getClass().getName();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Rl\u0005\u0007%s", "0", name);
            jSONObject.put("pm_class", name);
            try {
                InvocationHandler invocationHandler = Proxy.getInvocationHandler(obj);
                if (invocationHandler != null) {
                    String name2 = invocationHandler.getClass().getName();
                    Logger.logI("Pdd.IAO", "detectProxy pmProxyClass: " + name2, "0");
                    jSONObject.put("pm_proxy", name2);
                } else {
                    jSONObject.put("pm_proxy", name + "$null");
                }
            } catch (Exception unused) {
                jSONObject.put("pm_proxy", com.pushsdk.a.d);
            }
        } catch (Exception e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Rn\u0005\u0007%s", "0", e.toString());
        }
        return false;
    }

    private void x(Context context, JSONObject jSONObject) {
        try {
            if (n("bluetooth_enable", jSONObject)) {
                jSONObject.put("bluetooth_enable", BluetoothAdapter.getDefaultAdapter().isEnabled());
            }
            if (n("bluetooth_le", jSONObject)) {
                jSONObject.put("bluetooth_le", context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le"));
            }
        } catch (Exception unused) {
        }
    }

    private long y() {
        File file = new File("/system/build.prop");
        try {
            if (!l.G(file)) {
                return 0L;
            }
            return file.lastModified();
        } catch (SecurityException unused) {
            return 0L;
        }
    }

    public JSONObject b(Context context, Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            String remove = map.remove(BaseFragment.EXTRA_KEY_SCENE);
            boolean d = ab.f20514a.d();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074N3\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(d), remove);
            for (String str : map.keySet()) {
                jSONObject.put(str, l.h(map, str));
            }
            if (!map.containsKey("version")) {
                jSONObject.put("version", 12);
            }
            jSONObject.put("data_type", 1);
            jSONObject.put("process_id", Process.myPid());
            jSONObject.put("platform", "android");
            jSONObject.put("fingerprint", Build.FINGERPRINT);
            jSONObject.put("android_id", com.xunmeng.pinduoduo.sensitive_api.j.c.p(context, "com.xunmeng.pinduoduo.secure.old.InfoAppendOld"));
            if (n("board_platform", jSONObject)) {
                jSONObject.put("board_platform", com.xunmeng.pinduoduo.secure.d.a.j(context, "ro.board.platform"));
            }
            if (n("flavor", jSONObject)) {
                jSONObject.put("flavor", com.xunmeng.pinduoduo.secure.d.a.j(context, "ro.build.flavor"));
            }
            jSONObject.put("board", Build.BOARD);
            jSONObject.put("brand", Build.BRAND);
            jSONObject.put("manufactuer", Build.MANUFACTURER);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("product", Build.PRODUCT);
            jSONObject.put("device", Build.DEVICE);
            jSONObject.put("currentTime", System.currentTimeMillis());
            jSONObject.put("activeTime", SystemClock.elapsedRealtime());
            jSONObject.put("upTime", SystemClock.uptimeMillis());
            jSONObject.put("net_type", com.xunmeng.pinduoduo.secure.d.a.g(context));
            if (n("opertor_info", jSONObject)) {
                jSONObject.put("opertor_info", o(context));
            }
            if (n("cert_list", jSONObject)) {
                jSONObject.put("cert_list", p(context));
            }
            if (n("carrier_list", jSONObject)) {
                jSONObject.put("carrier_list", com.pushsdk.a.d);
            }
            if (n("cellinfo_list", jSONObject) && l.R("11", remove)) {
                jSONObject.put("cellinfo_list", q(context));
            } else {
                jSONObject.put("cellinfo_list", com.pushsdk.a.d);
            }
            if (n("market_list", jSONObject)) {
                jSONObject.put("market_list", r(context));
            }
            if (n("p29", jSONObject) && AbTest.isTrue("ab_extraso_p29_6640", true) && g.a()) {
                s(jSONObject, context, ab.f20514a.d());
            }
            if (n("wifi_list", jSONObject) && l.R("11", remove)) {
                jSONObject.put("wifi_list", t(context));
            } else {
                jSONObject.put("wifi_list", com.pushsdk.a.d);
            }
            if (n("locatin", jSONObject) && l.R("11", remove)) {
                jSONObject.put("locatin", u(context));
            } else {
                jSONObject.put("locatin", com.pushsdk.a.d);
            }
            if (n("locatin_mock", jSONObject)) {
                jSONObject.put("allow_mock_location", Settings.Secure.getInt(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.secure.old.a_1"), "mock_location", 0));
                if (this.m != null && Build.VERSION.SDK_INT >= 18) {
                    jSONObject.put("is_from_mock_provider", com.pushsdk.a.d + this.m.isFromMockProvider());
                } else {
                    jSONObject.put("is_from_mock_provider", com.pushsdk.a.d);
                }
            }
            if (n("running_process", jSONObject)) {
                jSONObject.put("running_process", g(context));
            }
            if (n("acc_server_list", jSONObject)) {
                jSONObject.put("acc_server_list", h(context));
            }
            if (n("lib_list", jSONObject)) {
                jSONObject.put("lib_list", v(context));
            }
            x(context, jSONObject);
            if (w(context, jSONObject)) {
                jSONObject.put("pm_class", com.pushsdk.a.d);
                jSONObject.put("pm_proxy", com.pushsdk.a.d);
            }
            jSONObject.put("display", Build.DISPLAY);
            if (n("prop", jSONObject)) {
                jSONObject.put("prop", y());
            }
            if (n("cpu", jSONObject)) {
                int z = z();
                jSONObject.put("cpuCore", z());
                jSONObject.put("cpuUsage", A());
                jSONObject.put("cpuFrequency", B(z));
            }
            if (n("gyroscopeSensor", jSONObject)) {
                jSONObject.put("gyroscopeSensor", F(context, 4));
            }
            if (n("lightSensor", jSONObject)) {
                jSONObject.put("lightSensor", F(context, 5));
            }
            if (n("volume", jSONObject)) {
                jSONObject.put("volume", G(context));
            }
            if (n("basebandversion", jSONObject)) {
                jSONObject.put("basebandversion1", com.xunmeng.pinduoduo.secure.d.a.j(context, "gsm.version.baseband"));
                jSONObject.put("basebandversion2", com.xunmeng.pinduoduo.secure.d.a.j(context, "cdma.version.baseband"));
            }
            boolean d2 = d & ab.f20514a.d();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074N5\u0005\u0007%s", "0", Boolean.valueOf(d2));
            jSONObject.put("foreground", d2);
            String jSONObject2 = jSONObject.toString();
            Logger.logD(com.pushsdk.a.d, "\u0005\u00074Nu\u0005\u0007%s", "0", jSONObject2);
            if (l.m(jSONObject2) > 500) {
                Logger.logV(com.pushsdk.a.d, "\u0005\u00074Nv\u0005\u0007%s", "0", i.a(jSONObject2, l.m(jSONObject2) - 500));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String g(Context context) {
        String str;
        ActivityManager activityManager;
        try {
            activityManager = (ActivityManager) context.getSystemService("activity");
        } catch (Exception e) {
            e = e;
            str = com.pushsdk.a.d;
        }
        if (activityManager == null) {
            return com.pushsdk.a.d;
        }
        List<ActivityManager.RunningServiceInfo> list = null;
        try {
            list = activityManager.getRunningServices(500);
        } catch (Throwable unused) {
        }
        if (list == null || list.size() <= 0) {
            return com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qi\u0005\u0007%s", "0", Integer.valueOf(list.size()));
        Iterator<ActivityManager.RunningServiceInfo> it = list.iterator();
        str = com.pushsdk.a.d;
        while (it.hasNext()) {
            try {
                str = str + it.next().process + "|";
            } catch (Exception e2) {
                e = e2;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074QK\u0005\u0007%s", "0", e.toString());
                return str;
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String h(Context context) {
        AccessibilityManager accessibilityManager;
        String str = com.pushsdk.a.d;
        try {
            accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        } catch (Exception unused) {
        }
        if (accessibilityManager == null) {
            return com.pushsdk.a.d;
        }
        List<AccessibilityServiceInfo> installedAccessibilityServiceList = accessibilityManager.getInstalledAccessibilityServiceList();
        if (installedAccessibilityServiceList != null && installedAccessibilityServiceList.size() != 0) {
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            for (AccessibilityServiceInfo accessibilityServiceInfo : installedAccessibilityServiceList) {
                str = str + accessibilityServiceInfo.getId() + "|" + enabledAccessibilityServiceList.contains(accessibilityServiceInfo) + ";";
            }
        }
        return str;
    }

    private boolean n(String str, JSONObject jSONObject) {
        boolean z = true;
        if (e.c(str)) {
            z = false;
            Logger.logD(com.pushsdk.a.d, "\u0005\u00074Nw\u0005\u0007%s", "0", str);
            try {
                jSONObject.put(str, com.pushsdk.a.d);
            } catch (JSONException unused) {
            }
        }
        return z;
    }

    public JSONArray d(Context context) {
        q(context);
        return c();
    }

    public JSONArray c() {
        return this.j;
    }

    public JSONArray e() {
        return this.k;
    }

    public Location f() {
        return this.m;
    }
}
