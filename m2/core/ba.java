package com.xunmeng.pinduoduo.m2.core;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.social.common.SocialConsts;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ba {
    private static void c(com.xunmeng.el.v8.core.f fVar) {
        ar.e(b(ar.n(0, fVar), fVar), fVar);
    }

    public static String b(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        switch (ahVar.aF) {
            case 1:
                return "[object Boolean]";
            case 2:
                return "[object String]";
            case 3:
            case 4:
                return "[object Number]";
            case 5:
                if (ahVar.ar == 23) {
                    return "[object Arguments]";
                }
                return "[object Array]";
            case 6:
                if (com.xunmeng.pinduoduo.m2.m2function.ah.e(fVar, ahVar)) {
                    return "[object RegExp]";
                }
                if (ahVar.K(fVar, "[[DateValue]]") != null) {
                    return "[object Date]";
                }
                if (ahVar.ar != 16) {
                    return "[object Object]";
                }
                return "Error";
            case 7:
                return "[object Undefined]";
            case 8:
                return "[object Function]";
            case 9:
                if (ahVar.f17245a != fVar.af().i(fVar)) {
                    if (ahVar.f17245a != fVar.af().k(fVar)) {
                        if (ahVar.f17245a != fVar.af().m(fVar)) {
                            return "[object Object]";
                        }
                        return "[object String]";
                    }
                    return "[object Boolean]";
                }
                return "[object Number]";
            case 10:
                return "[object Null]";
            case 11:
                return "[object Symbol]";
            default:
                return com.pushsdk.a.d;
        }
    }

    public static boolean a(int i, String str, com.xunmeng.el.v8.core.f fVar) throws Exception {
        switch (i) {
            case 0:
                com.xunmeng.pinduoduo.m2.core.a.i.O(fVar);
                break;
            case 1:
                com.xunmeng.pinduoduo.m2.core.a.i.N(fVar);
                break;
            case 2:
                com.xunmeng.pinduoduo.m2.core.a.i.k(fVar);
                break;
            case 3:
                com.xunmeng.pinduoduo.m2.core.a.i.p(fVar);
                break;
            case 4:
                com.xunmeng.pinduoduo.m2.core.a.i.M(fVar);
                break;
            case 5:
            case 8:
            case 9:
            case 10:
            case 11:
            case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
            default:
                com.xunmeng.pinduoduo.lego.log.d.b("lego", "NativeObject not do " + str);
                return false;
            case 6:
                c(fVar);
                break;
            case 7:
                com.xunmeng.pinduoduo.m2.core.a.i.K(fVar);
                break;
            case 12:
                com.xunmeng.pinduoduo.m2.core.a.i.b(fVar);
                break;
            case 13:
                com.xunmeng.pinduoduo.m2.core.a.i.c(fVar);
                break;
            case 14:
                com.xunmeng.pinduoduo.m2.core.a.i.n(fVar);
                break;
            case 15:
                com.xunmeng.pinduoduo.m2.core.a.i.o(fVar);
                break;
            case 16:
                com.xunmeng.pinduoduo.m2.core.a.i.e(fVar);
                break;
            case 17:
                com.xunmeng.pinduoduo.m2.core.a.i.u(fVar);
                break;
            case 18:
                com.xunmeng.pinduoduo.m2.core.a.i.B(fVar);
                break;
            case 19:
                com.xunmeng.pinduoduo.m2.core.a.i.s(fVar);
                break;
            case 20:
                com.xunmeng.pinduoduo.m2.core.a.i.H(fVar);
                break;
            case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                com.xunmeng.pinduoduo.m2.core.a.i.r(fVar);
                break;
            case VideoShootType.VideoRecordMealByLego /* 23 */:
                com.xunmeng.pinduoduo.m2.core.a.i.w(fVar);
                break;
            case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                com.xunmeng.pinduoduo.m2.core.a.i.v(fVar);
                break;
            case 25:
                com.xunmeng.pinduoduo.m2.core.a.i.I(fVar);
                break;
            case 26:
                com.xunmeng.pinduoduo.m2.core.a.i.g(fVar);
                break;
            case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                com.xunmeng.pinduoduo.m2.core.a.i.x(fVar);
                break;
            case 28:
                com.xunmeng.pinduoduo.m2.core.a.i.J(fVar);
                break;
            case 29:
                com.xunmeng.pinduoduo.m2.core.a.i.q(fVar);
                break;
            case SocialConsts.IUgcType.MOOD /* 30 */:
                com.xunmeng.pinduoduo.m2.core.a.i.h(fVar);
                break;
            case 31:
                com.xunmeng.pinduoduo.m2.core.a.i.f(fVar);
                break;
            case TDnsSourceType.kDSourceWhite /* 32 */:
                com.xunmeng.pinduoduo.m2.core.a.i.F(fVar);
                break;
        }
        return true;
    }
}
