package com.xunmeng.pinduoduo.search.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r {
    private String aJ;
    private String aK;
    private String aL;
    private String aM;
    private String aN;
    private String aQ;
    private Map<String, String> aS;
    private Map<String, Object> aU;
    private String aV;
    private int aW;
    private String aX;
    private int aZ;
    private String as;
    private String at;
    private com.xunmeng.pinduoduo.app_search_common.d.i aw;
    private int au = 1;
    private String av = SearchSortType.DEFAULT.sort();
    private String ax = "keyboard_sort";
    private int ay = 0;
    private boolean az = true;
    private boolean aA = true;
    private boolean aB = false;
    private boolean aC = true;
    private boolean aD = false;
    private boolean aE = false;
    private boolean aF = false;
    private int aG = -1;
    private int aH = -1;
    private int aI = -1;
    private int aO = -1;
    private boolean aP = false;
    private int aR = 0;
    private String aT = "goods";
    private boolean aY = false;

    public static r e() {
        return new r();
    }

    public boolean ab() {
        if (this.aR != 0) {
            return true;
        }
        return false;
    }

    public boolean ac() {
        if ((this.aR & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean ao() {
        if (this.aZ == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "SearchQuery {query='" + this.as + "', sort='" + this.av + "', from='" + this.ax + "', source='" + this.aM + "', searchMet='" + this.aN + "', isInsert='" + this.aE + "'}";
    }

    public r ag(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            if (this.aU == null) {
                this.aU = new HashMap(4);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.aU, str, obj);
        }
        return this;
    }

    public r i(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.av = str;
        }
        return this;
    }

    public r p(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.ax = str;
        }
        return this;
    }

    public r B(int i) {
        this.aG = i;
        return this;
    }

    public r D(int i) {
        this.aH = i;
        return this;
    }

    public r F(int i) {
        this.aI = i;
        return this;
    }

    public r H(String str) {
        this.aT = str;
        return this;
    }

    public r J(String str) {
        this.aN = str;
        return this;
    }

    public r L(int i) {
        this.aO = i;
        return this;
    }

    public r N(boolean z) {
        this.aP = z;
        return this;
    }

    public r O(String str) {
        this.aX = str;
        return this;
    }

    public r R(String str) {
        this.aK = str;
        return this;
    }

    public r T(boolean z) {
        this.aB = z;
        return this;
    }

    public r V(String str) {
        this.aL = str;
        return this;
    }

    public r X(String str) {
        this.aM = str;
        return this;
    }

    public r Z(String str) {
        this.aQ = str;
        return this;
    }

    public r aa(int i) {
        this.aR = i;
        return this;
    }

    public r ae(Map<String, String> map) {
        this.aS = map;
        return this;
    }

    public r ai(boolean z) {
        this.aD = z;
        return this;
    }

    public r ak(boolean z) {
        this.aC = z;
        return this;
    }

    public r an(int i) {
        this.aZ = i;
        return this;
    }

    public void ap(int i) {
        this.aW = i;
    }

    public void b(boolean z) {
        this.aE = z;
    }

    public r d(String str) {
        this.aV = str;
        return this;
    }

    public r f(String str) {
        this.as = str;
        return this;
    }

    public r g(String str) {
        this.at = str;
        return this;
    }

    public r h(int i) {
        this.au = i;
        return this;
    }

    public r j(com.xunmeng.pinduoduo.app_search_common.d.i iVar) {
        this.aw = iVar;
        return this;
    }

    public r r(int i) {
        this.ay = i;
        return this;
    }

    public r t(boolean z) {
        this.az = z;
        return this;
    }

    public r v(boolean z) {
        this.aA = z;
        return this;
    }

    public r w(String str) {
        this.aJ = str;
        return this;
    }

    public r z(boolean z) {
        this.aF = z;
        return this;
    }

    public int A() {
        return this.aG;
    }

    public int C() {
        return this.aH;
    }

    public int E() {
        return this.aI;
    }

    public String G() {
        return this.aT;
    }

    public String I() {
        return this.aN;
    }

    public int K() {
        return this.aO;
    }

    public boolean M() {
        return this.aP;
    }

    public String P() {
        return this.aX;
    }

    public String Q() {
        return this.aK;
    }

    public boolean S() {
        return this.aB;
    }

    public String U() {
        return this.aL;
    }

    public String W() {
        return this.aM;
    }

    public String Y() {
        return this.aQ;
    }

    public boolean a() {
        return this.aE;
    }

    public Map<String, String> ad() {
        return this.aS;
    }

    public Map<String, Object> af() {
        return this.aU;
    }

    public boolean ah() {
        return this.aD;
    }

    public boolean aj() {
        return this.aC;
    }

    public boolean al() {
        return this.aY;
    }

    public int am() {
        return this.aZ;
    }

    public int aq() {
        return this.aW;
    }

    public String ar() {
        return this.at;
    }

    public String c() {
        return this.aV;
    }

    public String k() {
        return this.as;
    }

    public int l() {
        return this.au;
    }

    public String m() {
        return this.av;
    }

    public com.xunmeng.pinduoduo.app_search_common.d.i n() {
        return this.aw;
    }

    public String o() {
        return this.ax;
    }

    public int q() {
        return this.ay;
    }

    public boolean s() {
        return this.az;
    }

    public boolean u() {
        return this.aA;
    }

    public String x() {
        return this.aJ;
    }

    public boolean y() {
        return this.aF;
    }
}
