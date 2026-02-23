package com.xunmeng.pinduoduo.arch.vita.utils;

import android.app.PddActivityThread;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.constants.VitaConstants;
import com.xunmeng.pinduoduo.arch.vita.inner.VitaDownload;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.arch.vita.model.CompDownloadInfo;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8590a;

    public static void b(VitaConstants.ReportPatchCode reportPatchCode, CompDownloadInfo compDownloadInfo) {
        k.a k;
        String str;
        boolean z;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{reportPatchCode, compDownloadInfo}, null, f8590a, true, 4614).f1422a || compDownloadInfo == null || reportPatchCode == null || (k = k()) == null) {
            return;
        }
        VitaDownload.PatchType a2 = VitaDownload.a(compDownloadInfo, compDownloadInfo.downloadingMeta.first);
        if (a2 != VitaDownload.PatchType.BR_DIFF && a2 != VitaDownload.PatchType.BR_FULL) {
            if (a2 != VitaDownload.PatchType.Z7_DIFF && a2 != VitaDownload.PatchType.Z7_FULL) {
                str = "zip";
            } else {
                str = "7z";
            }
        } else {
            str = "br";
        }
        q b = q.a("eventType", reportPatchCode.name).b("componentId", f.a(compDownloadInfo.remoteInfo.uniqueName));
        if (a2 != VitaDownload.PatchType.BR_DIFF && a2 != VitaDownload.PatchType.Z7_DIFF && a2 != VitaDownload.PatchType.ZIP_DIFF) {
            z = false;
        } else {
            z = true;
        }
        q b2 = b.b("isDiff", String.valueOf(z)).b("compressType", str).b("verifySignResult", String.valueOf(compDownloadInfo.verifySignResult)).b("isSupportZipDiff", String.valueOf(compDownloadInfo.isSupportZipDiff)).b("isZipDiffPackage", String.valueOf(compDownloadInfo.isZipDiffPackage)).b("processName", AppUtils.d(PddActivityThread.currentApplication().getApplicationContext())).b("isFileSeparatePatchCompId", String.valueOf(com.xunmeng.pinduoduo.arch.vita.b.a.j().c(compDownloadInfo.remoteInfo.uniqueName)));
        if (!TextUtils.isEmpty(compDownloadInfo.zipDiffFiles)) {
            b2.b("zipDiffFiles", compDownloadInfo.zipDiffFiles);
        }
        k.a("component_update_status", b2.c(), l(compDownloadInfo).b("event", reportPatchCode.name).b("old_version", compDownloadInfo.localVersion).b("is_full", String.valueOf((a2 == VitaDownload.PatchType.BR_FULL || a2 == VitaDownload.PatchType.Z7_FULL || a2 == VitaDownload.PatchType.ZIP_FULL) ? true : true)).b("is_degrade", String.valueOf(compDownloadInfo.isDegrade)).b("downloadUrl", compDownloadInfo.downloadUrl).b("isFrag", String.valueOf(compDownloadInfo.isFrag)).b("ext", o.b(q.a("status", String.valueOf(reportPatchCode.value)).b("patch_type", String.valueOf(a2.id)).b("security_level", String.valueOf(compDownloadInfo.remoteInfo.securityLevel)).b("security_version", String.valueOf(com.xunmeng.pinduoduo.arch.vita.b.a.s().a())).c())).c(), q.a("downloadSize", Float.valueOf(compDownloadInfo.downloadSize)).c(), q.a("downloadTime", Long.valueOf(compDownloadInfo.downloadTime)).b("decryptTime", Long.valueOf(compDownloadInfo.decryptTime)).b("decompressTime", Long.valueOf(compDownloadInfo.decompressTime)).b("verifySignSize", Long.valueOf(compDownloadInfo.verifySignSize)).b("verifySignTime", Long.valueOf(compDownloadInfo.verifySignTime)).b("patchTime", Long.valueOf(compDownloadInfo.patchTime)).b("patchUpgradeTime", Long.valueOf(compDownloadInfo.patchUpgradeTime)).c());
    }

    public static void c(List<CompDownloadInfo> list) {
        k.a k;
        if (!com.android.efix.d.c(new Object[]{list}, null, f8590a, true, 4624).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                CompDownloadInfo compDownloadInfo = (CompDownloadInfo) V.next();
                if (compDownloadInfo != null && (k = k()) != null) {
                    k.a("component_update_status", null, l(compDownloadInfo).b("event", "perceive_version").c(), null, null);
                }
            }
        }
    }

    public static void d(String str, long j, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{str, new Long(j), str2, str3}, null, f8590a, true, 4649).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "compId", f.a(str));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", str3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "size", Float.valueOf(((float) j) / 1024.0f));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "version", str2);
        m.c("deletableManualComponents", hashMap, hashMap2, hashMap3, null);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072D0\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", str, str2, Long.valueOf(j));
    }

    public static void e(String str, long j, String str2) {
        if (com.android.efix.d.c(new Object[]{str, new Long(j), str2}, null, f8590a, true, 4654).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "dirName", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "size", Float.valueOf(((float) j) / 1024.0f));
        m.c("deletableManualComponents", hashMap, hashMap2, hashMap3, null);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072D8\u0005\u0007%s\u0005\u0007%d", "0", str, Long.valueOf(j));
    }

    public static String f(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, null, f8590a, true, 4658);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!AbTest.instance().isFlowControl("ab_vita_clean_comp_5890", true)) {
            return str2;
        }
        com.xunmeng.pinduoduo.arch.vita.b h = com.xunmeng.pinduoduo.arch.vita.b.a.h();
        if (h == null) {
            return str2;
        }
        return h.c(str, str2);
    }

    public static void g(String str, boolean z, String str2, String str3, long j, boolean z2) {
        k.a k;
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), str2, str3, new Long(j), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f8590a, true, 4662).f1422a || (k = k()) == null) {
            return;
        }
        Map<String, String> c = q.a("compId", f.a(str)).b("hit", String.valueOf(z)).b("isSo", String.valueOf(m(str))).b("isFetching", String.valueOf(z2)).b("processName", AppUtils.d(PddActivityThread.currentApplication().getApplicationContext())).b("deviceOptExpValue", f("ab_storage_low_system_device_opt", "0")).c();
        if (str2 == null) {
            str2 = com.pushsdk.a.d;
        }
        k.a("firstHit", c, q.a("relativePath", str2).b("version", str3).c(), null, q.a("firstLoadTime", Long.valueOf(j)).c());
    }

    public static void h(VitaConstants.ReportPatchCode reportPatchCode, String str, String str2, String str3, long j) {
        k.a k;
        if (com.android.efix.d.c(new Object[]{reportPatchCode, str, str2, str3, new Long(j)}, null, f8590a, true, 4670).f1422a || (k = k()) == null) {
            return;
        }
        Map<String, String> c = q.a("eventType", reportPatchCode.name).b("componentId", f.a(str)).c();
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(c, "updateResult", str2);
        }
        k.a("file_sep_patch", c, q.a("errorMsg", str3).c(), null, q.a("costTime", Long.valueOf(j)).c());
    }

    public static void i(VitaConstants.ReportMoveDiffCode reportMoveDiffCode, String str, String str2, String str3, long j) {
        k.a k;
        if (com.android.efix.d.c(new Object[]{reportMoveDiffCode, str, str2, str3, new Long(j)}, null, f8590a, true, 4675).f1422a || (k = k()) == null) {
            return;
        }
        Map<String, String> c = q.a("eventType", reportMoveDiffCode.name).b("componentId", f.a(str)).b("isSo", String.valueOf(m(str))).c();
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(c, "updateResult", str2);
        }
        k.a("move_comp_patch", c, q.a("errorMsg", str3).c(), null, q.a("costTime", Long.valueOf(j)).c());
    }

    public static void j(String str, String str2, String str3, String str4, String str5) {
        k.a k;
        if (!com.android.efix.d.c(new Object[]{str, str2, str3, str4, str5}, null, f8590a, true, 4677).f1422a && (k = k()) != null && str2 != null && str3 != null) {
            k.a("move_comp_patch", q.a("eventType", "opt_del_big_version").b("componentId", f.a(str)).b("isSo", String.valueOf(m(str))).c(), q.a("comp_version", str2).b("comp_v_version", str4).b("build_in_version", str3).b("build_in_v_version", str5).c(), null, null);
        }
    }

    private static k.a k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8590a, true, 4639);
        if (c.f1422a) {
            return (k.a) c.b;
        }
        return com.xunmeng.pinduoduo.arch.vita.b.a.k();
    }

    private static q<String> l(CompDownloadInfo compDownloadInfo) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{compDownloadInfo}, null, f8590a, true, 4646);
        if (c.f1422a) {
            return (q) c.b;
        }
        return q.a("resource_type", "component").b("resource_id", f.a(compDownloadInfo.remoteInfo.uniqueName)).b("resource_version", compDownloadInfo.remoteInfo.version).b("data_version", "0.0.1");
    }

    private static boolean m(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f8590a, true, 4666);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("com.xunmeng.pinduoduo.v64") || str.startsWith("com.xunmeng.pinduoduo.v7a");
    }
}
