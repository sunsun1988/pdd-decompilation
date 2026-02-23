package com.xunmeng.pinduoduo.lego.v8.parser;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.el.v8.core.Parser;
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
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ak {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static ac a(a aVar, Parser.Node node, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        List<Parser.Node> list;
        ac acVar = new ac(347);
        if (node == null) {
            return acVar;
        }
        if (node.s == null) {
            list = node.r;
        } else {
            ArrayList arrayList = new ArrayList(node.s.size() * 2);
            Parser.Node node2 = new Parser.Node(63L);
            Parser.Node node3 = new Parser.Node(198L);
            if (node.s.containsKey(node2)) {
                arrayList.add(node2);
                arrayList.add((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.L(node.s, node2));
            }
            if (node.s.containsKey(node3)) {
                arrayList.add(node3);
                arrayList.add((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.L(node.s, node3));
            }
            for (Map.Entry<Parser.Node, Parser.Node> entry : node.s.entrySet()) {
                if (entry.getKey().toInt() != 63 && entry.getKey().toInt() != 198) {
                    arrayList.add(entry.getKey());
                    arrayList.add(entry.getValue());
                }
            }
            list = arrayList;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i += 2) {
                int i2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).toInt();
                Parser.Node node4 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i + 1);
                switch (i2) {
                    case 0:
                        aVar.d = null;
                        Object a2 = com.xunmeng.el.v8.c.a.a(node4);
                        if (a2 instanceof JSONObject) {
                            aVar.d = (JSONObject) a2;
                            break;
                        } else if (a2 instanceof String) {
                            try {
                                aVar.d = new JSONObject((String) a2);
                                break;
                            } catch (Exception unused) {
                                break;
                            }
                        }
                        break;
                    case 1:
                        aVar.f = b.a(node4.toInt());
                        break;
                    case 2:
                        aVar.g = d.b(node4.n, cVar);
                        break;
                    case 3:
                        aVar.h = (float) node4.n;
                        break;
                    case 4:
                        aVar.i = d.b(node4.n, cVar);
                        break;
                    case 5:
                        aVar.j = (float) node4.n;
                        break;
                    case 6:
                        aVar.k = d.b(node4.n, cVar);
                        break;
                    case 7:
                        aVar.l = (float) node4.n;
                        break;
                    case 8:
                        aVar.m = d.b(node4.n, cVar);
                        break;
                    case 9:
                        aVar.n = (float) node4.n;
                        break;
                    case 10:
                        aVar.o = d.b(node4.n, cVar);
                        break;
                    case 11:
                        aVar.p = (float) node4.n;
                        break;
                    case 12:
                        aVar.q = d.b(node4.n, cVar);
                        break;
                    case 13:
                        aVar.r = (float) node4.n;
                        break;
                    case 14:
                        aVar.s = k.a(node4.toInt());
                        break;
                    case 15:
                        aVar.t = (float) node4.n;
                        break;
                    case 16:
                        aVar.u = (int) node4.o;
                        break;
                    case 17:
                        aVar.v = d.b(node4.n, cVar);
                        break;
                    case 18:
                        aVar.w = d.b(node4.n, cVar);
                        break;
                    case 19:
                        aVar.x = d.b(node4.n, cVar);
                        break;
                    case 20:
                        aVar.y = d.b(node4.n, cVar);
                        break;
                    case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                        aVar.z = d.b(node4.n, cVar);
                        break;
                    case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                        aVar.A = d.b(node4.n, cVar);
                        break;
                    case VideoShootType.VideoRecordMealByLego /* 23 */:
                        aVar.B = d.b(node4.n, cVar);
                        break;
                    case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                        aVar.C = d.b(node4.n, cVar);
                        break;
                    case 25:
                        aVar.D = s.a(node4.toInt());
                        break;
                    case 26:
                        aVar.E = d.b(node4.n, cVar);
                        break;
                    case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                        aVar.F = d.b(node4.n, cVar);
                        break;
                    case 28:
                        aVar.G = d.b(node4.n, cVar);
                        break;
                    case 29:
                        aVar.H = d.b(node4.n, cVar);
                        break;
                    case SocialConsts.IUgcType.MOOD /* 30 */:
                        aVar.I = ae.d(node4.q);
                        break;
                    case 31:
                        aVar.J = n.a(node4.toInt());
                        break;
                    case TDnsSourceType.kDSourceWhite /* 32 */:
                        aVar.K = o.a(node4.toInt());
                        break;
                    case 33:
                        aVar.L = m.a(node4.toInt());
                        break;
                    case 34:
                        aVar.M = q.a(node4.toInt());
                        break;
                    case 35:
                        aVar.N = node4;
                        break;
                    case Coupon.MALL_LIKE_COUPON /* 36 */:
                        aVar.O = node4;
                        break;
                    case LangUtils.HASH_OFFSET /* 37 */:
                        aVar.P = node4;
                        break;
                    case 38:
                        aVar.Q = node4.getString();
                        break;
                    case 39:
                        aVar.R = d.b(node4.n, cVar);
                        break;
                    case 40:
                        aVar.S = (int) node4.o;
                        break;
                    case 41:
                        aVar.T = node4.toInt();
                        break;
                    case 42:
                        aVar.U = node4.getString();
                        break;
                    case 43:
                        aVar.V = node4.getString();
                        break;
                    case 44:
                        aVar.W = e.a(node4.toInt());
                        break;
                    case 45:
                        aVar.X = node4.getString();
                        break;
                    case 46:
                        aVar.Y = node4;
                        break;
                    case 47:
                        aVar.Z = node4;
                        break;
                    case 48:
                        aVar.aa = r.a(node4.toInt());
                        break;
                    case 49:
                        aVar.ab = y.a(node4.toInt());
                        break;
                    case 50:
                        aVar.ac = p.a(node4.toInt());
                        break;
                    case 51:
                        aVar.ad = m.a(node4.toInt());
                        break;
                    case 52:
                        aVar.ae = w.a(node4.toInt());
                        break;
                    case 53:
                        aVar.af = node4.toInt();
                        break;
                    case 54:
                        aVar.ag = node4.toInt();
                        break;
                    case SocialConsts.IUgcType.TOPIC /* 55 */:
                        aVar.ah = (int) node4.o;
                        break;
                    case 56:
                        aVar.ai = d.a(node4.n, cVar);
                        break;
                    case 57:
                        aVar.aj = d.a(node4.n, cVar);
                        break;
                    case 58:
                        aVar.ak = d.a(node4.n, cVar);
                        break;
                    case 59:
                        aVar.al = d.a(node4.n, cVar);
                        break;
                    case 60:
                        aVar.am = d.a(node4.n, cVar);
                        break;
                    case 61:
                        aVar.an = node4;
                        break;
                    case 62:
                        aVar.ao = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 63:
                        aVar.ap = null;
                        break;
                    case TDnsSourceType.kDSourceGwOffline /* 64 */:
                        aVar.aq = ao.a(node4, cVar);
                        break;
                    case 65:
                        aVar.ar = node4.getString();
                        break;
                    case 66:
                        aVar.as = node4.getString();
                        break;
                    case 67:
                        aVar.at = (int) node4.o;
                        break;
                    case 68:
                        aVar.au = (int) node4.o;
                        break;
                    case 69:
                        aVar.av = (int) node4.n;
                        break;
                    case 70:
                        aVar.aw = node4.getString();
                        break;
                    case 71:
                        aVar.ax = (float) node4.n;
                        break;
                    case 72:
                        aVar.ay = (float) node4.n;
                        break;
                    case 73:
                        aVar.az = (float) node4.n;
                        break;
                    case 74:
                        aVar.aA = (float) node4.n;
                        break;
                    case 75:
                        aVar.aB = (float) node4.n;
                        break;
                    case 76:
                        aVar.aC = (float) node4.n;
                        break;
                    case SocialConsts.IUgcType.FRIEND_ASSIST_COUPON /* 77 */:
                        aVar.aD = (float) node4.n;
                        break;
                    case 78:
                        aVar.aE = (float) node4.n;
                        break;
                    case 79:
                        aVar.aF = (float) node4.n;
                        break;
                    case 80:
                        aVar.aG = (float) node4.n;
                        break;
                    case 81:
                        aVar.aH = (float) node4.n;
                        break;
                    case 82:
                        aVar.aI = (float) node4.n;
                        break;
                    case 83:
                        aVar.aJ = (float) node4.n;
                        break;
                    case SocialConsts.IUgcType.COLLECT_LIKES /* 84 */:
                        aVar.aK = aVar.aK;
                        if (aVar.aK == null) {
                            aVar.aK = ap.a(node4, cVar);
                            break;
                        } else {
                            aVar.aK.fZ(node4, cVar);
                            break;
                        }
                    case 85:
                        aVar.aL = (float) node4.n;
                        break;
                    case SocialConsts.IUgcType.INFLATED_COUPON /* 86 */:
                        aVar.aM = d.a(node4.n, cVar);
                        break;
                    case 87:
                        aVar.aN = d.b(node4.n, cVar);
                        break;
                    case 88:
                        aVar.aO = i.a(node4.toInt());
                        break;
                    case 89:
                        aVar.aP = l.a(node4.toInt());
                        break;
                    case 90:
                        aVar.aQ = h.a(node4.toInt());
                        break;
                    case 91:
                        aVar.aR = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 92:
                        aVar.aS = d.a(node4.n, cVar);
                        break;
                    case 93:
                        aVar.aT = node4;
                        break;
                    case 94:
                        aVar.aU = node4;
                        break;
                    case 95:
                        aVar.aV = node4;
                        break;
                    case 96:
                        aVar.aW = node4;
                        break;
                    case 97:
                        aVar.aX = c.a(node4.toInt());
                        break;
                    case 98:
                        aVar.aY = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case CompleteModel.TYPE_BUSINESS_DISMISS_MAX /* 99 */:
                        aVar.aZ = node4.toInt();
                        break;
                    case 100:
                        aVar.ba = (int) node4.n;
                        break;
                    case 101:
                        aVar.bb = node4.toInt();
                        break;
                    case 102:
                        aVar.bc = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 103:
                        aVar.bd = Double.valueOf(node4.n);
                        break;
                    case ErrorCode.EVENT_TRANSFER_ERROR /* 104 */:
                        aVar.be = String.valueOf(node4.n);
                        break;
                    case ConversationInfo.CONVERSATION_SUB_TYPE_MALL /* 105 */:
                        aVar.bf = node4.getString();
                        break;
                    case ConversationInfo.CONVERSATION_SUB_TYPE_BRAND /* 106 */:
                        aVar.bg = node4;
                        break;
                    case 107:
                        aVar.bh = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 108:
                        aVar.bi = d.a(node4.n, cVar);
                        break;
                    case 109:
                        aVar.bj = d.a(node4.n, cVar);
                        break;
                    case 110:
                        aVar.bk = d.a(node4.n, cVar);
                        break;
                    case 111:
                        aVar.bl = node4.toInt();
                        break;
                    case 112:
                        aVar.bm = (int) node4.n;
                        break;
                    case 113:
                        aVar.bn = node4.getString();
                        break;
                    case Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS /* 114 */:
                        aVar.bo = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 115:
                        aVar.bp = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 116:
                        aVar.bq = ad.a(node4.getString());
                        break;
                    case 117:
                        aVar.br = (float) node4.n;
                        break;
                    case 118:
                        aVar.bs = node4;
                        break;
                    case 119:
                        aVar.bt = node4.getString();
                        break;
                    case 120:
                        aVar.bu = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case ActivityBannerInfo.CHANNEL_DOUBLE_FLIP /* 121 */:
                        aVar.bv = node4;
                        break;
                    case 122:
                        aVar.bw = d.a(node4.n, cVar);
                        break;
                    case 123:
                        aVar.bx = node4.getString();
                        break;
                    case 124:
                        aVar.by = node4;
                        break;
                    case ErrorCode.EVENT_NETWORK_NO_CALLBACK /* 125 */:
                        aVar.bz = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case ErrorCode.EVENT_DATA_ENCODED /* 126 */:
                        aVar.bA = node4.toInt();
                        break;
                    case 127:
                        aVar.bB = node4.getString();
                        break;
                    case TDnsSourceType.kDSourceSession /* 128 */:
                        aVar.bC = node4.getString();
                        break;
                    case 129:
                        aVar.bD = node4.getString();
                        break;
                    case 130:
                        aVar.bE = node4.toInt();
                        break;
                    case 131:
                        aVar.bF = d.a(node4.n, cVar);
                        break;
                    case 132:
                        aVar.bG = d.a(node4.n, cVar);
                        break;
                    case 133:
                        aVar.bH = d.a(node4.n, cVar);
                        break;
                    case 134:
                        aVar.bI = d.a(node4.n, cVar);
                        break;
                    case 135:
                        aVar.bJ = node4;
                        break;
                    case 136:
                        aVar.bK = d.a(node4.n, cVar);
                        break;
                    case 137:
                        aVar.bL = d.a(node4.n, cVar);
                        break;
                    case 138:
                        aVar.bM = node4.toInt();
                        break;
                    case 139:
                        aVar.bN = d.a(node4.n, cVar);
                        break;
                    case 140:
                        aVar.bO = (int) node4.n;
                        break;
                    case 141:
                        aVar.bP = d.a(node4.n, cVar);
                        break;
                    case 142:
                        aVar.bQ = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 143:
                        aVar.bR = node4;
                        break;
                    case 144:
                        aVar.bS = ab.a(node4.toInt());
                        break;
                    case 145:
                        aVar.bT = node4.getString();
                        break;
                    case 146:
                        aVar.bU = (int) node4.o;
                        break;
                    case 147:
                        aVar.bV = d.a(node4.n, cVar);
                        break;
                    case 148:
                        aVar.bW = node4;
                        break;
                    case 149:
                        aVar.bX = (float) node4.n;
                        break;
                    case 150:
                        aVar.bY = node4.toInt();
                        break;
                    case 151:
                        aVar.bZ = node4;
                        break;
                    case 152:
                        aVar.ca = node4.toInt();
                        break;
                    case 153:
                        aVar.cb = node4.getString();
                        break;
                    case 154:
                        aVar.f16930cc = node4.getString();
                        break;
                    case 155:
                        aVar.cd = node4;
                        break;
                    case 156:
                        aVar.ce = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 157:
                        aVar.cf = node4.toInt();
                        break;
                    case 158:
                        aVar.cg = node4.toInt();
                        break;
                    case 159:
                        aVar.ch = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 160:
                        aVar.ci = d.a(node4.n, cVar);
                        break;
                    case 161:
                        aVar.cj = (int) node4.o;
                        break;
                    case 162:
                        aVar.ck = (int) node4.o;
                        break;
                    case 163:
                        aVar.cl = v.a(node4.toInt());
                        break;
                    case 164:
                        aVar.cm = d.a(node4.n, cVar);
                        break;
                    case 165:
                        aVar.cn = d.a(node4.n, cVar);
                        break;
                    case 166:
                        aVar.co = d.a(node4.n, cVar);
                        break;
                    case 167:
                        aVar.cp = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 168:
                        aVar.cq = ae.c(node4.q);
                        break;
                    case 169:
                        aVar.cr = node4;
                        break;
                    case 170:
                        aVar.cs = node4.toInt();
                        break;
                    case 171:
                        aVar.ct = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 172:
                        aVar.cu = (int) node4.o;
                        break;
                    case 173:
                        aVar.cv = (int) node4.o;
                        break;
                    case 174:
                        aVar.cw = (int) node4.o;
                        break;
                    case 175:
                        aVar.cx = g.a(node4.toInt());
                        break;
                    case 176:
                        aVar.cy = d.a(node4.n, cVar);
                        break;
                    case 177:
                        aVar.cz = d.a(node4.n, cVar);
                        break;
                    case 178:
                        aVar.cA = d.a(node4.n, cVar);
                        break;
                    case 179:
                        aVar.cB = d.a(node4.n, cVar);
                        break;
                    case 180:
                        aVar.cC = d.a(node4.n, cVar);
                        break;
                    case 181:
                        aVar.cD = d.a(node4.n, cVar);
                        break;
                    case 182:
                        aVar.cE = node4.getString();
                        break;
                    case 183:
                        aVar.cF = d.b(node4.n, cVar);
                        break;
                    case 184:
                        aVar.cG = d.b(node4.n, cVar);
                        break;
                    case 185:
                        aVar.cH = d.b(node4.n, cVar);
                        break;
                    case 186:
                        aVar.cI = (float) node4.n;
                        break;
                    case 187:
                        aVar.cJ = (float) node4.n;
                        break;
                    case 188:
                        aVar.cK = (float) node4.n;
                        break;
                    case 189:
                        aVar.cL = (float) node4.n;
                        break;
                    case 190:
                        aVar.cM = (float) node4.n;
                        break;
                    case 191:
                        aVar.cN = node4.toInt();
                        break;
                    case 192:
                        aVar.cO = node4.toInt();
                        break;
                    case 193:
                        aVar.cP = node4.toInt();
                        break;
                    case 194:
                        aVar.cQ = j.a(node4.toInt());
                        break;
                    case 195:
                        aVar.cR = node4.toInt();
                        break;
                    case 196:
                        aVar.cS = aVar.cS;
                        if (node4.t == 5) {
                            aVar.cS = ae.e(node4);
                            break;
                        } else {
                            aVar.cS = Integer.valueOf(node4.toInt());
                            break;
                        }
                    case 197:
                        aVar.cT = node4;
                        break;
                    case 198:
                        aVar.cU = null;
                        break;
                    case 199:
                        aVar.cV = aq.a(node4.toInt());
                        break;
                    case CommandConfig.VIDEO_DUMP /* 200 */:
                        aVar.cW = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 201:
                        aVar.cX = (float) node4.n;
                        break;
                    case 202:
                        aVar.cY = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 203:
                        aVar.cZ = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 204:
                        aVar.da = node4.toInt();
                        break;
                    case 205:
                        aVar.db = node4.toInt();
                        break;
                    case 206:
                        aVar.dc = node4.getString();
                        break;
                    case 207:
                        aVar.dd = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 208:
                        aVar.de = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 209:
                        aVar.df = node4.toInt();
                        break;
                    case 210:
                        aVar.dg = (int) node4.o;
                        break;
                    case 211:
                        aVar.dh = node4.toInt();
                        break;
                    case 212:
                        aVar.di = node4;
                        break;
                    case 213:
                        aVar.dj = node4.toInt();
                        break;
                    case 214:
                        aVar.dk = node4.getString();
                        break;
                    case 215:
                        aVar.dl = f.a(node4, cVar);
                        break;
                    case 216:
                        aVar.dm = d.a(node4.n, cVar);
                        break;
                    case 217:
                        aVar.dn = d.a(node4.n, cVar);
                        break;
                    case 218:
                        aVar.f8do = d.a(node4.n, cVar);
                        break;
                    case 219:
                        aVar.dp = (int) node4.o;
                        break;
                    case 220:
                        aVar.dq = (float) node4.n;
                        break;
                    case 221:
                        aVar.dr = ae.b(node4.q);
                        break;
                    case 222:
                        aVar.ds = ae.a(node4.q);
                        break;
                    case 223:
                        aVar.dt = node4.toInt();
                        break;
                    case 224:
                        aVar.du = node4.getString();
                        break;
                    case 225:
                        aVar.dv = (float) node4.n;
                        break;
                    case 226:
                        aVar.dw = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 227:
                        aVar.dx = node4.toInt();
                        break;
                    case 228:
                        aVar.dy = node4;
                        break;
                    case 229:
                        aVar.dz = node4;
                        break;
                    case 230:
                        aVar.dA = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 231:
                        aVar.dB = node4.toInt();
                        break;
                    case 232:
                        aVar.dC = d.a(node4.n, cVar);
                        break;
                    case 233:
                        aVar.dD = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 234:
                        aVar.dE = node4.getString();
                        break;
                    case 235:
                        aVar.dF = (int) node4.o;
                        break;
                    case 236:
                        aVar.dG = node4;
                        break;
                    case 237:
                        aVar.dH = node4;
                        break;
                    case 238:
                        aVar.dI = node4;
                        break;
                    case 239:
                        aVar.dJ = d.b(node4.n, cVar);
                        break;
                    case 240:
                        aVar.dK = node4.toInt();
                        break;
                    case 241:
                        aVar.dL = node4.toInt();
                        break;
                    case 242:
                        aVar.dM = node4.toInt();
                        break;
                    case 243:
                        aVar.dN = aq.a(node4.toInt());
                        break;
                    case 244:
                        aVar.dO = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 245:
                        aVar.dP = node4;
                        break;
                    case 246:
                        aVar.dQ = node4;
                        break;
                    case 247:
                        aVar.dR = node4;
                        break;
                    case 248:
                        aVar.dS = node4;
                        break;
                    case 249:
                        aVar.dT = node4.getString();
                        break;
                    case 250:
                        aVar.dU = (int) node4.o;
                        break;
                    case 251:
                        aVar.dV = d.b(node4.n, cVar);
                        break;
                    case 252:
                        aVar.dW = d.b(node4.n, cVar);
                        break;
                    case 253:
                        aVar.dX = d.b(node4.n, cVar);
                        break;
                    case 254:
                        aVar.dY = node4;
                        break;
                    case 255:
                        aVar.dZ = t.a(node4.toInt());
                        break;
                    case TDnsSourceType.kDSourceProxy /* 256 */:
                        aVar.ea = d.b(node4.n, cVar);
                        break;
                    case 257:
                        aVar.eb = d.b(node4.n, cVar);
                        break;
                    case 258:
                        aVar.ec = (float) node4.n;
                        break;
                    case 259:
                        aVar.ed = (float) node4.n;
                        break;
                    case 260:
                        aVar.ee = node4.getString();
                        break;
                    case 261:
                        aVar.ef = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 262:
                        aVar.eg = node4;
                        break;
                    case 263:
                        aVar.eh = node4;
                        break;
                    case 264:
                        aVar.ei = node4;
                        break;
                    case 265:
                        aVar.ej = node4;
                        break;
                    case 266:
                        aVar.ek = (float) node4.n;
                        break;
                    case 267:
                        aVar.el = node4.toInt();
                        break;
                    case 268:
                        aVar.em = node4;
                        break;
                    case 269:
                        aVar.en = node4.toInt();
                        break;
                    case 270:
                        aVar.eo = node4;
                        break;
                    case 271:
                        aVar.ep = node4.getString();
                        break;
                    case 272:
                        aVar.eq = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 273:
                        aVar.er = node4;
                        break;
                    case 274:
                        aVar.es = node4;
                        break;
                    case 275:
                        aVar.et = node4.toInt();
                        break;
                    case 276:
                        aVar.eu = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 277:
                        aVar.ev = node4;
                        break;
                    case 278:
                        aVar.ew = d.b(node4.n, cVar);
                        break;
                    case 280:
                        aVar.ex = node4.toInt();
                        break;
                    case 281:
                        aVar.ey = (float) node4.n;
                        break;
                    case 282:
                        aVar.ez = (float) node4.n;
                        break;
                    case 283:
                        aVar.eA = node4.toInt();
                        break;
                    case 284:
                        aVar.eB = (float) node4.n;
                        break;
                    case 285:
                        aVar.eC = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 286:
                        aVar.eD = node4.toInt();
                        break;
                    case 287:
                        aVar.eE = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 288:
                        aVar.eF = node4;
                        break;
                    case 289:
                        aVar.eG = node4.toInt();
                        break;
                    case 290:
                        aVar.eH = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 291:
                        aVar.eI = node4.getString();
                        break;
                    case 292:
                        aVar.eJ = node4;
                        break;
                    case 293:
                        aVar.eK = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 294:
                        aVar.eL = node4.toInt();
                        break;
                    case 295:
                        aVar.eM = node4;
                        break;
                    case 296:
                        aVar.eN = (JSONObject) com.xunmeng.el.v8.c.a.b(node4, true);
                        break;
                    case 297:
                        aVar.eO = ae.a(node4.q);
                        break;
                    case 298:
                        aVar.eP = node4;
                        break;
                    case 299:
                        aVar.eQ = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 300:
                        aVar.eR = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 301:
                        aVar.eS = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 302:
                        aVar.eT = x.a(node4, cVar);
                        break;
                    case 303:
                        aVar.eU = (int) node4.o;
                        break;
                    case 304:
                        aVar.eV = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 305:
                        aVar.eW = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 306:
                        aVar.eX = node4.toInt();
                        break;
                    case 307:
                        aVar.eY = node4.toInt();
                        break;
                    case 308:
                        aVar.eZ = node4.getString();
                        break;
                    case 309:
                        aVar.fa = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 310:
                        aVar.fb = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 311:
                        aVar.fc = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 312:
                        aVar.fd = node4;
                        break;
                    case 313:
                        aVar.fe = node4.toInt();
                        break;
                    case 314:
                        aVar.ff = d.b(node4.n, cVar);
                        break;
                    case 315:
                        aVar.fg = node4;
                        break;
                    case 316:
                        aVar.fh = node4.toInt();
                        break;
                    case 317:
                        aVar.fi = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 318:
                        aVar.fj = (JSONArray) com.xunmeng.el.v8.c.a.b(node4, true);
                        break;
                    case 319:
                        aVar.fk = node4;
                        break;
                    case 320:
                        aVar.fl = d.b(node4.n, cVar);
                        break;
                    case 321:
                        aVar.fm = (float) node4.n;
                        break;
                    case 322:
                        aVar.fn = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 323:
                        aVar.fo = node4.toInt();
                        break;
                    case 324:
                        aVar.fp = node4.getString();
                        break;
                    case 325:
                        aVar.fq = node4;
                        break;
                    case 326:
                        aVar.fr = node4.toInt();
                        break;
                    case 327:
                        aVar.fs = node4;
                        break;
                    case 328:
                        aVar.ft = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 329:
                        aVar.fu = node4;
                        break;
                    case 330:
                        aVar.fv = node4.toInt();
                        break;
                    case 331:
                        aVar.fw = d.b(node4.n, cVar);
                        break;
                    case 332:
                        aVar.fx = d.b(node4.n, cVar);
                        break;
                    case 333:
                        aVar.fy = node4;
                        break;
                    case 334:
                        aVar.fz = node4.getString();
                        break;
                    case 335:
                        aVar.fA = com.xunmeng.pinduoduo.aop_defensor.p.g(u.a(node4));
                        break;
                    case 336:
                        aVar.fB = node4;
                        break;
                    case 337:
                        aVar.fC = d.b(node4.n, cVar);
                        break;
                    case 338:
                        aVar.fD = d.b(node4.n, cVar);
                        break;
                    case 339:
                        aVar.fE = node4;
                        break;
                    case 340:
                        aVar.fF = node4.toInt();
                        break;
                    case 341:
                        aVar.fG = node4.toInt();
                        break;
                    case 342:
                        aVar.fH = node4.toInt();
                        break;
                    case 343:
                        aVar.fI = node4.toInt();
                        break;
                    case 344:
                        aVar.fJ = (JSONObject) com.xunmeng.el.v8.c.a.a(node4);
                        break;
                    case 345:
                        aVar.fK = node4;
                        break;
                    case 346:
                        aVar.fL = (int) node4.o;
                        break;
                }
                aVar.fO.b(i2);
                acVar.b(i2);
                if (aVar.c != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(aVar.c, Integer.valueOf(i2), node4);
                }
            }
        }
        return acVar;
    }
}
