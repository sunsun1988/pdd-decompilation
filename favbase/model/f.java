package com.xunmeng.pinduoduo.favbase.model;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.Window;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2;
import com.xunmeng.pinduoduo.favbase.entity.DiscountInfo;
import com.xunmeng.pinduoduo.favbase.entity.FavGoodsNew;
import com.xunmeng.pinduoduo.favbase.entity.MallInfo;
import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;
import com.xunmeng.pinduoduo.favbase.entity.SkuModifyEntity;
import com.xunmeng.pinduoduo.favbase.entity.m;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.favbase.n.n;
import com.xunmeng.pinduoduo.favbase.n.w;
import com.xunmeng.pinduoduo.favbase.n.x;
import com.xunmeng.pinduoduo.favbase.shopcart.SelectedManagerFragment;
import com.xunmeng.pinduoduo.interfaces.FavoriteService;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper;
import com.xunmeng.pinduoduo.sku_service.util.ISkuManager;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15174a;
    public boolean A;
    public boolean B;
    public m C;
    public long D;
    public long E;
    public long G;
    public DiscountInfo.MallPrice.CouponUnusableReason H;
    public JsonElement I;
    public String J;
    public com.xunmeng.pinduoduo.favbase.entity.g K;
    public com.xunmeng.pinduoduo.favbase.entity.i M;
    public boolean N;
    private String aA;
    private long aB;
    private int aC;
    private long aD;
    private long aE;
    private List<String> aG;
    private long aH;
    private String aI;
    private List<SkuInfo> aJ;
    private String aK;
    private MallInfo aL;
    private String ax;
    private long ay;
    private boolean az;
    public String b;
    public String c;
    public String d;
    public String e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public String j;
    public String k;
    public String l;
    public String o;
    public List<? extends n.c> p;
    public String q;
    public com.xunmeng.pinduoduo.favbase.entity.a r;
    public List<IconTag> v;
    public boolean w;
    public long x;
    public int y;
    public String z;
    public boolean m = true;
    private boolean aF = false;
    public boolean n = false;
    public boolean s = true;
    public boolean t = false;
    public boolean u = false;
    public Lock F = new ReentrantLock();
    public boolean L = true;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.favbase.model.f$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass4 extends ISkuManager.b {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f15178a;
        final /* synthetic */ com.xunmeng.pinduoduo.favbase.c.a d;
        final /* synthetic */ ISkuHelper h;
        final /* synthetic */ SkuInfo i;
        final /* synthetic */ FavListModel j;
        final /* synthetic */ boolean k;
        final /* synthetic */ FavListModel.b l;
        final /* synthetic */ List m;
        final /* synthetic */ Activity n;

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public boolean b(ISkuManager.c cVar) {
            SkuEntity selectedSku;
            String sku_id;
            com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar}, this, f15178a, false, 6617);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073ub", "0");
            final Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.favbase.model.f.4.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15179a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f15179a, false, 6606).f1422a) {
                        return;
                    }
                    long selectedNumber = AnonymousClass4.this.h.getSkuManager().getSelectedNumber();
                    SkuEntity selectedSku2 = AnonymousClass4.this.h.getSkuManager().getSelectedSku();
                    if (selectedSku2 != null) {
                        selectedSku2.setQuantity(AnonymousClass4.this.h.getSkuManager().getSkuSelectLimit(selectedSku2, false));
                        if (AnonymousClass4.this.i != null && !TextUtils.isEmpty(AnonymousClass4.this.i.getSkuId())) {
                            com.xunmeng.pinduoduo.favbase.k.b.u(f.this.b, AnonymousClass4.this.i.getSkuId(), selectedSku2.getSku_id(), selectedNumber, AnonymousClass4.this.j.aF(), new CMTCallback<SkuModifyEntity>() { // from class: com.xunmeng.pinduoduo.favbase.model.f.4.1.1

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f15180a;

                                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                                /* renamed from: c */
                                public void onResponseSuccess(int i, SkuModifyEntity skuModifyEntity) {
                                    Integer num = new Integer(i);
                                    boolean z = false;
                                    if (com.android.efix.d.c(new Object[]{num, skuModifyEntity}, this, f15180a, false, 6616).f1422a) {
                                        return;
                                    }
                                    if (skuModifyEntity.isSuccess) {
                                        f.this.P(skuModifyEntity.getMergePayList());
                                        if (!f.this.f) {
                                            if (AnonymousClass4.this.j.al(f.this.y) >= FavListModel.av(f.this.J) + l.u(f.this.O()) && l.u(f.this.O()) > 0 && f.this.ak() && f.this.aq() && (f.this.y == AnonymousClass4.this.j.af() || AnonymousClass4.this.j.af() == -1)) {
                                                z = true;
                                            }
                                            if (z) {
                                                f.this.f = AnonymousClass4.this.k;
                                            }
                                        }
                                        if ((f.this.y == AnonymousClass4.this.j.af() || AnonymousClass4.this.j.af() == -1) && f.this.aq()) {
                                            AnonymousClass4.this.j.ay(f.this, skuModifyEntity.getMergePayList());
                                        } else {
                                            AnonymousClass4.this.j.q.f(f.this.b, f.this);
                                        }
                                        ArrayList arrayList = new ArrayList(f.this.O());
                                        if (AnonymousClass4.this.l != null && AnonymousClass4.this.m != null) {
                                            if (l.u(arrayList) != l.u(AnonymousClass4.this.m)) {
                                                AnonymousClass4.this.l.z();
                                                return;
                                            }
                                            HashSet hashSet = new HashSet();
                                            Iterator V = l.V(AnonymousClass4.this.m);
                                            while (V.hasNext()) {
                                                hashSet.add(((SkuInfo) V.next()).getSkuId());
                                            }
                                            HashSet hashSet2 = new HashSet();
                                            Iterator V2 = l.V(arrayList);
                                            while (V2.hasNext()) {
                                                hashSet2.add(((SkuInfo) V2.next()).getSkuId());
                                            }
                                            hashSet.removeAll(hashSet2);
                                            if (!hashSet.isEmpty()) {
                                                AnonymousClass4.this.l.z();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    ActivityToastUtil.showActivityToast(AnonymousClass4.this.n, (int) R.string.app_favorite_no_network);
                                }

                                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                                public void onEndCall() {
                                    if (com.android.efix.d.c(new Object[0], this, f15180a, false, 6621).f1422a) {
                                        return;
                                    }
                                    super.onEndCall();
                                    AnonymousClass4.this.d.hideLoading();
                                }

                                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                                public void onFailure(Exception exc) {
                                    if (com.android.efix.d.c(new Object[]{exc}, this, f15180a, false, 6620).f1422a) {
                                        return;
                                    }
                                    super.onFailure(exc);
                                    ActivityToastUtil.showActivityToast(AnonymousClass4.this.n, (int) R.string.app_favorite_no_network);
                                }

                                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                                public void onResponseError(int i, HttpError httpError) {
                                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15180a, false, 6618).f1422a) {
                                        return;
                                    }
                                    super.onResponseError(i, httpError);
                                    ActivityToastUtil.showActivityToast(AnonymousClass4.this.n, (int) R.string.app_favorite_no_network);
                                }
                            });
                        } else if ((!AnonymousClass4.this.j.m && f.this.f) || (!f.this.f && l.u(f.this.O()) + 1 > AnonymousClass4.this.j.al(f.this.y))) {
                            ActivityToastUtil.showActivityToast(AnonymousClass4.this.n, AnonymousClass4.this.j.am(f.this.y));
                        } else {
                            com.xunmeng.pinduoduo.favbase.k.b.t(f.this.b, selectedSku2.getSku_id(), selectedNumber, AnonymousClass4.this.j.aF(), new CMTCallback<SkuModifyEntity>() { // from class: com.xunmeng.pinduoduo.favbase.model.f.4.1.2

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f15181a;

                                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                                /* renamed from: c */
                                public void onResponseSuccess(int i, SkuModifyEntity skuModifyEntity) {
                                    Integer num = new Integer(i);
                                    boolean z = false;
                                    if (com.android.efix.d.c(new Object[]{num, skuModifyEntity}, this, f15181a, false, 6619).f1422a) {
                                        return;
                                    }
                                    if (skuModifyEntity.isSuccess) {
                                        f.this.P(skuModifyEntity.getMergePayList());
                                        if (!f.this.f) {
                                            if (AnonymousClass4.this.j.al(f.this.y) >= FavListModel.av(f.this.J) + l.u(f.this.O()) && l.u(f.this.O()) > 0) {
                                                z = true;
                                            }
                                            if (z) {
                                                f.this.f = AnonymousClass4.this.k;
                                            }
                                            f.this.n = !z;
                                        }
                                        AnonymousClass4.this.j.ay(f.this, skuModifyEntity.getMergePayList());
                                        ArrayList arrayList = new ArrayList(f.this.O());
                                        if (AnonymousClass4.this.l != null && AnonymousClass4.this.m != null) {
                                            if (l.u(arrayList) != l.u(AnonymousClass4.this.m)) {
                                                AnonymousClass4.this.l.z();
                                                return;
                                            }
                                            HashSet hashSet = new HashSet();
                                            Iterator V = l.V(AnonymousClass4.this.m);
                                            while (V.hasNext()) {
                                                hashSet.add(((SkuInfo) V.next()).getSkuId());
                                            }
                                            HashSet hashSet2 = new HashSet();
                                            Iterator V2 = l.V(arrayList);
                                            while (V2.hasNext()) {
                                                hashSet2.add(((SkuInfo) V2.next()).getSkuId());
                                            }
                                            hashSet.removeAll(hashSet2);
                                            if (!hashSet.isEmpty()) {
                                                AnonymousClass4.this.l.z();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    ActivityToastUtil.showActivityToast(AnonymousClass4.this.n, (int) R.string.app_favorite_no_network);
                                }

                                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                                public void onEndCall() {
                                    if (com.android.efix.d.c(new Object[0], this, f15181a, false, 6625).f1422a) {
                                        return;
                                    }
                                    super.onEndCall();
                                    AnonymousClass4.this.d.hideLoading();
                                }

                                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                                public void onFailure(Exception exc) {
                                    if (com.android.efix.d.c(new Object[]{exc}, this, f15181a, false, 6624).f1422a) {
                                        return;
                                    }
                                    super.onFailure(exc);
                                    ActivityToastUtil.showActivityToast(AnonymousClass4.this.n, (int) R.string.app_favorite_no_network);
                                }

                                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                                public void onResponseError(int i, HttpError httpError) {
                                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15181a, false, 6622).f1422a) {
                                        return;
                                    }
                                    super.onResponseError(i, httpError);
                                    ActivityToastUtil.showActivityToast(AnonymousClass4.this.n, (int) R.string.app_favorite_no_network);
                                }
                            });
                        }
                    }
                }
            };
            if (f.this.t && !f.this.u) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "goods_id", f.this.b);
                l.I(hashMap, "like_from", String.valueOf(f.this.i));
                ISkuManager skuManager = this.h.getSkuManager();
                if (skuManager != null && (selectedSku = skuManager.getSelectedSku()) != null && (sku_id = selectedSku.getSku_id()) != null) {
                    l.I(hashMap, "sku_id", sku_id);
                }
                ((FavoriteService) Router.build("route_module_service_favorite").getModuleService(FavoriteService.class)).addFavorite(((BaseActivity) this.n).requestTag(), 0, f.this.b, null, false, new ICommonCallBack() { // from class: com.xunmeng.pinduoduo.favbase.model.f.4.2

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f15182a;

                    @Override // com.aimi.android.common.callback.ICommonCallBack
                    public void invoke(int i, Object obj) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i), obj}, this, f15182a, false, 6607).f1422a) {
                            return;
                        }
                        if (i == 0) {
                            f.this.u = true;
                            AnonymousClass4.this.j.Q(true);
                            runnable.run();
                            return;
                        }
                        ActivityToastUtil.showActivityToast(AnonymousClass4.this.n, ImString.getString((int) R.string.app_favorite_fav_goods_fail));
                    }
                }, null, hashMap);
            } else {
                runnable.run();
            }
            return true;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void c() {
            if (com.android.efix.d.c(new Object[0], this, f15178a, false, 6613).f1422a) {
                return;
            }
            super.c();
            this.d.hideLoading();
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void f(boolean z) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f15178a, false, 6615).f1422a) {
                return;
            }
            super.f(z);
            if (!z) {
                w.c(this.d.getContext());
            }
            this.d.hideLoading();
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void g() {
            if (com.android.efix.d.c(new Object[0], this, f15178a, false, 6610).f1422a) {
                return;
            }
            super.g();
            this.d.showLoading(ImString.get(R.string.http_loading), true, LoadingType.BLACK.name);
        }

        AnonymousClass4(com.xunmeng.pinduoduo.favbase.c.a aVar, ISkuHelper iSkuHelper, SkuInfo skuInfo, FavListModel favListModel, boolean z, FavListModel.b bVar, List list, Activity activity) {
            this.d = aVar;
            this.h = iSkuHelper;
            this.i = skuInfo;
            this.j = favListModel;
            this.k = z;
            this.l = bVar;
            this.m = list;
            this.n = activity;
        }
    }

    public List<SkuInfo> O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6629);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.aJ == null) {
            this.aJ = new ArrayList();
        }
        return this.aJ;
    }

    public void P(List<SkuInfo> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f15174a, false, 6630).f1422a) {
            return;
        }
        O().clear();
        O().addAll(list);
        if (l.u(O()) <= 0) {
            this.f = false;
        }
        PLog.logI("combinePayWay", "update sku, selected sku==" + Arrays.toString(O().toArray()), "0");
    }

    public MallInfo Q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6631);
        if (c.f1422a) {
            return (MallInfo) c.b;
        }
        if (this.aL == null) {
            this.aL = new MallInfo();
        }
        return this.aL;
    }

    public List<String> R() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6632);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.aG == null) {
            this.aG = Collections.emptyList();
        }
        return this.aG;
    }

    public void S() {
        this.m = false;
    }

    public boolean T() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6633);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return l.u(O()) > 0 && this.f;
    }

    public void U() {
        this.f = true;
    }

    public void V() {
        this.f = false;
    }

    public long X() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6634);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        Iterator V = l.V(O());
        long j = 0;
        while (V.hasNext()) {
            SkuInfo skuInfo = (SkuInfo) V.next();
            j += skuInfo.skuPrice * skuInfo.amount;
        }
        if (j <= 0) {
            return this.D;
        }
        return j;
    }

    public String Y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6636);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(this.aK)) {
            return this.aK;
        }
        return SourceReFormat.regularReFormatPrice(X());
    }

    public String Z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6637);
        if (c.f1422a) {
            return (String) c.b;
        }
        return SourceReFormat.regularReFormatPrice(this.D);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00af, code lost:
        if ((r1.selected_sku_list != null ? com.xunmeng.pinduoduo.aop_defensor.l.u(r1.selected_sku_list) : 0) == 0) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2 aa() {
        /*
            r4 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.android.efix.a r2 = com.xunmeng.pinduoduo.favbase.model.f.f15174a
            r3 = 6638(0x19ee, float:9.302E-42)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r4, r2, r0, r3)
            boolean r2 = r1.f1422a
            if (r2 == 0) goto L14
            java.lang.Object r0 = r1.b
            com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2 r0 = (com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2) r0
            return r0
        L14:
            com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2 r1 = new com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2
            r1.<init>()
            java.lang.String r2 = r4.b
            r1.goods_id = r2
            java.lang.String r2 = r4.c
            r1.goods_name = r2
            java.lang.String r2 = r4.d
            r1.short_name = r2
            java.lang.String r2 = r4.e
            r1.sales_tip = r2
            java.lang.String r2 = r4.j
            r1.thumb_url = r2
            java.lang.String r2 = r4.k
            r1.hd_url = r2
            long r2 = r4.D
            r1.price = r2
            long r2 = r4.x
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.group_id = r2
            boolean r2 = r4.ai()
            r1.single_sku = r2
            int r2 = r4.y
            r1.oversea_type = r2
            boolean r2 = r4.ak()
            r1.support_merge = r2
            java.lang.String r2 = r4.z
            r1.not_support_merge_reason = r2
            java.util.List<java.lang.String> r2 = r4.aG
            if (r2 != 0) goto L57
            r2 = 0
            goto L5b
        L57:
            int r2 = com.xunmeng.pinduoduo.aop_defensor.l.u(r2)
        L5b:
            r1.total_sku = r2
            boolean r2 = r4.n
            r1.isFull = r2
            java.util.List<? extends com.xunmeng.pinduoduo.favbase.n.n$c> r2 = r4.p
            java.util.List r2 = r4.ab(r1, r2)
            r1.tag_list = r2
            java.lang.String r2 = ""
            r1.source = r2
            java.util.List<com.xunmeng.pinduoduo.entity.IconTag> r2 = r4.v
            if (r2 == 0) goto L8b
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L78
            goto L8b
        L78:
            java.util.List<com.xunmeng.pinduoduo.entity.IconTag> r2 = r4.v
            java.lang.Object r2 = com.xunmeng.pinduoduo.aop_defensor.l.y(r2, r0)
            java.lang.String r2 = com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.toJson(r2)
            java.lang.Class<com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2$GoodsPic> r3 = com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2.GoodsPic.class
            java.lang.Object r2 = com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.fromJson(r2, r3)
            com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2$GoodsPic r2 = (com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2.GoodsPic) r2
            goto L8c
        L8b:
            r2 = 0
        L8c:
            r1.goods_pic = r2
            java.lang.String r2 = r4.q
            r1.detail_id = r2
            java.util.List<com.xunmeng.pinduoduo.favbase.entity.SkuInfo> r2 = r4.aJ
            java.util.List r2 = r4.ac(r2)
            r1.selected_sku_list = r2
            long r2 = r4.X()
            r1.current_goods_price = r2
            boolean r2 = r1.single_sku
            if (r2 != 0) goto Lb1
            java.util.List<com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2$SkuInfo> r2 = r1.selected_sku_list
            if (r2 != 0) goto La9
            goto Laf
        La9:
            java.util.List<com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2$SkuInfo> r0 = r1.selected_sku_list
            int r0 = com.xunmeng.pinduoduo.aop_defensor.l.u(r0)
        Laf:
            if (r0 != 0) goto Lb9
        Lb1:
            long r2 = r4.aH
            r1.promo_price = r2
            java.lang.String r0 = r4.aI
            r1.promo_price_str = r0
        Lb9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.favbase.model.f.aa():com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2");
    }

    public List<ChatGoodsModelV2.Tag> ab(ChatGoodsModelV2 chatGoodsModelV2, List<? extends n.c> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{chatGoodsModelV2, list}, this, f15174a, false, 6639);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                chatGoodsModelV2.getClass();
                new ChatGoodsModelV2.Tag().desc = ((n.c) V.next()).desc();
            }
        }
        return arrayList;
    }

    public List<ChatGoodsModelV2.SkuInfo> ac(List<SkuInfo> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f15174a, false, 6640);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                arrayList.add(((SkuInfo) V.next()).skuFavToChat());
            }
        }
        return arrayList;
    }

    public com.xunmeng.pinduoduo.favbase.entity.c ad() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6641);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.favbase.entity.c) c.b;
        }
        return new com.xunmeng.pinduoduo.favbase.entity.c(this.b, Q().getMallId());
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x011a, code lost:
        if (r1 == 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ae(com.xunmeng.pinduoduo.favbase.entity.FavGoodsNew r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.favbase.model.f.ae(com.xunmeng.pinduoduo.favbase.entity.FavGoodsNew, boolean):void");
    }

    public void ag(FavGoodsNew favGoodsNew) {
        boolean z;
        String str;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{favGoodsNew}, this, f15174a, false, 6643).f1422a) {
            return;
        }
        List<String> skuIds = favGoodsNew.getSkuIds();
        List<SkuInfo> selectedSkus = favGoodsNew.getSelectedSkus();
        if (skuIds != null && l.u(skuIds) != 0) {
            z = false;
        } else {
            z = true;
        }
        if (selectedSkus != null && l.u(selectedSkus) != 0) {
            z2 = false;
        }
        if (!z && !z2) {
            this.aG = skuIds;
            this.aJ = selectedSkus;
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        String str2 = com.pushsdk.a.d;
        if (z) {
            str = " invalid sku_ids ";
        } else {
            str = com.pushsdk.a.d;
        }
        sb.append(str);
        if (z2) {
            str2 = "invalid sku_info";
        }
        sb.append(str2);
        w.e(sb.toString());
    }

    public String ah() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6644);
        if (c.f1422a) {
            return (String) c.b;
        }
        MallInfo mallInfo = this.aL;
        if (mallInfo != null) {
            return mallInfo.getMallId();
        }
        return com.pushsdk.a.d;
    }

    public boolean ai() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6645);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<String> list = this.aG;
        return list != null && l.u(list) == 1;
    }

    public boolean aj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6646);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !O().isEmpty();
    }

    public boolean ak() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6647);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (!this.A || TextUtils.isEmpty(this.b) || this.x == 0) ? false : true;
    }

    public void am(Context context) {
        SkuInfo skuInfo;
        SkuInfo skuInfo2;
        if (com.android.efix.d.c(new Object[]{context}, this, f15174a, false, 6648).f1422a) {
            return;
        }
        PLog.logI("MergeModel", "jumpGoodsDetail, detailUrl:" + this.aA, "0");
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(99703);
        l.I(pageMap, "page_section", "likes_list");
        l.I(pageMap, "page_element", "item");
        l.I(pageMap, "goods_id", this.b);
        l.I(pageMap, "idx", String.valueOf(this.h));
        l.I(pageMap, "buy_prompt", al());
        l.I(pageMap, "event_type", String.valueOf(this.ax));
        if (this.i == 2) {
            l.I(pageMap, "page_section", "spike_list");
            l.I(pageMap, "page_el_sn", "99302");
            l.I(pageMap, "start_time", String.valueOf(this.ay));
        }
        EventTrackSafetyUtils.trackEvent(context, EventStat.Event.FAVORITELIST_GOODS_DETAIL, pageMap);
        Postcard postcard = new Postcard();
        if (this.i == 2) {
            postcard.setPage_from("2");
        }
        if (aq()) {
            postcard.setThumb_url(this.j);
        }
        if (this.az) {
            postcard.setThumb_url(com.pushsdk.a.d);
        }
        String str = this.aA;
        if (l.u(O()) > 0 && (skuInfo2 = (SkuInfo) l.y(O(), 0)) != null) {
            postcard.setSku_id(skuInfo2.getSkuId());
        }
        String str2 = null;
        if (l.u(O()) > 0 && (skuInfo = (SkuInfo) l.y(O(), 0)) != null) {
            try {
                str2 = r.d(skuInfo.getSkuThumbUrl(), "UTF-8");
            } catch (Exception unused) {
            }
        }
        if (TextUtils.isEmpty(str)) {
            postcard.setGoods_id(this.b);
            str = PageUrlJoint.goodsDetail("pdd_goods_detail", postcard);
        }
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            if (!str.contains("sku_id") && !TextUtils.isEmpty(postcard.getSkuId())) {
                sb.append("&sku_id=");
                sb.append(postcard.getSkuId());
            }
            if (!TextUtils.isEmpty(str2)) {
                sb.append("&thumb_url=");
                sb.append(str2);
                sb.append("&_oak_gallery=");
                sb.append(str2);
            } else {
                sb.append("&thumb_url=");
                sb.append(postcard.getThumb_url());
            }
            com.xunmeng.pinduoduo.router.e.a(context, com.xunmeng.pinduoduo.router.e.C(n.s(n.r(sb.toString()), this)), pageMap);
            return;
        }
        n.d(context, this.b, false, pageMap, postcard);
    }

    public boolean aq() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6649);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ap() && !ao();
    }

    public SkuInfo at(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f15174a, false, 6651);
        if (c.f1422a) {
            return (SkuInfo) c.b;
        }
        for (int i = 0; i < l.u(O()); i++) {
            if (l.R(str, ((SkuInfo) l.y(O(), i)).getSkuId())) {
                return (SkuInfo) l.y(O(), i);
            }
        }
        return null;
    }

    public String toString() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15174a, false, 6654);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "MergeModel: {goodsId==" + this.b + ",goodsName==" + this.c + ",selected==" + this.f + ",eventType==" + this.ax + ",likeFrom==" + this.i + ",thumbUrl==" + this.j + ",detailUrl==" + this.aA + ",isOnSale==" + this.aE + ",mallId==" + ah() + ",skuIds.size==" + l.u(R()) + "selectedSkuSize==" + l.u(O()) + ",selectedSku==" + Arrays.toString(O().toArray()) + "}";
    }

    public String al() {
        if (this.aB > 0) {
            return "reduced_price";
        }
        if (this.aC == 1) {
            return "mall_coupon_available";
        }
        long j = this.aD;
        if (j < 200 && j > 0) {
            return "quantity";
        }
        return com.pushsdk.a.d;
    }

    public boolean ao() {
        if (this.aD <= 0) {
            return true;
        }
        return false;
    }

    public boolean ap() {
        if (this.aE == 1) {
            return true;
        }
        return false;
    }

    public void ar(Context context, Window window, long j, SkuInfo skuInfo, final FavListModel favListModel, FavViewModel favViewModel, final SelectedManagerFragment.b bVar) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{context, window, new Long(j), skuInfo, favListModel, favViewModel, bVar}, this, f15174a, false, 6650).f1422a) {
            return;
        }
        if (j <= 0) {
            int u = l.u(O());
            if (u == 1) {
                V();
                FavListModel.aa(this.J).remove(this.b);
                if (com.xunmeng.pinduoduo.favbase.n.a.d()) {
                    x.c(this);
                }
                if (FavListModel.aa(this.J).size() <= 0) {
                    favListModel.ae(-1);
                    if (!favListModel.m) {
                        favListModel.ak(true);
                    } else {
                        favListModel.A().postValue(true);
                    }
                }
                if (com.xunmeng.pinduoduo.favbase.n.a.d()) {
                    x.b(skuInfo);
                }
                favListModel.F().postValue(skuInfo);
                favListModel.A().postValue(true);
                favListModel.ag(this);
                favViewModel.f(this.b, this);
                return;
            } else if (u > 1) {
                this.F.lock();
                com.xunmeng.pinduoduo.favbase.k.b.s(this.b, skuInfo.getSkuId(), favListModel.aF(), new CMTCallback<SkuModifyEntity>() { // from class: com.xunmeng.pinduoduo.favbase.model.f.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f15175a;

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                    /* renamed from: e */
                    public void onResponseSuccess(int i, SkuModifyEntity skuModifyEntity) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i), skuModifyEntity}, this, f15175a, false, 6605).f1422a) {
                            return;
                        }
                        if (skuModifyEntity.isSuccess) {
                            f.this.P(skuModifyEntity.getMergePayList());
                            favListModel.ay(f.this, skuModifyEntity.getMergePayList());
                            favListModel.G().postValue(true);
                            bVar.a(true, null);
                            return;
                        }
                        bVar.a(false, ImString.get(R.string.app_favorite_no_network));
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onEndCall() {
                        if (com.android.efix.d.c(new Object[0], this, f15175a, false, 6614).f1422a) {
                            return;
                        }
                        super.onEndCall();
                        f.this.F.unlock();
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onFailure(Exception exc) {
                        if (com.android.efix.d.c(new Object[]{exc}, this, f15175a, false, 6611).f1422a) {
                            return;
                        }
                        super.onFailure(exc);
                        bVar.a(false, ImString.get(R.string.app_favorite_no_network));
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onResponseError(int i, HttpError httpError) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15175a, false, 6609).f1422a) {
                            return;
                        }
                        super.onResponseError(i, httpError);
                        bVar.a(false, ImString.get(R.string.app_favorite_no_network));
                    }
                });
                return;
            } else {
                return;
            }
        }
        long j2 = skuInfo.skuQuantity;
        long min = Math.min(j2, this.E);
        long as = as(skuInfo.skuPrice);
        if (j <= min) {
            if (j <= as) {
                min = j;
            } else {
                if (skuInfo.skuPrice > 9500000) {
                    ActivityToastUtil.showActivityToastWithWindow(context, window, ImString.get(R.string.app_favorite_price_exceeds_95000));
                } else {
                    ActivityToastUtil.showActivityToastWithWindow(context, window, ImString.get(R.string.app_favorite_max_merge_pay_price));
                }
                min = Math.min(as, j2);
            }
            z = false;
        } else {
            if (min == 0) {
                ActivityToastUtil.showActivityToastWithWindow(context, window, ImString.format(R.string.app_favorite_max_goods_no_more, new Object[0]));
            } else {
                ActivityToastUtil.showActivityToastWithWindow(context, window, ImString.format(R.string.app_favorite_max_goods_count, Long.valueOf(min)));
            }
            z = true;
        }
        if (skuInfo.amount != min) {
            if (z && min == 0) {
                min = 1;
            }
            com.xunmeng.pinduoduo.favbase.k.b.r(this.b, skuInfo.getSkuId(), min, favListModel.aF(), new CMTCallback<SkuModifyEntity>() { // from class: com.xunmeng.pinduoduo.favbase.model.f.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15176a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: e */
                public void onResponseSuccess(int i, SkuModifyEntity skuModifyEntity) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), skuModifyEntity}, this, f15176a, false, 6604).f1422a) {
                        return;
                    }
                    if (skuModifyEntity.isSuccess) {
                        f.this.P(skuModifyEntity.getMergePayList());
                        favListModel.ay(f.this, skuModifyEntity.getMergePayList());
                        favListModel.G().postValue(true);
                        bVar.a(true, null);
                        return;
                    }
                    bVar.a(false, ImString.get(R.string.app_favorite_no_network));
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f15176a, false, 6612).f1422a) {
                        return;
                    }
                    super.onFailure(exc);
                    bVar.a(false, ImString.get(R.string.app_favorite_no_network));
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15176a, false, 6608).f1422a) {
                        return;
                    }
                    super.onResponseError(i, httpError);
                    bVar.a(false, ImString.get(R.string.app_favorite_no_network));
                }
            });
            return;
        }
        bVar.a(false, null);
    }

    public long as(long j) {
        if (j == 0) {
            j++;
        }
        long j2 = 9500000 / j;
        if (j2 > 0) {
            return j2;
        }
        return 1L;
    }

    public void au(final Activity activity, final com.xunmeng.pinduoduo.favbase.c.a aVar, final FavListModel.e eVar, final FavViewModel favViewModel, final FavListModel favListModel) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{activity, aVar, eVar, favViewModel, favListModel}, this, f15174a, false, 6652).f1422a) {
            return;
        }
        PLog.logI("combinePayWay", "getSelectedSkus().size()==" + l.u(O()), "0");
        if (l.u(O()) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            final Runnable runnable = new Runnable(this, eVar, favViewModel, aVar) { // from class: com.xunmeng.pinduoduo.favbase.model.g

                /* renamed from: a  reason: collision with root package name */
                private final f f15183a;
                private final FavListModel.e b;
                private final FavViewModel c;
                private final com.xunmeng.pinduoduo.favbase.c.a d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f15183a.aw(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15183a = this;
                    this.b = eVar;
                    this.c = favViewModel;
                    this.d = aVar;
                }
            };
            if (this.t && !this.u) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "goods_id", this.b);
                l.I(hashMap, "like_from", String.valueOf(this.i));
                List<String> list = this.aG;
                if (list != null && l.u(list) == 1) {
                    l.I(hashMap, "sku_id", (String) l.y(this.aG, 0));
                }
                ((FavoriteService) Router.build("route_module_service_favorite").getModuleService(FavoriteService.class)).addFavorite(((BaseActivity) activity).requestTag(), 0, this.b, null, false, new ICommonCallBack() { // from class: com.xunmeng.pinduoduo.favbase.model.f.3

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f15177a;

                    @Override // com.aimi.android.common.callback.ICommonCallBack
                    public void invoke(int i, Object obj) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i), obj}, this, f15177a, false, 6603).f1422a) {
                            return;
                        }
                        if (i == 0) {
                            f.this.u = true;
                            favListModel.Q(true);
                            runnable.run();
                            return;
                        }
                        ActivityToastUtil.showActivityToast(activity, ImString.getString((int) R.string.app_favorite_fav_goods_fail));
                    }
                }, null, hashMap);
            } else {
                runnable.run();
            }
        } else {
            av(activity, null, aVar, true, true ^ ai(), favListModel);
        }
        NewEventTrackerUtils.with(activity).pageElSn(417724).append("select", T() ? 1 : 0).click().track();
    }

    public void av(Activity activity, SkuInfo skuInfo, com.xunmeng.pinduoduo.favbase.c.a aVar, boolean z, boolean z2, FavListModel favListModel) {
        if (com.android.efix.d.c(new Object[]{activity, skuInfo, aVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), favListModel}, this, f15174a, false, 6653).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073ua", "0");
        ISkuHelper init = ISkuHelper.SkuHelperCompat.newSkuHelper(activity).init(activity);
        init.getSkuManager().canPopupSingle(z2);
        init.listen(new AnonymousClass4(aVar, init, skuInfo, favListModel, z, favListModel.I(), new ArrayList(O()), activity));
        HashMap hashMap = new HashMap(1);
        l.K(hashMap, "EXTRA_KEY_PASS_REWARD", "1");
        Postcard postcard = new Postcard(this.b);
        if (skuInfo != null) {
            postcard.setSku_id(skuInfo.getSkuId());
            postcard.setGoods_number(skuInfo.amount);
        }
        init.extra(postcard, hashMap);
        List<SkuInfo> list = this.aJ;
        if (list != null && l.u(list) > 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(this.aJ);
            while (V.hasNext()) {
                SkuInfo skuInfo2 = (SkuInfo) V.next();
                if (skuInfo2 != null && !TextUtils.isEmpty(skuInfo2.getSkuId()) && (skuInfo == null || TextUtils.isEmpty(skuInfo.getSkuId()) || !l.R(skuInfo2.getSkuId(), skuInfo.getSkuId()))) {
                    arrayList.add(skuInfo2.getSkuId());
                }
            }
            init.setLimitSkuLists(arrayList, ImString.get(R.string.app_favorite_multi_sku_cant_select));
        }
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "page_from", String.valueOf(this.i));
        l.I(hashMap2, "_oak_stage", h.b(favListModel.aF()) ? "chat_cart" : "fav");
        init.openGroup(com.pushsdk.a.d, this.b, hashMap2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aw(FavListModel.e eVar, FavViewModel favViewModel, com.xunmeng.pinduoduo.favbase.c.a aVar) {
        this.f = !this.f;
        eVar.a(favViewModel, this, new SkuInfo(), aVar);
        if (this.f && com.xunmeng.pinduoduo.favbase.n.a.d()) {
            x.a(this);
        } else {
            x.c(this);
        }
    }

    public f(List<SkuInfo> list, String str) {
        this.J = str;
        this.f = l.u(list) > 0;
        if (this.aJ == null) {
            this.aJ = new ArrayList();
        }
        this.aJ.clear();
        this.aJ.addAll(list);
    }

    public boolean W() {
        return this.w;
    }

    public void af() {
    }

    public boolean an() {
        return this.N;
    }
}
