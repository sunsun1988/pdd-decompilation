package com.xunmeng.pinduoduo.mall;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.database.DataSetObserver;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.util.j$$ExternalSynthetic0;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.IEvent;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.BottomRecPriceInfo;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.interfaces.FavoriteService;
import com.xunmeng.pinduoduo.interfaces.ILiveSceneService;
import com.xunmeng.pinduoduo.mall.MallFragment;
import com.xunmeng.pinduoduo.mall.apm.AppMallPreloadListener;
import com.xunmeng.pinduoduo.mall.c.u;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView;
import com.xunmeng.pinduoduo.mall.entity.CustomMallInfo;
import com.xunmeng.pinduoduo.mall.entity.DecorationInfo;
import com.xunmeng.pinduoduo.mall.entity.ExtInfo;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.mall.entity.MallBrandAuthInfo;
import com.xunmeng.pinduoduo.mall.entity.MallCertificatedInfo;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallDecorationResponse;
import com.xunmeng.pinduoduo.mall.entity.MallPageGoods;
import com.xunmeng.pinduoduo.mall.entity.MallPosterInfo;
import com.xunmeng.pinduoduo.mall.entity.MallTabApi;
import com.xunmeng.pinduoduo.mall.entity.MallTabInfo;
import com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner;
import com.xunmeng.pinduoduo.mall.entity.PromotionDialogCouponInfo;
import com.xunmeng.pinduoduo.mall.entity.YellowPromoTip;
import com.xunmeng.pinduoduo.mall.entity.au;
import com.xunmeng.pinduoduo.mall.entity.ay;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.DiscountTabResponse;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.b;
import com.xunmeng.pinduoduo.mall.entity.g;
import com.xunmeng.pinduoduo.mall.entity.m;
import com.xunmeng.pinduoduo.mall.entity.n;
import com.xunmeng.pinduoduo.mall.entity.q;
import com.xunmeng.pinduoduo.mall.holder.new_star_head.CustomNestedScrollContainer;
import com.xunmeng.pinduoduo.mall.model.CouponInfoViewModel;
import com.xunmeng.pinduoduo.mall.p.a;
import com.xunmeng.pinduoduo.mall.red_envelop.BrowseRedPacketView;
import com.xunmeng.pinduoduo.mall.t.d;
import com.xunmeng.pinduoduo.mall.view.MallBaseTabPageView;
import com.xunmeng.pinduoduo.mall.view.MallCommentPageView;
import com.xunmeng.pinduoduo.mall.view.MallDefaultSortPageView;
import com.xunmeng.pinduoduo.mall.view.MallDiscountCountDownYellowView;
import com.xunmeng.pinduoduo.mall.view.MallDiscountCountDownYellowViewV2;
import com.xunmeng.pinduoduo.mall.view.MallExpandPageView;
import com.xunmeng.pinduoduo.mall.view.MallPicSortPageView;
import com.xunmeng.pinduoduo.mall.view.MallProductPageView;
import com.xunmeng.pinduoduo.mall.view.MallSortPageView;
import com.xunmeng.pinduoduo.mall.view.MallTabPageView;
import com.xunmeng.pinduoduo.mall.widget.MallDisableSlideViewPage;
import com.xunmeng.pinduoduo.mall.widget.MallTouchLinearLayout;
import com.xunmeng.pinduoduo.mall.widget.MallTouchRelativeLayout;
import com.xunmeng.pinduoduo.mall.widget.SizeChangeLinearLayout;
import com.xunmeng.pinduoduo.mall.widget.StickyTabLayout;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.page.PopupLoadResult;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.web.WebFragment;
import com.xunmeng.pinduoduo.widget.OnSizeChangedFrameLayout;
import com.xunmeng.router.Router;
import in.srain.cube.views.ptr.PtrFrameLayout;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallFragment extends MallBaseFragment implements com.xunmeng.pinduoduo.mall.combiner_order.o, com.xunmeng.pinduoduo.mall.combiner_order.y, com.xunmeng.pinduoduo.mall.recommend.f, com.xunmeng.pinduoduo.mall.view.ap, com.xunmeng.pinduoduo.popup.page.a, OnSizeChangedFrameLayout.a, in.srain.cube.views.ptr.b {
    public static com.android.efix.a bS;
    private static int eR = ScreenUtil.dip2px(6.0f);
    private static final int eS = ScreenUtil.dip2px(30.0f);
    private static final int eT = ScreenUtil.dip2px(32.0f);
    private static final int eU = ScreenUtil.dip2px(38.0f);
    private static final int eV = ScreenUtil.dip2px(40.0f);
    private static final int eW = ScreenUtil.dip2px(46.0f);
    private static String[] eY = {BotMessageConstants.FAVORITE_CHANED, "kPDDMallEnterGoodsPageNotification", BotMessageConstants.LOGIN_STATUS_CHANGED, BotMessageConstants.SUCCESS_VERIFICATION_CRAWLER, BotMessageConstants.SHARE_RESULT, "MallPopupTakeMerchantCouponNotification", "kPDDMallWebLoadFinishNotification", "mallTakeCouponByDecoration", "grpLiteGroupMounted", "grpLitePaidGroupMounted", "kPDDMallPayLaterNotification", "OrderCreatedNotification", "msgMallPageDecorateReady", "mallOnTakenCouponResult", "legoOnJoinMemberResult", "mallOnJoinMemberResult", BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK, "close_browse_red_packet_view", "KPDDMallWebEnterGoodsDetailNotification", BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION, "ClickSkuEntryProductDetail", "notification_move_up", "mall_sku_changed", "click_go_pay_take_coupon_success", "change_goods_show_type_notification"};
    public View bT;
    public final b bU;
    public String bV;
    public com.xunmeng.pinduoduo.mall.t.d<Boolean> bW;
    public final com.xunmeng.pinduoduo.mall.a.b bX;
    public final com.xunmeng.pinduoduo.mall.a.l bY;
    @EventTrackInfo(key = "page_name", value = "mall")
    private String ci;
    @EventTrackInfo(key = "page_sn", value = "10039")
    private String cj;
    @EventTrackInfo(key = "mall_id")
    private String ck;
    @EventTrackInfo(key = "is_brand_mall")
    private int cn;
    @EventTrackInfo(key = "refer_page_el_sn")
    private String co;
    private c eX;
    private CouponInfoViewModel eZ;
    private boolean fA;
    private boolean fB;
    private com.xunmeng.pinduoduo.mall.model.a fa;
    private com.xunmeng.pinduoduo.mall.j.a fb;
    private List<String> fg;
    private boolean fh;
    private boolean fi;
    private boolean fj;
    private MallTouchRelativeLayout fk;
    private int fl;
    private int fm;
    private boolean fn;
    private final com.xunmeng.pinduoduo.mall.a.f fo;
    private com.xunmeng.pinduoduo.mall.a.p fp;
    private com.xunmeng.pinduoduo.mall.a.r fq;
    private final View.OnTouchListener fr;
    private int fs;
    private final ViewPager.SimpleOnPageChangeListener ft;
    private int fu;
    private boolean fv;
    private boolean fw;
    private final boolean fx;
    private final boolean fy;
    private a fz;
    @EventTrackInfo(key = "sort")
    private String cl = "default";
    @EventTrackInfo(key = "is_like")
    private String cm = "0";
    @EventTrackInfo(key = "filter")
    private String cp = null;
    @EventTrackInfo(key = "has_homepage_mall")
    private String cq = "0";
    private int fc = ScreenUtil.dip2px(300.0f);
    private com.xunmeng.pinduoduo.mall.widget.a fd = null;
    private RecyclerView.b fe = new AnonymousClass1();
    private DataSetObserver ff = new DataSetObserver() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.4

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f17320a;

        @Override // android.database.DataSetObserver
        public void onChanged() {
            boolean z;
            if (!com.android.efix.d.c(new Object[0], this, f17320a, false, 8918).f1422a && MallFragment.this.R != null && MallFragment.this.x != null) {
                com.xunmeng.pinduoduo.mall.widget.i iVar = MallFragment.this.R;
                boolean z2 = MallFragment.this.bk;
                if (MallFragment.this.bj == 3) {
                    z = true;
                } else {
                    z = false;
                }
                iVar.k(z2, z, MallFragment.eS, MallFragment.this.x, null, true);
            }
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.MallFragment$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends RecyclerView.b {
        public static com.android.efix.a g;

        @Override // android.support.v7.widget.RecyclerView.b
        public void a() {
            if (com.android.efix.d.c(new Object[0], this, g, false, 8913).f1422a) {
                return;
            }
            super.a();
            bg.a().b("MallFragment#adapterDataObserver_onChanged", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.ar

                /* renamed from: a  reason: collision with root package name */
                private final MallFragment.AnonymousClass1 f17353a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17353a.i();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17353a = this;
                }
            }, 50L);
        }

        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void i() {
            MallFragment mallFragment = MallFragment.this;
            mallFragment.hz(mallFragment.ag);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.MallFragment$13  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass13 implements com.xunmeng.pinduoduo.mall.a.f {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f17299a;
        private boolean v = true;
        private Bitmap w = null;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: x */
        public void u(Bitmap bitmap) {
            if (com.android.efix.d.c(new Object[]{bitmap}, this, f17299a, false, 8989).f1422a) {
                return;
            }
            this.w = bitmap;
            com.xunmeng.pinduoduo.aop_defensor.l.U(MallFragment.this.H, 0);
            if (this.v) {
                MallFragment.this.H.setImageBitmap(bitmap);
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void c() {
            if (com.android.efix.d.c(new Object[0], this, f17299a, false, 8943).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(MallFragment.this.ai, 0);
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void d(String str) {
            if (com.android.efix.d.c(new Object[]{str}, this, f17299a, false, 8957).f1422a) {
                return;
            }
            MallFragment.this.i.B(str);
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void e(boolean z) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17299a, false, 8959).f1422a) {
                return;
            }
            if (z) {
                MallFragment.this.showLoading(com.pushsdk.a.d, LoadingType.BLACK.name);
            } else {
                MallFragment.this.hideLoading();
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void f() {
            if (com.android.efix.d.c(new Object[0], this, f17299a, false, 8963).f1422a) {
                return;
            }
            MallFragment.this.showLoading(com.pushsdk.a.d, LoadingType.BLACK.name);
            MallFragment.this.i.G();
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void g(MallProductPageView mallProductPageView) {
            if (!com.android.efix.d.c(new Object[]{mallProductPageView}, this, f17299a, false, 8966).f1422a && MallFragment.this.cv() && MallFragment.this.bT == mallProductPageView) {
                ((MallProductPageView) MallFragment.this.bT).n();
                MallFragment.this.fW();
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void h(GoodsCategoryEntity goodsCategoryEntity, int i, int i2) {
            if (!com.android.efix.d.c(new Object[]{goodsCategoryEntity, new Integer(i), new Integer(i2)}, this, f17299a, false, 8970).f1422a && MallFragment.this.z != null) {
                int u = com.xunmeng.pinduoduo.aop_defensor.l.u(MallFragment.this.ca());
                String str = com.pushsdk.a.d;
                for (int i3 = 0; i3 < u; i3++) {
                    MallTabInfo mallTabInfo = (MallTabInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(MallFragment.this.ca(), i3);
                    if (mallTabInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.R("mall_goods", mallTabInfo.getType())) {
                        str = MallFragment.this.fC(mallTabInfo.getYellowPromoTips());
                    }
                }
                if (MallFragment.this.y != null && MallFragment.this.z != null) {
                    if (com.xunmeng.pinduoduo.mall.c.s.d()) {
                        com.xunmeng.pinduoduo.mall.m.d.f(MallFragment.this.ck).n();
                    }
                    MallFragment.this.z.b(goodsCategoryEntity, MallFragment.this.y.getCurrentListType(), i, i2, MallFragment.this.bP, com.xunmeng.pinduoduo.mall.combiner_order.aa.c(MallFragment.this.bs, "mall_goods"), str, MallFragment.this.ab, MallFragment.this.aC, MallFragment.this.aE);
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void i(boolean z) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17299a, false, 8976).f1422a) {
                return;
            }
            MallFragment.this.fD(z);
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void j(boolean z, ICommonCallBack iCommonCallBack, boolean z2, String str, String str2, int i) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), iCommonCallBack, new Byte(z2 ? (byte) 1 : (byte) 0), str, str2, new Integer(i)}, this, f17299a, false, 8980).f1422a) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073SN", "0");
            MallFragment.this.hg(z, iCommonCallBack, str2, str, i);
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void k(String str, int i, int i2) {
            if (com.android.efix.d.c(new Object[]{str, new Integer(i), new Integer(i2)}, this, f17299a, false, 8982).f1422a) {
                return;
            }
            if (MallFragment.this.y != null) {
                MallFragment.this.y.x(str);
            }
            MallFragment.this.gZ(false);
            NewEventTrackerUtils.with(MallFragment.this.getContext()).pageElSn(2134543).append("num", i).append("pos", i2).click().track();
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void l(boolean z) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17299a, false, 8984).f1422a) {
                return;
            }
            MallFragment.this.showGo2Top(z);
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void m(boolean z) {
            if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17299a, false, 8985).f1422a && !z) {
                MallFragment.this.bd = true;
                if (MallFragment.this.u != null) {
                    MallFragment.this.u.setSlideEnable(true);
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void n(int i) {
            if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17299a, false, 8986).f1422a) {
                return;
            }
            MallFragment.this.gw(i);
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void o(int i) {
            String str;
            if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17299a, false, 8987).f1422a) {
                return;
            }
            int i2 = i + MallFragment.this.E;
            ViewGroup.LayoutParams layoutParams = MallFragment.this.I.getLayoutParams();
            layoutParams.height = i2;
            MallFragment.this.I.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = MallFragment.this.H.getLayoutParams();
            layoutParams2.height = i2;
            MallFragment.this.H.setLayoutParams(layoutParams2);
            MallFragment.this.fc = i2;
            if (MallFragment.this.M) {
                StringBuilder sb = new StringBuilder();
                sb.append("MallPicCheck_MallID: ");
                String str2 = MallFragment.this.ck;
                String str3 = com.pushsdk.a.d;
                if (str2 != null) {
                    str = MallFragment.this.ck;
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                Logger.logI("MallFragment", sb.toString(), "0");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("MallPicCheck_MallBgImageUrl: ");
                if (MallFragment.this.bi != null) {
                    str3 = MallFragment.this.bi;
                }
                sb2.append(str3);
                Logger.logI("MallFragment", sb2.toString(), "0");
                GlideUtils.with(MallFragment.this.getActivity()).diskCache(DiskCacheStrategy.SOURCE).load(MallFragment.this.bi).asBitmap().into(com.xunmeng.pinduoduo.mall.c.u.a(MallFragment.this.getContext(), MallFragment.this.H, MallFragment.this.fc, new u.a(this) { // from class: com.xunmeng.pinduoduo.mall.as
                    private final MallFragment.AnonymousClass13 b;

                    @Override // com.xunmeng.pinduoduo.mall.c.u.a
                    public void a(Bitmap bitmap) {
                        this.b.u(bitmap);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                }));
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void p(boolean z) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17299a, false, 8991).f1422a) {
                return;
            }
            if (z) {
                this.v = true;
                if (this.w != null) {
                    MallFragment.this.H.setImageBitmap(this.w);
                    return;
                }
                return;
            }
            this.v = false;
            com.xunmeng.pinduoduo.aop_defensor.l.U(MallFragment.this.H, 0);
            MallFragment.this.H.setImageResource(17170444);
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void r(PromotionDialogCouponInfo.RegionPromotion regionPromotion) {
            if (com.android.efix.d.c(new Object[]{regionPromotion}, this, f17299a, false, 8994).f1422a) {
                return;
            }
            MallFragment.this.i.E(regionPromotion, true);
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void s() {
            if (com.android.efix.d.c(new Object[0], this, f17299a, false, 8995).f1422a) {
                return;
            }
            MallFragment.this.cb();
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public void t(CouponInfoViewModel couponInfoViewModel, boolean z) {
            if (com.android.efix.d.c(new Object[]{couponInfoViewModel, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17299a, false, 22249).f1422a) {
                return;
            }
            MallFragment.this.ab = z;
            MallFragment.this.cZ();
        }

        AnonymousClass13() {
        }

        @Override // com.xunmeng.pinduoduo.mall.a.f
        public Fragment q() {
            return MallFragment.this;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.MallFragment$17  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass17 implements com.xunmeng.pinduoduo.mall.a.r {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f17307a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(ICommonCallBack iCommonCallBack, int i, Object obj) {
            if (i == 0) {
                iCommonCallBack.invoke(0, null);
            } else {
                iCommonCallBack.invoke(60000, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void g(ICommonCallBack iCommonCallBack, int i, Object obj) {
            if (i == 0) {
                iCommonCallBack.invoke(0, null);
            } else {
                iCommonCallBack.invoke(60000, null);
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.a.r
        public void c(boolean z) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17307a, false, 8938).f1422a) {
                return;
            }
            MallFragment.this.bd = true;
            if (MallFragment.this.u != null) {
                MallFragment.this.u.setSlideEnable(z);
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.a.r
        public void d(String str, final ICommonCallBack iCommonCallBack) {
            if (com.android.efix.d.c(new Object[]{str, iCommonCallBack}, this, f17307a, false, 8941).f1422a) {
                return;
            }
            MallFragment.this.hg(true, new ICommonCallBack(iCommonCallBack) { // from class: com.xunmeng.pinduoduo.mall.at

                /* renamed from: a  reason: collision with root package name */
                private final ICommonCallBack f17354a;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    MallFragment.AnonymousClass17.g(this.f17354a, i, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17354a = iCommonCallBack;
                }
            }, "100103", str, 0);
        }

        @Override // com.xunmeng.pinduoduo.mall.a.r
        public void e(String str, final ICommonCallBack iCommonCallBack) {
            if (com.android.efix.d.c(new Object[]{str, iCommonCallBack}, this, f17307a, false, 8946).f1422a) {
                return;
            }
            MallFragment.this.hg(false, new ICommonCallBack(iCommonCallBack) { // from class: com.xunmeng.pinduoduo.mall.au

                /* renamed from: a  reason: collision with root package name */
                private final ICommonCallBack f17355a;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    MallFragment.AnonymousClass17.f(this.f17355a, i, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17355a = iCommonCallBack;
                }
            }, "100103", str, 0);
        }

        AnonymousClass17() {
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.MallFragment$20  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass20 implements com.xunmeng.pinduoduo.mall.a.c {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f17311a;

        @Override // com.xunmeng.pinduoduo.mall.a.c
        public void c(List<String> list) {
            if (com.android.efix.d.c(new Object[]{list}, this, f17311a, false, 8947).f1422a) {
                return;
            }
            MallFragment.this.bQ = (String) com.xunmeng.pinduoduo.mall.c.r.a(list, 0);
            MallFragment.this.bP = (String) com.xunmeng.pinduoduo.mall.c.r.a(list, 1);
            MallFragment.this.bR = (String) com.xunmeng.pinduoduo.mall.c.r.a(list, 2);
            ThreadPool.getInstance().uiTask(ThreadBiz.Mall, "MallFragment#onFetchEnd", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.av

                /* renamed from: a  reason: collision with root package name */
                private final MallFragment.AnonymousClass20 f17356a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17356a.d();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17356a = this;
                }
            });
        }

        AnonymousClass20() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d() {
            if (MallFragment.this.V != null) {
                if (!TextUtils.isEmpty(MallFragment.this.bP)) {
                    MallFragment.this.V.v = MallFragment.this.bP;
                }
                if (!TextUtils.isEmpty(MallFragment.this.bQ)) {
                    MallFragment.this.V.w = MallFragment.this.bQ;
                }
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.MallFragment$26  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass26 extends ViewPager.SimpleOnPageChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f17317a;

        @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(final int i) {
            if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17317a, false, 8979).f1422a) {
                return;
            }
            if (MallFragment.this.X != null && MallFragment.this.X.getVisibility() == 0) {
                MallFragment.this.X.setVisibility(8);
            }
            if (MallFragment.this.fd != null) {
                MallFragment.this.fd.n();
            }
            if (MallFragment.this.fb != null) {
                MallFragment.this.fb.b();
            }
            MallFragment.this.dC();
            bg.a().b("MallFragment#onPageSelected", new Runnable(this, i) { // from class: com.xunmeng.pinduoduo.mall.aw

                /* renamed from: a  reason: collision with root package name */
                private final MallFragment.AnonymousClass26 f17357a;
                private final int b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17357a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17357a = this;
                    this.b = i;
                }
            }, 100L);
            View view = null;
            if (MallFragment.this.x != null) {
                view = MallFragment.this.x.c(i);
            }
            if (view instanceof MallPicSortPageView) {
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Mall, "MallFragment#onPageSelected", new Runnable() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.26.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f17318a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f17318a, false, 8962).f1422a) {
                            return;
                        }
                        MallFragment.this.dc(0);
                    }
                }, 10L);
            }
            MallFragment.this.gm(i);
            MallFragment.this.hl();
            if (MallFragment.this.x != null) {
                MallFragment.this.x.k(i, true ^ MallFragment.this.bJ);
                MallFragment.this.bJ = false;
                String q = MallFragment.this.x.q(i);
                if (MallFragment.this.bM.containsKey(q) && MallFragment.this.bN.containsKey(q)) {
                    MallFragment.this.V.U((b.a) com.xunmeng.pinduoduo.aop_defensor.l.L(MallFragment.this.bM, q), (List) com.xunmeng.pinduoduo.aop_defensor.l.L(MallFragment.this.bN, q));
                }
            }
            if (MallFragment.this.y != null) {
                MallFragment.this.y.ad();
            }
            if (com.xunmeng.pinduoduo.mall.c.s.j() && !com.aimi.android.common.auth.b.K() && (MallFragment.this.x.c(i) instanceof MallSortPageView)) {
                MallFragment.this.hM();
            }
            if (com.xunmeng.pinduoduo.mall.c.s.B()) {
                MallFragment mallFragment = MallFragment.this;
                mallFragment.hO(mallFragment.x.c(i));
            }
            MallFragment.this.hE(i);
            MallFragment.this.bT = view;
            MallFragment.this.hS();
            if (view instanceof MallProductPageView) {
                com.xunmeng.pinduoduo.mall.combiner_order.aa aaVar = (com.xunmeng.pinduoduo.mall.combiner_order.aa) com.xunmeng.pinduoduo.mall.c.r.a(MallFragment.this.bs, i);
                if (aaVar != null && aaVar.b) {
                    MallProductPageView mallProductPageView = (MallProductPageView) view;
                    MallFragment.this.gJ(mallProductPageView.getProductTabInfo(), mallProductPageView);
                }
            } else if (view instanceof MallCommentPageView) {
                ((MallCommentPageView) view).B_(false);
            }
            if (MallFragment.this.aO) {
                MallFragment.this.fU();
            }
            if (MallFragment.this.V != null && MallFragment.this.cv()) {
                if (((MallTabInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(MallFragment.this.ca(), i)).getYellowPromoTips() != null) {
                    MallFragment.this.cZ();
                    MallFragment.this.V.setCouponTvVisibility(0);
                    return;
                }
                MallFragment.this.V.setCouponTvVisibility(8);
            }
        }

        AnonymousClass26() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(int i) {
            MallFragment.this.hB(i);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        boolean a();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f17326a;
        private int d = 0;

        private void e(int i) {
            if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17326a, false, 8975).f1422a && MallFragment.this.fb != null) {
                View view = null;
                if (MallFragment.this.x != null) {
                    view = MallFragment.this.x.c(i);
                }
                if (view instanceof MallProductPageView) {
                    MallProductPageView mallProductPageView = (MallProductPageView) view;
                    boolean q = mallProductPageView.getProductTabInfo().q();
                    MallTabInfo c = mallProductPageView.getProductTabInfo().c();
                    if (q && c != null) {
                        MallFragment.this.fb.c(c, i);
                        return;
                    } else {
                        MallFragment.this.fb.b();
                        return;
                    }
                }
                MallFragment.this.fb.b();
            }
        }

        public void c(int i, int i2) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f17326a, false, 8981).f1422a || MallFragment.this.fb == null) {
                return;
            }
            if (MallFragment.this.fb.d()) {
                if (this.d == i) {
                    MallFragment.this.fb.b();
                } else {
                    e(i2);
                }
            } else {
                e(i2);
            }
            this.d = i;
        }

        public b() {
        }
    }

    public static <T extends Fragment> MallFragment dm(WeakReference<T> weakReference) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{weakReference}, null, bS, true, 9557);
        if (c2.f1422a) {
            return (MallFragment) c2.b;
        }
        if (weakReference != null) {
            T t = weakReference.get();
            if (t instanceof MallFragment) {
                return (MallFragment) t;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String fC(List<YellowPromoTip> list) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{list}, this, bS, false, 9033);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        String str = com.pushsdk.a.d;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            for (int i = 0; i < u; i++) {
                YellowPromoTip yellowPromoTip = (YellowPromoTip) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                if (yellowPromoTip != null && !TextUtils.isEmpty(yellowPromoTip.text)) {
                    str = str + yellowPromoTip.text + ";";
                }
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fD(boolean z) {
        MallProductPageView hI;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9044).f1422a && (hI = hI()) != null) {
            hI.setFloatTabVisible(z);
        }
    }

    private void fE(final String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, bS, false, 9060).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Mall, "MallFragment#addWaitingListUpdateGoods", new Runnable() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.19

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17309a;

            @Override // java.lang.Runnable
            public void run() {
                if (!com.android.efix.d.c(new Object[0], this, f17309a, false, 8940).f1422a && MallFragment.this.x != null) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(MallFragment.this.x.d());
                    while (V.hasNext()) {
                        ((MallProductPageView) V.next()).W(Collections.singletonList(str));
                    }
                }
            }
        }, 500L);
    }

    private boolean fF(Object obj, JSONObject jSONObject, int i) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{obj, jSONObject, new Integer(i)}, this, bS, false, 9061);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (!(obj instanceof PromotionDialogCouponInfo.RegionPromotion)) {
            return true;
        }
        final PromotionDialogCouponInfo.RegionPromotion regionPromotion = (PromotionDialogCouponInfo.RegionPromotion) obj;
        final boolean optBoolean = jSONObject.optBoolean("is_auto");
        if (i != 4) {
            if (i == 5) {
                ICommonCallBack iCommonCallBack = new ICommonCallBack(this, regionPromotion, optBoolean) { // from class: com.xunmeng.pinduoduo.mall.x

                    /* renamed from: a  reason: collision with root package name */
                    private final MallFragment f17982a;
                    private final PromotionDialogCouponInfo.RegionPromotion b;
                    private final boolean c;

                    @Override // com.aimi.android.common.callback.ICommonCallBack
                    public void invoke(int i2, Object obj2) {
                        this.f17982a.dV(this.b, this.c, i2, obj2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17982a = this;
                        this.b = regionPromotion;
                        this.c = optBoolean;
                    }
                };
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073T1", "0");
                hg(true, iCommonCallBack, "101001", "1364353", 0);
            }
        } else if (this.l) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073SO", "0");
            com.xunmeng.pinduoduo.mall.model.a aVar = this.fa;
            if (aVar != null) {
                aVar.b = true;
                this.fa.g();
            } else {
                this.i.C(regionPromotion, optBoolean);
            }
            bg.a().b("mall_MallFragment_onReceive_MAll_LIKE_COUPON_TAKE", hp(), 2000L);
        } else {
            com.xunmeng.pinduoduo.mall.f.i iVar = new com.xunmeng.pinduoduo.mall.f.i(getContext(), regionPromotion, optBoolean);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.mall.e.f_3");
            iVar.show();
        }
        return false;
    }

    private void fG(JSONObject jSONObject) {
        if (!com.android.efix.d.c(new Object[]{jSONObject}, this, bS, false, 9062).f1422a && jSONObject.optBoolean("success")) {
            com.xunmeng.pinduoduo.mall.model.a aVar = this.fa;
            if (aVar != null) {
                aVar.g();
                return;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("result");
            if (optJSONObject != null) {
                boolean optBoolean = optJSONObject.optBoolean("button_clickable");
                this.eZ.k(optJSONObject.optString("batch_sn"), optJSONObject.optString("button_desc"), optJSONObject.optString("usable_count_text"), optBoolean);
            }
        }
    }

    private void fH(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, bS, false, 9063).f1422a) {
            return;
        }
        boolean optBoolean = jSONObject.optBoolean("success");
        JSONObject optJSONObject = jSONObject.optJSONObject("result");
        if (optBoolean) {
            com.xunmeng.pinduoduo.mall.model.a aVar = this.fa;
            if (aVar != null) {
                aVar.g();
            } else if (com.xunmeng.pinduoduo.mall.c.s.G() && optJSONObject != null) {
                try {
                    this.eZ.l(optJSONObject.getString("batch_sn"), optJSONObject.getString("button_desc"), optJSONObject.getString("usable_count_text"), optJSONObject.getBoolean("button_clickable"));
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            } else {
                bg.a().b("MallFragment#onJoinMemberResult", new Runnable() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.12

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f17298a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f17298a, false, 8929).f1422a) {
                            return;
                        }
                        MallFragment.this.gt(true);
                        MallFragment.this.unRegisterEvent("legoOnJoinMemberResult", "mallOnJoinMemberResult");
                    }
                }, com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.apollo.a.l().y("app_mall.app_mall_join_member_update_delay_time", "50")));
            }
        }
    }

    private void fI(JSONObject jSONObject, String str) {
        String str2;
        String str3;
        if (!com.android.efix.d.c(new Object[]{jSONObject, str}, this, bS, false, 9065).f1422a && this.u != null && this.x != null) {
            long optLong = jSONObject.optLong("mall_id");
            JSONObject optJSONObject = jSONObject.optJSONObject("tips");
            String str4 = com.pushsdk.a.d;
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("background_color");
                str3 = optJSONObject.optString("text_color");
                str4 = optJSONObject.optString("tips_text");
                str2 = optString;
            } else {
                str2 = com.pushsdk.a.d;
                str3 = str2;
            }
            if (!TextUtils.isEmpty(this.ck) && com.xunmeng.pinduoduo.aop_defensor.l.R(this.ck, String.valueOf(optLong))) {
                this.u.setCurrentItem(this.x.h(str), false);
                if (fJ(str4, str3, str2)) {
                    this.y.v(str4, str3, str2);
                    NewEventTrackerUtils.with(getContext()).pageElSn(6187574).append("mall_id", this.ck).impr().track();
                }
            }
        }
    }

    private boolean fJ(String str, String str2, String str3) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, str2, str3}, this, bS, false, 9067);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (this.y == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return false;
        }
        return true;
    }

    private void fK(Bundle bundle) {
        List<Fragment> fragments;
        if (!com.android.efix.d.c(new Object[]{bundle}, this, bS, false, 9068).f1422a && bundle != null && com.xunmeng.pinduoduo.mall.c.s.H() && (fragments = getChildFragmentManager().getFragments()) != null && !fragments.isEmpty()) {
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fragments);
            while (V.hasNext()) {
                beginTransaction.remove((Fragment) V.next());
            }
            beginTransaction.commitNow();
        }
    }

    private void fL() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9074).f1422a) {
            return;
        }
        this.m = new GoodsCategoryEntity();
        this.m.setCategory_id("0");
        this.m.setType(0);
        this.m.setName(ImString.get(R.string.mall_category_default_name));
        hQ("initDefaultCategory");
    }

    private void fO(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, bS, false, 9080).f1422a) {
            return;
        }
        int optInt = jSONObject.optInt("sort_type", -1);
        if (optInt != -1) {
            if (optInt != 0) {
                if (optInt != 1) {
                    if (optInt != 2) {
                        if (optInt != 3) {
                            if (optInt != 4) {
                                if (optInt == 5) {
                                    this.f = "discount";
                                }
                            } else {
                                this.f = "price";
                            }
                        } else {
                            this.f = "_price";
                        }
                    } else {
                        this.f = "id";
                    }
                } else {
                    this.f = "_sales";
                }
            } else {
                this.f = "default";
            }
        }
        String optString = jSONObject.optString("sort_type_key");
        if (!TextUtils.isEmpty(optString)) {
            this.f = optString;
        }
    }

    private void fP() {
        PageStack pageStack;
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9082).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(this.N)) {
            HashMap hashMap = new HashMap(4);
            hashMap.putAll(getReferPageContext());
            List<PageStack> a2 = com.xunmeng.pinduoduo.api_router.a.a.a().a();
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(a2);
            if (u >= 2 && (pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, u - 2)) != null) {
                String str = pageStack.page_url;
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "last_page", str);
                Logger.logI("MallFragment", "reportEmptyGoodsId.last page url:" + str, "0");
            }
            com.xunmeng.pinduoduo.common.track.a.a().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30020")).d(10001).f("goodsId empty").g(hashMap).l();
        }
        hQ("reportEmptyGoodsId");
    }

    private void fR() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9086).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(this.bh)) {
            try {
                JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(this.bh);
                a2.remove("activity_style_");
                this.bh = a2.toString();
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        hQ("removeIgnoreParams");
    }

    private void fS(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, bS, false, 9097).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).g();
        registerEvent(eY);
        this.av = (ImageView) view.findViewById(R.id.pdd_res_0x7f090254);
        this.aw = view.findViewById(R.id.pdd_res_0x7f090253);
        gb(view);
        ga();
        gi();
        gh();
        fT();
        this.an = (ImageView) view.findViewById(R.id.pdd_res_0x7f090250);
        com.xunmeng.pinduoduo.mall.j.a aVar = new com.xunmeng.pinduoduo.mall.j.a(this, view, this.R);
        this.fb = aVar;
        aVar.f17759a.c(new d.b<Boolean>() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.22

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17313a;

            @Override // com.xunmeng.pinduoduo.mall.t.d.b
            /* renamed from: c */
            public void d(Boolean bool, Boolean bool2) {
                if (!com.android.efix.d.c(new Object[]{bool, bool2}, this, f17313a, false, 8952).f1422a && MallFragment.this.ap != null) {
                    MallFragment.this.ap.setEnabled(true ^ com.xunmeng.pinduoduo.aop_defensor.p.g(bool2));
                }
            }

            @Override // com.xunmeng.pinduoduo.mall.t.d.b
            public void e() {
                if (com.android.efix.d.c(new Object[0], this, f17313a, false, 8956).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.mall.t.f.a(this);
            }
        });
        this.B = view.findViewById(R.id.pdd_res_0x7f091037);
        this.W = (BrowseRedPacketView) view.findViewById(R.id.pdd_res_0x7f09024e);
        this.X = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09024d);
        MallTouchRelativeLayout mallTouchRelativeLayout = (MallTouchRelativeLayout) view.findViewById(R.id.pdd_res_0x7f090ecb);
        this.fk = mallTouchRelativeLayout;
        mallTouchRelativeLayout.setCustomTouchListener(this.fr);
        this.j.setCustomTouchListener(this.fr);
        this.fd = new com.xunmeng.pinduoduo.mall.widget.a(view, this.ck, this.bx, this.V);
        if (this.C != null) {
            this.C.d(new com.aimi.android.common.callback.a(this) { // from class: com.xunmeng.pinduoduo.mall.am
                private final MallFragment b;

                @Override // com.aimi.android.common.callback.a
                public Object a() {
                    return this.b.dU();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        this.U = (MallDiscountCountDownYellowViewV2) view.findViewById(R.id.pdd_res_0x7f0905c3);
        if (this.B != null) {
            this.B.setOnClickListener(this);
        }
        fY(view);
        fZ(view);
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).h();
        gg();
    }

    private void fT() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9102).f1422a) {
            return;
        }
        if (this.rootView != null) {
            this.V = (MallCombinedOrderView) this.rootView.findViewById(R.id.pdd_res_0x7f0904fb);
        }
        if (this.V != null) {
            this.V.x = this.aC;
            if (!TextUtils.isEmpty(this.bP)) {
                this.V.v = this.bP;
            }
        }
        this.V.z(this.ck, this.e, "10039", this);
        this.bx.s(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.mall.an

            /* renamed from: a  reason: collision with root package name */
            private final MallFragment f17349a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f17349a.dT((Map) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17349a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fU() {
        MallProductPageView hI;
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9104).f1422a && (hI = hI()) != null) {
            String b2 = hI.getProductTabInfo().b();
            if (this.bE.containsKey(b2)) {
                fV((b.C0724b) com.xunmeng.pinduoduo.aop_defensor.l.h(this.bE, b2));
            }
        }
    }

    private void fV(b.C0724b c0724b) {
        boolean z = false;
        if (!com.android.efix.d.c(new Object[]{c0724b}, this, bS, false, 9106).f1422a && this.V != null) {
            if (c0724b != null) {
                this.V.t = true;
                this.V.setCollectOrderCouponVisible(true);
                this.V.setCouponPromptVo(c0724b);
                this.V.K(this.B, this.V.E(), true);
                MallCombinedOrderView mallCombinedOrderView = this.V;
                BrowseRedPacketView browseRedPacketView = this.W;
                if (this.V.E() && fX()) {
                    z = true;
                }
                mallCombinedOrderView.L(browseRedPacketView, z, true);
                return;
            }
            this.V.t = false;
            this.V.setCollectOrderCouponVisible(false);
            this.V.K(this.B, this.V.E(), false);
            this.V.L(this.W, this.V.E(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fW() {
        com.xunmeng.pinduoduo.mall.combiner_order.aa aaVar;
        boolean z = false;
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9108).f1422a && (aaVar = (com.xunmeng.pinduoduo.mall.combiner_order.aa) com.xunmeng.pinduoduo.mall.c.r.a(this.bs, this.ag)) != null && aaVar.b) {
            if (this.V != null) {
                boolean E = this.V.E();
                this.V.K(this.B, E, this.V.t);
                MallCombinedOrderView mallCombinedOrderView = this.V;
                BrowseRedPacketView browseRedPacketView = this.W;
                if (E && fX()) {
                    z = true;
                }
                mallCombinedOrderView.L(browseRedPacketView, z, this.V.t);
            }
            if (this.x != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.x.d());
                while (V.hasNext()) {
                    MallProductPageView mallProductPageView = (MallProductPageView) V.next();
                    mallProductPageView.R(com.xunmeng.pinduoduo.mall.combiner_order.aa.c(this.bs, mallProductPageView.getProductTabInfo().b()), this.V);
                }
            }
        }
    }

    private boolean fX() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9110);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return this.B != null && this.B.getVisibility() == 0;
    }

    private void fY(View view) {
        int i;
        if (com.android.efix.d.c(new Object[]{view}, this, bS, false, 9112).f1422a) {
            return;
        }
        this.ap = (PtrFrameLayout) view.findViewById(R.id.pdd_res_0x7f0912c9);
        if (this.ap != null) {
            this.ap.n(true);
        }
        com.xunmeng.pinduoduo.widget.k kVar = new com.xunmeng.pinduoduo.widget.k();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            kVar.a(activity, this.ap, this);
        }
        View findViewById = this.ap.findViewById(R.id.pdd_res_0x7f090518);
        if (findViewById != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) findViewById.getLayoutParams();
            marginLayoutParams.width = ScreenUtil.dip2px(24.0f);
            if (!com.xunmeng.pinduoduo.mall.c.s.bs()) {
                marginLayoutParams.height = ScreenUtil.dip2px(24.0f);
                i = (((this.j.getLayoutParams().height - this.E) - marginLayoutParams.height) / 2) + this.E;
            } else {
                if (activity != null) {
                    marginLayoutParams.height = activity.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f08010f);
                }
                i = this.E;
            }
            marginLayoutParams.topMargin = i;
            marginLayoutParams.bottomMargin = 0;
            findViewById.setLayoutParams(marginLayoutParams);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Tm", "0");
        }
        hQ("initPullRefresh");
    }

    private void fZ(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, bS, false, 9117).f1422a) {
            return;
        }
        this.au = view.findViewById(R.id.pdd_res_0x7f0907f1);
        hQ("initFullbackLayer");
    }

    private boolean gA(List<MallTabInfo> list) {
        MallTabInfo mallTabInfo;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{list}, this, bS, false, 22314);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 1 && (mallTabInfo = (MallTabInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)) != null && TextUtils.isEmpty(mallTabInfo.getTitle());
    }

    private void gB() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9296).f1422a) {
            return;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(ca()); i++) {
            MallTabInfo mallTabInfo = (MallTabInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(ca(), i);
            if (mallTabInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.R("home_page", mallTabInfo.getType())) {
                this.cq = "1";
            }
            if (mallTabInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.R("authentic_promise", mallTabInfo.getType()) && this.R != null) {
                this.R.f(true);
            }
        }
    }

    private void gC(com.xunmeng.pinduoduo.mall.entity.n nVar, MallExpandPageView mallExpandPageView) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{nVar, mallExpandPageView}, this, bS, false, 9299).f1422a) {
            return;
        }
        if (mallExpandPageView != null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00073Ur", "0");
            ((ViewGroup) this.rootView).removeView(mallExpandPageView);
            mallExpandPageView.setVisibility(0);
        }
        if (this.V != null && this.u != null) {
            com.xunmeng.pinduoduo.mall.combiner_order.aa aaVar = (com.xunmeng.pinduoduo.mall.combiner_order.aa) com.xunmeng.pinduoduo.mall.c.r.a(this.bs, this.u.getCurrentItem());
            if (this.x != null) {
                com.xunmeng.pinduoduo.mall.b.x xVar = this.x;
                if (aaVar != null && aaVar.b) {
                    z = true;
                } else {
                    z = false;
                }
                xVar.n(nVar, mallExpandPageView, z, this.V.E(), this.ar);
            }
        }
    }

    private void gD() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9305).f1422a) {
            return;
        }
        this.ah = this.ag;
        com.xunmeng.pinduoduo.mall.combiner_order.aa aaVar = (com.xunmeng.pinduoduo.mall.combiner_order.aa) com.xunmeng.pinduoduo.mall.c.r.a(this.bs, this.ag);
        if (aaVar != null && aaVar.b && this.ag > 3) {
            if (this.u != null) {
                this.u.postDelayed(new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.k

                    /* renamed from: a  reason: collision with root package name */
                    private final MallFragment f17761a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f17761a.dI();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17761a = this;
                    }
                }, 100L);
            }
        } else {
            ht(this.ag);
        }
        if (this.u != null) {
            this.u.setAdapter(this.x);
        }
        if (this.R != null && com.xunmeng.pinduoduo.mall.c.s.g()) {
            if (this.x != null) {
                this.R.l(this.x.r(), this.x.s(), null, false, this.x);
            }
            if (this.ag <= 3) {
                this.R.A(false);
            }
        }
        gE(ca(), this.ag);
        if (this.x != null) {
            this.x.p(this.ag);
        }
    }

    private void gE(List<MallTabInfo> list, int i) {
        MallTabInfo mallTabInfo;
        boolean z;
        boolean z2 = false;
        if (!com.android.efix.d.c(new Object[]{list, new Integer(i)}, this, bS, false, 9310).f1422a && this.t != null && list != null && !list.isEmpty() && i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list) && (mallTabInfo = (MallTabInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)) != null) {
            if (!TextUtils.isEmpty(mallTabInfo.getBgImage()) && !TextUtils.isEmpty(mallTabInfo.getBgColor())) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                hr(this.ag);
            }
            if (this.ag == i) {
                this.t.F(z);
                return;
            }
            hr(this.ag);
            boolean z3 = !hm();
            if (this.x != null) {
                com.xunmeng.pinduoduo.mall.b.x xVar = this.x;
                int i2 = this.ag;
                if (this.bb && !z3) {
                    z2 = true;
                }
                xVar.v(i2, i, z2);
            }
        }
    }

    private void gF() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9343).f1422a && this.aP && this.aQ && this.s != null) {
            this.s.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f17310a;

                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int measuredHeight;
                    if (!com.android.efix.d.c(new Object[]{view, new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4), new Integer(i5), new Integer(i6), new Integer(i7), new Integer(i8)}, this, f17310a, false, 8914).f1422a && view != null) {
                        if (MallFragment.this.L && (measuredHeight = view.getMeasuredHeight()) > 0) {
                            MallFragment.this.fo.o(measuredHeight);
                        }
                        view.removeOnLayoutChangeListener(this);
                    }
                }
            });
        }
    }

    private void gG(MallCombinationInfo mallCombinationInfo) {
        MallTabApi mallTabsInfoV2;
        if (com.android.efix.d.c(new Object[]{mallCombinationInfo}, this, bS, false, 9345).f1422a || mallCombinationInfo == null) {
            return;
        }
        MallCombinationInfo.b jiaGouReductionInfo = mallCombinationInfo.getJiaGouReductionInfo();
        if (jiaGouReductionInfo == null && (mallTabsInfoV2 = mallCombinationInfo.getMallTabsInfoV2()) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(mallTabsInfoV2.getMall_tab_list());
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                MallTabInfo mallTabInfo = (MallTabInfo) V.next();
                if (mallTabInfo != null && mallTabInfo.getJiaGouReductionInfo() != null) {
                    jiaGouReductionInfo = mallTabInfo.getJiaGouReductionInfo();
                    break;
                }
            }
        }
        if (jiaGouReductionInfo != null && jiaGouReductionInfo.d() > 0) {
            if (this.U.f17879a != null) {
                this.U.f17879a.d(this.ck, jiaGouReductionInfo.d());
            }
            if (this.x != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.x.d());
                while (V2.hasNext()) {
                    MallProductPageView mallProductPageView = (MallProductPageView) V2.next();
                    if (mallProductPageView.h != null && mallProductPageView.h.d != null && mallProductPageView.h.d.f17879a != null) {
                        mallProductPageView.h.d.f17879a.d(this.ck, jiaGouReductionInfo.d());
                    }
                }
            }
        }
    }

    private void gI(MallCombinationInfo mallCombinationInfo) {
        if (!com.android.efix.d.c(new Object[]{mallCombinationInfo}, this, bS, false, 9351).f1422a && this.y != null) {
            this.y.setPageListData(mallCombinationInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gJ(com.xunmeng.pinduoduo.mall.entity.p pVar, MallProductPageView mallProductPageView) {
        if (com.android.efix.d.c(new Object[]{pVar, mallProductPageView}, this, bS, false, 9354).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.mall.combiner_order.aa.d(this.bs)) {
            if (this.V != null) {
                this.V.setVisible(8);
                return;
            }
            return;
        }
        if (this.V != null) {
            if (this.y != null && com.xunmeng.pinduoduo.mall.c.s.aO()) {
                this.V.A(this.y.getProductTabInfo());
            }
            this.V.B(pVar);
            this.V.J(0, true);
            this.V.D(this.bx.n(pVar), this.ck, this.e);
            this.V.setMallProductPageView(mallProductPageView);
        }
        if (this.bx.t(pVar) == 0 && !pVar.m()) {
            NewEventTrackerUtils.with(getContext()).pageElSn(5587409).append("sub_type", pVar.b()).impr().track();
            pVar.n(true);
        }
    }

    private void gK(boolean z, boolean z2) {
        String str;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, bS, false, 9358).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (z) {
            str = "1";
        } else {
            str = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "isNewStarMallHead", str);
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).i(hashMap);
        this.aP = z;
        this.aQ = z2;
        if (this.n != null) {
            this.n.t(z);
        }
        if (this.t != null) {
            this.t.i(z);
        }
    }

    private void gL() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9361).f1422a) {
            return;
        }
        String str = "0";
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("0", this.m.getCategory_id())) {
            if (com.xunmeng.pinduoduo.mall.c.s.bH()) {
                HashMap hashMap = new HashMap();
                if (this.aW) {
                    str = "1";
                }
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_has_decoration", str);
                com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).i(hashMap);
            }
            if (this.aW && com.xunmeng.pinduoduo.aop_defensor.l.R("home_page", this.ar)) {
                if (this.ae) {
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Mall, "MallFragment#loadMainProducts", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.l

                        /* renamed from: a  reason: collision with root package name */
                        private final MallFragment f17762a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f17762a.dH();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f17762a = this;
                        }
                    }, this.aM);
                    return;
                } else {
                    bg.a().f("MallFragment#loadMainProducts", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.n

                        /* renamed from: a  reason: collision with root package name */
                        private final MallFragment f17800a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f17800a.dG();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f17800a = this;
                        }
                    }, this.aM);
                    return;
                }
            }
            gZ(true);
        }
    }

    private void gM(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9365).f1422a) {
            return;
        }
        gN(z);
        if (!com.xunmeng.pinduoduo.mall.combiner_order.aa.d(this.bs)) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.x.d());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.mall.entity.p productTabInfo = ((MallProductPageView) V.next()).getProductTabInfo();
            if (productTabInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.R("mall_goods", productTabInfo.b())) {
                if (productTabInfo.d() && this.bg.f17450a != null && this.bg.f17450a.userBasicInfo != null) {
                    if (this.bg.f17450a.userBasicInfo.f17549a) {
                        this.bx.u(productTabInfo, 1L);
                        return;
                    } else {
                        this.bx.u(productTabInfo, 0L);
                        return;
                    }
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gN(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9369).f1422a) {
            return;
        }
        if (this.fx && !isResumed()) {
            this.fw = true;
        } else if (!com.xunmeng.pinduoduo.mall.combiner_order.aa.d(this.bs)) {
        } else {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.x.d());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.mall.entity.p productTabInfo = ((MallProductPageView) V.next()).getProductTabInfo();
                if (com.xunmeng.pinduoduo.mall.combiner_order.aa.c(this.bs, productTabInfo.b())) {
                    this.V.N(productTabInfo, z);
                }
            }
        }
    }

    private void gO() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9371).f1422a) {
            return;
        }
        if (TextUtils.equals(gj(), "10034")) {
            this.i.P(new CMTCallback<com.xunmeng.pinduoduo.mall.entity.y>() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f17319a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, com.xunmeng.pinduoduo.mall.entity.y yVar) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), yVar}, this, f17319a, false, 8915).f1422a) {
                        return;
                    }
                    MallFragment.this.gN(true);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f17319a, false, 8917).f1422a) {
                        return;
                    }
                    MallFragment.this.gN(true);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17319a, false, 8916).f1422a) {
                        return;
                    }
                    MallFragment.this.gN(true);
                }
            });
        } else {
            gN(false);
        }
    }

    private void gP() {
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9391).f1422a) {
            return;
        }
        if (this.h != null) {
            this.bm = this.h.isHasBigImage();
        }
        List<Integer> list = null;
        if (this.h != null) {
            list = this.h.getGoodsTypes();
        }
        if (list != null && !list.isEmpty()) {
            z = true;
        }
        this.bn = z;
        if (this.bn) {
            this.bl.addAll(list);
        } else if (this.bm) {
            this.bl.add(1);
        }
        if (this.y != null) {
            this.y.A(this.h, this.e);
            this.y.z(this.bl, this.h.getDefaultListType());
        }
        HashMap hashMap = new HashMap();
        if (!com.xunmeng.pinduoduo.mall.c.ag.e()) {
            com.xunmeng.pinduoduo.mmkv.a b2 = com.xunmeng.pinduoduo.ag.a.b("pdd_mall", "Mall");
            this.bt = b2.getString("Mall_Product_List_Type_" + this.ck, this.bt);
            b2.m();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_mmkv_opt", "0");
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_mmkv_opt", "1");
        }
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).i(hashMap);
        if (this.y != null) {
            this.y.w(this.bt);
        }
    }

    private void gQ() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9416).f1422a) {
            return;
        }
        cy(true);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.H, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.I, 8);
        if (this.D != null) {
            this.D.setBackgroundColor(0);
        }
        if (this.n != null) {
            this.n.w(-1);
        }
    }

    private void gR(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, bS, false, 9419).f1422a) {
            return;
        }
        gS();
        if (this.R != null) {
            this.R.n(hm());
        }
        GlideUtils.with(getActivity()).load(str).asBitmap().crossFade(true).into(com.xunmeng.pinduoduo.mall.c.u.b(getContext(), this.av));
    }

    private void gS() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9423).f1422a) {
            return;
        }
        if (this.q && !this.aP) {
            z = false;
        } else {
            z = true;
        }
        this.aZ = z;
        if (this.aU) {
            gT();
        }
        if (this.n != null) {
            this.n.k();
        }
        cy(false);
    }

    private void gT() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9425).f1422a) {
            return;
        }
        cI(true);
        cJ();
    }

    private void gV() {
        int gU;
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9435).f1422a || (gU = gU()) < 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.av.getLayoutParams();
        layoutParams.height = gU;
        this.av.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.aw.getLayoutParams();
        layoutParams2.height = gU;
        this.aw.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gW(boolean z) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9438).f1422a || !this.aZ) {
            return;
        }
        if (z && this.av.getVisibility() == 0) {
            return;
        }
        if (!z && this.av.getVisibility() == 8) {
            return;
        }
        Context context = getContext();
        if (context != null) {
            MallTouchLinearLayout mallTouchLinearLayout = this.j;
            if (!z) {
                i = context.getResources().getColor(R.color.pdd_res_0x7f060321);
            }
            mallTouchLinearLayout.setBackgroundColor(i);
        }
        cI(z);
        cy(!z ? 1 : 0);
    }

    private void gX(boolean z, boolean z2) {
        String str;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, bS, false, 9443).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.model.a aVar = this.fa;
        if (aVar != null) {
            aVar.b = z;
        }
        this.l = z;
        if (this.l) {
            str = "1";
        } else {
            str = "0";
        }
        this.cm = str;
        if (this.t != null) {
            this.t.h(this.l, z2);
        }
    }

    private void gY(int i) {
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9448).f1422a) {
            return;
        }
        this.q = true;
        this.r = i;
        if (this.n != null) {
            this.n.o(this.q, this.r);
        }
        if (this.u != null && this.x != null) {
            ca().clear();
            ca().add(new MallTabInfo(ImString.getString((int) R.string.app_mall_all_product_page), "mall_goods.html", "mall_goods", String.valueOf(95840)));
            gC(null, null);
            this.x.o(this.x.g("home_page"));
            hB(this.ag);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.H, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.I, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.ai, 0);
        LinearLayout linearLayout = this.aj;
        if (!this.aP) {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.mall.c.o.a(linearLayout, i2);
        if (this.n != null) {
            this.n.w(com.xunmeng.pinduoduo.mall.c.af.g);
        }
        if (this.D != null) {
            this.D.setBackgroundColor(-1);
        }
        if (this.t != null) {
            this.t.p(true, i);
        }
        if (this.y != null) {
            this.y.setListIsEmpty(true);
        }
        hk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gZ(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9457).f1422a) {
            return;
        }
        if (z) {
            com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).y("mall_product_request_start");
        }
        if (this.y != null) {
            this.y.K(z);
        }
    }

    private void ga() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9119).f1422a) {
            return;
        }
        this.F = gU();
        hQ("initMallTopImmersiveBaseElement");
    }

    private void gb(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, bS, false, 9122).f1422a) {
            return;
        }
        this.j = (MallTouchLinearLayout) view.findViewById(R.id.pdd_res_0x7f09051a);
        this.n = new com.xunmeng.pinduoduo.mall.holder.at(view, this.j, this.fp, this);
        this.ai = view.findViewById(R.id.pdd_res_0x7f09105b);
        this.aj = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0910c5);
        this.ak = (StickyTabLayout) view.findViewById(R.id.pdd_res_0x7f0915ba);
        this.al = (StickyTabLayout) view.findViewById(R.id.pdd_res_0x7f0915bb);
        this.R = new com.xunmeng.pinduoduo.mall.widget.i(this.ak, this.al, this);
        if (this.R != null) {
            this.R.e(new com.xunmeng.pinduoduo.mall.a.q() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.24

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f17315a;

                @Override // com.xunmeng.pinduoduo.mall.a.q
                public void c(int i) {
                    if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17315a, false, 8954).f1422a && MallFragment.this.n != null) {
                        MallFragment.this.n.i(i);
                    }
                }
            });
        }
        this.R.u(this.m);
        this.n.j(this.m.getName());
        this.C = (CustomNestedScrollContainer) view.findViewById(R.id.pdd_res_0x7f0910a2);
        this.C.I(false);
        this.D = (SizeChangeLinearLayout) view.findViewById(R.id.pdd_res_0x7f090eca);
        this.u = (MallDisableSlideViewPage) view.findViewById(R.id.pdd_res_0x7f091e34);
        this.v = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091e35);
        hL();
        gc("init");
        if (Build.VERSION.SDK_INT >= 21) {
            this.S += this.E;
            this.R.q(this.S);
        }
        this.w = (ScreenUtil.getDisplayHeight(getContext()) - ScreenUtil.getStatusBarHeight(getActivity())) - eR;
        this.D.setOnSizeChangedListener(new com.xunmeng.pinduoduo.mall.widget.h(this) { // from class: com.xunmeng.pinduoduo.mall.ao
            private final MallFragment b;

            @Override // com.xunmeng.pinduoduo.mall.widget.h
            public void a(int i, int i2, int i3, int i4) {
                this.b.dP(i, i2, i3, i4);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        ge(view);
    }

    private void gc(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, bS, false, 9127).f1422a && Build.VERSION.SDK_INT >= 21) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                gd(activity, str);
                BarUtils.n(activity.getWindow(), 0);
            }
            if (this.n != null) {
                this.n.u(eW, this.E);
            }
        }
    }

    private void gd(Activity activity, String str) {
        View decorView;
        int i = 0;
        if (!com.android.efix.d.c(new Object[]{activity, str}, this, bS, false, 9130).f1422a && (activity instanceof BaseActivity)) {
            boolean isAddStatusPlaceHolder = ((BaseActivity) activity).isAddStatusPlaceHolder();
            if (!isAddStatusPlaceHolder) {
                isAddStatusPlaceHolder = com.xunmeng.pinduoduo.mall.c.s.bw();
                Logger.logI("MallFragment", "[initStatusBarHeight] isAddStatusPlaceHolder false ; stage " + str + "; force isAddStatusPlaceHolder" + isAddStatusPlaceHolder, "0");
                if (com.xunmeng.pinduoduo.mall.c.s.bu()) {
                    int i2 = Settings.Secure.getInt(activity.getContentResolver(), "display_notch_status", 0);
                    boolean c2 = com.xunmeng.pinduoduo.basekit.c.e.c(activity);
                    HashMap hashMap = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "display_notch_status", String.valueOf(i2));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "multiFreeForm", String.valueOf(c2));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "getStatusBarHeight", String.valueOf(ScreenUtil.getStatusBarHeight(activity)));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "getCutoutStatusBarHeight", String.valueOf(com.xunmeng.pinduoduo.util.af.f(activity)));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "enableFixStatusBarHeightForce", String.valueOf(com.xunmeng.pinduoduo.mall.c.s.bw()));
                    if (!TextUtils.isEmpty(str)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "stage", str);
                    }
                    com.xunmeng.pinduoduo.common.track.a.a().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30020")).d(51000).f("status bar 0,force AddStatusPlaceHolder").g(hashMap).l();
                }
            }
            int g = com.xunmeng.pinduoduo.util.af.g(activity);
            if (isAddStatusPlaceHolder) {
                i = g;
            }
            this.E = i;
            Logger.logI("MallFragment", "[initStatusBarHeight] mStatusHeight " + this.E, "0");
            if (this.E <= 0) {
                if (com.xunmeng.pinduoduo.mall.c.s.bv()) {
                    Rect rect = new Rect();
                    Window window = activity.getWindow();
                    if (window == null) {
                        decorView = null;
                    } else {
                        decorView = window.getDecorView();
                    }
                    if (decorView != null) {
                        decorView.getWindowVisibleDisplayFrame(rect);
                        this.E = rect.top;
                        Logger.logI("MallFragment", "fixed height " + this.E, "0");
                    }
                }
                if (com.xunmeng.pinduoduo.mall.c.s.bu()) {
                    HashMap hashMap2 = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "isAddStatusPlaceHolder", String.valueOf(isAddStatusPlaceHolder));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "getPlaceHolderHeight", String.valueOf(g));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "getStatusBarHeight", String.valueOf(ScreenUtil.getStatusBarHeight(activity)));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "getCutoutStatusBarHeight", String.valueOf(com.xunmeng.pinduoduo.util.af.f(activity)));
                    if (com.xunmeng.pinduoduo.mall.c.s.bv()) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "afterFixStatusHeight", String.valueOf(this.E));
                    }
                    if (!TextUtils.isEmpty(str)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "stage", str);
                    }
                    com.xunmeng.pinduoduo.common.track.a.a().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30020")).d(51000).f("status bar 0").g(hashMap2).l();
                    Logger.logI("MallFragment", "mStatusHeight < 0 , isAddStatusPlaceHolder:" + isAddStatusPlaceHolder + ";statusBarHeight:" + g + "afterFixStatusHeight:" + this.E, "0");
                }
            }
        }
    }

    private void ge(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, bS, false, 9135).f1422a) {
            return;
        }
        this.C.setCustomOnScrollChangeListener(new com.xunmeng.pinduoduo.widget.nested.a.c(this) { // from class: com.xunmeng.pinduoduo.mall.ap

            /* renamed from: a  reason: collision with root package name */
            private final MallFragment f17350a;

            @Override // com.xunmeng.pinduoduo.widget.nested.a.c
            public void onScrollChanged(int i, int i2, int i3, int i4) {
                this.f17350a.dO(i, i2, i3, i4);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17350a = this;
            }
        });
        this.C.setIsHeaderInstanceOfNestedScrollingChild(true);
        com.xunmeng.pinduoduo.mall.entity.au k = new au.a().a(getContext()).b(this.ck).c(this.e).d(this.bh).e(this.ax).f(getActivity()).g(getReferPageContext()).h(this.fo).j(gj()).i(new WeakReference<>(this)).k();
        if (this.C != null) {
            if (this.t == null) {
                this.t = new com.xunmeng.pinduoduo.mall.b.au(k, this.fo, this.C, this);
                this.t.i(false);
            } else {
                this.t.g(k, this.fo, this.C, this);
            }
        }
        this.k = view.findViewById(R.id.pdd_res_0x7f091021);
        this.k.setOnClickListener(this.t.f());
        this.t.registerAdapterDataObserver(this.fe);
        this.s = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09122a);
        this.s.setAdapter(this.t);
        this.s.setPadding(0, this.E, 0, 0);
        this.H = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a4f);
        this.J = view.findViewById(R.id.pdd_res_0x7f090331);
        this.I = view.findViewById(R.id.pdd_res_0x7f09033d);
        this.K = view.findViewById(R.id.pdd_res_0x7f091018);
        this.am = view.findViewById(R.id.pdd_res_0x7f090255);
        hQ("initTitleBar");
    }

    private void gf(final int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9139).f1422a || this.q) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Mall, "MallFragment#updateViewPagerHeight", new Runnable() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.25

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17316a;

            @Override // java.lang.Runnable
            public void run() {
                String str;
                int i2 = 0;
                if (!com.android.efix.d.c(new Object[0], this, f17316a, false, 8968).f1422a && MallFragment.this.x != null) {
                    String q = MallFragment.this.x.q(i);
                    if (MallFragment.this.hI() != null) {
                        str = MallFragment.this.hI().getPageType();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    boolean hP = MallFragment.this.hP(q, str);
                    if (com.xunmeng.pinduoduo.mall.c.s.u() && MallFragment.this.R != null && !TextUtils.equals(q, "mall_goods")) {
                        if (MallFragment.this.bk && hP) {
                            i2 = MallFragment.eV;
                        } else {
                            i2 = MallFragment.this.R.w();
                        }
                        if (MallFragment.this.U.getVisibility() == 0) {
                            i2 += MallFragment.eU;
                        }
                    } else if (MallFragment.this.R != null && (!MallFragment.this.bk || !hP)) {
                        i2 = MallFragment.this.R.w();
                    }
                    int i3 = MallFragment.this.v.getLayoutParams().height - i2;
                    if (MallFragment.this.u.getLayoutParams().height != i3) {
                        MallFragment.this.u.getLayoutParams().height = i3;
                        MallFragment.this.u.requestLayout();
                    }
                }
            }
        });
    }

    private void gg() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9144).f1422a) {
            return;
        }
        if (!this.aW) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ty", "0");
            return;
        }
        Context context = getContext();
        if (context != null) {
            com.xunmeng.pinduoduo.mall.entity.n d = new n.a().a(this.ck).c(this.fq).d();
            com.xunmeng.pinduoduo.mall.entity.ay c2 = new ay.a().b(this.fo).a(getActivity()).c();
            this.A = new MallExpandPageView(context, d, this.aC, this);
            this.A.disableLazy();
            this.A.updateMallHomePageInfo(c2);
            String str = null;
            try {
                str = com.xunmeng.pinduoduo.aop_defensor.k.a(com.xunmeng.pinduoduo.aop_defensor.k.a(this.bh).optString("mall_info")).getString("mall_name");
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            StringBuilder sb = new StringBuilder(com.xunmeng.pinduoduo.mall.c.ah.y());
            sb.append("mall_id=");
            sb.append(this.ck);
            sb.append("&is_parallel_load=1");
            sb.append("&");
            sb.append("msn");
            sb.append("=");
            sb.append(this.e);
            if (!TextUtils.isEmpty(gj())) {
                sb.append("&refer_page_sn=");
                sb.append(gj());
            }
            if (!TextUtils.isEmpty(this.aI)) {
                sb.append("&");
                sb.append("pr_page_from");
                sb.append("=");
                sb.append(this.aI);
            }
            if (!TextUtils.isEmpty(this.ac)) {
                sb.append("&");
                sb.append("_x_query");
                sb.append("=");
                sb.append(this.ac);
            }
            if (!TextUtils.isEmpty(str)) {
                sb.append("&mall_name=");
                sb.append(str);
            }
            sb.append("&update_group_ui=1");
            if (com.xunmeng.pinduoduo.mall.c.s.bt()) {
                Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(getPageContext(), "page_id");
                if (h instanceof String) {
                    sb.append("&page_id=");
                    sb.append(h);
                }
            }
            this.A.initPageInfo(this, sb.toString());
            Logger.logD(com.pushsdk.a.d, "\u0005\u00073TY", "0");
            ((ViewGroup) this.rootView).addView(this.A);
            this.A.setVisibility(8);
        }
        hQ("initPreHomePage");
    }

    private void gh() {
        Context context;
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9151).f1422a || (context = getContext()) == null) {
            return;
        }
        WeakReference<BaseFragment> weakReference = new WeakReference<>(this);
        this.y = new MallProductPageView(context, new g.a().c(this.ck).d(this.e).b(this.bh).e(this.N).f(this.O).h(this.az).i(this.m).a(weakReference).k(this.bY).j(this.fo).n(this.aC).o(this.aD).g(gj()).l(this.p).p(), (Bundle) com.xunmeng.pinduoduo.arch.foundation.b.f.c(weakReference).h(aq.f17352a).h(com.xunmeng.pinduoduo.mall.c.f17438a).h(d.f17538a).h(e.f17539a).j(null));
        this.y.getProductTabInfo().o();
        this.y.H(this.f);
        this.y.I(this.aH, this.aL);
        this.o.f(this.y.getLocalGroupCallback());
        if (this.x != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.x.b, "mall_goods", this.y);
        }
        hQ("initProductPage");
    }

    private void gi() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9160).f1422a) {
            return;
        }
        this.x = new com.xunmeng.pinduoduo.mall.b.x(this, this.R, this.fo, this.bY, this.aC, this.aD, this.aB, this.aI);
        if (this.R != null) {
            this.R.j(this.u);
            this.R.l(this.x.r(), this.x.s(), null, false, null);
        }
        this.x.registerDataSetObserver(this.ff);
        if (this.u != null) {
            this.u.addOnPageChangeListener(this.ft);
        }
        hQ("initMallViewPager");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String gj() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9163);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        Map<String, String> referPageContext = getReferPageContext();
        hQ("getReferPageSn");
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(referPageContext, "refer_page_sn");
    }

    private void gk() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9170).f1422a) {
            return;
        }
        this.co = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(getReferPageContext(), "refer_page_el_sn");
        hQ("initReferPageElSn");
    }

    private void gl() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9172).f1422a || this.rootView == null) {
            return;
        }
        this.v.getLayoutParams().height = this.w + cu();
        this.v.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gm(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9175).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.mall.c.s.ax()) {
            gn(i);
        } else {
            go(i);
        }
    }

    private void gn(int i) {
        com.xunmeng.pinduoduo.interfaces.l pageContentController;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9177).f1422a) {
            return;
        }
        boolean cw = cw();
        View view = null;
        if (this.x != null) {
            view = this.x.c(i);
        }
        if (view instanceof MallTabPageView) {
            ((MallTabPageView) view).e(cw);
        } else if ((view instanceof MallExpandPageView) && !cw && (pageContentController = ((MallExpandPageView) view).getPageContentController()) != null) {
            pageContentController.E();
        }
    }

    private void go(int i) {
        View view;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9178).f1422a) {
            return;
        }
        boolean cv = cv();
        View view2 = null;
        if (this.x != null) {
            view = this.x.c(i);
        } else {
            view = null;
        }
        if (view instanceof MallProductPageView) {
            ((MallProductPageView) view).e(cv);
        } else if (view instanceof MallCommentPageView) {
            ((MallCommentPageView) view).e(cv);
        } else if ((view instanceof MallDefaultSortPageView) && this.z != null) {
            this.z.e(cv);
        } else {
            if (this.u != null) {
                view2 = this.x.c(this.u.getCurrentItem());
            }
            if (view2 instanceof MallExpandPageView) {
                if (cv) {
                    if (this.C != null) {
                        this.C.scrollTo(0, this.C.getHeaderHeight());
                        return;
                    }
                    return;
                }
                com.xunmeng.pinduoduo.interfaces.l pageContentController = ((MallExpandPageView) view2).getPageContentController();
                if (pageContentController != null) {
                    pageContentController.E();
                }
            }
        }
    }

    private void gp() {
        boolean z;
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9194).f1422a && this.R != null && this.C != null) {
            boolean z2 = true;
            if (this.q) {
                if (this.aP) {
                    int scrollY = this.C.getScrollY();
                    int headerHeight = this.C.getHeaderHeight();
                    gq((scrollY < headerHeight || headerHeight <= 0 || !this.bk) ? false : false, scrollY, ScreenUtil.dip2px(60.0f));
                }
                this.R.o(false);
                gV();
                return;
            }
            int scrollY2 = this.C.getScrollY();
            if (cv() && this.bk) {
                z = true;
            } else {
                z = false;
            }
            if (this.t != null) {
                this.t.q(scrollY2);
            }
            this.R.o(z);
            if (z) {
                this.bo = false;
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(ca()); i++) {
                    this.R.z(i, 1.0f);
                }
                this.R.h();
                gV();
                if (!this.bb) {
                    hs(true);
                }
                this.bb = true;
            } else {
                int gU = gU();
                ViewGroup.LayoutParams layoutParams = this.av.getLayoutParams();
                layoutParams.height = gU;
                this.av.setLayoutParams(layoutParams);
                ViewGroup.LayoutParams layoutParams2 = this.aw.getLayoutParams();
                layoutParams2.height = gU;
                this.aw.setLayoutParams(layoutParams2);
                if (this.bb) {
                    hs(false);
                }
                this.bb = false;
            }
            gq(z, scrollY2, ScreenUtil.dip2px(60.0f));
        }
    }

    private void gq(boolean z, float f, float f2) {
        float f3;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Float(f), new Float(f2)}, this, bS, false, 9201).f1422a) {
            return;
        }
        cI(!(!hm()));
        if (!this.bk) {
            f2 -= ScreenUtil.dip2px(40.0f);
        }
        float f4 = f / f2;
        float f5 = 1.0f;
        float min = Math.min(f4, 1.0f);
        View view = this.k;
        if (min > 0.5f) {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        ImageView imageView = this.av;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = min;
        }
        imageView.setAlpha(f3);
        View view2 = this.aw;
        if (!z) {
            f5 = min;
        }
        view2.setAlpha(f5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gr */
    public void dM() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9217).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_id", this.ck);
        this.bu = new com.xunmeng.pinduoduo.app_bubble.x(getActivity(), this, (ViewGroup) this.rootView, 60, "/mall_page.html?mall_id=" + this.ck + "&msn=" + this.e, "10039", hashMap);
        this.bu.f();
    }

    private void gs() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9227).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.mall.c.s.bd()) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Mall, "MallFragment#showMallInfoView", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.g

                /* renamed from: a  reason: collision with root package name */
                private final MallFragment f17645a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17645a.dM();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17645a = this;
                }
            }, 200L);
        } else {
            dM();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gt(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9234).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(this.ck)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073U6", "0");
            cN(-1);
            com.xunmeng.pinduoduo.common.track.a.a().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30020")).d(48701).c(getContext()).f("LoadMallMainApi Error,MallId is Empty").l();
            return;
        }
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).b();
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).y("combination_request_start");
        this.i.I(z, gj(), this.ay, this.aL, this.ac, this.N, this.P, this.fl, this.aX);
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).y("category_request_start");
        this.i.J();
        if (!z) {
            com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).y("mall_product_parall_flag");
            gL();
        }
        if (com.xunmeng.pinduoduo.mall.c.ag.e()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Mall, "MallFragment#loadMallMainApi", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.h

                /* renamed from: a  reason: collision with root package name */
                private final MallFragment f17646a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17646a.dL();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17646a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gu() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9240).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "98613");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_section", "header");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "op", EventStat.Op.CLICK.value());
        EventTrackSafetyUtils.trackEvent(this, (IEvent) null, hashMap);
        gv(hashMap);
    }

    private void gv(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, bS, false, 9243).f1422a) {
            return;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(ca());
        String str = com.pushsdk.a.d;
        for (int i = 0; i < u; i++) {
            MallTabInfo mallTabInfo = (MallTabInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(ca(), i);
            if (mallTabInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.R("mall_goods", mallTabInfo.getType())) {
                str = fC(mallTabInfo.getYellowPromoTips());
            }
        }
        ForwardProps forwardProps = new ForwardProps("mall_search_result.html");
        forwardProps.setType("pdd_mall_search");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mall_id", this.ck);
            jSONObject.put("coupons", str);
            jSONObject.put("isMemberCoupon", this.ab);
            jSONObject.put("oc_promotion_tag", this.aC);
            if (com.xunmeng.pinduoduo.mall.c.s.y()) {
                jSONObject.put("collect_assistance_lego", this.bP);
            }
            this.aE.c(jSONObject);
            jSONObject.put("msn", this.e);
            com.xunmeng.pinduoduo.mall.o.d.d();
            if (this.y != null) {
                jSONObject.put("main_product_list_type", this.y.getCurrentListType());
            }
            if (this.bn) {
                jSONObject.put("has_other_list_type", com.xunmeng.pinduoduo.aop_defensor.l.y(this.bl, 0));
            } else if (this.bm) {
                jSONObject.put("has_other_list_type", 1);
            }
            jSONObject.put("mall_is_combined_mode", com.xunmeng.pinduoduo.mall.combiner_order.aa.c(this.bs, "mall_goods"));
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        forwardProps.setProps(jSONObject.toString());
        if (com.xunmeng.pinduoduo.mall.c.s.d()) {
            com.xunmeng.pinduoduo.mall.m.d.f(this.ck).n();
        }
        if (com.xunmeng.pinduoduo.mall.c.s.bk()) {
            RouterService.getInstance().builder(getActivity(), "mall_search_result.html").C(0, 0).s(jSONObject).r();
        } else {
            com.xunmeng.pinduoduo.router.e.a(getActivity(), forwardProps, map);
        }
    }

    private void gx(com.xunmeng.pinduoduo.mall.entity.q qVar) {
        if (com.android.efix.d.c(new Object[]{qVar}, this, bS, false, 22305).f1422a || !com.xunmeng.pinduoduo.mall.c.s.bN() || this.V == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (qVar == null) {
            this.V.F(arrayList);
            gy(arrayList2);
        } else if (com.xunmeng.pinduoduo.fastjs.utils.b.a(qVar.b)) {
            this.V.F(arrayList);
            gy(arrayList2);
        } else {
            List<q.a> list = qVar.b;
            this.V.F(com.xunmeng.pinduoduo.mall.p.a.a(list).b(j.f17758a).f());
            gy(list);
        }
    }

    private void gz() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9268).f1422a) {
            return;
        }
        this.aN = true;
        hQ("initABConfig");
    }

    private void hA(int i) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9530).f1422a && this.x != null) {
            View c2 = this.x.c(i);
            if (c2 instanceof MallTabPageView) {
                ((MallTabPageView) c2).aG();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hB(int i) {
        View c2;
        Collection<View> e;
        boolean z;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9531).f1422a && this.x != null && (c2 = this.x.c(i)) != null && (e = this.x.e()) != null) {
            for (View view : e) {
                if (view instanceof MallTabPageView) {
                    MallTabPageView mallTabPageView = (MallTabPageView) view;
                    if (view == c2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mallTabPageView.f(z);
                }
            }
        }
    }

    private void hC(com.xunmeng.pinduoduo.mall.entity.at atVar) {
        if (!com.android.efix.d.c(new Object[]{atVar}, this, bS, false, 9532).f1422a && this.X != null && this.X.getVisibility() == 8) {
            if (this.at == null) {
                this.at = new com.xunmeng.pinduoduo.mall.view.aj(this.au, getContext());
            }
            if (atVar != null && !com.xunmeng.pinduoduo.mall.combiner_order.aa.d(this.bs)) {
                this.at.e(atVar);
            }
        }
    }

    private void hD() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9533).f1422a) {
            return;
        }
        if (getContext() != null) {
            this.I.setBackgroundColor(com.xunmeng.pinduoduo.mall.c.ac.b("#A6151516"));
        }
        if (this.n != null) {
            this.n.w(-1);
        }
        if (this.ap != null) {
            this.ap.o(new in.srain.cube.views.ptr.c() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.7

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f17323a;

                @Override // in.srain.cube.views.ptr.c
                public void g(PtrFrameLayout ptrFrameLayout, boolean z, byte b2, in.srain.cube.views.ptr.a.a aVar) {
                    if (com.android.efix.d.c(new Object[]{ptrFrameLayout, new Byte(z ? (byte) 1 : (byte) 0), new Byte(b2), aVar}, this, f17323a, false, 8921).f1422a) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = MallFragment.this.H.getLayoutParams();
                    layoutParams.height = MallFragment.this.fc + aVar.d;
                    MallFragment.this.H.setLayoutParams(layoutParams);
                    ViewGroup.LayoutParams layoutParams2 = MallFragment.this.I.getLayoutParams();
                    layoutParams2.height = MallFragment.this.fc + aVar.d;
                    MallFragment.this.I.setLayoutParams(layoutParams2);
                }

                @Override // in.srain.cube.views.ptr.c
                public void c(PtrFrameLayout ptrFrameLayout) {
                }

                @Override // in.srain.cube.views.ptr.c
                public void d(PtrFrameLayout ptrFrameLayout) {
                }

                @Override // in.srain.cube.views.ptr.c
                public void e(PtrFrameLayout ptrFrameLayout) {
                }

                @Override // in.srain.cube.views.ptr.c
                public void f(PtrFrameLayout ptrFrameLayout) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hE(int i) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9534).f1422a && this.x != null && this.ag != i) {
            if (this.t != null) {
                this.t.F(false);
            }
            hr(i);
            this.x.p(i);
            if (this.p != null) {
                this.p.e();
            }
            gf(this.ag);
            if (com.xunmeng.pinduoduo.mall.combiner_order.aa.d(this.bs) && this.V != null) {
                MallProductPageView hI = hI();
                com.xunmeng.pinduoduo.mall.combiner_order.aa aaVar = (com.xunmeng.pinduoduo.mall.combiner_order.aa) com.xunmeng.pinduoduo.mall.c.r.a(this.bs, i);
                if (hI != null && aaVar != null && aaVar.b) {
                    this.V.setVisible(0);
                } else {
                    this.V.setVisible(8);
                }
            }
        }
    }

    private void hF() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9535).f1422a) {
            return;
        }
        this.i.O(new CMTCallback<com.xunmeng.pinduoduo.mall.entity.s>() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.8

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17324a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.mall.entity.s sVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), sVar}, this, f17324a, false, 8923).f1422a) {
                    return;
                }
                if (sVar != null && sVar.c != null && sVar.c.getTemplateContent() != null) {
                    if (1 != sVar.f17614a && 2 != sVar.f17614a) {
                        if (3 == sVar.f17614a && sVar.b != null && MallFragment.this.i != null) {
                            JsonObject jsonObject = new JsonObject();
                            jsonObject.add("data_fav", sVar.b);
                            com.xunmeng.pinduoduo.mall.g.a.b(MallFragment.this.getContext(), "LEGO_RED_POCKET_AFTER_FAV_V2", jsonObject, sVar.c);
                            return;
                        } else if (com.xunmeng.pinduoduo.mall.c.s.ah()) {
                            com.xunmeng.pinduoduo.mall.g.a.b(MallFragment.this.getContext(), "LEGO_RED_POCKET_AFTER_FAV", sVar.b, sVar.c);
                            return;
                        } else if (!com.xunmeng.pinduoduo.aop_defensor.l.R("100103", MallFragment.this.aa)) {
                            ToastUtil.showCustomToast(ImString.get(R.string.app_mall_attention_success), 17);
                            return;
                        } else {
                            return;
                        }
                    }
                    com.xunmeng.pinduoduo.mall.g.a.b(MallFragment.this.getContext(), "LEGO_RED_POCKET_AFTER_FAV", sVar.b, sVar.c);
                } else if (!com.xunmeng.pinduoduo.aop_defensor.l.R("100103", MallFragment.this.aa)) {
                    ToastUtil.showCustomToast(ImString.get(R.string.app_mall_attention_success), 17);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f17324a, false, 8926).f1422a) {
                    return;
                }
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R("100103", MallFragment.this.aa)) {
                    ToastUtil.showCustomToast(ImString.get(R.string.app_mall_attention_success), 17);
                }
                super.onFailure(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17324a, false, 8925).f1422a) {
                    return;
                }
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R("100103", MallFragment.this.aa)) {
                    ToastUtil.showCustomToast(ImString.get(R.string.app_mall_attention_success), 17);
                }
                super.onResponseError(i, httpError);
            }
        });
    }

    private void hG() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9536).f1422a) {
            return;
        }
        this.i.N(new CMTCallback<com.xunmeng.pinduoduo.mall.entity.r>() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.9

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17325a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.mall.entity.r rVar) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), rVar}, this, f17325a, false, 8927).f1422a && rVar != null && MallFragment.this.bg != null && MallFragment.this.t != null) {
                    MallFragment.this.t.M(rVar.f17613a);
                }
            }
        });
    }

    private void hH(boolean z) {
        int i = 0;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9538).f1422a && this.B != null) {
            View view = this.B;
            if (!z) {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MallProductPageView hI() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9541);
        if (c2.f1422a) {
            return (MallProductPageView) c2.b;
        }
        if (this.x != null && this.u != null) {
            View c3 = this.x.c(this.u.getCurrentItem());
            if (c3 instanceof MallProductPageView) {
                return (MallProductPageView) c3;
            }
        }
        return null;
    }

    private void hJ(String str, boolean z, JSONObject jSONObject) {
        JSONArray optJSONArray;
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), jSONObject}, this, bS, false, 9542).f1422a) {
            return;
        }
        HashSet hashSet = new HashSet();
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(BotMessageConstants.FAVORITE_CHANED, str)) {
            String optString = jSONObject.optString("goods_id");
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            hashSet.add(optString);
            this.bx.e.j(optString);
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("OrderCreatedNotification", str)) {
            String optString2 = jSONObject.optString("mall_id", com.pushsdk.a.d);
            String optString3 = jSONObject.optString("source_channel", com.pushsdk.a.d);
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R(optString2, this.ck) || !com.xunmeng.pinduoduo.aop_defensor.l.R(optString3, com.xunmeng.pinduoduo.mall.e.a.e) || (optJSONArray = jSONObject.optJSONArray("order_goods_info")) == null) {
                return;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                try {
                    String optString4 = optJSONArray.getJSONObject(i).optString("goods_id");
                    if (!TextUtils.isEmpty(optString4)) {
                        hashSet.add(optString4);
                    }
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }
        gN(false);
        if (this.x == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.x.d());
        while (V.hasNext()) {
            ((MallProductPageView) V.next()).V(new ArrayList(hashSet), z);
        }
    }

    private void hK(PromotionDialogCouponInfo.RegionPromotion regionPromotion) {
        if (com.android.efix.d.c(new Object[]{regionPromotion}, this, bS, false, 9543).f1422a) {
            return;
        }
        String str = null;
        if (regionPromotion != null) {
            str = regionPromotion.clickOperationType + com.pushsdk.a.d;
        }
        if (str != null && !TextUtils.isEmpty(str)) {
            char c2 = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
                case 49:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "1")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 50:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "2")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 51:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, GalerieService.APPID_C)) {
                        c2 = 1;
                        break;
                    }
                    break;
            }
            if (c2 != 0) {
                if (c2 != 1) {
                    this.i.E(regionPromotion, false);
                    bg.a().b("mall_MallFragment_handleMallCouponTake_default", hp(), 2000L);
                    return;
                }
                this.i.F(regionPromotion);
                cc();
                return;
            }
            ExtInfo extInfo = regionPromotion.extInfo;
            if (extInfo != null && !TextUtils.isEmpty(extInfo.getSubType())) {
                cd(extInfo.getSubType());
                return;
            } else {
                cc();
                return;
            }
        }
        this.i.E(regionPromotion, false);
        bg.a().b("mall_MallFragment_handleMallCouponTake", hp(), 2000L);
    }

    private void hL() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9544).f1422a) {
            return;
        }
        eR = ScreenUtil.dip2px(6.0f);
        hQ("setToolbarHeight");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hM() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9545).f1422a && com.xunmeng.pinduoduo.mall.c.s.j() && !com.aimi.android.common.auth.b.K() && this.y != null && TextUtils.equals(this.y.getProductTabInfo().b(), "mall_goods") && this.y.getProductTabInfo().c() != null) {
            this.bx.d = this.y.getProductTabInfo().c();
        }
    }

    private void hN() throws JSONException {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9546).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<String, Boolean> entry : this.bF.entrySet()) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g(entry.getValue())) {
                arrayList.add(entry.getKey());
            } else {
                arrayList2.add(entry.getKey());
            }
        }
        Message0 message0 = new Message0("KPDDMallSkuChanged");
        message0.put("selected_goods_list", com.xunmeng.pinduoduo.aop_defensor.k.c(arrayList.toString()));
        message0.put("unselected_goods_list", com.xunmeng.pinduoduo.aop_defensor.k.c(arrayList2.toString()));
        MessageCenter.getInstance().send(message0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hO(View view) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{view}, this, bS, false, 9547);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (this.bO != null && !TextUtils.isEmpty(com.xunmeng.pinduoduo.mall.c.ae.o(this.bO.e()))) {
            return false;
        }
        if (view instanceof MallProductPageView) {
            MallProductPageView mallProductPageView = (MallProductPageView) view;
            MallTabInfo c3 = mallProductPageView.getProductTabInfo().c();
            if (c3 == null) {
                if (this.U.f17879a != null) {
                    this.U.f17879a.setPartJiaGou(false);
                }
                this.U.g();
                return false;
            }
            RecyclerView recyclerView = mallProductPageView.i;
            if (c3.getJiaGouReductionInfo() != null && this.U.f17879a != null && mallProductPageView.h != null && mallProductPageView.h.d != null && mallProductPageView.h.d.f17879a != null) {
                mallProductPageView.h.d.f17879a.setPartJiaGou(true);
                mallProductPageView.h.d.f17879a.c(c3.getJiaGouReductionInfo(), this.ck);
                ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                    ((ConstraintLayout.LayoutParams) layoutParams).topMargin = ScreenUtil.dip2px(68.0f);
                    recyclerView.setLayoutParams(layoutParams);
                } else if (layoutParams instanceof RelativeLayout.LayoutParams) {
                    ((RelativeLayout.LayoutParams) layoutParams).topMargin = ScreenUtil.dip2px(38.0f);
                    recyclerView.setLayoutParams(layoutParams);
                }
                return true;
            }
        } else {
            if (this.U.f17879a != null) {
                this.U.f17879a.setPartJiaGou(false);
            }
            this.U.g();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hP(String str, String str2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, str2}, this, bS, false, 9548);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (!TextUtils.equals(str, "mall_goods") && !TextUtils.equals(str2, "discount_region")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hQ(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, bS, false, 9549).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.c.b.c(str, com.xunmeng.pinduoduo.mall.c.b.e());
    }

    private void hR(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, bS, false, 9550).f1422a || this.x == null) {
            return;
        }
        View f = this.x.f("mall_goods");
        if (f instanceof MallProductPageView) {
            ((MallProductPageView) f).ae((com.xunmeng.pinduoduo.mall.filter.f) JSONFormatUtils.fromJson(jSONObject.optString("filter_entity"), com.xunmeng.pinduoduo.mall.filter.f.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hS() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9552).f1422a) {
            return;
        }
        this.fh = false;
        if (this.fg == null) {
            this.fg = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.i.f.i()).h(ab.f17340a).h(ac.f17341a).j(null);
        }
        String str = (String) com.xunmeng.pinduoduo.mall.c.r.a(this.fg, this.ag);
        if (this.x != null) {
            this.bT = this.x.c(this.ag);
        }
        boolean dk = dk(str);
        if (dk && !this.fj) {
            NewEventTrackerUtils.with(getContext()).pageElSn(7234813).impr().track();
            this.fj = true;
        }
        View view = this.bT;
        if (view instanceof MallProductPageView) {
            MallProductPageView mallProductPageView = (MallProductPageView) view;
            if (mallProductPageView.h != null && mallProductPageView.h.d != null) {
                mallProductPageView.h.d.setMallId(this.ck);
            }
            this.U.g();
            if (dk) {
                if (mallProductPageView.h.d != null) {
                    if (mallProductPageView.h.d.f()) {
                        hT(mallProductPageView.i, ScreenUtil.dip2px(38.0f));
                        return;
                    } else {
                        hT(mallProductPageView.i, ScreenUtil.dip2px(0.0f));
                        return;
                    }
                }
                return;
            } else if (mallProductPageView.h.d != null) {
                if (mallProductPageView.h.d.e()) {
                    hT(mallProductPageView.i, ScreenUtil.dip2px(38.0f));
                    return;
                } else {
                    hT(mallProductPageView.i, ScreenUtil.dip2px(0.0f));
                    return;
                }
            } else {
                return;
            }
        }
        this.U.setMallId(this.ck);
        if (dk) {
            this.U.f();
        } else {
            this.U.e();
        }
    }

    private void hT(View view, int i) {
        if (com.android.efix.d.c(new Object[]{view, new Integer(i)}, this, bS, false, 9553).f1422a || view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).topMargin = i;
            view.setLayoutParams(layoutParams);
        }
    }

    private void hU() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9554).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Mall, "MallFragment#tryShowJinDian", new Runnable() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.10

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17296a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f17296a, false, 8928).f1422a) {
                    return;
                }
                MallFragment.this.hV();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void hV() {
        /*
            r8 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.android.efix.a r2 = com.xunmeng.pinduoduo.mall.MallFragment.bS
            r3 = 9555(0x2553, float:1.339E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r8, r2, r0, r3)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L10
            return
        L10:
            com.xunmeng.pinduoduo.mall.l.b r1 = r8.i
            com.xunmeng.pinduoduo.mall.entity.ag r1 = r1.f
            com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo r1 = r1.i()
            if (r1 != 0) goto L1b
            return
        L1b:
            com.xunmeng.pinduoduo.mall.entity.ae r2 = r1.goodsSearchInfo
            if (r2 != 0) goto L20
            return
        L20:
            boolean r3 = r8.fA
            if (r3 == 0) goto L25
            return
        L25:
            r3 = 1
            r8.fA = r3
            java.lang.String r3 = r8.ar
            com.xunmeng.pinduoduo.mall.entity.MallTabApi r1 = r1.getMallTabsInfoV2()
            if (r1 == 0) goto L6a
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 == 0) goto L3a
            java.lang.String r3 = r1.getDefaultType()
        L3a:
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L6a
            java.util.List r1 = r1.getMall_tab_list()
            r4 = 0
            r5 = 0
        L46:
            int r6 = com.xunmeng.pinduoduo.aop_defensor.l.u(r1)
            if (r4 >= r6) goto L6b
            java.lang.Object r6 = com.xunmeng.pinduoduo.aop_defensor.l.y(r1, r4)
            com.xunmeng.pinduoduo.mall.entity.MallTabInfo r6 = (com.xunmeng.pinduoduo.mall.entity.MallTabInfo) r6
            if (r4 != 0) goto L58
            boolean r5 = r6.isSupportCombined()
        L58:
            java.lang.String r7 = r6.getSubType()
            boolean r7 = com.xunmeng.pinduoduo.aop_defensor.l.R(r3, r7)
            if (r7 == 0) goto L67
            boolean r5 = r6.isSupportCombined()
            goto L6b
        L67:
            int r4 = r4 + 1
            goto L46
        L6a:
            r5 = 0
        L6b:
            android.widget.FrameLayout r1 = r8.X
            if (r1 != 0) goto L70
            return
        L70:
            com.xunmeng.pinduoduo.mall.view.aj r1 = r8.at
            if (r1 == 0) goto L83
            com.xunmeng.pinduoduo.mall.view.aj r1 = r8.at
            android.view.View r1 = r1.b
            if (r1 == 0) goto L83
            com.xunmeng.pinduoduo.mall.view.aj r1 = r8.at
            android.view.View r1 = r1.b
            r3 = 8
            com.xunmeng.pinduoduo.aop_defensor.l.T(r1, r3)
        L83:
            android.widget.FrameLayout r1 = r8.X
            r1.setVisibility(r0)
            android.widget.FrameLayout r0 = r8.X
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            if (r0 == 0) goto Lbf
            if (r5 == 0) goto La3
            com.xunmeng.pinduoduo.apollo.a r1 = com.xunmeng.pinduoduo.apollo.a.l()
            java.lang.String r3 = "app_mall.app_mall_jin_dian_xiang_guan_shang_pin_combine"
            java.lang.String r4 = "150"
            java.lang.String r1 = r1.y(r3, r4)
            int r1 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(r1)
            goto Lb3
        La3:
            com.xunmeng.pinduoduo.apollo.a r1 = com.xunmeng.pinduoduo.apollo.a.l()
            java.lang.String r3 = "app_mall.app_mall_jin_dian_xiang_guan_shang_pin"
            java.lang.String r4 = "95"
            java.lang.String r1 = r1.y(r3, r4)
            int r1 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(r1)
        Lb3:
            float r1 = (float) r1
            int r1 = com.xunmeng.pinduoduo.basekit.util.ScreenUtil.dip2px(r1)
            r0.height = r1
            android.widget.FrameLayout r1 = r8.X
            r1.setLayoutParams(r0)
        Lbf:
            android.content.Context r0 = r8.getContext()
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r0 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r0)
            r1 = 7234815(0x6e64ff, float:1.0138135E-38)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r0 = r0.pageElSn(r1)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r0 = r0.impr()
            r0.track()
            android.widget.FrameLayout r0 = r8.X
            com.google.gson.JsonElement r1 = r2.f17559a
            com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity r2 = r2.b
            com.xunmeng.pinduoduo.mall.MallFragment$11 r3 = new com.xunmeng.pinduoduo.mall.MallFragment$11
            r3.<init>()
            com.xunmeng.pinduoduo.mall.c.q.a(r0, r8, r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.MallFragment.hV():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hW(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, bS, false, 9556).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mall_id", this.ck);
            jSONObject.put("msn", this.e);
            jSONObject.put("current_query", str);
            jSONObject.put("propParams", this.bh);
            jSONObject.put("list_id", getListId());
            jSONObject.put("oc_promotion_tag", this.aC);
            if (!TextUtils.isEmpty(this.bP)) {
                jSONObject.put("collect_assistance_lego", this.bP);
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "refer_page_el_sn", "7234815");
        RouterService.getInstance().builder(getContext(), "mall_new_search_result.html").s(jSONObject).G(hashMap).x(0, this).r();
    }

    private void ha() {
        MallProductPageView.a pageTipRunnable;
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9466).f1422a) {
            return;
        }
        if (this.at != null) {
            this.at.f();
        }
        if (this.eX != null) {
            bg.a().h(this.eX);
        }
        if (this.y != null && (pageTipRunnable = this.y.getPageTipRunnable()) != null) {
            bg.a().h(pageTipRunnable);
        }
    }

    private void hb(boolean z, VisibleType visibleType) {
        com.xunmeng.pinduoduo.mall.model.a aVar;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), visibleType}, this, bS, false, 22356).f1422a && com.xunmeng.pinduoduo.mall.c.s.bN() && VisibleType.onResumeChange == visibleType && z && (aVar = this.fa) != null) {
            aVar.g();
        }
    }

    private void hc(boolean z, String str, HttpError httpError, PromotionDialogCouponInfo.RegionPromotion regionPromotion, String str2, boolean z2) {
        int i;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, httpError, regionPromotion, str2, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, bS, false, 9472).f1422a) {
            return;
        }
        if (!z) {
            if (httpError != null) {
                hd(str2);
                return;
            } else if (z2) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_mall_auto_take_coupon_failed));
                return;
            } else {
                hd(str2);
                return;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = null;
            try {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            if (regionPromotion == null) {
                return;
            }
            boolean optBoolean = jSONObject.optBoolean("button_clickable");
            String optString = jSONObject.optString("button_desc");
            String optString2 = jSONObject.optString("usable_count_text");
            regionPromotion.buttonClickable = optBoolean;
            regionPromotion.buttonDesc = optString;
            regionPromotion.buttonSubDesc = optString2;
            if (jSONObject != null) {
                i = jSONObject.optInt(Consts.ERRPR_CODE);
            } else {
                i = 0;
            }
            if (i != 0) {
                hd(str2);
                return;
            }
        }
        if (regionPromotion == null) {
            return;
        }
        regionPromotion.canTakeCount--;
        if (regionPromotion.canTakeCount < 0) {
            regionPromotion.canTakeCount = 0;
        }
        long j = regionPromotion.canTakeCount;
        if (j == 0) {
            if (regionPromotion.detailType != 2 && !TextUtils.isEmpty(regionPromotion.timeRuleDesc)) {
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_mall_take_success), regionPromotion.timeRuleDesc);
            }
        } else {
            String format = ImString.format(R.string.app_mall_take_coupon_success, Long.valueOf(j));
            SpannableString spannableString = new SpannableString(format);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(getResources().getColor(R.color.pdd_res_0x7f060351));
            int indexOf = format.indexOf(j + com.pushsdk.a.d);
            spannableString.setSpan(foregroundColorSpan, indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(String.valueOf(j)) + indexOf, 33);
            if (!TextUtils.isEmpty(regionPromotion.timeRuleDesc)) {
                com.xunmeng.pinduoduo.util.y.a(spannableString, regionPromotion.timeRuleDesc);
            }
        }
        Message0 message0 = new Message0("mall_take_coupon_notify_goods_fav");
        message0.put("mall_id", this.ck);
        message0.put("batch_sn", regionPromotion.batchSn);
        MessageCenter.getInstance().send(message0);
    }

    private void hd(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, bS, false, 9473).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = ImString.get(R.string.app_mall_take_coupon_default_error_toast);
        }
        ToastUtil.showCustomToast(str);
    }

    private void he(PromotionDialogCouponInfo.RegionPromotion regionPromotion, String str, boolean z) {
        String str2;
        int i;
        String str3;
        if (com.android.efix.d.c(new Object[]{regionPromotion, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9474).f1422a || regionPromotion == null) {
            return;
        }
        PromotionDialogCouponInfo j = this.eZ.j();
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(99797);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "coupon_type", String.valueOf(regionPromotion.detailType));
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_section", "mall_coupon_list");
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_element", "regionPromotion");
        if (z) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "coupon_use", str2);
        if (j != null) {
            i = j.getRegionPromotionIdx(regionPromotion.batchSn);
        } else {
            i = -1;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "idx", String.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = null;
            try {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            if (jSONObject != null) {
                str3 = jSONObject.optString("coupon_id");
            } else {
                str3 = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "coupon_id", str3);
        }
        EventTrackSafetyUtils.trackEvent(getActivity(), EventStat.Event.MALL_COUPON_CLICK, pageMap);
    }

    private void hf(CustomMallInfo customMallInfo, MallDecorationResponse.FavoriteInfo favoriteInfo, MallCombinationInfo mallCombinationInfo, List<com.xunmeng.pinduoduo.mall.entity.aq> list) {
        if (com.android.efix.d.c(new Object[]{customMallInfo, favoriteInfo, mallCombinationInfo, list}, this, bS, false, 9476).f1422a) {
            return;
        }
        this.eZ.d(customMallInfo.getCellCouponInfo(), customMallInfo.getDialogCouponInfo(), list);
        if (this.t != null) {
            this.t.D(customMallInfo.salesTip, favoriteInfo);
            this.t.x(customMallInfo.getActivities());
            this.t.m(this.eZ);
            this.t.u(mallCombinationInfo);
        }
        if (this.am.getVisibility() == 0) {
            hk();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hg(boolean z, ICommonCallBack iCommonCallBack, String str, String str2, int i) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), iCommonCallBack, str, str2, new Integer(i)}, this, bS, false, 9488).f1422a) {
            return;
        }
        if (z && i != 1 && this.y != null) {
            this.y.N();
        }
        this.i.w(this.d, z, iCommonCallBack, this.ax, str, str2);
    }

    private void hh(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9494).f1422a) {
            return;
        }
        View view = this.bT;
        if (view instanceof MallProductPageView) {
            MallProductPageView mallProductPageView = (MallProductPageView) view;
            ViewGroup.LayoutParams layoutParams = mallProductPageView.i.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (z) {
                    layoutParams2.topMargin = ScreenUtil.dip2px(38.0f);
                } else {
                    layoutParams2.topMargin = ScreenUtil.dip2px(0.0f);
                }
                mallProductPageView.i.setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hi() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9495).f1422a) {
            return;
        }
        boolean z2 = true;
        if (!this.bp && this.bj == 1) {
            hS();
            int hw = hw();
            int hv = hv();
            boolean z3 = this.fi;
            if (hw >= 0 && hv > hw) {
                z = true;
            } else {
                z = false;
            }
            this.fi = z;
            if (this.U.getVisibility() == 8 && !this.fi && hw >= 0 && hv >= hw) {
                this.fi = true;
            }
            if (this.fh && this.fi != z3) {
                hh(z3);
            }
        }
        if (!this.q && !this.bp && this.bk && this.R != null && this.V != null && this.y != null && !this.y.J()) {
            if (this.bq && this.R != null) {
                this.bq = false;
                this.R.h();
                return;
            }
            int hw2 = hw();
            z2 = (hw2 < 0 || hv() <= hw2) ? false : false;
            MallProductPageView hI = hI();
            if (hI != null) {
                hI.setFloatTabVisible(!z2);
            }
            hS();
            if (z2) {
                this.R.o(false);
                return;
            }
            boolean cv = cv();
            cw();
            if (this.R != null) {
                this.R.C(cv);
            }
            if (cv && ((hI == null && this.y != null && this.y.l()) || (hI != null && hI.l()))) {
                if (!this.by || !this.V.E()) {
                    cZ();
                    this.V.setCouponTvVisibility(0);
                }
            } else if (cv) {
                if (!this.by || !this.V.E()) {
                    cZ();
                    this.V.setCouponTvVisibility(0);
                }
            } else if (!cv && this.R != null && !this.R.i()) {
                hj();
                this.V.setCouponTvVisibility(8);
            } else if (!cv) {
                this.V.setCouponTvVisibility(8);
            }
            this.by = cv;
            fW();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hj() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9500).f1422a) {
            return;
        }
        this.bo = false;
        if (this.bw == null) {
            this.bw = ValueAnimator.ofFloat(0.0f, 1.0f);
            if (this.bw != null) {
                this.bw.setDuration(250L);
                com.xunmeng.pinduoduo.mall.c.h.a();
                this.bw.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.mall.v

                    /* renamed from: a  reason: collision with root package name */
                    private final MallFragment f17874a;

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        this.f17874a.dx(valueAnimator);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17874a = this;
                    }
                });
                this.bw.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.5

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f17321a;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (com.android.efix.d.c(new Object[]{animator}, this, f17321a, false, 8924).f1422a) {
                            return;
                        }
                        super.onAnimationEnd(animator);
                        MallFragment.this.bp = false;
                        if (MallFragment.this.u != null) {
                            MallFragment.this.u.setSlideEnable(MallFragment.this.bd);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        if (com.android.efix.d.c(new Object[]{animator}, this, f17321a, false, 8920).f1422a) {
                            return;
                        }
                        super.onAnimationStart(animator);
                        MallFragment.this.bp = true;
                    }
                });
            }
        }
        this.bw.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hk() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9502).f1422a && !this.as && !this.aU) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.am, 8);
            hideLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hl() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9503).f1422a && this.bu != null) {
            this.bu.c(65);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hn() {
        boolean z;
        int i;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9507).f1422a || this.q) {
            return;
        }
        int hw = hw();
        int hv = hv();
        if (hw == -1) {
            if (this.u != null) {
                MallDisableSlideViewPage mallDisableSlideViewPage = this.u;
                if (this.bd && !this.bo) {
                    z2 = true;
                }
                mallDisableSlideViewPage.setSlideEnable(z2);
            }
            if (this.R != null) {
                this.R.q(this.S);
                return;
            }
            return;
        }
        if (hw >= 0 && hv > hw) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.u != null) {
                this.u.setSlideEnable(false);
            }
        } else {
            RecyclerView.ViewHolder hx = hx(hw);
            if (hx instanceof com.xunmeng.pinduoduo.mall.recommend.b) {
                int top = hx.itemView.getTop();
                RecyclerView.ViewHolder viewHolder = null;
                if (this.y != null) {
                    viewHolder = this.y.getSortHeaderHolder();
                }
                if (viewHolder != null) {
                    i = viewHolder.itemView.getHeight();
                } else {
                    i = 0;
                }
                if (top >= this.G + i) {
                    if (this.u != null) {
                        MallDisableSlideViewPage mallDisableSlideViewPage2 = this.u;
                        if (this.bd && !this.bo) {
                            z2 = true;
                        }
                        mallDisableSlideViewPage2.setSlideEnable(z2);
                    }
                } else if (this.u != null) {
                    this.u.setSlideEnable(false);
                }
            }
        }
        if (!this.L && this.y != null) {
            this.y.setFloatTabVisible(!z);
        }
    }

    private void ho() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9511).f1422a && this.x != null) {
            View c2 = this.x.c(this.ag);
            if (c2 instanceof MallExpandPageView) {
                MallExpandPageView mallExpandPageView = (MallExpandPageView) c2;
                com.xunmeng.pinduoduo.interfaces.l pageContentController = mallExpandPageView.getPageContentController();
                if (mallExpandPageView.isWebContainer()) {
                    if (pageContentController instanceof WebFragment) {
                        try {
                            WebFragment webFragment = (WebFragment) pageContentController;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("mall_id", this.ck);
                            if (webFragment.c() != null) {
                                AMNotification.get().sendNotification(webFragment.c().p(), "kPDDMallRefreshNotification", jSONObject);
                            }
                        } catch (JSONException e) {
                            Logger.e("MallFragment", e);
                        }
                    }
                } else if (pageContentController != null) {
                    pageContentController.J();
                }
            }
        }
    }

    private c hp() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9514);
        if (c2.f1422a) {
            return (c) c2.b;
        }
        if (this.eX == null) {
            this.eX = new c(null);
        }
        return this.eX;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r3, "auto_take_fav_coupon") != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void hq() {
        /*
            r7 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.android.efix.a r2 = com.xunmeng.pinduoduo.mall.MallFragment.bS
            r3 = 9516(0x252c, float:1.3335E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r7, r2, r0, r3)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L10
            return
        L10:
            java.lang.String r1 = r7.aA
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r2 = ""
            if (r1 == 0) goto L22
            java.lang.String r0 = "\u0005\u00073UB"
            java.lang.String r1 = "0"
            com.tencent.mars.xlog.PLog.logI(r2, r0, r1)
            return
        L22:
            java.lang.String r1 = r7.aA     // Catch: org.json.JSONException -> L37
            org.json.JSONObject r1 = com.xunmeng.pinduoduo.aop_defensor.k.a(r1)     // Catch: org.json.JSONException -> L37
            java.lang.String r3 = "action_name"
            java.lang.String r3 = r1.optString(r3)     // Catch: org.json.JSONException -> L37
            java.lang.String r4 = "action_params"
            java.lang.String r2 = r1.optString(r4)     // Catch: org.json.JSONException -> L35
            goto L3c
        L35:
            r1 = move-exception
            goto L39
        L37:
            r1 = move-exception
            r3 = r2
        L39:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1)
        L3c:
            r1 = -1
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.i(r3)
            r5 = -2131725838(0xffffffff80f071f2, float:-2.2081395E-38)
            r6 = 1
            if (r4 == r5) goto L57
            r0 = 1952512078(0x7460f84e, float:7.129582E31)
            if (r4 == r0) goto L4d
            goto L60
        L4d:
            java.lang.String r0 = "auto_take_coupon"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r3, r0)
            if (r0 == 0) goto L60
            r0 = 1
            goto L61
        L57:
            java.lang.String r4 = "auto_take_fav_coupon"
            boolean r3 = com.xunmeng.pinduoduo.aop_defensor.l.R(r3, r4)
            if (r3 == 0) goto L60
            goto L61
        L60:
            r0 = -1
        L61:
            if (r0 == 0) goto Lb0
            if (r0 == r6) goto L66
            goto Lbe
        L66:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Lbe
            org.json.JSONObject r0 = com.xunmeng.pinduoduo.aop_defensor.k.a(r2)     // Catch: org.json.JSONException -> Lab
            java.lang.String r1 = "batch_sn"
            java.lang.String r0 = r0.optString(r1)     // Catch: org.json.JSONException -> Lab
            r1 = 0
            com.xunmeng.pinduoduo.mall.entity.CustomMallInfo r2 = r7.h     // Catch: org.json.JSONException -> Lab
            if (r2 == 0) goto L85
            com.xunmeng.pinduoduo.mall.entity.CustomMallInfo r1 = r7.h     // Catch: org.json.JSONException -> Lab
            com.xunmeng.pinduoduo.mall.entity.PromotionDialogCouponInfo r1 = r1.getDialogCouponInfo()     // Catch: org.json.JSONException -> Lab
            com.xunmeng.pinduoduo.mall.entity.PromotionDialogCouponInfo$RegionPromotion r1 = com.xunmeng.pinduoduo.mall.c.al.j(r0, r1)     // Catch: org.json.JSONException -> Lab
        L85:
            if (r1 != 0) goto L88
            goto Lbe
        L88:
            boolean r0 = com.aimi.android.common.auth.b.K()     // Catch: org.json.JSONException -> Lab
            if (r0 != 0) goto L8f
            goto Lbe
        L8f:
            android.os.Bundle r0 = new android.os.Bundle     // Catch: org.json.JSONException -> Lab
            r0.<init>()     // Catch: org.json.JSONException -> Lab
            java.lang.String r2 = "key_login_bundle"
            r0.putSerializable(r2, r1)     // Catch: org.json.JSONException -> Lab
            com.xunmeng.pinduoduo.api_login.b.a r1 = com.xunmeng.pinduoduo.api_login.b.a.a()     // Catch: org.json.JSONException -> Lab
            com.xunmeng.pinduoduo.api_login.interfaces.c r1 = r1.b()     // Catch: org.json.JSONException -> Lab
            android.content.Context r2 = r7.getContext()     // Catch: org.json.JSONException -> Lab
            r3 = 1011(0x3f3, float:1.417E-42)
            r1.b(r2, r3, r0)     // Catch: org.json.JSONException -> Lab
            goto Lbe
        Lab:
            r0 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0)
            goto Lbe
        Lb0:
            com.xunmeng.pinduoduo.mall.bg r0 = com.xunmeng.pinduoduo.mall.bg.a()
            com.xunmeng.pinduoduo.mall.z r1 = new com.xunmeng.pinduoduo.mall.z
            r1.<init>(r7)
            java.lang.String r2 = "mall_parseMallAction"
            r0.d(r2, r1)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.MallFragment.hq():void");
    }

    private void hr(int i) {
        MallTabInfo mallTabInfo;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int b2;
        String str;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9517).f1422a) {
            return;
        }
        if (this.x != null) {
            mallTabInfo = (MallTabInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.x.t(), i);
        } else {
            mallTabInfo = null;
        }
        if (mallTabInfo == null) {
            return;
        }
        if (!TextUtils.isEmpty(mallTabInfo.getBgImage()) && !TextUtils.isEmpty(mallTabInfo.getBgColor())) {
            z = true;
        } else {
            z = false;
        }
        this.ba = z;
        if (this.n != null) {
            this.n.q(z);
        }
        boolean z5 = !hm();
        com.xunmeng.pinduoduo.mall.b.x xVar = this.x;
        int i7 = this.ag;
        if (this.bb && !z5) {
            z2 = true;
        } else {
            z2 = false;
        }
        xVar.v(i, i7, z2);
        if (this.u != null) {
            this.ag = this.u.getCurrentItem();
        }
        if (this.t != null) {
            this.t.r(true);
        }
        int i8 = 8;
        if (this.M) {
            ImageView imageView = this.H;
            if (this.ba) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i4);
            View view = this.I;
            if (this.ba) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i5);
        }
        cI(!z5);
        if (this.R != null) {
            com.xunmeng.pinduoduo.mall.widget.i iVar = this.R;
            if (z5) {
                i3 = -1;
            } else {
                i3 = 0;
            }
            iVar.p(i3);
        }
        if (!this.ba && (!this.aP || !this.aQ)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (this.n != null) {
            this.n.l(z5, z3);
        }
        dc(null);
        cy(z5);
        View view2 = this.K;
        if (this.ba) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view2, i2);
        if (this.ba && !TextUtils.isEmpty(mallTabInfo.getBgColor())) {
            this.K.setBackgroundColor(com.xunmeng.pinduoduo.mall.c.ac.b(mallTabInfo.getBgColor()));
        }
        ImageView imageView2 = this.an;
        if (this.ba) {
            i8 = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, i8);
        if (this.ba) {
            if (!this.bc) {
                if (this.aP) {
                    this.an.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    GlideUtils.with(getContext()).load(mallTabInfo.getBgImage()).into(this.an);
                } else {
                    GlideUtils.with(getContext()).load(mallTabInfo.getBgImage()).crossFade(true).asBitmap().into(com.xunmeng.pinduoduo.mall.c.u.c(getContext(), this.an));
                }
            }
            this.bc = true;
        }
        View view3 = this.ai;
        if (this.ba) {
            b2 = 0;
        } else {
            b2 = com.xunmeng.pinduoduo.mall.c.ac.b("#f4f4f4");
        }
        view3.setBackgroundColor(b2);
        if (this.t != null) {
            com.xunmeng.pinduoduo.mall.b.au auVar = this.t;
            if (!this.ba && (!this.aP || !this.aQ)) {
                z4 = false;
            } else {
                z4 = true;
            }
            auVar.H(z4);
        }
        if (this.R != null) {
            this.R.A(this.ba);
        }
        if (!this.M && this.D != null) {
            SizeChangeLinearLayout sizeChangeLinearLayout = this.D;
            if (!this.ba) {
                i6 = -1;
            }
            sizeChangeLinearLayout.setBackgroundColor(i6);
        }
        if (this.ba && !this.aZ) {
            gS();
        }
        if (this.aZ) {
            if (z) {
                str = mallTabInfo.getBgImage();
            } else if (this.M) {
                str = this.bi;
            } else {
                str = com.pushsdk.a.d;
            }
            if (!TextUtils.isEmpty(str)) {
                GlideUtils.with(getActivity()).load(str).asBitmap().into(com.xunmeng.pinduoduo.mall.c.u.b(getContext(), this.av));
                if (this.bb) {
                    gT();
                    hs(true);
                }
            }
        }
    }

    private void hs(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9518).f1422a && this.R != null && this.x != null) {
            this.R.x(this.x.t(), this.aZ, hm(), z, this.ba);
        }
    }

    private void ht(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9523).f1422a) {
            return;
        }
        try {
            Field declaredField = Class.forName("android.support.v4.view.ViewPager").getDeclaredField("mCurItem");
            declaredField.setAccessible(true);
            declaredField.setInt(this.u, i);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hu */
    public void dD(CustomMallInfo customMallInfo) {
        if (com.android.efix.d.c(new Object[]{customMallInfo}, this, bS, false, 9524).f1422a) {
            return;
        }
        ILiveSceneService iLiveSceneService = (ILiveSceneService) Router.build("ILiveSceneService").getModuleService(ILiveSceneService.class);
        if (customMallInfo.isOnLive()) {
            Bundle bundle = new Bundle();
            bundle.putInt("enter_from_int", 2);
            bundle.putString("mall_id_string", this.ck);
            Context context = getContext();
            if (context != null) {
                iLiveSceneService.showLiveWindow(context, bundle);
                return;
            }
            return;
        }
        iLiveSceneService.hideLiveWindow(null);
    }

    private int hv() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9525);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int[] iArr = new int[0];
        if (this.y != null) {
            iArr = this.y.getFirstVisibleItemPosition();
        }
        if (iArr.length > 0) {
            return com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + (this.aS ? 1 : 0);
        }
        return 0;
    }

    private int hw() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9526);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        if (this.y != null) {
            return this.y.getRecHeaderPosition() - (this.aS ? 1 : 0);
        }
        return 0;
    }

    private RecyclerView.ViewHolder hx(int i) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9527);
        if (c2.f1422a) {
            return (RecyclerView.ViewHolder) c2.b;
        }
        if (this.y != null) {
            return this.y.F(i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hy(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, bS, false, 9528).f1422a) {
            return;
        }
        bg.a().b("MallFragment#autoHideMask", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.aa

            /* renamed from: a  reason: collision with root package name */
            private final MallFragment f17339a;

            @Override // java.lang.Runnable
            public void run() {
                this.f17339a.dt();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17339a = this;
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hz(int i) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9529).f1422a && this.x != null) {
            View c2 = this.x.c(i);
            if (c2 instanceof MallTabPageView) {
                ((MallTabPageView) c2).aF();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void Q(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, bS, false, 9537).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "mall_id", this.ck);
        hQ("onRequestPopup");
    }

    @Override // in.srain.cube.views.ptr.b
    public boolean b(PtrFrameLayout ptrFrameLayout, View view, View view2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{ptrFrameLayout, view, view2}, this, bS, false, 9509);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (this.C == null || this.C.getScrollY() != 0) {
            return false;
        }
        return true;
    }

    @Override // in.srain.cube.views.ptr.b
    public void c(PtrFrameLayout ptrFrameLayout) {
        if (!com.android.efix.d.c(new Object[]{ptrFrameLayout}, this, bS, false, 9510).f1422a && !this.g) {
            this.g = true;
            this.bG = false;
            gt(true);
            ho();
            this.y.D();
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cA() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9562);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.popup.page.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void cB(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, bS, false, 9563).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.popup.page.b.d(this, map);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public PopupLoadResult cC(PopupInfoModel popupInfoModel) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{popupInfoModel}, this, bS, false, 9564);
        if (c2.f1422a) {
            return (PopupLoadResult) c2.b;
        }
        return com.xunmeng.pinduoduo.popup.page.b.e(this, popupInfoModel);
    }

    public void cD(MallTabApi mallTabApi, String str) {
        boolean z;
        int i;
        boolean z2;
        Object obj;
        Object obj2;
        boolean z3;
        boolean z4;
        if (!com.android.efix.d.c(new Object[]{mallTabApi, str}, this, bS, false, 9273).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity()) && this.n != null && this.y != null && this.R != null && this.u != null) {
            if (mallTabApi != null && mallTabApi.getMall_tab_list() != null) {
                List<MallTabInfo> mall_tab_list = mallTabApi.getMall_tab_list();
                if (mall_tab_list != null) {
                    if (mall_tab_list.isEmpty()) {
                        this.bj = 1;
                    } else if (gA(mall_tab_list)) {
                        this.bj = 3;
                    } else {
                        this.bj = 2;
                    }
                }
            } else {
                this.bj = 0;
            }
            if (this.bj == 2) {
                z = true;
            } else {
                z = false;
            }
            this.bk = z;
            this.n.s(this.bk);
            if (this.bj != 1 && !this.bk) {
                i = 0;
            } else {
                i = com.xunmeng.pinduoduo.mall.c.af.f17440a;
            }
            this.G = i;
            this.R.g(this.G);
            ca().clear();
            int i2 = this.bj;
            if (i2 != 0 && i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        this.R.B();
                    }
                }
                if (mallTabApi != null) {
                    ca().addAll(mallTabApi.getMall_tab_list());
                }
            } else {
                ca().add(new MallTabInfo(ImString.getString((int) R.string.app_mall_all_product_page), "mall_goods.html", "mall_goods", String.valueOf(95839)));
            }
            gB();
            if (mallTabApi != null && !TextUtils.isEmpty(mallTabApi.getDefaultType())) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.aR = z2;
            if (this.aR) {
                this.ar = mallTabApi.getDefaultType();
            }
            if (this.x != null) {
                com.xunmeng.pinduoduo.mall.entity.n d = new n.a().a(this.ck).b(str).c(this.fq).d();
                if (this.A != null) {
                    this.A.updateWebPageInfo(str);
                }
                gC(d, this.A);
                this.ag = this.x.h(this.ar);
                View c2 = this.x.c(this.ag);
                if (c2 instanceof MallBaseTabPageView) {
                    ((MallBaseTabPageView) c2).apmInit();
                }
                HashMap hashMap = new HashMap();
                String str2 = "1";
                if (com.xunmeng.pinduoduo.mall.c.s.be()) {
                    obj = "1";
                } else {
                    obj = "0";
                }
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_enable_lazy_load_web", obj);
                if (com.xunmeng.pinduoduo.mall.c.s.bd()) {
                    obj2 = "1";
                } else {
                    obj2 = "0";
                }
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_enable_lazy_load_live_and_bubble", obj2);
                if (!com.xunmeng.pinduoduo.mall.c.s.bq()) {
                    str2 = "0";
                }
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_enable_lazy_load_sort", str2);
                if (com.xunmeng.pinduoduo.mall.c.s.aT()) {
                    com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_tab_key", this.ar);
                }
                com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).i(hashMap);
                this.x.o(this.ag);
                this.be = this.x.m(ca(), this.ag);
                if (!com.xunmeng.pinduoduo.mall.c.s.aE()) {
                    this.bd = !this.be;
                }
                this.u.setSlideEnable(this.bd);
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(ca()) > 1) {
                    for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(ca()); i3++) {
                        if (this.as && hm()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        com.xunmeng.pinduoduo.mall.b.x xVar = this.x;
                        if (this.ag == i3) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        xVar.w(i3, z4, z3);
                        if (this.ag == i3 && com.xunmeng.pinduoduo.mall.c.s.ay()) {
                            this.R.s(i3);
                        }
                    }
                }
            }
            gD();
            hB(this.ag);
            View c3 = this.x.c(this.ag);
            com.xunmeng.pinduoduo.mall.combiner_order.aa aaVar = (com.xunmeng.pinduoduo.mall.combiner_order.aa) com.xunmeng.pinduoduo.mall.c.r.a(this.bs, this.ag);
            if ((c3 instanceof MallProductPageView) && aaVar != null && aaVar.b) {
                MallProductPageView mallProductPageView = (MallProductPageView) c3;
                gJ(mallProductPageView.getProductTabInfo(), mallProductPageView);
            }
        }
    }

    public void cE(com.xunmeng.pinduoduo.mall.b.be beVar, boolean z, boolean z2, boolean z3) {
        if (!com.android.efix.d.c(new Object[]{beVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, bS, false, 9318).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity()) && this.y != null) {
            this.y.P(beVar, z, z2, z3);
        }
    }

    public void cF(com.xunmeng.pinduoduo.mall.entity.ag agVar, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        MallTabApi mallTabsInfoV2;
        if (!com.android.efix.d.c(new Object[]{agVar, str}, this, bS, false, 9320).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            this.aV = true;
            MallCombinationInfo i = agVar.i();
            if (i != null) {
                if (com.xunmeng.pinduoduo.mall.c.s.ap() && (mallTabsInfoV2 = i.getMallTabsInfoV2()) != null) {
                    fM(mallTabsInfoV2.cellingShowType);
                }
                MallCombinationInfo.c mallBasicInfo = i.getMallBasicInfo();
                if (mallBasicInfo != null && mallBasicInfo.f17543a != null && com.xunmeng.pinduoduo.mall.c.ag.g()) {
                    z = true;
                } else {
                    z = false;
                }
                if (i.getSuperStarMallInfo() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gK(z2, z);
                this.bg = new com.xunmeng.pinduoduo.mall.c.t(agVar);
                CustomMallInfo d = this.bg.d();
                if (d != null) {
                    if (agVar.r()) {
                        hf(d, this.bg.f(), i, agVar.n());
                        if ((this.bI || this.bH) && this.bG) {
                            cG(d, i.getSuperStarMallInfo(), i.getJiaGouReductionInfo(), agVar.n());
                        }
                        if (this.fn) {
                            gG(i);
                            return;
                        }
                        return;
                    }
                    cG(d, i.getSuperStarMallInfo(), i.getJiaGouReductionInfo(), agVar.n());
                    if (i.getMallBasicInfo() != null) {
                        this.bx.h = i.getMallBasicInfo().d;
                    }
                    com.xunmeng.pinduoduo.mall.model.a aVar = this.fa;
                    if (aVar != null) {
                        aVar.d = d.getDialogCouponInfo();
                    }
                    MallCombinationInfo.o oVar = i.mergeOrderHelperInfo;
                    if (oVar != null) {
                        MallCombinedOrderView.i = oVar.f17547a;
                        MallCombinedOrderView.j = oVar.c;
                    }
                    com.xunmeng.pinduoduo.mall.entity.av e = this.bg.e();
                    if (!com.xunmeng.pinduoduo.mall.c.s.bq()) {
                        ct();
                    }
                    if (this.bg.c()) {
                        MallTabApi mallTabsInfoV22 = i.getMallTabsInfoV2();
                        MallCombinationInfo.c mallBasicInfo2 = i.getMallBasicInfo();
                        if (this.t != null && mallBasicInfo2 != null) {
                            this.bA = mallBasicInfo2.j();
                            this.t.M(mallBasicInfo2.b);
                        }
                        if (mallTabsInfoV22 != null) {
                            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(mallTabsInfoV22.getMall_tab_list());
                            while (V.hasNext()) {
                                MallTabInfo mallTabInfo = (MallTabInfo) V.next();
                                if (mallTabInfo != null) {
                                    if (mallTabInfo.isMultiTab()) {
                                        if (mallTabInfo.foldTabList != null) {
                                            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(mallTabInfo.foldTabList);
                                            while (V2.hasNext()) {
                                                MallTabInfoInner mallTabInfoInner = (MallTabInfoInner) V2.next();
                                                this.bs.add(new com.xunmeng.pinduoduo.mall.combiner_order.aa(mallTabInfoInner.getSubType(), mallTabInfoInner.isSupportCombined()));
                                            }
                                        }
                                    } else {
                                        this.bs.add(new com.xunmeng.pinduoduo.mall.combiner_order.aa(mallTabInfo.getSubType(), mallTabInfo.isSupportCombined()));
                                    }
                                    if (TextUtils.equals("mall_goods", mallTabInfo.getType())) {
                                        this.br = mallTabInfo.isSupportCombined();
                                        this.y.Q(this.br, this.V.E());
                                    }
                                }
                            }
                        }
                        cD(mallTabsInfoV22, str);
                        if (i.bizExt != null && i.bizExt.b()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        com.xunmeng.pinduoduo.mall.model.a aVar2 = this.fa;
                        if (aVar2 != null) {
                            aVar2.e = z3;
                        }
                        if (z3 && this.V != null) {
                            MallCombinationInfo.e mallCouponInfo = i.getMallCouponInfo();
                            this.V.T(mallCouponInfo);
                            if (this.bx != null) {
                                this.bx.f = mallCouponInfo;
                                this.bx.g = this.fa;
                            }
                        }
                        if (!com.xunmeng.pinduoduo.mall.c.s.i()) {
                            if (TextUtils.equals(gj(), "10034")) {
                                gM(true);
                            } else {
                                gM(false);
                            }
                        } else {
                            gO();
                        }
                        cH(e, agVar.f());
                    } else {
                        cH(e, agVar.f());
                        gD();
                    }
                    gI(i);
                    gH(i);
                    gF();
                } else if (!agVar.r()) {
                    cN(-1);
                }
            } else if (!agVar.r()) {
                cN(agVar.c());
            }
        }
    }

    public void cG(final CustomMallInfo customMallInfo, com.xunmeng.pinduoduo.mall.entity.aa aaVar, MallCombinationInfo.b bVar, List<com.xunmeng.pinduoduo.mall.entity.aq> list) {
        boolean z;
        View view;
        int i;
        boolean z2;
        if (com.android.efix.d.c(new Object[]{customMallInfo, aaVar, bVar, list}, this, bS, false, 9374).f1422a) {
            return;
        }
        this.h = customMallInfo;
        if (this.n != null) {
            this.n.g(customMallInfo);
        }
        if (customMallInfo.is_open == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if ((this.bI || this.bH) && this.bG) {
                gX(customMallInfo.isFavorite, true);
            } else {
                gX(customMallInfo.isFavorite, false);
            }
            if (customMallInfo.isHasGoods()) {
                if (this.x != null) {
                    this.x.u(this.h, this.e);
                }
                gP();
            } else {
                gY(1);
                if (this.R != null) {
                    this.R.t();
                }
                ThreadPool.getInstance().uiTask(ThreadBiz.Mall, "MallFragment#showMallInfoView", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.o

                    /* renamed from: a  reason: collision with root package name */
                    private final MallFragment f17810a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f17810a.dF();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17810a = this;
                    }
                });
            }
            fD(customMallInfo.isHasGoods());
        } else {
            if (this.y != null) {
                this.y.setHasMorePage(false);
            }
            if (this.rootView != null) {
                view = this.rootView.findViewById(R.id.pdd_res_0x7f090f41);
            } else {
                view = null;
            }
            if (view != null) {
                view.setOnClickListener(null);
            }
            gY(0);
            fD(false);
            ThreadPool.getInstance().uiTask(ThreadBiz.Mall, "MallFragment#showMallInfoView", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.p

                /* renamed from: a  reason: collision with root package name */
                private final MallFragment f17823a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17823a.dE();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17823a = this;
                }
            });
        }
        this.eZ.e(customMallInfo.getCellCouponInfo(), list);
        if (this.t != null) {
            this.t.m(this.eZ);
            this.t.E(customMallInfo.getMallLabelList(), customMallInfo.getPromotionMallLabelList());
        }
        if (!this.bI && !this.bH) {
            gQ();
        } else if (!this.bG) {
            gQ();
        }
        hq();
        if (this.aY) {
            if (com.xunmeng.pinduoduo.mall.c.s.bd()) {
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Mall, "MallFragment#showMallInfoView", new Runnable(this, customMallInfo) { // from class: com.xunmeng.pinduoduo.mall.q

                    /* renamed from: a  reason: collision with root package name */
                    private final MallFragment f17824a;
                    private final CustomMallInfo b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f17824a.dD(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17824a = this;
                        this.b = customMallInfo;
                    }
                }, 200L);
            } else {
                dD(customMallInfo);
            }
        }
        if (!this.bI && !this.bH) {
            if (!this.aP) {
                gs();
            }
        } else if (!this.aP && !this.bG) {
            gs();
        }
        this.t.j(customMallInfo, this.e, aaVar);
        if (this.U.f17879a != null) {
            MallDiscountCountDownYellowView mallDiscountCountDownYellowView = this.U.f17879a;
            if (bVar != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            mallDiscountCountDownYellowView.setWholeJiaGou(z2);
            this.bW.b(true).c(null);
            com.xunmeng.pinduoduo.mall.widget.f.j(this, null, this.ck, this.U, true);
        }
        this.bO = bVar;
        if (!this.q) {
            com.xunmeng.pinduoduo.mall.c.o.a(this.aj, 8);
        } else {
            LinearLayout linearLayout = this.aj;
            if (this.aP) {
                i = 0;
            } else {
                i = 8;
            }
            com.xunmeng.pinduoduo.mall.c.o.a(linearLayout, i);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ai, 0);
            this.ak.setVisibility(8);
            dC();
        }
        dismissErrorStateView();
    }

    public void cH(com.xunmeng.pinduoduo.mall.entity.av avVar, boolean z) {
        int i;
        boolean z2;
        int i2 = 0;
        boolean z3 = true;
        if (!com.android.efix.d.c(new Object[]{avVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9395).f1422a && avVar != null && !com.xunmeng.pinduoduo.util.a.d(getActivity()) && this.D != null && this.n != null && this.t != null && this.y != null && this.R != null) {
            MallDecorationResponse mallDecorationResponse = avVar.b;
            if (mallDecorationResponse != null) {
                MallDecorationResponse.FavoriteInfo favorite = mallDecorationResponse.getFavorite();
                this.t.k(favorite);
                this.y.y(favorite, this.l);
                DecorationInfo decoration = mallDecorationResponse.getDecoration();
                if (decoration != null) {
                    this.y.setHasDecoration(decoration.isDecorated());
                    DecorationInfo.DecorationContent decoration2 = decoration.getDecoration();
                    if (decoration2 != null) {
                        this.L = !TextUtils.isEmpty(decoration2.getBackgroudImage());
                        this.t.n(this.L);
                        this.n.r(this.L);
                        if (this.L) {
                            this.bi = decoration2.getBackgroudImage();
                            if (com.xunmeng.pinduoduo.mall.c.s.M() && !TextUtils.isEmpty(this.bi)) {
                                GlideUtils.with(this).diskCacheStrategy(DiskCacheStrategy.ALL).load(this.bi).preload();
                            }
                            if ((!this.q && !TextUtils.isEmpty(this.bi)) || (!this.M && this.q && this.aP)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            this.M = z2;
                            this.n.p(this.M);
                            if (this.M) {
                                if (this.aP) {
                                    hD();
                                } else {
                                    this.I.setBackgroundResource(R.drawable.pdd_res_0x7f070295);
                                }
                                com.xunmeng.pinduoduo.aop_defensor.l.T(this.I, 0);
                                com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 8);
                                this.D.setBackgroundColor(0);
                                if (!this.t.G()) {
                                    gR(this.bi);
                                }
                                if (this.ba) {
                                    this.n.w(-1);
                                } else {
                                    this.n.w(com.xunmeng.pinduoduo.mall.c.af.g);
                                }
                            }
                        }
                    }
                    this.ao = mallDecorationResponse.getCategory_list();
                    if (!this.bk) {
                        this.R.v(this.ao);
                    } else if (this.x != null && this.x.l("mall_category")) {
                        if (!this.ao.isEmpty()) {
                            ListIterator<GoodsCategoryEntity> listIterator = this.ao.listIterator();
                            while (true) {
                                if (!listIterator.hasNext()) {
                                    break;
                                }
                                GoodsCategoryEntity next = listIterator.next();
                                if (next != null && next.getType() == 0) {
                                    listIterator.remove();
                                    break;
                                }
                            }
                        }
                        if (this.z != null) {
                            this.z.a(this.ao, z);
                        }
                    }
                }
                if (!this.q && hm()) {
                    z3 = false;
                }
                cy(z3);
                bg.a().c("MallFragment#showHeadInfo", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.r

                    /* renamed from: a  reason: collision with root package name */
                    private final MallFragment f17826a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f17826a.dC();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17826a = this;
                    }
                });
            }
            hC(avVar.c);
            MallCertificatedInfo d = avVar.d();
            if (d != null) {
                this.t.B(d);
            }
            MallBrandAuthInfo f = avVar.f();
            if (f != null) {
                this.t.v(f);
            }
            MallCombinationInfo.m h = avVar.h();
            if (h != null) {
                this.t.y(h.a());
            }
            MallCombinationInfo.k j = avVar.j();
            if (j != null) {
                this.t.w(j);
            }
            List<Object> o = avVar.o();
            if (!o.isEmpty()) {
                this.t.x(o);
            }
            MallCombinationInfo.MallLivePreInfo p = avVar.p();
            if (p != null && p.isShowEntry()) {
                this.t.z(p);
            }
            this.t.u(this.i.f.i());
            this.t.o();
            if (!this.q) {
                View view = this.ai;
                if (this.aP) {
                    i = 8;
                } else {
                    i = 0;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
                com.xunmeng.pinduoduo.mall.c.o.a(this.aj, 8);
                if (this.bj == 3) {
                    i2 = 8;
                }
                this.ak.setVisibility(i2);
            }
            hk();
        }
    }

    public void cI(boolean z) {
        int i;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9428).f1422a) {
            return;
        }
        ImageView imageView = this.av;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i);
        View view = this.aw;
        if (!z) {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i2);
    }

    public void cJ() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9431).f1422a) {
            return;
        }
        this.av.setAlpha(1.0f);
        this.aw.setAlpha(1.0f);
    }

    public void cK() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9434).f1422a) {
            return;
        }
        this.av.setAlpha(0.0f);
        this.aw.setAlpha(0.0f);
    }

    /* renamed from: cL */
    public void dC() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9453).f1422a) {
            return;
        }
        final View view = null;
        if (this.x != null && this.u != null) {
            view = this.x.c(this.u.getCurrentItem());
        }
        if (view instanceof MallTabPageView) {
            RecyclerView scrollView = ((MallTabPageView) view).getScrollView();
            if (this.C != null) {
                this.C.setNestedChildView(scrollView);
            }
        } else if (view instanceof MallExpandPageView) {
            bg.a().c("MallFragment#updateNestedChildView", new Runnable(this, view) { // from class: com.xunmeng.pinduoduo.mall.s

                /* renamed from: a  reason: collision with root package name */
                private final MallFragment f17832a;
                private final View b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17832a.dA(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17832a = this;
                    this.b = view;
                }
            });
        }
    }

    public void cM(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9459).f1422a && this.y != null) {
            this.y.p(z);
        }
    }

    public void cN(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9468).f1422a) {
            return;
        }
        this.aU = false;
        if (this.y != null) {
            this.y.B(false);
        }
        hk();
        cy(true);
        showErrorStateView(i);
    }

    public void cO(boolean z, PromotionDialogCouponInfo.RegionPromotion regionPromotion, String str, HttpError httpError, boolean z2, String str2) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), regionPromotion, str, httpError, new Byte(z2 ? (byte) 1 : (byte) 0), str2}, this, bS, false, 9470).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            if (this.eX != null) {
                bg.a().h(this.eX);
            }
            hc(z, str, httpError, regionPromotion, str2, z2);
            this.eZ.g(regionPromotion, (com.xunmeng.pinduoduo.mall.entity.ar) JSONFormatUtils.getGson().fromJson(str, (Class<Object>) com.xunmeng.pinduoduo.mall.entity.ar.class));
            if (z) {
                he(regionPromotion, str, false);
            } else if (z2) {
                NewEventTrackerUtils.with(getContext()).pageElSn(698046).impr().track();
            }
        }
    }

    public void cP(boolean z, com.xunmeng.pinduoduo.mall.entity.t tVar) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), tVar}, this, bS, false, 9471).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            this.eZ.m(tVar);
        }
    }

    public void cQ(boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, bS, false, 9475).f1422a) {
            return;
        }
        this.af = z;
        cM(z2);
    }

    public void cR() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9477).f1422a) {
            return;
        }
        this.g = false;
        bg.a().b("MallFragment#completeRefresh", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.t

            /* renamed from: a  reason: collision with root package name */
            private final MallFragment f17870a;

            @Override // java.lang.Runnable
            public void run() {
                this.f17870a.dz();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17870a = this;
            }
        }, 700L);
        if (this.ap != null) {
            this.ap.h();
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.recommend.f
    public void cS(int i) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9478).f1422a && this.y != null) {
            this.y.r(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.recommend.f
    public void cT(int i, com.xunmeng.pinduoduo.mall.entity.j jVar) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i), jVar}, this, bS, false, 9479).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            if (this.y != null) {
                this.y.S(i, jVar);
            }
            if (jVar != null && !TextUtils.isEmpty(jVar.f17602a)) {
                this.n.x(jVar.f17602a);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.recommend.f
    public void cU() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9480).f1422a && this.y != null) {
            this.y.G();
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    /* renamed from: cV */
    public void showLoadDataSuccess(boolean z, MallPageGoods mallPageGoods) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), mallPageGoods}, this, bS, false, 9481).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity()) && mallPageGoods != null) {
            if (this.y != null) {
                this.y.ac();
            }
            if (this.q) {
                return;
            }
            this.T = mallPageGoods.getPrioritySortInfos();
            this.y.M(z, mallPageGoods);
        }
    }

    public void cW(int i, boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9482).f1422a && isAdded() && this.y != null) {
            if (z) {
                this.y.aa(i);
            } else {
                this.y.r(false);
                this.y.setHasMorePage(true);
            }
            this.y.q();
        }
    }

    public void cX(HashMap<String, String> hashMap) {
        if (!com.android.efix.d.c(new Object[]{hashMap}, this, bS, false, 9486).f1422a && !com.xunmeng.pinduoduo.util.aa.a() && this.h != null) {
            MallDecorationResponse.FavoriteInfo favoriteInfo = null;
            if (this.t != null) {
                favoriteInfo = this.t.l();
            }
            this.bf.b(this.h, this.ay, this.e, this.bh, this.fo, favoriteInfo, this.aW, this.q, hashMap);
            NewEventTrackerUtils.with(getContext()).pageElSn(95832).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.o
    public void cZ() {
        MallTabInfo mallTabInfo;
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9498).f1422a && (mallTabInfo = (MallTabInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(ca(), this.ag)) != null && this.V != null) {
            this.V.setCouponTvData(mallTabInfo);
            if (this.bg.f17450a != null && this.bg.f17450a.bizExt != null && this.bg.f17450a.bizExt.b() && (this.bT instanceof MallProductPageView) && this.bg.b != null) {
                this.V.F(com.xunmeng.pinduoduo.mall.p.a.a(this.bg.b.b).b(u.f17873a).f());
            }
        }
    }

    public List<MallTabInfo> ca() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9017);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        if (this.x != null) {
            return this.x.f17431a;
        }
        return new ArrayList();
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.o
    public void cb() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9022).f1422a && this.fa != null) {
            com.xunmeng.pinduoduo.mall.g.a.d(getContext(), "coupon_detail_dialog", this.fa.h(), this.bX);
        }
    }

    public void cc() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9037).f1422a && this.x != null && this.u != null) {
            this.u.setCurrentItem(this.x.h("mall_goods"));
        }
    }

    public void cd(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, bS, false, 9040).f1422a) {
            return;
        }
        if (str == null) {
            cc();
        } else if (this.x != null && this.u != null) {
            if (!com.xunmeng.pinduoduo.mall.c.s.by()) {
                this.u.setCurrentItem(this.x.h(str));
                return;
            }
            int i = this.x.i(str, -1);
            if (i < 0) {
                cc();
            } else {
                this.u.setCurrentItem(i);
            }
        }
    }

    public void ce() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9047).f1422a) {
            return;
        }
        if (this.t != null) {
            this.t.r(false);
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Mall, "MallFragment#scrollToHead", new Runnable() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.18

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17308a;

            @Override // java.lang.Runnable
            public void run() {
                if (!com.android.efix.d.c(new Object[0], this, f17308a, false, 8937).f1422a && MallFragment.this.C != null) {
                    MallFragment.this.C.scrollTo(0, MallFragment.this.C.getHeaderHeight());
                }
            }
        }, 10L);
    }

    public void cf() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9051).f1422a && this.C != null) {
            this.C.scrollBy(0, 114514);
            this.C.scrollTo(0, this.C.getHeaderHeight());
        }
    }

    public void cg() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9092).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.t.a.b(new AnonymousClass20(), Arrays.asList("/legoTemplate/coupon_detail_dialog", "/legoTemplate/collect_order_assistance", "/legoTemplate/mall_detail_page"));
    }

    public void ch(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, bS, false, 9094).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.j.a aVar = this.fb;
        if (aVar != null) {
            aVar.e(i);
        }
        if (this.x != null) {
            this.x.y();
        }
        if (this.R != null) {
            this.R.m(this.x);
        }
        View c2 = this.x.c(i2);
        if (c2 != this.bT && this.u != null) {
            this.u.setCurrentItem(i2);
        }
        if (c2 instanceof MallProductPageView) {
            MallProductPageView mallProductPageView = (MallProductPageView) c2;
            mallProductPageView.L();
            gJ(mallProductPageView.getProductTabInfo(), mallProductPageView);
            if (this.V != null) {
                this.V.M();
            }
            hr(this.index);
        }
        this.fb.b();
    }

    public void cr(int i, int i2, boolean z) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9096).f1422a || this.x == null) {
            return;
        }
        View c2 = this.x.c(i2);
        if (c2 instanceof MallProductPageView) {
            MallProductPageView mallProductPageView = (MallProductPageView) c2;
            MallTabInfo c3 = mallProductPageView.getProductTabInfo().c();
            if (c3 != null) {
                if (c3.getCurrentMultiPosition() != i) {
                    c3.changeMultiPosition(i);
                    mallProductPageView.L();
                    if (this.V != null) {
                        this.V.M();
                    }
                    if (this.x != null) {
                        this.x.y();
                    }
                    if (this.R != null) {
                        this.R.m(this.x);
                    }
                    hr(this.index);
                }
                if (z) {
                    gJ(mallProductPageView.getProductTabInfo(), mallProductPageView);
                }
            }
        }
        if (z) {
            if (c2 != this.bT && this.u != null) {
                this.u.setCurrentItem(i2);
            }
            com.xunmeng.pinduoduo.mall.j.a aVar = this.fb;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public MvpBasePresenter createPresenter() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9266);
        if (c2.f1422a) {
            return (MvpBasePresenter) c2.b;
        }
        gz();
        com.xunmeng.pinduoduo.mall.combiner_order.r.f17497a = false;
        com.xunmeng.pinduoduo.mall.combiner_order.p.j();
        this.i = new com.xunmeng.pinduoduo.mall.l.b(getActivity(), this, this.ck, this.e, getArguments());
        if (this.o == null) {
            this.o = new com.xunmeng.pinduoduo.mall.recommend.c(this.ck);
            this.o.attachView(this);
        }
        hQ("createPresenter");
        return this.i;
    }

    public void cs() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9100).f1422a && this.x != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.x.d());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.mall.c.c.a(((MallProductPageView) V.next()).i);
            }
        }
    }

    public MallDefaultSortPageView ct() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9157);
        if (c2.f1422a) {
            return (MallDefaultSortPageView) c2.b;
        }
        com.xunmeng.pinduoduo.mall.entity.av avVar = null;
        if (this.bg != null) {
            avVar = this.bg.e();
        }
        if (avVar == null) {
            return this.z;
        }
        MallDecorationResponse mallDecorationResponse = avVar.b;
        if (mallDecorationResponse == null) {
            return this.z;
        }
        Context context = getContext();
        if (context != null) {
            WeakReference weakReference = new WeakReference(this);
            com.xunmeng.pinduoduo.mall.entity.m g = new m.a().c(cx()).e(this.bl).b(this.h).a(this.e).d(gj()).f(this.fo).g();
            if (mallDecorationResponse.isPicSortType()) {
                this.z = new MallPicSortPageView(context, weakReference, g);
            } else {
                this.z = new MallSortPageView(context, weakReference, g, this.i);
            }
            if (this.x != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.x.b, "mall_category", this.z);
            }
        }
        return this.z;
    }

    public boolean cv() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9180);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return this.C != null && this.C.getScrollY() == this.C.getHeaderHeight();
    }

    public boolean cw() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9188);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return this.C != null && this.C.getScrollY() >= this.C.getHeaderHeight() - cu();
    }

    public void cy(boolean z) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9230).f1422a || Build.VERSION.SDK_INT < 21) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            BaseActivity baseActivity = (BaseActivity) activity;
            if (!baseActivity.isSuitForDarkMode() && z) {
                i = -16777216;
            }
            if (this.fu != i || this.fv != z) {
                baseActivity.changeStatusBarColor(i, z);
                this.fu = i;
                this.fv = z;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cz() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9561);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.popup.page.b.a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dA(final View view) {
        MallExpandPageView mallExpandPageView = (MallExpandPageView) view;
        View scrollView = mallExpandPageView.getScrollView();
        if (scrollView != null) {
            if (this.C != null) {
                this.C.setNestedChildView(scrollView);
            }
            if (this.x.c(this.u.getCurrentItem()) instanceof MallProductPageView) {
                dC();
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Vs", "0");
            mallExpandPageView.observeScrollView(new Runnable(this, view) { // from class: com.xunmeng.pinduoduo.mall.ag

                /* renamed from: a  reason: collision with root package name */
                private final MallFragment f17343a;
                private final View b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17343a.dB(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17343a = this;
                    this.b = view;
                }
            });
        }
        showGo2Top(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dG() {
        gZ(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dH() {
        gZ(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dO(int i, int i2, int i3, int i4) {
        dc(Integer.valueOf(i2 - i4));
        cy(!hm());
        gp();
        hl();
        hi();
        if (!cv()) {
            gV();
        }
        View c2 = this.x.c(this.u.getCurrentItem());
        if (c2 instanceof MallProductPageView) {
            ((MallProductPageView) c2).o();
        }
        hA(this.ag);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dX() {
        gM(false);
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.o
    public boolean da() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9499);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return (this.bg == null || this.bg.f17450a == null || this.bg.f17450a.bizExt == null || !this.bg.f17450a.bizExt.b()) ? false : true;
    }

    public void db() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9501).f1422a && !this.bo) {
            this.bo = true;
            if (this.bv == null) {
                this.bv = ValueAnimator.ofFloat(0.0f, 1.0f);
                if (this.bv != null) {
                    this.bv.setDuration(250L);
                    com.xunmeng.pinduoduo.mall.c.h.a();
                    this.bv.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.mall.w

                        /* renamed from: a  reason: collision with root package name */
                        private final MallFragment f17960a;

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            this.f17960a.dw(valueAnimator);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f17960a = this;
                        }
                    });
                    this.bv.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.6

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f17322a;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            if (com.android.efix.d.c(new Object[]{animator}, this, f17322a, false, 8922).f1422a) {
                                return;
                            }
                            super.onAnimationEnd(animator);
                            MallFragment.this.bp = false;
                            if (MallFragment.this.u != null) {
                                MallFragment.this.u.setSlideEnable(false);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                            if (com.android.efix.d.c(new Object[]{animator}, this, f17322a, false, 8919).f1422a) {
                                return;
                            }
                            super.onAnimationStart(animator);
                            MallFragment.this.bp = true;
                        }
                    });
                }
            }
            if (this.bv != null) {
                this.bv.start();
            }
        }
    }

    public void dc(Integer num) {
        int i;
        int i2;
        int i3 = 0;
        if (!com.android.efix.d.c(new Object[]{num}, this, bS, false, 9504).f1422a && this.C != null && this.t != null) {
            if (this.ba) {
                i = -1;
            } else {
                i = com.xunmeng.pinduoduo.mall.c.af.g;
            }
            if (hm()) {
                i2 = -1;
            } else {
                i2 = com.xunmeng.pinduoduo.mall.c.af.g;
            }
            int hw = hw();
            int hv = hv();
            int scrollY = this.C.getScrollY();
            if (this.n != null) {
                this.n.n(this.h, scrollY, this.C.getHeaderHeight(), i, i2, hw, hv, this.ao, num);
                com.xunmeng.pinduoduo.mall.holder.at atVar = this.n;
                if (cv()) {
                    i3 = 8;
                }
                atVar.i(i3);
            }
            this.t.I(scrollY, this.ba);
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.OnSizeChangedFrameLayout.a
    public void dd(int i, int i2, int i3, int i4) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, bS, false, 9508).f1422a && !com.xunmeng.pinduoduo.util.a.d(getActivity()) && i2 != 0) {
            hL();
            this.w = (i2 - this.E) - eR;
            if (i4 == 0) {
                gl();
            } else {
                ThreadPool.getInstance().uiTask(ThreadBiz.Mall, "MallFragment#onSizeChanged", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.y

                    /* renamed from: a  reason: collision with root package name */
                    private final MallFragment f17983a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f17983a.dv();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17983a = this;
                    }
                });
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.y
    public void de(View view, boolean z) {
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9515).f1422a) {
            return;
        }
        if (this.V != null && this.x != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.x.d());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.mall.entity.p productTabInfo = ((MallProductPageView) V.next()).getProductTabInfo();
                if (com.xunmeng.pinduoduo.mall.combiner_order.aa.c(this.bs, productTabInfo.b())) {
                    this.V.N(productTabInfo, false);
                }
            }
        }
        if (z && this.V != null) {
            this.V.S(view);
        }
    }

    public void df(MallPosterInfo mallPosterInfo) {
        if (!com.android.efix.d.c(new Object[]{mallPosterInfo}, this, bS, false, 9519).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            this.bf.d(mallPosterInfo);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.view.ah
    public void dg(BottomRecPriceInfo bottomRecPriceInfo, boolean z) {
        boolean z2 = false;
        if (!com.android.efix.d.c(new Object[]{bottomRecPriceInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9520).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            if (bottomRecPriceInfo != null && bottomRecPriceInfo.isNotSafe()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073UW", "0");
                return;
            }
            if ((bottomRecPriceInfo == null || !bottomRecPriceInfo.isSuccess()) ? true : true) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073V5", "0");
                if (this.y != null) {
                    this.y.L();
                    return;
                }
                return;
            }
            Map<String, PriceInfo> priceInfoMap = bottomRecPriceInfo.getPriceInfoMap();
            if (com.xunmeng.pinduoduo.aop_defensor.l.M(priceInfoMap) <= 0) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073V6", "0");
                if (this.y != null) {
                    this.y.L();
                }
            } else if (this.y != null) {
                this.y.U(priceInfoMap, z);
            }
        }
    }

    public void dh(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, bS, false, 9521).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            if (this.h == null) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_mall_new_desc_empty));
                return;
            }
            hideLoading();
            if (this.t != null) {
                this.t.C(str);
            }
        }
    }

    public void di(boolean z, String str, DiscountTabResponse discountTabResponse) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, discountTabResponse}, this, bS, false, 9539).f1422a && this.x != null && !this.q && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity()) && discountTabResponse != null && this.x.f(str) != null && this.x != null) {
            View f = this.x.f(str);
            if (f instanceof MallProductPageView) {
                MallProductPageView mallProductPageView = (MallProductPageView) f;
                mallProductPageView.ac();
                mallProductPageView.M(z, discountTabResponse);
            }
        }
    }

    public void dj(boolean z, String str) {
        MallProductPageView mallProductPageView;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str}, this, bS, false, 9540).f1422a || !isAdded() || com.xunmeng.pinduoduo.util.a.d(getActivity()) || this.x == null || this.x.f(str) == null || (mallProductPageView = (MallProductPageView) this.x.f(str)) == null) {
            return;
        }
        if (z) {
            mallProductPageView.aa(-1);
            return;
        }
        mallProductPageView.r(false);
        mallProductPageView.setHasMorePage(true);
    }

    public boolean dk(String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, bS, false, 9551);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        List<String> list = null;
        MallCombinationInfo i = this.i.f.i();
        if (i != null && i.mallBrowseCouponInfo != null) {
            if (TextUtils.isEmpty(str) && this.ag == 0) {
                this.fh = true;
                return true;
            }
            list = i.mallBrowseCouponInfo.g();
        }
        return (TextUtils.isEmpty(str) || list == null || !list.contains(str)) ? false : true;
    }

    public void dn() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9558).f1422a) {
            return;
        }
        finish();
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.o
    public void dp(com.xunmeng.pinduoduo.mall.entity.p pVar, List<com.xunmeng.pinduoduo.mall.combiner_order.z> list) {
        com.xunmeng.pinduoduo.mall.widget.a aVar;
        if (!com.android.efix.d.c(new Object[]{pVar, list}, this, bS, false, 9559).f1422a && (aVar = this.fd) != null && aVar.r()) {
            final String str = this.fd.f;
            final String str2 = this.fd.g;
            MallProductPageView hI = hI();
            if (hI != null) {
                com.xunmeng.pinduoduo.mall.entity.p productTabInfo = hI.getProductTabInfo();
                com.xunmeng.pinduoduo.mall.b.c listAdapter = hI.getListAdapter();
                if (listAdapter != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(listAdapter.j);
                    arrayList.addAll(listAdapter.k);
                    com.xunmeng.pinduoduo.mall.i.a aVar2 = (com.xunmeng.pinduoduo.mall.i.a) com.xunmeng.pinduoduo.mall.c.r.a(com.xunmeng.pinduoduo.mall.p.a.a(arrayList).c(new a.InterfaceC0728a(str) { // from class: com.xunmeng.pinduoduo.mall.ad
                        private final String b;

                        @Override // com.xunmeng.pinduoduo.mall.p.a.InterfaceC0728a
                        public boolean a(Object obj) {
                            boolean m0;
                            m0 = j$$ExternalSynthetic0.m0(((com.xunmeng.pinduoduo.mall.i.a) obj).goods_id, this.b);
                            return m0;
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = str;
                        }
                    }).f(), 0);
                    if (pVar == productTabInfo) {
                        com.xunmeng.pinduoduo.mall.combiner_order.z zVar = (com.xunmeng.pinduoduo.mall.combiner_order.z) com.xunmeng.pinduoduo.mall.c.r.a(com.xunmeng.pinduoduo.mall.p.a.a((Collection) com.xunmeng.pinduoduo.aop_defensor.l.h(com.xunmeng.pinduoduo.mall.p.a.a(list).e(ae.f17342a).c(), str)).c(new a.InterfaceC0728a(str2) { // from class: com.xunmeng.pinduoduo.mall.af
                            private final String b;

                            @Override // com.xunmeng.pinduoduo.mall.p.a.InterfaceC0728a
                            public boolean a(Object obj) {
                                boolean m0;
                                m0 = j$$ExternalSynthetic0.m0(((com.xunmeng.pinduoduo.mall.combiner_order.z) obj).b().getSku_id(), this.b);
                                return m0;
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.b = str2;
                            }
                        }).f(), 0);
                        if (zVar == null) {
                            Logger.logI("MallFragment", "updateSelectedGoods selectedSkuEntity null " + str2, "0");
                            this.fd.t();
                            return;
                        }
                        this.fd.u(zVar, aVar2);
                    }
                }
            }
        }
    }

    public void dq() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9560).f1422a && !this.fB) {
            com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).D(10178);
            this.fB = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, bS, false, 9088);
        if (c2.f1422a) {
            return (View) c2.b;
        }
        hQ("initView");
        this.d = (FavoriteService) Router.build("route_module_service_favorite").getModuleService(FavoriteService.class);
        if (!com.xunmeng.pinduoduo.mall.c.s.U() || this.rootView == null) {
            this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c02fd, viewGroup, false);
        }
        hQ("inflate");
        ((MallRootFrameLayout) this.rootView).setOnSizeChangedListener(this);
        showLoading(com.pushsdk.a.d, LoadingType.TRANSPARENT.name);
        fS(this.rootView);
        hQ("initViews");
        if (com.xunmeng.pinduoduo.mall.c.s.d()) {
            com.xunmeng.pinduoduo.mall.m.d.f(this.ck).j();
        }
        hU();
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, bS, false, 9210).f1422a) {
            return;
        }
        hQ("onActivityCreated");
        super.onActivityCreated(bundle);
        hQ("MallBaseFragment_onActivityCreated");
        gt(false);
        Context context = getContext();
        if (context instanceof BaseActivity) {
            ((BaseActivity) context).updatePageStackTitle(ImString.getString((int) R.string.app_mall_page));
            if (this.rootView != null) {
                this.rootView.setBackgroundColor(context.getResources().getColor(R.color.pdd_res_0x7f060087));
            }
        }
        if (this.rootView != null) {
            this.rootView.setOnTouchListener(f.f17622a);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, bS, false, 9258).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.c.b.b(System.currentTimeMillis());
        super.onAttach(context);
        com.xunmeng.pinduoduo.mall.c.ag.b();
        if (com.xunmeng.pinduoduo.mall.c.s.U() && this.rootView == null) {
            this.rootView = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c02fd, (ViewGroup) null);
            if (com.xunmeng.pinduoduo.mall.c.s.V()) {
                if (this.rootView != null) {
                    this.s = (RecyclerView) this.rootView.findViewById(R.id.pdd_res_0x7f09122a);
                }
                this.t = new com.xunmeng.pinduoduo.mall.b.au(context);
                this.t.i(false);
                if (this.s != null) {
                    this.s.setAdapter(this.t);
                }
                this.t.t();
            }
        }
        cg();
        if (this.aN) {
            this.p = new com.xunmeng.pinduoduo.mall.h.b(context);
        }
        CouponInfoViewModel couponInfoViewModel = (CouponInfoViewModel) ViewModelProviders.of((FragmentActivity) context).get(CouponInfoViewModel.class);
        this.eZ = couponInfoViewModel;
        couponInfoViewModel.h(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.mall.i

            /* renamed from: a  reason: collision with root package name */
            private final MallFragment f17757a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f17757a.dK((com.xunmeng.pinduoduo.mall.entity.q) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17757a = this;
            }
        });
        hL();
        hQ("OnAttach");
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public void onBack() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9489).f1422a) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        NewEventTrackerUtils.with(getContext()).pageElSn(3070244).click().track();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, bS, false, 9490);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        a aVar = this.fz;
        if (aVar != null) {
            return aVar.a();
        }
        com.xunmeng.pinduoduo.mall.combiner_order.aa aaVar = null;
        if (this.u != null) {
            aaVar = (com.xunmeng.pinduoduo.mall.combiner_order.aa) com.xunmeng.pinduoduo.mall.c.r.a(this.bs, this.u.getCurrentItem());
        }
        if (this.V != null && aaVar != null && aaVar.b && this.V.P()) {
            this.V.I();
            return true;
        }
        try {
            hN();
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), visibleType}, this, bS, false, 9467).f1422a) {
            return;
        }
        super.onBecomeVisible(z, visibleType);
        hQ("onBecomeVisible");
        hB(this.ag);
        hb(z, visibleType);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, bS, false, 9485).f1422a) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091037) {
            onGo2Top();
        } else if (id == R.id.pdd_res_0x7f09101b) {
            hM();
            gu();
        } else if (id == R.id.pdd_res_0x7f090dd7) {
            onBack();
        } else if (id == R.id.pdd_res_0x7f090c02) {
            onShare();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, bS, false, 9069).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).e();
        com.xunmeng.pinduoduo.mall.combiner_order.p.h();
        super.onCreate(bundle);
        fK(bundle);
        com.xunmeng.pinduoduo.mall.o.d.c.add(new WeakReference<>(this));
        hQ("onCreate");
        gk();
        com.xunmeng.pinduoduo.ad.a.a(this);
        fL();
        fN();
        this.fa = new com.xunmeng.pinduoduo.mall.model.a(this, this.ck, this.eZ);
        this.S = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f08010f);
        this.bf = new com.xunmeng.pinduoduo.mall.c.l(getContext(), getActivity());
        this.bx = CombinedOrderModel.i(getContext(), this.ck);
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).f();
        if (com.xunmeng.pinduoduo.mall.c.s.d()) {
            com.xunmeng.pinduoduo.mall.c.f.a(this.ck, this);
            com.xunmeng.pinduoduo.mall.m.d.f(this.ck).h();
        }
        com.xunmeng.pinduoduo.mall.m.a.c(this.ck);
        com.xunmeng.pinduoduo.mall.m.c.a();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9464).f1422a) {
            return;
        }
        super.onDestroy();
        com.xunmeng.pinduoduo.ad.a.b(this);
        if (!com.xunmeng.pinduoduo.mall.o.d.c.isEmpty()) {
            com.xunmeng.pinduoduo.mall.o.d.c.pollLast();
        }
        if (this.p != null && com.xunmeng.pinduoduo.mall.c.s.N()) {
            this.p.h();
        }
        unRegisterEvent(eY);
        ha();
        if (this.s != null) {
            this.s.setAdapter(null);
            this.t.L();
        }
        if (this.y != null) {
            this.y.k();
        }
        if (com.xunmeng.pinduoduo.mall.c.s.d()) {
            com.xunmeng.pinduoduo.mall.m.d.f(this.ck).i(this.ck);
            com.xunmeng.pinduoduo.mall.c.f.b(this.ck, this);
        }
        if (com.xunmeng.pinduoduo.mall.c.s.c()) {
            com.xunmeng.pinduoduo.util.as.a(this);
        }
        com.xunmeng.pinduoduo.mall.combiner_order.p.i();
        com.xunmeng.pinduoduo.mall.m.c.b();
        com.xunmeng.pinduoduo.mall.c.ag.h();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9460).f1422a) {
            return;
        }
        super.onDestroyView();
        if (this.t != null) {
            this.t.unregisterAdapterDataObserver(this.fe);
        }
        if (this.x != null) {
            this.x.unregisterDataSetObserver(this.ff);
        }
        if (com.xunmeng.pinduoduo.mall.c.s.Y() && (this.rootView instanceof MallRootFrameLayout)) {
            ((MallRootFrameLayout) this.rootView).setOnSizeChangedListener(null);
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public void onGo2Top() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9492).f1422a) {
            return;
        }
        this.bq = true;
        if (this.C != null) {
            this.C.scrollTo(0, 0);
            if (this.r != 0 && this.n != null) {
                this.n.v(true);
            }
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(ca()); i++) {
            gm(i);
        }
        if (this.y != null) {
            this.y.s();
        }
        hH(false);
        if (this.bk && this.u != null) {
            this.u.setSlideEnable(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public void onHeaderDoubleTap() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9513).f1422a) {
            return;
        }
        onGo2Top();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9461).f1422a) {
            return;
        }
        super.onPause();
        if (this.p != null) {
            this.p.e();
        }
        if (com.xunmeng.pinduoduo.mall.c.s.d()) {
            com.xunmeng.pinduoduo.mall.m.d f = com.xunmeng.pinduoduo.mall.m.d.f(this.ck);
            if (!f.x()) {
                f.n();
                f.k();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9072).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).l();
        super.onResume();
        hQ("onResume");
        if (this.fw) {
            this.fw = false;
            MallProductPageView hI = hI();
            if (hI != null) {
                com.xunmeng.pinduoduo.mall.entity.p productTabInfo = hI.getProductTabInfo();
                com.xunmeng.pinduoduo.mall.widget.a aVar = this.fd;
                if (aVar != null && aVar.s() && productTabInfo != null) {
                    this.fd.q(productTabInfo);
                }
            }
            gN(false);
        }
        if (com.xunmeng.pinduoduo.mall.c.s.s() && !this.bK) {
            bg.a().b("MallFragment#onResume", ai.f17345a, 2000L);
            this.bK = true;
        }
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).m();
        this.aY = true;
        if (this.h != null) {
            dD(this.h);
        }
        if (com.xunmeng.pinduoduo.mall.c.s.d()) {
            com.xunmeng.pinduoduo.mall.m.d f = com.xunmeng.pinduoduo.mall.m.d.f(this.ck);
            if (this.Z && !f.x()) {
                f.p(this.Y);
                f.m();
            } else {
                f.w(false);
                f.k();
                this.Z = true;
            }
            if (com.xunmeng.pinduoduo.mall.m.d.c == null) {
                f.g(f);
            }
            com.xunmeng.pinduoduo.mall.c.o.a(this.W, 0);
        }
        if (this.bA) {
            if (this.bz) {
                hG();
            } else {
                this.bz = true;
            }
        } else {
            this.bz = true;
        }
        com.xunmeng.pinduoduo.mall.m.c.c(this.ck, getContext());
        if (this.V != null && this.bB && this.bD) {
            this.bB = false;
            this.bD = false;
            this.V.I();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9469).f1422a) {
            return;
        }
        super.onRetry();
        if (com.xunmeng.pinduoduo.mall.c.s.j()) {
            if (hI() == null) {
                com.xunmeng.pinduoduo.mall.c.o.a(this.V, 8);
            }
            this.bG = true;
            com.xunmeng.pinduoduo.mall.combiner_order.r.f17497a = true;
            if (this.fy && !this.aV) {
                z = false;
            } else {
                z = true;
            }
            gt(z);
            if (this.y != null) {
                this.y.K(true);
            }
            gN(false);
            fT();
            return;
        }
        com.xunmeng.pinduoduo.mall.c.o.a(this.ai, 8);
        com.xunmeng.pinduoduo.mall.c.o.a(this.ak, 8);
        gt(false);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public void onShare() {
        if (!com.android.efix.d.c(new Object[0], this, bS, false, 9487).f1422a && !com.xunmeng.pinduoduo.util.aa.a() && this.h != null) {
            MallDecorationResponse.FavoriteInfo favoriteInfo = null;
            if (this.t != null) {
                favoriteInfo = this.t.l();
            }
            this.bf.b(this.h, this.ay, this.e, this.bh, this.fo, favoriteInfo, this.aW, this.q, null);
            NewEventTrackerUtils.with(getContext()).pageElSn(95832).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9070).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).j();
        super.onStart();
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).k();
        hQ("onStart");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9463).f1422a) {
            return;
        }
        super.onStop();
        com.xunmeng.pinduoduo.mall.widget.a aVar = this.fd;
        if (aVar != null) {
            aVar.o();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onSwipeToFinish() {
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9491).f1422a) {
            return;
        }
        try {
            hN();
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        super.onSwipeToFinish();
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public void showGo2Top(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, bS, false, 9493).f1422a) {
            return;
        }
        if (z) {
            if (this.B != null && this.B.getVisibility() == 8) {
                hH(true);
            }
        } else if (this.B != null && this.B.getVisibility() == 0) {
            hH(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public void showLoadDataError(boolean z, int i, HttpError httpError) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), httpError}, this, bS, false, 9484).f1422a && isAdded()) {
            cM(z);
            showNetworkErrorToast();
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public void showLoadDataFailure(boolean z, Exception exc) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), exc}, this, bS, false, 9483).f1422a && isAdded()) {
            cM(z);
            showNetworkErrorToast();
        }
    }

    private void fM(int i) {
        this.fl = i;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        this.as = z;
    }

    private void fN() {
        ForwardProps forwardProps;
        boolean z;
        boolean z2;
        boolean z3;
        Intent intent;
        String str;
        if (com.android.efix.d.c(new Object[0], this, bS, false, 9076).f1422a) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            long j = -1;
            if (intent != null) {
                j = com.xunmeng.pinduoduo.aop_defensor.j.c(intent, "router_time", -1L);
            }
            this.ad = j;
            com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).z("mall_router_time", this.ad);
            this.ae = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "preload_goods_enable", false);
            HashMap hashMap = new HashMap();
            if (this.ae) {
                str = "1";
            } else {
                str = "0";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_preload_goods_enable", str);
            com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).i(hashMap);
        }
        Map<String, String> passThroughContext = getPassThroughContext();
        if (passThroughContext != null) {
            this.ac = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(passThroughContext, "_x_query");
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            this.bh = forwardProps.getProps();
            this.i.H(this.bh);
            fR();
            try {
                String props = forwardProps.getProps();
                JSONObject jSONObject = new JSONObject(props);
                this.ck = jSONObject.optString("mall_id");
                this.e = jSONObject.optString("msn");
                fQ(props);
                this.i.s(this.ck);
                this.i.t(this.e);
                this.o.i(this.ck);
                int optInt = jSONObject.optInt("sort_type", -1);
                fO(jSONObject);
                this.N = jSONObject.optString("goods_id");
                fP();
                this.O = jSONObject.optString("query");
                this.P = jSONObject.optString("source_from");
                int optInt2 = jSONObject.optInt("refer_pdd_type");
                this.aq = jSONObject.optInt("mall_tab_type");
                this.ar = jSONObject.optString("mall_tab_key");
                this.bV = jSONObject.optString("mall_comment_label_id");
                this.fl = jSONObject.optInt("focus_content", -1);
                if (!com.xunmeng.pinduoduo.mall.c.s.ap()) {
                    fM(this.fl);
                }
                this.i.u(optInt2);
                this.ax = jSONObject.optString("invite_favor_generate_id");
                this.ay = jSONObject.optString("refer_page_sign");
                this.az = jSONObject.optString("new_store");
                this.aA = jSONObject.optString("mall_action");
                if (!TextUtils.isEmpty(this.az)) {
                    z = true;
                } else {
                    z = false;
                }
                this.aT = z;
                if (!TextUtils.isEmpty(this.az)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.aU = z2;
                this.aB = jSONObject.optString("mkt_sc");
                this.aC = jSONObject.optString("_oc_promotion_tag");
                this.aD = jSONObject.optString("_oc_refer_ad");
                this.aJ = jSONObject.optString("has_played_video");
                this.aK = jSONObject.optString("has_played_cycle_photo");
                this.aE.a(jSONObject);
                this.aF = jSONObject.optString("merge_pay_collect_order_amount");
                this.aH = jSONObject.optString("show_condition");
                this.aL = jSONObject.optInt("show_priority_type", 0);
                this.aX = jSONObject.optString("has_decoration");
                if (jSONObject.optInt("has_decoration") == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.aW = z3;
                this.aG = jSONObject.optString("refer_page_el_sn");
                this.aI = jSONObject.optString("pr_page_from");
                com.xunmeng.pinduoduo.mall.c.b.f17444a = this.aW;
                this.aM = com.xunmeng.pinduoduo.basekit.commonutil.b.b(com.xunmeng.pinduoduo.apollo.a.l().y("app_mall.mall_delay_time", "300"));
                if (this.aq < 0 || this.aq > 2) {
                    this.aq = 0;
                }
                if (this.aq == 0 && optInt > 0) {
                    this.aq = 1;
                }
                if (TextUtils.isEmpty(this.ar)) {
                    int i = this.aq;
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2) {
                                this.ar = "mall_category";
                            }
                        } else {
                            this.ar = "mall_goods";
                        }
                    } else {
                        this.ar = "home_page";
                    }
                }
                if (!TextUtils.isEmpty(jSONObject.optString("spike_from"))) {
                    NewEventTrackerUtils.with(getContext()).pageElSn(454848).append("spike_from_id", jSONObject.optString("spike_from")).impr().track();
                }
                String aX = com.xunmeng.pinduoduo.mall.c.s.aX();
                if ("1".equals(aX)) {
                    this.aM = 0L;
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("mall_delay_load_product", "1");
                    com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).i(hashMap2);
                } else if ("2".equals(aX)) {
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("mall_delay_load_product", "2");
                    com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).i(hashMap3);
                }
            } catch (Exception e) {
                Logger.e("MallFragment", e);
            }
        }
        hQ("parseMallInfo");
    }

    private void fQ(String str) {
        PageStack pageStack;
        if (com.android.efix.d.c(new Object[]{str}, this, bS, false, 9084).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(this.e)) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, BaseFragment.EXTRA_KEY_PROPS, str);
            List<PageStack> a2 = com.xunmeng.pinduoduo.api_router.a.a.a().a();
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(a2);
            if (u >= 2 && (pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, u - 2)) != null) {
                String str2 = pageStack.page_url;
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "last_page", str2);
                Logger.logI("MallFragment", "reportMallSnEmpty.last page url:" + str2, "0");
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pr_page_from", com.xunmeng.pinduoduo.aop_defensor.k.a(str).optString("pr_page_from"));
                } catch (JSONException e) {
                    Logger.i("MallFragment", e);
                }
            }
            Map<String, String> referPageContext = getReferPageContext();
            for (String str3 : referPageContext.keySet()) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, str3, (String) com.xunmeng.pinduoduo.aop_defensor.l.h(referPageContext, str3));
            }
            com.xunmeng.pinduoduo.common.track.a.a().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30020")).d(10000).f("msn empty").g(hashMap).l();
        }
        hQ("reportMallSnEmpty");
    }

    private int gU() {
        return this.E + eW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gw(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, bS, false, 9256).f1422a) {
            return;
        }
        ForwardProps forwardProps = new ForwardProps("mall_comment.html");
        forwardProps.setType("pdd_mall_comment");
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.bh)) {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(this.bh);
            }
            if (jSONObject.has("goods_id")) {
                jSONObject.remove("goods_id");
            }
            jSONObject.put("mall_id", this.ck);
            jSONObject.put("msn", this.e);
            jSONObject.put("mall_props", cx());
            jSONObject.put("mall_comment_type", i);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        forwardProps.setProps(jSONObject.toString());
        com.xunmeng.pinduoduo.router.e.a(getActivity(), forwardProps, null);
    }

    private void gy(List<q.a> list) {
        if (this.bg != null && this.bg.b != null) {
            this.bg.b.b = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hm() {
        if (!this.M && !this.ba) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dB(View view) {
        if (this.x != null && this.u != null && this.x.c(this.u.getCurrentItem()) == view) {
            dC();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dE() {
        if (this.C != null) {
            this.C.scrollBy(0, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dF() {
        if (this.C != null) {
            this.C.scrollBy(0, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dI() {
        if (this.u != null) {
            this.u.setCurrentItem(this.ag);
        }
        if (this.R != null) {
            this.R.A(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dK(com.xunmeng.pinduoduo.mall.entity.q qVar) {
        if (this.t != null) {
            this.t.K();
        }
        gx(qVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dL() {
        this.bt = new MMKVCompat.a(MMKVModuleSource.Mall, "pdd_mall").a(MMKVCompat.ProcessMode.onlyMainProcess).f().getString("Mall_Product_List_Type_" + this.ck, this.bt);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dP(int i, int i2, int i3, int i4) {
        int i5;
        boolean z = true;
        this.fs++;
        if (this.q) {
            this.fm = i2 - this.E;
        } else if (this.bk) {
            this.fm = (i2 - this.E) - eR;
        } else {
            this.fm = ((i2 - this.E) - eW) + eS;
        }
        if (this.C != null) {
            this.C.setHeaderHeight(this.fm);
        }
        if (com.xunmeng.pinduoduo.mall.c.s.am()) {
            if (!this.aU && this.fm > 0 && this.as) {
                this.as = false;
                bg.a().c("MallFragment#initTitleBar", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.ah

                    /* renamed from: a  reason: collision with root package name */
                    private final MallFragment f17344a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f17344a.dS();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17344a = this;
                    }
                });
            }
            HandlerBuilder.getMainHandler(ThreadBiz.Mall).postDelayed("MallFragment#initTitleBar", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.aj

                /* renamed from: a  reason: collision with root package name */
                private final MallFragment f17346a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17346a.dR();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17346a = this;
                }
            }, 800L);
        } else if (this.as && !this.aU && this.fm > 0) {
            this.as = false;
            bg.a().c("MallFragment#initTitleBar", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.ak

                /* renamed from: a  reason: collision with root package name */
                private final MallFragment f17347a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17347a.dQ();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17347a = this;
                }
            });
        }
        this.C.G(0, i2);
        hl();
        if (this.fm > 0) {
            this.C.I(true);
        }
        if (this.n != null) {
            if (this.aP && this.q) {
                this.n.h(false);
            } else {
                com.xunmeng.pinduoduo.mall.holder.at atVar = this.n;
                if (this.bj != 1 && this.bj != 0) {
                    z = false;
                }
                atVar.h(z);
            }
        }
        ViewGroup.LayoutParams layoutParams = this.an.getLayoutParams();
        layoutParams.height = this.D.getHeight();
        this.an.setLayoutParams(layoutParams);
        if (this.aV) {
            if (i2 > ScreenUtil.getDisplayHeight(getContext())) {
                ViewGroup.LayoutParams layoutParams2 = this.C.getLayoutParams();
                layoutParams2.height = i2;
                this.C.setLayoutParams(layoutParams2);
                return;
            }
            if (this.q) {
                i5 = eR;
            } else if (!this.bk) {
                i5 = eS;
            } else {
                i5 = -1;
            }
            if (i5 != -1) {
                ViewGroup.LayoutParams layoutParams3 = this.v.getLayoutParams();
                layoutParams3.height += i5;
                this.v.setLayoutParams(layoutParams3);
            }
            gf(this.ag);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dQ() {
        if (this.C != null) {
            this.C.scrollTo(0, this.fm);
        }
        hk();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dT(final Map map) {
        if (map == null) {
            return;
        }
        cs();
        for (Map.Entry entry : map.entrySet()) {
            final com.xunmeng.pinduoduo.mall.entity.p pVar = (com.xunmeng.pinduoduo.mall.entity.p) entry.getKey();
            if (pVar != null && pVar.i()) {
                if (this.y != null && pVar == this.y.getProductTabInfo()) {
                    pVar.o();
                }
                if (this.V != null) {
                    this.V.D((List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, this.V.getCurrentPageTabInfo()), this.ck, this.e);
                }
                if (((List) entry.getValue()) != null) {
                    this.V.O(pVar, new com.xunmeng.pinduoduo.mall.combiner_order.f() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.23

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f17314a;

                        @Override // com.xunmeng.pinduoduo.mall.combiner_order.f
                        public void e(String str, com.xunmeng.pinduoduo.mall.entity.combinedOrder.b bVar) {
                            String b2;
                            String str2;
                            if (!com.android.efix.d.c(new Object[]{str, bVar}, this, f17314a, false, 8973).f1422a && !com.xunmeng.pinduoduo.util.a.c(MallFragment.this.getContext()) && bVar != null) {
                                pVar.l(true);
                                MallFragment.this.bx.w(pVar, bVar);
                                if (MallFragment.this.V != null && (MallFragment.this.bx.t(MallFragment.this.V.getCurrentPageTabInfo()) > 0 || com.xunmeng.pinduoduo.mall.c.s.aZ())) {
                                    MallFragment.this.V.D((List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, MallFragment.this.V.getCurrentPageTabInfo()), MallFragment.this.ck, MallFragment.this.e);
                                }
                                MallFragment.this.V.aa(bVar.c, pVar);
                                b.C0724b f = bVar.f();
                                if (MallFragment.this.aO) {
                                    Map<String, b.C0724b> map2 = MallFragment.this.bE;
                                    if (pVar.b() != null) {
                                        str2 = pVar.b();
                                    } else {
                                        str2 = com.pushsdk.a.d;
                                    }
                                    com.xunmeng.pinduoduo.aop_defensor.l.I(map2, str2, f);
                                    MallFragment.this.fU();
                                }
                                b.a aVar = bVar.b;
                                List<b.j> list = bVar.f17585a;
                                String b3 = pVar.b();
                                if (!TextUtils.isEmpty(b3)) {
                                    com.xunmeng.pinduoduo.aop_defensor.l.K(MallFragment.this.bM, b3, aVar);
                                    com.xunmeng.pinduoduo.aop_defensor.l.K(MallFragment.this.bN, b3, list);
                                }
                                if (TextUtils.equals(pVar.b(), MallFragment.this.V.getCurrentPageTabInfo().b())) {
                                    MallFragment.this.V.U(aVar, list);
                                }
                                boolean E = MallFragment.this.V.E();
                                MallFragment.this.V.K(MallFragment.this.B, E, MallFragment.this.V.t);
                                List<MallProductPageView> list2 = null;
                                if (MallFragment.this.x != null) {
                                    list2 = MallFragment.this.x.d();
                                }
                                if (list2 != null) {
                                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                                    while (V.hasNext()) {
                                        MallProductPageView mallProductPageView = (MallProductPageView) V.next();
                                        if (mallProductPageView != null && (b2 = pVar.b()) != null && com.xunmeng.pinduoduo.aop_defensor.l.R(b2, mallProductPageView.getProductTabInfo().b())) {
                                            mallProductPageView.Q(com.xunmeng.pinduoduo.mall.combiner_order.aa.c(MallFragment.this.bs, pVar.b()), E);
                                        }
                                    }
                                }
                                MallFragment.this.hQ("initOrderView");
                            }
                        }

                        @Override // com.xunmeng.pinduoduo.mall.combiner_order.f
                        public void f() {
                            if (com.android.efix.d.c(new Object[0], this, f17314a, false, 8983).f1422a) {
                                return;
                            }
                            pVar.l(true);
                            if (MallFragment.this.V != null) {
                                MallFragment.this.V.D((List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, MallFragment.this.V.getCurrentPageTabInfo()), MallFragment.this.ck, MallFragment.this.e);
                            }
                            MallFragment.this.hQ("initOrderViewFailed");
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073SM", "0");
                        }
                    });
                    pVar.j(false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Boolean dU() {
        com.xunmeng.pinduoduo.mall.j.a aVar = this.fb;
        if (aVar != null) {
            return Boolean.valueOf(!aVar.d());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dV(PromotionDialogCouponInfo.RegionPromotion regionPromotion, boolean z, int i, Object obj) {
        if (i == 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073W0", "0");
            com.xunmeng.pinduoduo.mall.model.a aVar = this.fa;
            if (aVar != null) {
                aVar.b = true;
                this.fa.g();
            } else {
                this.i.C(regionPromotion, z);
            }
            bg.a().b("mall_MallFragment_onReceive_MALL_LIKE_COUPON_DIALOG", hp(), 2000L);
            return;
        }
        ToastUtil.showCustomToast(ImString.get(R.string.app_mall_attention_failed), 17);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void du() {
        PromotionDialogCouponInfo.RegionPromotion regionPromotion;
        if (this.h != null) {
            regionPromotion = com.xunmeng.pinduoduo.mall.c.al.i(this.h.getDialogCouponInfo());
        } else {
            regionPromotion = null;
        }
        if (regionPromotion == null) {
            return;
        }
        Message0 message0 = new Message0(BotMessageConstants.FAVORITE_CHANED);
        message0.put("type", 4);
        message0.put("mall_id", this.ck);
        message0.put("extra", regionPromotion);
        message0.put("is_auto", true);
        MessageCenter.getInstance().send(message0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dz() {
        if (this.y != null) {
            this.y.E();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        char c2;
        PromotionDialogCouponInfo.RegionPromotion regionPromotion;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        String str;
        com.xunmeng.pinduoduo.mall.widget.a aVar;
        MallPageGoods.MallPrioritySortInfo mallPrioritySortInfo;
        int headerHeight;
        JSONObject jSONObject;
        if (com.android.efix.d.c(new Object[]{message0}, this, bS, false, 9053).f1422a) {
            return;
        }
        String str2 = message0.name;
        if (com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            return;
        }
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str2)) {
            case -2125312442:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "change_goods_show_type_notification")) {
                    c2 = 21;
                    break;
                }
                c2 = 65535;
                break;
            case -2008640565:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, BotMessageConstants.APP_GO_TO_BACK)) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -1534734431:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "legoOnJoinMemberResult")) {
                    c2 = 14;
                    break;
                }
                c2 = 65535;
                break;
            case -1285983296:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "close_browse_red_packet_view")) {
                    c2 = 16;
                    break;
                }
                c2 = 65535;
                break;
            case -1228492879:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "kPDDMallEnterGoodsPageNotification")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -844089281:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, BotMessageConstants.APP_GO_TO_FRONT)) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -775575329:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION)) {
                    c2 = 23;
                    break;
                }
                c2 = 65535;
                break;
            case -619219183:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, BotMessageConstants.FAVORITE_CHANED)) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -530192072:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "grpLitePaidGroupMounted")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case -503643246:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "msgMallPageDecorateReady")) {
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case -312978721:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "kPDDMallWebLoadFinishNotification")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -224451147:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "KPDDMallWebEnterGoodsDetailNotification")) {
                    c2 = 17;
                    break;
                }
                c2 = 65535;
                break;
            case 197895031:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "mallOnTakenCouponResult")) {
                    c2 = 15;
                    break;
                }
                c2 = 65535;
                break;
            case 366067412:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "mallOnJoinMemberResult")) {
                    c2 = '\r';
                    break;
                }
                c2 = 65535;
                break;
            case 375367116:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "grpLiteGroupMounted")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case 380649208:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "MallPopupTakeMerchantCouponNotification")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 613241772:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, BotMessageConstants.SUCCESS_VERIFICATION_CRAWLER)) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 1031285704:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "mallTakeCouponByDecoration")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case 1299289573:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "OrderCreatedNotification")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case 1414741991:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "mall_sku_changed")) {
                    c2 = 20;
                    break;
                }
                c2 = 65535;
                break;
            case 1442016885:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "notification_move_up")) {
                    c2 = 19;
                    break;
                }
                c2 = 65535;
                break;
            case 1617480259:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "ClickSkuEntryProductDetail")) {
                    c2 = 18;
                    break;
                }
                c2 = 65535;
                break;
            case 2055431243:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "click_go_pay_take_coupon_success")) {
                    c2 = 22;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                if (com.xunmeng.pinduoduo.mall.c.s.d()) {
                    com.xunmeng.pinduoduo.mall.m.d.f(this.ck).k();
                    break;
                }
                break;
            case 1:
                if (com.xunmeng.pinduoduo.mall.c.s.d()) {
                    com.xunmeng.pinduoduo.mall.m.d.f(this.ck).j();
                    break;
                }
                break;
            case 2:
                int optInt = message0.payload.optInt("type");
                if (optInt == 1 && com.xunmeng.pinduoduo.mall.c.s.d()) {
                    com.xunmeng.pinduoduo.mall.m.d.f(this.ck).v();
                }
                if (optInt == 0 && this.af) {
                    gZ(false);
                    this.af = false;
                    break;
                } else {
                    int optInt2 = message0.payload.optInt("what");
                    Object opt = message0.payload.opt("extra");
                    if (optInt2 == 1011 && opt != null) {
                        Bundle bundle = (Bundle) opt;
                        if ((bundle.getSerializable(BotMessageConstants.KEY_LOGIN_BUNDLE) instanceof PromotionDialogCouponInfo.RegionPromotion) && (regionPromotion = (PromotionDialogCouponInfo.RegionPromotion) bundle.getSerializable(BotMessageConstants.KEY_LOGIN_BUNDLE)) != null) {
                            if (regionPromotion.detailType == 2) {
                                boolean z = bundle.getBoolean("like_dialog_auto");
                                Message0 message02 = new Message0(BotMessageConstants.FAVORITE_CHANED);
                                message02.put("type", 5);
                                message02.put("mall_id", this.ck);
                                message02.put("extra", regionPromotion);
                                message02.put("is_auto", Boolean.valueOf(z));
                                MessageCenter.getInstance().send(message02);
                            } else {
                                hK(regionPromotion);
                            }
                        }
                        if (bundle.getBoolean("coupon_is_need_retry") && com.xunmeng.pinduoduo.mall.c.s.z()) {
                            onRetry();
                        }
                    } else {
                        onRetry();
                    }
                    if (this.t != null) {
                        this.t.A(message0.payload.optInt("type", -2), optInt2, opt);
                        break;
                    }
                }
                break;
            case 3:
                JSONObject jSONObject2 = message0.payload;
                if (jSONObject2 != null) {
                    int optInt3 = jSONObject2.optInt("type", -1);
                    if (optInt3 == -1) {
                        optInt3 = jSONObject2.optInt("publisher_type", -1);
                    }
                    int i = optInt3;
                    if (i == 0 || 1 == i) {
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("favorite_type", 0);
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, i);
                            jSONObject4.put("goods_id", jSONObject2.optString("goods_id"));
                            jSONObject3.put("changes", jSONObject4);
                        } catch (JSONException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                        AMNotification.get().broadcast("KPDDMallAMNotificationGoodsFav", jSONObject3);
                        hJ(BotMessageConstants.FAVORITE_CHANED, i == 0, jSONObject2);
                        this.bB = true;
                        if (i == 0 && com.xunmeng.pinduoduo.mall.c.f.c(this.ck) == this && (optJSONObject = jSONObject2.optJSONObject("params")) != null && (optJSONObject2 = optJSONObject.optJSONObject("extend_map")) != null) {
                            String optString = optJSONObject2.optString("fav_private_domain_cart");
                            if (com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.mall.e.a.b, optString) || com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.mall.e.a.f17540a, optString)) {
                                String optString2 = optJSONObject.optString("goods_id");
                                if (com.xunmeng.pinduoduo.aop_defensor.l.R("2", com.xunmeng.pinduoduo.mall.c.s.bm())) {
                                    str = optJSONObject.optString("sku_id");
                                    Logger.logI("MallFragment", "FAVORITE_CHANED sku_id " + str, "0");
                                    if (TextUtils.isEmpty(str)) {
                                        str = optJSONObject.optString("default_sku_id");
                                        Logger.logI("MallFragment", "FAVORITE_CHANED default_sku_id " + str, "0");
                                    }
                                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.xunmeng.pinduoduo.mall.c.s.bm())) {
                                    str = optJSONObject.optString("default_sku_id");
                                    Logger.logI("MallFragment", "FAVORITE_CHANED 2 default_sku_id  " + str, "0");
                                } else {
                                    str = null;
                                }
                                if (!isResumed() && da() && !TextUtils.isEmpty(str) && (aVar = this.fd) != null) {
                                    aVar.p(optString2, str, com.xunmeng.pinduoduo.aop_defensor.l.q(message0));
                                    Logger.logI("MallFragment", "FAVORITE_CHANED 3 message  " + com.xunmeng.pinduoduo.aop_defensor.l.q(message0), "0");
                                }
                            }
                        }
                    }
                    String optString3 = jSONObject2.optString("mall_id");
                    if (TextUtils.isEmpty(optString3)) {
                        optString3 = jSONObject2.optString("publisher_id");
                    }
                    if (!TextUtils.isEmpty(optString3) && com.xunmeng.pinduoduo.aop_defensor.l.R(optString3, this.ck)) {
                        if (!fF(jSONObject2.opt("extra"), jSONObject2, i)) {
                            if (i == 5) {
                                this.bC = true;
                                return;
                            }
                            return;
                        }
                        gX(i == 2, true);
                        if (this.y != null) {
                            this.y.y(null, this.l);
                        }
                        com.xunmeng.pinduoduo.mall.model.a aVar2 = this.fa;
                        if (aVar2 != null) {
                            aVar2.b = i == 2;
                            this.fa.g();
                        } else if (!this.bC && com.xunmeng.pinduoduo.mall.c.s.f()) {
                            com.xunmeng.pinduoduo.mall.l.b bVar = this.i;
                            if (i != 2) {
                                r3 = false;
                            }
                            bVar.D(r3);
                        } else {
                            this.bC = false;
                        }
                        String optString4 = jSONObject2.optString("like_from");
                        this.aa = optString4;
                        if (i == 2 && !TextUtils.isEmpty(optString4) && !com.xunmeng.pinduoduo.aop_defensor.l.R("101001", optString4) && !com.xunmeng.pinduoduo.aop_defensor.l.R("100802", optString4)) {
                            hF();
                            break;
                        }
                    }
                }
                break;
            case 4:
                if (this.af) {
                    gZ(false);
                    this.af = false;
                    break;
                }
                break;
            case 5:
                com.xunmeng.pinduoduo.mall.model.a aVar3 = this.fa;
                if (aVar3 != null) {
                    aVar3.g();
                    break;
                } else {
                    gt(true);
                    break;
                }
            case 6:
                boolean optBoolean = message0.payload.optBoolean("selected_condition", false);
                fI(message0.payload, "mall_goods");
                if (optBoolean && (mallPrioritySortInfo = (MallPageGoods.MallPrioritySortInfo) com.xunmeng.pinduoduo.mall.c.r.a(this.T, 0)) != null) {
                    String condition = mallPrioritySortInfo.getCondition();
                    if (!TextUtils.isEmpty(condition) && this.y != null) {
                        this.y.x(condition);
                        gZ(false);
                        break;
                    }
                }
                break;
            case 7:
                bg.a().b("MallFragment#onReceive_MALL_LOAD_WEB_FINISH_NOTIFICATION", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.a

                    /* renamed from: a  reason: collision with root package name */
                    private final MallFragment f17338a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f17338a.dW();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17338a = this;
                    }
                }, 1000L);
                break;
            case '\b':
                if (this.t != null) {
                    this.t.J(message0.payload);
                    break;
                }
                break;
            case 11:
                hJ("OrderCreatedNotification", false, message0.payload);
                break;
            case '\f':
                if (message0.payload != null) {
                    try {
                        long optLong = message0.payload.optLong("fsn");
                        long optLong2 = message0.payload.optLong("fs");
                        if (AppMallPreloadListener.preloadStartSystemTime != -1 && this.ad != -1) {
                            com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).z("mall_page_decorate_fsn_ready", (optLong - AppMallPreloadListener.preloadStartSystemTime) + this.ad);
                            com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).y("mall_page_decorate_fsn_ready2");
                        }
                        if (optLong2 > 0) {
                            com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).z("mall_page_decorate_fs", (optLong2 - AppMallPreloadListener.preloadStartSystemTime) + this.ad);
                        }
                        if (com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).B("has_pic") != -1) {
                            com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).y("mall_has_web_home_page");
                            HashMap hashMap = new HashMap();
                            hashMap.put("mall_submit_source", "0");
                            com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).i(hashMap);
                            if (com.xunmeng.pinduoduo.mall.c.s.h()) {
                                com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).A("has_web_home_page");
                            }
                            com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).C();
                            dq();
                        }
                    } catch (Exception e2) {
                        Logger.e("MallFragment", e2);
                    }
                    PLog.logV("MallFragment", message0.payload.toString(), "0");
                    break;
                }
                break;
            case '\r':
                fH(message0.payload);
                break;
            case 14:
                fH(message0.payload);
                break;
            case 15:
                fG(message0.payload);
                break;
            case 16:
                com.xunmeng.pinduoduo.mall.c.o.b(this.W);
                break;
            case 17:
                if (com.xunmeng.pinduoduo.mall.c.s.d()) {
                    com.xunmeng.pinduoduo.mall.m.d f = com.xunmeng.pinduoduo.mall.m.d.f(this.ck);
                    f.l();
                    f.w(true);
                    break;
                }
                break;
            case 18:
                if (this.bB) {
                    this.bB = false;
                }
                this.bD = true;
                break;
            case 19:
                if (this.C != null && (headerHeight = this.C.getHeaderHeight() - this.C.getScrollY()) >= 0 && headerHeight < eT) {
                    this.C.setScrollY(this.C.getHeaderHeight());
                    break;
                }
                break;
            case 20:
                JSONObject jSONObject5 = message0.payload;
                if (jSONObject5 != null) {
                    String optString5 = jSONObject5.optString("goods_id");
                    boolean optBoolean2 = jSONObject5.optBoolean("is_selected");
                    if (!TextUtils.isEmpty(optString5)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.K(this.bF, optString5, Boolean.valueOf(optBoolean2));
                        fE(optString5);
                        break;
                    } else {
                        Logger.logE("MallFragment", "MALL_SKU_CHANGED:" + optString5, "0");
                        break;
                    }
                }
                break;
            case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                if (com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.mall.o.d.c).h(com.xunmeng.pinduoduo.mall.b.f17361a).h(m.f17786a).j(null) == this) {
                    hR(message0.payload);
                    break;
                }
                break;
            case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                if (this.bH && (jSONObject = message0.payload) != null && TextUtils.equals(jSONObject.optString("mall_id"), this.ck)) {
                    this.bG = true;
                    gt(true);
                    break;
                }
                break;
            case VideoShootType.VideoRecordMealByLego /* 23 */:
                if (message0.payload != null && this.fn) {
                    gt(true);
                    break;
                }
                break;
        }
        super.onReceive(message0);
    }

    public MallFragment() {
        this.pageContext = new MallHashMap(null);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.pageContext, "page_sn", "10039");
        this.bU = new b();
        this.fn = com.xunmeng.pinduoduo.mall.c.s.at();
        this.bW = new com.xunmeng.pinduoduo.mall.t.d<>(false);
        this.fo = new AnonymousClass13();
        this.bX = new com.xunmeng.pinduoduo.mall.a.b() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.14

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17300a;

            @Override // com.xunmeng.pinduoduo.mall.a.b
            public void c(String str) {
                if (com.android.efix.d.c(new Object[]{str}, this, f17300a, false, 8931).f1422a) {
                    return;
                }
                if (com.xunmeng.pinduoduo.mall.c.s.by() && MallFragment.this.V != null) {
                    MallFragment.this.V.I();
                }
                if (TextUtils.isEmpty(str)) {
                    MallFragment.this.bJ = true;
                    MallFragment.this.cc();
                    return;
                }
                MallFragment.this.bJ = true;
                MallFragment.this.cd(str);
            }

            @Override // com.xunmeng.pinduoduo.mall.a.b
            public void d() {
                if (!com.android.efix.d.c(new Object[0], this, f17300a, false, 8934).f1422a && MallFragment.this.fa != null) {
                    MallFragment.this.fa.g();
                }
            }
        };
        this.bY = new com.xunmeng.pinduoduo.mall.a.l() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.15

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17301a;
            private final boolean p = com.xunmeng.pinduoduo.mall.c.s.bx();

            @Override // com.xunmeng.pinduoduo.mall.a.l
            public void c() {
                if (com.android.efix.d.c(new Object[0], this, f17301a, false, 8939).f1422a) {
                    return;
                }
                MallFragment.this.i.r(com.pushsdk.a.d);
                MallFragment.this.i.o = 1;
                MallFragment.this.i.p = com.pushsdk.a.d;
            }

            @Override // com.xunmeng.pinduoduo.mall.a.l
            public void d(com.xunmeng.pinduoduo.mall.entity.az azVar, boolean z, boolean z2, JSONArray jSONArray, String str, final MallProductPageView mallProductPageView) {
                if (com.android.efix.d.c(new Object[]{azVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), jSONArray, str, mallProductPageView}, this, f17301a, false, 8942).f1422a || TextUtils.isEmpty(MallFragment.this.ck)) {
                    return;
                }
                MallFragment.this.i.k = MallFragment.this.aC;
                MallFragment.this.i.v(MallFragment.this.aE);
                MallFragment.this.i.m = MallFragment.this.aF;
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("discount_region", azVar.y())) {
                    com.xunmeng.pinduoduo.util.page_time.g.d(MallFragment.this.getActivity()).y("mall_first_request_product_discount");
                    MallFragment.this.i.L(azVar, new com.xunmeng.pinduoduo.mall.a.s() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.15.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f17302a;

                        @Override // com.xunmeng.pinduoduo.mall.a.s
                        public void d() {
                            if (com.android.efix.d.c(new Object[0], this, f17302a, false, 8932).f1422a) {
                                return;
                            }
                            mallProductPageView.ab();
                        }

                        @Override // com.xunmeng.pinduoduo.mall.a.s
                        public void e(boolean z3) {
                            if (com.android.efix.d.c(new Object[]{new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f17302a, false, 8933).f1422a) {
                                return;
                            }
                            com.xunmeng.pinduoduo.mall.a.t.a(this, z3);
                        }
                    });
                    return;
                }
                com.xunmeng.pinduoduo.util.page_time.g.d(MallFragment.this.getActivity()).y("mall_first_request_product");
                com.xunmeng.pinduoduo.mall.a.s sVar = new com.xunmeng.pinduoduo.mall.a.s() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.15.2
                    @Override // com.xunmeng.pinduoduo.mall.a.s
                    public void e(boolean z3) {
                        MallCombinedOrderView.u = z3;
                    }

                    @Override // com.xunmeng.pinduoduo.mall.a.s
                    public void d() {
                    }
                };
                if (mallProductPageView != null && mallProductPageView.g && z) {
                    Bundle arguments = MallFragment.this.getArguments();
                    if (arguments != null) {
                        MallFragment.this.i.z(arguments, azVar, MallFragment.this.ac, MallFragment.this.aC, sVar, MallFragment.this.aJ, MallFragment.this.aK, MallFragment.this.N, MallFragment.this.gj());
                        return;
                    }
                    return;
                }
                MallFragment.this.i.y(azVar, z, MallFragment.this.ac, MallFragment.this.aC, z2, sVar, jSONArray, str, MallFragment.this.aJ, MallFragment.this.aK, MallFragment.this.N, MallFragment.this.gj());
            }

            @Override // com.xunmeng.pinduoduo.mall.a.l
            public void e(List<String> list, boolean z, boolean z2, boolean z3) {
                if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f17301a, false, 8949).f1422a) {
                    return;
                }
                MallFragment.this.i.A(list, z, z2, z3);
            }

            @Override // com.xunmeng.pinduoduo.mall.a.l
            public void f(com.xunmeng.pinduoduo.mall.entity.h hVar) {
                if (com.android.efix.d.c(new Object[]{hVar}, this, f17301a, false, 8951).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.mall.recommend.c cVar = MallFragment.this.o;
                MallFragment mallFragment = MallFragment.this;
                cVar.h(mallFragment, hVar, mallFragment.ac);
            }

            @Override // com.xunmeng.pinduoduo.mall.a.l
            public void g() {
                if (com.android.efix.d.c(new Object[0], this, f17301a, false, 8958).f1422a) {
                    return;
                }
                if (MallFragment.this.C != null) {
                    MallFragment.this.C.scrollTo(0, MallFragment.this.C.getHeaderHeight());
                }
                MallFragment.this.aU = false;
                MallFragment.this.as = false;
                MallFragment.this.y.t();
            }

            @Override // com.xunmeng.pinduoduo.mall.a.l
            public void h(int i, int i2) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f17301a, false, 8961).f1422a) {
                    return;
                }
                MallFragment.this.dc(Integer.valueOf(i2));
                MallFragment.this.hn();
                MallFragment.this.bp = false;
                MallFragment.this.hi();
            }

            @Override // com.xunmeng.pinduoduo.mall.a.l
            public void i(String str, String str2) {
                if (com.android.efix.d.c(new Object[]{str, str2}, this, f17301a, false, 8965).f1422a) {
                    return;
                }
                MallFragment.this.cl = str;
                MallFragment.this.cp = str2;
            }

            @Override // com.xunmeng.pinduoduo.mall.a.l
            public void j(long j) {
                if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f17301a, false, 8969).f1422a) {
                    return;
                }
                MallFragment.this.hy(j);
            }

            @Override // com.xunmeng.pinduoduo.mall.a.l
            public void k(boolean z) {
                if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17301a, false, 8972).f1422a && z) {
                    MallFragment.this.as = false;
                    MallFragment.this.aU = false;
                    if (MallFragment.this.C != null) {
                        MallFragment.this.C.scrollTo(0, MallFragment.this.C.getHeaderHeight());
                    }
                    MallFragment.this.y.t();
                    MallFragment.this.hk();
                }
            }

            @Override // com.xunmeng.pinduoduo.mall.a.l
            public void l(HashSet<String> hashSet, boolean z) {
                if (com.android.efix.d.c(new Object[]{hashSet, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17301a, false, 8977).f1422a) {
                    return;
                }
                MallFragment.this.i.x(hashSet, z);
            }

            @Override // com.xunmeng.pinduoduo.mall.a.l
            public void m() {
                if (com.android.efix.d.c(new Object[0], this, f17301a, false, 8988).f1422a) {
                    return;
                }
                if (this.p) {
                    o();
                } else {
                    n();
                }
            }

            public void n() {
                if (!com.android.efix.d.c(new Object[0], this, f17301a, false, 8990).f1422a && MallFragment.this.V != null && MallFragment.this.bx != null) {
                    final com.xunmeng.pinduoduo.mall.entity.p o = MallFragment.this.bx.o();
                    MallTabInfo c2 = MallFragment.this.V.s.c();
                    if (c2 != null && c2.isHitMergePayExtendGray()) {
                        MallFragment.this.i.R(MallFragment.this.ck, c2, new CMTCallback<MallTabInfo>() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.15.3

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f17304a;

                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                            /* renamed from: d */
                            public void onResponseSuccess(int i, MallTabInfo mallTabInfo) {
                                Integer num = new Integer(i);
                                boolean z = false;
                                if (!com.android.efix.d.c(new Object[]{num, mallTabInfo}, this, f17304a, false, 8935).f1422a && mallTabInfo != null) {
                                    if (MallFragment.this.V.s == o) {
                                        z = true;
                                    }
                                    MallFragment.this.V.W(MallFragment.this.V.s);
                                    o.f(mallTabInfo);
                                    if (z) {
                                        MallFragment.this.V.C(MallFragment.this.V.s);
                                    }
                                }
                            }
                        });
                    }
                }
            }

            public void o() {
                List<MallProductPageView> list;
                com.xunmeng.pinduoduo.mall.entity.p pVar;
                final MallTabInfo c2;
                if (com.android.efix.d.c(new Object[0], this, f17301a, false, 8993).f1422a) {
                    return;
                }
                if (MallFragment.this.x != null) {
                    list = MallFragment.this.x.d();
                } else {
                    list = null;
                }
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    MallProductPageView mallProductPageView = (MallProductPageView) V.next();
                    if (MallFragment.this.bx != null) {
                        pVar = MallFragment.this.bx.o();
                    } else {
                        pVar = null;
                    }
                    final com.xunmeng.pinduoduo.mall.entity.p productTabInfo = mallProductPageView.getProductTabInfo();
                    if (MallFragment.this.V != null && MallFragment.this.bx != null && (c2 = productTabInfo.c()) != null && pVar.d()) {
                        MallFragment.this.i.R(MallFragment.this.ck, c2, new CMTCallback<MallTabInfo>() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.15.4

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f17305a;

                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                            /* renamed from: e */
                            public void onResponseSuccess(int i, MallTabInfo mallTabInfo) {
                                Integer num = new Integer(i);
                                boolean z = false;
                                if (!com.android.efix.d.c(new Object[]{num, mallTabInfo}, this, f17305a, false, 8936).f1422a && mallTabInfo != null) {
                                    if (MallFragment.this.V.s == productTabInfo) {
                                        z = true;
                                    }
                                    MallFragment.this.V.W(MallFragment.this.V.s);
                                    c2.updateTabInfo(mallTabInfo);
                                    if (z) {
                                        MallFragment.this.V.C(MallFragment.this.V.s);
                                    }
                                }
                            }
                        });
                    }
                }
            }
        };
        this.fp = new com.xunmeng.pinduoduo.mall.a.p() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.16

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17306a;

            @Override // com.xunmeng.pinduoduo.mall.a.p
            public void c(View view) {
                if (com.android.efix.d.c(new Object[]{view}, this, f17306a, false, 8944).f1422a) {
                    return;
                }
                MallFragment.this.gu();
            }

            @Override // com.xunmeng.pinduoduo.mall.a.p
            public void d(View view) {
                if (com.android.efix.d.c(new Object[]{view}, this, f17306a, false, 8948).f1422a) {
                    return;
                }
                MallFragment.this.onBack();
            }

            @Override // com.xunmeng.pinduoduo.mall.a.p
            public void e(HashMap<String, String> hashMap) {
                if (com.android.efix.d.c(new Object[]{hashMap}, this, f17306a, false, 8950).f1422a) {
                    return;
                }
                MallFragment.this.cX(hashMap);
            }

            @Override // com.xunmeng.pinduoduo.mall.a.p
            public void f() {
                if (com.android.efix.d.c(new Object[0], this, f17306a, false, 8953).f1422a) {
                    return;
                }
                MallFragment.this.cK();
            }

            @Override // com.xunmeng.pinduoduo.mall.a.p
            public void g() {
                if (com.android.efix.d.c(new Object[0], this, f17306a, false, 8960).f1422a) {
                    return;
                }
                if (MallFragment.this.x != null) {
                    MallFragment.this.x.k(MallFragment.this.x.g("mall_category"), true);
                    MallFragment.this.x.k(MallFragment.this.x.g("mall_category"), false);
                }
                NewEventTrackerUtils.with(MallFragment.this.getContext()).pageElSn(388775).impr().track();
            }

            @Override // com.xunmeng.pinduoduo.mall.a.p
            public void h(boolean z) {
                boolean z2 = true;
                if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17306a, false, 8964).f1422a) {
                    return;
                }
                MallFragment mallFragment = MallFragment.this;
                mallFragment.gW((z || !mallFragment.hm()) ? false : false);
            }

            @Override // com.xunmeng.pinduoduo.mall.a.p
            public void i(boolean z) {
                if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17306a, false, 8967).f1422a) {
                    return;
                }
                MallFragment.this.aS = !z ? 1 : 0;
                if (z) {
                    MallFragment.this.hj();
                } else {
                    MallFragment.this.db();
                }
            }

            @Override // com.xunmeng.pinduoduo.mall.a.p
            public void j() {
                if (com.android.efix.d.c(new Object[0], this, f17306a, false, 8971).f1422a) {
                    return;
                }
                MallFragment.this.onHeaderDoubleTap();
            }
        };
        this.fq = new AnonymousClass17();
        this.fr = new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.mall.MallFragment.21

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17312a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{view, motionEvent}, this, f17312a, false, 8945);
                if (c2.f1422a) {
                    return ((Boolean) c2.b).booleanValue();
                }
                if (MallFragment.this.fb != null) {
                    MallFragment.this.fb.b();
                }
                return false;
            }
        };
        this.fs = 0;
        this.ft = new AnonymousClass26();
        this.fu = -1;
        this.fv = false;
        this.fw = false;
        this.fx = com.xunmeng.pinduoduo.mall.c.s.bi();
        this.fy = com.xunmeng.pinduoduo.mall.c.s.bJ();
        this.fz = null;
        this.fA = false;
        this.fB = !com.xunmeng.pinduoduo.mall.c.s.bz();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean dN(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00073VG", "0");
                    }
                } else {
                    Logger.logE("MallFragmentRootView_RedEnvelopeTimer", "Move", "0");
                }
            } else {
                Logger.logE("MallFragmentRootView_RedEnvelopeTimer", "Up", "0");
            }
        } else {
            Logger.logE("MallFragmentRootView_RedEnvelopeTimer", "Down", "0");
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dR() {
        if (com.xunmeng.pinduoduo.mall.c.s.bA()) {
            if (this.bg != null && this.bg.f17450a != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.am, 8);
                hideLoading();
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.am, 8);
        hideLoading();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dS() {
        cf();
        hk();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dW() {
        if (isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            if (this.ah == this.ag && this.u != null) {
                if (com.xunmeng.pinduoduo.mall.c.ag.c()) {
                    this.u.setOffscreenPageLimit(Math.max(com.xunmeng.pinduoduo.aop_defensor.l.u(ca()), 3));
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Mall, "MallFragment#onReceive_MALL_LOAD_WEB_FINISH_NOTIFICATION2", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.al

                        /* renamed from: a  reason: collision with root package name */
                        private final MallFragment f17348a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f17348a.dX();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f17348a = this;
                        }
                    }, 1000L);
                } else {
                    this.u.setOffscreenPageLimit(Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(ca()), 3));
                }
            }
            if (this.x != null) {
                this.x.p(this.ag);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dt() {
        if (isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity()) && this.am.getVisibility() == 0) {
            this.aU = false;
            this.as = false;
            if (this.y != null) {
                this.y.C(false);
            }
            hk();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dv() {
        if (com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            return;
        }
        gl();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dw(ValueAnimator valueAnimator) {
        float d = com.xunmeng.pinduoduo.aop_defensor.p.d((Float) valueAnimator.getAnimatedValue());
        int i = (int) (this.G * d);
        if (this.R != null) {
            this.R.r(i, false);
        }
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(ca()); i2++) {
            com.xunmeng.pinduoduo.mall.widget.i iVar = this.R;
            float f = 0.5f;
            if (d >= 0.5f) {
                f = 1.0f - d;
            }
            iVar.z(i2, f);
        }
        if (cv()) {
            gV();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dx(ValueAnimator valueAnimator) {
        float d = com.xunmeng.pinduoduo.aop_defensor.p.d((Float) valueAnimator.getAnimatedValue());
        int i = (int) (this.G * d);
        if (this.R != null) {
            this.R.r(i, true);
        }
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(ca()); i2++) {
            this.R.z(i2, Math.min(0.5f + d, 1.0f));
        }
        if (cv()) {
            gV();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class MallHashMap extends HashMap<String, String> {
        public static com.android.efix.a efixTag;

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public String put(String str, String str2) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, efixTag, false, 8992);
            if (c.f1422a) {
                return (String) c.b;
            }
            if (j$$ExternalSynthetic0.m0("refer_page_el_sn", str) && j$$ExternalSynthetic0.m0(str2, "null") && com.xunmeng.pinduoduo.mall.c.s.T()) {
                return null;
            }
            return (String) super.put((MallHashMap) str, str2);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public void putAll(Map map) {
            if (com.android.efix.d.c(new Object[]{map}, this, efixTag, false, 8974).f1422a) {
                return;
            }
            if (map != null && map.containsKey("page_sn") && !j$$ExternalSynthetic0.m0(com.xunmeng.pinduoduo.aop_defensor.l.h(map, "page_sn"), "10039")) {
                map.remove("page_sn");
                map.remove("page_id");
            }
            super.putAll(map);
        }

        /* synthetic */ MallHashMap(AnonymousClass1 anonymousClass1) {
            this();
        }

        private MallHashMap() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f17327a;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f17327a, false, 8978).f1422a) {
                return;
            }
            ToastUtil.showCustomToast(ImString.get(R.string.app_mall_coupon_take_net_poor));
        }

        /* synthetic */ c(AnonymousClass1 anonymousClass1) {
            this();
        }

        private c() {
        }
    }

    private void gH(MallCombinationInfo mallCombinationInfo) {
    }

    public void cY(a aVar) {
        this.fz = aVar;
    }

    public int bZ() {
        return this.ah;
    }

    public int cu() {
        return 0;
    }

    public String cx() {
        return this.bh;
    }

    public Map<String, String> dl() {
        return this.pageContext;
    }

    /* renamed from: do  reason: not valid java name */
    public View m25do() {
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.GoodsListContract.GoodsListView
    public boolean isShowShare() {
        return false;
    }
}
