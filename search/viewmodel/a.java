package com.xunmeng.pinduoduo.search.viewmodel;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.search.entity.SearchDynamicViewEntity;
import com.xunmeng.pinduoduo.search.entity.SearchResponse;
import com.xunmeng.pinduoduo.search.entity.SpecialQuery;
import com.xunmeng.pinduoduo.search.entity.a;
import com.xunmeng.pinduoduo.search.entity.f;
import com.xunmeng.pinduoduo.search.entity.g;
import com.xunmeng.pinduoduo.search.entity.header.SearchDirectMallEntity;
import com.xunmeng.pinduoduo.search.entity.header.SearchStarMallAds;
import com.xunmeng.pinduoduo.search.entity.header.b;
import com.xunmeng.pinduoduo.search.entity.header.c;
import com.xunmeng.pinduoduo.search.entity.header.e;
import com.xunmeng.pinduoduo.search.entity.j;
import com.xunmeng.pinduoduo.search.entity.l;
import com.xunmeng.pinduoduo.search.entity.n;
import com.xunmeng.pinduoduo.search.entity.r;
import com.xunmeng.pinduoduo.search.entity.s;
import com.xunmeng.pinduoduo.search.s.o;
import com.xunmeng.pinduoduo.search.s.q;
import com.xunmeng.pinduoduo.search.s.z;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.app_search_common.viewmodel.a<com.xunmeng.pinduoduo.search.entity.b.a> {
    public static int h = 20;
    public static r i;
    private com.xunmeng.pinduoduo.app_dynamic_view.c.a aQ;
    private SearchStarMallAds.MallEntity aR;
    private SearchDirectMallEntity aS;
    private c aT;
    private s aU;
    private b aV;
    private e aW;
    private boolean aX;
    private a.C0825a bB;
    private g bC;
    private j bD;
    private JsonElement bE;
    private boolean bG;
    private boolean bH;
    private boolean bI;
    private List<n> bJ;
    private int bK;
    private String bL;
    private int bM;
    private long bN;
    private int bO;
    private com.xunmeng.pinduoduo.app_search_common.entity.c be;
    private int bf;
    private String bh;
    private String br;
    private int bv;
    private String bx;
    private List<l> by;
    private boolean bz;
    protected f j;
    private com.xunmeng.pinduoduo.search.b.c aY = new com.xunmeng.pinduoduo.search.b.c();
    private final List<com.xunmeng.pinduoduo.search.f.a> aZ = new ArrayList();
    private final List<Integer> ba = new ArrayList();
    private final List<com.xunmeng.pinduoduo.search.entity.b.a> bc = new ArrayList();
    @Deprecated
    private final List<Integer> bd = new ArrayList();
    private boolean bg = false;
    private boolean bi = false;
    private boolean bj = false;
    private int bk = -1;
    private boolean bl = false;
    private boolean bm = false;
    private int bn = Integer.MAX_VALUE;
    private int bo = Integer.MAX_VALUE;
    private int bp = Integer.MAX_VALUE;
    private int bq = Integer.MAX_VALUE;
    private List<Integer> bs = new ArrayList(3);
    private int bt = 0;
    private boolean bu = false;
    private int bw = 1;
    private boolean bA = true;
    private boolean bF = true;
    private com.xunmeng.pinduoduo.search.filter.g bb = new com.xunmeng.pinduoduo.search.filter.g();

    private void bQ(List<com.xunmeng.pinduoduo.search.entity.b.a> list) {
        if (list == null || !af()) {
            return;
        }
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i2++) {
            com.xunmeng.pinduoduo.search.entity.b.a aVar = (com.xunmeng.pinduoduo.search.entity.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2);
            if (aVar != null && aVar.k()) {
                this.bd.add(Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) + i2));
            }
        }
    }

    private void bR(int i2) {
        if (this.bn != Integer.MAX_VALUE && this.bk != -1 && this.bo != Integer.MAX_VALUE && this.bq != Integer.MAX_VALUE && this.bp != Integer.MAX_VALUE) {
            return;
        }
        while (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            int b = ((com.xunmeng.pinduoduo.search.entity.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i2)).b();
            if (b != 1) {
                if (b != 3) {
                    if (b != 6) {
                        if (b == 10 && this.bq == Integer.MAX_VALUE) {
                            this.bq = i2;
                            if (af()) {
                                this.bs.add(Integer.valueOf(this.bq));
                            }
                        }
                    } else if (this.bo == Integer.MAX_VALUE) {
                        this.bo = i2;
                        if (af()) {
                            this.bs.add(Integer.valueOf(this.bo));
                        }
                    }
                } else if (this.bn == Integer.MAX_VALUE) {
                    this.bn = i2;
                }
            } else if (this.bk == -1) {
                this.bk = i2;
                if (af()) {
                    this.bs.add(Integer.valueOf(this.bk));
                }
            }
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0206 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void bS(int r20, java.util.List<com.xunmeng.pinduoduo.search.entity.b.a> r21, com.xunmeng.pinduoduo.search.entity.SearchResponse r22) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.viewmodel.a.bS(int, java.util.List, com.xunmeng.pinduoduo.search.entity.SearchResponse):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int bT(java.util.List<java.lang.Integer> r7, int r8, java.util.List<com.xunmeng.pinduoduo.search.entity.b.a> r9, int r10, com.xunmeng.pinduoduo.search.entity.SearchResponse r11) {
        /*
            r6 = this;
            int r0 = r6.bo
            int r1 = r6.bq
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r2) goto L59
            boolean r1 = r6.bj
            if (r1 != 0) goto L59
            com.xunmeng.pinduoduo.search.filter.g r1 = r6.bb
            boolean r1 = r1.ac()
            if (r1 == 0) goto L59
            boolean r1 = r9.isEmpty()
            r3 = 10
            if (r1 == 0) goto L36
            com.xunmeng.pinduoduo.search.entity.b.a r1 = new com.xunmeng.pinduoduo.search.entity.b.a
            r1.<init>()
            int r4 = r6.bq
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1.c(r3, r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            r7.add(r3)
            r9.add(r1)
            goto L59
        L36:
            boolean r1 = r6.bm
            int r1 = com.xunmeng.pinduoduo.search.s.q.d(r9, r10, r1)
            if (r1 < 0) goto L5a
            com.xunmeng.pinduoduo.search.entity.b.a r4 = new com.xunmeng.pinduoduo.search.entity.b.a
            r4.<init>()
            int r5 = r6.bq
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.c(r3, r5)
            com.xunmeng.pinduoduo.aop_defensor.l.C(r9, r1, r4)
            int r3 = r8 + r1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r7.add(r3)
            goto L5a
        L59:
            r1 = -1
        L5a:
            int r7 = r6.bo
            if (r7 != r2) goto L85
            if (r1 < 0) goto L63
            int r1 = r1 + 1
            goto L69
        L63:
            boolean r7 = r6.bm
            int r1 = com.xunmeng.pinduoduo.search.s.q.d(r9, r10, r7)
        L69:
            if (r1 < 0) goto L85
            int r0 = r8 + r1
            com.xunmeng.pinduoduo.search.entity.b.a r7 = new com.xunmeng.pinduoduo.search.entity.b.a
            r7.<init>()
            r10 = 6
            int r3 = r6.bo
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r7.c(r10, r3)
            com.xunmeng.pinduoduo.aop_defensor.l.C(r9, r1, r7)
            java.lang.String r7 = r11.getRecListTitle()
            r6.br = r7
        L85:
            if (r0 >= r8) goto L88
            return r2
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.viewmodel.a.bT(java.util.List, int, java.util.List, int, com.xunmeng.pinduoduo.search.entity.SearchResponse):int");
    }

    private int bW(int i2) {
        if (this.bs.isEmpty()) {
            return 0;
        }
        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bs); i3++) {
            Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bs, i3);
            if (num != null && i2 < p.b(num)) {
                return i3;
            }
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.bs);
    }

    public void F(String str) {
        this.bh = str;
        this.bi = true;
    }

    public int H() {
        com.xunmeng.pinduoduo.app_search_common.entity.c cVar = this.be;
        if (cVar != null && cVar.f7787a > 0.0f) {
            return (int) (this.be.f7787a * this.bf);
        }
        if (this.bG) {
            return 2;
        }
        return 0;
    }

    public boolean K() {
        if (this.bq != Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public boolean L() {
        return !this.bs.isEmpty();
    }

    public int M() {
        return p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bs, 0));
    }

    public int P(com.xunmeng.pinduoduo.search.entity.b.a aVar) {
        if (aVar == null) {
            return -1;
        }
        return this.bc.indexOf(aVar);
    }

    public int Q(int i2, int i3) {
        int binarySearch = Arrays.binarySearch(this.ba.toArray(new Integer[0]), Integer.valueOf(i2));
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        return i3 + binarySearch;
    }

    public com.xunmeng.pinduoduo.search.entity.b.a R(int i2) {
        if (i2 >= 0 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bc)) {
            return (com.xunmeng.pinduoduo.search.entity.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bc, i2);
        }
        return null;
    }

    public void S(int i2) {
        if (i2 >= 0 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bc)) {
            List<com.xunmeng.pinduoduo.search.entity.b.a> list = this.bc;
            list.subList(i2, com.xunmeng.pinduoduo.aop_defensor.l.u(list)).clear();
            for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bd); i3++) {
                Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bd, i3);
                if (num != null && p.b(num) >= i2) {
                    List<Integer> list2 = this.bd;
                    list2.subList(i3, com.xunmeng.pinduoduo.aop_defensor.l.u(list2)).clear();
                    return;
                }
            }
        }
    }

    public void T() {
        this.aZ.clear();
    }

    public int U() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.bc);
    }

    public boolean W() {
        if (this.bo != Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public int aC(int i2) {
        if (this.bd.isEmpty()) {
            return 0;
        }
        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bd); i3++) {
            Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bd, i3);
            if (num != null && i2 < p.b(num)) {
                return i3;
            }
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.bd);
    }

    public void aF(com.xunmeng.pinduoduo.search.entity.b.a aVar) {
        this.bc.remove(aVar);
    }

    public boolean aH() {
        List<n> list = this.bJ;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean aP() {
        if ((this.bN & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean ae() {
        if (this.bv == 1) {
            return true;
        }
        return false;
    }

    public boolean af() {
        if (this.bv == 0) {
            return true;
        }
        return false;
    }

    public boolean ag() {
        if (this.bv == 2) {
            return true;
        }
        return false;
    }

    public String am() {
        if (TextUtils.isEmpty(this.br)) {
            return ImString.get(R.string.app_search_brand_rec_goods_default_title);
        }
        return this.br;
    }

    public int aq() {
        if (!this.aX) {
            return 4;
        }
        f fVar = this.j;
        if (fVar == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(fVar.b());
    }

    public int av(int i2) {
        f.a aVar;
        SearchDynamicViewEntity b;
        f fVar = this.j;
        if (fVar != null && !fVar.b().isEmpty()) {
            List<f.a> b2 = this.j.b();
            if (i2 < 0 || i2 >= com.xunmeng.pinduoduo.aop_defensor.l.u(b2) || (aVar = (f.a) com.xunmeng.pinduoduo.aop_defensor.l.y(b2, i2)) == null) {
                return 9997;
            }
            int c = aVar.c();
            if (c != 4) {
                if (c != 5) {
                    if (c != 13) {
                        if (c != 15) {
                            if (c != 18) {
                                if (c == 101) {
                                    return 170;
                                }
                                if (c != 102) {
                                    switch (c) {
                                        case 7:
                                        case 8:
                                        case 9:
                                            SearchDirectMallEntity searchDirectMallEntity = this.aS;
                                            if (searchDirectMallEntity != null) {
                                                if (searchDirectMallEntity.isTalentStationType()) {
                                                    return 140;
                                                }
                                                return ErrorCode.EVENT_TRANSFER_ERROR;
                                            }
                                            break;
                                        case 10:
                                            if (this.aT != null) {
                                                return 107;
                                            }
                                            break;
                                        case 11:
                                            if (this.aV != null) {
                                                return 113;
                                            }
                                            break;
                                        default:
                                            return 9997;
                                    }
                                } else {
                                    return 171;
                                }
                            } else if (this.aQ == null || (b = aVar.b()) == null) {
                                return 170;
                            } else {
                                return this.aQ.c(b.getPackageName());
                            }
                        } else {
                            return 179;
                        }
                    } else if (s.i(this.aU)) {
                        return 153;
                    } else {
                        if (this.aU != null) {
                            return 149;
                        }
                    }
                } else {
                    SearchStarMallAds.MallEntity mallEntity = this.aR;
                    if (mallEntity != null) {
                        if (!mallEntity.isSuperStyle()) {
                            return 102;
                        }
                        return 116;
                    }
                }
            } else if (this.aW != null) {
                this.bO = i2;
                return 162;
            }
        }
        return 9997;
    }

    public void l(r rVar, SearchResponse searchResponse) {
        boolean z;
        if (searchResponse != null && rVar.l() == 1) {
            this.bx = searchResponse.getRecQuery();
            this.by = searchResponse.getRecommendQueryList();
            this.bl = searchResponse.is_black();
            this.bm = searchResponse.isHitNewQueryScene();
            this.bt = searchResponse.getQueryMode();
            this.bK = searchResponse.getMinPriceRefreshAb();
            int i2 = 0;
            if (this.bt == 1) {
                z = true;
            } else {
                z = false;
            }
            this.bj = z;
            if (!searchResponse.getHeaderTipItems().isEmpty()) {
                this.bC = (g) com.xunmeng.pinduoduo.aop_defensor.l.y(searchResponse.getHeaderTipItems(), 0);
            } else {
                this.bC = null;
            }
            JsonElement p_search = searchResponse.getP_search();
            this.bE = p_search;
            this.bb.az(p_search);
            this.bw = 0;
            if (this.bj) {
                if (!this.bl && this.bb.ac()) {
                    this.bw = 8;
                } else {
                    this.bw = 1;
                }
            } else if (!TextUtils.isEmpty(this.bx)) {
                this.bw = 4;
            }
            this.aY.a();
            if (this.bw == 0) {
                this.aY.b(searchResponse, this.bh);
            }
            this.aZ.clear();
            this.ba.clear();
            this.bd.clear();
            if (!this.bj) {
                i2 = searchResponse.getStyle();
            }
            ad(i2);
            this.be = searchResponse.getPreLoad();
            this.bk = -1;
            this.bc.clear();
            this.c.clear();
            this.bn = Integer.MAX_VALUE;
            this.bz = z.a(searchResponse);
            this.bo = Integer.MAX_VALUE;
            this.bq = Integer.MAX_VALUE;
            this.bp = Integer.MAX_VALUE;
            this.bs.clear();
            this.br = null;
            this.bb.aq(null);
            bP(searchResponse);
            z();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fd, code lost:
        if (((r2 - r3) % 2) == 1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ff, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0101, code lost:
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0118, code lost:
        if (((r2 - com.xunmeng.pinduoduo.aop_defensor.p.b((java.lang.Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(r3, com.xunmeng.pinduoduo.aop_defensor.l.u(r3) - 1))) % 2) == 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0134, code lost:
        if ((((r2 - r4) - java.lang.Math.max(r3 - aC(r4), 0)) % 2) == 0) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(boolean r10, java.lang.String r11, java.util.List<com.xunmeng.pinduoduo.search.entity.b.a> r12, com.xunmeng.pinduoduo.search.entity.SearchResponse r13) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.viewmodel.a.m(boolean, java.lang.String, java.util.List, com.xunmeng.pinduoduo.search.entity.SearchResponse):void");
    }

    public void n(List<com.xunmeng.pinduoduo.search.entity.b.a> list, boolean z) {
        int u;
        if (!z) {
            u = 0;
            f();
        } else {
            u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
        }
        this.c.addAll(list);
        o(this.c);
        bR(u);
    }

    public SearchDynamicViewEntity u(int i2) {
        f.a aVar;
        f fVar = this.j;
        if (fVar != null) {
            List<f.a> b = fVar.b();
            if (i2 >= 0 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(b) && (aVar = (f.a) com.xunmeng.pinduoduo.aop_defensor.l.y(b, i2)) != null && aVar.c() == 18) {
                return aVar.b();
            }
        }
        return null;
    }

    public boolean z() {
        boolean z;
        SearchStarMallAds.MallEntity mallEntity = this.aR;
        if (mallEntity != null && mallEntity.isSuperStyle()) {
            z = true;
        } else {
            z = false;
        }
        this.bu = z;
        return z;
    }

    private boolean bP(SearchResponse searchResponse) {
        this.aT = searchResponse.getActivityEntry();
        this.aU = searchResponse.getMallHintEntity();
        this.bD = searchResponse.getPhoneSellListEntity();
        SearchStarMallAds searchStarMallAds = searchResponse.getSearchStarMallAds();
        SearchStarMallAds.MallEntity starMallAdsEntity = searchResponse.getStarMallAdsEntity();
        if (starMallAdsEntity != null) {
            this.aR = starMallAdsEntity;
        } else if (q.b(searchStarMallAds)) {
            List<SearchStarMallAds.MallEntity> malls = searchStarMallAds.getMalls();
            if (malls != null && com.xunmeng.pinduoduo.aop_defensor.l.u(malls) > 0) {
                this.aR = (SearchStarMallAds.MallEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(malls, 0);
            }
        } else {
            this.aR = null;
        }
        SpecialQuery specialQuery = searchResponse.getSpecialQuery();
        if (o.a() && specialQuery != null && specialQuery.isShowRecharge()) {
            this.aV = b.a();
        }
        this.aS = q.a(searchResponse);
        this.aW = searchResponse.getRebuyRecResponse();
        if (this.aT == null) {
            return false;
        }
        return true;
    }

    private boolean bU(int i2) {
        if (((i2 - aC(i2)) - bW(i2)) % 2 == 0) {
            return true;
        }
        return false;
    }

    private void bV(List<f.a> list) {
        int c;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            f.a aVar = (f.a) V.next();
            if (aVar != null && (c = aVar.c()) != 102 && c != 101 && c > 18) {
                V.remove();
            }
        }
    }

    public void A(boolean z) {
        if (z()) {
            return;
        }
        this.bu = z;
    }

    public boolean N(int i2) {
        if (!L() || i2 <= p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bs, 0)) || !bU(i2)) {
            return false;
        }
        return true;
    }

    public void X() {
        this.bn = Integer.MAX_VALUE;
        this.bi = false;
        this.bc.clear();
        this.bF = true;
    }

    public int ar() {
        return aq() + 3;
    }

    public void as(SearchResponse searchResponse) {
        s sVar;
        f headerResponse = searchResponse.getHeaderResponse();
        this.j = headerResponse;
        if (headerResponse != null) {
            this.aX = headerResponse.a();
            List<f.a> b = this.j.b();
            bV(b);
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(b);
            if (u > 0) {
                boolean z = true;
                f.a aVar = (f.a) com.xunmeng.pinduoduo.aop_defensor.l.y(b, u - 1);
                if (aVar != null) {
                    int c = aVar.c();
                    if (c != 5 && c != 11 && c != 7 && c != 8 && c != 9 && c != 10 && c != 4 && c != 15 && (c != 13 || (sVar = this.aU) == null || sVar.d() != 1)) {
                        z = false;
                    }
                    if (z) {
                        f.a aVar2 = new f.a();
                        aVar2.d(102);
                        b.add(aVar2);
                    }
                }
            }
        }
    }

    public int aw() {
        if (p() != null) {
            if (p().isSuperStyle()) {
                return 116;
            }
            return 102;
        } else if (v() != null) {
            return 179;
        } else {
            if (q() != null) {
                return 113;
            }
            if (r() != null) {
                if (r().isTalentStationType()) {
                    return 140;
                }
                return ErrorCode.EVENT_TRANSFER_ERROR;
            } else if (u(0) != null) {
                return 183;
            } else {
                return 9997;
            }
        }
    }

    public int ax() {
        if (s() != null) {
            return 107;
        }
        return 9997;
    }

    public boolean ay() {
        if (aB()) {
            if (aq() == 0) {
                return false;
            }
        } else if (aw() == 9997 && ax() == 9997) {
            return false;
        }
        return true;
    }

    public void o(List<com.xunmeng.pinduoduo.search.entity.b.a> list) {
        if (!af()) {
            return;
        }
        int i2 = -1;
        this.bd.clear();
        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i3++) {
            com.xunmeng.pinduoduo.search.entity.b.a aVar = (com.xunmeng.pinduoduo.search.entity.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i3);
            if (aVar != null && aVar.f() != 1) {
                if (((i3 - i2) - 1) % 2 == 1) {
                    i2 = i3 - 1;
                    Collections.swap(list, i3, i2);
                } else {
                    i2 = i3;
                }
                if (aVar.k()) {
                    this.bd.add(Integer.valueOf(i2));
                }
            }
        }
    }

    public void C(boolean z) {
        this.bg = z;
    }

    public void G(int i2) {
        this.bf = i2;
    }

    public void aE(boolean z) {
        this.bH = z;
    }

    public void aG(List<n> list) {
        this.bJ = list;
    }

    public void aK(String str) {
        this.bL = str;
    }

    public void aN(int i2) {
        this.bM = i2;
    }

    public void aO(long j) {
        this.bN = j;
    }

    public void ad(int i2) {
        this.bv = i2;
    }

    public void ah(boolean z) {
        this.bz = z;
    }

    public void al(boolean z) {
        this.bA = z;
    }

    public void ap(a.C0825a c0825a) {
        this.bB = c0825a;
    }

    public void au(int i2) {
        this.bO = i2;
    }

    public void az(boolean z) {
        this.bF = z;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.viewmodel.a
    @Deprecated
    public int g(int i2) {
        return i2;
    }

    public void k(com.xunmeng.pinduoduo.app_dynamic_view.c.a aVar) {
        this.aQ = aVar;
    }

    public boolean B() {
        return this.bu;
    }

    public boolean D() {
        return this.bg;
    }

    public String E() {
        return this.bh;
    }

    public com.xunmeng.pinduoduo.search.b.c I() {
        return this.aY;
    }

    public com.xunmeng.pinduoduo.search.filter.g J() {
        return this.bb;
    }

    public boolean O() {
        return this.bi;
    }

    public int V() {
        return this.bo;
    }

    public int Y() {
        return this.bt;
    }

    public int Z() {
        return this.bw;
    }

    public boolean aA() {
        return this.bF;
    }

    public boolean aB() {
        return this.aX;
    }

    public boolean aD() {
        return this.bH;
    }

    public boolean aI() {
        return this.bI;
    }

    public JsonElement aJ() {
        return this.bE;
    }

    public String aL() {
        return this.bL;
    }

    public int aM() {
        return this.bM;
    }

    public String aa() {
        return this.bx;
    }

    public List<l> ab() {
        return this.by;
    }

    public int ac() {
        return this.bv;
    }

    public boolean ai() {
        return this.bz;
    }

    public boolean aj() {
        return this.bm;
    }

    public boolean ak() {
        return this.bA;
    }

    public g an() {
        return this.bC;
    }

    public a.C0825a ao() {
        return this.bB;
    }

    public int at() {
        return this.bO;
    }

    public SearchStarMallAds.MallEntity p() {
        return this.aR;
    }

    public b q() {
        return this.aV;
    }

    public SearchDirectMallEntity r() {
        return this.aS;
    }

    public c s() {
        return this.aT;
    }

    public s t() {
        return this.aU;
    }

    public j v() {
        return this.bD;
    }

    public e w() {
        return this.aW;
    }

    public boolean x() {
        return this.bl;
    }

    public boolean y() {
        return this.bj;
    }
}
