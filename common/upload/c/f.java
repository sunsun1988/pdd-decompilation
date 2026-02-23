package com.xunmeng.pinduoduo.common.upload.c;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.common.upload.constants.UploadFileConstant;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.util.ac;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.common.upload.c.f$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13816a;

        static {
            int[] iArr = new int[UploadFileConstant.UploadTaskType.values().length];
            f13816a = iArr;
            try {
                iArr[UploadFileConstant.UploadTaskType.VIDEO_UPLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13816a[UploadFileConstant.UploadTaskType.VIDEO_PIPELINE_UPLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13816a[UploadFileConstant.UploadTaskType.FILE_UPLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13816a[UploadFileConstant.UploadTaskType.IMAGE_UPLOAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static String e(com.xunmeng.pinduoduo.common.upload.entity.a aVar) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("https://");
        if (aVar.az()) {
            str = "apiv2.hutaojie.com";
        } else {
            str = "api.pinduoduo.com";
        }
        sb.append(str);
        if (n(aVar)) {
            str2 = "/api/galerie/get_endpoint";
        } else {
            str2 = "/get_endpoint";
        }
        sb.append(str2);
        return sb.toString();
    }

    private static String o(UploadFileConstant.UploadTaskType uploadTaskType, boolean z, com.xunmeng.pinduoduo.common.upload.entity.a aVar) {
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f13816a, uploadTaskType.ordinal());
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b != 4) {
                        return com.pushsdk.a.d;
                    }
                    if ((aVar instanceof com.xunmeng.pinduoduo.common.upload.entity.e) && ((com.xunmeng.pinduoduo.common.upload.entity.e) aVar).bR() == UploadFileConstant.SpecificImageUploadType.AVA_TAR_IMAGE) {
                        return "/store_avatar_image";
                    }
                    boolean n = n(aVar);
                    if (z) {
                        if (n) {
                            return "/api/galerie/v4/store_image";
                        }
                        return "/v4/store_image";
                    } else if (n) {
                        return "/api/galerie/v3/store_image";
                    } else {
                        return "/v3/store_image";
                    }
                }
                boolean n2 = n(aVar);
                if (z) {
                    if (n2) {
                        return "/api/galerie/v2/general_file";
                    }
                    return "/v2/general_file";
                } else if (n2) {
                    return "/api/galerie/general_file";
                } else {
                    return "/general_file";
                }
            } else if (n(aVar)) {
                return "/api/galerie/v1/store_video";
            } else {
                return "/v1/store_video";
            }
        } else if (n(aVar)) {
            return "/api/galerie/v1/store_video";
        } else {
            return "/v1/store_video";
        }
    }

    public static String a(com.xunmeng.pinduoduo.common.upload.entity.a aVar, UploadFileConstant.UploadTaskType uploadTaskType) {
        String aL = aVar.aL();
        boolean ba = aVar.ba();
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f13816a, uploadTaskType.ordinal());
        String str = "/api/galerie/large_file/v1/video/upload_init";
        if (b != 1 && b != 2) {
            str = "/api/galerie/large_file/v2/upload_init";
            if (b == 3 ? !ba : b == 4 ? !ba : !ba) {
                str = "/api/galerie/cos_large_file/upload_init";
            }
        }
        return "https://" + g(aVar, aL) + str;
    }

    public static String b(com.xunmeng.pinduoduo.common.upload.entity.a aVar, UploadFileConstant.UploadTaskType uploadTaskType) {
        String aL = aVar.aL();
        boolean ba = aVar.ba();
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f13816a, uploadTaskType.ordinal());
        String str = "/api/galerie/large_file/v1/video/upload_part";
        if (b != 1 && b != 2) {
            str = "/api/galerie/large_file/v2/upload_part";
            if (b == 3 ? !ba : b == 4 ? !ba : !ba) {
                str = "/api/galerie/cos_large_file/upload_part";
            }
        }
        return "https://" + g(aVar, aL) + str;
    }

    public static String c(com.xunmeng.pinduoduo.common.upload.entity.a aVar, UploadFileConstant.UploadTaskType uploadTaskType) {
        String aL = aVar.aL();
        boolean ba = aVar.ba();
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f13816a, uploadTaskType.ordinal());
        String str = "/api/galerie/large_file/v1/video/upload_complete";
        if (b != 1 && b != 2) {
            str = "/api/galerie/large_file/v2/upload_complete";
            if (b == 3 ? !ba : b == 4 ? !ba : !ba) {
                str = "/api/galerie/cos_large_file/upload_complete";
            }
        }
        return "https://" + g(aVar, aL) + str;
    }

    public static String d(com.xunmeng.pinduoduo.common.upload.entity.a aVar, UploadFileConstant.UploadTaskType uploadTaskType) {
        String aL = aVar.aL();
        boolean ba = aVar.ba();
        return "https://" + g(aVar, aL) + o(uploadTaskType, ba, aVar);
    }

    public static String f(com.xunmeng.pinduoduo.common.upload.entity.a aVar) {
        String aL = aVar.aL();
        return "https://" + g(aVar, aL) + "/api/galerie/quick/v1/store_video";
    }

    public static String g(com.xunmeng.pinduoduo.common.upload.entity.a aVar, String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return aVar.bF().b();
    }

    public static String h(String str, com.xunmeng.pinduoduo.common.upload.entity.a aVar, UploadFileConstant.UploadTaskType uploadTaskType) {
        String str2;
        String str3;
        String ax = aVar.ax();
        String aA = aVar.aA();
        int aw = aVar.aw();
        boolean z = !TextUtils.isEmpty(aA);
        String str4 = "/image/signature";
        if ((aVar instanceof com.xunmeng.pinduoduo.common.upload.entity.e) && ((com.xunmeng.pinduoduo.common.upload.entity.e) aVar).bR() == UploadFileConstant.SpecificImageUploadType.AVA_TAR_IMAGE) {
            return "https://" + str + "/image/signature";
        } else if (aw == 0) {
            if (!z) {
                if (aVar.az()) {
                    str3 = "apiv2.hutaojie.com";
                } else {
                    str3 = "api.pinduoduo.com";
                }
                com.xunmeng.pinduoduo.common.upload.b.b applicationHostStrategy = GalerieService.getInstance().getGalerieInnerImpl().getApplicationHostStrategy();
                if (applicationHostStrategy != null) {
                    String c = applicationHostStrategy.c();
                    if (!TextUtils.isEmpty(c)) {
                        Logger.logI("Galerie.Upload.DomainHelperNew", "get unLoginSignatureHost:" + c, "0");
                        str3 = c;
                    }
                }
                return "https://" + str3 + "/api/galerie/public/signature";
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("4", ax)) {
                return "https://" + str + "/galerie/business/get_signature";
            } else if (uploadTaskType == UploadFileConstant.UploadTaskType.IMAGE_UPLOAD) {
                StringBuilder sb = new StringBuilder();
                sb.append("https://");
                sb.append(str);
                if (n(aVar)) {
                    str4 = "/api/galerie/image/signature";
                }
                sb.append(str4);
                return sb.toString();
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("https://");
                sb2.append(str);
                if (n(aVar)) {
                    str2 = "/api/galerie/file/signature";
                } else {
                    str2 = "/file/signature";
                }
                sb2.append(str2);
                return sb2.toString();
            }
        } else {
            return "https://" + str + "/get_signature";
        }
    }

    public static String i(com.xunmeng.pinduoduo.common.upload.entity.a aVar) {
        com.xunmeng.pinduoduo.common.upload.b.a bE = aVar.bE();
        if (bE != null && !TextUtils.isEmpty(bE.a())) {
            return bE.a();
        }
        return "https://" + aVar.bF().a() + "/api/galerie/public/signature";
    }

    public static String j(com.xunmeng.pinduoduo.common.upload.entity.a aVar) {
        return aVar.bF().a();
    }

    public static Map<String, String> k(com.xunmeng.pinduoduo.common.upload.entity.a aVar) {
        String ax = aVar.ax();
        String aA = aVar.aA();
        String aB = aVar.aB();
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, TitanApiRequest.CONTENT_TYPE, "application/json;charset=UTF-8");
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "Referer", "Android");
        com.xunmeng.pinduoduo.common.upload.b.a bE = aVar.bE();
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(GalerieService.APPID_OTHERS, ax) && bE != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ed", "0");
            Map<String, String> b = bE.b();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ef", "0");
            if (!ac.c(b)) {
                for (Map.Entry<String, String> entry : b.entrySet()) {
                    com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, entry.getKey(), entry.getValue());
                }
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073eN", "0");
            }
            return hashMap;
        }
        if (!TextUtils.isEmpty(aA)) {
            if (!TextUtils.isEmpty(aB)) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, aB, aA);
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("4", ax)) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "PASSID", aA);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "AccessToken", aA);
            }
        }
        return hashMap;
    }

    public static String l(Map<String, List<String>> map, String str) {
        if (ac.c(map)) {
            return str;
        }
        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        if (ac.a(list)) {
            return str;
        }
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, new Random().nextInt(com.xunmeng.pinduoduo.aop_defensor.l.u(list)));
    }

    public static boolean m() {
        if (GalerieService.getInstance().getGalerieInnerImpl().getUploadPathEnvironment() == UploadFileConstant.UploadPathEnvironment.BAOGONG_ENVIRONMENT) {
            return true;
        }
        return false;
    }

    public static boolean n(com.xunmeng.pinduoduo.common.upload.entity.a aVar) {
        if (!m() && (aVar == null || !aVar.bI())) {
            return false;
        }
        return true;
    }
}
