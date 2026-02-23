package com.xunmeng.pinduoduo.volantis.kenithelper.b;

import android.os.SystemClock;
import com.xunmeng.pinduoduo.common_upgrade.report.PatchReportAction;
import xmg.mobilebase.kenit.loader.shareutil.ShareLoadReport;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static long j = 0;
    private static long k = 0;
    private static String l = "";
    private static String m = "";

    public static String e(int i) {
        if (i != -7) {
            if (i != -5) {
                if (i != -4) {
                    if (i != -3) {
                        if (i != -2) {
                            if (i != -1) {
                                switch (i) {
                                    case -24:
                                        return "patch_condition_not_satisfied";
                                    case -23:
                                        return "patch_crash_limit";
                                    case -22:
                                        return "patch_memory_limit";
                                    case -21:
                                        return "patch_rom_space";
                                    case -20:
                                        return "patch_google_play_channel";
                                    default:
                                        return "unknown";
                                }
                            }
                            return "patch_disable";
                        }
                        return "patch_not_exist";
                    }
                    return "patch_running";
                }
                return "patch_in_service";
            }
            return "patch_jit";
        }
        return "patch_retry_count_limit";
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.volantis.kenithelper.b.b$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f25255a;

        static {
            int[] iArr = new int[PatchReportAction.values().length];
            f25255a = iArr;
            try {
                iArr[PatchReportAction.DownloadBegin.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25255a[PatchReportAction.DownloadOk.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25255a[PatchReportAction.DownloadFail.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25255a[PatchReportAction.InstallBegin.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25255a[PatchReportAction.InstallOk.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25255a[PatchReportAction.InstallFail.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25255a[PatchReportAction.LoadOk.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25255a[PatchReportAction.LoadFail.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25255a[PatchReportAction.PatchClear.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static String a(PatchReportAction patchReportAction) {
        if (patchReportAction == null) {
            return com.pushsdk.a.d;
        }
        switch (AnonymousClass1.f25255a[patchReportAction.ordinal()]) {
            case 1:
                return "download_start";
            case 2:
                return "download_success";
            case 3:
                return "download_fail";
            case 4:
                return "patch_start";
            case 5:
                return "patch_success";
            case 6:
                return "patch_fail";
            case 7:
                return "load_success";
            case 8:
                return "load_fail";
            case 9:
                return "patch_clear";
            default:
                return com.pushsdk.a.d;
        }
    }

    public static long d(PatchReportAction patchReportAction) {
        long uptimeMillis;
        long j2;
        if (patchReportAction == null) {
            return 0L;
        }
        int i = AnonymousClass1.f25255a[patchReportAction.ordinal()];
        if (i != 2 && i != 3) {
            if (i != 5 && i != 6) {
                if (i != 7 && i != 8) {
                    return 0L;
                }
                uptimeMillis = com.xunmeng.pinduoduo.volantis.kenithelper.a.b;
                j2 = com.xunmeng.pinduoduo.volantis.kenithelper.a.f25254a;
            } else {
                uptimeMillis = SystemClock.uptimeMillis();
                j2 = k;
            }
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
            j2 = j;
        }
        return uptimeMillis - j2;
    }

    public static String h(PatchReportAction patchReportAction) {
        if (patchReportAction == null) {
            return com.pushsdk.a.d;
        }
        int i = AnonymousClass1.f25255a[patchReportAction.ordinal()];
        if (i != 3) {
            if (i != 6) {
                return i != 8 ? com.pushsdk.a.d : ShareLoadReport.errorCodeToType(com.xunmeng.pinduoduo.volantis.kenithelper.a.e());
            }
            return m;
        }
        return l;
    }

    public static void i(PatchReportAction patchReportAction) {
        if (patchReportAction == null) {
            return;
        }
        int i = AnonymousClass1.f25255a[patchReportAction.ordinal()];
        if (i != 2 && i != 3) {
            if (i == 5 || i == 6) {
                k = 0L;
                m = com.pushsdk.a.d;
                return;
            }
            return;
        }
        j = 0L;
        l = com.pushsdk.a.d;
    }

    public static void b() {
        j = SystemClock.uptimeMillis();
    }

    public static void c() {
        k = SystemClock.uptimeMillis();
    }

    public static void f(String str) {
        l = str;
    }

    public static void g(String str) {
        m = str;
    }
}
