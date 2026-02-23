package com.xunmeng.pinduoduo.lego.v8.parser;

import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaOverflow;
import com.facebook.yoga.YogaPositionType;
import com.facebook.yoga.YogaWrap;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.utils.StyleTextEntityV8;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.lego.c_m2.VMArray;
import xmg.mobilebase.lego.c_m2.VMState;
import xmg.mobilebase.lego.c_m2.VMTValue;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    static final Set<Integer> fP;
    static final Set<Integer> fQ;
    public float A;
    public float B;
    public float C;
    public YogaPositionType D;
    public float E;
    public float F;
    public float G;
    public float H;
    public float[] I;
    public YogaAlign J;
    public YogaFlexDirection K;
    public YogaAlign L;
    public YogaJustify M;
    public Parser.Node N;
    public Parser.Node O;
    public Parser.Node P;
    public String Q;
    public float R;
    public int S;
    public int T;
    public String U;
    public String V;
    public ImageView.ScaleType W;
    public String X;
    public Parser.Node Y;
    public Parser.Node Z;

    /* renamed from: a  reason: collision with root package name */
    public List<Node> f16929a;
    public float aA;
    public float aB;
    public float aC;
    public float aD;
    public float aE;
    public float aF;
    public float aG;
    public float aH;
    public float aI;
    public float aJ;
    public a aK;
    public float aL;
    public int aM;
    public float aN;
    public int aO;
    public WordBreak aP;
    public int aQ;
    public boolean aR;
    public int aS;
    public Parser.Node aT;
    public Parser.Node aU;
    public Parser.Node aV;
    public Parser.Node aW;
    public Orientation aX;
    public boolean aY;
    public int aZ;
    public YogaOverflow aa;
    public FontStyle ab;
    public YogaWrap ac;
    public YogaAlign ad;
    public TextUtils.TruncateAt ae;
    public int af;
    public int ag;
    public int ah;
    public int ai;
    public int aj;
    public int ak;
    public int al;
    public int am;
    public Parser.Node an;
    public boolean ao;
    public String ap;
    public a[] aq;
    public String ar;
    public String as;
    public int at;
    public int au;
    public int av;
    public String aw;
    public float ax;
    public float ay;
    public float az;
    public List<StyleTextEntityV8> b;
    public int bA;
    public String bB;
    public String bC;
    public String bD;
    public int bE;
    public int bF;
    public int bG;
    public int bH;
    public int bI;
    public Parser.Node bJ;
    public int bK;
    public int bL;
    public int bM;
    public int bN;
    public int bO;
    public int bP;
    public boolean bQ;
    public Parser.Node bR;
    public aa bS;
    public String bT;
    public int bU;
    public int bV;
    public Parser.Node bW;
    public float bX;
    public int bY;
    public Parser.Node bZ;
    public int ba;
    public float bb;
    public boolean bc;
    public Double bd;
    public String be;
    public String bf;
    public Parser.Node bg;
    public boolean bh;
    public int bi;
    public int bj;
    public int bk;
    public int bl;
    public int bm;
    public String bn;
    public boolean bo;
    public boolean bp;
    public int bq;
    public float br;
    public Parser.Node bs;
    public String bt;
    public boolean bu;
    public Parser.Node bv;
    public int bw;
    public String bx;
    public Parser.Node by;
    public boolean bz;
    public Map<Integer, Parser.Node> c;
    public int cA;
    public int cB;
    public int cC;
    public int cD;
    public String cE;
    public float cF;
    public float cG;
    public float cH;
    public float cI;
    public float cJ;
    public float cK;
    public float cL;
    public float cM;
    public int cN;
    public int cO;
    public int cP;
    public TimingFunction cQ;
    public int cR;
    public Object cS;
    public Parser.Node cT;
    public Object cU;
    public ImageView.ScaleType cV;
    public boolean cW;
    public float cX;
    public boolean cY;
    public boolean cZ;
    public int ca;
    public String cb;

    /* renamed from: cc  reason: collision with root package name */
    public String f16930cc;
    public Parser.Node cd;
    public boolean ce;
    public int cf;
    public int cg;
    public boolean ch;
    public int ci;
    public int cj;
    public int ck;
    public int cl;
    public int cm;
    public int cn;
    public int co;
    public boolean cp;
    public String[] cq;
    public Parser.Node cr;
    public int cs;
    public boolean ct;
    public int cu;
    public int cv;
    public int cw;
    public TabGravity cx;
    public int cy;
    public int cz;
    public JSONObject d;
    public boolean dA;
    public int dB;
    public int dC;
    public boolean dD;
    public String dE;
    public int dF;
    public Parser.Node dG;
    public Parser.Node dH;
    public Parser.Node dI;
    public float dJ;
    public int dK;
    public int dL;
    public int dM;
    public ImageView.ScaleType dN;
    public boolean dO;
    public Parser.Node dP;
    public Parser.Node dQ;
    public Parser.Node dR;
    public Parser.Node dS;
    public String dT;
    public int dU;
    public float dV;
    public float dW;
    public float dX;
    public Parser.Node dY;
    public int dZ;
    public int da;
    public int db;
    public String dc;
    public boolean dd;
    public boolean de;
    public int df;
    public int dg;
    public int dh;
    public Parser.Node di;
    public int dj;
    public String dk;
    public com.xunmeng.pinduoduo.lego.v8.view.j[] dl;
    public int dm;
    public int dn;

    /* renamed from: do  reason: not valid java name */
    public int f8do;
    public int dp;
    public float dq;
    public int[] dr;
    public float[] ds;
    public int dt;
    public String du;
    public float dv;
    public boolean dw;
    public int dx;
    public Parser.Node dy;
    public Parser.Node dz;
    public String e;
    public int eA;
    public float eB;
    public boolean eC;
    public int eD;
    public boolean eE;
    public Parser.Node eF;
    public int eG;
    public boolean eH;
    public String eI;
    public Parser.Node eJ;
    public boolean eK;
    public int eL;
    public Parser.Node eM;
    public JSONObject eN;
    public float[] eO;
    public Parser.Node eP;
    public boolean eQ;
    public boolean eR;
    public boolean eS;
    public Object[] eT;
    public int eU;
    public boolean eV;
    public boolean eW;
    public int eX;
    public int eY;
    public String eZ;
    public float ea;
    public float eb;
    public float ec;
    public float ed;
    public String ee;
    public boolean ef;
    public Parser.Node eg;
    public Parser.Node eh;
    public Parser.Node ei;
    public Parser.Node ej;
    public float ek;
    public int el;
    public Parser.Node em;
    public int en;
    public Parser.Node eo;
    public String ep;
    public boolean eq;
    public Parser.Node er;
    public Parser.Node es;
    public int et;
    public boolean eu;
    public Parser.Node ev;
    public float ew;
    public int ex;
    public float ey;
    public float ez;
    public int f;
    public boolean fA;
    public Parser.Node fB;
    public float fC;
    public float fD;
    public Parser.Node fE;
    public int fF;
    public int fG;
    public int fH;
    public int fI;
    public JSONObject fJ;
    public Parser.Node fK;
    public int fL;
    final boolean fM;
    boolean fN;
    public ac fO;
    public boolean fa;
    public boolean fb;
    public boolean fc;
    public Parser.Node fd;
    public int fe;
    public float ff;
    public Parser.Node fg;
    public int fh;
    public boolean fi;
    public JSONArray fj;
    public Parser.Node fk;
    public float fl;
    public float fm;
    public boolean fn;
    public int fo;
    public String fp;
    public Parser.Node fq;
    public int fr;
    public Parser.Node fs;
    public boolean ft;
    public Parser.Node fu;
    public int fv;
    public float fw;
    public float fx;
    public Parser.Node fy;
    public String fz;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public int s;
    public float t;
    public int u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    static {
        HashSet hashSet = new HashSet();
        fP = hashSet;
        hashSet.add(16);
        hashSet.add(40);
        hashSet.add(55);
        hashSet.add(67);
        hashSet.add(68);
        hashSet.add(146);
        hashSet.add(161);
        hashSet.add(162);
        hashSet.add(172);
        hashSet.add(173);
        hashSet.add(174);
        hashSet.add(210);
        hashSet.add(219);
        hashSet.add(235);
        hashSet.add(250);
        hashSet.add(303);
        hashSet.add(346);
        HashSet hashSet2 = new HashSet();
        fQ = hashSet2;
        hashSet2.add(2);
        hashSet2.add(4);
        hashSet2.add(6);
        hashSet2.add(8);
        hashSet2.add(10);
        hashSet2.add(12);
        hashSet2.add(17);
        hashSet2.add(18);
        hashSet2.add(19);
        hashSet2.add(20);
        hashSet2.add(21);
        hashSet2.add(22);
        hashSet2.add(23);
        hashSet2.add(24);
        hashSet2.add(26);
        hashSet2.add(27);
        hashSet2.add(28);
        hashSet2.add(29);
        hashSet2.add(39);
        hashSet2.add(56);
        hashSet2.add(57);
        hashSet2.add(58);
        hashSet2.add(59);
        hashSet2.add(60);
        hashSet2.add(86);
        hashSet2.add(87);
        hashSet2.add(92);
        hashSet2.add(108);
        hashSet2.add(109);
        hashSet2.add(110);
        hashSet2.add(122);
        hashSet2.add(131);
        hashSet2.add(132);
        hashSet2.add(133);
        hashSet2.add(134);
        hashSet2.add(136);
        hashSet2.add(137);
        hashSet2.add(139);
        hashSet2.add(141);
        hashSet2.add(147);
        hashSet2.add(160);
        hashSet2.add(164);
        hashSet2.add(165);
        hashSet2.add(166);
        hashSet2.add(176);
        hashSet2.add(177);
        hashSet2.add(178);
        hashSet2.add(179);
        hashSet2.add(180);
        hashSet2.add(181);
        hashSet2.add(183);
        hashSet2.add(184);
        hashSet2.add(185);
        hashSet2.add(216);
        hashSet2.add(217);
        hashSet2.add(218);
        hashSet2.add(232);
        hashSet2.add(239);
        hashSet2.add(251);
        hashSet2.add(252);
        hashSet2.add(253);
        hashSet2.add(Integer.valueOf((int) TDnsSourceType.kDSourceProxy));
        hashSet2.add(257);
        hashSet2.add(278);
        hashSet2.add(314);
        hashSet2.add(320);
        hashSet2.add(331);
        hashSet2.add(332);
        hashSet2.add(337);
        hashSet2.add(338);
    }

    public static boolean gc(int i) {
        return fP.contains(Integer.valueOf(i));
    }

    public void fT(VMState vMState, VMTValue vMTValue, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ag.a(vMState, this, new VMArray(vMState.getNativePtr(), vMTValue.K()), cVar);
    }

    public boolean fW(int i) {
        return this.fO.d(i);
    }

    public Parser.Node fX(int i) {
        Map<Integer, Parser.Node> map = this.c;
        if (map != null) {
            Parser.Node node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.h(map, Integer.valueOf(i));
            if (node == null) {
                return Parser.Node.nullNode();
            }
            return node;
        }
        return Parser.Node.nullNode();
    }

    public void gb(float f) {
        if (!this.fM) {
            return;
        }
        int[] f2 = this.fO.f();
        int length = f2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(f2, i2);
            if (fQ.contains(Integer.valueOf(b))) {
                ga(b, ((Number) fV(b)).floatValue() * f);
            }
        }
        if (this.fO.d(84)) {
            this.aK.gb(f);
        }
        if (!this.fO.d(215)) {
            return;
        }
        while (true) {
            com.xunmeng.pinduoduo.lego.v8.view.j[] jVarArr = this.dl;
            if (i < jVarArr.length) {
                jVarArr[i].b *= f;
                this.dl[i].c *= f;
                this.dl[i].f *= f;
                this.dl[i].d *= f;
                i++;
            } else {
                return;
            }
        }
    }

    public JSONObject gi() {
        JSONObject jSONObject = this.d;
        if (jSONObject != null) {
            return jSONObject;
        }
        if (this.e != null) {
            try {
                this.d = new JSONObject(this.e);
            } catch (Exception unused) {
            }
            return this.d;
        }
        return null;
    }

    public String toString() {
        HashMap hashMap = new HashMap();
        int[] f = this.fO.f();
        int length = f.length;
        for (int i = 0; i < length; i++) {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, String.valueOf(b), fV(b));
        }
        return hashMap.toString();
    }

    public a(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        this.fN = false;
        this.fO = new ac(347);
        this.fM = cVar.dc();
        this.c = new HashMap();
    }

    public a(com.xunmeng.pinduoduo.lego.v8.core.c cVar, boolean z) {
        this.fN = false;
        this.fO = new ac(347);
        this.fM = cVar.dc();
        this.fN = z;
        if (!z) {
            this.c = new HashMap();
        }
    }

    public Object fV(int i) {
        return ai.a(this, i);
    }

    public ac fZ(Parser.Node node, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        return ak.a(this, node, cVar);
    }

    public void fY(a aVar) {
        aj.a(this, aVar);
    }

    public float gd() {
        return this.g;
    }

    public float ge() {
        return this.m;
    }

    public YogaAlign gf() {
        return this.ad;
    }

    public YogaFlexDirection gg() {
        return this.K;
    }

    public YogaJustify gh() {
        return this.M;
    }

    public void fR(Parser.Node node, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        af.a(this, node, cVar);
    }

    public void fS(com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ah.a(this, ahVar, cVar);
    }

    public void ga(int i, float f) {
        al.a(this, i, f);
    }

    public void fU(VMState vMState, VMArray vMArray, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ag.a(vMState, this, vMArray, cVar);
    }
}
