package com.xunmeng.pinduoduo.lego.v8.parser;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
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
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ah {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(a aVar, com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int i;
        if (ahVar == null || ahVar.aF != 5 || ahVar.aE == null || ahVar.aJ == 0) {
            return;
        }
        if (((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[0]).bt() == 63) {
            com.xunmeng.pinduoduo.m2.core.ah ahVar2 = (com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[1];
            if (ahVar2.aF == 5 && ahVar2.aE != null) {
                for (int i2 = 0; i2 < ahVar2.aJ; i2++) {
                    aVar.fS((com.xunmeng.pinduoduo.m2.core.ah) ahVar2.aE[i2], cVar);
                }
            }
            i = 2;
        } else {
            i = 0;
        }
        if (ahVar.aJ > i && ((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i]).bt() == 198) {
            aVar.fS((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i + 1], cVar);
            i += 2;
        }
        while (true) {
            int i3 = i + 1;
            if (i3 >= ahVar.aJ) {
                return;
            }
            int bt = ((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i]).bt();
            com.xunmeng.pinduoduo.m2.core.ah ahVar3 = (com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i3];
            switch (bt) {
                case 0:
                    aVar.d = null;
                    Object f = com.xunmeng.el.v8.c.a.f(ahVar3, null);
                    if (f instanceof JSONObject) {
                        aVar.d = (JSONObject) f;
                        break;
                    } else if (f instanceof String) {
                        try {
                            aVar.d = new JSONObject((String) f);
                            break;
                        } catch (Exception unused) {
                            break;
                        }
                    }
                    break;
                case 1:
                    aVar.f = b.a(ahVar3.bt());
                    break;
                case 2:
                    aVar.g = d.b(ahVar3.br(), cVar);
                    break;
                case 3:
                    aVar.h = (float) ahVar3.br();
                    break;
                case 4:
                    aVar.i = d.b(ahVar3.br(), cVar);
                    break;
                case 5:
                    aVar.j = (float) ahVar3.br();
                    break;
                case 6:
                    aVar.k = d.b(ahVar3.br(), cVar);
                    break;
                case 7:
                    aVar.l = (float) ahVar3.br();
                    break;
                case 8:
                    aVar.m = d.b(ahVar3.br(), cVar);
                    break;
                case 9:
                    aVar.n = (float) ahVar3.br();
                    break;
                case 10:
                    aVar.o = d.b(ahVar3.br(), cVar);
                    break;
                case 11:
                    aVar.p = (float) ahVar3.br();
                    break;
                case 12:
                    aVar.q = d.b(ahVar3.br(), cVar);
                    break;
                case 13:
                    aVar.r = (float) ahVar3.br();
                    break;
                case 14:
                    aVar.s = k.a(ahVar3.bt());
                    break;
                case 15:
                    aVar.t = (float) ahVar3.br();
                    break;
                case 16:
                    aVar.u = (int) ahVar3.aC;
                    break;
                case 17:
                    aVar.v = d.b(ahVar3.br(), cVar);
                    break;
                case 18:
                    aVar.w = d.b(ahVar3.br(), cVar);
                    break;
                case 19:
                    aVar.x = d.b(ahVar3.br(), cVar);
                    break;
                case 20:
                    aVar.y = d.b(ahVar3.br(), cVar);
                    break;
                case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                    aVar.z = d.b(ahVar3.br(), cVar);
                    break;
                case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                    aVar.A = d.b(ahVar3.br(), cVar);
                    break;
                case VideoShootType.VideoRecordMealByLego /* 23 */:
                    aVar.B = d.b(ahVar3.br(), cVar);
                    break;
                case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                    aVar.C = d.b(ahVar3.br(), cVar);
                    break;
                case 25:
                    aVar.D = s.a(ahVar3.bt());
                    break;
                case 26:
                    aVar.E = d.b(ahVar3.br(), cVar);
                    break;
                case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                    aVar.F = d.b(ahVar3.br(), cVar);
                    break;
                case 28:
                    aVar.G = d.b(ahVar3.br(), cVar);
                    break;
                case 29:
                    aVar.H = d.b(ahVar3.br(), cVar);
                    break;
                case SocialConsts.IUgcType.MOOD /* 30 */:
                    aVar.I = ae.m(ahVar3);
                    break;
                case 31:
                    aVar.J = n.a(ahVar3.bt());
                    break;
                case TDnsSourceType.kDSourceWhite /* 32 */:
                    aVar.K = o.a(ahVar3.bt());
                    break;
                case 33:
                    aVar.L = m.a(ahVar3.bt());
                    break;
                case 34:
                    aVar.M = q.a(ahVar3.bt());
                    break;
                case 35:
                    aVar.N = ahVar3.bz();
                    break;
                case Coupon.MALL_LIKE_COUPON /* 36 */:
                    aVar.O = ahVar3.bz();
                    break;
                case LangUtils.HASH_OFFSET /* 37 */:
                    aVar.P = ahVar3.bz();
                    break;
                case 38:
                    aVar.Q = ahVar3.aO();
                    break;
                case 39:
                    aVar.R = d.b(ahVar3.br(), cVar);
                    break;
                case 40:
                    aVar.S = (int) ahVar3.aC;
                    break;
                case 41:
                    aVar.T = ahVar3.bt();
                    break;
                case 42:
                    aVar.U = ahVar3.aO();
                    break;
                case 43:
                    aVar.V = ahVar3.aO();
                    break;
                case 44:
                    aVar.W = e.a(ahVar3.bt());
                    break;
                case 45:
                    aVar.X = ahVar3.aO();
                    break;
                case 46:
                    aVar.Y = ahVar3.bz();
                    break;
                case 47:
                    aVar.Z = ahVar3.bz();
                    break;
                case 48:
                    aVar.aa = r.a(ahVar3.bt());
                    break;
                case 49:
                    aVar.ab = y.a(ahVar3.bt());
                    break;
                case 50:
                    aVar.ac = p.a(ahVar3.bt());
                    break;
                case 51:
                    aVar.ad = m.a(ahVar3.bt());
                    break;
                case 52:
                    aVar.ae = w.a(ahVar3.bt());
                    break;
                case 53:
                    aVar.af = ahVar3.bt();
                    break;
                case 54:
                    aVar.ag = ahVar3.bt();
                    break;
                case SocialConsts.IUgcType.TOPIC /* 55 */:
                    aVar.ah = (int) ahVar3.aC;
                    break;
                case 56:
                    aVar.ai = d.a(ahVar3.br(), cVar);
                    break;
                case 57:
                    aVar.aj = d.a(ahVar3.br(), cVar);
                    break;
                case 58:
                    aVar.ak = d.a(ahVar3.br(), cVar);
                    break;
                case 59:
                    aVar.al = d.a(ahVar3.br(), cVar);
                    break;
                case 60:
                    aVar.am = d.a(ahVar3.br(), cVar);
                    break;
                case 61:
                    aVar.an = ahVar3.bz();
                    break;
                case 62:
                    aVar.ao = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 63:
                    aVar.ap = null;
                    for (int i4 = 0; i4 < ahVar3.aJ; i4++) {
                        aVar.fS((com.xunmeng.pinduoduo.m2.core.ah) ahVar3.aE[i4], cVar);
                    }
                    break;
                case TDnsSourceType.kDSourceGwOffline /* 64 */:
                    aVar.aq = ao.b(ahVar3, cVar);
                    break;
                case 65:
                    aVar.ar = ahVar3.aO();
                    break;
                case 66:
                    aVar.as = ahVar3.aO();
                    break;
                case 67:
                    aVar.at = (int) ahVar3.aC;
                    break;
                case 68:
                    aVar.au = (int) ahVar3.aC;
                    break;
                case 69:
                    aVar.av = (int) ahVar3.br();
                    break;
                case 70:
                    aVar.aw = ahVar3.aO();
                    break;
                case 71:
                    aVar.ax = (float) ahVar3.br();
                    break;
                case 72:
                    aVar.ay = (float) ahVar3.br();
                    break;
                case 73:
                    aVar.az = (float) ahVar3.br();
                    break;
                case 74:
                    aVar.aA = (float) ahVar3.br();
                    break;
                case 75:
                    aVar.aB = (float) ahVar3.br();
                    break;
                case 76:
                    aVar.aC = (float) ahVar3.br();
                    break;
                case SocialConsts.IUgcType.FRIEND_ASSIST_COUPON /* 77 */:
                    aVar.aD = (float) ahVar3.br();
                    break;
                case 78:
                    aVar.aE = (float) ahVar3.br();
                    break;
                case 79:
                    aVar.aF = (float) ahVar3.br();
                    break;
                case 80:
                    aVar.aG = (float) ahVar3.br();
                    break;
                case 81:
                    aVar.aH = (float) ahVar3.br();
                    break;
                case 82:
                    aVar.aI = (float) ahVar3.br();
                    break;
                case 83:
                    aVar.aJ = (float) ahVar3.br();
                    break;
                case SocialConsts.IUgcType.COLLECT_LIKES /* 84 */:
                    aVar.aK = ap.b(ahVar3, cVar);
                    break;
                case 85:
                    aVar.aL = (float) ahVar3.br();
                    break;
                case SocialConsts.IUgcType.INFLATED_COUPON /* 86 */:
                    aVar.aM = d.a(ahVar3.br(), cVar);
                    break;
                case 87:
                    aVar.aN = d.b(ahVar3.br(), cVar);
                    break;
                case 88:
                    aVar.aO = i.a(ahVar3.bt());
                    break;
                case 89:
                    aVar.aP = l.a(ahVar3.bt());
                    break;
                case 90:
                    aVar.aQ = h.a(ahVar3.bt());
                    break;
                case 91:
                    aVar.aR = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 92:
                    aVar.aS = d.a(ahVar3.br(), cVar);
                    break;
                case 93:
                    aVar.aT = ahVar3.bz();
                    break;
                case 94:
                    aVar.aU = ahVar3.bz();
                    break;
                case 95:
                    aVar.aV = ahVar3.bz();
                    break;
                case 96:
                    aVar.aW = ahVar3.bz();
                    break;
                case 97:
                    aVar.aX = c.a(ahVar3.bt());
                    break;
                case 98:
                    aVar.aY = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case CompleteModel.TYPE_BUSINESS_DISMISS_MAX /* 99 */:
                    aVar.aZ = ahVar3.bt();
                    break;
                case 100:
                    aVar.ba = (int) ahVar3.br();
                    break;
                case 101:
                    aVar.bb = ahVar3.bt();
                    break;
                case 102:
                    aVar.bc = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 103:
                    aVar.bd = Double.valueOf(ahVar3.br());
                    break;
                case ErrorCode.EVENT_TRANSFER_ERROR /* 104 */:
                    aVar.be = String.valueOf(ahVar3.br());
                    break;
                case ConversationInfo.CONVERSATION_SUB_TYPE_MALL /* 105 */:
                    aVar.bf = ahVar3.aO();
                    break;
                case ConversationInfo.CONVERSATION_SUB_TYPE_BRAND /* 106 */:
                    aVar.bg = ahVar3.bz();
                    break;
                case 107:
                    aVar.bh = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 108:
                    aVar.bi = d.a(ahVar3.br(), cVar);
                    break;
                case 109:
                    aVar.bj = d.a(ahVar3.br(), cVar);
                    break;
                case 110:
                    aVar.bk = d.a(ahVar3.br(), cVar);
                    break;
                case 111:
                    aVar.bl = ahVar3.bt();
                    break;
                case 112:
                    aVar.bm = (int) ahVar3.br();
                    break;
                case 113:
                    aVar.bn = ahVar3.aO();
                    break;
                case Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS /* 114 */:
                    aVar.bo = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 115:
                    aVar.bp = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 116:
                    aVar.bq = ad.a(ahVar3.aO());
                    break;
                case 117:
                    aVar.br = (float) ahVar3.br();
                    break;
                case 118:
                    aVar.bs = ahVar3.bz();
                    break;
                case 119:
                    aVar.bt = ahVar3.aO();
                    break;
                case 120:
                    aVar.bu = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case ActivityBannerInfo.CHANNEL_DOUBLE_FLIP /* 121 */:
                    aVar.bv = ahVar3.bz();
                    break;
                case 122:
                    aVar.bw = d.a(ahVar3.br(), cVar);
                    break;
                case 123:
                    aVar.bx = ahVar3.aO();
                    break;
                case 124:
                    aVar.by = ahVar3.bz();
                    break;
                case ErrorCode.EVENT_NETWORK_NO_CALLBACK /* 125 */:
                    aVar.bz = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case ErrorCode.EVENT_DATA_ENCODED /* 126 */:
                    aVar.bA = ahVar3.bt();
                    break;
                case 127:
                    aVar.bB = ahVar3.aO();
                    break;
                case TDnsSourceType.kDSourceSession /* 128 */:
                    aVar.bC = ahVar3.aO();
                    break;
                case 129:
                    aVar.bD = ahVar3.aO();
                    break;
                case 130:
                    aVar.bE = ahVar3.bt();
                    break;
                case 131:
                    aVar.bF = d.a(ahVar3.br(), cVar);
                    break;
                case 132:
                    aVar.bG = d.a(ahVar3.br(), cVar);
                    break;
                case 133:
                    aVar.bH = d.a(ahVar3.br(), cVar);
                    break;
                case 134:
                    aVar.bI = d.a(ahVar3.br(), cVar);
                    break;
                case 135:
                    aVar.bJ = ahVar3.bz();
                    break;
                case 136:
                    aVar.bK = d.a(ahVar3.br(), cVar);
                    break;
                case 137:
                    aVar.bL = d.a(ahVar3.br(), cVar);
                    break;
                case 138:
                    aVar.bM = ahVar3.bt();
                    break;
                case 139:
                    aVar.bN = d.a(ahVar3.br(), cVar);
                    break;
                case 140:
                    aVar.bO = (int) ahVar3.br();
                    break;
                case 141:
                    aVar.bP = d.a(ahVar3.br(), cVar);
                    break;
                case 142:
                    aVar.bQ = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 143:
                    aVar.bR = ahVar3.bz();
                    break;
                case 144:
                    aVar.bS = ab.a(ahVar3.bt());
                    break;
                case 145:
                    aVar.bT = ahVar3.aO();
                    break;
                case 146:
                    aVar.bU = (int) ahVar3.aC;
                    break;
                case 147:
                    aVar.bV = d.a(ahVar3.br(), cVar);
                    break;
                case 148:
                    aVar.bW = ahVar3.bz();
                    break;
                case 149:
                    aVar.bX = (float) ahVar3.br();
                    break;
                case 150:
                    aVar.bY = ahVar3.bt();
                    break;
                case 151:
                    aVar.bZ = ahVar3.bz();
                    break;
                case 152:
                    aVar.ca = ahVar3.bt();
                    break;
                case 153:
                    aVar.cb = ahVar3.aO();
                    break;
                case 154:
                    aVar.f16930cc = ahVar3.aO();
                    break;
                case 155:
                    aVar.cd = ahVar3.bz();
                    break;
                case 156:
                    aVar.ce = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 157:
                    aVar.cf = ahVar3.bt();
                    break;
                case 158:
                    aVar.cg = ahVar3.bt();
                    break;
                case 159:
                    aVar.ch = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 160:
                    aVar.ci = d.a(ahVar3.br(), cVar);
                    break;
                case 161:
                    aVar.cj = (int) ahVar3.aC;
                    break;
                case 162:
                    aVar.ck = (int) ahVar3.aC;
                    break;
                case 163:
                    aVar.cl = v.a(ahVar3.bt());
                    break;
                case 164:
                    aVar.cm = d.a(ahVar3.br(), cVar);
                    break;
                case 165:
                    aVar.cn = d.a(ahVar3.br(), cVar);
                    break;
                case 166:
                    aVar.co = d.a(ahVar3.br(), cVar);
                    break;
                case 167:
                    aVar.cp = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 168:
                    aVar.cq = ae.j(ahVar3);
                    break;
                case 169:
                    aVar.cr = ahVar3.bz();
                    break;
                case 170:
                    aVar.cs = ahVar3.bt();
                    break;
                case 171:
                    aVar.ct = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 172:
                    aVar.cu = (int) ahVar3.aC;
                    break;
                case 173:
                    aVar.cv = (int) ahVar3.aC;
                    break;
                case 174:
                    aVar.cw = (int) ahVar3.aC;
                    break;
                case 175:
                    aVar.cx = g.a(ahVar3.bt());
                    break;
                case 176:
                    aVar.cy = d.a(ahVar3.br(), cVar);
                    break;
                case 177:
                    aVar.cz = d.a(ahVar3.br(), cVar);
                    break;
                case 178:
                    aVar.cA = d.a(ahVar3.br(), cVar);
                    break;
                case 179:
                    aVar.cB = d.a(ahVar3.br(), cVar);
                    break;
                case 180:
                    aVar.cC = d.a(ahVar3.br(), cVar);
                    break;
                case 181:
                    aVar.cD = d.a(ahVar3.br(), cVar);
                    break;
                case 182:
                    aVar.cE = ahVar3.aO();
                    break;
                case 183:
                    aVar.cF = d.b(ahVar3.br(), cVar);
                    break;
                case 184:
                    aVar.cG = d.b(ahVar3.br(), cVar);
                    break;
                case 185:
                    aVar.cH = d.b(ahVar3.br(), cVar);
                    break;
                case 186:
                    aVar.cI = (float) ahVar3.br();
                    break;
                case 187:
                    aVar.cJ = (float) ahVar3.br();
                    break;
                case 188:
                    aVar.cK = (float) ahVar3.br();
                    break;
                case 189:
                    aVar.cL = (float) ahVar3.br();
                    break;
                case 190:
                    aVar.cM = (float) ahVar3.br();
                    break;
                case 191:
                    aVar.cN = ahVar3.bt();
                    break;
                case 192:
                    aVar.cO = ahVar3.bt();
                    break;
                case 193:
                    aVar.cP = ahVar3.bt();
                    break;
                case 194:
                    aVar.cQ = j.a(ahVar3.bt());
                    break;
                case 195:
                    aVar.cR = ahVar3.bt();
                    break;
                case 196:
                    aVar.cS = aVar.cS;
                    if (ahVar3.aF == 5) {
                        aVar.cS = ae.p(ahVar3);
                        break;
                    } else {
                        aVar.cS = Integer.valueOf(ahVar3.bt());
                        break;
                    }
                case 197:
                    aVar.cT = ahVar3.bz();
                    break;
                case 198:
                    aVar.cU = null;
                    aVar.fS(ahVar3, cVar);
                    break;
                case 199:
                    aVar.cV = aq.a(ahVar3.bt());
                    break;
                case CommandConfig.VIDEO_DUMP /* 200 */:
                    aVar.cW = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 201:
                    aVar.cX = (float) ahVar3.br();
                    break;
                case 202:
                    aVar.cY = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 203:
                    aVar.cZ = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 204:
                    aVar.da = ahVar3.bt();
                    break;
                case 205:
                    aVar.db = ahVar3.bt();
                    break;
                case 206:
                    aVar.dc = ahVar3.aO();
                    break;
                case 207:
                    aVar.dd = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 208:
                    aVar.de = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 209:
                    aVar.df = ahVar3.bt();
                    break;
                case 210:
                    aVar.dg = (int) ahVar3.aC;
                    break;
                case 211:
                    aVar.dh = ahVar3.bt();
                    break;
                case 212:
                    aVar.di = ahVar3.bz();
                    break;
                case 213:
                    aVar.dj = ahVar3.bt();
                    break;
                case 214:
                    aVar.dk = ahVar3.aO();
                    break;
                case 215:
                    aVar.dl = f.b(ahVar3, cVar);
                    break;
                case 216:
                    aVar.dm = d.a(ahVar3.br(), cVar);
                    break;
                case 217:
                    aVar.dn = d.a(ahVar3.br(), cVar);
                    break;
                case 218:
                    aVar.f8do = d.a(ahVar3.br(), cVar);
                    break;
                case 219:
                    aVar.dp = (int) ahVar3.aC;
                    break;
                case 220:
                    aVar.dq = (float) ahVar3.br();
                    break;
                case 221:
                    aVar.dr = ae.h(ahVar3);
                    break;
                case 222:
                    aVar.ds = ae.f(ahVar3);
                    break;
                case 223:
                    aVar.dt = ahVar3.bt();
                    break;
                case 224:
                    aVar.du = ahVar3.aO();
                    break;
                case 225:
                    aVar.dv = (float) ahVar3.br();
                    break;
                case 226:
                    aVar.dw = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 227:
                    aVar.dx = ahVar3.bt();
                    break;
                case 228:
                    aVar.dy = ahVar3.bz();
                    break;
                case 229:
                    aVar.dz = ahVar3.bz();
                    break;
                case 230:
                    aVar.dA = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 231:
                    aVar.dB = ahVar3.bt();
                    break;
                case 232:
                    aVar.dC = d.a(ahVar3.br(), cVar);
                    break;
                case 233:
                    aVar.dD = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 234:
                    aVar.dE = ahVar3.aO();
                    break;
                case 235:
                    aVar.dF = (int) ahVar3.aC;
                    break;
                case 236:
                    aVar.dG = ahVar3.bz();
                    break;
                case 237:
                    aVar.dH = ahVar3.bz();
                    break;
                case 238:
                    aVar.dI = ahVar3.bz();
                    break;
                case 239:
                    aVar.dJ = d.b(ahVar3.br(), cVar);
                    break;
                case 240:
                    aVar.dK = ahVar3.bt();
                    break;
                case 241:
                    aVar.dL = ahVar3.bt();
                    break;
                case 242:
                    aVar.dM = ahVar3.bt();
                    break;
                case 243:
                    aVar.dN = aq.a(ahVar3.bt());
                    break;
                case 244:
                    aVar.dO = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 245:
                    aVar.dP = ahVar3.bz();
                    break;
                case 246:
                    aVar.dQ = ahVar3.bz();
                    break;
                case 247:
                    aVar.dR = ahVar3.bz();
                    break;
                case 248:
                    aVar.dS = ahVar3.bz();
                    break;
                case 249:
                    aVar.dT = ahVar3.aO();
                    break;
                case 250:
                    aVar.dU = (int) ahVar3.aC;
                    break;
                case 251:
                    aVar.dV = d.b(ahVar3.br(), cVar);
                    break;
                case 252:
                    aVar.dW = d.b(ahVar3.br(), cVar);
                    break;
                case 253:
                    aVar.dX = d.b(ahVar3.br(), cVar);
                    break;
                case 254:
                    aVar.dY = ahVar3.bz();
                    break;
                case 255:
                    aVar.dZ = t.a(ahVar3.bt());
                    break;
                case TDnsSourceType.kDSourceProxy /* 256 */:
                    aVar.ea = d.b(ahVar3.br(), cVar);
                    break;
                case 257:
                    aVar.eb = d.b(ahVar3.br(), cVar);
                    break;
                case 258:
                    aVar.ec = (float) ahVar3.br();
                    break;
                case 259:
                    aVar.ed = (float) ahVar3.br();
                    break;
                case 260:
                    aVar.ee = ahVar3.aO();
                    break;
                case 261:
                    aVar.ef = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 262:
                    aVar.eg = ahVar3.bz();
                    break;
                case 263:
                    aVar.eh = ahVar3.bz();
                    break;
                case 264:
                    aVar.ei = ahVar3.bz();
                    break;
                case 265:
                    aVar.ej = ahVar3.bz();
                    break;
                case 266:
                    aVar.ek = (float) ahVar3.br();
                    break;
                case 267:
                    aVar.el = ahVar3.bt();
                    break;
                case 268:
                    aVar.em = ahVar3.bz();
                    break;
                case 269:
                    aVar.en = ahVar3.bt();
                    break;
                case 270:
                    aVar.eo = ahVar3.bz();
                    break;
                case 271:
                    aVar.ep = ahVar3.aO();
                    break;
                case 272:
                    aVar.eq = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 273:
                    aVar.er = ahVar3.bz();
                    break;
                case 274:
                    aVar.es = ahVar3.bz();
                    break;
                case 275:
                    aVar.et = ahVar3.bt();
                    break;
                case 276:
                    aVar.eu = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 277:
                    aVar.ev = ahVar3.bz();
                    break;
                case 278:
                    aVar.ew = d.b(ahVar3.br(), cVar);
                    break;
                case 280:
                    aVar.ex = ahVar3.bt();
                    break;
                case 281:
                    aVar.ey = (float) ahVar3.br();
                    break;
                case 282:
                    aVar.ez = (float) ahVar3.br();
                    break;
                case 283:
                    aVar.eA = ahVar3.bt();
                    break;
                case 284:
                    aVar.eB = (float) ahVar3.br();
                    break;
                case 285:
                    aVar.eC = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 286:
                    aVar.eD = ahVar3.bt();
                    break;
                case 287:
                    aVar.eE = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 288:
                    aVar.eF = ahVar3.bz();
                    break;
                case 289:
                    aVar.eG = ahVar3.bt();
                    break;
                case 290:
                    aVar.eH = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 291:
                    aVar.eI = ahVar3.aO();
                    break;
                case 292:
                    aVar.eJ = ahVar3.bz();
                    break;
                case 293:
                    aVar.eK = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 294:
                    aVar.eL = ahVar3.bt();
                    break;
                case 295:
                    aVar.eM = ahVar3.bz();
                    break;
                case 296:
                    aVar.eN = (JSONObject) com.xunmeng.el.v8.c.a.h(ahVar3, 0);
                    break;
                case 297:
                    aVar.eO = ae.f(ahVar3);
                    break;
                case 298:
                    aVar.eP = ahVar3.bz();
                    break;
                case 299:
                    aVar.eQ = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 300:
                    aVar.eR = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 301:
                    aVar.eS = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 302:
                    aVar.eT = x.b(ahVar3, cVar);
                    break;
                case 303:
                    aVar.eU = (int) ahVar3.aC;
                    break;
                case 304:
                    aVar.eV = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 305:
                    aVar.eW = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 306:
                    aVar.eX = ahVar3.bt();
                    break;
                case 307:
                    aVar.eY = ahVar3.bt();
                    break;
                case 308:
                    aVar.eZ = ahVar3.aO();
                    break;
                case 309:
                    aVar.fa = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 310:
                    aVar.fb = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 311:
                    aVar.fc = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 312:
                    aVar.fd = ahVar3.bz();
                    break;
                case 313:
                    aVar.fe = ahVar3.bt();
                    break;
                case 314:
                    aVar.ff = d.b(ahVar3.br(), cVar);
                    break;
                case 315:
                    aVar.fg = ahVar3.bz();
                    break;
                case 316:
                    aVar.fh = ahVar3.bt();
                    break;
                case 317:
                    aVar.fi = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 318:
                    aVar.fj = (JSONArray) com.xunmeng.el.v8.c.a.h(ahVar3, 0);
                    break;
                case 319:
                    aVar.fk = ahVar3.bz();
                    break;
                case 320:
                    aVar.fl = d.b(ahVar3.br(), cVar);
                    break;
                case 321:
                    aVar.fm = (float) ahVar3.br();
                    break;
                case 322:
                    aVar.fn = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 323:
                    aVar.fo = ahVar3.bt();
                    break;
                case 324:
                    aVar.fp = ahVar3.aO();
                    break;
                case 325:
                    aVar.fq = ahVar3.bz();
                    break;
                case 326:
                    aVar.fr = ahVar3.bt();
                    break;
                case 327:
                    aVar.fs = ahVar3.bz();
                    break;
                case 328:
                    aVar.ft = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 329:
                    aVar.fu = ahVar3.bz();
                    break;
                case 330:
                    aVar.fv = ahVar3.bt();
                    break;
                case 331:
                    aVar.fw = d.b(ahVar3.br(), cVar);
                    break;
                case 332:
                    aVar.fx = d.b(ahVar3.br(), cVar);
                    break;
                case 333:
                    aVar.fy = ahVar3.bz();
                    break;
                case 334:
                    aVar.fz = ahVar3.aO();
                    break;
                case 335:
                    aVar.fA = com.xunmeng.pinduoduo.aop_defensor.p.g(u.b(ahVar3));
                    break;
                case 336:
                    aVar.fB = ahVar3.bz();
                    break;
                case 337:
                    aVar.fC = d.b(ahVar3.br(), cVar);
                    break;
                case 338:
                    aVar.fD = d.b(ahVar3.br(), cVar);
                    break;
                case 339:
                    aVar.fE = ahVar3.bz();
                    break;
                case 340:
                    aVar.fF = ahVar3.bt();
                    break;
                case 341:
                    aVar.fG = ahVar3.bt();
                    break;
                case 342:
                    aVar.fH = ahVar3.bt();
                    break;
                case 343:
                    aVar.fI = ahVar3.bt();
                    break;
                case 344:
                    aVar.fJ = (JSONObject) com.xunmeng.el.v8.c.a.f(ahVar3, null);
                    break;
                case 345:
                    aVar.fK = ahVar3.bz();
                    break;
                case 346:
                    aVar.fL = (int) ahVar3.aC;
                    break;
            }
            aVar.fO.b(bt);
            i += 2;
        }
    }
}
