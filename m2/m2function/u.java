package com.xunmeng.pinduoduo.m2.m2function;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.app_default_home.banner.ActivityBannerInfo;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.entity.Coupon;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.m2.core.ar;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.timeline.constant.Consts;
import com.xunmeng.pinduoduo.timeline.extension.utils.urlcompare.LangUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class u {
    public static Node b(int i, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(1, fVar);
        com.xunmeng.pinduoduo.lego.v8.parser.a aVar = new com.xunmeng.pinduoduo.lego.v8.parser.a(cVar, true);
        if (n != null) {
            aVar.fS(n, cVar);
        }
        return new Node(i, aVar);
    }

    public static void d(Node node, com.xunmeng.el.v8.core.f fVar) {
        for (int i = 2; i < ar.m(fVar); i++) {
            com.xunmeng.pinduoduo.m2.core.ah n = ar.n(i, fVar);
            if (n instanceof com.xunmeng.pinduoduo.m2.core.ah) {
                if (n.aF == 5 && n.aE != null) {
                    for (int i2 = 0; i2 < n.aJ; i2++) {
                        com.xunmeng.pinduoduo.m2.core.ah ahVar = (com.xunmeng.pinduoduo.m2.core.ah) n.aE[i2];
                        if ((ahVar instanceof com.xunmeng.pinduoduo.m2.core.ah) && (ahVar.az instanceof Node)) {
                            node.addElement((Node) ahVar.az);
                        }
                    }
                } else if (n.aF == 9 && (n.az instanceof Node)) {
                    node.addElement((Node) n.az);
                }
            }
        }
    }

    public static void e(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Node b = b(1, fVar, cVar);
        b.getAttributeModel();
        ar.j(b, fVar);
    }

    public static void h(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(c(4, list, fVar, cVar), fVar);
    }

    public static void j(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(b(5, fVar, cVar), fVar);
    }

    public static void w(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i < ar.m(fVar); i++) {
            if (i == 1) {
                arrayList.add(com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(i, fVar)));
            } else {
                x(com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(i, fVar)), arrayList);
            }
        }
        if (n.aF != 8) {
            switch (n.bt()) {
                case 1:
                    e(arrayList, fVar, cVar);
                    return;
                case 2:
                    i(arrayList, fVar, cVar);
                    return;
                case 3:
                    h(arrayList, fVar, cVar);
                    return;
                case 4:
                    l(arrayList, fVar, cVar);
                    return;
                case 5:
                    j(arrayList, fVar, cVar);
                    return;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                case VideoShootType.VideoRecordMealByLego /* 23 */:
                case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                case 25:
                case 26:
                case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                case 28:
                case 29:
                case SocialConsts.IUgcType.MOOD /* 30 */:
                case 31:
                case TDnsSourceType.kDSourceWhite /* 32 */:
                case 33:
                case 34:
                case 35:
                case Coupon.MALL_LIKE_COUPON /* 36 */:
                case LangUtils.HASH_OFFSET /* 37 */:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case SocialConsts.IUgcType.TOPIC /* 55 */:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case TDnsSourceType.kDSourceGwOffline /* 64 */:
                case 65:
                case 66:
                case 67:
                case 68:
                case 69:
                case 70:
                case 71:
                case 72:
                case 73:
                case 74:
                case 75:
                case 76:
                case SocialConsts.IUgcType.FRIEND_ASSIST_COUPON /* 77 */:
                case 78:
                case 79:
                case 80:
                    ar.j(b(80, fVar, cVar), fVar);
                    return;
                case 81:
                case 82:
                case 83:
                case SocialConsts.IUgcType.COLLECT_LIKES /* 84 */:
                case 85:
                case SocialConsts.IUgcType.INFLATED_COUPON /* 86 */:
                case 87:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                case 93:
                case 94:
                case 95:
                case 96:
                case 97:
                case 98:
                case CompleteModel.TYPE_BUSINESS_DISMISS_MAX /* 99 */:
                    com.xunmeng.pinduoduo.lego.log.d.c("M2Label", "unknown builtin tag %s", Integer.valueOf(n.bt()));
                    cVar.bz().f(cVar, cVar.bI(), 1002, String.format("unknown builtin tag %s", Integer.valueOf(n.bt())));
                    ar.j(b(n.bt(), fVar, cVar), fVar);
                    return;
                case 100:
                    g(arrayList, fVar, cVar);
                    return;
                case 101:
                    o(arrayList, fVar, cVar);
                    return;
                case 102:
                    q(arrayList, fVar, cVar);
                    return;
                case 103:
                    r(arrayList, fVar, cVar);
                    return;
                case ErrorCode.EVENT_TRANSFER_ERROR /* 104 */:
                    n(arrayList, fVar, cVar);
                    return;
                case ConversationInfo.CONVERSATION_SUB_TYPE_MALL /* 105 */:
                    m(fVar, 18, cVar);
                    return;
                case ConversationInfo.CONVERSATION_SUB_TYPE_BRAND /* 106 */:
                    f(arrayList, fVar, cVar);
                    return;
                case 107:
                    p(arrayList, fVar, cVar);
                    return;
                case 108:
                    t(arrayList, fVar, cVar);
                    return;
                case 109:
                    k(arrayList, fVar, cVar);
                    return;
                case 110:
                    u(arrayList, fVar, cVar);
                    return;
                case 111:
                    m(fVar, 86, cVar);
                    return;
                case 112:
                    v(arrayList, fVar, cVar);
                    return;
                case 113:
                    s(arrayList, fVar, cVar);
                    return;
                case Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS /* 114 */:
                    m(fVar, 331, cVar);
                    return;
                case 115:
                    m(fVar, 336, cVar);
                    return;
                case 116:
                    ar.j(c(116, arrayList, fVar, cVar), fVar);
                    return;
                case 117:
                    ar.j(c(117, arrayList, fVar, cVar), fVar);
                    return;
                case 118:
                    ar.j(c(118, arrayList, fVar, cVar), fVar);
                    return;
                case 119:
                    ar.j(b(339, fVar, cVar), fVar);
                    return;
                case 120:
                    ar.j(c(120, arrayList, fVar, cVar), fVar);
                    return;
                case ActivityBannerInfo.CHANNEL_DOUBLE_FLIP /* 121 */:
                    t(arrayList, fVar, cVar);
                    return;
                case 122:
                case 124:
                default:
                    com.xunmeng.pinduoduo.lego.log.d.c("M2Label", "unknown builtin tag %s", Integer.valueOf(n.bt()));
                    cVar.bz().f(cVar, cVar.bI(), 1002, String.format("unknown builtin tag %s", Integer.valueOf(n.bt())));
                    ar.j(b(n.bt(), fVar, cVar), fVar);
                    return;
                case 123:
                    ar.j(c(123, arrayList, fVar, cVar), fVar);
                    return;
                case ErrorCode.EVENT_NETWORK_NO_CALLBACK /* 125 */:
                    ar.j(c(ErrorCode.EVENT_NETWORK_NO_CALLBACK, arrayList, fVar, cVar), fVar);
                    return;
            }
        }
        ar.h(fVar.O(n, arrayList), fVar);
    }

    public static void f(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(c(19, list, fVar, cVar), fVar);
    }

    public static void g(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(c(21, list, fVar, cVar), fVar);
    }

    public static void i(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(b(28, fVar, cVar), fVar);
    }

    public static void l(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(c(20, list, fVar, cVar), fVar);
    }

    public static void n(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(c(22, list, fVar, cVar), fVar);
    }

    public static void o(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(c(24, list, fVar, cVar), fVar);
    }

    public static void p(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(b(27, fVar, cVar), fVar);
    }

    public static void q(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(b(30, fVar, cVar), fVar);
    }

    public static void r(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(c(298, list, fVar, cVar), fVar);
    }

    public static void s(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(b(286, fVar, cVar), fVar);
    }

    public static void t(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(b(82, fVar, cVar), fVar);
    }

    public static void u(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(b(85, fVar, cVar), fVar);
    }

    public static void v(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.j(b(87, fVar, cVar), fVar);
    }

    private static void x(com.xunmeng.pinduoduo.m2.core.ah ahVar, List<com.xunmeng.pinduoduo.m2.core.ah> list) {
        if (ahVar.aF == 5 && ahVar.aE != null && ahVar.aJ > 0) {
            for (int i = 0; i < ahVar.aJ; i++) {
                x((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i], list);
            }
            return;
        }
        list.add(ahVar);
    }

    public static Node c(int i, List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Node b = b(i, fVar, cVar);
        d(b, fVar);
        return b;
    }

    public static void k(List<com.xunmeng.pinduoduo.m2.core.ah> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.utils.k.t(cVar.cL(), cVar.az());
        ar.j(b(84, fVar, cVar), fVar);
    }

    public static void m(com.xunmeng.el.v8.core.f fVar, int i, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int m = ar.m(fVar);
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(1, fVar);
        com.xunmeng.pinduoduo.lego.v8.parser.a aVar = new com.xunmeng.pinduoduo.lego.v8.parser.a(cVar, true);
        aVar.fS(n, cVar);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 2; i2 < m; i2++) {
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(i2, fVar);
            if (n2.aF == 5 && n2.aE != null) {
                for (int i3 = 0; i3 < n2.aJ; i3++) {
                    com.xunmeng.pinduoduo.m2.core.ah ahVar = (com.xunmeng.pinduoduo.m2.core.ah) n2.aE[i3];
                    if (ahVar.az instanceof Node) {
                        arrayList.add((Node) ahVar.az);
                    }
                }
            } else if (n2.aF == 9 && (n2.az instanceof Node)) {
                arrayList.add((Node) n2.az);
            }
        }
        aVar.f16929a = arrayList;
        ar.j(new Node(i, aVar), fVar);
    }

    public static void a() {
    }
}
