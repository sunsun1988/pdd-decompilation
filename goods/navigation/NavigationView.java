package com.xunmeng.pinduoduo.goods.navigation;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.arch.lifecycle.f;
import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.android_ui.NearbyViewWithText;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.LegoSection;
import com.xunmeng.pinduoduo.goods.j.a.y;
import com.xunmeng.pinduoduo.goods.j.c;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.model.n;
import com.xunmeng.pinduoduo.goods.navigation.b;
import com.xunmeng.pinduoduo.goods.navigation.bottom.NewBottomSingleButtonHolder;
import com.xunmeng.pinduoduo.goods.navigation.bottom.k;
import com.xunmeng.pinduoduo.goods.navigation.section.icon.NavigationIconFav;
import com.xunmeng.pinduoduo.goods.navigation.section.icon.NavigationIconMall;
import com.xunmeng.pinduoduo.goods.navigation.section.icon.NavigationIconService;
import com.xunmeng.pinduoduo.goods.util.ad;
import com.xunmeng.pinduoduo.goods.util.aj;
import com.xunmeng.pinduoduo.goods.util.g;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import com.xunmeng.pinduoduo.widget.CountDownTextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class NavigationView extends LinearLayout implements f, c.a {
    public static com.android.efix.a efixTag;
    NearbyViewWithText avatarContainer;
    private View clNativeBottomSingle;
    private View clNativeBottomTwo;
    CountDownTextView countDown;
    FrameLayout flLegoContainer;
    private long goBackgroundTime;
    private JSONObject goFrontConfig;
    m goodsModel;
    ImageView ivImage;
    View llGroup;
    LinearLayout llGroupContainer;
    LinearLayout llIconContainer;
    final Runnable mDynamicImpRunnable;
    private ProductDetailFragment mFragment;
    private GoodsDynamicSection mLastImprLego;
    private int[] mNavigationSize;
    private NewBottomSingleButtonHolder mSingleButtonHolder;
    private k mTwoButtonHolder;
    private NavigationIconFav navigationIconFav;
    private NavigationIconMall navigationIconMall;
    private NavigationIconService navigationIconService;
    ViewGroup navigationLL;
    TextView openBtn;
    TextView price;
    TextView rmb;
    boolean showLegoContainer;
    ViewGroup singleBuyLL;
    TextView singlePrice;
    TextView singleRmb;
    Space spEnd;
    Space spStart;
    View spaceCountDown;
    int state;
    TextView tvSingleDesc;
    TextView tvSubTitle;
    ViewStub vsLego;
    private ViewStub vsNativeBottomSingle;
    private ViewStub vsNativeBottomTwo;
    private float weightBtnContainer;
    private float weightBtnGroup;
    private float weightBtnSingle;
    private float weightIconContainer;

    private void changeLayoutWeight(View view, float f) {
        if (d.c(new Object[]{view, new Float(f)}, this, efixTag, false, 22040).f1422a) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).weight = f;
        }
    }

    private void changeLayoutWidth(View view, float f) {
        if (d.c(new Object[]{view, new Float(f)}, this, efixTag, false, 22041).f1422a || view == null) {
            return;
        }
        view.getLayoutParams().width = (int) Math.ceil(aj.a(getContext()) * f);
    }

    private void initViewGone() {
        if (d.c(new Object[0], this, efixTag, false, 22014).f1422a) {
            return;
        }
        FrameLayout frameLayout = this.flLegoContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        View view = this.clNativeBottomTwo;
        if (view != null) {
            l.T(view, 8);
        }
        View view2 = this.clNativeBottomSingle;
        if (view2 != null) {
            l.T(view2, 8);
        }
    }

    private void setPageLoadDetectorManagerTag() {
        if (d.c(new Object[0], this, efixTag, false, 22016).f1422a || com.xunmeng.pinduoduo.goods.g.a.a() != 2) {
            return;
        }
        FrameLayout frameLayout = this.flLegoContainer;
        if (frameLayout != null) {
            frameLayout.setTag("PageLoadDetectorManager.NavigationView");
        }
        View view = this.clNativeBottomTwo;
        if (view != null) {
            view.setTag("PageLoadDetectorManager.NavigationView");
        }
        View view2 = this.clNativeBottomSingle;
        if (view2 != null) {
            view2.setTag("PageLoadDetectorManager.NavigationView");
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073DY", "0");
    }

    public void changeStateNavigation(int i, m mVar) {
        GoodsResponse d;
        boolean z;
        boolean z2;
        if (d.c(new Object[]{new Integer(i), mVar}, this, efixTag, false, 22018).f1422a) {
            return;
        }
        this.state = i;
        this.goodsModel = mVar;
        LegoSection legoSection = null;
        if (mVar == null) {
            d = null;
        } else {
            d = mVar.d();
        }
        if (mVar != null && mVar.e()) {
            z = true;
        } else {
            z = false;
        }
        StateListDrawable stateListDrawable = getStateListDrawable();
        String d2 = com.xunmeng.pinduoduo.goods.util.k.d(mVar);
        if (TextUtils.isEmpty(d2)) {
            d2 = ImString.getString((int) R.string.goods_detail_text_open_group);
        }
        if (d != null && d.getIs_onsale() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.showLegoContainer = false;
        this.llGroupContainer.getLayoutParams().width = -2;
        initViewGone();
        if (i != 0) {
            if (i != 27) {
                if (i != 28) {
                    if (j.ah()) {
                        com.xunmeng.pinduoduo.goods.m.a.c.a(53700, "NavigationView#changeStateNavigation#END", Arrays.toString(Thread.currentThread().getStackTrace()));
                    }
                    changeStateNavigation(0, mVar);
                } else {
                    this.llGroupContainer.getLayoutParams().width = -1;
                    com.xunmeng.pinduoduo.goods.navigation.a.a i2 = n.i(mVar);
                    if (i2 == null) {
                        return;
                    }
                    if (i2.f16095a != null) {
                        if (this.clNativeBottomTwo == null) {
                            this.vsNativeBottomTwo.setLayoutResource(R.layout.pdd_res_0x7f0c07a4);
                            this.vsNativeBottomTwo.inflate();
                            this.clNativeBottomTwo = findViewById(R.id.pdd_res_0x7f0904a8);
                        }
                        View view = this.clNativeBottomTwo;
                        if (view == null) {
                            return;
                        }
                        if (this.mTwoButtonHolder == null) {
                            this.mTwoButtonHolder = new k(view);
                        }
                        l.T(this.clNativeBottomTwo, 0);
                        this.mTwoButtonHolder.a(this.mFragment, mVar, i2);
                    } else {
                        if (this.clNativeBottomSingle == null) {
                            this.vsNativeBottomSingle.setLayoutResource(R.layout.pdd_res_0x7f0c07a3);
                            this.vsNativeBottomSingle.inflate();
                            this.clNativeBottomSingle = findViewById(R.id.pdd_res_0x7f0904a7);
                        }
                        View view2 = this.clNativeBottomSingle;
                        if (view2 == null) {
                            return;
                        }
                        if (this.mSingleButtonHolder == null) {
                            this.mSingleButtonHolder = new NewBottomSingleButtonHolder(view2);
                        }
                        l.T(this.clNativeBottomSingle, 0);
                        this.mSingleButtonHolder.bindData(this.mFragment, mVar, i2);
                    }
                    this.navigationLL.setVisibility(0);
                    this.navigationLL.setEnabled(false);
                    this.price.setVisibility(8);
                    this.rmb.setVisibility(8);
                    this.openBtn.setVisibility(8);
                    this.singleBuyLL.setVisibility(8);
                }
            } else {
                this.llGroupContainer.getLayoutParams().width = -1;
                if (this.flLegoContainer == null) {
                    this.vsLego.setLayoutResource(R.layout.pdd_res_0x7f0c07b4);
                    this.vsLego.inflate();
                    this.flLegoContainer = (FrameLayout) findViewById(R.id.pdd_res_0x7f09072a);
                }
                com.xunmeng.pinduoduo.lego.service.m b = com.xunmeng.pinduoduo.goods.j.c.b(getContext(), "GoodsDetail.NavigationView");
                GoodsDynamicSection g = n.g(mVar);
                if (g != null) {
                    legoSection = g.getLegoSection2();
                }
                if (!(b instanceof View)) {
                    onLegoBindFail("Not a View");
                } else {
                    FrameLayout frameLayout = this.flLegoContainer;
                    if (frameLayout != null) {
                        frameLayout.removeAllViews();
                        this.flLegoContainer.addView((View) b, -1, -1);
                        com.xunmeng.pinduoduo.goods.j.c.d(b, g, legoSection, this, "lego_detail_new_bottom");
                    }
                }
            }
        } else {
            if (j.ah()) {
                com.xunmeng.pinduoduo.goods.m.a.c.a(53700, "NavigationView#changeStateNavigation#STATE_DEFAULT", Arrays.toString(Thread.currentThread().getStackTrace()));
            }
            if (d == null) {
                setVisibility(8);
            } else if (z) {
                this.price.setVisibility(0);
                this.rmb.setVisibility(0);
                this.singleBuyLL.setVisibility(0);
                this.openBtn.setVisibility(0);
                this.navigationLL.setEnabled(true);
                this.navigationLL.setBackgroundDrawable(stateListDrawable);
                l.O(this.openBtn, d2);
                hideCountDown();
                l.U(this.ivImage, 8);
            } else {
                soldOut(z2);
            }
        }
        hideCountDown();
        if (!this.showLegoContainer) {
            hideLegoContainer();
        }
        this.tvSubTitle.setVisibility(8);
        setPageLoadDetectorManagerTag();
    }

    public int[] getNavigationSize() {
        float f;
        e c = d.c(new Object[0], this, efixTag, false, 22037);
        if (c.f1422a) {
            return (int[]) c.b;
        }
        com.xunmeng.pinduoduo.goods.navigation.a.a i = n.i(this.goodsModel);
        if (i != null && i.f16095a != null) {
            f = this.weightBtnGroup;
        } else {
            f = this.weightBtnContainer;
        }
        double a2 = aj.a(getContext());
        Double.isNaN(a2);
        int ceil = (int) Math.ceil(a2 * f);
        if (this.mNavigationSize == null) {
            this.mNavigationSize = new int[2];
        }
        int[] iArr = this.mNavigationSize;
        iArr[0] = ceil;
        iArr[1] = ScreenUtil.dip2px(54.0f);
        return this.mNavigationSize;
    }

    public StateListDrawable getStateListDrawable() {
        e c = d.c(new Object[0], this, efixTag, false, 22006);
        if (c.f1422a) {
            return (StateListDrawable) c.b;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842919}, getResources().getDrawable(R.color.pdd_res_0x7f060351));
        stateListDrawable.addState(new int[]{16842919}, getResources().getDrawable(R.color.pdd_res_0x7f0602f9));
        return stateListDrawable;
    }

    void hideCountDown() {
        if (d.c(new Object[0], this, efixTag, false, 22032).f1422a) {
            return;
        }
        this.avatarContainer.setVisibility(8);
        this.countDown.setVisibility(8);
        this.countDown.stopResetInterval();
        l.T(this.spaceCountDown, 8);
    }

    void hideLegoContainer() {
        FrameLayout frameLayout;
        if (!d.c(new Object[0], this, efixTag, false, 22035).f1422a && (frameLayout = this.flLegoContainer) != null) {
            frameLayout.setVisibility(8);
        }
    }

    public void hideMallInfo() {
        if (d.c(new Object[0], this, efixTag, false, 22038).f1422a) {
            return;
        }
        this.navigationIconMall.setVisibility(8);
        this.weightIconContainer = 0.24000001f;
        this.weightBtnContainer = 0.76f;
        this.weightBtnGroup = 0.476f;
        changeLayoutWeight(this.llIconContainer, 0.24000001f);
        changeLayoutWidth(this.llGroup, this.weightBtnContainer);
        changeLayoutWeight(this.navigationLL, this.weightBtnGroup);
    }

    public void initViews() {
        if (d.c(new Object[0], this, efixTag, false, 21987).f1422a) {
            return;
        }
        this.llIconContainer = (LinearLayout) findViewById(R.id.pdd_res_0x7f090e93);
        this.navigationLL = (ViewGroup) findViewWithTag("ll_wings");
        this.singleBuyLL = (ViewGroup) findViewWithTag("fl_newbee");
        this.navigationLL.setTag(g.a("goods.config_group"));
        this.singleBuyLL.setTag(g.a("goods.config_single"));
        this.spStart = (Space) findViewById(R.id.pdd_res_0x7f09157b);
        this.spEnd = (Space) findViewById(R.id.pdd_res_0x7f091579);
        this.price = (TextView) findViewById(R.id.pdd_res_0x7f091a6f);
        this.openBtn = (TextView) findViewById(R.id.pdd_res_0x7f091a04);
        this.rmb = (TextView) findViewById(R.id.pdd_res_0x7f091b03);
        this.singleRmb = (TextView) findViewById(R.id.pdd_res_0x7f091b77);
        this.singlePrice = (TextView) findViewById(R.id.pdd_res_0x7f091b76);
        NearbyViewWithText nearbyViewWithText = (NearbyViewWithText) findViewById(R.id.pdd_res_0x7f090300);
        this.avatarContainer = nearbyViewWithText;
        nearbyViewWithText.q(36, 0, 0, false);
        this.countDown = (CountDownTextView) findViewById(R.id.pdd_res_0x7f0917f6);
        this.spaceCountDown = findViewById(R.id.pdd_res_0x7f0900de);
        this.llGroup = findViewById(R.id.pdd_res_0x7f090e7d);
        this.llGroupContainer = (LinearLayout) findViewById(R.id.pdd_res_0x7f090e7f);
        this.ivImage = (ImageView) findViewById(R.id.pdd_res_0x7f090034);
        this.tvSubTitle = (TextView) findViewById(R.id.pdd_res_0x7f091bbe);
        this.tvSingleDesc = (TextView) findViewById(R.id.pdd_res_0x7f091b72);
        this.vsLego = (ViewStub) findViewById(R.id.pdd_res_0x7f091e8c);
        this.vsNativeBottomTwo = (ViewStub) findViewById(R.id.pdd_res_0x7f091e9b);
        this.vsNativeBottomSingle = (ViewStub) findViewById(R.id.pdd_res_0x7f091e9a);
        this.countDown.setCountDownListener(new CountDownListener() { // from class: com.xunmeng.pinduoduo.goods.navigation.NavigationView.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16092a;

            @Override // com.xunmeng.pinduoduo.widget.CountDownListener
            public void onTick(long j, long j2) {
                if (d.c(new Object[]{new Long(j), new Long(j2)}, this, f16092a, false, 21982).f1422a) {
                    return;
                }
                super.onTick(j, j2);
                NavigationView.this.countDown.setText(ad.a(Math.abs(j - j2)));
            }
        });
        this.navigationIconMall = (NavigationIconMall) findViewById(R.id.pdd_res_0x7f090eeb);
        NavigationIconFav navigationIconFav = (NavigationIconFav) findViewWithTag("ll_ig");
        this.navigationIconFav = navigationIconFav;
        navigationIconFav.setTag(g.a("goods.config_favorite"));
        this.navigationIconService = (NavigationIconService) findViewById(R.id.pdd_res_0x7f090eec);
        this.llIconContainer.setClipChildren(false);
        this.navigationIconService.setBackgroundDrawable(null);
    }

    public void loadData() {
        if (d.c(new Object[0], this, efixTag, false, 22042).f1422a) {
            return;
        }
        this.navigationIconFav.h();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        ProductDetailFragment productDetailFragment;
        if (!d.c(new Object[0], this, efixTag, false, 22045).f1422a && com.xunmeng.pinduoduo.goods.a.b.l() && (productDetailFragment = this.mFragment) != null) {
            productDetailFragment.getLifecycle().b(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.j.c.a
    public void onLegoBindFail(String str) {
        if (d.c(new Object[]{str}, this, efixTag, false, 22023).f1422a) {
            return;
        }
        Logger.logI("GoodsDetail.NavigationView", "[lego onLegoBindFail], errorMsg=" + str, "0");
        this.showLegoContainer = false;
        FrameLayout frameLayout = this.flLegoContainer;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.flLegoContainer.setVisibility(8);
        }
        if (j.ah()) {
            com.xunmeng.pinduoduo.goods.m.a.c.a(53700, "NavigationView#onLegoBindFail", str);
        }
        changeStateNavigation(0, this.goodsModel);
    }

    @Override // com.xunmeng.pinduoduo.goods.j.c.a
    public void onLegoBindSuccess(com.xunmeng.pinduoduo.lego.service.m mVar, GoodsDynamicSection goodsDynamicSection, LegoSection legoSection) {
        if (d.c(new Object[]{mVar, goodsDynamicSection, legoSection}, this, efixTag, false, 22021).f1422a) {
            return;
        }
        this.showLegoContainer = true;
        mVar.k(2055, new y(goodsDynamicSection, legoSection));
        FrameLayout frameLayout = this.flLegoContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        this.navigationLL.setVisibility(0);
        this.navigationLL.setEnabled(true);
        this.price.setVisibility(8);
        this.rmb.setVisibility(8);
        this.openBtn.setVisibility(8);
        this.singleBuyLL.setVisibility(8);
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Goods, "NavigationView#onLegoBindSuccess", this.mDynamicImpRunnable, 800L);
    }

    @Override // com.xunmeng.pinduoduo.goods.j.c.a
    public void onLegoRenderWithDataEnd(GoodsDynamicSection goodsDynamicSection) {
        if (d.c(new Object[]{goodsDynamicSection}, this, efixTag, false, 22048).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.j.d.a(this, goodsDynamicSection);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        com.xunmeng.pinduoduo.goods.entity.b backFrontTip;
        long optLong;
        if (d.c(new Object[0], this, efixTag, false, 22043).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.a.b.l() && this.goBackgroundTime > 0 && this.goodsModel != null && this.mFragment != null) {
            if (this.goFrontConfig == null) {
                this.goFrontConfig = j.cL();
            }
            GoodsUIResponse t = this.goodsModel.t();
            if (t == null) {
                backFrontTip = null;
            } else {
                backFrontTip = t.getBackFrontTip();
            }
            JSONObject jSONObject = this.goFrontConfig;
            if (jSONObject == null) {
                optLong = 0;
            } else {
                optLong = jSONObject.optLong("backGroundTime");
            }
            if (optLong <= 0) {
                optLong = 300000;
            }
            if (backFrontTip != null && System.currentTimeMillis() - this.goBackgroundTime > optLong && j.cK()) {
                com.xunmeng.pinduoduo.goods.q.c.b bVar = new com.xunmeng.pinduoduo.goods.q.c.b(this.mFragment.getContext(), this, this.goodsModel, backFrontTip);
                JSONObject jSONObject2 = this.goFrontConfig;
                int optInt = jSONObject2 != null ? jSONObject2.optInt("maxShowTimes") : 0;
                if (optInt > 0) {
                    bVar.j = optInt;
                }
                bVar.L(com.pushsdk.a.d);
            }
        }
        this.goBackgroundTime = 0L;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        PageStack pageStack;
        if (!d.c(new Object[0], this, efixTag, false, 22044).f1422a && com.xunmeng.pinduoduo.goods.a.b.l()) {
            this.goBackgroundTime = 0L;
            List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
            int u = l.u(b);
            if (this.goodsModel != null && u > 0 && (pageStack = (PageStack) l.y(b, u - 1)) != null && pageStack.page_hash == this.goodsModel.p()) {
                this.goBackgroundTime = System.currentTimeMillis();
            }
        }
    }

    public void setData(ProductDetailFragment productDetailFragment, m mVar, b.a aVar) {
        ProductDetailFragment productDetailFragment2;
        if (d.c(new Object[]{productDetailFragment, mVar, aVar}, this, efixTag, false, 21992).f1422a) {
            return;
        }
        this.mFragment = productDetailFragment;
        if (com.xunmeng.pinduoduo.goods.a.b.l() && (productDetailFragment2 = this.mFragment) != null) {
            productDetailFragment2.getLifecycle().a(this);
        }
        this.navigationIconMall.a(productDetailFragment, mVar);
        this.navigationIconFav.f(productDetailFragment, mVar, aVar);
        this.navigationIconService.a(productDetailFragment, mVar);
    }

    public void setViewStyle(int i) {
        int i2;
        final ViewGroup.LayoutParams layoutParams;
        int i3 = 0;
        if (d.c(new Object[]{new Integer(i)}, this, efixTag, false, 22004).f1422a) {
            return;
        }
        boolean z = i == 5;
        Space space = this.spStart;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        space.setVisibility(i2);
        Space space2 = this.spEnd;
        if (!z) {
            i3 = 8;
        }
        space2.setVisibility(i3);
        View view = this.llGroup;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = (int) Math.ceil(aj.a(getContext()) * this.weightBtnContainer);
            GoodsViewModel fromContext = GoodsViewModel.fromContext(getContext());
            if (fromContext != null) {
                fromContext.getDisplayWidthData().a(new com.xunmeng.pinduoduo.goods.o.b(this, layoutParams) { // from class: com.xunmeng.pinduoduo.goods.navigation.a

                    /* renamed from: a  reason: collision with root package name */
                    private final NavigationView f16094a;
                    private final ViewGroup.LayoutParams b;

                    @Override // com.xunmeng.pinduoduo.goods.o.b
                    public void update(Object obj) {
                        this.f16094a.lambda$setViewStyle$0$NavigationView(this.b, (Integer) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16094a = this;
                        this.b = layoutParams;
                    }
                });
            }
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams).weight = 0.0f;
            }
        }
    }

    public void soldOut(boolean z) {
        String string;
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 22036).f1422a) {
            return;
        }
        if (z) {
            string = ImString.getString((int) R.string.goods_detail_taken_off_new);
        } else {
            string = ImString.getString((int) R.string.goods_detail_sold_out_new);
        }
        this.openBtn.setVisibility(0);
        this.openBtn.setTextSize(1, 17.0f);
        this.openBtn.setTextColor(getResources().getColor(R.color.pdd_res_0x7f0602f3));
        this.navigationLL.setEnabled(false);
        this.navigationLL.setBackgroundResource(R.color.pdd_res_0x7f0602f4);
        l.O(this.openBtn, string);
        this.price.setVisibility(8);
        this.rmb.setVisibility(8);
        this.singleBuyLL.setVisibility(8);
        hideCountDown();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f16093a;
        private final WeakReference<NavigationView> b;

        @Override // java.lang.Runnable
        public void run() {
            NavigationView navigationView;
            GoodsDynamicSection g;
            if (!d.c(new Object[0], this, f16093a, false, 21983).f1422a && (navigationView = this.b.get()) != null && com.xunmeng.pinduoduo.goods.util.n.a(navigationView.getContext()) && (g = n.g(navigationView.goodsModel)) != null && g != navigationView.mLastImprLego) {
                navigationView.mLastImprLego = g;
                com.xunmeng.pinduoduo.goods.dynamic.c.a.c(g).d(navigationView.getContext());
            }
        }

        private a(NavigationView navigationView) {
            this.b = new WeakReference<>(navigationView);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$setViewStyle$0$NavigationView(ViewGroup.LayoutParams layoutParams, Integer num) {
        double b;
        if (num == null) {
            b = 0.0d;
        } else {
            b = p.b(num) * this.weightBtnContainer;
        }
        layoutParams.width = (int) Math.ceil(b);
    }

    public NavigationView(Context context) {
        super(context);
        this.weightIconContainer = 0.36f;
        this.weightBtnContainer = 0.64f;
        this.weightBtnSingle = 0.284f;
        this.weightBtnGroup = 0.356f;
        this.showLegoContainer = false;
        this.state = 0;
        this.goBackgroundTime = 0L;
        this.mDynamicImpRunnable = new a();
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.weightIconContainer = 0.36f;
        this.weightBtnContainer = 0.64f;
        this.weightBtnSingle = 0.284f;
        this.weightBtnGroup = 0.356f;
        this.showLegoContainer = false;
        this.state = 0;
        this.goBackgroundTime = 0L;
        this.mDynamicImpRunnable = new a();
    }

    public NavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.weightIconContainer = 0.36f;
        this.weightBtnContainer = 0.64f;
        this.weightBtnSingle = 0.284f;
        this.weightBtnGroup = 0.356f;
        this.showLegoContainer = false;
        this.state = 0;
        this.goBackgroundTime = 0L;
        this.mDynamicImpRunnable = new a();
    }

    public int getState() {
        return this.state;
    }

    public void removeAllCallbacks() {
    }
}
