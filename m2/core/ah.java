package com.xunmeng.pinduoduo.m2.core;

import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.m2.core.BaseTValue;
import com.xunmeng.pinduoduo.m2.core.ak;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ah extends BaseTValue implements xmg.mobilebase.lego.a.c {
    public static List<WeakReference<ah>> aH;
    public static boolean aI;
    public static final ah as;
    public static final ah at;
    public static final ah au;
    public static final ah av;
    public static final ah aw;
    private static final Object[] bP;
    private static final Object[] bQ;
    public boolean aA;
    public double aB;
    public long aC;
    public String aD;
    public Object[] aE;
    public int aF;
    public boolean aG;
    public int aJ;
    public int ar;
    public boolean ax;
    public ah ay;
    public Object az;

    public <E> void bJ(E... eArr) {
        Object[] copyOf = Arrays.copyOf(eArr, eArr.length);
        this.aE = copyOf;
        this.aJ = copyOf.length;
    }

    public <T> T[] bL(T[] tArr) {
        int length = tArr.length;
        int i = this.aJ;
        if (length < i) {
            return (T[]) Arrays.copyOf(this.aE, i, tArr.getClass());
        }
        System.arraycopy(this.aE, 0, tArr, 0, i);
        int length2 = tArr.length;
        int i2 = this.aJ;
        if (length2 > i2) {
            tArr[i2] = null;
        }
        return tArr;
    }

    public boolean equals(Object obj) {
        double d;
        long j;
        if (this == obj) {
            return true;
        }
        if (obj instanceof ah) {
            ah ahVar = (ah) obj;
            if (!bU(ahVar)) {
                return false;
            }
            switch (this.aF) {
                case 1:
                    return ahVar.aA == this.aA;
                case 2:
                    String str = this.aD;
                    if (str == null) {
                        return ahVar.aD == null;
                    }
                    return str.equals(ahVar.aO());
                case 3:
                    if (ahVar.aF == 3) {
                        d = ahVar.aB;
                    } else {
                        d = ahVar.aC;
                    }
                    return this.aB == d;
                case 4:
                    if (ahVar.aF == 3) {
                        j = Double.valueOf(ahVar.aB).longValue();
                    } else {
                        j = ahVar.aC;
                    }
                    return ((double) this.aC) == ((double) j);
                case 5:
                    return this.aE == ahVar.aE && this.aJ == ahVar.aJ;
                case 6:
                    return f() == ahVar.f();
                case 7:
                    return true;
                case 8:
                    return ahVar.az == this.az;
                case 9:
                    return ahVar.az == this.az;
                case 10:
                    return true;
                case 11:
                    return ahVar.az == this.az;
            }
        }
        return false;
    }

    static {
        ah ahVar = new ah();
        as = ahVar;
        ahVar.aF = 10;
        ah ahVar2 = new ah();
        at = ahVar2;
        ahVar2.aF = 7;
        au = new ah(true);
        av = new ah(false);
        ah ahVar3 = new ah();
        aw = ahVar3;
        ahVar3.aF = 7;
        aH = new ArrayList();
        aI = false;
        bP = new Object[0];
        bQ = new Object[0];
    }

    public static ah aK(ah ahVar) {
        if (!ahVar.aG) {
            return bT(ahVar);
        }
        return ahVar;
    }

    public static void aL(ah ahVar, ah[] ahVarArr, int i) {
        if (ahVar.aG) {
            ahVarArr[i] = ahVar;
            return;
        }
        ah ahVar2 = ahVarArr[i];
        if (ahVar2.aG) {
            ahVarArr[i] = bS(ahVar);
        } else {
            bR(ahVar, ahVar2);
        }
    }

    public static ah aN(ah ahVar) {
        if (ahVar == aw) {
            return at;
        }
        return aK(ahVar);
    }

    public static ah aX(int i, String str, int i2, Object obj, ah ahVar, int i3) {
        ah ahVar2 = new ah();
        ahVar2.aF = 8;
        ahVar2.f17245a = ahVar;
        ak.a aVar = new ak.a();
        aVar.c = true;
        aVar.d = i;
        aVar.e = str;
        aVar.f = i2;
        aVar.g = obj;
        ahVar2.N("name", new ah(str));
        ahVar2.f().f = 3;
        ahVar2.N("length", new ah(i3));
        ahVar2.b.g = 3;
        ahVar2.az = aVar;
        return ahVar2;
    }

    public static ah aY(Object obj, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar = new ah();
        ahVar.aF = 9;
        ahVar.az = obj;
        ahVar.f17245a = fVar.i.r();
        return ahVar;
    }

    public static ah aZ() {
        ah ahVar = new ah();
        ahVar.aF = 6;
        ahVar.b = new BaseTValue.a();
        return ahVar;
    }

    public static HashMap<ah, ah> bG(ah ahVar) {
        HashMap<ah, ah> hashMap = new HashMap<>();
        if (ahVar == null) {
            return hashMap;
        }
        for (int i = 0; i < ahVar.aJ; i += 2) {
            Object[] objArr = ahVar.aE;
            hashMap.put((ah) objArr[i], (ah) objArr[i + 1]);
        }
        return hashMap;
    }

    private static void bR(ah ahVar, ah ahVar2) {
        int i = ahVar.aF;
        if (i != 3) {
            if (i == 4) {
                ahVar2.bD(ahVar.aC);
                return;
            }
            throw new IllegalStateException("只能对number左值类型的TValue对拷写入");
        }
        ahVar2.bE(ahVar.aB);
    }

    private static ah bS(ah ahVar) {
        int i = ahVar.aF;
        if (i != 3) {
            if (i == 4) {
                ah ahVar2 = new ah(ahVar.aC);
                ahVar2.aG = false;
                return ahVar2;
            }
            throw new IllegalStateException("只需对number类型的TValue做拷贝");
        }
        ah ahVar3 = new ah(ahVar.aB);
        ahVar3.aG = false;
        return ahVar3;
    }

    private static ah bT(ah ahVar) {
        int i = ahVar.aF;
        if (i != 3) {
            if (i == 4) {
                return new ah(ahVar.aC);
            }
            throw new IllegalStateException("只需对number类型的TValue做拷贝");
        }
        return new ah(ahVar.aB);
    }

    private boolean bU(ah ahVar) {
        if (this.aF == ahVar.aF) {
            return true;
        }
        if (bw() && ahVar.bw()) {
            return true;
        }
        return false;
    }

    public static ah ba(Map<ah, ah> map) {
        ah ahVar = new ah();
        ahVar.aF = 6;
        if (map != null) {
            ahVar.f().o(map);
        }
        return ahVar;
    }

    public static ah bb(com.xunmeng.el.v8.core.f fVar) {
        ah ahVar = new ah();
        ahVar.aF = 6;
        ahVar.f17245a = fVar.i.r();
        return ahVar;
    }

    public static ah bc(List<ah> list, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar = new ah();
        ahVar.aF = 6;
        if (list != null && list.size() % 2 == 0) {
            ahVar.b = new BaseTValue.a();
            for (int i = 0; i < list.size(); i += 2) {
                ahVar.f().m().put(o(list.get(i), fVar, false), list.get(i + 1));
            }
        } else {
            ahVar.b = new BaseTValue.a();
        }
        ahVar.f17245a = fVar.i.r();
        return ahVar;
    }

    public static ah bd(com.xunmeng.el.v8.core.f fVar) {
        ah ahVar = new ah();
        ahVar.aF = 5;
        ahVar.bI();
        ahVar.f17245a = fVar.i.o();
        return ahVar;
    }

    public static ah be(int i) {
        ah ahVar = new ah();
        ahVar.aF = 5;
        ahVar.bH(i);
        return ahVar;
    }

    public static ah bf(int i, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar = new ah();
        ahVar.aF = 5;
        ahVar.bH(i);
        ahVar.f17245a = fVar.i.o();
        return ahVar;
    }

    public static <E> ah bg(E[] eArr, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar = new ah();
        ahVar.aF = 5;
        ahVar.bJ(eArr);
        return ahVar;
    }

    public static ah bh(List<ah> list) {
        ah ahVar = new ah();
        ahVar.f();
        ahVar.aF = 5;
        if (list != null) {
            ahVar.bJ(list.toArray());
        } else {
            ahVar.bI();
        }
        return ahVar;
    }

    public static ah bi(String str, ah ahVar) {
        ah ahVar2 = new ah();
        ahVar2.aF = 11;
        ahVar2.az = new com.xunmeng.pinduoduo.m2.m2function.i(str);
        ahVar2.f17245a = ahVar;
        return ahVar2;
    }

    public static ah bj(String str, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar = new ah();
        ahVar.aF = 11;
        ahVar.az = new com.xunmeng.pinduoduo.m2.m2function.i(str);
        ahVar.f17245a = fVar.i.y();
        return ahVar;
    }

    public static ah bk() {
        ah ahVar = new ah();
        ahVar.aF = 7;
        return ahVar;
    }

    public static ah bl() {
        ah ahVar = new ah();
        ahVar.aF = 10;
        return ahVar;
    }

    public String aO() {
        String str = this.aD;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    @Deprecated
    public HashMap<ah, ah> aP() {
        HashMap<ah, ah> hashMap = new HashMap<>();
        if (f().m() != null) {
            for (Map.Entry<Object, ah> entry : f().m().entrySet()) {
                if (entry.getKey() instanceof String) {
                    hashMap.put(new ah((String) entry.getKey()), entry.getValue());
                } else if (entry.getKey() instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                    hashMap.put(new ah((com.xunmeng.pinduoduo.m2.m2function.i) entry.getKey()), entry.getValue());
                }
            }
        }
        return hashMap;
    }

    public boolean aS() {
        Object obj = this.az;
        if (obj == null) {
            return true;
        }
        return ((ak.a) obj).c;
    }

    public String aT() {
        return ((ak.a) this.az).e;
    }

    public int aU() {
        return ((ak.a) this.az).d;
    }

    public int aV() {
        return ((ak.a) this.az).f;
    }

    public Object aW() {
        return ((ak.a) this.az).g;
    }

    @Override // com.xunmeng.pinduoduo.m2.core.BaseTValue
    /* renamed from: bA */
    public ah y(com.xunmeng.el.v8.core.f fVar) {
        return ((ak.a) this.az).h(fVar, this);
    }

    public void bB(ah ahVar) {
        ((ak.a) this.az).j(ahVar);
    }

    public boolean bC() {
        switch (this.aF) {
            case 1:
            case 2:
            case 3:
            case 4:
                return false;
            case 5:
            case 6:
                return true;
            case 7:
                return false;
            case 8:
            case 9:
                return true;
            case 10:
            case 11:
                return false;
            default:
                throw new RuntimeException("unknown TValue type");
        }
    }

    public void bD(long j) {
        this.aC = j;
        this.aF = 4;
    }

    public void bE(double d) {
        this.aB = d;
        this.aF = 3;
    }

    public void bF(com.xunmeng.el.v8.core.f fVar) {
        if (this.f17245a == null) {
            int i = this.aF;
            if (i != 8) {
                if (i != 11) {
                    switch (i) {
                        case 1:
                            this.f17245a = fVar.af().k(fVar);
                            return;
                        case 2:
                            this.f17245a = fVar.af().m(fVar);
                            return;
                        case 3:
                        case 4:
                            this.f17245a = fVar.af().i(fVar);
                            return;
                        case 5:
                            this.f17245a = fVar.i.o();
                            return;
                        case 6:
                            switch (this.ar) {
                                case 18:
                                    this.f17245a = fVar.af().k(fVar);
                                    return;
                                case 19:
                                    this.f17245a = fVar.af().m(fVar);
                                    return;
                                case 20:
                                    this.f17245a = fVar.af().i(fVar);
                                    return;
                                default:
                                    return;
                            }
                        default:
                            return;
                    }
                }
                this.f17245a = fVar.i.y();
                return;
            }
            this.f17245a = fVar.i.s();
        }
    }

    public void bH(int i) {
        if (i > 0) {
            this.aE = new Object[i];
        } else {
            this.aE = bP;
        }
    }

    public void bI() {
        this.aE = bQ;
    }

    public void bK(int i) {
        if (this.aE == bQ) {
            i = Math.max(10, i);
        }
        Object[] objArr = this.aE;
        if (i > objArr.length) {
            int length = objArr.length;
            int i2 = length + (length >> 1);
            if (i2 < i) {
                i2 = i;
            }
            if (i2 > 2147483639) {
                if (i > 2147483639) {
                    i2 = Integer.MAX_VALUE;
                } else {
                    i2 = 2147483639;
                }
            }
            Object[] objArr2 = new Object[i2];
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
            this.aE = objArr2;
        }
    }

    public <E> void bM(E e) {
        bK(this.aJ + 1);
        Object[] objArr = this.aE;
        int i = this.aJ;
        this.aJ = i + 1;
        objArr[i] = e;
    }

    public <E> void bN(E e) {
        Object[] objArr = this.aE;
        int i = this.aJ;
        this.aJ = i + 1;
        objArr[i] = e;
    }

    public void bO(int i, int i2) {
        if (i2 >= i) {
            Object[] objArr = this.aE;
            System.arraycopy(objArr, i2, objArr, i, this.aJ - i2);
            int i3 = this.aJ - (i2 - i);
            for (int i4 = i3; i4 < this.aJ; i4++) {
                this.aE[i4] = null;
            }
            this.aJ = i3;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public boolean bq() {
        int i = this.aF;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 7 && i != 10) {
                            return true;
                        }
                        return false;
                    } else if (this.aC != 0) {
                        return true;
                    } else {
                        return false;
                    }
                } else if (!Double.isNaN(this.aB) && this.aB != 0.0d) {
                    return true;
                } else {
                    return false;
                }
            } else if (aO() != null && aO().length() != 0) {
                return true;
            } else {
                return false;
            }
        }
        return this.aA;
    }

    public double br() {
        int i = this.aF;
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    return 0.0d;
                }
                return this.aC;
            }
            return this.aB;
        } else if (!this.aA) {
            return 0.0d;
        } else {
            return 1.0d;
        }
    }

    public int bt() {
        long j;
        int i = this.aF;
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    j = this.aC;
                } else {
                    j = this.aC;
                }
                return (int) j;
            }
            return (int) this.aB;
        }
        return this.aA ? 1 : 0;
    }

    public long bu() {
        int i = this.aF;
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    return this.aC;
                }
                return this.aC;
            }
            return Double.valueOf(this.aB).longValue();
        } else if (this.aA) {
            return 1L;
        } else {
            return 0L;
        }
    }

    public String bv(Collection<Object[]> collection, String str) {
        int i;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            i = this.aJ;
            if (i2 >= i) {
                break;
            }
            ah ahVar = (ah) this.aE[i2];
            int i3 = ahVar.aF;
            if (i3 == 5) {
                if (collection.contains(ahVar.aE)) {
                    sb.append(str);
                } else {
                    collection.add(ahVar.aE);
                    sb.append(ahVar.bv(collection, str));
                    sb.append(str);
                }
            } else if (i3 != 7 && i3 != 10) {
                sb.append(ahVar.toString());
                sb.append(str);
            } else {
                sb.append(str);
            }
            i2++;
        }
        if (i > 0) {
            sb.delete(sb.length() - str.length(), sb.length());
        }
        return sb.toString();
    }

    public boolean bw() {
        int i = this.aF;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public boolean bx() {
        if (this.aF == 3 && Double.isNaN(this.aB)) {
            return true;
        }
        return false;
    }

    public boolean by() {
        int i = this.aF;
        if (i == 4) {
            return true;
        }
        if (i != 3) {
            return false;
        }
        double d = this.aB;
        if (d == ((int) d)) {
            return true;
        }
        return false;
    }

    public Parser.Node bz() {
        Parser.Node node = new Parser.Node();
        node.t = this.aF;
        switch (this.aF) {
            case 1:
                node.m = this.aA;
                break;
            case 2:
                node.setString(aO());
                break;
            case 3:
                node.n = this.aB;
                node.o = (long) this.aB;
                break;
            case 4:
                node.o = this.aC;
                node.n = this.aC;
                break;
            case 5:
                node.q = new ArrayList();
                node.r = new ArrayList();
                if (this.aE != null) {
                    for (int i = 0; i < this.aJ; i++) {
                        ah ahVar = (ah) this.aE[i];
                        node.q.add(ahVar.bz());
                        node.r.add(ahVar.bz());
                    }
                    break;
                }
                break;
            case 6:
                node.s = new HashMap<>();
                if (f().m() != null) {
                    for (Map.Entry<Object, ah> entry : f().m().entrySet()) {
                        node.s.put(new Parser.Node((String) entry.getKey()), entry.getValue().bz());
                    }
                    break;
                }
                break;
            default:
                node.l = this.az;
                break;
        }
        return node;
    }

    public int hashCode() {
        ah ahVar;
        switch (this.aF) {
            case 1:
                if (this.aA) {
                    ahVar = au;
                } else {
                    ahVar = av;
                }
                return System.identityHashCode(ahVar);
            case 2:
                return aO().hashCode();
            case 3:
                return Double.valueOf(this.aB).hashCode();
            case 4:
                return Double.valueOf(this.aC).hashCode();
            case 5:
                return Arrays.hashCode(this.aE);
            case 6:
            case 9:
                return f().hashCode();
            case 7:
                return System.identityHashCode(at);
            case 8:
                return this.az.hashCode();
            case 10:
                return System.identityHashCode(as);
            case 11:
                return this.az.hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.aF) {
            case 1:
                if (this.aA) {
                    return "true";
                }
                return "false";
            case 2:
                return aO();
            case 3:
                double d = this.aB;
                if (d % 1.0d == 0.0d) {
                    return String.valueOf((long) d);
                }
                return String.valueOf(d);
            case 4:
                return String.valueOf(this.aC);
            case 5:
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.aE);
                return bv(arrayList, ",");
            case 6:
                if (this.ar != 16) {
                    return "[object Object]";
                }
                return M2Error.g(this, null);
            case 7:
                return "undefined";
            case 8:
                if (aS()) {
                    return "nativeFuc:" + aT();
                }
                return com.xunmeng.pinduoduo.app_album.album.adapter.f.j;
            case 9:
                return "[object Object]";
            case 10:
                return "null";
            case 11:
                return ((com.xunmeng.pinduoduo.m2.m2function.i) this.az).toString();
            default:
                return super.toString();
        }
    }

    public ah() {
        this.aG = true;
    }

    public ah(double d) {
        this.aG = true;
        this.aF = 3;
        this.aB = d;
    }

    public ah(long j) {
        this.aG = true;
        this.aF = 4;
        this.aC = j;
    }

    public ah(com.xunmeng.pinduoduo.m2.m2function.i iVar) {
        this.aG = true;
        this.aF = 11;
        this.az = iVar;
    }

    public ah(Object obj) {
        this.aG = true;
        this.aF = 9;
        this.az = obj;
    }

    public ah(String str) {
        this.aG = true;
        this.aF = 2;
        this.aD = str;
    }

    public ah(boolean z) {
        this.aG = true;
        this.aF = 1;
        this.aA = z;
    }

    public ah(ah[] ahVarArr) {
        this.aG = true;
        this.aF = 5;
        bJ(ahVarArr);
        f();
    }

    public ah(ah[] ahVarArr, boolean z) {
        this.aG = true;
        this.aF = 5;
        bJ(ahVarArr);
        f();
    }

    public static ah aM(ah ahVar) {
        return aK(ahVar);
    }

    public Map<Object, ah> aQ() {
        return f().m();
    }

    public float bs() {
        return (float) br();
    }

    public void aR(String str) {
        this.aD = str;
    }

    public static ah bm() {
        return as;
    }

    public static ah bn() {
        return at;
    }

    public static ah bo() {
        return au;
    }

    public static ah bp() {
        return av;
    }
}
