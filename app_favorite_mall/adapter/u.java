package com.xunmeng.pinduoduo.app_favorite_mall.adapter;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.graphics.Rect;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.ClassicalRecTitleHolder;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener;
import com.xunmeng.android_ui.util.BottomRecPriceInfoTitan;
import com.xunmeng.android_ui.util.DoubleHolderDefaultHelper;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_favorite_mall.FavoriteMallNewArrivalFragment;
import com.xunmeng.pinduoduo.app_favorite_mall.apm.ArrivalApmViewModel;
import com.xunmeng.pinduoduo.app_favorite_mall.b.c;
import com.xunmeng.pinduoduo.app_favorite_mall.e.d;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.ArrivalLiveEntrance;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.ExtensionResponse;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavIconTag;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallsResponse;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.GlobalEmptyResponse;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.TabsInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.e;
import com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.ArrivalChildFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.entity.Coupon;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.utils.urlcompare.LangUtils;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.util.page_time.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class u extends BaseLoadingListAdapter implements BottomRecTitanPushListener, com.xunmeng.pinduoduo.app_favorite_mall.b.f, d.a, ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static final int f7324a = ScreenUtil.dip2px(3.0f);
    private com.xunmeng.pinduoduo.app_favorite_mall.entity.a aE;
    private ArrivalLiveEntrance aG;
    private FavoriteMallsResponse aH;
    private FavoriteMallsResponse aI;
    private FavoriteMallsResponse aJ;
    private com.xunmeng.pinduoduo.app_favorite_mall.entity.d aK;
    private com.xunmeng.pinduoduo.app_favorite_mall.entity.a.c aL;
    private com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b aM;
    private String aN;
    private String aO;
    private com.xunmeng.pinduoduo.app_favorite_mall.entity.v aP;
    private String aQ;
    private ExtensionResponse aR;
    private FavoriteMallsResponse aS;
    private GlobalEmptyResponse aT;
    private final PDDFragment aW;
    private final LayoutInflater aX;
    private JsonElement aY;
    private String aZ;
    public final ProductListView b;
    private View.OnClickListener bA;
    private boolean bB;
    private boolean bC;
    private RecyclerView.ItemDecoration bD;
    private List<TabsInfo> ba;
    private int bc;
    private String bd;
    private com.xunmeng.pinduoduo.app_favorite_mall.b.e bf;
    private com.xunmeng.pinduoduo.app_favorite_mall.b.e bg;
    private com.xunmeng.pinduoduo.app_favorite_mall.b.d bh;
    private final Set<String> bi;
    private String bj;
    private boolean bk;
    private WeakReference<PDDFragment> bl;
    private com.xunmeng.pinduoduo.app_favorite_mall.e.c bm;
    private BottomRecPriceInfoTitan bn;
    private IViewHolderLifecycle bu;
    private PDDTabChildFragment bv;
    private String bw;
    private ProductListView bx;
    private RecyclerView.ViewHolder by;
    private com.xunmeng.pinduoduo.app_favorite_mall.c.c.b bz;
    public boolean d;
    public Context e;
    public final ArrivalApmViewModel f;
    protected c.a g;
    ArrivalChildFragment h;
    private List<FavoriteMallInfo> aC = new ArrayList();
    private List<FavoriteMallInfo> aD = new ArrayList();
    private List<FavoriteMallInfo> aF = new ArrayList();
    private final List<Goods> aU = new ArrayList();
    private final com.xunmeng.pinduoduo.app_favorite_mall.entity.p aV = com.xunmeng.pinduoduo.app_favorite_mall.entity.p.f();
    public boolean c = false;
    private boolean bb = false;
    private final Set<String> be = new HashSet();
    private boolean bo = false;
    private int bp = -1;
    private ItemFlex bq = new ItemFlex();
    private boolean br = com.xunmeng.pinduoduo.app_favorite_mall.f.p.e();
    private final List<Runnable> bs = new ArrayList();
    private final com.xunmeng.pinduoduo.app_favorite_mall.e.d bt = new com.xunmeng.pinduoduo.app_favorite_mall.e.d(this);

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
        r4 = r4.getPriceInfo();
        r7 = r6.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
        if (r5 != 2) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
        r6.d(com.xunmeng.pinduoduo.util.ImString.getString((int) xmg.mobilebase.kenit.loader.R.string.app_favorite_mall_price_after_coupon));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
        if (android.text.TextUtils.equals(r7, com.xunmeng.pinduoduo.util.ImString.getString((int) xmg.mobilebase.kenit.loader.R.string.app_favorite_mall_price_after_coupon)) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
        r6.d(com.pushsdk.a.d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0090, code lost:
        if (r5 != 1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
        r6.e((long) (com.xunmeng.pinduoduo.basekit.commonutil.b.d(r4) * 100.0d));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a1, code lost:
        com.tencent.mars.xlog.PLog.logI("NewArrivalAdapter", "NewArrivalAdapter updatePriceAfterCoupon: " + com.xunmeng.pinduoduo.aop_defensor.l.s(r4), "0");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void cf(java.util.Map<java.lang.String, com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo> r12, java.util.List<com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo> r13) {
        /*
            r11 = this;
            r0 = 0
        L1:
            int r1 = com.xunmeng.pinduoduo.aop_defensor.l.u(r13)
            if (r0 >= r1) goto Ld4
            java.lang.Object r1 = com.xunmeng.pinduoduo.aop_defensor.l.y(r13, r0)
            com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo r1 = (com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo) r1
            if (r1 == 0) goto Ld0
            java.util.List r2 = r1.getGoodsList()
            java.util.Iterator r2 = com.xunmeng.pinduoduo.aop_defensor.l.V(r2)
        L17:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lc2
            java.lang.Object r3 = r2.next()
            com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo$Goods r3 = (com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo.Goods) r3
            if (r3 == 0) goto L17
            java.lang.String r4 = r3.getGoodsId()
            boolean r4 = r12.containsKey(r4)
            if (r4 == 0) goto L17
            java.lang.String r4 = r3.getGoodsId()
            java.lang.Object r4 = com.xunmeng.pinduoduo.aop_defensor.l.h(r12, r4)
            com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo r4 = (com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo) r4
            if (r4 == 0) goto L17
            int r5 = r4.getPriceType()
            r3.setPriceType(r5)
            java.lang.String r6 = r4.getPriceInfo()
            r3.setPriceInfo(r6)
            com.xunmeng.pinduoduo.app_favorite_mall.entity.s r6 = r3.getPriceSection()
            com.xunmeng.pinduoduo.app_favorite_mall.entity.t r7 = r3.getPromotionInfo()
            r8 = 1
            if (r7 == 0) goto L69
            int r9 = r7.b()
            if (r9 == r8) goto L62
            int r9 = r7.b()
            r10 = 300(0x12c, float:4.2E-43)
            if (r9 != r10) goto L69
        L62:
            int r7 = r7.c()
            if (r7 != 0) goto L69
            goto L17
        L69:
            if (r6 == 0) goto Lbd
            java.lang.String r4 = r4.getPriceInfo()
            java.lang.String r7 = r6.a()
            r9 = 2
            r10 = 2131755844(0x7f100344, float:1.9142579E38)
            if (r5 != r9) goto L81
            java.lang.String r7 = com.xunmeng.pinduoduo.util.ImString.getString(r10)
            r6.d(r7)
            goto L90
        L81:
            java.lang.String r9 = com.xunmeng.pinduoduo.util.ImString.getString(r10)
            boolean r7 = android.text.TextUtils.equals(r7, r9)
            if (r7 == 0) goto L90
            java.lang.String r7 = ""
            r6.d(r7)
        L90:
            if (r5 != r8) goto L93
            goto L17
        L93:
            double r4 = com.xunmeng.pinduoduo.basekit.commonutil.b.d(r4)     // Catch: java.lang.Exception -> La0
            r9 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r9
            long r4 = (long) r4     // Catch: java.lang.Exception -> La0
            r6.e(r4)     // Catch: java.lang.Exception -> La0
            goto Lbd
        La0:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "NewArrivalAdapter updatePriceAfterCoupon: "
            r5.append(r6)
            java.lang.String r4 = com.xunmeng.pinduoduo.aop_defensor.l.s(r4)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "NewArrivalAdapter"
            java.lang.String r6 = "0"
            com.tencent.mars.xlog.PLog.logI(r5, r4, r6)
        Lbd:
            r3.setPriceSrc(r8)
            goto L17
        Lc2:
            int r2 = r1.getHolderPosition()
            r3 = -1
            if (r2 == r3) goto Ld0
            int r1 = r1.getHolderPosition()
            r11.notifyItemChanged(r1)
        Ld0:
            int r0 = r0 + 1
            goto L1
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_favorite_mall.adapter.u.cf(java.util.Map, java.util.List):void");
    }

    public void I() {
        this.bC = false;
        G();
        removeViewHolderLifecycle(this.bu);
    }

    public void N(List<FavoriteMallInfo> list, com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar) {
        this.c = true;
        this.bB = false;
        this.bz = null;
        this.aJ = aVar.a();
        this.bk = false;
        this.aC.clear();
        this.be.clear();
        this.bp = -1;
        FavoriteMallsResponse favoriteMallsResponse = this.aJ;
        if (favoriteMallsResponse != null) {
            w(favoriteMallsResponse.getSegmentContent(), this.aJ.getSegmentPicUrl());
            this.aN = this.aJ.getSegmentContent();
            this.aQ = this.aJ.getReadFeedsContent();
            com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b newRecFeedEntranceInfo = this.aJ.getNewRecFeedEntranceInfo();
            this.aM = newRecFeedEntranceInfo;
            if (newRecFeedEntranceInfo == null) {
                this.aL = this.aJ.getRecFeedEntranceInfo();
            }
            this.bc = this.aJ.getNewFeedsNumber();
            this.bw = this.aJ.getNewFeedsContent();
            this.bp = this.aJ.getNewFeedsIdx();
            List<FavoriteMallInfo> list2 = this.aJ.getList();
            if (!list2.isEmpty()) {
                bG(list2);
                List<TabsInfo> list3 = this.ba;
                if (list3 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list3) > 1) {
                    this.aD.clear();
                    this.aD.addAll(list2);
                    this.aE = aVar;
                    this.aC.clear();
                } else {
                    this.aD.clear();
                    this.aC.addAll(list2);
                }
            }
        } else {
            this.aZ = null;
        }
        this.aF.clear();
        FavoriteMallsResponse favoriteMallsResponse2 = this.aS;
        if (favoriteMallsResponse2 != null) {
            this.bj = favoriteMallsResponse2.getSectionTitle();
            List<FavoriteMallInfo> list4 = this.aS.getList();
            if (!list4.isEmpty()) {
                this.aF.addAll(list4);
            }
        } else {
            this.bj = null;
        }
        this.f.f();
        com.xunmeng.pinduoduo.app_favorite_mall.f.ab.a(null, this.aC);
        if (com.xunmeng.pinduoduo.app_favorite_mall.f.p.s()) {
            FavoriteMallsResponse a2 = aVar.a();
            FavoriteMallsResponse l = aVar.l();
            if (a2 != null) {
                if (TextUtils.equals(a2.getMerchantTag(), "41047")) {
                    aj();
                }
            } else if (l != null && TextUtils.equals(l.getMerchantTag(), "41047")) {
                aj();
            }
        }
        notifyDataSetChanged();
    }

    public void j() {
        this.c = true;
    }

    public void k(com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar, boolean z) {
        this.c = true;
        this.bC = false;
        this.aG = aVar.j();
        this.aI = aVar.k();
        this.aH = aVar.m();
        this.aJ = aVar.a();
        this.aR = aVar.r();
        this.aS = aVar.l();
        this.aT = aVar.n();
        this.aY = aVar.d();
        this.aK = aVar.f();
        this.bk = z;
        this.ba = aVar.h();
        this.bo = ExtensionResponse.showNewLiveUI(this.aR);
        this.aC.clear();
        this.be.clear();
        this.aD.clear();
        this.aE = null;
        this.bp = -1;
        FavoriteMallsResponse favoriteMallsResponse = this.aJ;
        if (favoriteMallsResponse != null) {
            w(favoriteMallsResponse.getSegmentContent(), this.aJ.getSegmentPicUrl());
            this.aN = this.aJ.getSegmentContent();
            this.aQ = this.aJ.getReadFeedsContent();
            com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b newRecFeedEntranceInfo = this.aJ.getNewRecFeedEntranceInfo();
            this.aM = newRecFeedEntranceInfo;
            if (newRecFeedEntranceInfo == null) {
                this.aL = this.aJ.getRecFeedEntranceInfo();
            }
            this.aZ = this.aJ.getSectionTitle();
            this.bc = this.aJ.getNewFeedsNumber();
            this.bd = this.aJ.getNewFeedsContent();
            this.bp = this.aJ.getNewFeedsIdx();
            List<FavoriteMallInfo> list = this.aJ.getList();
            if (!list.isEmpty()) {
                bG(list);
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.ba) > 0) {
                    this.aD.clear();
                    this.aD.addAll(list);
                    com.xunmeng.pinduoduo.app_favorite_mall.f.ab.a(null, this.aD);
                    this.aE = aVar;
                    this.aC.clear();
                } else {
                    this.aD.clear();
                    this.aC.addAll(list);
                }
            }
        } else {
            this.aZ = null;
        }
        this.aF.clear();
        FavoriteMallsResponse favoriteMallsResponse2 = this.aS;
        if (favoriteMallsResponse2 != null) {
            this.bj = favoriteMallsResponse2.getSectionTitle();
            List<FavoriteMallInfo> list2 = this.aS.getList();
            if (!list2.isEmpty()) {
                this.aF.addAll(list2);
            }
        } else {
            this.bj = null;
        }
        this.f.f();
        com.xunmeng.pinduoduo.app_favorite_mall.f.ab.a(null, this.aC);
        notifyDataSetChanged();
    }

    private int bF(int i) {
        FavoriteMallInfo favoriteMallInfo;
        ItemFlex itemFlex = this.bq;
        int positionStart = i - itemFlex.getPositionStart(itemFlex.getItemViewType(i));
        if (positionStart >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC) && (favoriteMallInfo = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, positionStart)) != null) {
            favoriteMallInfo.setFeedsIdx(positionStart);
        }
        ItemFlex itemFlex2 = this.bq;
        return i - itemFlex2.getPositionStart(itemFlex2.getItemViewType(i));
    }

    private int bH(int i) {
        int i2 = this.bp;
        if (i2 < 0 || i >= i2) {
            return 0;
        }
        return 1;
    }

    private boolean bI(int i) {
        int i2 = this.bp;
        if (i2 > 0 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC) && this.bp == i) {
            return true;
        }
        return false;
    }

    private boolean bJ() {
        if (!TextUtils.isEmpty(this.bd) && !this.bb) {
            return true;
        }
        return false;
    }

    private boolean bK() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC) > 0) {
            return true;
        }
        return false;
    }

    private boolean bL() {
        FavoriteMallsResponse favoriteMallsResponse = this.aI;
        if (favoriteMallsResponse != null && com.xunmeng.pinduoduo.aop_defensor.l.u(favoriteMallsResponse.getList()) > 0) {
            return true;
        }
        return false;
    }

    private boolean bO() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.aF) > 0) {
            return true;
        }
        return false;
    }

    private boolean bP() {
        FavoriteMallsResponse favoriteMallsResponse = this.aI;
        if (favoriteMallsResponse != null && favoriteMallsResponse.getList().isEmpty()) {
            return true;
        }
        return false;
    }

    private boolean bQ() {
        FavoriteMallsResponse favoriteMallsResponse = this.aH;
        if (favoriteMallsResponse != null && TextUtils.isEmpty(favoriteMallsResponse.getSectionNavigateUrl())) {
            return true;
        }
        return false;
    }

    private boolean bR() {
        FavoriteMallsResponse favoriteMallsResponse = this.aJ;
        if (favoriteMallsResponse != null && favoriteMallsResponse.getList().isEmpty()) {
            return true;
        }
        return false;
    }

    private boolean bS() {
        GlobalEmptyResponse globalEmptyResponse = this.aT;
        if (globalEmptyResponse != null && globalEmptyResponse.getIsAllEmpty() == 1) {
            return true;
        }
        return false;
    }

    private String bT() {
        GlobalEmptyResponse globalEmptyResponse = this.aT;
        if (globalEmptyResponse != null) {
            return globalEmptyResponse.getSectionNoDataContent();
        }
        return null;
    }

    private String bU() {
        FavoriteMallsResponse favoriteMallsResponse = this.aJ;
        if (favoriteMallsResponse != null) {
            return favoriteMallsResponse.getSectionNoDataContent();
        }
        return null;
    }

    private String bV() {
        FavoriteMallsResponse favoriteMallsResponse = this.aJ;
        if (favoriteMallsResponse != null) {
            return favoriteMallsResponse.getSectionNoMoreDataContent();
        }
        return null;
    }

    private String bW() {
        FavoriteMallsResponse favoriteMallsResponse = this.aS;
        if (favoriteMallsResponse != null) {
            return favoriteMallsResponse.getSectionNoMoreDataContent();
        }
        return null;
    }

    private com.xunmeng.pinduoduo.app_favorite_mall.entity.v bX() {
        com.xunmeng.pinduoduo.app_favorite_mall.entity.v vVar = this.aP;
        if (vVar == null) {
            com.xunmeng.pinduoduo.app_favorite_mall.entity.v vVar2 = new com.xunmeng.pinduoduo.app_favorite_mall.entity.v(this.aN, this.aO);
            this.aP = vVar2;
            return vVar2;
        }
        return vVar;
    }

    private com.xunmeng.pinduoduo.app_favorite_mall.entity.a.a bZ() {
        com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b bVar = this.aM;
        if (bVar != null) {
            return bVar;
        }
        return this.aL;
    }

    private int ca() {
        return this.bq.getPositionStart(51);
    }

    private void cd() {
        PDDFragment pDDFragment = this.aW;
        if (!pDDFragment.isAdded()) {
            return;
        }
        if ((pDDFragment instanceof FavoriteMallNewArrivalFragment) && ((FavoriteMallNewArrivalFragment) pDDFragment).hasBecomeVisible()) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC); i++) {
            FavoriteMallInfo favoriteMallInfo = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, i);
            if (favoriteMallInfo != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(favoriteMallInfo.getGoodsList());
                while (V.hasNext()) {
                    FavoriteMallInfo.Goods goods = (FavoriteMallInfo.Goods) V.next();
                    if (goods != null) {
                        hashSet.add(goods.getGoodsId());
                    }
                }
            }
        }
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aF); i2++) {
            FavoriteMallInfo favoriteMallInfo2 = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aF, i2);
            if (favoriteMallInfo2 != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(favoriteMallInfo2.getGoodsList());
                while (V2.hasNext()) {
                    FavoriteMallInfo.Goods goods2 = (FavoriteMallInfo.Goods) V2.next();
                    if (goods2 != null) {
                        hashSet.add(goods2.getGoodsId());
                    }
                }
            }
        }
        if (hashSet.size() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("merchant_tag", 41047);
            jSONObject.put("goods_id_list", new JSONArray((Collection) hashSet));
            com.xunmeng.pinduoduo.app_favorite_mall.e.c cVar = this.bm;
            if (cVar != null) {
                cVar.c(pDDFragment.getTag(), jSONObject);
            }
        } catch (Exception e) {
            PLog.logI("NewArrivalAdapter", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }

    private void ce() {
        com.xunmeng.pinduoduo.app_favorite_mall.entity.d dVar;
        List<com.xunmeng.pinduoduo.app_favorite_mall.entity.c> f;
        if (com.xunmeng.pinduoduo.util.x.c(this.aW) && (dVar = this.aK) != null && (f = dVar.f()) != null && !f.isEmpty()) {
            JsonObject jsonObject = new JsonObject();
            com.google.gson.g gVar = new com.google.gson.g();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(f);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_favorite_mall.entity.c cVar = (com.xunmeng.pinduoduo.app_favorite_mall.entity.c) V.next();
                if (cVar != null) {
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("goods_id", cVar.j());
                    jsonObject2.add("back_info", cVar.o());
                    gVar.d(jsonObject2);
                }
            }
            jsonObject.add("goods_list", gVar);
            this.bt.b(this.aW.getTag(), jsonObject.toString());
        }
    }

    public int A() {
        return this.bq.getPositionStart(52);
    }

    public int B() {
        return this.bq.getPositionStart(31);
    }

    public void D(int i) {
        if (i >= 0 && i < getItemCount()) {
            notifyItemChanged(i, new a());
        }
    }

    public void E(String str, int i) {
        com.xunmeng.pinduoduo.app_favorite_mall.entity.u redPacketData;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aC);
        while (V.hasNext()) {
            FavoriteMallInfo favoriteMallInfo = (FavoriteMallInfo) V.next();
            if (TextUtils.equals(str, favoriteMallInfo.getFeedsId()) && (redPacketData = favoriteMallInfo.getRedPacketData()) != null) {
                redPacketData.l(false);
                if (i == 0) {
                    redPacketData.j(true);
                    com.xunmeng.pinduoduo.app_favorite_mall.f.g.c(this, str);
                } else if (i == 1) {
                    redPacketData.j(false);
                    com.xunmeng.pinduoduo.app_favorite_mall.f.g.e();
                } else if (i == 8) {
                    redPacketData.l(true);
                    redPacketData.j(false);
                    com.xunmeng.pinduoduo.app_favorite_mall.f.g.e();
                } else if (i == 9) {
                    redPacketData.j(false);
                }
                int positionStart = this.bq.getPositionStart(31) + favoriteMallInfo.getFeedsIdx();
                if (positionStart < getItemCount() && positionStart >= 0) {
                    notifyItemChanged(positionStart);
                }
            }
        }
    }

    public void F(String str, String str2) {
        com.xunmeng.pinduoduo.app_favorite_mall.entity.u redPacketData;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aC);
        while (V.hasNext()) {
            FavoriteMallInfo favoriteMallInfo = (FavoriteMallInfo) V.next();
            if (favoriteMallInfo != null && TextUtils.equals(str, favoriteMallInfo.getFeedsId()) && (redPacketData = favoriteMallInfo.getRedPacketData()) != null) {
                redPacketData.n(str2);
                int positionStart = this.bq.getPositionStart(31) + favoriteMallInfo.getFeedsIdx();
                if (positionStart < getItemCount() && positionStart >= 0) {
                    notifyItemChanged(positionStart);
                }
            }
        }
    }

    public void G() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.bs) > 0) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bs); i++) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks((Runnable) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bs, i));
            }
        }
    }

    public void H() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.bs) > 0) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bs); i++) {
                Runnable runnable = (Runnable) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bs, i);
                if (runnable instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.l) {
                    com.xunmeng.pinduoduo.app_favorite_mall.c.l lVar = (com.xunmeng.pinduoduo.app_favorite_mall.c.l) runnable;
                    if (this.b.getLayoutManager() != null) {
                        RecyclerView.LayoutManager layoutManager = this.b.getLayoutManager();
                        if ((layoutManager instanceof LinearLayoutManager) && lVar.getAdapterPosition() > -1 && com.xunmeng.pinduoduo.app_favorite_mall.widget.red_packet_view.f.a(this.b, (LinearLayoutManager) layoutManager, this, lVar.getAdapterPosition())) {
                            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(runnable);
                            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("NewArrivalAdapter#startRunnable", runnable, 3000L);
                        }
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.e.d.a
    public void J(e.a aVar) {
        com.xunmeng.pinduoduo.app_favorite_mall.entity.d dVar;
        if (!com.xunmeng.pinduoduo.util.x.c(this.aW) || aVar == null || (dVar = this.aK) == null) {
            return;
        }
        List<com.xunmeng.pinduoduo.app_favorite_mall.entity.c> f = dVar.f();
        List<com.xunmeng.pinduoduo.app_favorite_mall.entity.c> a2 = aVar.a();
        if (f != null && a2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(a2) <= 30) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(f);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_favorite_mall.entity.c cVar = (com.xunmeng.pinduoduo.app_favorite_mall.entity.c) V.next();
                if (cVar != null) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(a2);
                    while (true) {
                        if (!V2.hasNext()) {
                            break;
                        }
                        com.xunmeng.pinduoduo.app_favorite_mall.entity.c cVar2 = (com.xunmeng.pinduoduo.app_favorite_mall.entity.c) V2.next();
                        if (cVar2 != null && TextUtils.equals(cVar.j(), cVar2.j())) {
                            cVar.e(cVar2.h());
                            cVar.f(cVar2.m());
                            cVar.g(cVar2.o());
                            break;
                        }
                    }
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000724K", "0");
            this.aK.b(true);
            D(this.bq.getPositionStart(62));
        }
    }

    public void M(List<TabsInfo> list, c.a aVar) {
        this.ba = list;
        this.g = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int aA() {
        if (this.d && com.xunmeng.pinduoduo.aop_defensor.l.u(this.aU) > 0) {
            return 1;
        }
        return 0;
    }

    public GridLayoutManager.SpanSizeLookup ac() {
        return new GridLayoutManager.SpanSizeLookup() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.u.6
            @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                if (u.this.getItemViewType(i) == 52) {
                    return 1;
                }
                return 2;
            }
        };
    }

    public RecyclerView.ItemDecoration ad() {
        if (this.bD == null) {
            this.bD = new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.u.7
                @Override // android.support.v7.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                    int i;
                    int i2;
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                    if (u.this.getItemViewType(childAdapterPosition) == 52) {
                        if ((childAdapterPosition - u.this.A()) % 2 == 0) {
                            i2 = u.f7324a / 2;
                            i = 0;
                        } else {
                            i = u.f7324a / 2;
                            i2 = 0;
                        }
                        rect.set(i, u.f7324a, i2, 0);
                    }
                }
            };
        }
        return this.bD;
    }

    public void ae(String str) {
        if (this.aC.isEmpty()) {
            return;
        }
        com.xunmeng.pinduoduo.app_favorite_mall.f.ab.c(str, this.aC);
        com.xunmeng.pinduoduo.app_favorite_mall.f.ab.a(null, this.aC);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC) == 1 && ((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, 0)).enableShowFollowIcon()) {
            this.aC.clear();
        }
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.f
    public void ah(com.xunmeng.pinduoduo.app_favorite_mall.b.b bVar) {
        PDDFragment pDDFragment = this.bl.get();
        if (pDDFragment == null || !pDDFragment.isAdded()) {
            return;
        }
        Map<String, PriceInfo> a2 = bVar.a();
        if (com.xunmeng.pinduoduo.aop_defensor.l.M(a2) > 0) {
            cg(a2);
        } else if (pDDFragment instanceof FavoriteMallNewArrivalFragment) {
            ((FavoriteMallNewArrivalFragment) pDDFragment).onPullRefresh();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.f
    public void ai(int i) {
        PDDFragment pDDFragment = this.bl.get();
        if (pDDFragment != null && pDDFragment.isAdded() && (pDDFragment instanceof FavoriteMallNewArrivalFragment)) {
            ((FavoriteMallNewArrivalFragment) pDDFragment).onPullRefresh();
        }
    }

    public void aj() {
        this.bm = new com.xunmeng.pinduoduo.app_favorite_mall.e.c(this);
        if (this.bn == null) {
            BottomRecPriceInfoTitan bottomRecPriceInfoTitan = new BottomRecPriceInfoTitan(this);
            this.bn = bottomRecPriceInfoTitan;
            bottomRecPriceInfoTitan.d();
        }
    }

    public void ak() {
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan = this.bn;
        if (bottomRecPriceInfoTitan != null) {
            bottomRecPriceInfoTitan.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int al() {
        if (!this.d && bS() && this.c) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int am() {
        if (!this.d && v() && !getHasMorePage()) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int an() {
        if (!this.d && this.c) {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.aF);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int ao() {
        if (!this.d && !TextUtils.isEmpty(this.bj) && this.c) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int ap() {
        if (!this.d && bR() && this.c) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int aq() {
        if (!this.d && this.c) {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ar() {
        return !TextUtils.isEmpty(this.bw);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int as() {
        List<TabsInfo> list = this.ba;
        if ((list == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) <= 0) && !this.d && !TextUtils.isEmpty(this.aZ) && this.c) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int at() {
        if ((!this.d && bP()) || (bQ() && this.c)) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int au() {
        if (!this.d && bM() && this.c) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int av() {
        if (!this.d && bL() && this.c) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean aw() {
        List<TabsInfo> list;
        if (!this.d && (list = this.ba) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int ax() {
        if (!this.d && t() && this.c) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int ay() {
        if (!this.d && bN() && this.c) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int az() {
        if (this.d) {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.aU);
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        FavoriteMallInfo favoriteMallInfo;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType != 11) {
                    if (itemViewType != 31) {
                        if (itemViewType != 39) {
                            if (itemViewType != 111) {
                                if (itemViewType != 13) {
                                    if (itemViewType != 14) {
                                        if (itemViewType != 36) {
                                            if (itemViewType != 37) {
                                                if (itemViewType != 51) {
                                                    if (itemViewType != 52) {
                                                        if (itemViewType != 3311 && itemViewType != 3312) {
                                                            if (itemViewType != 3521 && itemViewType != 3522) {
                                                                switch (itemViewType) {
                                                                    case 61:
                                                                        break;
                                                                    case 62:
                                                                        arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.s("5836663", this.aW.getListId()));
                                                                        break;
                                                                    case 63:
                                                                        FavoriteMallInfo y = y(b);
                                                                        if (y != null && y.getConvertedMallInfo() != null) {
                                                                            arrayList.add(new l(y.getConvertedMallInfo(), this.aW.getListId(), this.e).a(b - ca()));
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        switch (itemViewType) {
                                                                            case 331:
                                                                                break;
                                                                            case 332:
                                                                                break;
                                                                            case 333:
                                                                                int bF = bF(b);
                                                                                arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.f(this.aW.getContext(), (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF), this.aW.getListId(), bF));
                                                                                break;
                                                                            default:
                                                                                switch (itemViewType) {
                                                                                    case 341:
                                                                                        int bF2 = bF(b);
                                                                                        if (bF2 < 0) {
                                                                                            continue;
                                                                                        } else if (bF2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC)) {
                                                                                            arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.a((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF2), bF2, this.aW.getListId()).c(1810494).d(this.aW.getContext()).e(bH(bF2)));
                                                                                            break;
                                                                                        } else {
                                                                                            break;
                                                                                        }
                                                                                    case 342:
                                                                                    case 343:
                                                                                        int bF3 = bF(b);
                                                                                        arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.w((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF3), this.aW.getListId(), bF3));
                                                                                        continue;
                                                                                }
                                                                        }
                                                                }
                                                            }
                                                        }
                                                        int bF4 = bF(b);
                                                        if (bF4 >= 0 && bF4 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC)) {
                                                            arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.h((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF4), bF4, this.aW.getListId()));
                                                        }
                                                    } else {
                                                        int bF5 = bF(b);
                                                        if (bF5 >= 0 && bF5 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aU)) {
                                                            arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.q((Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aU, bF5), bF5, this.aW.getListId()));
                                                        }
                                                    }
                                                }
                                                int bF6 = bF(b);
                                                if (bF6 >= 0 && bF6 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aF)) {
                                                    arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.r((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aF, bF6), bF6, this.aW.getListId()));
                                                }
                                            } else {
                                                int bF7 = bF(b);
                                                arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.m((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF7), this.aW.getListId(), bF7));
                                            }
                                        } else {
                                            int bF8 = bF(b);
                                            if (bF8 >= 0 && bF8 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC) && (favoriteMallInfo = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF8)) != null) {
                                                if (com.xunmeng.pinduoduo.aop_defensor.l.R("19", favoriteMallInfo.getViewElementType())) {
                                                    arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.o(favoriteMallInfo, this.aW.getListId(), this.aW.getContext()));
                                                } else {
                                                    arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.a((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF8), bF8, this.aW.getListId()).c(2099364).d(this.aW.getContext()).e(bH(bF8)));
                                                }
                                            }
                                        }
                                    } else {
                                        arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.g(1935790, this.aW.getListId()));
                                    }
                                } else {
                                    arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.i(com.pushsdk.a.d, this.aW.getListId()).a(this.aW.getContext()));
                                }
                            }
                        } else {
                            int bF9 = bF(b);
                            arrayList.add(new l((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF9), this.aW.getListId(), this.e).a(bF9));
                        }
                    }
                    int bF10 = bF(b);
                    if (bF10 >= 0 && bF10 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC)) {
                        arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.c((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF10), bF10, this.aW.getListId()));
                    }
                }
                arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.e(this.e, this.aG, this.aW.getListId()));
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.bq.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int itemViewType = this.bq.getItemViewType(i);
        if (itemViewType == 31) {
            int bF = bF(i);
            if (bF >= 0 && bF < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC)) {
                FavoriteMallInfo favoriteMallInfo = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF);
                String viewElementType = favoriteMallInfo.getViewElementType();
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(GalerieService.APPID_OTHERS, viewElementType)) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", favoriteMallInfo.getPublishSubjectType())) {
                        return 341;
                    }
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("2", favoriteMallInfo.getPublishSubjectType())) {
                        return 342;
                    }
                    if (!com.xunmeng.pinduoduo.aop_defensor.l.R(GalerieService.APPID_C, favoriteMallInfo.getPublishSubjectType())) {
                        return 34;
                    }
                    return 343;
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("8", viewElementType)) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", favoriteMallInfo.getPublishSubjectType())) {
                        if (FavoriteMallInfo.isLiveEnd(favoriteMallInfo)) {
                            if (com.xunmeng.pinduoduo.aop_defensor.l.u(favoriteMallInfo.getGoodsList()) == 1) {
                                return 3312;
                            }
                            return 3311;
                        }
                        return 331;
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(GalerieService.APPID_C, favoriteMallInfo.getPublishSubjectType())) {
                        return 333;
                    } else {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R("4", favoriteMallInfo.getPublishSubjectType())) {
                            return 335;
                        }
                        return 33;
                    }
                } else if (!com.xunmeng.pinduoduo.aop_defensor.l.R("17", viewElementType) && !com.xunmeng.pinduoduo.aop_defensor.l.R("19", viewElementType)) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("18", viewElementType)) {
                        return 37;
                    }
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("21", viewElementType)) {
                        return 61;
                    }
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("20", viewElementType)) {
                        return 39;
                    }
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("4", viewElementType)) {
                        return 64;
                    }
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("22", viewElementType)) {
                        return 65;
                    }
                    return itemViewType;
                } else {
                    return 36;
                }
            }
            return itemViewType;
        } else if (itemViewType == 11) {
            if (this.bo) {
                return 111;
            }
            return itemViewType;
        } else if (itemViewType == 51) {
            FavoriteMallInfo favoriteMallInfo2 = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aF, bF(i));
            if (favoriteMallInfo2 != null && favoriteMallInfo2.isRedPacket()) {
                return 63;
            }
            return itemViewType;
        } else {
            return itemViewType;
        }
    }

    public void i(String str) {
        FavoriteMallInfo.a attCp;
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.aF);
        for (int i = 0; i < u; i++) {
            FavoriteMallInfo favoriteMallInfo = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aF, i);
            if (favoriteMallInfo != null && (attCp = favoriteMallInfo.getAttCp()) != null && TextUtils.equals(attCp.a(), str)) {
                attCp.c(false);
                D(i + ca());
                return;
            }
        }
    }

    public void m(List<Goods> list, boolean z) {
        boolean z2;
        if (list == null) {
            return;
        }
        if (z) {
            this.aU.clear();
        }
        CollectionUtils.removeDuplicate(this.aU, list);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setHasMorePage(z2);
        this.aU.addAll(list);
        notifyDataSetChanged();
    }

    public int o() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(final RecyclerView.ViewHolder viewHolder, int i) {
        FavoriteMallInfo favoriteMallInfo;
        boolean bK;
        String bV;
        bE(viewHolder.itemView);
        if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.d) {
            if (this.aC.isEmpty()) {
                ((com.xunmeng.pinduoduo.app_favorite_mall.c.d) viewHolder).c(this.aZ);
            } else {
                ((com.xunmeng.pinduoduo.app_favorite_mall.c.d) viewHolder).b(this.aZ, (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, 0), 0, bX(), bZ(), bI(0), bJ(), this.bd, this.bc, bY());
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.q) {
            int bF = bF(i);
            ((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF)).setHolderPosition(viewHolder.getAdapterPosition());
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.q) viewHolder).a((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF), bF, bX(), bZ(), bI(bF), bJ(), this.bd, this.bc, bY());
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.p) {
            if (this.bk) {
                bK = bO();
            } else {
                bK = bK();
            }
            if (this.bk) {
                bV = bW();
            } else {
                bV = bV();
            }
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.p) viewHolder).b(bK, bV);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.a) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.a) viewHolder).b(bU(), this.aH, this.aS);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.j) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.j) viewHolder).b(bT(), this.aZ);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.o) {
            int bF2 = bF(i);
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.o) viewHolder).a((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF2), bF2, bX(), bZ(), bI(bF2), bJ(), this.bd, this.aW.getListId(), this.bc, bY());
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.c) {
            if (com.xunmeng.pinduoduo.app_favorite_mall.f.p.n() && this.f.m()) {
                com.xunmeng.pinduoduo.util.page_time.f.a(viewHolder.itemView, new f.a() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.u.3
                    @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                    public void b() {
                        u.this.f.j();
                    }
                });
            }
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.c) viewHolder).c(this.aH, this.bo);
            if (this.f.l()) {
                viewHolder.itemView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.u.4
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                        u.this.f.i();
                        viewHolder.itemView.removeOnLayoutChangeListener(this);
                    }
                });
                if (com.xunmeng.pinduoduo.app_favorite_mall.f.p.l()) {
                    viewHolder.itemView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.u.5
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public boolean onPreDraw() {
                            if (u.this.f != null && com.xunmeng.pinduoduo.app_apm_page.apm.a.d(com.xunmeng.pinduoduo.aop_defensor.l.q(viewHolder.itemView.getContext()))) {
                                u.this.f.k();
                            }
                            viewHolder.itemView.getViewTreeObserver().removeOnPreDrawListener(this);
                            return false;
                        }
                    });
                }
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.z) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.z) viewHolder).bindData(this.bj);
        } else if (DoubleHolderDefaultHelper.isDoubleColumnHolder(viewHolder)) {
            DoubleHolderDefaultHelper.bindDoubleProduct(viewHolder, i - A(), this.aU, true, false);
            viewHolder.itemView.setTag(Integer.valueOf(i));
            viewHolder.itemView.setOnClickListener(this.bA);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.aa) {
            int bF3 = bF(i);
            ((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aF, bF3)).setHolderPosition(viewHolder.getAdapterPosition());
            com.xunmeng.pinduoduo.app_favorite_mall.c.aa aaVar = (com.xunmeng.pinduoduo.app_favorite_mall.c.aa) viewHolder;
            aaVar.d((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aF, bF3), this.bg, this.bi, this.aY);
            aaVar.c(this.bh);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.k) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.k) viewHolder).d(this.aI, this.bk);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.a.b) {
            int bF4 = bF(i);
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.a.b) viewHolder).g((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF4), bF4, bX(), bZ(), bI(bF4), bJ(), this.bd, this.bc, bY());
        } else if (viewHolder instanceof ClassicalRecTitleHolder) {
            ((ClassicalRecTitleHolder) viewHolder).bindData(false);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.u) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.u) viewHolder).a(this.aV);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.s) {
            int bF5 = bF(i);
            ((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF5)).setHolderPosition(viewHolder.getAdapterPosition());
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.s) viewHolder).a((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF5), bF5, bX(), bZ(), bI(bF5), bJ(), this.bd, this.aW.getListId(), this.bc, bY());
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.l) {
            int bF6 = bF(i);
            if (viewHolder.getItemViewType() == 63) {
                favoriteMallInfo = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aF, bF6);
            } else {
                favoriteMallInfo = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF6);
            }
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.l) viewHolder).d(i, favoriteMallInfo, this.bf, bF6, bX(), bZ(), bI(bF6), bJ(), this.bd, this.aW.getListId(), this.bc, bY());
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.e) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.e) viewHolder).c(this.aK);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.c.d) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.c.d) viewHolder).i(this.aW, this.bl, this, this.b, this.ba, this.aE, this.aD, this.g);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.c.c) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.c.c) viewHolder).e(this, this.bw, this.bx);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        this.f.g();
        if ((viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.aa) && !list.isEmpty() && (com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0) instanceof a)) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.aa) viewHolder).h();
        } else if ((viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.l) && !list.isEmpty() && (com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0) instanceof a)) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.l) viewHolder).e();
        } else {
            super.onBindViewHolder(viewHolder, i, list);
        }
    }

    public boolean t() {
        FavoriteMallsResponse favoriteMallsResponse = this.aH;
        if (favoriteMallsResponse != null && !TextUtils.isEmpty(favoriteMallsResponse.getSectionNavigateUrl())) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        Iterator it;
        Integer num;
        String str;
        String str2;
        FavoriteMallInfo.Goods goods;
        if (list == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable != null) {
                if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.c) {
                    com.xunmeng.pinduoduo.app_favorite_mall.track.c cVar = (com.xunmeng.pinduoduo.app_favorite_mall.track.c) trackable;
                    FavoriteMallInfo favoriteMallInfo = (FavoriteMallInfo) cVar.t;
                    if (favoriteMallInfo != null) {
                        it = V;
                        if (favoriteMallInfo.isDisplayEntrance()) {
                            str = "goods_id";
                            EventTrackSafetyUtils.Builder appendSafely = com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).idx(cVar.f7452a).pageElSn(2283040).appendSafely("is_unread", (Object) Integer.valueOf(favoriteMallInfo.getUnreadValue())).appendSafely("publisher_id", favoriteMallInfo.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(favoriteMallInfo.getPublisherType())).appendSafely("mall_type", favoriteMallInfo.getMallShowType()).appendSafely("feeds_type", favoriteMallInfo.getFeedsType()).appendSafely("feeds_id", favoriteMallInfo.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(favoriteMallInfo.getFollowStatusInt())).appendSafely("p_rec", (Object) favoriteMallInfo.getPRec());
                            StringBuilder sb = new StringBuilder();
                            sb.append(com.pushsdk.a.d);
                            str2 = com.pushsdk.a.d;
                            sb.append(bH(cVar.f7452a));
                            appendSafely.appendSafely("this_update", sb.toString()).appendSafely("feeds_idx", (Object) Integer.valueOf(favoriteMallInfo.getFeedsIdx())).impr().track();
                        } else {
                            str = "goods_id";
                            str2 = com.pushsdk.a.d;
                        }
                        List<FavoriteMallInfo.Goods> goodsList = favoriteMallInfo.getGoodsList();
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList) > 0 && (goods = (FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(goodsList, 0)) != null) {
                            EventTrackSafetyUtils.Builder appendSafely2 = com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).idx(cVar.f7452a).pageElSn(96063).appendSafely("is_unread", (Object) Integer.valueOf(favoriteMallInfo.getUnreadValue())).appendSafely("publisher_id", favoriteMallInfo.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(favoriteMallInfo.getPublisherType())).appendSafely("mall_type", favoriteMallInfo.getMallShowType()).append(str, goods.getGoodsId()).appendSafely("feeds_type", favoriteMallInfo.getFeedsType()).appendSafely("feeds_id", favoriteMallInfo.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(favoriteMallInfo.getFollowStatusInt())).appendSafely("Prec", (Object) goods.getPRec()).appendSafely("p_rec", (Object) favoriteMallInfo.getPRec());
                            appendSafely2.appendSafely("this_update", str2 + bH(cVar.f7452a)).appendSafely("feeds_idx", (Object) Integer.valueOf(favoriteMallInfo.getFeedsIdx())).impr().track();
                        }
                        com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.aW.getContext()).pageElSn(96090).appendSafely("publisher_id", favoriteMallInfo.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(favoriteMallInfo.getPublisherType())).appendSafely("mall_type", favoriteMallInfo.getMallShowType()).appendSafely("feeds_type", favoriteMallInfo.getFeedsType()).appendSafely("feeds_idx", (Object) Integer.valueOf(favoriteMallInfo.getFeedsIdx())).impr().track();
                    }
                } else {
                    it = V;
                    if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.a) {
                        trackable.track();
                        FavoriteMallInfo favoriteMallInfo2 = (FavoriteMallInfo) ((com.xunmeng.pinduoduo.app_favorite_mall.track.a) trackable).t;
                        if (favoriteMallInfo2 != null && FavoriteMallInfo.isShowMore(favoriteMallInfo2)) {
                            com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).pageElSn(2099365).appendSafely("is_unread", (Object) Integer.valueOf(favoriteMallInfo2.getUnreadValue())).appendSafely("p_rec", (Object) favoriteMallInfo2.getPRec()).impr().track();
                        }
                    } else if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.h) {
                        com.xunmeng.pinduoduo.app_favorite_mall.track.h hVar = (com.xunmeng.pinduoduo.app_favorite_mall.track.h) trackable;
                        FavoriteMallInfo favoriteMallInfo3 = (FavoriteMallInfo) hVar.t;
                        if (favoriteMallInfo3 != null && !TextUtils.isEmpty(favoriteMallInfo3.getPublisherId())) {
                            EventTrackSafetyUtils.Builder appendSafely3 = com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).idx(hVar.f7456a).pageElSn(1364830).appendSafely("is_unread", (Object) Integer.valueOf(favoriteMallInfo3.getUnreadValue())).appendSafely("publisher_id", favoriteMallInfo3.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(favoriteMallInfo3.getPublisherType())).appendSafely("mall_type", favoriteMallInfo3.getMallShowType()).appendSafely("feeds_type", favoriteMallInfo3.getFeedsType());
                            appendSafely3.appendSafely("this_update", com.pushsdk.a.d + bH(hVar.f7456a)).appendSafely("feeds_idx", (Object) Integer.valueOf(favoriteMallInfo3.getFeedsIdx())).impr().track();
                            com.xunmeng.pinduoduo.app_favorite_mall.entity.o galleryItemEntity = favoriteMallInfo3.getGalleryItemEntity();
                            EventTrackSafetyUtils.Builder appendSafely4 = com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).idx(hVar.f7456a).pageElSn(1364831).appendSafely("is_unread", (Object) Integer.valueOf(favoriteMallInfo3.getUnreadValue()));
                            if (galleryItemEntity != null) {
                                num = Integer.valueOf(galleryItemEntity.g());
                            } else {
                                num = null;
                            }
                            appendSafely4.appendSafely("live_status", (Object) num).appendSafely("publisher_id", favoriteMallInfo3.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(favoriteMallInfo3.getPublisherType())).appendSafely("mall_type", favoriteMallInfo3.getMallShowType()).appendSafely("feeds_type", favoriteMallInfo3.getFeedsType()).impr().track();
                            cc(favoriteMallInfo3);
                        }
                    } else if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.r) {
                        com.xunmeng.pinduoduo.app_favorite_mall.track.r rVar = (com.xunmeng.pinduoduo.app_favorite_mall.track.r) trackable;
                        FavoriteMallInfo favoriteMallInfo4 = (FavoriteMallInfo) rVar.t;
                        if (favoriteMallInfo4 != null) {
                            if (favoriteMallInfo4.getRecCardType() == FavoriteMallInfo.j.b) {
                                com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).pageElSn(3200141).impr().track();
                            }
                            com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).idx(rVar.f7462a).pageElSn(601175).appendSafely("publisher_id", favoriteMallInfo4.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(favoriteMallInfo4.getPublisherType())).appendSafely("mall_type", favoriteMallInfo4.getMallShowType()).appendSafely("feeds_type", favoriteMallInfo4.getFeedsType()).appendSafely("rec_card_type", (Object) Integer.valueOf(favoriteMallInfo4.getRecCardType())).impr().track();
                            if (FavIconTag.validIconTag(favoriteMallInfo4.getLivingImageInfo())) {
                                com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).pageElSn(1982245).appendSafely("publisher_id", favoriteMallInfo4.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(favoriteMallInfo4.getPublisherType())).appendSafely("mall_type", favoriteMallInfo4.getMallShowType()).appendSafely("feeds_type", favoriteMallInfo4.getFeedsType()).impr().track();
                            }
                            com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).pageElSn(601174).appendSafely("rec_card_type", (Object) Integer.valueOf(favoriteMallInfo4.getRecCardType())).impr().track();
                            if (this.br && favoriteMallInfo4.getRecCardType() == FavoriteMallInfo.j.c) {
                                com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).pageElSn(3259727).impr().track();
                            }
                        }
                    } else if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.q) {
                        com.xunmeng.pinduoduo.app_favorite_mall.track.q qVar = (com.xunmeng.pinduoduo.app_favorite_mall.track.q) trackable;
                        Goods goods2 = (Goods) qVar.t;
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "1935868");
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", String.valueOf(qVar.a()));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", goods2.goods_id);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "list_id", qVar.listId);
                        NewEventTrackerUtils.appendTrans(hashMap, "ad", goods2.ad);
                        NewEventTrackerUtils.appendTrans(hashMap, "p_rec", goods2.p_rec);
                        NewEventTrackerUtils.appendTrans(hashMap, "p_search", goods2.p_search);
                        if (com.xunmeng.pinduoduo.util.c.b(goods2)) {
                            com.xunmeng.pinduoduo.app_favorite_mall.f.o.c(this.aW, EventStat.Event.GENERAL_IMPR_AD, hashMap);
                        } else {
                            com.xunmeng.pinduoduo.app_favorite_mall.f.o.c(this.aW, EventStat.Event.GENERAL_IMPR, hashMap);
                        }
                    } else if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.g) {
                        com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.e).click().pageElSn(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) ((com.xunmeng.pinduoduo.app_favorite_mall.track.g) trackable).t)).track();
                    } else if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.e) {
                        trackable.track();
                    } else if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.m) {
                        com.xunmeng.pinduoduo.app_favorite_mall.track.m mVar = (com.xunmeng.pinduoduo.app_favorite_mall.track.m) trackable;
                        if (mVar.t != 0) {
                            EventTrackSafetyUtils.Builder appendSafely5 = com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).pageElSn(2177983).appendSafely("is_unread", (Object) Integer.valueOf(((FavoriteMallInfo) mVar.t).getUnreadValue())).appendSafely("publisher_id", ((FavoriteMallInfo) mVar.t).getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(((FavoriteMallInfo) mVar.t).getPublisherType())).appendSafely("feeds_type", ((FavoriteMallInfo) mVar.t).getFeedsType()).appendSafely("feeds_id", ((FavoriteMallInfo) mVar.t).getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(((FavoriteMallInfo) mVar.t).getFollowStatusInt()));
                            appendSafely5.appendSafely("this_update", com.pushsdk.a.d + bH(mVar.f7459a)).appendTrans("p_rec", ((FavoriteMallInfo) mVar.t).getPRec()).appendSafely("feeds_idx", (Object) Integer.valueOf(((FavoriteMallInfo) mVar.t).getFeedsIdx())).impr().track();
                        }
                    } else if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.w) {
                        com.xunmeng.pinduoduo.app_favorite_mall.track.w wVar = (com.xunmeng.pinduoduo.app_favorite_mall.track.w) trackable;
                        FavoriteMallInfo favoriteMallInfo5 = (FavoriteMallInfo) wVar.t;
                        if (favoriteMallInfo5 != null) {
                            EventTrackSafetyUtils.Builder idx = com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).pageElSn(2283077).appendSafely("is_unread", (Object) Integer.valueOf(favoriteMallInfo5.getUnreadValue())).appendSafely("publisher_id", favoriteMallInfo5.getPublisherId()).appendSafely("publisher_subject_type", favoriteMallInfo5.getPublishSubjectType()).appendSafely("view_element_type", favoriteMallInfo5.getViewElementType()).appendSafely("feeds_type", favoriteMallInfo5.getFeedsType()).appendSafely("feeds_id", favoriteMallInfo5.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(favoriteMallInfo5.getFollowStatusInt())).idx(wVar.f7465a);
                            idx.appendSafely("this_update", com.pushsdk.a.d + bH(wVar.f7465a)).appendTrans("p_rec", favoriteMallInfo5.getPRec()).appendSafely("feeds_idx", (Object) Integer.valueOf(favoriteMallInfo5.getFeedsIdx())).impr().track();
                            EventTrackSafetyUtils.Builder idx2 = com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).pageElSn(2283078).appendSafely("is_unread", (Object) Integer.valueOf(favoriteMallInfo5.getUnreadValue())).appendSafely("publisher_id", favoriteMallInfo5.getPublisherId()).appendSafely("publisher_subject_type", favoriteMallInfo5.getPublishSubjectType()).appendSafely("view_element_type", favoriteMallInfo5.getViewElementType()).appendSafely("feeds_type", favoriteMallInfo5.getFeedsType()).appendSafely("feeds_id", favoriteMallInfo5.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(favoriteMallInfo5.getFollowStatusInt())).appendTrans("p_rec", favoriteMallInfo5.getPRec()).idx(wVar.f7465a);
                            idx2.appendSafely("this_update", com.pushsdk.a.d + bH(wVar.f7465a)).appendSafely("feeds_idx", (Object) Integer.valueOf(favoriteMallInfo5.getFeedsIdx())).impr().track();
                        }
                    } else if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.f) {
                        com.xunmeng.pinduoduo.app_favorite_mall.track.f fVar = (com.xunmeng.pinduoduo.app_favorite_mall.track.f) trackable;
                        FavoriteMallInfo favoriteMallInfo6 = (FavoriteMallInfo) fVar.t;
                        if (favoriteMallInfo6 != null) {
                            EventTrackSafetyUtils.Builder appendTrans = com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).pageElSn(2283077).appendSafely("is_unread", (Object) Integer.valueOf(favoriteMallInfo6.getUnreadValue())).appendSafely("publisher_id", favoriteMallInfo6.getPublisherId()).appendSafely("publisher_subject_type", favoriteMallInfo6.getPublishSubjectType()).appendSafely("view_element_type", favoriteMallInfo6.getViewElementType()).appendSafely("feeds_type", favoriteMallInfo6.getFeedsType()).appendSafely("feeds_id", favoriteMallInfo6.getFeedsId()).appendSafely("follow_status", (Object) Integer.valueOf(favoriteMallInfo6.getFollowStatusInt())).appendTrans("p_rec", favoriteMallInfo6.getPRec());
                            appendTrans.appendSafely("this_update", com.pushsdk.a.d + bH(fVar.f7455a)).appendSafely("feeds_idx", (Object) Integer.valueOf(favoriteMallInfo6.getFeedsIdx())).impr().track();
                            trackable.track();
                        }
                    } else if (trackable instanceof l) {
                        ((l) trackable).track();
                    } else if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.s) {
                        ((com.xunmeng.pinduoduo.app_favorite_mall.track.s) trackable).a(this.aW);
                    } else {
                        trackable.track();
                    }
                }
                V = it;
            }
        }
    }

    public boolean u() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.aU) > 0) {
            return true;
        }
        return false;
    }

    public void x(com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b bVar, com.xunmeng.pinduoduo.app_favorite_mall.entity.a.c cVar) {
        if (bVar != null) {
            this.aM = bVar;
        } else {
            this.aL = cVar;
        }
    }

    public u(ProductListView productListView, PDDFragment pDDFragment, com.xunmeng.pinduoduo.app_favorite_mall.b.e eVar, Set<String> set, com.xunmeng.pinduoduo.app_favorite_mall.b.d dVar, com.xunmeng.pinduoduo.app_favorite_mall.b.e eVar2) {
        this.bq.add(9999);
        this.bq.add(14, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.v
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.aB();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(41, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.w
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.aA();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(52, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.ae
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.az();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(11, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.af
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.ay();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(13, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.ag
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.ax();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(21, new ICondition(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.ah

            /* renamed from: a  reason: collision with root package name */
            private final u f7299a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f7299a.aw();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7299a = this;
            }
        });
        this.bq.add(12, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.ai
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.av();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(62, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.aj
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.au();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(10, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.ak
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.at();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(20, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.al
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.as();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(22, new ICondition(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.x

            /* renamed from: a  reason: collision with root package name */
            private final u f7331a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f7331a.ar();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7331a = this;
            }
        });
        this.bq.add(31, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.y
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.aq();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(30, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.z
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.ap();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(40, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.aa
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.ao();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(51, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.ab
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.an();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(60, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.ac
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.am();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(50, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.ad
            private final u b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.al();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.bq.add(9998, new ArrayList() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.NewArrivalAdapter$1
            @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                if (u.this.v() && !u.this.getHasMorePage()) {
                    return 0;
                }
                if (u.this.v() || u.this.d) {
                    return u.this.d ? u.this.u() ? 1 : 0 : u.this.c ? 1 : 0;
                }
                return 0;
            }
        });
        this.bA = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.u.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int b;
                Goods z;
                Object tag = view.getTag();
                if (!(tag instanceof Integer) || (z = u.this.z((b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag)))) == null) {
                    return;
                }
                String goodsId = z.getGoodsId();
                if (TextUtils.isEmpty(goodsId)) {
                    return;
                }
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "1935868");
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", goodsId);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", String.valueOf(b - u.this.A()));
                String b2 = com.xunmeng.android_ui.util.m.b(u.this.b, view);
                if (!TextUtils.isEmpty(b2)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tag_track_info", b2);
                }
                NewEventTrackerUtils.appendTrans(hashMap, "ad", z.ad);
                NewEventTrackerUtils.appendTrans(hashMap, "p_rec", z.p_rec);
                NewEventTrackerUtils.appendTrans(hashMap, "p_search", z.p_search);
                if (com.xunmeng.pinduoduo.util.c.b(z)) {
                    com.xunmeng.pinduoduo.app_favorite_mall.f.o.d(u.this.e, EventStat.Event.SEARCH_GOODS_CLICK_AD, hashMap);
                } else {
                    com.xunmeng.pinduoduo.app_favorite_mall.f.o.d(u.this.e, EventStat.Event.SEARCH_GOODS_CLICK, hashMap);
                }
                String str = z.link_url;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "?";
                    if (str.contains("?")) {
                        str2 = "&";
                    }
                    com.xunmeng.pinduoduo.router.e.a(u.this.e, RouterService.getInstance().url2ForwardProps(str.concat(str2).concat("&page_from=").concat("23")), hashMap);
                    return;
                }
                Postcard postcard = new Postcard();
                postcard.setPage_from("23").setGoods_id(goodsId);
                com.xunmeng.pinduoduo.router.e.p(u.this.e, goodsId, postcard, hashMap);
            }
        };
        this.bB = false;
        this.e = productListView.getContext();
        this.b = productListView;
        this.aW = pDDFragment;
        this.bl = new WeakReference<>(pDDFragment);
        this.aX = LayoutInflater.from(pDDFragment.getContext());
        this.bf = eVar2;
        this.bg = eVar;
        this.bh = dVar;
        this.bi = set;
        this.f = (ArrivalApmViewModel) ViewModelProviders.of((FragmentActivity) this.e).get(ArrivalApmViewModel.class);
        IViewHolderLifecycle iViewHolderLifecycle = new IViewHolderLifecycle() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.adapter.u.2
            @Override // com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle
            public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
                if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.l) {
                    ((com.xunmeng.pinduoduo.app_favorite_mall.c.l) viewHolder).l();
                }
            }

            @Override // com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle
            public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
                if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.l) {
                    ((com.xunmeng.pinduoduo.app_favorite_mall.c.l) viewHolder).k();
                }
            }

            @Override // com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle
            public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
                if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.l) {
                    ((com.xunmeng.pinduoduo.app_favorite_mall.c.l) viewHolder).k();
                }
            }
        };
        this.bu = iViewHolderLifecycle;
        addViewHolderLifecycle(iViewHolderLifecycle);
    }

    private void bE(View view) {
        if (view.getLayoutParams() instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) view.getLayoutParams()).c(true);
        }
    }

    private void bG(Collection<FavoriteMallInfo> collection) {
        Iterator<FavoriteMallInfo> it = collection.iterator();
        while (it.hasNext()) {
            FavoriteMallInfo next = it.next();
            if (next != null && !TextUtils.isEmpty(next.getPublisherId())) {
                String str = next.getPublisherId() + DateUtil.formatDate(next.datePt) + next.getViewElementType() + next.getPublishSubjectType() + next.getFeedsId();
                if (this.be.contains(str)) {
                    it.remove();
                }
                this.be.add(str);
            } else {
                it.remove();
            }
        }
    }

    private boolean bM() {
        com.xunmeng.pinduoduo.app_favorite_mall.entity.d dVar;
        List<com.xunmeng.pinduoduo.app_favorite_mall.entity.c> f;
        if (!com.xunmeng.pinduoduo.app_favorite_mall.f.p.k() || (dVar = this.aK) == null || (f = dVar.f()) == null || f.isEmpty()) {
            return false;
        }
        return true;
    }

    private void cb() {
        notifyItemChanged(getItemCount() - 1);
    }

    private void cc(FavoriteMallInfo favoriteMallInfo) {
        if (FavoriteMallInfo.isLiveEnd(favoriteMallInfo)) {
            com.xunmeng.pinduoduo.app_favorite_mall.f.o.a(this.aW).pageElSn(2287907).appendSafely("p_rec", (Object) favoriteMallInfo.getPRec()).appendSafely("is_unread", (Object) Integer.valueOf(favoriteMallInfo.getUnreadValue())).appendSafely("publisher_id", favoriteMallInfo.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(favoriteMallInfo.getPublisherType())).appendSafely("mall_type", favoriteMallInfo.getMallShowType()).appendSafely("goods_cnt", (Object) Integer.valueOf(Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(favoriteMallInfo.getGoodsList()), 3))).appendSafely("feeds_type", favoriteMallInfo.getFeedsType()).impr().track();
        }
    }

    private void cg(Map<String, PriceInfo> map) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.M(map) > 0) {
            cf(map, this.aC);
            cf(map, this.aF);
        }
    }

    public void C(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aF);
        boolean z2 = false;
        int i = 0;
        while (true) {
            if (!V.hasNext()) {
                break;
            }
            FavoriteMallInfo favoriteMallInfo = (FavoriteMallInfo) V.next();
            if (favoriteMallInfo != null) {
                boolean isRedPacket = favoriteMallInfo.isRedPacket();
                if (isRedPacket) {
                    favoriteMallInfo = favoriteMallInfo.getConvertedMallInfo();
                }
                if (favoriteMallInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str, favoriteMallInfo.getPublisherId())) {
                    if (isRedPacket) {
                        if (z) {
                            favoriteMallInfo.setIsShowFollowIcon(1);
                            favoriteMallInfo.mustShowFollowIcon(false);
                        } else {
                            favoriteMallInfo.setIsShowFollowIcon(0);
                            favoriteMallInfo.mustShowFollowIcon(true);
                        }
                    }
                    z2 = true;
                }
            }
            i++;
        }
        FavoriteMallsResponse favoriteMallsResponse = this.aH;
        if (favoriteMallsResponse != null) {
            List<FavoriteMallInfo> list = favoriteMallsResponse.getList();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (true) {
                if (!V2.hasNext()) {
                    break;
                }
                FavoriteMallInfo favoriteMallInfo2 = (FavoriteMallInfo) V2.next();
                if (favoriteMallInfo2 != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str, favoriteMallInfo2.getPublisherId())) {
                    list.remove(favoriteMallInfo2);
                    break;
                }
            }
        }
        if (z2) {
            D(i + ca());
        } else {
            cb();
        }
    }

    public FavoriteMallInfo K(int i) {
        int bF = bF(i);
        if (!this.d && this.c && bF >= 0 && bF < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aF)) {
            FavoriteMallInfo favoriteMallInfo = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aF, bF);
            if (favoriteMallInfo.isRedPacket()) {
                return favoriteMallInfo.getConvertedMallInfo();
            }
            return favoriteMallInfo;
        } else if (bF >= 0 && bF < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aC)) {
            return (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aC, bF);
        } else {
            return null;
        }
    }

    public void L(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aC);
        int i = 0;
        while (true) {
            if (!V.hasNext()) {
                break;
            }
            FavoriteMallInfo favoriteMallInfo = (FavoriteMallInfo) V.next();
            if (favoriteMallInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str, favoriteMallInfo.getPublisherId())) {
                if (z) {
                    favoriteMallInfo.setIsShowFollowIcon(1);
                    favoriteMallInfo.mustShowFollowIcon(false);
                } else {
                    favoriteMallInfo.setIsShowFollowIcon(0);
                    favoriteMallInfo.mustShowFollowIcon(true);
                }
            } else {
                i++;
            }
        }
        int B = i + B();
        if (B >= 0 && B < getItemCount()) {
            notifyItemChanged(B, new a());
        }
    }

    public void l(com.xunmeng.pinduoduo.app_favorite_mall.entity.a aVar) {
        this.aG = aVar.j();
        this.aI = aVar.k();
        this.aH = aVar.m();
        if (com.xunmeng.pinduoduo.app_favorite_mall.f.p.p()) {
            notifyItemChanged(this.bq.getPositionStart(10));
            notifyItemChanged(this.bq.getPositionStart(12));
            notifyItemChanged(this.bq.getPositionStart(13));
            return;
        }
        notifyDataSetChanged();
    }

    public void n(List<FavoriteMallInfo> list) {
        FavoriteMallInfo favoriteMallInfo;
        int itemCount = getItemCount();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            bG(list);
            if (this.aC.isEmpty()) {
                favoriteMallInfo = null;
            } else {
                List<FavoriteMallInfo> list2 = this.aC;
                favoriteMallInfo = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, com.xunmeng.pinduoduo.aop_defensor.l.u(list2) - 1);
            }
            com.xunmeng.pinduoduo.app_favorite_mall.f.ab.a(favoriteMallInfo, list);
            this.aC.addAll(list);
            notifyItemRangeInserted(itemCount - 1, com.xunmeng.pinduoduo.aop_defensor.l.u(list));
            notifyItemChanged(getItemCount() - 1);
            return;
        }
        notifyItemChanged(itemCount - 1);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        switch (i) {
            case 10:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.k.c(this.aX, viewGroup, this.f);
            case 12:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.g.a(this.aX, viewGroup);
            case 13:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.c.b(this.aX, viewGroup, this.b, this.aW, this.f);
            case 14:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.u.b(this.aX, viewGroup, this.aW);
            case 20:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.d.a(this.aX, viewGroup, this);
            case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                if (this.by == null) {
                    this.by = com.xunmeng.pinduoduo.app_favorite_mall.c.c.d.h(this.aX, viewGroup, this.aW, this.bl, this);
                }
                return this.by;
            case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.c.c.d(this.aX, viewGroup, this.aW, this);
            case SocialConsts.IUgcType.MOOD /* 30 */:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.a.a(this.aX, viewGroup);
            case 31:
            case LangUtils.HASH_OFFSET /* 37 */:
            case 61:
            case TDnsSourceType.kDSourceGwOffline /* 64 */:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.q.b(this.aX, viewGroup, this, this.b, this.aW, i);
            case 33:
            case 331:
            case 332:
            case 333:
            case 335:
            case 3311:
            case 3312:
            case 3521:
            case 3522:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.a.b.d(this.aX, viewGroup, this, i);
            case 34:
            case 341:
            case 342:
            case 343:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.o.b(this.aX, viewGroup, this, this.b, this.aW);
            case Coupon.MALL_LIKE_COUPON /* 36 */:
            case 65:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.s.b(this.aX, viewGroup, this, this.b, this.aW, i);
            case 39:
            case 63:
                com.xunmeng.pinduoduo.app_favorite_mall.c.l c = com.xunmeng.pinduoduo.app_favorite_mall.c.l.c(this.aX, viewGroup, this, this.b, this.aW);
                this.bs.add(c);
                return c;
            case 40:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.z.a(this.aX, viewGroup);
            case 41:
                return ClassicalRecTitleHolder.create(this.aX, viewGroup);
            case 50:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.j.a(this.aX, viewGroup);
            case 51:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.aa.b(this.aX, viewGroup, this.b, this.aW, this.br);
            case 52:
                return DoubleHolderDefaultHelper.createViewHolder(this.aX, viewGroup);
            case 60:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.p.a(this.aX, viewGroup);
            case 62:
                return com.xunmeng.pinduoduo.app_favorite_mall.c.e.b(this.aX, viewGroup, this.aW);
            default:
                return null;
        }
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener
    public void priceInfoChangeListener() {
        cd();
        if (com.xunmeng.pinduoduo.app_favorite_mall.f.p.k()) {
            ce();
        }
    }

    public void q(List<FavoriteMallInfo> list) {
        int itemCount = getItemCount();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.aF.addAll(list);
            notifyItemRangeInserted(itemCount - 1, com.xunmeng.pinduoduo.aop_defensor.l.u(list));
            notifyItemChanged(getItemCount() - 1);
            return;
        }
        notifyItemChanged(itemCount - 1);
    }

    public boolean s() {
        if (!bK() && !bL() && !t() && !bO() && !u()) {
            return false;
        }
        return true;
    }

    public boolean v() {
        if (!bK() && !bO()) {
            return false;
        }
        return true;
    }

    public void w(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.aN = str;
        this.aO = str2;
        this.aP = new com.xunmeng.pinduoduo.app_favorite_mall.entity.v(str, str2);
    }

    public FavoriteMallInfo y(int i) {
        int ca = i - ca();
        if (ca >= 0 && ca < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aF)) {
            return (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aF, ca);
        }
        return null;
    }

    public Goods z(int i) {
        int A = i - A();
        if (A >= 0 && A < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aU)) {
            return (Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aU, A);
        }
        return null;
    }

    public void O(PDDTabChildFragment pDDTabChildFragment) {
        this.bv = pDDTabChildFragment;
    }

    public void Q(ProductListView productListView) {
        this.bx = productListView;
    }

    public void S(com.xunmeng.pinduoduo.app_favorite_mall.c.c.b bVar) {
        this.bz = bVar;
    }

    public void U(boolean z) {
        this.bB = z;
    }

    public void V(ArrivalChildFragment arrivalChildFragment) {
        this.h = arrivalChildFragment;
    }

    public void Y(boolean z) {
        this.bC = z;
    }

    public void ab(boolean z) {
        this.d = z;
    }

    public void af(JsonElement jsonElement) {
        this.aY = jsonElement;
    }

    public void ag(String str) {
        this.bd = str;
    }

    public void p(int i) {
        this.bp = i;
    }

    public void r(boolean z) {
        this.bb = z;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        private a() {
        }
    }

    private boolean bN() {
        return false;
    }

    private String bY() {
        return this.aQ;
    }

    public PDDTabChildFragment P() {
        return this.bv;
    }

    public com.xunmeng.pinduoduo.app_favorite_mall.c.c.b R() {
        return this.bz;
    }

    public boolean T() {
        return this.bB;
    }

    public ArrivalChildFragment W() {
        return this.h;
    }

    public boolean X() {
        return this.bC;
    }

    public List<FavoriteMallInfo> Z() {
        return this.aC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int aB() {
        return this.d ? 1 : 0;
    }

    public List<FavoriteMallInfo> aa() {
        return this.aF;
    }
}
