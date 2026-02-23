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
import xmg.mobilebase.lego.c_m2.VMArray;
import xmg.mobilebase.lego.c_m2.VMState;
import xmg.mobilebase.lego.c_m2.VMTValue;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ag {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(VMState vMState, a aVar, VMArray vMArray, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int b;
        int i;
        a d;
        if (vMArray == null || (b = vMArray.b()) == 0) {
            return;
        }
        if (vMArray.d(0) == 63) {
            VMArray h = vMArray.h(1);
            if (h != null) {
                int b2 = h.b();
                int i2 = 0;
                while (i2 < b2) {
                    VMArray h2 = h.h(i2);
                    if (h2 != null) {
                        i2++;
                        aVar.fU(vMState, h2, cVar);
                        h2.j(vMState);
                    } else {
                        int i3 = i2 + 1;
                        if (i3 < b2) {
                            int d2 = h.d(i2);
                            int d3 = h.d(i3);
                            am bd = cVar.bd(d2);
                            if (bd != null && (d = bd.d(d3)) != null) {
                                aVar.fY(d);
                            }
                        }
                        i2 += 2;
                    }
                }
                h.j(vMState);
            }
            i = 2;
        } else {
            i = 0;
        }
        if (b > i && vMArray.d(i) == 198) {
            VMArray h3 = vMArray.h(i + 1);
            if (h3 != null) {
                aVar.fU(vMState, h3, cVar);
                h3.j(vMState);
            }
            i += 2;
        }
        while (true) {
            int i4 = i + 1;
            if (i4 >= b) {
                return;
            }
            int d4 = vMArray.d(i);
            VMTValue vMTValue = null;
            switch (d4) {
                case 0:
                    aVar.d = null;
                    vMTValue = vMArray.i(vMState, i4);
                    Object c = xmg.mobilebase.lego.c_m2.a.c(vMState, vMTValue);
                    if (c instanceof JSONObject) {
                        aVar.d = (JSONObject) c;
                        break;
                    } else if (c instanceof String) {
                        try {
                            aVar.d = new JSONObject((String) c);
                            break;
                        } catch (Exception unused) {
                            break;
                        }
                    }
                    break;
                case 1:
                    aVar.f = b.a(vMArray.d(i4));
                    break;
                case 2:
                    aVar.g = d.b(vMArray.f(i4), cVar);
                    break;
                case 3:
                    aVar.h = (float) vMArray.f(i4);
                    break;
                case 4:
                    aVar.i = d.b(vMArray.f(i4), cVar);
                    break;
                case 5:
                    aVar.j = (float) vMArray.f(i4);
                    break;
                case 6:
                    aVar.k = d.b(vMArray.f(i4), cVar);
                    break;
                case 7:
                    aVar.l = (float) vMArray.f(i4);
                    break;
                case 8:
                    aVar.m = d.b(vMArray.f(i4), cVar);
                    break;
                case 9:
                    aVar.n = (float) vMArray.f(i4);
                    break;
                case 10:
                    aVar.o = d.b(vMArray.f(i4), cVar);
                    break;
                case 11:
                    aVar.p = (float) vMArray.f(i4);
                    break;
                case 12:
                    aVar.q = d.b(vMArray.f(i4), cVar);
                    break;
                case 13:
                    aVar.r = (float) vMArray.f(i4);
                    break;
                case 14:
                    aVar.s = k.a(vMArray.d(i4));
                    break;
                case 15:
                    aVar.t = (float) vMArray.f(i4);
                    break;
                case 16:
                    aVar.u = (int) vMArray.c(i4);
                    break;
                case 17:
                    aVar.v = d.b(vMArray.f(i4), cVar);
                    break;
                case 18:
                    aVar.w = d.b(vMArray.f(i4), cVar);
                    break;
                case 19:
                    aVar.x = d.b(vMArray.f(i4), cVar);
                    break;
                case 20:
                    aVar.y = d.b(vMArray.f(i4), cVar);
                    break;
                case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                    aVar.z = d.b(vMArray.f(i4), cVar);
                    break;
                case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                    aVar.A = d.b(vMArray.f(i4), cVar);
                    break;
                case VideoShootType.VideoRecordMealByLego /* 23 */:
                    aVar.B = d.b(vMArray.f(i4), cVar);
                    break;
                case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                    aVar.C = d.b(vMArray.f(i4), cVar);
                    break;
                case 25:
                    aVar.D = s.a(vMArray.d(i4));
                    break;
                case 26:
                    aVar.E = d.b(vMArray.f(i4), cVar);
                    break;
                case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                    aVar.F = d.b(vMArray.f(i4), cVar);
                    break;
                case 28:
                    aVar.G = d.b(vMArray.f(i4), cVar);
                    break;
                case 29:
                    aVar.H = d.b(vMArray.f(i4), cVar);
                    break;
                case SocialConsts.IUgcType.MOOD /* 30 */:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.I = ae.n(vMState, vMTValue);
                    break;
                case 31:
                    aVar.J = n.a(vMArray.d(i4));
                    break;
                case TDnsSourceType.kDSourceWhite /* 32 */:
                    aVar.K = o.a(vMArray.d(i4));
                    break;
                case 33:
                    aVar.L = m.a(vMArray.d(i4));
                    break;
                case 34:
                    aVar.M = q.a(vMArray.d(i4));
                    break;
                case 35:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.N = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case Coupon.MALL_LIKE_COUPON /* 36 */:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.O = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case LangUtils.HASH_OFFSET /* 37 */:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.P = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 38:
                    aVar.Q = vMArray.g(i4);
                    break;
                case 39:
                    aVar.R = d.b(vMArray.f(i4), cVar);
                    break;
                case 40:
                    aVar.S = (int) vMArray.c(i4);
                    break;
                case 41:
                    aVar.T = vMArray.d(i4);
                    break;
                case 42:
                    aVar.U = vMArray.g(i4);
                    break;
                case 43:
                    aVar.V = vMArray.g(i4);
                    break;
                case 44:
                    aVar.W = e.a(vMArray.d(i4));
                    break;
                case 45:
                    aVar.X = vMArray.g(i4);
                    break;
                case 46:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.Y = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 48:
                    aVar.aa = r.a(vMArray.d(i4));
                    break;
                case 49:
                    aVar.ab = y.a(vMArray.d(i4));
                    break;
                case 50:
                    aVar.ac = p.a(vMArray.d(i4));
                    break;
                case 51:
                    aVar.ad = m.a(vMArray.d(i4));
                    break;
                case 52:
                    aVar.ae = w.a(vMArray.d(i4));
                    break;
                case 53:
                    aVar.af = vMArray.d(i4);
                    break;
                case 54:
                    aVar.ag = vMArray.d(i4);
                    break;
                case SocialConsts.IUgcType.TOPIC /* 55 */:
                    aVar.ah = (int) vMArray.c(i4);
                    break;
                case 56:
                    aVar.ai = d.a(vMArray.f(i4), cVar);
                    break;
                case 57:
                    aVar.aj = d.a(vMArray.f(i4), cVar);
                    break;
                case 58:
                    aVar.ak = d.a(vMArray.f(i4), cVar);
                    break;
                case 59:
                    aVar.al = d.a(vMArray.f(i4), cVar);
                    break;
                case 60:
                    aVar.am = d.a(vMArray.f(i4), cVar);
                    break;
                case 61:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.an = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 62:
                    aVar.ao = vMArray.e(i4);
                    break;
                case 63:
                    aVar.ap = null;
                    vMTValue = vMArray.i(vMState, i4);
                    VMTValue[] Y = vMTValue.Y(vMState);
                    if (Y != null) {
                        for (VMTValue vMTValue2 : Y) {
                            aVar.fT(vMState, vMTValue2, cVar);
                        }
                        break;
                    }
                    break;
                case TDnsSourceType.kDSourceGwOffline /* 64 */:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.aq = ao.c(vMState, vMTValue, aVar.fM);
                    break;
                case 65:
                    aVar.ar = vMArray.g(i4);
                    break;
                case 66:
                    aVar.as = vMArray.g(i4);
                    break;
                case 67:
                    aVar.at = (int) vMArray.c(i4);
                    break;
                case 68:
                    aVar.au = (int) vMArray.c(i4);
                    break;
                case 69:
                    aVar.av = (int) vMArray.f(i4);
                    break;
                case 70:
                    aVar.aw = vMArray.g(i4);
                    break;
                case 71:
                    aVar.ax = (float) vMArray.f(i4);
                    break;
                case 72:
                    aVar.ay = (float) vMArray.f(i4);
                    break;
                case 73:
                    aVar.az = (float) vMArray.f(i4);
                    break;
                case 74:
                    aVar.aA = (float) vMArray.f(i4);
                    break;
                case 75:
                    aVar.aB = (float) vMArray.f(i4);
                    break;
                case 76:
                    aVar.aC = (float) vMArray.f(i4);
                    break;
                case SocialConsts.IUgcType.FRIEND_ASSIST_COUPON /* 77 */:
                    aVar.aD = (float) vMArray.f(i4);
                    break;
                case 78:
                    aVar.aE = (float) vMArray.f(i4);
                    break;
                case 79:
                    aVar.aF = (float) vMArray.f(i4);
                    break;
                case 80:
                    aVar.aG = (float) vMArray.f(i4);
                    break;
                case 81:
                    aVar.aH = (float) vMArray.f(i4);
                    break;
                case 82:
                    aVar.aI = (float) vMArray.f(i4);
                    break;
                case 83:
                    aVar.aJ = (float) vMArray.f(i4);
                    break;
                case SocialConsts.IUgcType.COLLECT_LIKES /* 84 */:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.aK = ap.c(vMState, vMTValue, aVar.fM);
                    break;
                case 85:
                    aVar.aL = (float) vMArray.f(i4);
                    break;
                case SocialConsts.IUgcType.INFLATED_COUPON /* 86 */:
                    aVar.aM = d.a(vMArray.f(i4), cVar);
                    break;
                case 87:
                    aVar.aN = d.b(vMArray.f(i4), cVar);
                    break;
                case 88:
                    aVar.aO = i.a(vMArray.d(i4));
                    break;
                case 89:
                    aVar.aP = l.a(vMArray.d(i4));
                    break;
                case 90:
                    aVar.aQ = h.a(vMArray.d(i4));
                    break;
                case 91:
                    aVar.aR = vMArray.e(i4);
                    break;
                case 92:
                    aVar.aS = d.a(vMArray.f(i4), cVar);
                    break;
                case 93:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.aT = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 94:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.aU = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 95:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.aV = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 96:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.aW = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 97:
                    aVar.aX = c.a(vMArray.d(i4));
                    break;
                case 98:
                    aVar.aY = vMArray.e(i4);
                    break;
                case CompleteModel.TYPE_BUSINESS_DISMISS_MAX /* 99 */:
                    aVar.aZ = vMArray.d(i4);
                    break;
                case 100:
                    aVar.ba = (int) vMArray.f(i4);
                    break;
                case 101:
                    aVar.bb = vMArray.d(i4);
                    break;
                case 102:
                    aVar.bc = vMArray.e(i4);
                    break;
                case 103:
                    aVar.bd = Double.valueOf(vMArray.f(i4));
                    break;
                case ErrorCode.EVENT_TRANSFER_ERROR /* 104 */:
                    aVar.be = String.valueOf(vMArray.f(i4));
                    break;
                case ConversationInfo.CONVERSATION_SUB_TYPE_MALL /* 105 */:
                    aVar.bf = vMArray.g(i4);
                    break;
                case ConversationInfo.CONVERSATION_SUB_TYPE_BRAND /* 106 */:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.bg = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 107:
                    aVar.bh = vMArray.e(i4);
                    break;
                case 108:
                    aVar.bi = d.a(vMArray.f(i4), cVar);
                    break;
                case 109:
                    aVar.bj = d.a(vMArray.f(i4), cVar);
                    break;
                case 110:
                    aVar.bk = d.a(vMArray.f(i4), cVar);
                    break;
                case 111:
                    aVar.bl = vMArray.d(i4);
                    break;
                case 112:
                    aVar.bm = (int) vMArray.f(i4);
                    break;
                case 113:
                    aVar.bn = vMArray.g(i4);
                    break;
                case Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS /* 114 */:
                    aVar.bo = vMArray.e(i4);
                    break;
                case 115:
                    aVar.bp = vMArray.e(i4);
                    break;
                case 116:
                    aVar.bq = ad.a(vMArray.g(i4));
                    break;
                case 117:
                    aVar.br = (float) vMArray.f(i4);
                    break;
                case 118:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.bs = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 119:
                    aVar.bt = vMArray.g(i4);
                    break;
                case 120:
                    aVar.bu = vMArray.e(i4);
                    break;
                case ActivityBannerInfo.CHANNEL_DOUBLE_FLIP /* 121 */:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.bv = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 122:
                    aVar.bw = d.a(vMArray.f(i4), cVar);
                    break;
                case 123:
                    aVar.bx = vMArray.g(i4);
                    break;
                case 124:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.by = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case ErrorCode.EVENT_NETWORK_NO_CALLBACK /* 125 */:
                    aVar.bz = vMArray.e(i4);
                    break;
                case ErrorCode.EVENT_DATA_ENCODED /* 126 */:
                    aVar.bA = vMArray.d(i4);
                    break;
                case 127:
                    aVar.bB = vMArray.g(i4);
                    break;
                case TDnsSourceType.kDSourceSession /* 128 */:
                    aVar.bC = vMArray.g(i4);
                    break;
                case 129:
                    aVar.bD = vMArray.g(i4);
                    break;
                case 130:
                    aVar.bE = vMArray.d(i4);
                    break;
                case 131:
                    aVar.bF = d.a(vMArray.f(i4), cVar);
                    break;
                case 132:
                    aVar.bG = d.a(vMArray.f(i4), cVar);
                    break;
                case 133:
                    aVar.bH = d.a(vMArray.f(i4), cVar);
                    break;
                case 134:
                    aVar.bI = d.a(vMArray.f(i4), cVar);
                    break;
                case 135:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.bJ = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 136:
                    aVar.bK = d.a(vMArray.f(i4), cVar);
                    break;
                case 137:
                    aVar.bL = d.a(vMArray.f(i4), cVar);
                    break;
                case 138:
                    aVar.bM = vMArray.d(i4);
                    break;
                case 139:
                    aVar.bN = d.a(vMArray.f(i4), cVar);
                    break;
                case 140:
                    aVar.bO = (int) vMArray.f(i4);
                    break;
                case 141:
                    aVar.bP = d.a(vMArray.f(i4), cVar);
                    break;
                case 142:
                    aVar.bQ = vMArray.e(i4);
                    break;
                case 143:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.bR = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 144:
                    aVar.bS = ab.a(vMArray.d(i4));
                    break;
                case 145:
                    aVar.bT = vMArray.g(i4);
                    break;
                case 146:
                    aVar.bU = (int) vMArray.c(i4);
                    break;
                case 147:
                    aVar.bV = d.a(vMArray.f(i4), cVar);
                    break;
                case 148:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.bW = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 149:
                    aVar.bX = (float) vMArray.f(i4);
                    break;
                case 150:
                    aVar.bY = vMArray.d(i4);
                    break;
                case 151:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.bZ = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 152:
                    aVar.ca = vMArray.d(i4);
                    break;
                case 153:
                    aVar.cb = vMArray.g(i4);
                    break;
                case 154:
                    aVar.f16930cc = vMArray.g(i4);
                    break;
                case 155:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.cd = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 156:
                    aVar.ce = vMArray.e(i4);
                    break;
                case 157:
                    aVar.cf = vMArray.d(i4);
                    break;
                case 158:
                    aVar.cg = vMArray.d(i4);
                    break;
                case 159:
                    aVar.ch = vMArray.e(i4);
                    break;
                case 160:
                    aVar.ci = d.a(vMArray.f(i4), cVar);
                    break;
                case 161:
                    aVar.cj = (int) vMArray.c(i4);
                    break;
                case 162:
                    aVar.ck = (int) vMArray.c(i4);
                    break;
                case 163:
                    aVar.cl = v.a(vMArray.d(i4));
                    break;
                case 164:
                    aVar.cm = d.a(vMArray.f(i4), cVar);
                    break;
                case 165:
                    aVar.cn = d.a(vMArray.f(i4), cVar);
                    break;
                case 166:
                    aVar.co = d.a(vMArray.f(i4), cVar);
                    break;
                case 167:
                    aVar.cp = vMArray.e(i4);
                    break;
                case 168:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.cq = ae.k(vMState, vMTValue);
                    break;
                case 169:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.cr = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 170:
                    aVar.cs = vMArray.d(i4);
                    break;
                case 171:
                    aVar.ct = vMArray.e(i4);
                    break;
                case 172:
                    aVar.cu = (int) vMArray.c(i4);
                    break;
                case 173:
                    aVar.cv = (int) vMArray.c(i4);
                    break;
                case 174:
                    aVar.cw = (int) vMArray.c(i4);
                    break;
                case 175:
                    aVar.cx = g.a(vMArray.d(i4));
                    break;
                case 176:
                    aVar.cy = d.a(vMArray.f(i4), cVar);
                    break;
                case 177:
                    aVar.cz = d.a(vMArray.f(i4), cVar);
                    break;
                case 178:
                    aVar.cA = d.a(vMArray.f(i4), cVar);
                    break;
                case 179:
                    aVar.cB = d.a(vMArray.f(i4), cVar);
                    break;
                case 180:
                    aVar.cC = d.a(vMArray.f(i4), cVar);
                    break;
                case 181:
                    aVar.cD = d.a(vMArray.f(i4), cVar);
                    break;
                case 182:
                    aVar.cE = vMArray.g(i4);
                    break;
                case 183:
                    aVar.cF = d.b(vMArray.f(i4), cVar);
                    break;
                case 184:
                    aVar.cG = d.b(vMArray.f(i4), cVar);
                    break;
                case 185:
                    aVar.cH = d.b(vMArray.f(i4), cVar);
                    break;
                case 186:
                    aVar.cI = (float) vMArray.f(i4);
                    break;
                case 187:
                    aVar.cJ = (float) vMArray.f(i4);
                    break;
                case 188:
                    aVar.cK = (float) vMArray.f(i4);
                    break;
                case 189:
                    aVar.cL = (float) vMArray.f(i4);
                    break;
                case 190:
                    aVar.cM = (float) vMArray.f(i4);
                    break;
                case 191:
                    aVar.cN = vMArray.d(i4);
                    break;
                case 192:
                    aVar.cO = vMArray.d(i4);
                    break;
                case 193:
                    aVar.cP = vMArray.d(i4);
                    break;
                case 194:
                    aVar.cQ = j.a(vMArray.d(i4));
                    break;
                case 195:
                    aVar.cR = vMArray.d(i4);
                    break;
                case 196:
                    aVar.cS = aVar.cS;
                    vMTValue = vMArray.i(vMState, i4);
                    if (vMTValue.I() == -1 && vMTValue.J() == 2) {
                        aVar.cS = ae.q(vMState, vMTValue);
                        break;
                    } else {
                        aVar.cS = Integer.valueOf(vMArray.d(i4));
                        break;
                    }
                    break;
                case 197:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.cT = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 198:
                    aVar.cU = null;
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fT(vMState, vMTValue, cVar);
                    break;
                case 199:
                    aVar.cV = aq.a(vMArray.d(i4));
                    break;
                case CommandConfig.VIDEO_DUMP /* 200 */:
                    aVar.cW = vMArray.e(i4);
                    break;
                case 201:
                    aVar.cX = (float) vMArray.f(i4);
                    break;
                case 202:
                    aVar.cY = vMArray.e(i4);
                    break;
                case 203:
                    aVar.cZ = vMArray.e(i4);
                    break;
                case 204:
                    aVar.da = vMArray.d(i4);
                    break;
                case 205:
                    aVar.db = vMArray.d(i4);
                    break;
                case 206:
                    aVar.dc = vMArray.g(i4);
                    break;
                case 207:
                    aVar.dd = vMArray.e(i4);
                    break;
                case 208:
                    aVar.de = vMArray.e(i4);
                    break;
                case 209:
                    aVar.df = vMArray.d(i4);
                    break;
                case 210:
                    aVar.dg = (int) vMArray.c(i4);
                    break;
                case 211:
                    aVar.dh = vMArray.d(i4);
                    break;
                case 212:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.di = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 213:
                    aVar.dj = vMArray.d(i4);
                    break;
                case 214:
                    aVar.dk = vMArray.g(i4);
                    break;
                case 215:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.dl = f.c(vMState, vMTValue, aVar.fM);
                    break;
                case 216:
                    aVar.dm = d.a(vMArray.f(i4), cVar);
                    break;
                case 217:
                    aVar.dn = d.a(vMArray.f(i4), cVar);
                    break;
                case 218:
                    aVar.f8do = d.a(vMArray.f(i4), cVar);
                    break;
                case 219:
                    aVar.dp = (int) vMArray.c(i4);
                    break;
                case 220:
                    aVar.dq = (float) vMArray.f(i4);
                    break;
                case 221:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.dr = ae.i(vMState, vMTValue);
                    break;
                case 222:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.ds = ae.g(vMState, vMTValue);
                    break;
                case 223:
                    aVar.dt = vMArray.d(i4);
                    break;
                case 224:
                    aVar.du = vMArray.g(i4);
                    break;
                case 225:
                    aVar.dv = (float) vMArray.f(i4);
                    break;
                case 226:
                    aVar.dw = vMArray.e(i4);
                    break;
                case 227:
                    aVar.dx = vMArray.d(i4);
                    break;
                case 228:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.dy = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 229:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.dz = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 230:
                    aVar.dA = vMArray.e(i4);
                    break;
                case 231:
                    aVar.dB = vMArray.d(i4);
                    break;
                case 232:
                    aVar.dC = d.a(vMArray.f(i4), cVar);
                    break;
                case 233:
                    aVar.dD = vMArray.e(i4);
                    break;
                case 234:
                    aVar.dE = vMArray.g(i4);
                    break;
                case 235:
                    aVar.dF = (int) vMArray.c(i4);
                    break;
                case 236:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.dG = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 237:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.dH = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 238:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.dI = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 239:
                    aVar.dJ = d.b(vMArray.f(i4), cVar);
                    break;
                case 240:
                    aVar.dK = vMArray.d(i4);
                    break;
                case 241:
                    aVar.dL = vMArray.d(i4);
                    break;
                case 242:
                    aVar.dM = vMArray.d(i4);
                    break;
                case 243:
                    aVar.dN = aq.a(vMArray.d(i4));
                    break;
                case 244:
                    aVar.dO = vMArray.e(i4);
                    break;
                case 245:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.dP = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 246:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.dQ = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 247:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.dR = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 248:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.dS = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 249:
                    aVar.dT = vMArray.g(i4);
                    break;
                case 250:
                    aVar.dU = (int) vMArray.c(i4);
                    break;
                case 251:
                    aVar.dV = d.b(vMArray.f(i4), cVar);
                    break;
                case 252:
                    aVar.dW = d.b(vMArray.f(i4), cVar);
                    break;
                case 253:
                    aVar.dX = d.b(vMArray.f(i4), cVar);
                    break;
                case 254:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.dY = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 255:
                    aVar.dZ = t.a(vMArray.d(i4));
                    break;
                case TDnsSourceType.kDSourceProxy /* 256 */:
                    aVar.ea = d.b(vMArray.f(i4), cVar);
                    break;
                case 257:
                    aVar.eb = d.b(vMArray.f(i4), cVar);
                    break;
                case 258:
                    aVar.ec = (float) vMArray.f(i4);
                    break;
                case 259:
                    aVar.ed = (float) vMArray.f(i4);
                    break;
                case 260:
                    aVar.ee = vMArray.g(i4);
                    break;
                case 261:
                    aVar.ef = vMArray.e(i4);
                    break;
                case 262:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.eg = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 263:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.eh = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 264:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.ei = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 265:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.ej = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 266:
                    aVar.ek = (float) vMArray.f(i4);
                    break;
                case 267:
                    aVar.el = vMArray.d(i4);
                    break;
                case 268:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.em = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 269:
                    aVar.en = vMArray.d(i4);
                    break;
                case 270:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.eo = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 271:
                    aVar.ep = vMArray.g(i4);
                    break;
                case 272:
                    aVar.eq = vMArray.e(i4);
                    break;
                case 273:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.er = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 274:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.es = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 275:
                    aVar.et = vMArray.d(i4);
                    break;
                case 276:
                    aVar.eu = vMArray.e(i4);
                    break;
                case 277:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.ev = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 278:
                    aVar.ew = d.b(vMArray.f(i4), cVar);
                    break;
                case 280:
                    aVar.ex = vMArray.d(i4);
                    break;
                case 281:
                    aVar.ey = (float) vMArray.f(i4);
                    break;
                case 282:
                    aVar.ez = (float) vMArray.f(i4);
                    break;
                case 283:
                    aVar.eA = vMArray.d(i4);
                    break;
                case 284:
                    aVar.eB = (float) vMArray.f(i4);
                    break;
                case 285:
                    aVar.eC = vMArray.e(i4);
                    break;
                case 286:
                    aVar.eD = vMArray.d(i4);
                    break;
                case 287:
                    aVar.eE = vMArray.e(i4);
                    break;
                case 288:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.eF = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 289:
                    aVar.eG = vMArray.d(i4);
                    break;
                case 290:
                    aVar.eH = vMArray.e(i4);
                    break;
                case 291:
                    aVar.eI = vMArray.g(i4);
                    break;
                case 292:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.eJ = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 293:
                    aVar.eK = vMArray.e(i4);
                    break;
                case 294:
                    aVar.eL = vMArray.d(i4);
                    break;
                case 295:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.eM = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 296:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.eN = (JSONObject) xmg.mobilebase.lego.c_m2.a.d(vMState, vMTValue, 0);
                    break;
                case 297:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.eO = ae.g(vMState, vMTValue);
                    break;
                case 298:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.eP = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 299:
                    aVar.eQ = vMArray.e(i4);
                    break;
                case 300:
                    aVar.eR = vMArray.e(i4);
                    break;
                case 301:
                    aVar.eS = vMArray.e(i4);
                    break;
                case 302:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.eT = x.c(vMState, vMTValue, cVar);
                    break;
                case 303:
                    aVar.eU = (int) vMArray.c(i4);
                    break;
                case 304:
                    aVar.eV = vMArray.e(i4);
                    break;
                case 305:
                    aVar.eW = vMArray.e(i4);
                    break;
                case 306:
                    aVar.eX = vMArray.d(i4);
                    break;
                case 307:
                    aVar.eY = vMArray.d(i4);
                    break;
                case 308:
                    aVar.eZ = vMArray.g(i4);
                    break;
                case 309:
                    aVar.fa = vMArray.e(i4);
                    break;
                case 310:
                    aVar.fb = vMArray.e(i4);
                    break;
                case 311:
                    aVar.fc = vMArray.e(i4);
                    break;
                case 312:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fd = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 313:
                    aVar.fe = vMArray.d(i4);
                    break;
                case 314:
                    aVar.ff = d.b(vMArray.f(i4), cVar);
                    break;
                case 315:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fg = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 316:
                    aVar.fh = vMArray.d(i4);
                    break;
                case 317:
                    aVar.fi = vMArray.e(i4);
                    break;
                case 318:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fj = (JSONArray) xmg.mobilebase.lego.c_m2.a.d(vMState, vMTValue, 0);
                    break;
                case 319:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fk = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 320:
                    aVar.fl = d.b(vMArray.f(i4), cVar);
                    break;
                case 321:
                    aVar.fm = (float) vMArray.f(i4);
                    break;
                case 322:
                    aVar.fn = vMArray.e(i4);
                    break;
                case 323:
                    aVar.fo = vMArray.d(i4);
                    break;
                case 324:
                    aVar.fp = vMArray.g(i4);
                    break;
                case 325:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fq = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 326:
                    aVar.fr = vMArray.d(i4);
                    break;
                case 327:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fs = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 328:
                    aVar.ft = vMArray.e(i4);
                    break;
                case 329:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fu = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 330:
                    aVar.fv = vMArray.d(i4);
                    break;
                case 331:
                    aVar.fw = d.b(vMArray.f(i4), cVar);
                    break;
                case 332:
                    aVar.fx = d.b(vMArray.f(i4), cVar);
                    break;
                case 333:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fy = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 334:
                    aVar.fz = vMArray.g(i4);
                    break;
                case 335:
                    aVar.fA = vMArray.e(i4);
                    break;
                case 336:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fB = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 337:
                    aVar.fC = d.b(vMArray.f(i4), cVar);
                    break;
                case 338:
                    aVar.fD = d.b(vMArray.f(i4), cVar);
                    break;
                case 339:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fE = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 340:
                    aVar.fF = vMArray.d(i4);
                    break;
                case 341:
                    aVar.fG = vMArray.d(i4);
                    break;
                case 342:
                    aVar.fH = vMArray.d(i4);
                    break;
                case 343:
                    aVar.fI = vMArray.d(i4);
                    break;
                case 344:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fJ = (JSONObject) xmg.mobilebase.lego.c_m2.a.c(vMState, vMTValue);
                    break;
                case 345:
                    vMTValue = vMArray.i(vMState, i4);
                    aVar.fK = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                    break;
                case 346:
                    aVar.fL = (int) vMArray.c(i4);
                    break;
            }
            if (vMTValue != null) {
                vMTValue.M(vMState);
            }
            aVar.fO.b(d4);
            i += 2;
        }
    }
}
