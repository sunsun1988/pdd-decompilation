package com.xunmeng.pinduoduo.basekit.commonutil;

import android.os.Build;
import android.os.PddSystemProperties;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotRomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.e;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static String g;

    public static String a() {
        if (g == null) {
            e a2 = e.a();
            String b = a2.b(BotRomOsUtil.KEY_VERSION_VIVO);
            if (TextUtils.isEmpty(b)) {
                b = a2.b(BotRomOsUtil.KEY_VERSION_OPPO);
                if (TextUtils.isEmpty(b)) {
                    b = a2.b("ro.build.version.oplusrom");
                    if (TextUtils.isEmpty(b)) {
                        b = a2.b("ro.build.version.emui");
                        if (TextUtils.isEmpty(b)) {
                            b = a2.b(BotRomOsUtil.KEY_VERSION_MIUI);
                            if (TextUtils.isEmpty(b)) {
                                b = a2.b(BotRomOsUtil.KEY_VERSION_SMARTISAN);
                                if (TextUtils.isEmpty(b)) {
                                    b = Build.DISPLAY;
                                }
                            }
                        }
                    }
                }
            }
            if (b == null) {
                b = com.pushsdk.a.d;
            }
            g = b;
        }
        return g;
    }

    public static String b() {
        String str = Build.MODEL;
        try {
        } catch (Throwable th) {
            Logger.i("getMarketModel", th);
        }
        if (!"oppo".equalsIgnoreCase(Build.MANUFACTURER) && !"realme".equalsIgnoreCase(Build.MANUFACTURER)) {
            if ("vivo".equalsIgnoreCase(Build.MANUFACTURER)) {
                str = PddSystemProperties.get("ro.vivo.market.name", Build.MODEL);
            } else if ("huawei".equalsIgnoreCase(Build.MANUFACTURER)) {
                str = PddSystemProperties.get("ro.config.marketing_name", Build.MODEL);
            } else if ("honor".equalsIgnoreCase(Build.MANUFACTURER)) {
                str = PddSystemProperties.get("ro.config.marketing_name", Build.MODEL);
            } else if ("xiaomi".equalsIgnoreCase(Build.MANUFACTURER)) {
                str = PddSystemProperties.get("ro.product.marketname", Build.MODEL);
            } else if ("oneplus".equalsIgnoreCase(Build.MANUFACTURER)) {
                if (RomOsUtil.B()) {
                    str = h();
                } else {
                    str = PddSystemProperties.get("ro.display.series", Build.MODEL);
                }
            } else if ("zuk".equalsIgnoreCase(Build.MANUFACTURER)) {
                str = PddSystemProperties.get("ro.zuk.product.market", Build.MODEL);
            } else if ("lenovo".equalsIgnoreCase(Build.MANUFACTURER)) {
                str = PddSystemProperties.get("ro.zuk.product.market", Build.MODEL);
            } else {
                str = Build.MODEL;
            }
            return str;
        }
        str = h();
        return str;
    }

    public static String c() {
        String str;
        String str2 = Build.DISPLAY;
        try {
            if (!"oppo".equalsIgnoreCase(Build.MANUFACTURER) && !"realme".equalsIgnoreCase(Build.MANUFACTURER)) {
                if ("vivo".equalsIgnoreCase(Build.MANUFACTURER)) {
                    str = PddSystemProperties.get("ro.vivo.product.version", "vivo");
                } else if ("huawei".equalsIgnoreCase(Build.MANUFACTURER)) {
                    if (Build.VERSION.SDK_INT < 26) {
                        str = Build.DISPLAY;
                    } else if (Build.VERSION.SDK_INT < 28) {
                        str = Build.DISPLAY;
                    } else {
                        str = PddSystemProperties.get("hwouc.hwpatch.version", Build.VERSION.INCREMENTAL);
                    }
                } else if ("xiaomi".equalsIgnoreCase(Build.MANUFACTURER)) {
                    str = Build.VERSION.INCREMENTAL;
                } else if ("meizu".equalsIgnoreCase(Build.MANUFACTURER)) {
                    str = Build.DISPLAY;
                } else if ("oneplus".equalsIgnoreCase(Build.MANUFACTURER)) {
                    if (RomOsUtil.B()) {
                        str = PddSystemProperties.get("ro.build.ota.versionname", Build.DISPLAY);
                    } else {
                        str = Build.DISPLAY;
                    }
                } else if ("zuk".equalsIgnoreCase(Build.MANUFACTURER)) {
                    str = Build.VERSION.INCREMENTAL;
                } else if ("lenovo".equalsIgnoreCase(Build.MANUFACTURER)) {
                    str = Build.VERSION.INCREMENTAL;
                } else {
                    str = Build.DISPLAY;
                }
                return str;
            }
            str = PddSystemProperties.get("ro.build.ota.versionname", Build.DISPLAY);
            return str;
        } catch (Throwable th) {
            Logger.i("getRomVersion", th);
            return str2;
        }
    }

    public static String d() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (RomOsUtil.a()) {
                String str = PddSystemProperties.get("ro.huawei.build.version.security_patch");
                if (!TextUtils.isEmpty(str)) {
                    return str;
                }
            }
            return Build.VERSION.SECURITY_PATCH;
        }
        return PddSystemProperties.get("ro.build.version.security_patch");
    }

    public static String e() {
        try {
            return PddSystemProperties.get("ro.build.date", com.pushsdk.a.d);
        } catch (Throwable th) {
            Logger.i("getBuildDate", th);
            return com.pushsdk.a.d;
        }
    }

    public static int f() {
        try {
            return PddSystemProperties.getInt("ro.product.first_api_level", 15);
        } catch (Throwable th) {
            Logger.i("getFirstApiLevel", th);
            return 15;
        }
    }

    private static String h() {
        String str = PddSystemProperties.get("ro.vendor.oplus.market.name", com.pushsdk.a.d);
        if (TextUtils.isEmpty(str)) {
            return PddSystemProperties.get("ro.oppo.market.name", Build.MODEL);
        }
        return str;
    }
}
