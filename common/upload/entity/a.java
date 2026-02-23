package com.xunmeng.pinduoduo.common.upload.entity;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class a {
    protected boolean A;
    protected Long B;
    protected boolean C;
    protected String D;
    protected String E;
    protected Map<String, String> F;
    public Runnable G;
    protected boolean H;
    protected String I;
    protected i J;
    protected int K;
    protected long L;
    protected long M;
    protected boolean N;
    public int Q;
    public QuickCall T;
    public com.xunmeng.pinduoduo.pdddiinterface.network.b U;
    public String V;
    protected com.xunmeng.pinduoduo.common.upload.b.a W;
    protected g X;
    protected k Y;
    protected boolean Z;

    /* renamed from: a  reason: collision with root package name */
    protected int f13821a;
    protected String aa;
    protected boolean ab;
    protected boolean ac;
    protected boolean ad;
    protected String b;
    private boolean bK;
    private long bM;
    public int c;
    protected boolean d;
    protected String e;
    protected boolean f;
    protected String g;
    protected String h;
    protected String i;
    protected String j;
    protected String k;
    protected String l;
    protected String m;
    protected String n;
    protected String o;
    protected boolean p;
    protected String q;
    protected long r;
    protected long s;
    protected int t;
    protected int u;
    protected int v;
    protected Map<String, String> y;
    protected boolean z;
    protected AtomicInteger w = new AtomicInteger(0);
    protected ConcurrentHashMap<Integer, Integer> x = new ConcurrentHashMap<>();
    protected Map<Integer, Long> O = new HashMap();
    protected long P = 0;
    public volatile boolean R = false;
    public volatile boolean S = false;
    private CopyOnWriteArrayList<com.xunmeng.pinduoduo.pdddiinterface.network.b> bL = new CopyOnWriteArrayList<>();
    private boolean bN = false;
    private C0601a bO = new C0601a();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.common.upload.entity.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0601a {

        /* renamed from: a  reason: collision with root package name */
        public String f13822a = com.pushsdk.a.d;
        public String b = com.pushsdk.a.d;
        public String c = com.pushsdk.a.d;
        public boolean d = false;
        public boolean e = false;
        public boolean f = false;
        public int g = 0;
        public int h = 0;
    }

    public synchronized void ai(com.xunmeng.pinduoduo.pdddiinterface.network.b bVar) {
        this.bL.add(bVar);
        this.Q = 3;
    }

    public synchronized void aj(com.xunmeng.pinduoduo.pdddiinterface.network.b bVar) {
        this.bL.remove(bVar);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073cL", "0");
    }

    public void ak() {
        this.R = true;
        al();
    }

    public synchronized void al() {
        CopyOnWriteArrayList<com.xunmeng.pinduoduo.pdddiinterface.network.b> copyOnWriteArrayList;
        com.xunmeng.pinduoduo.pdddiinterface.network.b bVar;
        QuickCall quickCall;
        int i = this.Q;
        if (i == 1 && (quickCall = this.T) != null) {
            quickCall.A();
            this.T = null;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073d6", "0");
        } else if (i == 2 && (bVar = this.U) != null) {
            bVar.b();
            this.U = null;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073d7", "0");
        } else if (i == 3 && (copyOnWriteArrayList = this.bL) != null) {
            Iterator<com.xunmeng.pinduoduo.pdddiinterface.network.b> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073d8", "0");
            this.bL.clear();
        }
    }

    public void aR() {
        this.t++;
    }

    public int aS() {
        return this.w.addAndGet(1);
    }

    public void aT(int i) {
        int i2;
        if (this.x.containsKey(Integer.valueOf(i))) {
            i2 = p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.g(this.x, Integer.valueOf(i)));
        } else {
            i2 = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.J(this.x, Integer.valueOf(i), Integer.valueOf(i2 + 1));
    }

    public int aX() {
        return this.w.get();
    }

    public void af(QuickCall quickCall) {
        this.T = quickCall;
        this.Q = 1;
    }

    public void ag(com.xunmeng.pinduoduo.pdddiinterface.network.b bVar) {
        this.U = bVar;
        this.Q = 2;
    }

    public void ah() {
        int i = this.Q;
        if (i == 2) {
            this.U = null;
        } else if (i == 1) {
            this.T = null;
        }
    }

    public a av(String str, int i, boolean z, String str2) {
        this.f13821a = i;
        this.b = str;
        this.d = z;
        if (this.f && TextUtils.isEmpty(this.e) && !TextUtils.isEmpty(str2)) {
            this.e = str2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073dk\u0005\u0007%s", "0", com.xunmeng.pinduoduo.net_base.hera.a.b.a(str2));
        }
        return this;
    }

    public long bD(long j) {
        if (j > this.s) {
            this.s = j;
        }
        return this.s;
    }

    public boolean bh() {
        return !TextUtils.isEmpty(this.V);
    }

    public long bm(long j) {
        long j2 = this.P + j;
        this.P = j2;
        return j2;
    }

    public String toString() {
        return "UploadReq{networkEnvironment=" + this.f13821a + ", appId='" + this.b + "', isDebug=" + this.d + "', uploadType=" + this.c + "', uploadSize=" + this.r + "', needFillAccessToken=" + this.f + "', accessTokenValue='" + com.xunmeng.pinduoduo.net_base.hera.a.b.a(this.e) + "', accessTokenKey='" + this.g + "', filePath='" + this.i + "', bucketTag='" + this.j + "', mediaType='" + this.k + "', apiHost='" + this.m + "', uploadHost='" + this.n + "', maxRetryCount=" + this.u + ", bigPartMaxRetryCount=" + this.v + "', extraInfo=" + this.y + "', isCdnSign=" + this.z + "', isSignPrivate=" + this.A + "', isSupportMultiSet=" + this.H + "', isEnableAntiToken=" + this.N + "', speedLimitKB=" + this.B + "', enableVerify=" + this.C + "', business='" + this.E + "', headers=" + com.xunmeng.pinduoduo.net_base.hera.a.b.b(this.F) + '}';
    }

    public String aA() {
        return this.e;
    }

    public String aB() {
        return this.g;
    }

    public String aC() {
        return this.i;
    }

    public String aD() {
        return this.j;
    }

    public String aE() {
        return this.k;
    }

    public String aH() {
        return this.l;
    }

    @Deprecated
    public String aI() {
        return this.m;
    }

    public String aJ() {
        return this.aa;
    }

    public boolean aK() {
        return this.Z;
    }

    public String aL() {
        return this.n;
    }

    public Map<String, String> aN() {
        return this.y;
    }

    public boolean aO() {
        return this.z;
    }

    public boolean aP() {
        return this.A;
    }

    public int aQ() {
        return this.t;
    }

    public Map<Integer, Integer> aU() {
        return this.x;
    }

    public int aV() {
        return this.u;
    }

    public int aW() {
        return this.v;
    }

    public String aY() {
        return this.o;
    }

    public C0601a ae() {
        return this.bO;
    }

    public boolean am() {
        return this.R;
    }

    public boolean an() {
        return this.bK;
    }

    public boolean ap() {
        return this.S;
    }

    public long ar() {
        return this.bM;
    }

    public boolean au() {
        return this.bN;
    }

    public int aw() {
        return this.f13821a;
    }

    public String ax() {
        return this.b;
    }

    public int ay() {
        return this.c;
    }

    public boolean az() {
        return this.d;
    }

    public long bA() {
        return this.M;
    }

    public Map<Integer, Long> bC() {
        return this.O;
    }

    public com.xunmeng.pinduoduo.common.upload.b.a bE() {
        return this.W;
    }

    public g bF() {
        return this.X;
    }

    public boolean bI() {
        return this.ab;
    }

    public boolean bJ() {
        return this.ac;
    }

    public boolean ba() {
        return this.p;
    }

    public String bc() {
        return this.q;
    }

    public long be() {
        return this.r;
    }

    public String bi() {
        return this.V;
    }

    public Long bj() {
        return this.B;
    }

    public boolean bk() {
        return this.C;
    }

    public String bl() {
        return this.h;
    }

    public boolean bp() {
        return this.ad;
    }

    public Map<String, String> br() {
        return this.F;
    }

    public String bs() {
        return this.D;
    }

    public boolean bt() {
        return this.H;
    }

    public String bu() {
        return this.I;
    }

    public boolean bv() {
        return this.N;
    }

    public int bx() {
        return this.K;
    }

    public long by() {
        return this.L;
    }

    public void aF(String str) {
        this.k = str;
    }

    public void aG(String str) {
        this.l = str;
    }

    public void aM(String str) {
        this.n = str;
    }

    public void aZ(String str) {
        this.o = str;
    }

    public void ao(boolean z) {
        this.bK = z;
    }

    public void aq(boolean z) {
        this.S = z;
    }

    public void as(long j) {
        this.bM = j;
    }

    public void at(boolean z) {
        this.bN = z;
    }

    public void bB(long j) {
        this.M = j;
    }

    public void bG(g gVar) {
        this.X = gVar;
    }

    public void bH(boolean z) {
        this.ab = z;
    }

    public void bb(boolean z) {
        this.p = z;
    }

    public void bd(String str) {
        this.q = str;
    }

    public void bf(long j) {
        this.r = j;
    }

    public void bg(String str) {
        this.e = str;
    }

    public void bn(i iVar) {
        this.J = iVar;
    }

    public void bo(k kVar) {
        this.Y = kVar;
    }

    public void bq(boolean z) {
        this.ad = z;
    }

    public void bw(int i) {
        this.K = i;
    }

    public void bz(long j) {
        this.L = j;
    }
}
