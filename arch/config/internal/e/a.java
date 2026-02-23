package com.xunmeng.pinduoduo.arch.config.internal.e;

import com.xunmeng.core.log.Logger;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8207a;

    public static void b(String str) {
        if (com.android.efix.d.c(new Object[]{str}, null, f8207a, true, 4160).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "perceive_version").b("perceiveType", str).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportPerceive map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void f(boolean z, boolean z2, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3}, null, f8207a, true, 4176).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "verify_start").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str3).b("oldVersion", str).b("newVersion", str2).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportVerifyStart map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void g(boolean z, boolean z2, long j, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j), str, str2, str3}, null, f8207a, true, 4178).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "verify_succ").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str3).b("oldVersion", str).b("newVersion", str2).c();
        Map c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("verifyTime", Long.valueOf(j)).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportVerifySucc map: " + c + " longMap: " + c2, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, c2);
    }

    public static void h(boolean z, boolean z2, String str, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3, str4}, null, f8207a, true, 4182).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "verify_fail").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str4).b("oldVersion", str).b("newVersion", str2).b("verify_fail_reason_msg", str3).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportVerifyFail map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void i(boolean z, boolean z2, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3}, null, f8207a, true, 4184).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "decrypt_start").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str3).b("oldVersion", str).b("newVersion", str2).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportDecryptStart map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void j(boolean z, boolean z2, long j, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j), str, str2, str3}, null, f8207a, true, 4186).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "decrypt_succ").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str3).b("oldVersion", str).b("newVersion", str2).c();
        Map c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("decryptTime", Long.valueOf(j)).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportDecryptSucc map: " + c + " longMap: " + c2, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, c2);
    }

    public static void k(boolean z, boolean z2, String str, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3, str4}, null, f8207a, true, 4188).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "decrypt_fail").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str4).b("oldVersion", str).b("newVersion", str2).b("decrypt_fail_reason_msg", str3).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportDecryptFail map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void l(boolean z, boolean z2, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3}, null, f8207a, true, 4190).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "decompress_start").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str3).b("oldVersion", str).b("newVersion", str2).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportDecompressStart map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void m(boolean z, boolean z2, long j, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j), str, str2, str3}, null, f8207a, true, 4192).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "decompress_succ").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str3).b("oldVersion", str).b("newVersion", str2).c();
        Map c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("decompressTime", Long.valueOf(j)).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportDecompressSucc map: " + c + " longMap: " + c2, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, c2);
    }

    public static void n(boolean z, boolean z2, String str, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3, str4}, null, f8207a, true, 4196).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "decompress_fail").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str4).b("oldVersion", str).b("newVersion", str2).b("decompress_fail_reason_msg", str3).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportDecompressFail map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void o(boolean z, boolean z2, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3}, null, f8207a, true, 4200).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "diff_start").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str3).b("oldVersion", str).b("newVersion", str2).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportDiffStart map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void p(boolean z, boolean z2, long j, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j), str, str2, str3}, null, f8207a, true, 4203).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "diff_succ").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str3).b("oldVersion", str).b("newVersion", str2).c();
        Map c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("diffTime", Long.valueOf(j)).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportDiffSucc map: " + c + " longMap: " + c2, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, c2);
    }

    public static void q(boolean z, boolean z2, String str, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3, str4}, null, f8207a, true, 4207).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "diff_fail").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str4).b("oldVersion", str).b("newVersion", str2).b("diff_fail_reason_msg", str3).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportDiffFail map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void r(boolean z, boolean z2, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3}, null, f8207a, true, 4211).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "md5_check_start").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str3).b("oldVersion", str).b("newVersion", str2).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportMd5CheckStart map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void s(boolean z, boolean z2, long j, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j), str, str2, str3}, null, f8207a, true, 4214).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "md5_check_succ").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str3).b("oldVersion", str).b("newVersion", str2).c();
        Map c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("md5Time", Long.valueOf(j)).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportMd5CheckSucc map: " + c + " longMap: " + c2, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, c2);
    }

    public static void t(boolean z, boolean z2, String str, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3, str4}, null, f8207a, true, 4216).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "md5_check_fail").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str4).b("oldVersion", str).b("newVersion", str2).b("md5_fail_reason_msg", str3).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportMd5CheckFail map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void u(boolean z, boolean z2, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3}, null, f8207a, true, 4218).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "save_start").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str3).b("oldVersion", str).b("newVersion", str2).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportSaveStart map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void w(boolean z, boolean z2, String str, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3, str4}, null, f8207a, true, 4224).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "save_fail").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str4).b("oldVersion", str2).b("newVersion", str3).b("save_fail_reason_msg", str).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportSaveFail map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void c(boolean z, boolean z2, String str, long j, String str2, String str3, String str4, String str5, boolean z3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, new Long(j), str2, str3, str4, str5, new Byte(z3 ? (byte) 1 : (byte) 0)}, null, f8207a, true, 20945).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "download_start").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str).b("oldVersion", str2).b("newVersion", str3).b("downloadUrl", str4).b("frozen_time", str5).b("use_system_call", String.valueOf(z3)).c();
        Map c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("start_download_time", Long.valueOf(j)).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportDownloadStart map: " + c + " longMap: " + c2, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, c2);
    }

    public static void d(boolean z, boolean z2, long j, String str, String str2, String str3, String str4, int i, boolean z3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j), str, str2, str3, str4, new Integer(i), new Byte(z3 ? (byte) 1 : (byte) 0)}, null, f8207a, true, 20951).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "download_succ").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str3).b("oldVersion", str).b("newVersion", str2).b("downloadUrl", str4).b("download_size", String.valueOf(i)).b("use_system_call", String.valueOf(z3)).c();
        Map c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("downloadTime", Long.valueOf(j)).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportDownloadSucc map: " + c + " longMap: " + c2, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, c2);
    }

    public static void e(boolean z, boolean z2, String str, String str2, String str3, String str4, String str5, boolean z3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, str3, str4, str5, new Byte(z3 ? (byte) 1 : (byte) 0)}, null, f8207a, true, 20959).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "download_fail").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("perceiveType", str4).b("oldVersion", str).b("newVersion", str2).b("downloadUrl", str5).b("download_fail_reason_msg", str3).b("use_system_call", String.valueOf(z3)).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportDownloadFail map: " + c, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, null);
    }

    public static void v(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, long j8, String str, String str2, String str3, long j9, String str4) {
        if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2), new Long(j3), new Long(j4), new Long(j5), new Long(j6), new Long(j7), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j8), str, str2, str3, new Long(j9), str4}, null, f8207a, true, 4220).f1422a) {
            return;
        }
        Map c = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("event", "save_succ").b("isDiff", String.valueOf(z)).b("isDownGrade", String.valueOf(z2)).b("oldVersion", str).b("newVersion", str2).b("downgrade_type", str3).b("perceiveType", str4).c();
        Map c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a("downloadTime", Long.valueOf(j)).b("verifyTime", Long.valueOf(j2)).b("decryptTime", Long.valueOf(j3)).b("decompressTime", Long.valueOf(j4)).b("diffTime", Long.valueOf(j5)).b("md5Time", Long.valueOf(j6)).b("saveTime", Long.valueOf(j7)).b("updateFinishTime", Long.valueOf(j8)).b("downgrade_pre_time", Long.valueOf(j9)).c();
        Logger.logI("PinRC.ConfigReportUpdate", "reportSaveSuccess map: " + c + " longMap:" + c2, "0");
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10845L, c, null, c2);
    }
}
