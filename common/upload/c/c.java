package com.xunmeng.pinduoduo.common.upload.c;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.upload.constants.UploadFileConstant;
import com.xunmeng.pinduoduo.common.upload.entity.a;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    public static void a(com.xunmeng.pinduoduo.common.upload.entity.a aVar, com.xunmeng.pinduoduo.common.upload.entity.k kVar, com.xunmeng.pinduoduo.common.upload.task.b bVar) {
        String str;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        String str3;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        String aH;
        String str4;
        Object obj12;
        Object obj13;
        Object obj14;
        String str5;
        Object obj15;
        Logger.logI("Galerie.Upload.AbnormalUploadReporterNew", "CMT, errorEntity:" + kVar.toString(), "0");
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "AppId", aVar.ax());
        if (aVar.aw() == 0) {
            str = "PUBLIC_NETWORK";
        } else {
            str = "OFFICE_NETWORK";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "NetworkEnvironment", str);
        if (aVar.az()) {
            str2 = "Debug";
        } else {
            str2 = "Release";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ReleaseOrDebug", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "BucketTag", aVar.aD());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsReplaceUrl", String.valueOf(kVar.i()));
        String str6 = "yes";
        if (kVar.b() == 0) {
            obj = "yes";
        } else {
            obj = "no";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsSuccess", obj);
        String str7 = "false";
        if (aVar.aQ() <= 0) {
            obj2 = "false";
        } else {
            obj2 = "true";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsRetry", obj2);
        if (aVar.ba()) {
            obj3 = "yes";
        } else {
            obj3 = "no";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsNoSignatureUpload", obj3);
        if (aVar.an()) {
            obj4 = "yes";
        } else {
            obj4 = "no";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsParallel", obj4);
        if (!aVar.au()) {
            str6 = "no";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsOldUpload", str6);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "RwOverTime", String.valueOf(com.xunmeng.pinduoduo.pdddiinterface.a.f18964a));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "CoOverTime", String.valueOf(com.xunmeng.pinduoduo.pdddiinterface.a.b));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ExceptionCode", String.valueOf(g.a(kVar.g())));
        if (!aVar.aK()) {
            obj5 = "false";
        } else {
            obj5 = "true";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsCustomUploadHost", obj5);
        if (aVar instanceof com.xunmeng.pinduoduo.common.upload.entity.e) {
            com.xunmeng.pinduoduo.common.upload.entity.e eVar = (com.xunmeng.pinduoduo.common.upload.entity.e) aVar;
            if (eVar.bQ() != null) {
                str5 = "imageBytes";
            } else {
                str5 = "imageFile";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "UploadFileType", str5);
            if (!eVar.bZ()) {
                obj15 = "false";
            } else {
                obj15 = "true";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "GetExifSuccess", obj15);
            if (eVar.bX()) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "IsExifSensitive", "true");
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "SensitiveExifInfo", eVar.cb());
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "ImageOperationType", eVar.cd());
        } else {
            if (aVar.ay() == 1) {
                str3 = "largeFile";
            } else {
                str3 = "normalFile";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "UploadFileType", str3);
            com.xunmeng.pinduoduo.common.upload.entity.d dVar = (com.xunmeng.pinduoduo.common.upload.entity.d) aVar;
            if (!dVar.ca()) {
                obj6 = "false";
            } else {
                obj6 = "true";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsCreateMedia", obj6);
            if (!dVar.ce()) {
                obj7 = "false";
            } else {
                obj7 = "true";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsBoostMediaHandling", obj7);
            if (!dVar.cs()) {
                obj8 = "false";
            } else {
                obj8 = "true";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "UseBreakPoint", obj8);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "SearchBreakPointStatus", dVar.cA());
            if (!dVar.cD()) {
                obj9 = "false";
            } else {
                obj9 = "true";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "IsPartOverMaxSize", obj9);
            if (!dVar.cH()) {
                obj10 = "false";
            } else {
                obj10 = "true";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "IsMatchQuickUpload", obj10);
            if (!dVar.cE()) {
                obj11 = "false";
            } else {
                obj11 = "true";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "IsEnableQuickUpload", obj11);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "MediaType", aVar.aE());
        if (aVar.aH() == null) {
            aH = "null";
        } else {
            aH = aVar.aH();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "MediaTypeCheck", aH);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "FilePath", aVar.aC());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "LinkUrl", kVar.h());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "RetryTime", String.valueOf(aVar.aQ()));
        if (aVar.ay() != 1) {
            str4 = "0";
        } else {
            str4 = String.valueOf(aVar.aX());
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "PartRetryTime", str4);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "ErrorMessage", kVar.c());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "ErrorCodeValue", String.valueOf(kVar.b()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "ResponseMessage", kVar.e());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ResponseCodeValue", String.valueOf(kVar.d()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "ExceptionInfo", kVar.g().toString());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "CustomErrorInfo", kVar.j());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "SplitThreshold", String.valueOf(com.xunmeng.pinduoduo.common.upload.a.a.o().y()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "SplitPartSize", String.valueOf(com.xunmeng.pinduoduo.common.upload.a.a.o().z()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "CustomInputStreamReadSize", String.valueOf(com.xunmeng.pinduoduo.common.upload.a.a.o().A()));
        if (!com.xunmeng.pinduoduo.common.upload.a.a.o().H()) {
            obj12 = "false";
        } else {
            obj12 = "true";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "IsSingleThreadpool", obj12);
        if (!com.xunmeng.pinduoduo.common.upload.a.a.o().G()) {
            obj13 = "false";
        } else {
            obj13 = "true";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "IsReSplit", obj13);
        if (!com.xunmeng.pinduoduo.common.upload.a.a.o().I()) {
            obj14 = "false";
        } else {
            obj14 = "true";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "IsEnableCustomInputStreamModel", obj14);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "CustomUploadHost", aVar.aJ());
        if (aVar.bI()) {
            str7 = "true";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "IsUploadApiPrefix", str7);
        long ar = aVar.ar();
        long currentTimeMillis = System.currentTimeMillis() - aVar.ar();
        if (ar != 0 && currentTimeMillis >= 0 && currentTimeMillis <= 36000000) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "CostTime", Long.valueOf(System.currentTimeMillis() - aVar.ar()));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "CostTime", 0L);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "UploadSize", Long.valueOf(aVar.be()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "SpeedLimitKB", aVar.bj());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "MaxParallelNum", Long.valueOf(aVar.bx()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "MaxProgressGap", Long.valueOf(aVar.bA()));
        int i = 0;
        for (Map.Entry<Integer, Integer> entry : aVar.aU().entrySet()) {
            i = Math.max(i, p.b(entry.getValue()));
        }
        Logger.logD("Galerie.Upload.AbnormalUploadReporterNew", "CMT, maxTotalRetry:" + i, "0");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "MaxTotalRetry", Long.valueOf(((long) aVar.aQ()) + ((long) i)));
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(GalerieService.APPID_OTHERS, aVar.ax())) {
            com.xunmeng.pinduoduo.common.upload.b.d customReporter = GalerieService.getInstance().getGalerieInnerImpl().getCustomReporter();
            if (customReporter != null) {
                com.xunmeng.pinduoduo.common.upload.b.a bE = aVar.bE();
                if (bE != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "CustomSignatureUrl", bE.a());
                }
                customReporter.a(hashMap, hashMap2, hashMap3, null);
                return;
            }
            return;
        }
        ITracker.PMMReport().customReport(new c.a().q(10673L).l(hashMap).n(hashMap2).o(hashMap3).v());
        try {
            if (AbTest.isTrue("ab_enable_use_new_galeria_report_67700", false)) {
                b(aVar, kVar, bVar);
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073dT\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
        }
    }

    public static void b(com.xunmeng.pinduoduo.common.upload.entity.a aVar, com.xunmeng.pinduoduo.common.upload.entity.k kVar, com.xunmeng.pinduoduo.common.upload.task.b bVar) {
        String str;
        String valueOf;
        String str2;
        String str3;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        long j;
        long j2;
        String str4;
        String str5;
        String str6;
        Object obj6;
        String str7;
        Object obj7;
        Object obj8;
        String str8;
        Object obj9;
        Object obj10;
        String str9;
        long j3;
        Object obj11;
        Object obj12;
        Iterator<Map.Entry<Integer, Integer>> it;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        String str10;
        String str11;
        String str12;
        Object obj17;
        Object obj18;
        Object obj19;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        String aD = aVar.aD();
        UploadFileConstant.UploadTaskType d = bVar.d();
        if (d == UploadFileConstant.UploadTaskType.IMAGE_UPLOAD) {
            str = "0";
        } else if (d == UploadFileConstant.UploadTaskType.FILE_UPLOAD || (d != UploadFileConstant.UploadTaskType.VIDEO_UPLOAD && d != UploadFileConstant.UploadTaskType.VIDEO_PIPELINE_UPLOAD)) {
            str = "1";
        } else {
            str = GalerieService.APPID_C;
        }
        int b = kVar.b();
        if (b == 0) {
            valueOf = "200";
        } else if (kVar.f() != 0) {
            valueOf = String.valueOf(kVar.f());
        } else {
            int a2 = g.a(kVar.g());
            if (a2 != 0) {
                valueOf = String.valueOf(a2);
            } else {
                valueOf = String.valueOf(b);
            }
        }
        a.C0601a ae = aVar.ae();
        if (ae == null) {
            str2 = "1";
            str3 = com.pushsdk.a.d;
            obj = "yes";
            obj2 = "no";
            obj3 = obj2;
            obj4 = obj3;
            obj5 = obj4;
            j = 0;
            j2 = 0;
            str4 = str3;
            str5 = str4;
        } else {
            String str13 = ae.f13822a;
            if (!TextUtils.isEmpty(str13)) {
                str10 = com.xunmeng.pinduoduo.net_base.hera.a.f.b(str13);
            } else {
                str10 = com.pushsdk.a.d;
            }
            String str14 = ae.b;
            if (TextUtils.isEmpty(str14)) {
                str2 = "1";
                str11 = com.pushsdk.a.d;
            } else {
                str11 = com.xunmeng.pinduoduo.net_base.hera.a.f.b(str14);
                str2 = "1";
            }
            String str15 = ae.c;
            if (!TextUtils.isEmpty(str15)) {
                str12 = com.xunmeng.pinduoduo.net_base.hera.a.f.b(str15);
            } else {
                str12 = com.pushsdk.a.d;
            }
            if (ae.d) {
                obj17 = "yes";
            } else {
                obj17 = "no";
            }
            if (ae.e) {
                obj18 = "yes";
            } else {
                obj18 = "no";
            }
            if (ae.f) {
                obj19 = "yes";
            } else {
                obj19 = "no";
            }
            String str16 = str10;
            j2 = ae.h;
            long j4 = ae.g;
            str3 = str12;
            obj2 = obj17;
            obj = "yes";
            str4 = str16;
            Object obj20 = obj19;
            obj5 = "no";
            str5 = str11;
            obj3 = obj18;
            j = j4;
            obj4 = obj20;
        }
        if (aVar.bk()) {
            str6 = "0";
            obj6 = obj;
        } else {
            str6 = "0";
            obj6 = obj5;
        }
        if (aVar.ba()) {
            str7 = com.pushsdk.a.d;
            obj7 = obj;
        } else {
            str7 = com.pushsdk.a.d;
            obj7 = obj5;
        }
        if (p.c(aVar.bj()) > 0) {
            obj8 = obj;
        } else {
            obj8 = obj5;
        }
        Object obj21 = obj8;
        if (aVar.ay() != 2 && !(aVar instanceof com.xunmeng.pinduoduo.common.upload.entity.e)) {
            if (aVar.an()) {
                str8 = "2";
            } else {
                str8 = str2;
            }
        } else {
            str8 = str6;
        }
        if (aVar instanceof com.xunmeng.pinduoduo.common.upload.entity.d) {
            com.xunmeng.pinduoduo.common.upload.entity.d dVar = (com.xunmeng.pinduoduo.common.upload.entity.d) aVar;
            if (dVar.cs()) {
                obj15 = obj;
            } else {
                obj15 = obj5;
            }
            if (dVar.cH()) {
                obj16 = obj;
            } else {
                obj16 = obj5;
            }
            obj9 = obj15;
            obj10 = obj16;
        } else {
            obj9 = obj5;
            obj10 = obj9;
        }
        if (d == UploadFileConstant.UploadTaskType.VIDEO_UPLOAD) {
            str9 = FloatingData.BIZ_TYPE_NORMAL;
        } else if (d == UploadFileConstant.UploadTaskType.VIDEO_PIPELINE_UPLOAD) {
            str9 = "sliced";
        } else {
            str9 = str7;
        }
        String j5 = kVar.j();
        String aC = aVar.aC();
        long be = aVar.be();
        long c = p.c(aVar.bj());
        String str17 = str8;
        String str18 = str9;
        long aV = aVar.aV();
        long aQ = aVar.aQ();
        long ar = aVar.ar();
        long currentTimeMillis = System.currentTimeMillis() - aVar.ar();
        long j6 = 0;
        if (ar == 0 || currentTimeMillis < 0 || currentTimeMillis > 36000000) {
            currentTimeMillis = 0;
        }
        long bx = aVar.bx();
        Map<Integer, Integer> aU = aVar.aU();
        if (aU != null) {
            Iterator<Map.Entry<Integer, Integer>> it2 = aU.entrySet().iterator();
            j3 = bx;
            long j7 = 0;
            while (it2.hasNext()) {
                Map.Entry<Integer, Integer> next = it2.next();
                if (next != null && next.getValue() != null) {
                    it = it2;
                    obj13 = obj7;
                    obj14 = obj3;
                    j7 = Math.max(j7, p.b(next.getValue()));
                } else {
                    it = it2;
                    obj13 = obj7;
                    obj14 = obj3;
                }
                it2 = it;
                obj3 = obj14;
                obj7 = obj13;
            }
            obj11 = obj7;
            obj12 = obj3;
            j6 = j7;
        } else {
            j3 = bx;
            obj11 = obj7;
            obj12 = obj3;
        }
        long bA = aVar.bA();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_bucketTag", aD);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_resourceType", str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_errorCode", valueOf);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_signatureHost", str4);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_uploadHost", str5);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_multiSetHost", str3);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_isMultiSet", obj2);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_multiSetSuccess", obj12);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_quickUpload", obj4);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_certificatePinning", obj6);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_noSignatureFeatureEnable", obj11);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_limitEnable", obj21);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_uploadMode", str17);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_isResumeTask", obj9);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_quickUploadSuccess", obj10);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "t_videoResouceUploadType", str18);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "f_errorInfo", j5);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "f_filePath", aC);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "v_total_count", Long.valueOf(j2));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "v_twice_count", Long.valueOf(j));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "v_fileSize", Long.valueOf(be));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "v_rateLimit", Long.valueOf(c));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "v_maxRetryCount", Long.valueOf(aV));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "v_curRetryCount", Long.valueOf(aQ));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "v_uploadCostTime", Long.valueOf(currentTimeMillis));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "v_uploadMaxParallelCount", Long.valueOf(j3));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "v_maxPartRetry", Long.valueOf(j6));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "v_maxProgressInterval", Long.valueOf(bA));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "at_usePreResolveIps", kVar.i() ? obj : obj5);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_appId", aVar.ax());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_NetworkEnvironment", aVar.aw() == 0 ? "PUBLIC_NETWORK" : "OFFICE_NETWORK");
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_ReleaseOrDebug", aVar.az() ? "Debug" : "Release");
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_isRetry", aVar.aQ() > 0 ? obj : obj5);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_isParallel", aVar.an() ? obj : obj5);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_ExceptionCode", String.valueOf(g.a(kVar.g())));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_mediaType", aVar.aE());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_mediaTypeCheck", aVar.aH() == null ? str7 : aVar.aH());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_linkUrl", kVar.h());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_errorMsg", kVar.c());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_RespCode", String.valueOf(kVar.d()));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_sceneErrorCode", String.valueOf(kVar.b()));
        if (aVar instanceof com.xunmeng.pinduoduo.common.upload.entity.e) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "af_imageOperationType", ((com.xunmeng.pinduoduo.common.upload.entity.e) aVar).cd());
        }
        ITracker.PMMReport().customReport(new c.a().q(91089L).l(hashMap).n(hashMap2).o(hashMap3).v());
        Logger.logI(str7, "\u0005\u00073e6\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", str6, hashMap, hashMap2, hashMap3);
    }

    public static void c(com.xunmeng.pinduoduo.common.upload.entity.a aVar, com.xunmeng.pinduoduo.common.upload.entity.k kVar) {
        String str;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        String str3;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        String str4;
        String str5 = "0";
        Logger.logI("Galerie.Upload.AbnormalUploadReporterNew", "MARMOT, errorEntity:" + kVar.toString(), "0");
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "AppId", aVar.ax());
        if (aVar.aw() == 0) {
            str = "PUBLIC_NETWORK";
        } else {
            str = "OFFICE_NETWORK";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "NetworkEnvironment", str);
        if (aVar.az()) {
            str2 = "Debug";
        } else {
            str2 = "Release";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ReleaseOrDebug", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "BucketTag", aVar.aD());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsReplaceUrl", String.valueOf(kVar.i()));
        String str6 = "true";
        if (aVar.aQ() > 0) {
            obj = "true";
        } else {
            obj = "false";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsRetry", obj);
        String str7 = "yes";
        if (aVar.ba()) {
            obj2 = "yes";
        } else {
            obj2 = "no";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsNoSignatureUpload", obj2);
        if (aVar.an()) {
            obj3 = "yes";
        } else {
            obj3 = "no";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsParallel", obj3);
        if (!aVar.au()) {
            str7 = "no";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsOldUpload", str7);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "RwOverTime", String.valueOf(com.xunmeng.pinduoduo.pdddiinterface.a.f18964a));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "CoOverTime", String.valueOf(com.xunmeng.pinduoduo.pdddiinterface.a.b));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ExceptionCode", String.valueOf(g.a(kVar.g())));
        if (aVar.aK()) {
            obj4 = "true";
        } else {
            obj4 = "false";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsCustomUploadHost", obj4);
        Exception b = com.xunmeng.pinduoduo.http.exception.a.b(kVar.g());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ExceptionStack", Arrays.toString(b.getStackTrace()));
        Logger.logD("Galerie.Upload.AbnormalUploadReporterNew", "MARMOT, errorCode:%s, errorStack: %s", "0", String.valueOf(g.a(kVar.g())), Arrays.toString(b.getStackTrace()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "CustomErrorInfo", kVar.j());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "SpeedLimitKB", String.valueOf(aVar.bj()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MaxParallelNum", String.valueOf(aVar.bx()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MaxProgressGap", String.valueOf(aVar.bA()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MediaType", aVar.aE());
        if (aVar instanceof com.xunmeng.pinduoduo.common.upload.entity.e) {
            if (((com.xunmeng.pinduoduo.common.upload.entity.e) aVar).bQ() != null) {
                str4 = "imageBytes";
            } else {
                str4 = "imageFile";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "UploadFileType", str4);
        } else {
            if (aVar.ay() == 1) {
                str3 = "largeFile";
            } else {
                str3 = "normalFile";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "UploadFileType", str3);
            com.xunmeng.pinduoduo.common.upload.entity.d dVar = (com.xunmeng.pinduoduo.common.upload.entity.d) aVar;
            if (dVar.ca()) {
                obj5 = "true";
            } else {
                obj5 = "false";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsCreateMedia", obj5);
            if (dVar.ce()) {
                obj6 = "true";
            } else {
                obj6 = "false";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsBoostMediaHandling", obj6);
            if (dVar.cs()) {
                obj7 = "true";
            } else {
                obj7 = "false";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "UseBreakPoint", obj7);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "SearchBreakPointStatus", dVar.cA());
            if (dVar.cD()) {
                obj8 = "true";
            } else {
                obj8 = "false";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsPartOverMaxSize", obj8);
            if (dVar.cH()) {
                obj9 = "true";
            } else {
                obj9 = "false";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsMatchQuickUpload", obj9);
            if (dVar.cE()) {
                obj10 = "true";
            } else {
                obj10 = "false";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsEnableQuickUpload", obj10);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "FilePath", aVar.aC());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "LinkUrl", kVar.h());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "RetryTime", String.valueOf(aVar.aQ()));
        if (aVar.ay() == 1) {
            str5 = String.valueOf(aVar.aX());
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "PartRetryTime", str5);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ResponseMessage", kVar.e());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ResponseCodeValue", String.valueOf(kVar.d()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ExceptionInfo", kVar.g().toString());
        long ar = aVar.ar();
        long currentTimeMillis = System.currentTimeMillis() - aVar.ar();
        if (ar == 0 || currentTimeMillis < 0 || currentTimeMillis > 36000000) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "CostTime", String.valueOf(0));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "CostTime", String.valueOf(System.currentTimeMillis() - aVar.ar()));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "UploadSize", String.valueOf(aVar.be()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "SplitThreshold", String.valueOf(com.xunmeng.pinduoduo.common.upload.a.a.o().y()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "SplitPartSize", String.valueOf(com.xunmeng.pinduoduo.common.upload.a.a.o().z()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "CustomInputStreamReadSize", String.valueOf(com.xunmeng.pinduoduo.common.upload.a.a.o().A()));
        if (com.xunmeng.pinduoduo.common.upload.a.a.o().H()) {
            obj11 = "true";
        } else {
            obj11 = "false";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsSingleThreadpool", obj11);
        if (com.xunmeng.pinduoduo.common.upload.a.a.o().G()) {
            obj12 = "true";
        } else {
            obj12 = "false";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsReSplit", obj12);
        if (com.xunmeng.pinduoduo.common.upload.a.a.o().I()) {
            obj13 = "true";
        } else {
            obj13 = "false";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsEnableCustomInputStreamModel", obj13);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "CustomUploadHost", aVar.aJ());
        if (!aVar.bI()) {
            str6 = "false";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "IsUploadApiPrefix", str6);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(GalerieService.APPID_OTHERS, aVar.ax())) {
            com.xunmeng.pinduoduo.common.upload.b.d customReporter = GalerieService.getInstance().getGalerieInnerImpl().getCustomReporter();
            if (customReporter != null) {
                com.xunmeng.pinduoduo.common.upload.b.a bE = aVar.bE();
                if (bE != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "CustomSignatureUrl", bE.a());
                }
                customReporter.b(kVar.b(), kVar.c(), hashMap, null, null);
                return;
            }
            return;
        }
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(kVar.b()).q(30370).p(kVar.c()).B(hashMap).F());
    }
}
