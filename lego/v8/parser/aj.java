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

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aj {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(a aVar, a aVar2) {
        if (aVar2 == null) {
            return;
        }
        aVar.b = aVar2.b;
        for (int i : aVar2.fO.f()) {
            switch (i) {
                case 0:
                    aVar.d = aVar2.d;
                    aVar.e = aVar2.e;
                    break;
                case 1:
                    aVar.f = aVar2.f;
                    break;
                case 2:
                    aVar.g = aVar2.g;
                    break;
                case 3:
                    aVar.h = aVar2.h;
                    break;
                case 4:
                    aVar.i = aVar2.i;
                    break;
                case 5:
                    aVar.j = aVar2.j;
                    break;
                case 6:
                    aVar.k = aVar2.k;
                    break;
                case 7:
                    aVar.l = aVar2.l;
                    break;
                case 8:
                    aVar.m = aVar2.m;
                    break;
                case 9:
                    aVar.n = aVar2.n;
                    break;
                case 10:
                    aVar.o = aVar2.o;
                    break;
                case 11:
                    aVar.p = aVar2.p;
                    break;
                case 12:
                    aVar.q = aVar2.q;
                    break;
                case 13:
                    aVar.r = aVar2.r;
                    break;
                case 14:
                    aVar.s = aVar2.s;
                    break;
                case 15:
                    aVar.t = aVar2.t;
                    break;
                case 16:
                    aVar.u = aVar2.u;
                    break;
                case 17:
                    aVar.v = aVar2.v;
                    break;
                case 18:
                    aVar.w = aVar2.w;
                    break;
                case 19:
                    aVar.x = aVar2.x;
                    break;
                case 20:
                    aVar.y = aVar2.y;
                    break;
                case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                    aVar.z = aVar2.z;
                    break;
                case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                    aVar.A = aVar2.A;
                    break;
                case VideoShootType.VideoRecordMealByLego /* 23 */:
                    aVar.B = aVar2.B;
                    break;
                case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                    aVar.C = aVar2.C;
                    break;
                case 25:
                    aVar.D = aVar2.D;
                    break;
                case 26:
                    aVar.E = aVar2.E;
                    break;
                case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                    aVar.F = aVar2.F;
                    break;
                case 28:
                    aVar.G = aVar2.G;
                    break;
                case 29:
                    aVar.H = aVar2.H;
                    break;
                case SocialConsts.IUgcType.MOOD /* 30 */:
                    aVar.I = aVar2.I;
                    break;
                case 31:
                    aVar.J = aVar2.J;
                    break;
                case TDnsSourceType.kDSourceWhite /* 32 */:
                    aVar.K = aVar2.K;
                    break;
                case 33:
                    aVar.L = aVar2.L;
                    break;
                case 34:
                    aVar.M = aVar2.M;
                    break;
                case 35:
                    aVar.N = aVar2.N;
                    break;
                case Coupon.MALL_LIKE_COUPON /* 36 */:
                    aVar.O = aVar2.O;
                    break;
                case LangUtils.HASH_OFFSET /* 37 */:
                    aVar.P = aVar2.P;
                    break;
                case 38:
                    aVar.Q = aVar2.Q;
                    break;
                case 39:
                    aVar.R = aVar2.R;
                    break;
                case 40:
                    aVar.S = aVar2.S;
                    break;
                case 41:
                    aVar.T = aVar2.T;
                    break;
                case 42:
                    aVar.U = aVar2.U;
                    break;
                case 43:
                    aVar.V = aVar2.V;
                    break;
                case 44:
                    aVar.W = aVar2.W;
                    break;
                case 45:
                    aVar.X = aVar2.X;
                    break;
                case 46:
                    aVar.Y = aVar2.Y;
                    break;
                case 47:
                    aVar.Z = aVar2.Z;
                    break;
                case 48:
                    aVar.aa = aVar2.aa;
                    break;
                case 49:
                    aVar.ab = aVar2.ab;
                    break;
                case 50:
                    aVar.ac = aVar2.ac;
                    break;
                case 51:
                    aVar.ad = aVar2.ad;
                    break;
                case 52:
                    aVar.ae = aVar2.ae;
                    break;
                case 53:
                    aVar.af = aVar2.af;
                    break;
                case 54:
                    aVar.ag = aVar2.ag;
                    break;
                case SocialConsts.IUgcType.TOPIC /* 55 */:
                    aVar.ah = aVar2.ah;
                    break;
                case 56:
                    aVar.ai = aVar2.ai;
                    break;
                case 57:
                    aVar.aj = aVar2.aj;
                    break;
                case 58:
                    aVar.ak = aVar2.ak;
                    break;
                case 59:
                    aVar.al = aVar2.al;
                    break;
                case 60:
                    aVar.am = aVar2.am;
                    break;
                case 61:
                    aVar.an = aVar2.an;
                    break;
                case 62:
                    aVar.ao = aVar2.ao;
                    break;
                case 63:
                    aVar.ap = aVar2.ap;
                    break;
                case TDnsSourceType.kDSourceGwOffline /* 64 */:
                    aVar.aq = aVar2.aq;
                    break;
                case 65:
                    aVar.ar = aVar2.ar;
                    break;
                case 66:
                    aVar.as = aVar2.as;
                    break;
                case 67:
                    aVar.at = aVar2.at;
                    break;
                case 68:
                    aVar.au = aVar2.au;
                    break;
                case 69:
                    aVar.av = aVar2.av;
                    break;
                case 70:
                    aVar.aw = aVar2.aw;
                    break;
                case 71:
                    aVar.ax = aVar2.ax;
                    break;
                case 72:
                    aVar.ay = aVar2.ay;
                    break;
                case 73:
                    aVar.az = aVar2.az;
                    break;
                case 74:
                    aVar.aA = aVar2.aA;
                    break;
                case 75:
                    aVar.aB = aVar2.aB;
                    break;
                case 76:
                    aVar.aC = aVar2.aC;
                    break;
                case SocialConsts.IUgcType.FRIEND_ASSIST_COUPON /* 77 */:
                    aVar.aD = aVar2.aD;
                    break;
                case 78:
                    aVar.aE = aVar2.aE;
                    break;
                case 79:
                    aVar.aF = aVar2.aF;
                    break;
                case 80:
                    aVar.aG = aVar2.aG;
                    break;
                case 81:
                    aVar.aH = aVar2.aH;
                    break;
                case 82:
                    aVar.aI = aVar2.aI;
                    break;
                case 83:
                    aVar.aJ = aVar2.aJ;
                    break;
                case SocialConsts.IUgcType.COLLECT_LIKES /* 84 */:
                    if (aVar.aK == null) {
                        aVar.aK = aVar2.aK;
                        break;
                    } else {
                        aVar.aK.fY(aVar2.aK);
                        break;
                    }
                case 85:
                    aVar.aL = aVar2.aL;
                    break;
                case SocialConsts.IUgcType.INFLATED_COUPON /* 86 */:
                    aVar.aM = aVar2.aM;
                    break;
                case 87:
                    aVar.aN = aVar2.aN;
                    break;
                case 88:
                    aVar.aO = aVar2.aO;
                    break;
                case 89:
                    aVar.aP = aVar2.aP;
                    break;
                case 90:
                    aVar.aQ = aVar2.aQ;
                    break;
                case 91:
                    aVar.aR = aVar2.aR;
                    break;
                case 92:
                    aVar.aS = aVar2.aS;
                    break;
                case 93:
                    aVar.aT = aVar2.aT;
                    break;
                case 94:
                    aVar.aU = aVar2.aU;
                    break;
                case 95:
                    aVar.aV = aVar2.aV;
                    break;
                case 96:
                    aVar.aW = aVar2.aW;
                    break;
                case 97:
                    aVar.aX = aVar2.aX;
                    break;
                case 98:
                    aVar.aY = aVar2.aY;
                    break;
                case CompleteModel.TYPE_BUSINESS_DISMISS_MAX /* 99 */:
                    aVar.aZ = aVar2.aZ;
                    break;
                case 100:
                    aVar.ba = aVar2.ba;
                    break;
                case 101:
                    aVar.bb = aVar2.bb;
                    break;
                case 102:
                    aVar.bc = aVar2.bc;
                    break;
                case 103:
                    aVar.bd = aVar2.bd;
                    break;
                case ErrorCode.EVENT_TRANSFER_ERROR /* 104 */:
                    aVar.be = aVar2.be;
                    break;
                case ConversationInfo.CONVERSATION_SUB_TYPE_MALL /* 105 */:
                    aVar.bf = aVar2.bf;
                    break;
                case ConversationInfo.CONVERSATION_SUB_TYPE_BRAND /* 106 */:
                    aVar.bg = aVar2.bg;
                    break;
                case 107:
                    aVar.bh = aVar2.bh;
                    break;
                case 108:
                    aVar.bi = aVar2.bi;
                    break;
                case 109:
                    aVar.bj = aVar2.bj;
                    break;
                case 110:
                    aVar.bk = aVar2.bk;
                    break;
                case 111:
                    aVar.bl = aVar2.bl;
                    break;
                case 112:
                    aVar.bm = aVar2.bm;
                    break;
                case 113:
                    aVar.bn = aVar2.bn;
                    break;
                case Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS /* 114 */:
                    aVar.bo = aVar2.bo;
                    break;
                case 115:
                    aVar.bp = aVar2.bp;
                    break;
                case 116:
                    aVar.bq = aVar2.bq;
                    break;
                case 117:
                    aVar.br = aVar2.br;
                    break;
                case 118:
                    aVar.bs = aVar2.bs;
                    break;
                case 119:
                    aVar.bt = aVar2.bt;
                    break;
                case 120:
                    aVar.bu = aVar2.bu;
                    break;
                case ActivityBannerInfo.CHANNEL_DOUBLE_FLIP /* 121 */:
                    aVar.bv = aVar2.bv;
                    break;
                case 122:
                    aVar.bw = aVar2.bw;
                    break;
                case 123:
                    aVar.bx = aVar2.bx;
                    break;
                case 124:
                    aVar.by = aVar2.by;
                    break;
                case ErrorCode.EVENT_NETWORK_NO_CALLBACK /* 125 */:
                    aVar.bz = aVar2.bz;
                    break;
                case ErrorCode.EVENT_DATA_ENCODED /* 126 */:
                    aVar.bA = aVar2.bA;
                    break;
                case 127:
                    aVar.bB = aVar2.bB;
                    break;
                case TDnsSourceType.kDSourceSession /* 128 */:
                    aVar.bC = aVar2.bC;
                    break;
                case 129:
                    aVar.bD = aVar2.bD;
                    break;
                case 130:
                    aVar.bE = aVar2.bE;
                    break;
                case 131:
                    aVar.bF = aVar2.bF;
                    break;
                case 132:
                    aVar.bG = aVar2.bG;
                    break;
                case 133:
                    aVar.bH = aVar2.bH;
                    break;
                case 134:
                    aVar.bI = aVar2.bI;
                    break;
                case 135:
                    aVar.bJ = aVar2.bJ;
                    break;
                case 136:
                    aVar.bK = aVar2.bK;
                    break;
                case 137:
                    aVar.bL = aVar2.bL;
                    break;
                case 138:
                    aVar.bM = aVar2.bM;
                    break;
                case 139:
                    aVar.bN = aVar2.bN;
                    break;
                case 140:
                    aVar.bO = aVar2.bO;
                    break;
                case 141:
                    aVar.bP = aVar2.bP;
                    break;
                case 142:
                    aVar.bQ = aVar2.bQ;
                    break;
                case 143:
                    aVar.bR = aVar2.bR;
                    break;
                case 144:
                    aVar.bS = aVar2.bS;
                    break;
                case 145:
                    aVar.bT = aVar2.bT;
                    break;
                case 146:
                    aVar.bU = aVar2.bU;
                    break;
                case 147:
                    aVar.bV = aVar2.bV;
                    break;
                case 148:
                    aVar.bW = aVar2.bW;
                    break;
                case 149:
                    aVar.bX = aVar2.bX;
                    break;
                case 150:
                    aVar.bY = aVar2.bY;
                    break;
                case 151:
                    aVar.bZ = aVar2.bZ;
                    break;
                case 152:
                    aVar.ca = aVar2.ca;
                    break;
                case 153:
                    aVar.cb = aVar2.cb;
                    break;
                case 154:
                    aVar.f16930cc = aVar2.f16930cc;
                    break;
                case 155:
                    aVar.cd = aVar2.cd;
                    break;
                case 156:
                    aVar.ce = aVar2.ce;
                    break;
                case 157:
                    aVar.cf = aVar2.cf;
                    break;
                case 158:
                    aVar.cg = aVar2.cg;
                    break;
                case 159:
                    aVar.ch = aVar2.ch;
                    break;
                case 160:
                    aVar.ci = aVar2.ci;
                    break;
                case 161:
                    aVar.cj = aVar2.cj;
                    break;
                case 162:
                    aVar.ck = aVar2.ck;
                    break;
                case 163:
                    aVar.cl = aVar2.cl;
                    break;
                case 164:
                    aVar.cm = aVar2.cm;
                    break;
                case 165:
                    aVar.cn = aVar2.cn;
                    break;
                case 166:
                    aVar.co = aVar2.co;
                    break;
                case 167:
                    aVar.cp = aVar2.cp;
                    break;
                case 168:
                    aVar.cq = aVar2.cq;
                    break;
                case 169:
                    aVar.cr = aVar2.cr;
                    break;
                case 170:
                    aVar.cs = aVar2.cs;
                    break;
                case 171:
                    aVar.ct = aVar2.ct;
                    break;
                case 172:
                    aVar.cu = aVar2.cu;
                    break;
                case 173:
                    aVar.cv = aVar2.cv;
                    break;
                case 174:
                    aVar.cw = aVar2.cw;
                    break;
                case 175:
                    aVar.cx = aVar2.cx;
                    break;
                case 176:
                    aVar.cy = aVar2.cy;
                    break;
                case 177:
                    aVar.cz = aVar2.cz;
                    break;
                case 178:
                    aVar.cA = aVar2.cA;
                    break;
                case 179:
                    aVar.cB = aVar2.cB;
                    break;
                case 180:
                    aVar.cC = aVar2.cC;
                    break;
                case 181:
                    aVar.cD = aVar2.cD;
                    break;
                case 182:
                    aVar.cE = aVar2.cE;
                    break;
                case 183:
                    aVar.cF = aVar2.cF;
                    break;
                case 184:
                    aVar.cG = aVar2.cG;
                    break;
                case 185:
                    aVar.cH = aVar2.cH;
                    break;
                case 186:
                    aVar.cI = aVar2.cI;
                    break;
                case 187:
                    aVar.cJ = aVar2.cJ;
                    break;
                case 188:
                    aVar.cK = aVar2.cK;
                    break;
                case 189:
                    aVar.cL = aVar2.cL;
                    break;
                case 190:
                    aVar.cM = aVar2.cM;
                    break;
                case 191:
                    aVar.cN = aVar2.cN;
                    break;
                case 192:
                    aVar.cO = aVar2.cO;
                    break;
                case 193:
                    aVar.cP = aVar2.cP;
                    break;
                case 194:
                    aVar.cQ = aVar2.cQ;
                    break;
                case 195:
                    aVar.cR = aVar2.cR;
                    break;
                case 196:
                    aVar.cS = aVar2.cS;
                    break;
                case 197:
                    aVar.cT = aVar2.cT;
                    break;
                case 198:
                    aVar.cU = aVar2.cU;
                    break;
                case 199:
                    aVar.cV = aVar2.cV;
                    break;
                case CommandConfig.VIDEO_DUMP /* 200 */:
                    aVar.cW = aVar2.cW;
                    break;
                case 201:
                    aVar.cX = aVar2.cX;
                    break;
                case 202:
                    aVar.cY = aVar2.cY;
                    break;
                case 203:
                    aVar.cZ = aVar2.cZ;
                    break;
                case 204:
                    aVar.da = aVar2.da;
                    break;
                case 205:
                    aVar.db = aVar2.db;
                    break;
                case 206:
                    aVar.dc = aVar2.dc;
                    break;
                case 207:
                    aVar.dd = aVar2.dd;
                    break;
                case 208:
                    aVar.de = aVar2.de;
                    break;
                case 209:
                    aVar.df = aVar2.df;
                    break;
                case 210:
                    aVar.dg = aVar2.dg;
                    break;
                case 211:
                    aVar.dh = aVar2.dh;
                    break;
                case 212:
                    aVar.di = aVar2.di;
                    break;
                case 213:
                    aVar.dj = aVar2.dj;
                    break;
                case 214:
                    aVar.dk = aVar2.dk;
                    break;
                case 215:
                    aVar.dl = aVar2.dl;
                    break;
                case 216:
                    aVar.dm = aVar2.dm;
                    break;
                case 217:
                    aVar.dn = aVar2.dn;
                    break;
                case 218:
                    aVar.f8do = aVar2.f8do;
                    break;
                case 219:
                    aVar.dp = aVar2.dp;
                    break;
                case 220:
                    aVar.dq = aVar2.dq;
                    break;
                case 221:
                    aVar.dr = aVar2.dr;
                    break;
                case 222:
                    aVar.ds = aVar2.ds;
                    break;
                case 223:
                    aVar.dt = aVar2.dt;
                    break;
                case 224:
                    aVar.du = aVar2.du;
                    break;
                case 225:
                    aVar.dv = aVar2.dv;
                    break;
                case 226:
                    aVar.dw = aVar2.dw;
                    break;
                case 227:
                    aVar.dx = aVar2.dx;
                    break;
                case 228:
                    aVar.dy = aVar2.dy;
                    break;
                case 229:
                    aVar.dz = aVar2.dz;
                    break;
                case 230:
                    aVar.dA = aVar2.dA;
                    break;
                case 231:
                    aVar.dB = aVar2.dB;
                    break;
                case 232:
                    aVar.dC = aVar2.dC;
                    break;
                case 233:
                    aVar.dD = aVar2.dD;
                    break;
                case 234:
                    aVar.dE = aVar2.dE;
                    break;
                case 235:
                    aVar.dF = aVar2.dF;
                    break;
                case 236:
                    aVar.dG = aVar2.dG;
                    break;
                case 237:
                    aVar.dH = aVar2.dH;
                    break;
                case 238:
                    aVar.dI = aVar2.dI;
                    break;
                case 239:
                    aVar.dJ = aVar2.dJ;
                    break;
                case 240:
                    aVar.dK = aVar2.dK;
                    break;
                case 241:
                    aVar.dL = aVar2.dL;
                    break;
                case 242:
                    aVar.dM = aVar2.dM;
                    break;
                case 243:
                    aVar.dN = aVar2.dN;
                    break;
                case 244:
                    aVar.dO = aVar2.dO;
                    break;
                case 245:
                    aVar.dP = aVar2.dP;
                    break;
                case 246:
                    aVar.dQ = aVar2.dQ;
                    break;
                case 247:
                    aVar.dR = aVar2.dR;
                    break;
                case 248:
                    aVar.dS = aVar2.dS;
                    break;
                case 249:
                    aVar.dT = aVar2.dT;
                    break;
                case 250:
                    aVar.dU = aVar2.dU;
                    break;
                case 251:
                    aVar.dV = aVar2.dV;
                    break;
                case 252:
                    aVar.dW = aVar2.dW;
                    break;
                case 253:
                    aVar.dX = aVar2.dX;
                    break;
                case 254:
                    aVar.dY = aVar2.dY;
                    break;
                case 255:
                    aVar.dZ = aVar2.dZ;
                    break;
                case TDnsSourceType.kDSourceProxy /* 256 */:
                    aVar.ea = aVar2.ea;
                    break;
                case 257:
                    aVar.eb = aVar2.eb;
                    break;
                case 258:
                    aVar.ec = aVar2.ec;
                    break;
                case 259:
                    aVar.ed = aVar2.ed;
                    break;
                case 260:
                    aVar.ee = aVar2.ee;
                    break;
                case 261:
                    aVar.ef = aVar2.ef;
                    break;
                case 262:
                    aVar.eg = aVar2.eg;
                    break;
                case 263:
                    aVar.eh = aVar2.eh;
                    break;
                case 264:
                    aVar.ei = aVar2.ei;
                    break;
                case 265:
                    aVar.ej = aVar2.ej;
                    break;
                case 266:
                    aVar.ek = aVar2.ek;
                    break;
                case 267:
                    aVar.el = aVar2.el;
                    break;
                case 268:
                    aVar.em = aVar2.em;
                    break;
                case 269:
                    aVar.en = aVar2.en;
                    break;
                case 270:
                    aVar.eo = aVar2.eo;
                    break;
                case 271:
                    aVar.ep = aVar2.ep;
                    break;
                case 272:
                    aVar.eq = aVar2.eq;
                    break;
                case 273:
                    aVar.er = aVar2.er;
                    break;
                case 274:
                    aVar.es = aVar2.es;
                    break;
                case 275:
                    aVar.et = aVar2.et;
                    break;
                case 276:
                    aVar.eu = aVar2.eu;
                    break;
                case 277:
                    aVar.ev = aVar2.ev;
                    break;
                case 278:
                    aVar.ew = aVar2.ew;
                    break;
                case 280:
                    aVar.ex = aVar2.ex;
                    break;
                case 281:
                    aVar.ey = aVar2.ey;
                    break;
                case 282:
                    aVar.ez = aVar2.ez;
                    break;
                case 283:
                    aVar.eA = aVar2.eA;
                    break;
                case 284:
                    aVar.eB = aVar2.eB;
                    break;
                case 285:
                    aVar.eC = aVar2.eC;
                    break;
                case 286:
                    aVar.eD = aVar2.eD;
                    break;
                case 287:
                    aVar.eE = aVar2.eE;
                    break;
                case 288:
                    aVar.eF = aVar2.eF;
                    break;
                case 289:
                    aVar.eG = aVar2.eG;
                    break;
                case 290:
                    aVar.eH = aVar2.eH;
                    break;
                case 291:
                    aVar.eI = aVar2.eI;
                    break;
                case 292:
                    aVar.eJ = aVar2.eJ;
                    break;
                case 293:
                    aVar.eK = aVar2.eK;
                    break;
                case 294:
                    aVar.eL = aVar2.eL;
                    break;
                case 295:
                    aVar.eM = aVar2.eM;
                    break;
                case 296:
                    aVar.eN = aVar2.eN;
                    break;
                case 297:
                    aVar.eO = aVar2.eO;
                    break;
                case 298:
                    aVar.eP = aVar2.eP;
                    break;
                case 299:
                    aVar.eQ = aVar2.eQ;
                    break;
                case 300:
                    aVar.eR = aVar2.eR;
                    break;
                case 301:
                    aVar.eS = aVar2.eS;
                    break;
                case 302:
                    aVar.eT = aVar2.eT;
                    break;
                case 303:
                    aVar.eU = aVar2.eU;
                    break;
                case 304:
                    aVar.eV = aVar2.eV;
                    break;
                case 305:
                    aVar.eW = aVar2.eW;
                    break;
                case 306:
                    aVar.eX = aVar2.eX;
                    break;
                case 307:
                    aVar.eY = aVar2.eY;
                    break;
                case 308:
                    aVar.eZ = aVar2.eZ;
                    break;
                case 309:
                    aVar.fa = aVar2.fa;
                    break;
                case 310:
                    aVar.fb = aVar2.fb;
                    break;
                case 311:
                    aVar.fc = aVar2.fc;
                    break;
                case 312:
                    aVar.fd = aVar2.fd;
                    break;
                case 313:
                    aVar.fe = aVar2.fe;
                    break;
                case 314:
                    aVar.ff = aVar2.ff;
                    break;
                case 315:
                    aVar.fg = aVar2.fg;
                    break;
                case 316:
                    aVar.fh = aVar2.fh;
                    break;
                case 317:
                    aVar.fi = aVar2.fi;
                    break;
                case 318:
                    aVar.fj = aVar2.fj;
                    break;
                case 319:
                    aVar.fk = aVar2.fk;
                    break;
                case 320:
                    aVar.fl = aVar2.fl;
                    break;
                case 321:
                    aVar.fm = aVar2.fm;
                    break;
                case 322:
                    aVar.fn = aVar2.fn;
                    break;
                case 323:
                    aVar.fo = aVar2.fo;
                    break;
                case 324:
                    aVar.fp = aVar2.fp;
                    break;
                case 325:
                    aVar.fq = aVar2.fq;
                    break;
                case 326:
                    aVar.fr = aVar2.fr;
                    break;
                case 327:
                    aVar.fs = aVar2.fs;
                    break;
                case 328:
                    aVar.ft = aVar2.ft;
                    break;
                case 329:
                    aVar.fu = aVar2.fu;
                    break;
                case 330:
                    aVar.fv = aVar2.fv;
                    break;
                case 331:
                    aVar.fw = aVar2.fw;
                    break;
                case 332:
                    aVar.fx = aVar2.fx;
                    break;
                case 333:
                    aVar.fy = aVar2.fy;
                    break;
                case 334:
                    aVar.fz = aVar2.fz;
                    break;
                case 335:
                    aVar.fA = aVar2.fA;
                    break;
                case 336:
                    aVar.fB = aVar2.fB;
                    break;
                case 337:
                    aVar.fC = aVar2.fC;
                    break;
                case 338:
                    aVar.fD = aVar2.fD;
                    break;
                case 339:
                    aVar.fE = aVar2.fE;
                    break;
                case 340:
                    aVar.fF = aVar2.fF;
                    break;
                case 341:
                    aVar.fG = aVar2.fG;
                    break;
                case 342:
                    aVar.fH = aVar2.fH;
                    break;
                case 343:
                    aVar.fI = aVar2.fI;
                    break;
                case 344:
                    aVar.fJ = aVar2.fJ;
                    break;
                case 345:
                    aVar.fK = aVar2.fK;
                    break;
                case 346:
                    aVar.fL = aVar2.fL;
                    break;
            }
        }
        aVar.fO.c(aVar2.fO);
        if (aVar.c == null || aVar2.c == null) {
            return;
        }
        aVar.c.putAll(aVar2.c);
    }
}
