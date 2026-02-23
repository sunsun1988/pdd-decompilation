package com.xunmeng.pinduoduo.favbase.holder;

import android.app.Activity;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.SimpleNearbyView;
import com.xunmeng.android_ui.swipe.SwipeItemLayout;
import com.xunmeng.android_ui.swipe.SwipeMenuLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.FavorMoreData;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.favbase.SwipeMenuLayoutViewModel;
import com.xunmeng.pinduoduo.favbase.apm.FavApmViewModel;
import com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment.entity.ChatGoodsModelV2;
import com.xunmeng.pinduoduo.favbase.entity.BaseTextItemBean;
import com.xunmeng.pinduoduo.favbase.entity.FavGoodsNew;
import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;
import com.xunmeng.pinduoduo.favbase.entity.TagNew;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.favbase.n.n;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.page_time.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends SimpleHolder<FavGoodsNew> implements IViewHolderLifecycle {
    private static final int O = com.xunmeng.pinduoduo.favbase.f.a.j;
    private static boolean R = false;

    /* renamed from: a  reason: collision with root package name */
    public static String f15123a;
    public static String b;
    private int P;
    private String Q;
    private FrameLayout S;
    private TextView T;
    private ImageView U;
    private com.xunmeng.pinduoduo.favbase.holder.couponinfo.a V;
    private TextView W;
    private TextView X;
    private TextView Y;
    private TagCloudLayout Z;
    private final int aA;
    private int aB;
    private final boolean aC;
    private boolean aD;
    private View aa;
    private com.xunmeng.pinduoduo.favbase.view.b ab;
    private RecyclerView ac;
    private TextView ad;
    private LinearLayout ae;
    private TextView af;
    private TextView ag;
    private TextView ah;
    private SimpleNearbyView ai;
    private TextView aj;
    private TextView ak;
    private TextView al;
    private TextView am;
    private int an;
    private TextView ao;
    private com.xunmeng.pinduoduo.favbase.holder.a.a ap;
    private View aq;
    private View ar;
    private ConstraintLayout as;
    private LinearLayout at;
    private View au;
    private SwipeMenuLayout av;
    private ConstraintLayout aw;
    private SwipeItemLayout ax;
    private SwipeItemLayout ay;
    private final int az;
    public FavApmViewModel c;
    public final String d;
    public TextView e;
    View.OnLayoutChangeListener f;
    public FavListModel.d g;
    public FavListModel.c h;
    public b i;
    public a j;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void c();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void c();
    }

    private void ba(boolean z, FavGoodsNew favGoodsNew, com.xunmeng.pinduoduo.favbase.model.f fVar) {
        this.aD = false;
        ((ConstraintLayout.LayoutParams) this.ae.getLayoutParams()).topToBottom = R.id.pdd_res_0x7f091a6f;
        if (com.xunmeng.pinduoduo.favbase.model.h.a(this.d)) {
            bc(z, favGoodsNew, fVar);
        } else {
            bg(z);
        }
    }

    private void bf(ConstraintLayout.LayoutParams layoutParams) {
        this.aD = true;
        layoutParams.leftToLeft = R.id.pdd_res_0x7f090780;
        layoutParams.topToBottom = R.id.pdd_res_0x7f091b03;
        layoutParams.leftMargin = ScreenUtil.dip2px(0.0f);
        layoutParams.topMargin = ScreenUtil.dip2px(4.0f);
        layoutParams.leftToRight = -1;
        layoutParams.baselineToBaseline = -1;
        layoutParams.height = ScreenUtil.dip2px(27.0f);
        ((ConstraintLayout.LayoutParams) this.ae.getLayoutParams()).topToBottom = R.id.pdd_res_0x7f0918dd;
    }

    public void m(FavGoodsNew favGoodsNew, com.xunmeng.pinduoduo.favbase.model.f fVar, FavListModel.a aVar, boolean z, int i, int i2) {
        boolean z2;
        this.P = i2;
        if (i2 != 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        n(favGoodsNew, fVar, aVar, z, i, null, true, z2);
    }

    private void aE(String str) {
        int i;
        this.aw = (ConstraintLayout) this.itemView.findViewById(R.id.pdd_res_0x7f090465);
        SwipeMenuLayout swipeMenuLayout = (SwipeMenuLayout) this.itemView.findViewById(R.id.pdd_res_0x7f0915ef);
        this.av = swipeMenuLayout;
        swipeMenuLayout.setSwipeEnable(true);
        this.S = (FrameLayout) findById(R.id.pdd_res_0x7f090769);
        this.T = (TextView) findById(R.id.pdd_res_0x7f091b2d);
        this.U = (ImageView) findById(R.id.pdd_res_0x7f090b27);
        this.V = new com.xunmeng.pinduoduo.favbase.holder.couponinfo.a(this.itemView);
        this.ap = new com.xunmeng.pinduoduo.favbase.holder.a.a(this.itemView, this.az);
        this.W = (TextView) findById(R.id.pdd_res_0x7f091820);
        TextView textView = (TextView) findById(R.id.pdd_res_0x7f091a6f);
        this.am = textView;
        this.an = ScreenUtil.px2dip(textView.getTextSize());
        this.ao = (TextView) findById(R.id.pdd_res_0x7f0918dd);
        this.Y = (TextView) findById(R.id.pdd_res_0x7f09187b);
        this.aq = findById(R.id.pdd_res_0x7f091d0c);
        this.au = findById(R.id.pdd_res_0x7f090606);
        this.aa = findById(R.id.pdd_res_0x7f091cae);
        this.al = (TextView) findById(R.id.pdd_res_0x7f091b03);
        TagCloudLayout tagCloudLayout = (TagCloudLayout) findById(R.id.pdd_res_0x7f091628);
        this.Z = tagCloudLayout;
        tagCloudLayout.setTagSpacing(O);
        SimpleNearbyView simpleNearbyView = (SimpleNearbyView) findById(R.id.pdd_res_0x7f091098);
        this.ai = simpleNearbyView;
        simpleNearbyView.setGravity(1);
        this.ae = (LinearLayout) findById(R.id.pdd_res_0x7f090f25);
        this.af = (TextView) findById(R.id.pdd_res_0x7f09169f);
        this.ag = (TextView) findById(R.id.pdd_res_0x7f0916a0);
        this.ah = (TextView) findById(R.id.pdd_res_0x7f0916a1);
        com.xunmeng.pinduoduo.favbase.view.b bVar = new com.xunmeng.pinduoduo.favbase.view.b((ViewGroup) this.itemView.findViewById(R.id.pdd_res_0x7f090780), this.az);
        this.ab = bVar;
        this.X = bVar.f15264a;
        this.e = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091a5e);
        RecyclerView recyclerView = (RecyclerView) findById(R.id.pdd_res_0x7f091487);
        this.ac = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 1, false));
        this.ac.setItemAnimator(null);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.ac.getLayoutParams();
        if (this.aC) {
            i = com.xunmeng.pinduoduo.favbase.f.a.l;
        } else {
            i = com.xunmeng.pinduoduo.favbase.f.a.j;
        }
        layoutParams.topMargin = i;
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R("fav_list", str)) {
            layoutParams.width = View.MeasureSpec.makeMeasureSpec(ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(166.0f), 1073741824);
        }
        this.ad = (TextView) findById(R.id.pdd_res_0x7f0916ba);
        this.aj = (TextView) findById(R.id.pdd_res_0x7f091561);
        this.ak = (TextView) findById(R.id.pdd_res_0x7f09186e);
        this.ar = findById(R.id.pdd_res_0x7f0916bb);
        this.as = (ConstraintLayout) findById(R.id.pdd_res_0x7f0904d5);
        this.at = (LinearLayout) findById(R.id.pdd_res_0x7f090fa1);
        this.ax = (SwipeItemLayout) findById(R.id.pdd_res_0x7f09038d);
        this.ay = (SwipeItemLayout) findById(R.id.pdd_res_0x7f090387);
    }

    private void aF() {
        Context context = this.itemView.getContext();
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            SwipeMenuLayoutViewModel swipeMenuLayoutViewModel = (SwipeMenuLayoutViewModel) ViewModelProviders.of(fragmentActivity).get(SwipeMenuLayoutViewModel.class);
            FavApmViewModel favApmViewModel = (FavApmViewModel) ViewModelProviders.of(fragmentActivity).get(FavApmViewModel.class);
            this.c = favApmViewModel;
            if (favApmViewModel.m()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073uh", "0");
                if (this.c.l()) {
                    com.xunmeng.pinduoduo.util.page_time.f.a(this.itemView, new f.a(this) { // from class: com.xunmeng.pinduoduo.favbase.holder.f

                        /* renamed from: a  reason: collision with root package name */
                        private final e f15131a;

                        @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                        public void b() {
                            this.f15131a.N();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f15131a = this;
                        }
                    });
                }
            } else {
                this.f = new View.OnLayoutChangeListener(this) { // from class: com.xunmeng.pinduoduo.favbase.holder.g

                    /* renamed from: a  reason: collision with root package name */
                    private final e f15132a;

                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        this.f15132a.M(view, i, i2, i3, i4, i5, i6, i7, i8);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15132a = this;
                    }
                };
                if (this.c.l()) {
                    com.xunmeng.pinduoduo.util.page_time.f.a(this.itemView, new f.a(this) { // from class: com.xunmeng.pinduoduo.favbase.holder.r

                        /* renamed from: a  reason: collision with root package name */
                        private final e f15143a;

                        @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                        public void b() {
                            this.f15143a.L();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f15143a = this;
                        }
                    });
                    this.itemView.addOnLayoutChangeListener(this.f);
                }
            }
            this.av.setProvider(swipeMenuLayoutViewModel);
        }
    }

    private void aG(FavGoodsNew favGoodsNew) {
        if (this.ak == null) {
            return;
        }
        String pricePrefix = favGoodsNew.getPricePrefix();
        if (TextUtils.isEmpty(pricePrefix)) {
            this.ak.setVisibility(8);
            return;
        }
        this.ak.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ak, pricePrefix);
    }

    private void aJ(boolean z, com.xunmeng.pinduoduo.favbase.model.f fVar) {
        this.am.setEnabled(z);
        if (com.xunmeng.pinduoduo.favbase.n.a.R()) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.am, com.xunmeng.pinduoduo.favbase.n.k.i(fVar.Y(), this.an, 15));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.am, fVar.Y());
        }
    }

    private void aK(boolean z, boolean z2) {
        int i;
        int i2;
        View view = this.aa;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        if (z) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.aa.getLayoutParams();
            if (z2) {
                i2 = R.id.pdd_res_0x7f090b27;
            } else {
                i2 = R.id.pdd_res_0x7f090780;
            }
            layoutParams.leftToLeft = i2;
            this.aa.setLayoutParams(layoutParams);
        }
    }

    private void aL(FavGoodsNew favGoodsNew, com.xunmeng.pinduoduo.favbase.model.f fVar, FavListModel.a aVar) {
        this.W.setVisibility(8);
        aO(favGoodsNew);
        aP(fVar);
        aM(favGoodsNew, fVar);
        this.av.setmRightMenuWidths(ScreenUtil.dip2px(140.0f));
    }

    private void aN() {
        com.xunmeng.pinduoduo.favbase.holder.a.a aVar = this.ap;
        if (aVar != null) {
            aVar.e();
        }
    }

    private void aP(com.xunmeng.pinduoduo.favbase.model.f fVar) {
        com.xunmeng.pinduoduo.favbase.entity.a aVar;
        this.ao.setVisibility(0);
        if (fVar.T()) {
            com.xunmeng.pinduoduo.favbase.entity.i iVar = fVar.M;
            if (iVar != null) {
                aVar = iVar.b;
            } else if (fVar.s && fVar.r != null) {
                aVar = fVar.r;
            } else {
                aVar = null;
            }
            fVar.s = false;
        } else {
            aVar = fVar.r;
        }
        SpannableString spannableString = new SpannableString(com.pushsdk.a.d);
        if (aVar != null) {
            spannableString = com.xunmeng.pinduoduo.favbase.n.k.f(aVar.c(), -2085340);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ao, spannableString);
    }

    private void aQ() {
        this.aj.setVisibility(8);
        this.Z.setVisibility(8);
        this.W.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.W, ImString.get(R.string.app_favorite_sold_out));
        this.ao.setVisibility(8);
        this.ac.setVisibility(8);
        this.ac.setOnClickListener(null);
        this.ad.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.ar, 8);
        this.ar.setOnClickListener(null);
        this.av.setmRightMenuWidths(ScreenUtil.dip2px(70.0f));
    }

    private void aR(boolean z) {
        if (!z) {
            this.U.setAlpha(0.5f);
            this.Z.setAlpha(0.5f);
            this.am.setAlpha(0.5f);
            this.al.setAlpha(0.5f);
            return;
        }
        this.U.setAlpha(1.0f);
        this.Z.setAlpha(1.0f);
        this.am.setAlpha(1.0f);
        this.al.setAlpha(1.0f);
    }

    private void aS(boolean z, boolean z2, FavGoodsNew favGoodsNew, final FavListModel.a aVar, final com.xunmeng.pinduoduo.favbase.model.f fVar, int i) {
        String stringForAop;
        ViewGroup.LayoutParams layoutParams = this.T.getLayoutParams();
        if (!z) {
            layoutParams.width = com.xunmeng.pinduoduo.favbase.f.a.w;
            layoutParams.height = com.xunmeng.pinduoduo.favbase.f.a.q;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.T, ImString.getString((int) R.string.app_favorite_invalid));
        } else {
            int i2 = com.xunmeng.pinduoduo.favbase.f.a.r;
            layoutParams.height = i2;
            layoutParams.width = i2;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.T, com.pushsdk.a.d);
        }
        this.T.setLayoutParams(layoutParams);
        if (z2) {
            this.T.setActivated(true);
            this.T.setEnabled(true);
        } else {
            boolean z3 = false;
            if (!z) {
                this.T.setEnabled(false);
                this.T.setActivated(false);
            } else {
                if (favGoodsNew.canMergePay() && aVar.h() && ((aVar.g() == -1 || aVar.g() == fVar.y) && com.xunmeng.pinduoduo.aop_defensor.l.u(fVar.O()) + FavListModel.av(this.d) <= i)) {
                    z3 = true;
                }
                this.T.setEnabled(z3);
                this.T.setActivated(!z3);
            }
        }
        if (z) {
            this.S.setOnClickListener(new View.OnClickListener(this, aVar, fVar) { // from class: com.xunmeng.pinduoduo.favbase.holder.aa

                /* renamed from: a  reason: collision with root package name */
                private final e f15086a;
                private final FavListModel.a b;
                private final com.xunmeng.pinduoduo.favbase.model.f c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f15086a.F(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15086a = this;
                    this.b = aVar;
                    this.c = fVar;
                }
            });
            FrameLayout frameLayout = this.S;
            if (z2) {
                stringForAop = ImString.getStringForAop(frameLayout.getContext(), R.string.app_favorite_select_btn_unselect_tips);
            } else {
                stringForAop = ImString.getStringForAop(frameLayout.getContext(), R.string.app_favorite_select_btn_select_tips);
            }
            frameLayout.setContentDescription(stringForAop);
            return;
        }
        this.S.setOnClickListener(null);
        this.S.setContentDescription(com.pushsdk.a.d);
    }

    private void aT(final PDDFragment pDDFragment, final com.xunmeng.pinduoduo.favbase.model.f fVar, final FavGoodsNew favGoodsNew) {
        View view;
        if (pDDFragment != null && (view = this.au) != null) {
            view.setOnClickListener(new View.OnClickListener(this, fVar, pDDFragment, favGoodsNew) { // from class: com.xunmeng.pinduoduo.favbase.holder.ab

                /* renamed from: a  reason: collision with root package name */
                private final e f15087a;
                private final com.xunmeng.pinduoduo.favbase.model.f b;
                private final PDDFragment c;
                private final FavGoodsNew d;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15087a.E(this.b, this.c, this.d, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15087a = this;
                    this.b = fVar;
                    this.c = pDDFragment;
                    this.d = favGoodsNew;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void aU(final com.xunmeng.pinduoduo.favbase.model.FavListModel.a r19, final com.xunmeng.pinduoduo.favbase.model.f r20, int r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.favbase.holder.e.aU(com.xunmeng.pinduoduo.favbase.model.FavListModel$a, com.xunmeng.pinduoduo.favbase.model.f, int, boolean):void");
    }

    private void aV(final FavListModel.a aVar, final com.xunmeng.pinduoduo.favbase.model.f fVar, int i, boolean z, int i2) {
        boolean z2;
        boolean z3;
        if (FavListModel.av(this.d) >= i) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i2 == com.xunmeng.pinduoduo.aop_defensor.l.u(fVar.R())) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            this.ad.setEnabled(false);
            this.ar.setOnClickListener(new View.OnClickListener(this, aVar, fVar) { // from class: com.xunmeng.pinduoduo.favbase.holder.i

                /* renamed from: a  reason: collision with root package name */
                private final e f15134a;
                private final FavListModel.a b;
                private final com.xunmeng.pinduoduo.favbase.model.f c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f15134a.C(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15134a = this;
                    this.b = aVar;
                    this.c = fVar;
                }
            });
        } else if ((z && (!aVar.h() || z2)) || i2 >= aVar.t(fVar.y)) {
            this.ad.setEnabled(false);
            this.ar.setOnClickListener(new View.OnClickListener(this, aVar, fVar) { // from class: com.xunmeng.pinduoduo.favbase.holder.j

                /* renamed from: a  reason: collision with root package name */
                private final e f15135a;
                private final FavListModel.a b;
                private final com.xunmeng.pinduoduo.favbase.model.f c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f15135a.B(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15135a = this;
                    this.b = aVar;
                    this.c = fVar;
                }
            });
        } else {
            this.ad.setEnabled(true);
            this.ar.setOnClickListener(new View.OnClickListener(this, aVar, fVar) { // from class: com.xunmeng.pinduoduo.favbase.holder.k

                /* renamed from: a  reason: collision with root package name */
                private final e f15136a;
                private final FavListModel.a b;
                private final com.xunmeng.pinduoduo.favbase.model.f c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f15136a.A(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15136a = this;
                    this.b = aVar;
                    this.c = fVar;
                }
            });
        }
    }

    private void aW(boolean z, final com.xunmeng.pinduoduo.favbase.model.f fVar, final FavListModel.a aVar) {
        ConstraintLayout constraintLayout;
        BaseTextItemBean baseTextItemBean;
        if (z && (constraintLayout = this.as) != null) {
            if (constraintLayout.getVisibility() == 8) {
                EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(2575313).append("goods_id", fVar.b).impr().track();
            }
            this.as.setVisibility(0);
            this.at.removeAllViews();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(fVar.H.getDisplayItems()) > 0 && (baseTextItemBean = (BaseTextItemBean) com.xunmeng.pinduoduo.aop_defensor.l.y(fVar.H.getDisplayItems(), 0)) != null) {
                this.at.setVisibility(0);
                TextView textView = (TextView) com.xunmeng.pinduoduo.favbase.n.k.e(baseTextItemBean, null, this.itemView.getContext(), this.at, 13, 13, this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060141), false, false, true, ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(166.0f));
                textView.setGravity(19);
                textView.setLineSpacing(ScreenUtil.dip2px(3.0f), 1.0f);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setMaxLines(2);
                this.at.addView(textView);
            }
            this.as.setOnClickListener(new View.OnClickListener(this, fVar, aVar) { // from class: com.xunmeng.pinduoduo.favbase.holder.l

                /* renamed from: a  reason: collision with root package name */
                private final e f15137a;
                private final com.xunmeng.pinduoduo.favbase.model.f b;
                private final FavListModel.a c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f15137a.z(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15137a = this;
                    this.b = fVar;
                    this.c = aVar;
                }
            });
            return;
        }
        ConstraintLayout constraintLayout2 = this.as;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
    }

    private void aX(final FavGoodsNew favGoodsNew, final Runnable runnable) {
        if (this.e == null) {
            return;
        }
        String positiveReview = favGoodsNew.getPositiveReview();
        if (!TextUtils.isEmpty(positiveReview)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, "\"" + positiveReview + "\"");
            this.e.setVisibility(0);
            this.e.setOnClickListener(new View.OnClickListener(this, favGoodsNew, runnable) { // from class: com.xunmeng.pinduoduo.favbase.holder.m

                /* renamed from: a  reason: collision with root package name */
                private final e f15138a;
                private final FavGoodsNew b;
                private final Runnable c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f15138a.y(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15138a = this;
                    this.b = favGoodsNew;
                    this.c = runnable;
                }
            });
            this.e.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.favbase.holder.e.4
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    int ellipsisCount;
                    int t;
                    if (e.this.e == null) {
                        return;
                    }
                    if (Build.VERSION.SDK_INT >= 16) {
                        e.this.e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    } else {
                        e.this.e.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                    }
                    Layout layout = e.this.e.getLayout();
                    if (layout == null || (ellipsisCount = layout.getEllipsisCount(0)) == 0 || (com.xunmeng.pinduoduo.aop_defensor.l.t(e.this.e.getText()) - ellipsisCount) - 1 <= 0) {
                        return;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(e.this.e, com.xunmeng.pinduoduo.aop_defensor.i.b(e.this.e.getText().toString(), 0, t) + "...\"");
                }
            });
            return;
        }
        this.e.setVisibility(8);
    }

    private int bb(com.xunmeng.pinduoduo.favbase.model.f fVar) {
        int i = 0;
        if (fVar.v != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.v);
            while (V.hasNext()) {
                IconTag iconTag = (IconTag) V.next();
                i = (int) (i + ((iconTag.getWidth() * 15.0f) / iconTag.getHeight()) + 4.0f);
                if (this.az <= ScreenUtil.dip2px(i)) {
                    break;
                }
            }
        }
        if (this.aC) {
            return 1;
        }
        this.X.setMaxLines(2);
        return Math.min((int) Math.ceil((this.X.getPaint().measureText(fVar.c) + i) / this.az), 2);
    }

    private void bc(boolean z, FavGoodsNew favGoodsNew, com.xunmeng.pinduoduo.favbase.model.f fVar) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.al.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.am.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.aq.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) this.Z.getLayoutParams();
        layoutParams2.topToBottom = R.id.pdd_res_0x7f091628;
        layoutParams2.topMargin = com.xunmeng.pinduoduo.favbase.f.a.k;
        layoutParams2.verticalBias = 1.0f;
        layoutParams.leftToRight = R.id.pdd_res_0x7f09186e;
        layoutParams.leftToLeft = -1;
        layoutParams.leftMargin = com.xunmeng.pinduoduo.favbase.f.a.f;
        layoutParams3.topToTop = R.id.pdd_res_0x7f091a6f;
        layoutParams3.bottomToBottom = R.id.pdd_res_0x7f091a6f;
        this.aq.setPadding(0, 0, ScreenUtil.dip2px(12.0f), 0);
        layoutParams4.bottomToTop = R.id.pdd_res_0x7f091a6f;
        this.al.setLayoutParams(layoutParams);
        this.am.setLayoutParams(layoutParams2);
        this.aq.setLayoutParams(layoutParams3);
        this.Z.setLayoutParams(layoutParams4);
        this.am.setTextSize(1, this.an);
        if (z) {
            this.ao.setVisibility(0);
            ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) this.ao.getLayoutParams();
            layoutParams5.leftToLeft = -1;
            layoutParams5.topToBottom = -1;
            layoutParams5.leftMargin = ScreenUtil.dip2px(4.0f);
            layoutParams5.topMargin = ScreenUtil.dip2px(0.0f);
            layoutParams5.leftToRight = R.id.pdd_res_0x7f091a6f;
            layoutParams5.baselineToBaseline = R.id.pdd_res_0x7f091a6f;
            layoutParams5.height = ScreenUtil.dip2px(21.0f);
            int be = be(true);
            if (!TextUtils.isEmpty(this.ao.getText()) && be <= 0) {
                if (bd(true, favGoodsNew, fVar)) {
                    return;
                }
                bf(layoutParams5);
                return;
            }
            layoutParams5.leftToLeft = -1;
            layoutParams5.topToBottom = -1;
            layoutParams5.leftMargin = ScreenUtil.dip2px(4.0f);
            layoutParams5.topMargin = ScreenUtil.dip2px(0.0f);
            layoutParams5.leftToRight = R.id.pdd_res_0x7f091a6f;
            layoutParams5.baselineToBaseline = R.id.pdd_res_0x7f091a6f;
            layoutParams5.height = ScreenUtil.dip2px(21.0f);
            return;
        }
        this.ao.setVisibility(8);
    }

    private boolean bd(boolean z, FavGoodsNew favGoodsNew, com.xunmeng.pinduoduo.favbase.model.f fVar) {
        int i = this.an;
        while (i > 15) {
            i--;
            this.am.setTextSize(1, i);
            if (com.xunmeng.pinduoduo.favbase.n.a.R()) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.am, com.xunmeng.pinduoduo.favbase.n.k.i(fVar.Y(), i, 15));
            }
            if (be(z) > 0) {
                return true;
            }
        }
        this.am.setTextSize(1, this.an);
        if (com.xunmeng.pinduoduo.favbase.n.a.R()) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.am, com.xunmeng.pinduoduo.favbase.n.k.i(fVar.Y(), this.an, 15));
            return false;
        }
        return false;
    }

    private int be(boolean z) {
        float h;
        float f;
        float measureText;
        int i = this.aA;
        CharSequence text = this.aj.getText();
        if (this.aj.getVisibility() == 0 && !TextUtils.isEmpty(text)) {
            i = (int) (i - this.aj.getPaint().measureText(text.toString()));
        }
        TextView textView = this.ak;
        if (textView != null) {
            CharSequence text2 = textView.getText();
            if (this.ak.getVisibility() == 0 && !TextUtils.isEmpty(text2)) {
                i = (int) (i - this.ak.getPaint().measureText(text2.toString()));
            }
        }
        CharSequence text3 = this.al.getText();
        if (this.al.getVisibility() == 0 && !TextUtils.isEmpty(text3)) {
            i = (int) (i - this.al.getPaint().measureText(text3.toString()));
        }
        CharSequence text4 = this.am.getText();
        if (this.am.getVisibility() == 0 && !TextUtils.isEmpty(text4)) {
            if (com.xunmeng.pinduoduo.favbase.n.a.R()) {
                f = i;
                measureText = com.xunmeng.pinduoduo.favbase.n.k.j(this.am, text4.toString(), 15);
            } else {
                f = i;
                measureText = this.am.getPaint().measureText(text4.toString());
            }
            i = (int) (f - measureText);
        }
        if (z) {
            CharSequence text5 = this.ao.getText();
            if (this.ao.getVisibility() == 0 && !TextUtils.isEmpty(text5)) {
                this.ao.setTextSize(15.0f);
                float measureText2 = this.ao.getPaint().measureText(text5.toString().replaceAll("\\d", "9"));
                this.ao.setTextSize(13.0f);
                i = (int) (i - measureText2);
            }
        }
        if (z) {
            h = com.xunmeng.android_ui.util.c.h(this.aj, this.ak, this.al, this.am, this.ao);
        } else {
            h = com.xunmeng.android_ui.util.c.h(this.aj, this.ak, this.al, this.am);
        }
        return (int) (i - h);
    }

    private void bg(final boolean z) {
        android.support.v4.widget.q.f(this.ao, 2, 13, 1, 1);
        ThreadPool.getInstance().postTaskWithView(this.ao, ThreadBiz.HX, "GoodsHolderV3#handleTvGroupInfoForNonGoodsFavScene", new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.favbase.holder.o

            /* renamed from: a  reason: collision with root package name */
            private final e f15140a;
            private final boolean b;

            @Override // java.lang.Runnable
            public void run() {
                this.f15140a.w(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15140a = this;
                this.b = z;
            }
        });
    }

    private void bh(FavGoodsNew favGoodsNew, int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        int i2;
        int dip2px;
        int i3;
        boolean z6 = true;
        if (aI(favGoodsNew, i, this.ac.getAdapter()) && !z && z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z4 && !bj() && !bi()) {
            z5 = false;
        } else {
            z5 = true;
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (!z5 && !z3 && !this.aD) {
            int i4 = com.xunmeng.pinduoduo.favbase.f.a.W;
            if (aZ(favGoodsNew)) {
                i3 = com.xunmeng.android_ui.a.a.x;
            } else {
                i3 = 0;
            }
            i2 = i4 + i3;
        } else {
            i2 = -2;
        }
        layoutParams.height = i2;
        this.itemView.setLayoutParams(layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.am.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.Z.getLayoutParams();
        boolean z7 = this.aD;
        int i5 = R.id.pdd_res_0x7f0916ba;
        if (z7) {
            layoutParams2.bottomToTop = R.id.pdd_res_0x7f0918dd;
            layoutParams2.bottomToBottom = -1;
            layoutParams2.topToBottom = R.id.pdd_res_0x7f091628;
            if (this.ad.getVisibility() != 0) {
                z6 = false;
            }
            if (!z6) {
                i5 = R.id.pdd_res_0x7f091487;
            }
            layoutParams3.topToBottom = i5;
            if (z6) {
                dip2px = com.xunmeng.pinduoduo.favbase.f.a.l;
            } else {
                dip2px = ScreenUtil.dip2px(7.0f) * 3;
            }
            layoutParams3.topMargin = dip2px;
            layoutParams3.bottomMargin = com.xunmeng.pinduoduo.favbase.f.a.b;
        } else if (z5) {
            layoutParams2.bottomToTop = R.id.pdd_res_0x7f090f25;
            layoutParams2.bottomToBottom = -1;
            layoutParams2.topToBottom = R.id.pdd_res_0x7f091628;
            layoutParams3.topToBottom = R.id.pdd_res_0x7f0916ba;
            layoutParams3.topMargin = com.xunmeng.pinduoduo.favbase.f.a.l;
            layoutParams3.bottomMargin = com.xunmeng.pinduoduo.favbase.f.a.b;
        } else {
            layoutParams2.bottomToBottom = R.id.pdd_res_0x7f090b27;
            layoutParams2.bottomToTop = -1;
            layoutParams2.topToBottom = -1;
            layoutParams3.topToBottom = -1;
            layoutParams3.topMargin = com.xunmeng.pinduoduo.favbase.f.a.b;
            layoutParams3.bottomMargin = com.xunmeng.pinduoduo.favbase.f.a.l;
        }
        this.Z.setLayoutParams(layoutParams3);
        this.am.setLayoutParams(layoutParams2);
    }

    private boolean bi() {
        com.xunmeng.pinduoduo.favbase.holder.a.a aVar = this.ap;
        if (aVar != null) {
            return aVar.d();
        }
        return false;
    }

    private boolean bj() {
        TextView textView = this.e;
        if (textView != null && textView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    private void bk(boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aq, 8);
            View view = this.au;
            if (view != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
            }
            this.av.setSwipeEnable(false);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.aq, 0);
        View view2 = this.au;
        if (view2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
        }
        this.av.setSwipeEnable(true);
    }

    private void bl(FavGoodsNew favGoodsNew, com.xunmeng.pinduoduo.favbase.model.f fVar, boolean z) {
        String str;
        List<IconTag> arrayList;
        this.X.setEnabled(z);
        if (!this.aC) {
            this.X.setMaxLines(2);
            str = fVar.c;
        } else {
            this.X.setMaxLines(1);
            String str2 = fVar.c;
            if (!TextUtils.isEmpty(fVar.d)) {
                str = fVar.d;
            } else {
                str = str2;
            }
        }
        com.xunmeng.pinduoduo.favbase.view.b bVar = this.ab;
        if (favGoodsNew.isGoodsOnSale()) {
            arrayList = favGoodsNew.getGoodsIcons();
        } else {
            arrayList = new ArrayList<>();
        }
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        bVar.d(arrayList, str);
    }

    private void bm(final FavListModel.a aVar, final FavGoodsNew favGoodsNew, final com.xunmeng.pinduoduo.favbase.model.f fVar, final boolean z) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.aq, 0);
        if (!z) {
            this.av.removeViewInLayout(this.ax);
        } else if (this.av.indexOfChild(this.ax) == -1) {
            this.av.addView(this.ax, 1);
        }
        this.ax.setOnClickListener(new View.OnClickListener(this, z, fVar, favGoodsNew) { // from class: com.xunmeng.pinduoduo.favbase.holder.p

            /* renamed from: a  reason: collision with root package name */
            private final e f15141a;
            private final boolean b;
            private final com.xunmeng.pinduoduo.favbase.model.f c;
            private final FavGoodsNew d;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15141a.v(this.b, this.c, this.d, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15141a = this;
                this.b = z;
                this.c = fVar;
                this.d = favGoodsNew;
            }
        });
        this.ay.setOnClickListener(new View.OnClickListener(this, aVar, fVar, z, favGoodsNew) { // from class: com.xunmeng.pinduoduo.favbase.holder.q

            /* renamed from: a  reason: collision with root package name */
            private final e f15142a;
            private final FavListModel.a b;
            private final com.xunmeng.pinduoduo.favbase.model.f c;
            private final boolean d;
            private final FavGoodsNew e;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15142a.u(this.b, this.c, this.d, this.e, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15142a = this;
                this.b = aVar;
                this.c = fVar;
                this.d = z;
                this.e = favGoodsNew;
            }
        });
        this.aq.setOnClickListener(new View.OnClickListener(this, favGoodsNew, aVar, fVar, z) { // from class: com.xunmeng.pinduoduo.favbase.holder.s

            /* renamed from: a  reason: collision with root package name */
            private final e f15144a;
            private final FavGoodsNew b;
            private final FavListModel.a c;
            private final com.xunmeng.pinduoduo.favbase.model.f d;
            private final boolean e;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15144a.s(this.b, this.c, this.d, this.e, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15144a = this;
                this.b = favGoodsNew;
                this.c = aVar;
                this.d = fVar;
                this.e = z;
            }
        });
        if (z) {
            this.Y.setVisibility(8);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.Y.getLayoutParams();
            layoutParams.width = 0;
            this.Y.setLayoutParams(layoutParams);
            this.Y.setOnClickListener(null);
            return;
        }
        this.Y.setVisibility(0);
        this.Y.setOnClickListener(new View.OnClickListener(favGoodsNew) { // from class: com.xunmeng.pinduoduo.favbase.holder.t

            /* renamed from: a  reason: collision with root package name */
            private final FavGoodsNew f15145a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                e.r(this.f15145a, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15145a = favGoodsNew;
            }
        });
    }

    public static RecyclerView.ViewHolder l(LayoutInflater layoutInflater, ViewGroup viewGroup, String str) {
        return new e(layoutInflater.inflate(R.layout.pdd_res_0x7f0c024d, viewGroup, false), str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(com.xunmeng.pinduoduo.favbase.model.f fVar, PDDFragment pDDFragment, FavGoodsNew favGoodsNew, View view) {
        ArrayList arrayList = new ArrayList();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(fVar.O()) > 1) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.O());
            while (V.hasNext()) {
                ChatGoodsModelV2 chatGoodsModelV2 = (ChatGoodsModelV2) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(fVar.aa()), ChatGoodsModelV2.class);
                chatGoodsModelV2.selected_sku_list = Collections.singletonList(((SkuInfo) V.next()).skuFavToChat());
                arrayList.add(chatGoodsModelV2);
            }
            new com.xunmeng.pinduoduo.favbase.chat.combinePay2.d(this.itemView.getContext(), arrayList, new com.xunmeng.pinduoduo.favbase.chat.combinePay2.b() { // from class: com.xunmeng.pinduoduo.favbase.holder.e.1
                @Override // com.xunmeng.pinduoduo.favbase.chat.combinePay2.b
                public void b(List<String> list) {
                    FavListModel.ab(e.this.d, list);
                }
            }).d().c(fVar.ah());
        } else {
            new com.xunmeng.pinduoduo.favbase.chat.combinePay2.c(this.itemView.getContext(), pDDFragment, fVar.aa(), new com.xunmeng.pinduoduo.favbase.chat.combinePay2.b() { // from class: com.xunmeng.pinduoduo.favbase.holder.e.2
                @Override // com.xunmeng.pinduoduo.favbase.chat.combinePay2.b
                public void b(List<String> list) {
                    FavListModel.ab(e.this.d, list);
                }
            }).e().d(fVar.ah());
        }
        NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(692393).append("goods_id", favGoodsNew.getGoodsId()).append("mall_id", fVar.ah()).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(boolean z) {
        int i;
        int i2;
        EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(this.itemView.getContext());
        if (z) {
            i = 4123895;
        } else {
            i = 4123896;
        }
        with.pageElSn(i).impr().track();
        EventTrackSafetyUtils.Builder with2 = NewEventTrackerUtils.with(this.itemView.getContext());
        if (z) {
            i2 = 4123894;
        } else {
            i2 = 4123887;
        }
        with2.pageElSn(i2).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void L() {
        FavApmViewModel favApmViewModel = this.c;
        if (favApmViewModel != null) {
            favApmViewModel.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void M(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.c.k();
        if (this.f != null) {
            this.itemView.removeOnLayoutChangeListener(this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N() {
        FavApmViewModel favApmViewModel = this.c;
        if (favApmViewModel != null) {
            favApmViewModel.k();
        }
    }

    public void n(FavGoodsNew favGoodsNew, final com.xunmeng.pinduoduo.favbase.model.f fVar, final FavListModel.a aVar, boolean z, int i, PDDFragment pDDFragment, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        final boolean isGoodsOnSale = favGoodsNew.isGoodsOnSale();
        boolean T = fVar.T();
        if (T && fVar.H != null && !fVar.H.isNull() && com.xunmeng.pinduoduo.aop_defensor.l.R(fVar.b, fVar.H.getGoodsId())) {
            z4 = true;
        } else {
            z4 = false;
        }
        int t = aVar.t(fVar.y);
        if (isGoodsOnSale && (T || (aVar.h() && (aVar.g() == -1 || favGoodsNew.getMergePayType() == aVar.g())))) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean d = aVar.d();
        this.aB = i;
        this.S.setVisibility(z2 ? 0 : 8);
        this.av.setSwipeEnable(z3);
        this.av.setSwipeChangeListener(new com.xunmeng.android_ui.swipe.a(this, isGoodsOnSale) { // from class: com.xunmeng.pinduoduo.favbase.holder.v
            private final e b;
            private final boolean c;

            @Override // com.xunmeng.android_ui.swipe.a
            public void a() {
                this.b.K(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = isGoodsOnSale;
            }
        });
        aT(pDDFragment, fVar, favGoodsNew);
        aK(z, z4);
        aS(isGoodsOnSale, T, favGoodsNew, aVar, fVar, t);
        aG(favGoodsNew);
        aU(aVar, fVar, t, T);
        aW(z4, fVar, aVar);
        bl(favGoodsNew, fVar, z5);
        aJ(z5, fVar);
        aR(isGoodsOnSale);
        bn(favGoodsNew, fVar);
        aN();
        if (isGoodsOnSale) {
            aL(favGoodsNew, fVar, aVar);
        } else {
            aQ();
        }
        bm(aVar, favGoodsNew, fVar, isGoodsOnSale);
        final Runnable runnable = new Runnable(this, fVar, aVar) { // from class: com.xunmeng.pinduoduo.favbase.holder.w

            /* renamed from: a  reason: collision with root package name */
            private final e f15146a;
            private final com.xunmeng.pinduoduo.favbase.model.f b;
            private final FavListModel.a c;

            @Override // java.lang.Runnable
            public void run() {
                this.f15146a.J(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15146a = this;
                this.b = fVar;
                this.c = aVar;
            }
        };
        this.aw.setOnClickListener(new View.OnClickListener(runnable) { // from class: com.xunmeng.pinduoduo.favbase.holder.x

            /* renamed from: a  reason: collision with root package name */
            private final Runnable f15147a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15147a.run();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15147a = runnable;
            }
        });
        aX(favGoodsNew, runnable);
        if (d) {
            aH(favGoodsNew.isGoodsOnSale(), z4, fVar, aVar);
        }
        aY(favGoodsNew);
        bk(aVar.f());
        ba(isGoodsOnSale, favGoodsNew, fVar);
        bh(favGoodsNew, bb(fVar), d, isGoodsOnSale, z4);
        com.xunmeng.pinduoduo.favbase.holder.couponinfo.a aVar2 = this.V;
        if (aVar2 != null) {
            aVar2.a(favGoodsNew);
        }
    }

    public void o(boolean z) {
        this.av.setSwipeEnable(z);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        com.xunmeng.pinduoduo.favbase.holder.a.a aVar = this.ap;
        if (aVar != null) {
            aVar.e();
        }
    }

    public void q(GlideUtils.Builder<Object> builder, String str) {
        if (builder == null) {
            return;
        }
        com.xunmeng.android_ui.transforms.d dVar = new com.xunmeng.android_ui.transforms.d(this.itemView.getContext(), com.xunmeng.pinduoduo.favbase.f.a.f, -328966);
        if (TextUtils.isEmpty(this.Q)) {
            this.Q = dVar.getId();
        }
        builder.hd(true).isWebp(true).crossFade(true).load(str).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.favbase.holder.e.7
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                if (e.this.c != null && com.xunmeng.pinduoduo.aop_defensor.l.R("fav_list", e.this.d) && e.this.c.j() && com.xunmeng.pinduoduo.app_apm_page.apm.a.d(com.xunmeng.pinduoduo.aop_defensor.l.q(e.this.itemView.getContext()))) {
                    e.this.c.i();
                    return false;
                }
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                return false;
            }
        }).transform(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(final FavGoodsNew favGoodsNew, final FavListModel.a aVar, final com.xunmeng.pinduoduo.favbase.model.f fVar, boolean z, View view) {
        String str;
        boolean z2;
        int i;
        int i2;
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        final Context context = view.getContext();
        EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(context).pageElSn(97659).append("goods_id", favGoodsNew.getGoodsId()).append("idx", this.aB);
        if (!favGoodsNew.isGoodsOnSale()) {
            str = "1";
        } else {
            str = "0";
        }
        append.append("sold_out", str).click().track();
        if (this.P != 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        List<FavorMoreData> p = com.xunmeng.pinduoduo.favbase.n.n.p(!favGoodsNew.isGoodsOnSale(), true, z2);
        final boolean isBrandStore = favGoodsNew.getMallInfo().getMallRouterInfo().isBrandStore();
        if (isBrandStore) {
            ((FavorMoreData) com.xunmeng.pinduoduo.aop_defensor.l.y(p, 0)).setName(favGoodsNew.getMallInfo().getMallRouterInfo().pddRouterName);
        }
        if (favGoodsNew.isGoodsOnSale()) {
            i = 4;
        } else {
            i = 3;
        }
        if (i == 4) {
            i2 = com.xunmeng.pinduoduo.favbase.f.a.g;
        } else {
            i2 = com.xunmeng.pinduoduo.favbase.f.a.f;
        }
        com.xunmeng.pinduoduo.favbase.n.n.l(view, i2, com.xunmeng.pinduoduo.favbase.f.a.q, i, p, new n.b(this, aVar, fVar, favGoodsNew, context, isBrandStore) { // from class: com.xunmeng.pinduoduo.favbase.holder.u
            private final e b;
            private final FavListModel.a c;
            private final com.xunmeng.pinduoduo.favbase.model.f d;
            private final FavGoodsNew e;
            private final Context f;
            private final boolean g;

            @Override // com.xunmeng.pinduoduo.favbase.n.n.b
            public void a(PopupWindow popupWindow, int i3) {
                this.b.t(this.c, this.d, this.e, this.f, this.g, popupWindow, i3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = aVar;
                this.d = fVar;
                this.e = favGoodsNew;
                this.f = context;
                this.g = isBrandStore;
            }
        });
        if (z) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(p);
            while (V.hasNext()) {
                if (((FavorMoreData) V.next()).getFavor() == 3) {
                    EventTrackSafetyUtils.with(context).pageElSn(398312).impr().append("goods_id", favGoodsNew.getGoodsId()).append("idx", this.aB).track();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(FavListModel.a aVar, com.xunmeng.pinduoduo.favbase.model.f fVar, FavGoodsNew favGoodsNew, Context context, boolean z, PopupWindow popupWindow, int i) {
        String recSimilarUrl;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    HashMap hashMap = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "398312");
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", favGoodsNew.getGoodsId());
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", this.aB + com.pushsdk.a.d);
                    EventTrackSafetyUtils.trackEvent(context, new EventWrapper(EventStat.Op.CLICK), hashMap);
                    JSONArray jSONArray = new JSONArray();
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.O());
                    while (V.hasNext()) {
                        SkuInfo skuInfo = (SkuInfo) V.next();
                        if (skuInfo != null) {
                            jSONArray.put(skuInfo.getSkuId());
                        }
                    }
                    RouterService routerService = RouterService.getInstance();
                    if (TextUtils.isEmpty(favGoodsNew.getRecSimilarUrl())) {
                        recSimilarUrl = com.xunmeng.pinduoduo.favbase.k.b.x(favGoodsNew.getGoodsId(), jSONArray);
                    } else {
                        recSimilarUrl = favGoodsNew.getRecSimilarUrl();
                    }
                    routerService.go(context, recSimilarUrl, null);
                    return;
                }
                return;
            }
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "page_el_sn", "97676");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "idx", this.aB + com.pushsdk.a.d);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "mall_type", String.valueOf(z ? 1 : 0));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "buy_prompt", favGoodsNew.getBuyPrompt());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "goods_id", favGoodsNew.getGoodsId());
            EventTrackSafetyUtils.trackEvent(context, EventStat.Event.GENERAL_CLICK, hashMap2);
            if (z) {
                com.xunmeng.pinduoduo.router.e.a(context, com.xunmeng.pinduoduo.router.e.C(favGoodsNew.getMallInfo().getMallRouterInfo().pddRouter), hashMap2);
                return;
            } else {
                com.xunmeng.pinduoduo.favbase.n.u.a(context, favGoodsNew.getMallInfo().getMallId(), hashMap2);
                return;
            }
        }
        aVar.p(fVar, "97677");
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "page_el_sn", "97677");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "idx", this.aB + com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "buy_prompt", favGoodsNew.getBuyPrompt());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "goods_id", favGoodsNew.getGoodsId());
        EventTrackSafetyUtils.trackEvent(context, EventStat.Event.GENERAL_CLICK, hashMap3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(boolean z) {
        if (this.ao.getTextSize() < ScreenUtil.dip2px(6.0f)) {
            this.ao.setVisibility(8);
        } else if (z) {
            this.ao.setVisibility(0);
        } else {
            this.ao.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(float f, float f2, String str, List list) {
        int measuredWidth = (int) ((((this.ae.getMeasuredWidth() - this.ai.getMeasuredWidth()) - f) - f2) - ScreenUtil.dip2px(4.0f));
        this.ag.setMaxWidth(measuredWidth);
        String charSequence = TextUtils.ellipsize(str, this.ag.getPaint(), measuredWidth, TextUtils.TruncateAt.END).toString();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.af, (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ah, (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ag, charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(FavGoodsNew favGoodsNew, Runnable runnable, View view) {
        NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(7561350).append("goods_id", favGoodsNew.getGoodsId()).click().track();
        runnable.run();
    }

    private e(View view, String str) {
        super(view);
        this.P = 0;
        this.d = str;
        this.aC = com.xunmeng.pinduoduo.aop_defensor.l.R("fav_list", str);
        this.az = ScreenUtil.getDisplayWidth(view.getContext()) - com.xunmeng.pinduoduo.favbase.f.a.Y;
        this.aA = ScreenUtil.getDisplayWidth(view.getContext()) - ScreenUtil.dip2px(202.0f);
        aE(str);
        aF();
    }

    private void aH(boolean z, boolean z2, final com.xunmeng.pinduoduo.favbase.model.f fVar, final FavListModel.a aVar) {
        if (aVar.f()) {
            ((ConstraintLayout.LayoutParams) this.ao.getLayoutParams()).rightToLeft = R.id.pdd_res_0x7f090606;
        }
        if (!z) {
            ViewGroup.LayoutParams layoutParams = this.T.getLayoutParams();
            int i = com.xunmeng.pinduoduo.favbase.f.a.r;
            layoutParams.height = i;
            layoutParams.width = i;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.T, com.pushsdk.a.d);
            this.T.setLayoutParams(layoutParams);
        }
        if (fVar.g) {
            this.T.setEnabled(true);
            this.T.setActivated(true);
        } else {
            this.T.setEnabled(true);
            this.T.setActivated(false);
        }
        this.X.setEnabled(z);
        this.am.setEnabled(z);
        if (!z) {
            this.U.setAlpha(0.5f);
            this.Z.setAlpha(0.5f);
            this.am.setAlpha(0.5f);
            this.al.setAlpha(0.5f);
        } else {
            this.U.setAlpha(1.0f);
            this.Z.setAlpha(1.0f);
            this.am.setAlpha(1.0f);
            this.al.setAlpha(1.0f);
        }
        this.S.setOnClickListener(new View.OnClickListener(aVar, fVar) { // from class: com.xunmeng.pinduoduo.favbase.holder.y

            /* renamed from: a  reason: collision with root package name */
            private final FavListModel.a f15148a;
            private final com.xunmeng.pinduoduo.favbase.model.f b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15148a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15148a = aVar;
                this.b = fVar;
            }
        });
        this.itemView.setOnClickListener(new View.OnClickListener(aVar, fVar) { // from class: com.xunmeng.pinduoduo.favbase.holder.z

            /* renamed from: a  reason: collision with root package name */
            private final FavListModel.a f15149a;
            private final com.xunmeng.pinduoduo.favbase.model.f b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15149a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15149a = aVar;
                this.b = fVar;
            }
        });
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.aq, 8);
        this.ac.setVisibility(8);
        this.ad.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.ar, 8);
        if (z2) {
            ConstraintLayout constraintLayout = this.as;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.aa.getLayoutParams();
            layoutParams2.leftToLeft = R.id.pdd_res_0x7f090780;
            this.aa.setLayoutParams(layoutParams2);
        }
    }

    private boolean aI(FavGoodsNew favGoodsNew, int i, RecyclerView.Adapter adapter) {
        int i2;
        int i3;
        int itemCount;
        List<TagNew> redLabels = favGoodsNew.getRedLabels();
        if (redLabels != null && com.xunmeng.pinduoduo.aop_defensor.l.u(redLabels) > 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (this.ad.getVisibility() == 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        if (adapter == null) {
            itemCount = 1;
        } else {
            itemCount = adapter.getItemCount();
        }
        if (i2 + i3 + itemCount + i >= 4) {
            return true;
        }
        return false;
    }

    private void aM(FavGoodsNew favGoodsNew, com.xunmeng.pinduoduo.favbase.model.f fVar) {
        com.xunmeng.pinduoduo.favbase.holder.a.a aVar;
        if (com.xunmeng.pinduoduo.favbase.n.a.N() && (aVar = this.ap) != null) {
            aVar.c(favGoodsNew, fVar);
        }
    }

    private void aO(FavGoodsNew favGoodsNew) {
        if (favGoodsNew.getRedLabels().isEmpty()) {
            this.Z.setVisibility(8);
            return;
        }
        this.Z.setVisibility(0);
        com.xunmeng.pinduoduo.favbase.n.n.i(this.Z, favGoodsNew, !com.xunmeng.pinduoduo.favbase.n.a.H());
    }

    private void aY(FavGoodsNew favGoodsNew) {
        if (aZ(favGoodsNew)) {
            this.ae.setVisibility(0);
            com.xunmeng.pinduoduo.favbase.entity.m pxqEntity = favGoodsNew.getPxqEntity();
            List<String> a2 = pxqEntity.a();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(a2) == 1) {
                this.ai.b(21, 15);
                this.ai.a(335544320, ScreenUtil.dip2px(0.5f));
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(a2) == 2) {
                this.ai.b(22, 15);
                this.ai.a(-1, ScreenUtil.dip2px(1.0f));
            }
            this.ai.setAvatars(a2);
            final List<String> b2 = pxqEntity.b();
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(b2);
            if (u == 1) {
                this.af.setVisibility(8);
                this.ah.setVisibility(8);
                this.ag.setVisibility(0);
                this.ag.setMaxWidth(Integer.MAX_VALUE);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.ag, (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(b2, 0));
                return;
            } else if (u == 3) {
                this.af.setVisibility(0);
                this.ag.setVisibility(0);
                this.ah.setVisibility(0);
                final float measureText = this.af.getPaint().measureText((String) com.xunmeng.pinduoduo.aop_defensor.l.y(b2, 0));
                final float measureText2 = this.ah.getPaint().measureText((String) com.xunmeng.pinduoduo.aop_defensor.l.y(b2, 2));
                final String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(b2, 1);
                if (this.ae.getMeasuredWidth() != 0 && this.ai.getMeasuredWidth() != 0) {
                    int measuredWidth = (int) ((((this.ae.getMeasuredWidth() - this.ai.getMeasuredWidth()) - measureText) - measureText2) - ScreenUtil.dip2px(4.0f));
                    this.ag.setMaxWidth(measuredWidth);
                    String charSequence = TextUtils.ellipsize(str, this.ag.getPaint(), measuredWidth, TextUtils.TruncateAt.END).toString();
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.af, (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(b2, 0));
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.ah, (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(b2, 2));
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.ag, charSequence);
                    return;
                }
                ThreadPool.getInstance().postTaskWithView(this.itemView, ThreadBiz.HX, "GoodsHolderV3#bindPxq", new Runnable(this, measureText, measureText2, str, b2) { // from class: com.xunmeng.pinduoduo.favbase.holder.n

                    /* renamed from: a  reason: collision with root package name */
                    private final e f15139a;
                    private final float b;
                    private final float c;
                    private final String d;
                    private final List e;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f15139a.x(this.b, this.c, this.d, this.e);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15139a = this;
                        this.b = measureText;
                        this.c = measureText2;
                        this.d = str;
                        this.e = b2;
                    }
                });
                return;
            } else {
                return;
            }
        }
        this.ae.setVisibility(8);
    }

    private boolean aZ(FavGoodsNew favGoodsNew) {
        if (favGoodsNew.getPxqEntity() != null && favGoodsNew.isGoodsOnSale()) {
            return true;
        }
        return false;
    }

    private void bn(FavGoodsNew favGoodsNew, com.xunmeng.pinduoduo.favbase.model.f fVar) {
        String hdUrl = favGoodsNew.getHdUrl();
        b = hdUrl;
        if (TextUtils.isEmpty(hdUrl)) {
            b = favGoodsNew.getThumbUrl();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(fVar.O()) > 0) {
            String skuThumbUrl = ((SkuInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(fVar.O(), 0)).getSkuThumbUrl();
            if (!TextUtils.isEmpty(skuThumbUrl)) {
                b = skuThumbUrl;
            }
        }
        if (!TextUtils.isEmpty(b)) {
            final com.bumptech.glide.a.a isInMemoryCache = GlideUtils.isInMemoryCache(this.U.getContext(), b);
            if (isInMemoryCache != null) {
                boolean z = !TextUtils.isEmpty(this.Q);
                if (isInMemoryCache.a() && !TextUtils.isEmpty(isInMemoryCache.e()) && z) {
                    f15123a = isInMemoryCache.e();
                    R = com.xunmeng.pinduoduo.aop_defensor.l.R(isInMemoryCache.d(), this.Q);
                } else {
                    R = true;
                }
            }
            final GlideUtils.Builder<Object> with = GlideUtils.with(this.U.getContext());
            if (com.xunmeng.pinduoduo.favbase.n.a.i()) {
                with.decodeDesiredSize(com.xunmeng.pinduoduo.favbase.f.a.S, com.xunmeng.pinduoduo.favbase.f.a.S);
            }
            String watermarkSuffix = favGoodsNew.getWatermarkSuffix();
            if (GlideUtils.checkTencentyunOsUrl(b) && !TextUtils.isEmpty(watermarkSuffix)) {
                R = true;
                with.imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).wmSize(400).watermark(watermarkSuffix);
            }
            if (!R && isInMemoryCache != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073ur", "0");
                with.override(isInMemoryCache.b(), isInMemoryCache.c()).load(isInMemoryCache.e()).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.favbase.holder.e.6
                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                        if (exc != null) {
                            PLog.logI("GoodsHolderV3", "Glide listener exception：" + exc.toString(), "0");
                        }
                        e.this.q(with, e.b);
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                        Bitmap c;
                        if (e.this.c != null && com.xunmeng.pinduoduo.aop_defensor.l.R("fav_list", e.this.d) && e.this.c.j() && com.xunmeng.pinduoduo.app_apm_page.apm.a.d(com.xunmeng.pinduoduo.aop_defensor.l.q(e.this.itemView.getContext()))) {
                            e.this.c.i();
                        }
                        if ((obj instanceof com.bumptech.glide.load.resource.bitmap.j) && (c = ((com.bumptech.glide.load.resource.bitmap.j) obj).c()) != null) {
                            e.this.p(c, e.f15123a);
                            return true;
                        }
                        return true;
                    }
                }).transform(new Transformation<Bitmap>() { // from class: com.xunmeng.pinduoduo.favbase.holder.e.5
                    @Override // com.bumptech.glide.load.Transformation
                    public String getId() {
                        return isInMemoryCache.d();
                    }

                    @Override // com.bumptech.glide.load.Transformation
                    public com.bumptech.glide.load.engine.i<Bitmap> transform(com.bumptech.glide.load.engine.i<Bitmap> iVar, int i, int i2) {
                        return iVar;
                    }
                });
            } else {
                q(with, b);
            }
            with.diskCacheStrategy(DiskCacheStrategy.ALL);
            with.build().into(this.U);
            return;
        }
        this.U.setImageDrawable(null);
    }

    public static RecyclerView.ViewHolder k(LayoutInflater layoutInflater, ViewGroup viewGroup, String str) {
        View b2;
        if (com.xunmeng.pinduoduo.favbase.n.a.J() && (b2 = com.xunmeng.pinduoduo.favbase.a.a.b()) != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073tT", "0");
            return new e(b2, str);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073tU", "0");
        return new e(layoutInflater.inflate(R.layout.pdd_res_0x7f0c024e, viewGroup, false), str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void r(FavGoodsNew favGoodsNew, View view) {
        String recSimilarUrl;
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "96867");
        EventTrackSafetyUtils.trackEvent(view.getContext(), new EventWrapper(EventStat.Op.CLICK), hashMap);
        RouterService routerService = RouterService.getInstance();
        Context context = view.getContext();
        if (TextUtils.isEmpty(favGoodsNew.getRecSimilarUrl())) {
            recSimilarUrl = com.xunmeng.pinduoduo.favbase.k.b.x(favGoodsNew.getGoodsId(), null);
        } else {
            recSimilarUrl = favGoodsNew.getRecSimilarUrl();
        }
        routerService.go(context, recSimilarUrl, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(FavListModel.a aVar, com.xunmeng.pinduoduo.favbase.model.f fVar, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(1889008).click().track();
        aVar.n(fVar, new SkuInfo());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(FavListModel.a aVar, com.xunmeng.pinduoduo.favbase.model.f fVar, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(1889008).click().track();
        ActivityToastUtil.showActivityToast((Activity) this.itemView.getContext(), aVar.u(fVar.y));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(FavListModel.a aVar, com.xunmeng.pinduoduo.favbase.model.f fVar, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(1889008).click().track();
        ActivityToastUtil.showActivityToast((Activity) this.itemView.getContext(), aVar.v(fVar.y));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean D(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (this.ad.isEnabled()) {
                this.ad.setSelected(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                view.performClick();
            }
            this.ad.setSelected(false);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(FavListModel.a aVar, com.xunmeng.pinduoduo.favbase.model.f fVar, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        b bVar = this.i;
        if (bVar != null) {
            bVar.c();
        }
        aVar.m(fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(com.xunmeng.pinduoduo.favbase.model.f fVar, FavListModel.a aVar) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        FavListModel.c cVar = this.h;
        if (cVar != null) {
            cVar.a(getAdapterPosition(), fVar);
        }
        aVar.l(fVar, this.g);
    }

    public void p(Bitmap bitmap, String str) {
        com.xunmeng.pinduoduo.favbase.n.v.a().b(str, true);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073us", "0");
        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        if (copy == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073uP", "0");
            this.U.setImageBitmap(bitmap);
            return;
        }
        Canvas canvas = new Canvas(copy);
        Paint paint = new Paint();
        int width = copy.getWidth();
        int height = copy.getHeight();
        paint.setAntiAlias(true);
        paint.setColorFilter(new PorterDuffColorFilter(-328966, PorterDuff.Mode.MULTIPLY));
        canvas.drawBitmap(copy, new Rect(0, 0, width, height), new RectF(0.0f, 0.0f, width, height), paint);
        this.U.setImageBitmap(copy);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(FavListModel.a aVar, com.xunmeng.pinduoduo.favbase.model.f fVar, boolean z, FavGoodsNew favGoodsNew, View view) {
        String str;
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        String str2 = "4123895";
        if (z) {
            str = "4123895";
        } else {
            str = "4123887";
        }
        aVar.p(fVar, str);
        HashMap hashMap = new HashMap();
        if (!z) {
            str2 = "4123887";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", this.aB + com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "buy_prompt", favGoodsNew.getBuyPrompt());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", favGoodsNew.getGoodsId());
        EventTrackSafetyUtils.trackEvent(this.itemView.getContext(), EventStat.Event.GENERAL_CLICK, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(boolean z, com.xunmeng.pinduoduo.favbase.model.f fVar, FavGoodsNew favGoodsNew, View view) {
        String str;
        String recSimilarUrl;
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (z) {
            str = "4123894";
        } else {
            str = "4123896";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", str);
        EventTrackSafetyUtils.trackEvent(this.itemView.getContext(), new EventWrapper(EventStat.Op.CLICK), hashMap);
        JSONArray jSONArray = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.O());
        while (V.hasNext()) {
            SkuInfo skuInfo = (SkuInfo) V.next();
            if (skuInfo != null) {
                jSONArray.put(skuInfo.getSkuId());
            }
        }
        RouterService routerService = RouterService.getInstance();
        Context context = this.itemView.getContext();
        if (TextUtils.isEmpty(favGoodsNew.getRecSimilarUrl())) {
            recSimilarUrl = com.xunmeng.pinduoduo.favbase.k.b.x(favGoodsNew.getGoodsId(), jSONArray);
        } else {
            recSimilarUrl = favGoodsNew.getRecSimilarUrl();
        }
        routerService.go(context, recSimilarUrl, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(com.xunmeng.pinduoduo.favbase.model.f fVar, FavListModel.a aVar, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(2575313).append("goods_id", fVar.b).click().track();
        aVar.r(fVar.H);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IViewHolderLifecycle
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
    }
}
