package com.xunmeng.pinduoduo.lego.v8.g;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.el.v8.function.DigestFunctions;
import com.xunmeng.el.v8.function.Functions;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.app_default_home.banner.ActivityBannerInfo;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.entity.Coupon;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.timeline.constant.Consts;
import com.xunmeng.pinduoduo.timeline.extension.utils.urlcompare.LangUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends com.xunmeng.el.v8.a.a {
    public HashMap<Integer, com.xunmeng.pinduoduo.lego.service.a> g;
    public HashMap<Integer, a> h;
    public HashMap<Integer, b> i;
    protected com.xunmeng.pinduoduo.lego.v8.core.c j;

    @Override // com.xunmeng.el.v8.a.a, com.xunmeng.el.v8.a.b
    public void b(int i, com.xunmeng.pinduoduo.lego.service.a aVar) {
        if (this.g == null) {
            this.g = new HashMap<>();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(this.g, Integer.valueOf(i), aVar);
    }

    @Override // com.xunmeng.el.v8.a.a, com.xunmeng.el.v8.a.b
    public void c(int i, a aVar) {
        if (this.h == null) {
            this.h = new HashMap<>();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(this.h, Integer.valueOf(i), aVar);
    }

    @Override // com.xunmeng.el.v8.a.a, com.xunmeng.el.v8.a.b
    public void d(int i, b bVar) {
        if (this.i == null) {
            this.i = new HashMap<>();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(this.i, Integer.valueOf(i), bVar);
    }

    @Override // com.xunmeng.el.v8.a.a, com.xunmeng.el.v8.a.b
    public void e(int i, List<?> list, Exception exc) {
        String obj;
        if (this.j != null) {
            if (list == null) {
                obj = "null";
            } else {
                obj = list.toString();
            }
            String str = "op: " + i + ", args: " + obj;
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "function_op", String.valueOf(i));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "args", obj);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "message", com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "message_toString", exc.toString());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "stackTrace", Arrays.toString(exc.getStackTrace()));
            String at = this.j.at();
            if (!TextUtils.isEmpty(at)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "template_version", at);
            }
            if (this.j.cf() != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "expr_type", this.j.cf().c.t());
                String cM = this.j.cM();
                if (!TextUtils.isEmpty(cM)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "callStack", cM);
                    str = str + " callStackInMsg: " + cM;
                } else {
                    str = str + " callStackInMsg: null";
                }
            }
            String str2 = str;
            if (!this.j.bJ()) {
                com.xunmeng.pinduoduo.lego.v8.core.a bz = this.j.bz();
                com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.j;
                bz.g(cVar, cVar.bI(), 1003, str2, hashMap);
            }
        }
    }

    @Override // com.xunmeng.el.v8.a.a, com.xunmeng.el.v8.a.b
    public void f(String str, Exception exc) {
        if (this.j != null) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "message", com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "message_toString", exc.toString());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "stackTrace", Arrays.toString(exc.getStackTrace()));
            String at = this.j.at();
            if (!TextUtils.isEmpty(at)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "template_version", at);
            }
            if (this.j.cf() != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "expr_type", this.j.cf().c.t());
                String cM = this.j.cM();
                if (!TextUtils.isEmpty(cM)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "callStack", cM);
                    str = str + " callStackInMsg: " + cM;
                } else {
                    str = str + " callStackInMsg: null";
                }
            }
            String str2 = str;
            if (!this.j.bJ()) {
                com.xunmeng.pinduoduo.lego.v8.core.a bz = this.j.bz();
                com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.j;
                bz.g(cVar, cVar.bI(), 1003, str2, hashMap);
            }
        }
    }

    protected Parser.Node k(Parser.Node node, ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar) throws Exception {
        HashMap<Integer, b> hashMap;
        Object a2;
        HashMap<Integer, com.xunmeng.pinduoduo.lego.service.a> hashMap2 = this.g;
        int i = 0;
        if (hashMap2 != null && hashMap2.containsKey(Integer.valueOf(node.toInt()))) {
            ArrayList arrayList2 = new ArrayList();
            while (i < arrayList.size()) {
                arrayList2.add(com.xunmeng.el.v8.c.a.a(arrayList.get(i)));
                i++;
            }
            Object a3 = this.g.get(Integer.valueOf(node.toInt())).a(arrayList2, fVar.I());
            if (a3 == null) {
                return Parser.Node.undefinedNode();
            }
            return com.xunmeng.el.v8.c.a.d(a3);
        }
        HashMap<Integer, a> hashMap3 = this.h;
        if ((hashMap3 != null && hashMap3.containsKey(Integer.valueOf(node.toInt()))) || ((hashMap = this.i) != null && hashMap.containsKey(Integer.valueOf(node.toInt())))) {
            ArrayList arrayList3 = new ArrayList();
            while (i < arrayList.size()) {
                arrayList3.add(arrayList.get(i));
                i++;
            }
            HashMap<Integer, a> hashMap4 = this.h;
            if (hashMap4 != null && hashMap4.containsKey(Integer.valueOf(node.toInt()))) {
                a2 = this.h.get(Integer.valueOf(node.toInt())).a(arrayList3, fVar.I());
            } else {
                a2 = this.i.get(Integer.valueOf(node.toInt())).a(arrayList3, fVar.I());
            }
            if (a2 == null) {
                return Parser.Node.undefinedNode();
            }
            return com.xunmeng.el.v8.c.a.d(a2);
        }
        String str = "TypeError: operator is not a function," + node.toInt() + fVar.u();
        this.j.bw().e("Lego:", str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "TypeError");
        jSONObject.put("message", "operator is not a function," + node.toInt());
        this.j.cx(10, jSONObject);
        com.xunmeng.pinduoduo.lego.v8.core.a bz = this.j.bz();
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.j;
        bz.f(cVar, cVar.bI(), 1003, str);
        return Parser.Node.undefinedNode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        this.j = cVar;
    }

    @Override // com.xunmeng.el.v8.a.a, com.xunmeng.el.v8.a.b
    public Parser.Node a(Parser.Node node, ArrayList<Parser.Node> arrayList, com.xunmeng.el.v8.core.f fVar) throws Exception {
        int i = node.toInt();
        if (i != 749) {
            switch (i) {
                case 0:
                    String str = "customized is not a function" + fVar.u();
                    String str2 = "TypeError:" + str;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", "TypeError");
                    jSONObject.put("message", str);
                    fVar.A(com.xunmeng.el.v8.c.a.d(jSONObject));
                    throw com.xunmeng.el.v8.function.d.a("EventManager", str2);
                case 1:
                    return Functions.dt(arrayList, fVar, this.j);
                case 2:
                    return Functions.dU(arrayList, fVar, this.j);
                case 3:
                    return Functions.ds(arrayList, fVar, this.j);
                case 4:
                    return Functions.dJ(arrayList, fVar, this.j);
                case 5:
                    return Functions.cj(arrayList, fVar, this.j);
                case 6:
                    return Functions.cc(arrayList, fVar, this.j);
                case 7:
                    return Functions.cd(arrayList, fVar, this.j);
                case 8:
                    return Functions.ce(arrayList, fVar, this.j);
                case 9:
                    return Functions.cg(arrayList, fVar, this.j);
                case 10:
                    return Functions.ch(arrayList, fVar, this.j);
                case 11:
                    return Functions.L(arrayList, fVar, this.j);
                case 12:
                    return Functions.M(arrayList, fVar, this.j);
                case 13:
                    return Functions.O(arrayList, fVar, this.j);
                case 14:
                    return Functions.d(arrayList, fVar, this.j);
                case 15:
                    return Functions.eC(arrayList, fVar, this.j);
                case 16:
                    return Functions.dS(arrayList, fVar, this.j);
                case 17:
                    return Functions.dV(arrayList, fVar, this.j);
                case 18:
                    return Functions.ea(arrayList, fVar, this.j);
                case 19:
                    return Functions.dW(arrayList, fVar, this.j);
                case 20:
                    return Functions.dY(arrayList, fVar, this.j);
                case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                    return Functions.ep(arrayList, fVar, this.j);
                case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                    return Functions.eq(arrayList, fVar, this.j);
                case VideoShootType.VideoRecordMealByLego /* 23 */:
                    return Functions.cl(arrayList, fVar, this.j);
                case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                    return Functions.dX(arrayList, fVar, this.j);
                case 25:
                    return k(node, arrayList, fVar);
                case 26:
                    return Functions.dZ(arrayList, fVar, this.j);
                case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                    return Functions.dv(arrayList, fVar, this.j);
                case 28:
                    return Functions.dw(arrayList, fVar, this.j);
                case 29:
                    return Functions.dA(arrayList, fVar, this.j);
                case SocialConsts.IUgcType.MOOD /* 30 */:
                    return Functions.dB(arrayList, fVar, this.j);
                case 31:
                    return Functions.m1do(arrayList, fVar, this.j);
                case TDnsSourceType.kDSourceWhite /* 32 */:
                    return Functions.dn(arrayList, fVar, this.j);
                case 33:
                case 34:
                    return k(node, arrayList, fVar);
                case 35:
                    return Functions.eD(arrayList, fVar, this.j);
                case Coupon.MALL_LIKE_COUPON /* 36 */:
                    return k(node, arrayList, fVar);
                case LangUtils.HASH_OFFSET /* 37 */:
                    return k(node, arrayList, fVar);
                case 38:
                    return k(node, arrayList, fVar);
                case 39:
                    return k(node, arrayList, fVar);
                case 40:
                    return k(node, arrayList, fVar);
                case 41:
                    return k(node, arrayList, fVar);
                case 42:
                    return k(node, arrayList, fVar);
                case 43:
                    return k(node, arrayList, fVar);
                case 44:
                    return k(node, arrayList, fVar);
                case 45:
                    return k(node, arrayList, fVar);
                case 46:
                    return k(node, arrayList, fVar);
                case 47:
                    return k(node, arrayList, fVar);
                case 48:
                    return k(node, arrayList, fVar);
                case 49:
                    return k(node, arrayList, fVar);
                case 50:
                    return k(node, arrayList, fVar);
                case 51:
                    return k(node, arrayList, fVar);
                case 52:
                    return k(node, arrayList, fVar);
                case 53:
                    return k(node, arrayList, fVar);
                case 54:
                    return k(node, arrayList, fVar);
                case SocialConsts.IUgcType.TOPIC /* 55 */:
                    return k(node, arrayList, fVar);
                case 56:
                    return k(node, arrayList, fVar);
                case 57:
                    return k(node, arrayList, fVar);
                case 58:
                    return k(node, arrayList, fVar);
                case 59:
                    return k(node, arrayList, fVar);
                case 60:
                    return k(node, arrayList, fVar);
                case 61:
                    return k(node, arrayList, fVar);
                case 62:
                    return k(node, arrayList, fVar);
                case 63:
                    return k(node, arrayList, fVar);
                case TDnsSourceType.kDSourceGwOffline /* 64 */:
                    return Functions.cb(arrayList, fVar, this.j);
                case 65:
                    return k(node, arrayList, fVar);
                case 66:
                    return k(node, arrayList, fVar);
                case 67:
                    return k(node, arrayList, fVar);
                case 68:
                    return k(node, arrayList, fVar);
                case 69:
                    return k(node, arrayList, fVar);
                case 70:
                    return k(node, arrayList, fVar);
                case 71:
                    return k(node, arrayList, fVar);
                case 72:
                    return k(node, arrayList, fVar);
                case 73:
                    return k(node, arrayList, fVar);
                case 74:
                    return k(node, arrayList, fVar);
                case 75:
                    return k(node, arrayList, fVar);
                case 76:
                    return k(node, arrayList, fVar);
                case SocialConsts.IUgcType.FRIEND_ASSIST_COUPON /* 77 */:
                    return k(node, arrayList, fVar);
                case 78:
                    return k(node, arrayList, fVar);
                case 79:
                    return k(node, arrayList, fVar);
                case 80:
                    return Functions.dz(arrayList, fVar, this.j);
                case 81:
                    return Functions.fT(arrayList, fVar, this.j);
                case 82:
                    return Functions.dE(arrayList, fVar, this.j);
                case 83:
                    return Functions.ge(arrayList, fVar, this.j);
                case SocialConsts.IUgcType.COLLECT_LIKES /* 84 */:
                    return Functions.dF(arrayList, fVar, this.j);
                case 85:
                    return Functions.dC(arrayList, fVar, this.j);
                case SocialConsts.IUgcType.INFLATED_COUPON /* 86 */:
                    return Functions.gy(arrayList, fVar, this.j);
                case 87:
                    return Functions.dD(arrayList, fVar, this.j);
                case 88:
                    return k(node, arrayList, fVar);
                case 89:
                    return k(node, arrayList, fVar);
                case 90:
                    return k(node, arrayList, fVar);
                case 91:
                    return k(node, arrayList, fVar);
                case 92:
                    return k(node, arrayList, fVar);
                case 93:
                    return k(node, arrayList, fVar);
                case 94:
                    return k(node, arrayList, fVar);
                case 95:
                    return k(node, arrayList, fVar);
                case 96:
                    return k(node, arrayList, fVar);
                case 97:
                    return k(node, arrayList, fVar);
                case 98:
                    return k(node, arrayList, fVar);
                case CompleteModel.TYPE_BUSINESS_DISMISS_MAX /* 99 */:
                    return k(node, arrayList, fVar);
                case 100:
                    return k(node, arrayList, fVar);
                case 101:
                    return k(node, arrayList, fVar);
                case 102:
                    return k(node, arrayList, fVar);
                case 103:
                    return k(node, arrayList, fVar);
                case ErrorCode.EVENT_TRANSFER_ERROR /* 104 */:
                    return k(node, arrayList, fVar);
                case ConversationInfo.CONVERSATION_SUB_TYPE_MALL /* 105 */:
                    return k(node, arrayList, fVar);
                case ConversationInfo.CONVERSATION_SUB_TYPE_BRAND /* 106 */:
                    return k(node, arrayList, fVar);
                case 107:
                    return k(node, arrayList, fVar);
                case 108:
                    return k(node, arrayList, fVar);
                case 109:
                    return k(node, arrayList, fVar);
                case 110:
                    return k(node, arrayList, fVar);
                case 111:
                    return k(node, arrayList, fVar);
                case 112:
                    return k(node, arrayList, fVar);
                case 113:
                    return k(node, arrayList, fVar);
                case Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS /* 114 */:
                    return k(node, arrayList, fVar);
                case 115:
                    return k(node, arrayList, fVar);
                case 116:
                    return k(node, arrayList, fVar);
                case 117:
                    return k(node, arrayList, fVar);
                case 118:
                    return k(node, arrayList, fVar);
                case 119:
                    return k(node, arrayList, fVar);
                case 120:
                    return k(node, arrayList, fVar);
                case ActivityBannerInfo.CHANNEL_DOUBLE_FLIP /* 121 */:
                    return k(node, arrayList, fVar);
                case 122:
                    return k(node, arrayList, fVar);
                case 123:
                    return k(node, arrayList, fVar);
                case 124:
                    return k(node, arrayList, fVar);
                case ErrorCode.EVENT_NETWORK_NO_CALLBACK /* 125 */:
                    return k(node, arrayList, fVar);
                case ErrorCode.EVENT_DATA_ENCODED /* 126 */:
                    return k(node, arrayList, fVar);
                case 127:
                    return Functions.gg(arrayList, fVar, this.j);
                case TDnsSourceType.kDSourceSession /* 128 */:
                    return Functions.gh(arrayList, fVar, this.j);
                case 129:
                    return Functions.fp(arrayList, fVar, this.j);
                case 130:
                    return z.a(arrayList, fVar, this.j);
                case 131:
                    return Functions.gl(arrayList, fVar, this.j);
                case 132:
                    return Functions.ce(arrayList, fVar, this.j);
                case 133:
                    return Functions.cg(arrayList, fVar, this.j);
                case 134:
                    return Functions.ch(arrayList, fVar, this.j);
                case 135:
                    return k(node, arrayList, fVar);
                case 136:
                    return Functions.fQ(arrayList, fVar, this.j);
                case 137:
                    return Functions.ci(arrayList, fVar, this.j);
                case 138:
                    return k(node, arrayList, fVar);
                case 139:
                    return k(node, arrayList, fVar);
                case 140:
                    return k(node, arrayList, fVar);
                case 141:
                    return Functions.ct(arrayList, fVar, this.j);
                case 142:
                    return Functions.cu(arrayList, fVar, this.j);
                case 143:
                    return Functions.fu(arrayList, fVar, this.j);
                case 144:
                    return Functions.fr(arrayList, fVar, this.j);
                case 145:
                    return Functions.ft(arrayList, fVar, this.j);
                case 146:
                    return Functions.fs(arrayList, fVar, this.j);
                case 147:
                    return Functions.ck(arrayList, fVar, this.j);
                case 148:
                    return Functions.ez(arrayList, fVar, this.j);
                case 149:
                    return Functions.eA(arrayList, fVar, this.j);
                case 150:
                    return Functions.eB(arrayList, fVar, this.j);
                case 151:
                    return Functions.gd(arrayList, fVar, this.j);
                case 152:
                    return Functions.cf(arrayList, fVar, this.j);
                case 153:
                    return Functions.bF(arrayList, fVar, this.j);
                case 154:
                    return k(node, arrayList, fVar);
                case 155:
                    return Functions.bB(arrayList, fVar, this.j);
                case 156:
                    return Functions.bC(arrayList, fVar, this.j);
                case 157:
                    return Functions.bD(arrayList, fVar, this.j);
                case 158:
                    return Functions.a(arrayList, fVar, this.j);
                case 159:
                    return Functions.b(arrayList, fVar, this.j);
                case 160:
                    return Functions.c(arrayList, fVar, this.j);
                case 161:
                    return Functions.L(arrayList, fVar, this.j);
                case 162:
                    return Functions.M(arrayList, fVar, this.j);
                case 163:
                    return Functions.O(arrayList, fVar, this.j);
                case 164:
                    return Functions.bY(arrayList, fVar, this.j);
                case 165:
                    return Functions.bZ(arrayList, fVar, this.j);
                case 166:
                    return Functions.eC(arrayList, fVar, this.j);
                case 167:
                    return Functions.dt(arrayList, fVar, this.j);
                case 168:
                    return Functions.dU(arrayList, fVar, this.j);
                case 169:
                    return Functions.ds(arrayList, fVar, this.j);
                case 170:
                    return Functions.du(arrayList, fVar, this.j);
                case 171:
                    return Functions.dJ(arrayList, fVar, this.j);
                case 172:
                    return Functions.N(arrayList, fVar, this.j);
                case 173:
                    return k(node, arrayList, fVar);
                case 174:
                    return k(node, arrayList, fVar);
                case 175:
                    return com.xunmeng.el.v8.function.n.i(arrayList, fVar, this.j);
                case 176:
                    return com.xunmeng.el.v8.function.n.o(arrayList, fVar, this.j);
                case 177:
                    return com.xunmeng.el.v8.function.n.n(arrayList, fVar, this.j);
                case 178:
                    return com.xunmeng.el.v8.function.n.e(arrayList, fVar, this.j);
                case 179:
                    return com.xunmeng.el.v8.function.n.k(arrayList, fVar, this.j);
                case 180:
                    return com.xunmeng.el.v8.function.n.f(arrayList, fVar, this.j);
                case 181:
                    return com.xunmeng.el.v8.function.n.j(arrayList, fVar, this.j);
                case 182:
                    return com.xunmeng.el.v8.function.n.g(arrayList, fVar, this.j);
                case 183:
                    return com.xunmeng.el.v8.function.n.a(arrayList, fVar, this.j);
                case 184:
                    return com.xunmeng.el.v8.function.n.b(arrayList, fVar, this.j);
                case 185:
                    return com.xunmeng.el.v8.function.n.l(arrayList, fVar, this.j);
                case 186:
                    return com.xunmeng.el.v8.function.n.c(arrayList, fVar, this.j);
                case 187:
                    return com.xunmeng.el.v8.function.n.d(arrayList, fVar, this.j);
                case 188:
                    return Functions.dS(arrayList, fVar, this.j);
                case 189:
                    return Functions.dV(arrayList, fVar, this.j);
                case 190:
                    return Functions.cv(arrayList, fVar, this.j);
                case 191:
                    return Functions.cB(arrayList, fVar, this.j);
                case 192:
                    return Functions.cC(arrayList, fVar, this.j);
                case 193:
                    return Functions.cw(arrayList, fVar, this.j);
                case 194:
                    return Functions.cx(arrayList, fVar, this.j);
                case 195:
                    return Functions.cy(arrayList, fVar, this.j);
                case 196:
                    return Functions.cz(arrayList, fVar, this.j);
                case 197:
                    return Functions.cA(arrayList, fVar, this.j);
                case 198:
                    return Functions.cE(arrayList, fVar, this.j);
                case 199:
                    return Functions.cF(arrayList, fVar, this.j);
                case CommandConfig.VIDEO_DUMP /* 200 */:
                    return Functions.cG(arrayList, fVar, this.j);
                case 201:
                    return Functions.cI(arrayList, fVar, this.j);
                case 202:
                    return Functions.cJ(arrayList, fVar, this.j);
                case 203:
                    return Functions.cK(arrayList, fVar, this.j);
                case 204:
                    return Functions.cL(arrayList, fVar, this.j);
                case 205:
                    return Functions.cN(arrayList, fVar, this.j);
                case 206:
                    return Functions.da(arrayList, fVar, this.j);
                case 207:
                    return Functions.cO(arrayList, fVar, this.j);
                case 208:
                    return Functions.cH(arrayList, fVar, this.j);
                case 209:
                    return Functions.cM(arrayList, fVar, this.j);
                case 210:
                    return Functions.db(arrayList, fVar, this.j);
                case 211:
                    return Functions.dc(arrayList, fVar, this.j);
                case 212:
                    return Functions.dd(arrayList, fVar, this.j);
                case 213:
                    return Functions.ao(arrayList, fVar, this.j);
                case 214:
                    return Functions.ap(arrayList, fVar, this.j);
                case 215:
                    return Functions.ar(arrayList, fVar, this.j);
                case 216:
                    return Functions.aq(arrayList, fVar, this.j);
                case 217:
                    return Functions.as(arrayList, fVar, this.j);
                case 218:
                    return Functions.at(arrayList, fVar, this.j);
                case 219:
                    return Functions.au(arrayList, fVar, this.j);
                case 220:
                    return Functions.av(arrayList, fVar, this.j);
                case 221:
                    return Functions.aw(arrayList, fVar, this.j);
                case 222:
                    return Functions.ax(arrayList, fVar, this.j);
                case 223:
                    return Functions.ay(arrayList, fVar, this.j);
                case 224:
                    return Functions.ad(arrayList, fVar, this.j);
                case 225:
                    return Functions.ae(arrayList, fVar, this.j);
                case 226:
                    return Functions.ag(arrayList, fVar, this.j);
                case 227:
                    return Functions.ah(arrayList, fVar, this.j);
                case 228:
                    return Functions.ai(arrayList, fVar, this.j);
                case 229:
                    return Functions.aj(arrayList, fVar, this.j);
                case 230:
                    return Functions.ak(arrayList, fVar, this.j);
                case 231:
                    return Functions.al(arrayList, fVar, this.j);
                case 232:
                    return Functions.am(arrayList, fVar, this.j);
                case 233:
                    return Functions.an(arrayList, fVar, this.j);
                case 234:
                    return Functions.af(arrayList, fVar, this.j);
                case 235:
                    return Functions.aL(arrayList, fVar, this.j);
                case 236:
                    return Functions.aM(arrayList, fVar, this.j);
                case 237:
                    return Functions.aN(arrayList, fVar, this.j);
                case 238:
                    return Functions.az(arrayList, fVar, this.j);
                case 239:
                    return Functions.aA(arrayList, fVar, this.j);
                case 240:
                    return Functions.aB(arrayList, fVar, this.j);
                case 241:
                    return Functions.aC(arrayList, fVar, this.j);
                case 242:
                    return Functions.aD(arrayList, fVar, this.j);
                case 243:
                    return Functions.aE(arrayList, fVar, this.j);
                case 244:
                    return Functions.aF(arrayList, fVar, this.j);
                case 245:
                    return Functions.aG(arrayList, fVar, this.j);
                case 246:
                    return Functions.aH(arrayList, fVar, this.j);
                case 247:
                    return Functions.aI(arrayList, fVar, this.j);
                case 248:
                    return Functions.aJ(arrayList, fVar, this.j);
                case 249:
                    return Functions.aK(arrayList, fVar, this.j);
                case 250:
                    return Functions.aO(arrayList, fVar, this.j);
                case 251:
                    return Functions.aP(arrayList, fVar, this.j);
                case 252:
                    return Functions.aQ(arrayList, fVar, this.j);
                case 253:
                    return Functions.aR(arrayList, fVar, this.j);
                case 254:
                    return Functions.aS(arrayList, fVar, this.j);
                case 255:
                    return Functions.aT(arrayList, fVar, this.j);
                case TDnsSourceType.kDSourceProxy /* 256 */:
                    return Functions.e(arrayList, fVar, this.j);
                case 257:
                    return Functions.f(arrayList, fVar, this.j);
                case 258:
                    return Functions.h(arrayList, fVar, this.j);
                case 259:
                    return Functions.i(arrayList, fVar, this.j);
                case 260:
                    return Functions.j(arrayList, fVar, this.j);
                case 261:
                    return Functions.k(arrayList, fVar, this.j);
                case 262:
                    return Functions.l(arrayList, fVar, this.j);
                case 263:
                    return Functions.m(arrayList, fVar, this.j);
                case 264:
                    return Functions.n(arrayList, fVar, this.j);
                case 265:
                    return Functions.o(arrayList, fVar, this.j);
                case 266:
                    return Functions.p(arrayList, fVar, this.j);
                case 267:
                    return Functions.q(arrayList, fVar, this.j);
                case 268:
                    return Functions.r(arrayList, fVar, this.j);
                case 269:
                    return Functions.s(arrayList, fVar, this.j);
                case 270:
                    return Functions.t(arrayList, fVar, this.j);
                case 271:
                    return Functions.u(arrayList, fVar, this.j);
                case 272:
                    return Functions.v(arrayList, fVar, this.j);
                case 273:
                    return Functions.w(arrayList, fVar, this.j);
                case 274:
                    return Functions.x(arrayList, fVar, this.j);
                case 275:
                    return Functions.y(arrayList, fVar, this.j);
                case 276:
                    return Functions.z(arrayList, fVar, this.j);
                case 277:
                    return Functions.A(arrayList, fVar, this.j);
                case 278:
                    return Functions.di(arrayList, fVar, this.j);
                case 279:
                    return Functions.fq(arrayList, fVar, this.j);
                case 280:
                    return Functions.cm(arrayList, fVar, this.j);
                case 281:
                    return Functions.cn(arrayList, fVar, this.j);
                case 282:
                    return Functions.co(arrayList, fVar, this.j);
                case 283:
                    return Functions.cp(arrayList, fVar, this.j);
                case 284:
                    return Functions.cq(arrayList, fVar, this.j);
                case 285:
                    return Functions.cr(arrayList, fVar, this.j);
                case 286:
                    return Functions.dx(arrayList, fVar, this.j);
                case 287:
                    return Functions.fy(arrayList, fVar, this.j);
                case 288:
                    return Functions.fz(arrayList, fVar, this.j);
                case 289:
                    return Functions.fv(arrayList, fVar, this.j);
                case 290:
                    return Functions.fx(arrayList, fVar, this.j);
                case 291:
                    return com.xunmeng.el.v8.function.k.b(arrayList, fVar, this.j);
                case 292:
                    return Functions.eb(arrayList, fVar, this.j);
                case 293:
                    return Functions.ec(arrayList, fVar, this.j);
                case 294:
                    return Functions.fg(arrayList, fVar, this.j);
                case 295:
                    return k(node, arrayList, fVar);
                case 296:
                    return v.a(arrayList, fVar, this.j);
                case 297:
                    return Functions.ey(arrayList, fVar, this.j);
                case 298:
                    return Functions.dK(arrayList, fVar, this.j);
                case 299:
                    return Functions.ek(arrayList, fVar, this.j);
                case 300:
                    return Functions.fc(arrayList, fVar, this.j);
                case 301:
                    return Functions.ff(arrayList, fVar, this.j);
                case 302:
                    return Functions.fh(arrayList, fVar, this.j);
                case 303:
                    return Functions.fi(arrayList, fVar, this.j);
                case 304:
                    return Functions.fj(arrayList, fVar, this.j);
                case 305:
                    return Functions.ei(arrayList, fVar, this.j);
                case 306:
                    return Functions.fb(arrayList, fVar, this.j);
                case 307:
                    return Functions.fm(arrayList, fVar, this.j);
                case 308:
                    return com.xunmeng.el.v8.function.k.c(arrayList, fVar, this.j);
                case 309:
                    return com.xunmeng.el.v8.function.k.d(arrayList, fVar, this.j);
                case 310:
                    return com.xunmeng.el.v8.function.k.e(arrayList, fVar, this.j);
                case 311:
                    return com.xunmeng.el.v8.function.k.g(arrayList, fVar, this.j);
                case 312:
                    return com.xunmeng.el.v8.function.k.h(arrayList, fVar, this.j);
                case 313:
                    return com.xunmeng.el.v8.function.k.i(arrayList, fVar, this.j);
                case 314:
                    return com.xunmeng.el.v8.function.k.f(arrayList, fVar, this.j);
                case 315:
                    return com.xunmeng.el.v8.function.k.j(arrayList, fVar, this.j);
                case 316:
                    return Functions.cs(arrayList, fVar, this.j);
                case 317:
                    return Functions.fB(arrayList, fVar, this.j);
                case 318:
                    return Functions.fC(arrayList, fVar, this.j);
                case 319:
                    return Functions.fD(arrayList, fVar, this.j);
                case 320:
                    return Functions.ej(arrayList, fVar, this.j);
                case 321:
                    return Functions.fV(arrayList, fVar, this.j);
                case 322:
                    return Functions.fW(arrayList, fVar, this.j);
                case 323:
                    return Functions.cD(arrayList, fVar, this.j);
                case 324:
                    return Functions.gf(arrayList, fVar, this.j);
                case 325:
                    return Functions.gn(arrayList, fVar, this.j);
                case 326:
                    return Functions.go(arrayList, fVar, this.j);
                case 327:
                    return Functions.P(arrayList, fVar, this.j);
                case 328:
                    return Functions.Q(arrayList, fVar, this.j);
                case 329:
                    return Functions.R(arrayList, fVar, this.j);
                case 330:
                    return v.a(arrayList, fVar, this.j);
                case 331:
                    return Functions.dL(arrayList, fVar, this.j);
                case 332:
                    return Functions.dM(arrayList, fVar, this.j);
                case 333:
                    return Functions.dN(arrayList, fVar, this.j);
                case 334:
                    return Functions.fk(arrayList, fVar, this.j);
                case 335:
                    return Functions.fl(arrayList, fVar, this.j);
                case 336:
                    return Functions.dO(arrayList, fVar, this.j);
                case 337:
                    return Functions.dP(arrayList, fVar, this.j);
                case 338:
                    return Functions.dQ(arrayList, fVar, this.j);
                case 339:
                    return Functions.dy(arrayList, fVar, this.j);
                case 340:
                    return k(node, arrayList, fVar);
                case 341:
                    return k(node, arrayList, fVar);
                case 342:
                    return k(node, arrayList, fVar);
                case 343:
                    return k(node, arrayList, fVar);
                case 344:
                    return k(node, arrayList, fVar);
                case 345:
                    return k(node, arrayList, fVar);
                case 346:
                    return k(node, arrayList, fVar);
                case 347:
                    return k(node, arrayList, fVar);
                case 348:
                    return k(node, arrayList, fVar);
                case 349:
                    return k(node, arrayList, fVar);
                case 350:
                    return k(node, arrayList, fVar);
                case 351:
                    return k(node, arrayList, fVar);
                case 352:
                    return k(node, arrayList, fVar);
                case 353:
                    return k(node, arrayList, fVar);
                case 354:
                    return k(node, arrayList, fVar);
                case 355:
                    return k(node, arrayList, fVar);
                case 356:
                    return k(node, arrayList, fVar);
                case 357:
                    return k(node, arrayList, fVar);
                case 358:
                    return k(node, arrayList, fVar);
                case 359:
                    return k(node, arrayList, fVar);
                case 360:
                    return k(node, arrayList, fVar);
                case 361:
                    return k(node, arrayList, fVar);
                case 362:
                    return k(node, arrayList, fVar);
                case 363:
                    return k(node, arrayList, fVar);
                case 364:
                    return k(node, arrayList, fVar);
                case 365:
                    return k(node, arrayList, fVar);
                case 366:
                    return k(node, arrayList, fVar);
                case 367:
                    return k(node, arrayList, fVar);
                case 368:
                    return k(node, arrayList, fVar);
                case 369:
                    return k(node, arrayList, fVar);
                case 370:
                    return k(node, arrayList, fVar);
                case 371:
                    return k(node, arrayList, fVar);
                case 372:
                    return k(node, arrayList, fVar);
                case 373:
                    return k(node, arrayList, fVar);
                case 374:
                    return k(node, arrayList, fVar);
                case 375:
                    return k(node, arrayList, fVar);
                case 376:
                    return k(node, arrayList, fVar);
                case 377:
                    return k(node, arrayList, fVar);
                case 378:
                    return k(node, arrayList, fVar);
                case 379:
                    return k(node, arrayList, fVar);
                case 380:
                    return k(node, arrayList, fVar);
                case 381:
                    return k(node, arrayList, fVar);
                case 382:
                    return k(node, arrayList, fVar);
                case 383:
                    return k(node, arrayList, fVar);
                case 384:
                    return k(node, arrayList, fVar);
                case 385:
                    return k(node, arrayList, fVar);
                case 386:
                    return k(node, arrayList, fVar);
                case 387:
                    return k(node, arrayList, fVar);
                case 388:
                    return k(node, arrayList, fVar);
                case 389:
                    return Functions.aU(arrayList, fVar, this.j);
                case 390:
                    return Functions.aV(arrayList, fVar, this.j);
                case 391:
                    return Functions.aW(arrayList, fVar, this.j);
                case 392:
                    return Functions.aX(arrayList, fVar, this.j);
                case 393:
                    return Functions.aY(arrayList, fVar, this.j);
                case 394:
                    return Functions.aZ(arrayList, fVar, this.j);
                case 395:
                    return Functions.ba(arrayList, fVar, this.j);
                case 396:
                    return Functions.bb(arrayList, fVar, this.j);
                case 397:
                    return Functions.bG(arrayList, fVar, this.j);
                case 398:
                    return Functions.bH(arrayList, fVar, this.j);
                case 399:
                    return Functions.bI(arrayList, fVar, this.j);
                case 400:
                    return Functions.bJ(arrayList, fVar, this.j);
                case 401:
                    return Functions.bK(arrayList, fVar, this.j);
                case 402:
                    return Functions.bL(arrayList, fVar, this.j);
                case 403:
                    return Functions.bM(arrayList, fVar, this.j);
                case 404:
                    return Functions.bN(arrayList, fVar, this.j);
                case 405:
                    return Functions.bc(arrayList, fVar, this.j);
                case 406:
                    return Functions.bd(arrayList, fVar, this.j);
                case 407:
                    return Functions.be(arrayList, fVar, this.j);
                case 408:
                    return Functions.bf(arrayList, fVar, this.j);
                case 409:
                    return Functions.bg(arrayList, fVar, this.j);
                case 410:
                    return Functions.bh(arrayList, fVar, this.j);
                case 411:
                    return Functions.bi(arrayList, fVar, this.j);
                case 412:
                    return Functions.bj(arrayList, fVar, this.j);
                case 413:
                    return Functions.bk(arrayList, fVar, this.j);
                case 414:
                    return Functions.bl(arrayList, fVar, this.j);
                case 415:
                    return Functions.bm(arrayList, fVar, this.j);
                case 416:
                    return Functions.bn(arrayList, fVar, this.j);
                case 417:
                    return Functions.bo(arrayList, fVar, this.j);
                case 418:
                    return k(node, arrayList, fVar);
                case 419:
                    return Functions.bE(arrayList, fVar, this.j);
                case 420:
                    return k(node, arrayList, fVar);
                case 421:
                    return Functions.bp(arrayList, fVar, this.j);
                case 422:
                    return Functions.bq(arrayList, fVar, this.j);
                case 423:
                    return Functions.br(arrayList, fVar, this.j);
                case 424:
                    return Functions.bs(arrayList, fVar, this.j);
                case 425:
                    return Functions.bt(arrayList, fVar, this.j);
                case 426:
                    return Functions.bu(arrayList, fVar, this.j);
                case 427:
                    return Functions.bv(arrayList, fVar, this.j);
                case 428:
                    return Functions.bw(arrayList, fVar, this.j);
                case 429:
                    return Functions.bx(arrayList, fVar, this.j);
                case 430:
                    return Functions.by(arrayList, fVar, this.j);
                case 431:
                    return Functions.bz(arrayList, fVar, this.j);
                case 432:
                    return Functions.bA(arrayList, fVar, this.j);
                case 433:
                    return Functions.bP(arrayList, fVar, this.j);
                case 434:
                    return Functions.bQ(arrayList, fVar, this.j);
                case 435:
                    return Functions.bO(arrayList, fVar, this.j);
                case 436:
                    return Functions.bR(arrayList, fVar, this.j);
                case 437:
                    return Functions.bS(arrayList, fVar, this.j);
                case 438:
                    return Functions.bT(arrayList, fVar, this.j);
                case 439:
                    return l.a(arrayList, fVar, this.j);
                case 440:
                    return Functions.bU(arrayList, fVar, this.j);
                case 441:
                    return Functions.bV(arrayList, fVar, this.j);
                case 442:
                    return Functions.bW(arrayList, fVar, this.j);
                case 443:
                    return Functions.fA(arrayList, fVar, this.j);
                case 444:
                    return Functions.fE(arrayList, fVar, this.j);
                case 445:
                    return Functions.fG(arrayList, fVar, this.j);
                case 446:
                    return Functions.fH(arrayList, fVar, this.j);
                case 447:
                    return Functions.fL(arrayList, fVar, this.j);
                case 448:
                    return Functions.Y(arrayList, fVar, this.j);
                case 449:
                    return Functions.Z(arrayList, fVar, this.j);
                case 450:
                    return Functions.aa(arrayList, fVar, this.j);
                case 451:
                    return Functions.ab(arrayList, fVar, this.j);
                case 452:
                    return Functions.eE(arrayList, fVar, this.j);
                case 453:
                    return Functions.eF(arrayList, fVar, this.j);
                case 454:
                    return Functions.eG(arrayList, fVar, this.j);
                case 455:
                    return Functions.eH(arrayList, fVar, this.j);
                case 456:
                    return Functions.eI(arrayList, fVar, this.j);
                case 457:
                    return Functions.S(arrayList, fVar, this.j);
                case 458:
                    return Functions.T(arrayList, fVar, this.j);
                case 459:
                    return Functions.U(arrayList, fVar, this.j);
                case 460:
                    return Functions.V(arrayList, fVar, this.j);
                case 461:
                    return Functions.X(arrayList, fVar, this.j);
                case 462:
                    return Functions.eh(arrayList, fVar, this.j);
                case 463:
                    return Functions.gi(arrayList, fVar, this.j);
                case 464:
                    return Functions.eS(arrayList, fVar, this.j);
                case 465:
                    return Functions.eJ(arrayList, fVar, this.j);
                case 466:
                    return Functions.eK(arrayList, fVar, this.j);
                case 467:
                    return Functions.eL(arrayList, fVar, this.j);
                case 468:
                    return Functions.eM(arrayList, fVar, this.j);
                case 469:
                    return Functions.bX(arrayList, fVar, this.j);
                case 470:
                    return c.e(arrayList, fVar, this.j);
                case 471:
                    return c.b(arrayList, fVar, this.j);
                case 472:
                    return c.c(arrayList, fVar, this.j);
                case 473:
                    return c.d(arrayList, fVar, this.j);
                case 474:
                    return c.a(arrayList, fVar, this.j);
                case 475:
                    return c.f(arrayList, fVar, this.j);
                case 476:
                    return k(node, arrayList, fVar);
                case 477:
                    return Functions.ed(arrayList, fVar, this.j);
                case 478:
                    return Functions.ef(arrayList, fVar, this.j);
                case 479:
                    return l.g(arrayList, fVar, this.j);
                case 480:
                    return Functions.ee(arrayList, fVar, this.j);
                case 481:
                    return Functions.eN(arrayList, fVar, this.j);
                case 482:
                    return Functions.eO(arrayList, fVar, this.j);
                case 483:
                    return Functions.eX(arrayList, fVar, this.j);
                case 484:
                    return Functions.eY(arrayList, fVar, this.j);
                case 485:
                    return Functions.fF(arrayList, fVar, this.j);
                case 486:
                    return Functions.fM(arrayList, fVar, this.j);
                case 487:
                    return Functions.eV(arrayList, fVar, this.j);
                case 488:
                    return Functions.eW(arrayList, fVar, this.j);
                case 489:
                    return Functions.fe(arrayList, fVar, this.j);
                case 490:
                    return Functions.fd(arrayList, fVar, this.j);
                case 491:
                    return w.a(arrayList, fVar, this.j);
                case 492:
                    return Functions.es(arrayList, fVar, this.j);
                case 493:
                    return Functions.er(arrayList, fVar, this.j);
                case 494:
                    return Functions.et(arrayList, fVar, this.j);
                case 495:
                    return Functions.eu(arrayList, fVar, this.j);
                case 496:
                    return Functions.ev(arrayList, fVar, this.j);
                case 497:
                    return Functions.ew(arrayList, fVar, this.j);
                case 498:
                    return Functions.ex(arrayList, fVar, this.j);
                case 499:
                    return w.g(arrayList, fVar, this.j);
                case 500:
                    return w.f(arrayList, fVar, this.j);
                case 501:
                    return Functions.fN(arrayList, fVar, this.j);
                case 502:
                    return Functions.eU(arrayList, fVar, this.j);
                case 503:
                    return Functions.eT(arrayList, fVar, this.j);
                case 504:
                    return com.xunmeng.pinduoduo.lego.v8.view.b.b.a(arrayList, fVar, this.j);
                case 505:
                    return com.xunmeng.pinduoduo.lego.v8.view.b.b.c(arrayList, fVar, this.j);
                case 506:
                    return Functions.fI(arrayList, fVar, this.j);
                case 507:
                    return Functions.fJ(arrayList, fVar, this.j);
                case 508:
                    return Functions.fK(arrayList, fVar, this.j);
                case 509:
                    return Functions.cP(arrayList, fVar, this.j);
                case 510:
                    return Functions.cQ(arrayList, fVar, this.j);
                case 511:
                    return Functions.cR(arrayList, fVar, this.j);
                case 512:
                    return Functions.cS(arrayList, fVar, this.j);
                case 513:
                    return Functions.cT(arrayList, fVar, this.j);
                case 514:
                    return Functions.cU(arrayList, fVar, this.j);
                case 515:
                    return Functions.cZ(arrayList, fVar, this.j);
                case 516:
                    return Functions.cV(arrayList, fVar, this.j);
                case 517:
                    return Functions.cW(arrayList, fVar, this.j);
                case 518:
                    return Functions.cX(arrayList, fVar, this.j);
                case 519:
                    return Functions.de(arrayList, fVar, this.j);
                case 520:
                    return Functions.cY(arrayList, fVar, this.j);
                case 521:
                    return Functions.eP(arrayList, fVar, this.j);
                case 522:
                    return Functions.eQ(arrayList, fVar, this.j);
                case 523:
                    return Functions.eR(arrayList, fVar, this.j);
                case 524:
                    return com.xunmeng.el.v8.function.l.a(arrayList, fVar, this.j);
                case 525:
                    return com.xunmeng.el.v8.function.l.b(arrayList, fVar, this.j);
                case 526:
                    return com.xunmeng.el.v8.function.l.c(arrayList, fVar, this.j);
                case 527:
                    return Functions.df(arrayList, fVar, this.j);
                case 528:
                    return Functions.dg(arrayList, fVar, this.j);
                case 529:
                    return Functions.dh(arrayList, fVar, this.j);
                case 530:
                    return l.d(arrayList, fVar, this.j);
                case 531:
                    return Functions.fY(arrayList, fVar, this.j);
                case 532:
                    return Functions.fZ(arrayList, fVar, this.j);
                case 533:
                    return com.xunmeng.el.v8.function.l.d(arrayList, fVar, this.j);
                case 534:
                    return com.xunmeng.el.v8.function.l.e(arrayList, fVar, this.j);
                case 535:
                    return com.xunmeng.el.v8.function.l.f(arrayList, fVar, this.j);
                case 536:
                    return com.xunmeng.el.v8.function.l.g(arrayList, fVar, this.j);
                case 537:
                    return com.xunmeng.el.v8.function.l.h(arrayList, fVar, this.j);
                case 538:
                    return com.xunmeng.el.v8.function.l.i(arrayList, fVar, this.j);
                case 539:
                    return com.xunmeng.el.v8.function.l.j(arrayList, fVar, this.j);
                case 540:
                    return com.xunmeng.el.v8.function.l.l(arrayList, fVar, this.j);
                case 541:
                    return com.xunmeng.el.v8.function.l.k(arrayList, fVar, this.j);
                case 542:
                    return com.xunmeng.el.v8.function.g.a(arrayList, fVar, this.j);
                case 543:
                    return com.xunmeng.el.v8.function.g.b(arrayList, fVar, this.j);
                case 544:
                    return com.xunmeng.el.v8.function.g.c(arrayList, fVar, this.j);
                case 545:
                    return com.xunmeng.el.v8.function.g.d(arrayList, fVar, this.j);
                case 546:
                    return l.b(arrayList, fVar, this.j);
                case 547:
                    return l.e(arrayList, fVar, this.j);
                case 548:
                    return l.h(arrayList, fVar, this.j);
                case 549:
                    return k(node, arrayList, fVar);
                case 550:
                    return k(node, arrayList, fVar);
                case 551:
                    return k(node, arrayList, fVar);
                case 552:
                    return k(node, arrayList, fVar);
                case 553:
                    return k(node, arrayList, fVar);
                case 554:
                    return k(node, arrayList, fVar);
                case 555:
                    return k(node, arrayList, fVar);
                case 556:
                    return k(node, arrayList, fVar);
                case 557:
                    return k(node, arrayList, fVar);
                case 558:
                    return k(node, arrayList, fVar);
                case 559:
                    return k(node, arrayList, fVar);
                case 560:
                    return k(node, arrayList, fVar);
                case 561:
                    return k(node, arrayList, fVar);
                case 562:
                    return k(node, arrayList, fVar);
                case 563:
                    return k(node, arrayList, fVar);
                case 564:
                    return k(node, arrayList, fVar);
                case 565:
                    return k(node, arrayList, fVar);
                case 566:
                    return k(node, arrayList, fVar);
                case 567:
                    return k(node, arrayList, fVar);
                case 568:
                    return Functions.gG(arrayList);
                case 569:
                    return Functions.gF(arrayList);
                case 570:
                    return k(node, arrayList, fVar);
                case 571:
                    return k(node, arrayList, fVar);
                case 572:
                    return k(node, arrayList, fVar);
                case 573:
                    return k(node, arrayList, fVar);
                case 574:
                    return k(node, arrayList, fVar);
                case 575:
                    return k(node, arrayList, fVar);
                case 576:
                    return k(node, arrayList, fVar);
                case 577:
                    return k(node, arrayList, fVar);
                case 578:
                    return k(node, arrayList, fVar);
                case 579:
                    return k(node, arrayList, fVar);
                case 580:
                    return k(node, arrayList, fVar);
                case 581:
                    return k(node, arrayList, fVar);
                case 582:
                    return k(node, arrayList, fVar);
                case 583:
                    return k(node, arrayList, fVar);
                case 584:
                    return k(node, arrayList, fVar);
                case 585:
                    return k(node, arrayList, fVar);
                case 586:
                    return k(node, arrayList, fVar);
                case 587:
                    return k(node, arrayList, fVar);
                case 588:
                    return k(node, arrayList, fVar);
                case 589:
                    return k(node, arrayList, fVar);
                case 590:
                    return Functions.W(arrayList, fVar, this.j);
                case 591:
                    return Functions.ac(arrayList, fVar, this.j);
                case 592:
                    return Functions.B(arrayList, fVar, this.j);
                case 593:
                    return Functions.C(arrayList, fVar, this.j);
                case 594:
                    return Functions.D(arrayList, fVar, this.j);
                case 595:
                    return Functions.E(arrayList, fVar, this.j);
                case 596:
                    return Functions.F(arrayList, fVar, this.j);
                case 597:
                    return k(node, arrayList, fVar);
                case 598:
                    return Functions.G(arrayList, fVar, this.j);
                case 599:
                    return Functions.H(arrayList, fVar, this.j);
                case 600:
                    return Functions.I(arrayList, fVar, this.j);
                case 601:
                    return Functions.K(arrayList, fVar, this.j);
                case 602:
                    return Functions.J(arrayList, fVar, this.j);
                case 603:
                    return Functions.dl(arrayList, fVar, this.j);
                case 604:
                    return Functions.dm(arrayList, fVar, this.j);
                case 605:
                    return e.a(arrayList, fVar, this.j);
                case 606:
                    return e.b(arrayList, fVar, this.j);
                case 607:
                    return e.c(arrayList, fVar, this.j);
                case 608:
                    return e.d(arrayList, fVar, this.j);
                case 609:
                    return e.e(arrayList, fVar, this.j);
                case 610:
                    return e.f(arrayList, fVar, this.j);
                case 611:
                    return Functions.eZ(arrayList, fVar, this.j);
                case 612:
                    return Functions.fO(arrayList, fVar, this.j);
                case 613:
                    return Functions.fP(arrayList, fVar, this.j);
                case 614:
                    com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.EventManager", "不支持preload op，可使用preloadLDS替换");
                    return k(node, arrayList, fVar);
                case 615:
                    return Functions.fR(arrayList, fVar, this.j);
                case 616:
                    return Functions.fS(arrayList, fVar, this.j);
                case 617:
                    return Functions.fU(arrayList, fVar, this.j);
                case 618:
                    return Functions.fX(arrayList, fVar, this.j);
                case 619:
                    return Functions.fa(arrayList, fVar, this.j);
                case 620:
                    return Functions.eg(arrayList, fVar, this.j);
                case 621:
                    return com.xunmeng.el.v8.function.n.p(arrayList, fVar, this.j);
                case 622:
                    return com.xunmeng.el.v8.function.n.q(arrayList, fVar, this.j);
                case 623:
                    return com.xunmeng.el.v8.function.n.r(arrayList, fVar, this.j);
                case 624:
                    return com.xunmeng.el.v8.function.n.s(arrayList, fVar, this.j);
                case 625:
                    return com.xunmeng.el.v8.function.n.t(arrayList, fVar, this.j);
                case 626:
                    return com.xunmeng.el.v8.function.n.u(arrayList, fVar, this.j);
                case 627:
                    return com.xunmeng.el.v8.function.n.v(arrayList, fVar, this.j);
                case 628:
                    return Functions.ga(arrayList, fVar, this.j);
                case 629:
                    return Functions.gb(arrayList, fVar, this.j);
                case 630:
                    return Functions.gc(arrayList, fVar, this.j);
                case 631:
                    return v.d(arrayList, fVar, this.j);
                default:
                    switch (i) {
                        case 652:
                            return Functions.gk(arrayList, fVar, this.j);
                        case 653:
                            return Functions.gm(arrayList, fVar, this.j);
                        case 654:
                            return z.b(arrayList, fVar, this.j);
                        case 655:
                            return com.xunmeng.el.v8.function.p.a(arrayList, fVar, this.j);
                        case 656:
                            return com.xunmeng.el.v8.function.p.b(arrayList, fVar, this.j);
                        case 657:
                            return com.xunmeng.el.v8.function.p.c(arrayList, fVar, this.j);
                        case 658:
                            return com.xunmeng.el.v8.function.p.d(arrayList, fVar, this.j);
                        case 659:
                            return com.xunmeng.el.v8.function.p.e(arrayList, fVar, this.j);
                        case 660:
                            return com.xunmeng.el.v8.function.p.f(arrayList, fVar, this.j);
                        case 661:
                            return com.xunmeng.el.v8.function.p.g(arrayList, fVar, this.j);
                        case 662:
                            return com.xunmeng.el.v8.function.p.h(arrayList, fVar, this.j);
                        case 663:
                            return com.xunmeng.el.v8.function.p.i(arrayList, fVar, this.j);
                        case 664:
                            return com.xunmeng.el.v8.function.p.j(arrayList, fVar, this.j);
                        case 665:
                            return com.xunmeng.el.v8.function.f.c(arrayList, fVar, this.j);
                        case 666:
                            return com.xunmeng.el.v8.function.f.a(arrayList, fVar, this.j);
                        case 667:
                            return com.xunmeng.el.v8.function.f.e(arrayList, fVar, this.j);
                        case 668:
                            return com.xunmeng.el.v8.function.f.g(arrayList, fVar, this.j);
                        case 669:
                            return com.xunmeng.el.v8.function.f.i(arrayList, fVar, this.j);
                        case 670:
                            return com.xunmeng.el.v8.function.f.k(arrayList, fVar, this.j);
                        case 671:
                            return com.xunmeng.el.v8.function.c.s(arrayList, fVar, this.j);
                        case 672:
                            return com.xunmeng.el.v8.function.c.t(arrayList, fVar, this.j);
                        case 673:
                            return com.xunmeng.el.v8.function.c.c(arrayList, fVar, this.j);
                        case 674:
                            return com.xunmeng.el.v8.function.c.e(arrayList, fVar, this.j);
                        case 675:
                            return com.xunmeng.el.v8.function.c.b(arrayList, fVar, this.j);
                        case 676:
                            return com.xunmeng.el.v8.function.c.d(arrayList, fVar, this.j);
                        case 677:
                            return com.xunmeng.el.v8.function.c.a(arrayList, fVar, this.j);
                        case 678:
                            return com.xunmeng.el.v8.function.c.f(arrayList, fVar, this.j);
                        case 679:
                            return com.xunmeng.el.v8.function.c.g(arrayList, fVar, this.j);
                        case 680:
                            return com.xunmeng.el.v8.function.c.h(arrayList, fVar, this.j);
                        case 681:
                            return com.xunmeng.el.v8.function.c.i(arrayList, fVar, this.j);
                        case 682:
                            return com.xunmeng.el.v8.function.c.j(arrayList, fVar, this.j);
                        case 683:
                            return com.xunmeng.el.v8.function.c.k(arrayList, fVar, this.j);
                        case 684:
                            return com.xunmeng.el.v8.function.c.l(arrayList, fVar, this.j);
                        case 685:
                            return com.xunmeng.el.v8.function.c.m(arrayList, fVar, this.j);
                        case 686:
                            return com.xunmeng.el.v8.function.c.n(arrayList, fVar, this.j);
                        case 687:
                            return com.xunmeng.el.v8.function.c.o(arrayList, fVar, this.j);
                        case 688:
                            return com.xunmeng.el.v8.function.c.p(arrayList, fVar, this.j);
                        case 689:
                            return com.xunmeng.el.v8.function.c.q(arrayList, fVar, this.j);
                        case 690:
                            return com.xunmeng.el.v8.function.c.r(arrayList, fVar, this.j);
                        case 691:
                            return com.xunmeng.el.v8.function.f.b(arrayList, fVar, this.j);
                        case 692:
                            return com.xunmeng.el.v8.function.f.d(arrayList, fVar, this.j);
                        case 693:
                            return com.xunmeng.el.v8.function.f.f(arrayList, fVar, this.j);
                        case 694:
                            return com.xunmeng.el.v8.function.f.h(arrayList, fVar, this.j);
                        case 695:
                            return com.xunmeng.el.v8.function.f.j(arrayList, fVar, this.j);
                        case 696:
                            return com.xunmeng.el.v8.function.i.a(arrayList, fVar, this.j);
                        case 697:
                            return DigestFunctions.c(arrayList, fVar, this.j);
                        case 698:
                            return DigestFunctions.d(arrayList, fVar, this.j);
                        case 699:
                            return DigestFunctions.e(arrayList, fVar, this.j);
                        case 700:
                            return DigestFunctions.f(arrayList, fVar, this.j);
                        case 701:
                            return DigestFunctions.g(arrayList, fVar, this.j);
                        case 702:
                            return DigestFunctions.h(arrayList, fVar, this.j);
                        case 703:
                            return c.j(arrayList, fVar, this.j);
                        case 704:
                            return c.l(arrayList, fVar, this.j);
                        case 705:
                            return com.xunmeng.pinduoduo.lego.v8.view.b.b.e(arrayList, fVar, this.j);
                        case 706:
                            return c.n(arrayList, fVar, this.j);
                        case 707:
                            return c.p(arrayList, fVar, this.j);
                        default:
                            switch (i) {
                                case 738:
                                    return y.a(arrayList, fVar, this.j);
                                case 739:
                                    return y.c(arrayList, fVar, this.j);
                                case 740:
                                    return y.e(arrayList, fVar, this.j);
                                default:
                                    switch (i) {
                                        case 754:
                                            return Functions.gq(arrayList, fVar, this.j);
                                        case 755:
                                            return Functions.gr(arrayList, fVar, this.j);
                                        case 756:
                                            return Functions.gu(arrayList, fVar, this.j);
                                        case 757:
                                            return Functions.gv(arrayList, fVar, this.j);
                                        case 758:
                                            return c.h(arrayList, fVar, this.j);
                                        case 759:
                                            return Functions.gw(arrayList, fVar, this.j);
                                        case 760:
                                            return Functions.gx(arrayList, fVar, this.j);
                                        default:
                                            switch (i) {
                                                case 762:
                                                    return Functions.gj(arrayList, fVar, this.j);
                                                case 763:
                                                    return k(node, arrayList, fVar);
                                                case 764:
                                                    return Functions.em(arrayList, fVar, this.j);
                                                case 765:
                                                    return Functions.el(arrayList, fVar, this.j);
                                                case 766:
                                                    return Functions.en(arrayList, fVar, this.j);
                                                case 767:
                                                    return k(node, arrayList, fVar);
                                                case 768:
                                                    return k(node, arrayList, fVar);
                                                case 769:
                                                    return Functions.eo(arrayList, fVar, this.j);
                                                case 770:
                                                    return k(node, arrayList, fVar);
                                                case 771:
                                                    return k(node, arrayList, fVar);
                                                case 772:
                                                    return k(node, arrayList, fVar);
                                                case 773:
                                                    return Functions.gz(arrayList, fVar, this.j);
                                                case 774:
                                                    return com.xunmeng.el.v8.function.g.e(arrayList, fVar, this.j);
                                                case 775:
                                                    return Functions.fn(arrayList, fVar, this.j);
                                                case 776:
                                                    return Functions.fo(arrayList, fVar, this.j);
                                                case 777:
                                                    return com.xunmeng.el.v8.function.f.l(arrayList, fVar, this.j);
                                                case 778:
                                                    return com.xunmeng.el.v8.function.g.f(arrayList, fVar, this.j);
                                                case 779:
                                                    return Functions.dq(arrayList, fVar, this.j);
                                                case 780:
                                                    return Functions.dr(arrayList, fVar, this.j);
                                                case 781:
                                                    return k(node, arrayList, fVar);
                                                case 782:
                                                    return Functions.gA(arrayList, fVar, this.j);
                                                case 783:
                                                    return Functions.gB(arrayList, fVar, this.j);
                                                case 784:
                                                    return Functions.gC(arrayList, fVar, this.j);
                                                case 785:
                                                    return Functions.gE(arrayList, fVar, this.j);
                                                case 786:
                                                    return Functions.gH(arrayList, fVar, this.j);
                                                case 787:
                                                    return w.m(arrayList, fVar, this.j);
                                                case 788:
                                                    return w.c(arrayList, fVar, this.j);
                                                case 789:
                                                    return Functions.fK(arrayList, fVar, this.j);
                                                case 790:
                                                    return Functions.gI(arrayList, fVar, this.j);
                                                case 791:
                                                    return Functions.gJ(arrayList, fVar, this.j);
                                                case 792:
                                                    return Functions.gK(arrayList, fVar, this.j);
                                                case 793:
                                                    return Functions.fw();
                                                case 794:
                                                    return k(node, arrayList, fVar);
                                                case 795:
                                                    return k(node, arrayList, fVar);
                                                case 796:
                                                    return Functions.dG(arrayList, fVar, this.j);
                                                case 797:
                                                    return Functions.dE(arrayList, fVar, this.j);
                                                case 798:
                                                    return Functions.gs(arrayList, fVar, this.j);
                                                case 799:
                                                    return v.b(arrayList, this.j);
                                                case 800:
                                                    return v.c(arrayList, this.j);
                                                case 801:
                                                    return Functions.gD(arrayList, fVar, this.j);
                                                case 802:
                                                    return w.l(arrayList, fVar, this.j);
                                                case 803:
                                                    return Functions.gt(arrayList, fVar, this.j);
                                                default:
                                                    return k(node, arrayList, fVar);
                                            }
                                    }
                            }
                    }
            }
        }
        return Functions.gp(arrayList, fVar, this.j);
    }
}
