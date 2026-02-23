package com.xunmeng.pinduoduo.app_subjects.scene_group;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.stat.EventStat;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.app_bubble.x;
import com.xunmeng.pinduoduo.app_subjects.a.a_1;
import com.xunmeng.pinduoduo.app_subjects.entity.BrandActivityTheme;
import com.xunmeng.pinduoduo.app_subjects.entity.NavigationInfo;
import com.xunmeng.pinduoduo.app_subjects.entity.TabEntity;
import com.xunmeng.pinduoduo.app_subjects.entity.TabListApi;
import com.xunmeng.pinduoduo.app_subjects.entity.TabTopInfo;
import com.xunmeng.pinduoduo.app_subjects.general.GeneralTabBar;
import com.xunmeng.pinduoduo.app_subjects.general.g;
import com.xunmeng.pinduoduo.app_subjects.search.SubjectsViewPager;
import com.xunmeng.pinduoduo.app_subjects.searchbar.SceneGroupSearchEntranceLayout;
import com.xunmeng.pinduoduo.app_subjects.splash.BrandFrameLayout;
import com.xunmeng.pinduoduo.app_subjects.splash.d;
import com.xunmeng.pinduoduo.app_subjects.ui.cache.PlaceHolderFragment;
import com.xunmeng.pinduoduo.app_subjects.ui.fragment.SubjectsFragment;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.interfaces.m;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.local.HighLayerData;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ak;
import com.xunmeng.pinduoduo.util.impr.DefaultOnScreenCalculator;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements View.OnClickListener, MessageReceiver {
    protected static boolean A = true;
    protected com.xunmeng.pinduoduo.app_subjects.ui.fragment.a C;
    protected boolean D;

    /* renamed from: a  reason: collision with root package name */
    protected BrandFrameLayout f7925a;
    private ImpressionTracker ai;
    private ImageView aj;
    private LinearLayout al;
    private final String am;
    private SceneGroupSearchEntranceLayout ao;
    protected com.xunmeng.pinduoduo.app_subjects.splash.b b;
    protected d c;
    protected ViewGroup d;
    protected ViewGroup e;
    protected GeneralTabBar f;
    protected com.xunmeng.pinduoduo.app_subjects.general.a g;
    protected com.xunmeng.pinduoduo.app_subjects.general.d h;
    protected com.xunmeng.pinduoduo.app_subjects.general.b i;
    protected ConstraintLayout j;
    protected ViewGroup k;
    protected TextView l;
    protected View m;
    protected IconView n;
    protected View o;
    protected IconView p;
    protected SubjectsViewPager q;
    protected View r;
    protected SubjectsFragment s;
    protected TabListApi u;
    protected x v;
    protected a_1 x;
    private boolean ak = com.xunmeng.pinduoduo.app_subjects.d.c.b();
    protected int t = 0;
    protected boolean w = false;
    protected int y = 0;
    protected int z = 0;
    protected boolean B = false;
    private final Map<Integer, String> an = new HashMap();
    private View.OnLayoutChangeListener ap = new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group.a.1
        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            final int i9 = i4 - i2;
            if (i9 == i8 - i6) {
                return;
            }
            ThreadPool.getInstance().uiTask(ThreadBiz.Subjects, "SceneGroupUIController$1#onLayoutChange", new Runnable() { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group.a.1.1
                @Override // java.lang.Runnable
                public void run() {
                    PLog.logI("PddHome.SceneGroupUIController", "updateBrandBannerLocation " + i9, "0");
                    a.this.F(i9);
                }
            });
        }
    };
    private ICommonCallBack<String> aq = new ICommonCallBack<String>() { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group.a.2
        @Override // com.aimi.android.common.callback.ICommonCallBack
        /* renamed from: b */
        public void invoke(int i, String str) {
            if (a.this.s.isAdded() && a.this.w && i == 0) {
                a.this.b.b(true);
                if (!(a.this.s.getActivity() instanceof BaseActivity) || !a.this.s.isAdded()) {
                    return;
                }
                a.this.d.setBackgroundColor(0);
                if (com.xunmeng.pinduoduo.app_subjects.splash.c.a()) {
                    a.this.J(0, false);
                }
                a.this.ac();
            }
        }
    };
    private m ar = new m() { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group.a.3
        @Override // com.xunmeng.pinduoduo.interfaces.m
        public void b(View view, int i, int i2, int i3, int i4) {
            if (a.this.s.isAdded()) {
                a.this.Q(i2);
            }
        }
    };
    private final com.xunmeng.pinduoduo.mmkv.a ah = new MMKVCompat.a(MMKVModuleSource.Subjects, "app_subjects").f();

    private boolean aG(int i) {
        return i == 1;
    }

    private void ax(NavigationInfo navigationInfo, boolean z) {
        boolean z2;
        String str;
        View view;
        if (navigationInfo == null) {
            return;
        }
        if (navigationInfo.is_show_share_item != 0) {
            l.T(this.m, 0);
            this.m.setOnClickListener(this.s);
            this.m.setPadding(ScreenUtil.dip2px(navigationInfo.item_margin), this.m.getPaddingTop(), this.m.getPaddingRight(), this.m.getPaddingBottom());
        }
        if (navigationInfo.navigation_item_list != null && l.u(navigationInfo.navigation_item_list) > 0) {
            this.al.setVisibility(0);
            Context context = this.s.getContext();
            if (navigationInfo.navigation_bar_style == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.al.removeAllViews();
            Iterator V = l.V(navigationInfo.navigation_item_list);
            while (V.hasNext()) {
                final NavigationInfo.NavigationItem navigationItem = (NavigationInfo.NavigationItem) V.next();
                if (navigationItem.item_white_bar_image_url == null) {
                    str = navigationItem.item_image_url;
                } else if (z2) {
                    str = navigationItem.item_white_bar_image_url;
                } else {
                    str = navigationItem.item_image_url;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(ScreenUtil.dip2px(navigationInfo.item_margin), 0, 0, 0);
                if (!TextUtils.isEmpty(str)) {
                    layoutParams.width = ScreenUtil.dip2px(navigationItem.item_width);
                    layoutParams.height = ScreenUtil.dip2px(navigationItem.item_height);
                    view = new ImageView(context);
                    view.setLayoutParams(layoutParams);
                    this.al.addView(view, 0);
                } else if (!TextUtils.isEmpty(navigationItem.item_text)) {
                    view = new TextView(context);
                    view.setLayoutParams(layoutParams);
                    TextView textView = (TextView) view;
                    l.O(textView, navigationItem.item_text);
                    textView.setTextSize(1, navigationItem.item_text_font);
                    this.al.addView(view, 0);
                } else {
                    view = null;
                }
                final Map<String, String> g = com.xunmeng.pinduoduo.app_subjects.a.g(navigationItem.item_ext);
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener(this, navigationItem, g) { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group.b

                        /* renamed from: a  reason: collision with root package name */
                        private final a f7932a;
                        private final NavigationInfo.NavigationItem b;
                        private final Map c;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            this.f7932a.ag(this.b, this.c, view2);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f7932a = this;
                            this.b = navigationItem;
                            this.c = g;
                        }
                    });
                    if (!TextUtils.isEmpty(navigationItem.item_highlayer_key)) {
                        view.setTag(R.id.pdd_res_0x7f091126, navigationItem.item_highlayer_key);
                    }
                }
                az(view, navigationItem.item_tips, navigationItem.item_tips_font, navigationItem.item_tips_color, 3000L);
                if (!z) {
                    EventTrackSafetyUtils.trackEvent(this.s, EventStat.Event.GENERAL_IMPR, g);
                }
            }
            aL(z2, navigationInfo);
        }
    }

    public void O(int i) {
        if (i != 0) {
            if (i == 1) {
                aK(this.u.top_info);
                aQ(com.xunmeng.pinduoduo.app_subjects.searchbar.a.f7942a);
                aL(true, this.u.navigation_item_info);
                if (com.xunmeng.pinduoduo.app_subjects.splash.c.a()) {
                    J(0, true);
                    return;
                } else {
                    J(-1, true);
                    return;
                }
            }
            return;
        }
        aJ(this.u.top_info);
        aQ(com.xunmeng.pinduoduo.app_subjects.searchbar.a.b());
        aL(false, this.u.navigation_item_info);
        if (com.xunmeng.pinduoduo.app_subjects.splash.c.a()) {
            J(0, false);
        } else {
            J(-1, true);
        }
    }

    private void aA(TabTopInfo tabTopInfo) {
        boolean z;
        int i = tabTopInfo.style_type;
        this.y = i;
        if (!g.d(i)) {
            this.d.setBackgroundColor(-1);
            this.l.setTextColor(this.s.getResources().getColor(R.color.pdd_res_0x7f060368));
            this.p.setTextColor(h.a("#333333"));
            this.n.setTextColor(h.a("#333333"));
            if (com.xunmeng.pinduoduo.app_subjects.splash.c.a()) {
                J(0, true);
            } else {
                J(-1, true);
            }
            aE(false);
            return;
        }
        if (this.y != 2) {
            String str = tabTopInfo.left_color;
            String str2 = tabTopInfo.right_color;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (com.xunmeng.pinduoduo.app_subjects.splash.c.a()) {
                    this.d.setBackgroundDrawable(aF(str, str2, GradientDrawable.Orientation.LEFT_RIGHT));
                    J(0, aG(tabTopInfo.status_bar_color));
                } else {
                    int aH = aH(str2, -1);
                    aI(aH);
                    J(aH, aG(tabTopInfo.status_bar_color));
                }
            } else if (com.xunmeng.pinduoduo.app_subjects.d.c.d() && aB(tabTopInfo)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072hH", "0");
            } else {
                int aH2 = aH(tabTopInfo.theme_color, -1);
                aI(aH2);
                if (com.xunmeng.pinduoduo.app_subjects.splash.c.a()) {
                    J(0, aG(tabTopInfo.status_bar_color));
                } else {
                    J(aH2, aG(tabTopInfo.status_bar_color));
                }
            }
            this.l.setTextColor(aH(tabTopInfo.navigation_bar_title_color, -15395562));
            int aH3 = aH(tabTopInfo.item_color, -10987173);
            this.p.setTextColor(aH3);
            this.n.setTextColor(aH3);
            aE(false);
        } else {
            MessageCenter.getInstance().register(this, "PDDUpdateNavigationBarNotification");
            aE(true);
            this.C = new com.xunmeng.pinduoduo.app_subjects.ui.fragment.a(this.s, this.d);
            if (tabTopInfo.getWaitWebMounted() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.C.c(0, 0);
            } else {
                this.C.d(1);
            }
        }
        this.f.setBottomLineColor(aH(tabTopInfo.divider_color, -2039584));
    }

    private boolean aB(TabTopInfo tabTopInfo) {
        String str = tabTopInfo.topThemeColor;
        String str2 = tabTopInfo.bottomThemeColor;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        this.d.setBackgroundDrawable(aF(str, str2, GradientDrawable.Orientation.TOP_BOTTOM));
        if (com.xunmeng.pinduoduo.app_subjects.splash.c.a()) {
            J(0, aG(tabTopInfo.status_bar_color));
            return true;
        }
        J(aH(str, -1), aG(tabTopInfo.status_bar_color));
        return true;
    }

    private void aC(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    PLog.logE("PddHome.SceneGroupUIController", "unknown header type " + i, "0");
                    return;
                }
                this.C.c(1, 0);
                return;
            }
            this.C.c(0, 0);
            return;
        }
        com.xunmeng.pinduoduo.interfaces.l T = T();
        if (T != null) {
            this.C.b(T.D());
        }
    }

    private int aD(TabListApi tabListApi) {
        int i;
        a_1 a_1Var = this.x;
        if (a_1Var == null) {
            return -1;
        }
        long j = a_1Var.n;
        long j2 = this.x.o;
        int i2 = this.x.m;
        List<TabEntity> tabList = tabListApi.getTabList();
        if (tabList != null) {
            i = l.u(tabList);
        } else {
            i = 0;
        }
        if (j >= 0) {
            for (int i3 = 0; i3 < i; i3++) {
                if (((TabEntity) l.y(tabList, i3)).tab_id == j) {
                    return i3;
                }
            }
        }
        if (j2 > 0) {
            for (int i4 = 0; i4 < i; i4++) {
                if (((TabEntity) l.y(tabList, i4)).subject_id == j2) {
                    return i4;
                }
            }
        }
        if (i2 < 0 || i2 >= i) {
            return -1;
        }
        return i2;
    }

    private void aE(boolean z) {
        if (this.B == z) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.e.getLayoutParams();
        if (z) {
            layoutParams.addRule(3, 0);
            layoutParams.addRule(10);
            this.B = true;
        } else {
            layoutParams.addRule(10, 0);
            layoutParams.addRule(3, this.d.getId());
            this.B = false;
        }
        this.e.requestLayout();
    }

    private GradientDrawable aF(String str, String str2, GradientDrawable.Orientation orientation) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        try {
            gradientDrawable.setColors(new int[]{Color.parseColor(str), Color.parseColor(str2)});
        } catch (IllegalArgumentException e) {
            PLog.e("PddHome.SceneGroupUIController", e);
        } catch (NullPointerException e2) {
            PLog.e("PddHome.SceneGroupUIController", e2);
        }
        gradientDrawable.setOrientation(orientation);
        return gradientDrawable;
    }

    private void aI(int i) {
        this.d.setBackgroundColor(i);
    }

    private void aJ(TabTopInfo tabTopInfo) {
        if (tabTopInfo == null) {
            return;
        }
        this.l.setTextColor(aH(tabTopInfo.navigation_bar_title_color, -15395562));
        int aH = aH(tabTopInfo.item_color, -10987173);
        aH(tabTopInfo.item_selected_color, -1);
        this.p.setTextColor(aH);
        this.n.setTextColor(aH);
        this.f.setBottomLineColor(aH(tabTopInfo.divider_color, -2039584));
        int a2 = h.a(tabTopInfo.text_color);
        int a3 = h.a(tabTopInfo.text_selected_color);
        this.g.j(a2);
        this.g.k(a3);
        this.g.l(tabTopInfo.image_selected_url);
        this.g.notifyDataSetChanged();
    }

    private void aK(TabTopInfo tabTopInfo) {
        String ceilingTextColor;
        this.l.setTextColor(this.s.getResources().getColor(R.color.pdd_res_0x7f060368));
        this.p.setTextColor(h.a("#333333"));
        this.n.setTextColor(h.a("#333333"));
        this.f.setBottomLineColor(-2039584);
        String str = null;
        if (tabTopInfo == null) {
            ceilingTextColor = null;
        } else {
            ceilingTextColor = tabTopInfo.getCeilingTextColor();
        }
        if (tabTopInfo != null) {
            str = tabTopInfo.getCeilingTextSelectedColor();
        }
        if (!TextUtils.isEmpty(ceilingTextColor) && !TextUtils.isEmpty(str)) {
            int aH = aH(ceilingTextColor, -15395562);
            int aH2 = aH(str, h.a("#FF722C"));
            this.g.j(aH);
            this.g.k(aH2);
            this.g.m(aH2);
        } else {
            this.g.j(-15395562);
            this.g.k(h.a("#FF722C"));
            this.g.l("https://t13img.yangkeduo.com/cart/2019-03-18/afe102ec8a798867dc70c6963c7c69e3.png");
        }
        this.g.notifyDataSetChanged();
    }

    private void aL(boolean z, NavigationInfo navigationInfo) {
        String str;
        if (navigationInfo != null && navigationInfo.navigation_item_list != null) {
            List<NavigationInfo.NavigationItem> list = navigationInfo.navigation_item_list;
            int childCount = this.al.getChildCount();
            int u = l.u(list);
            Context context = this.s.getContext();
            for (int i = 0; i < childCount && i <= u - 1; i++) {
                View childAt = this.al.getChildAt(i);
                NavigationInfo.NavigationItem navigationItem = (NavigationInfo.NavigationItem) l.y(list, (u - i) - 1);
                if (navigationItem != null) {
                    if (childAt instanceof ImageView) {
                        if (navigationItem.item_white_bar_image_url == null) {
                            str = navigationItem.item_image_url;
                        } else if (z) {
                            str = navigationItem.item_white_bar_image_url;
                        } else {
                            str = navigationItem.item_image_url;
                        }
                        if (navigationItem.item_radius != 0) {
                            GlideUtils.with(context).load(str).transform(new com.xunmeng.pinduoduo.glide.c(context, ScreenUtil.dip2px(navigationItem.item_radius))).build().into((ImageView) childAt);
                        } else {
                            GlideUtils.with(context).load(str).build().into((ImageView) childAt);
                        }
                    } else if (childAt instanceof TextView) {
                        int aH = aH(navigationItem.item_text_color, -10987173);
                        int aH2 = aH(navigationItem.item_white_bar_text_color, -10987173);
                        int aH3 = aH(navigationItem.item_text_selected_color, -1);
                        TextView textView = (TextView) childAt;
                        if (z) {
                            aH = aH2;
                        }
                        textView.setTextColor(com.xunmeng.pinduoduo.app_subjects.a.k(aH, aH3));
                    }
                }
            }
        }
    }

    private void aM() {
        this.l.setVisibility(8);
        this.ao.setVisibility(4);
        ImageView imageView = this.aj;
        if (imageView != null) {
            l.U(imageView, 8);
        }
    }

    private void aN(TabTopInfo tabTopInfo) {
        int measuredWidth;
        if (this.u != null && tabTopInfo != null && this.f != null) {
            if (this.g != null) {
                if (tabTopInfo.getTabNormalTestSize() != 0) {
                    this.g.f(tabTopInfo.getTabNormalTestSize());
                }
                if (tabTopInfo.getTabSelectTextSize() != 0) {
                    this.g.g(tabTopInfo.getTabSelectTextSize());
                }
            }
            boolean z = true;
            if (tabTopInfo.tab_position == 0) {
                if (this.ak) {
                    ViewParent parent = this.f.getParent();
                    ConstraintLayout constraintLayout = this.j;
                    if (parent == constraintLayout) {
                        constraintLayout.removeView(this.f);
                        this.j.setPadding(ScreenUtil.dip2px(14.0f), this.j.getPaddingTop(), this.j.getPaddingRight(), this.j.getPaddingBottom());
                        this.d.addView(this.f, 1);
                        return;
                    }
                    return;
                }
                return;
            }
            aM();
            if (this.f.getParent() != this.j) {
                this.d.removeView(this.f);
                this.j.addView(this.f);
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            this.o.measure(makeMeasureSpec, makeMeasureSpec2);
            this.m.measure(makeMeasureSpec, makeMeasureSpec2);
            this.al.measure(makeMeasureSpec, makeMeasureSpec2);
            if (this.o.getVisibility() != 0) {
                z = false;
            }
            if (!z && this.ak) {
                ConstraintLayout constraintLayout2 = this.j;
                constraintLayout2.setPadding(0, constraintLayout2.getPaddingTop(), this.j.getPaddingRight(), this.j.getPaddingBottom());
            }
            if (!z && this.ak) {
                measuredWidth = 0;
            } else {
                measuredWidth = this.o.getMeasuredWidth();
            }
            int measuredWidth2 = this.m.getMeasuredWidth() + this.al.getMeasuredWidth();
            android.support.constraint.a aVar = new android.support.constraint.a();
            aVar.a(this.j);
            aVar.f(this.f.getId(), 3, 0, 3);
            aVar.f(this.f.getId(), 4, 0, 4);
            aVar.e(this.f.getId(), 1, 0, 1, measuredWidth);
            aVar.e(this.f.getId(), 2, 0, 2, measuredWidth2);
            aVar.c(this.j);
            aO(((ScreenUtil.getDisplayWidth(this.j.getContext()) - (com.xunmeng.android_ui.a.a.h * 7)) - measuredWidth) - measuredWidth2, tabTopInfo.getTabNormalTestSize());
        }
    }

    private void aO(int i, int i2) {
        if (this.u == null) {
            return;
        }
        TextView textView = new TextView(this.s.getContext());
        textView.setTextSize(i2);
        List<TabEntity> tabList = this.u.getTabList();
        if (tabList != null) {
            Iterator V = l.V(tabList);
            while (V.hasNext()) {
                TabEntity tabEntity = (TabEntity) V.next();
                if (tabEntity != null) {
                    i = (int) (i - ak.b(textView, tabEntity.tab_name));
                }
            }
        }
        if (i > 0 && this.i != null && this.u.getTabList() != null) {
            this.i.a(i / (l.u(this.u.getTabList()) + 1));
        }
    }

    private void aP(TabTopInfo tabTopInfo, boolean z) {
        int i;
        if (tabTopInfo == null || this.ao == null) {
            return;
        }
        if (!tabTopInfo.showSearchBar()) {
            this.ao.setVisibility(8);
            return;
        }
        boolean z2 = false;
        this.ao.setVisibility(0);
        this.ao.setSearchBoxContainerClickListener(this);
        this.ao.setBackgroundColor(0);
        String searchTip = tabTopInfo.getSearchTip();
        if (!TextUtils.isEmpty(searchTip)) {
            l.O(this.ao.getSearchHintView(), searchTip);
            com.xunmeng.pinduoduo.app_subjects.searchbar.a.e(this.ao.getSearchHintView(), searchTip);
        } else {
            l.O(this.ao.getSearchHintView(), com.pushsdk.a.d);
        }
        if (tabTopInfo.style_type != 2) {
            int searchBarStyle = tabTopInfo.getSearchBarStyle();
            int i2 = com.xunmeng.pinduoduo.app_subjects.searchbar.a.f7942a;
            if (searchBarStyle == 0) {
                i2 = com.xunmeng.pinduoduo.app_subjects.searchbar.a.f7942a;
            } else if (searchBarStyle == 1) {
                i2 = com.xunmeng.pinduoduo.app_subjects.searchbar.a.b();
            } else {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00072hT", "0");
            }
            aQ(i2);
        } else {
            if (tabTopInfo.getWaitWebMounted() == 0) {
                z2 = true;
            }
            if (z2) {
                i = com.xunmeng.pinduoduo.app_subjects.searchbar.a.b();
            } else {
                i = com.xunmeng.pinduoduo.app_subjects.searchbar.a.f7942a;
            }
            aQ(i);
        }
        if (!z) {
            EventTrackSafetyUtils.with(this.s).pageElSn(2401906).impr().track();
        }
    }

    private void aQ(int i) {
        SceneGroupSearchEntranceLayout sceneGroupSearchEntranceLayout = this.ao;
        if (sceneGroupSearchEntranceLayout != null && sceneGroupSearchEntranceLayout.getVisibility() == 0) {
            this.ao.getSearchBoxContainer().setBackgroundDrawable(com.xunmeng.pinduoduo.app_subjects.searchbar.a.c(i));
        }
    }

    private void at(View view) {
        com.xunmeng.pinduoduo.app_subjects.splash.b bVar = new com.xunmeng.pinduoduo.app_subjects.splash.b(this.s);
        this.b = bVar;
        this.f7925a.setBrandBannerManager(bVar);
        this.c = new d(this.s, view);
    }

    private void au(TabListApi tabListApi) {
        int i;
        if (tabListApi.tab_list != null) {
            i = l.u(tabListApi.tab_list);
        } else {
            i = 0;
        }
        TabTopInfo tabTopInfo = tabListApi.top_info;
        if (i < 4 && tabTopInfo != null && tabTopInfo.style_type == 0) {
            this.i.b(true);
            this.f.getLayoutParams().width = -2;
            return;
        }
        this.i.b(false);
        this.f.getLayoutParams().width = -1;
    }

    private void av(TabTopInfo tabTopInfo, boolean z, boolean z2) {
        if (tabTopInfo == null) {
            return;
        }
        int i = tabTopInfo.tab_height;
        if (!z && i > 0) {
            int dip2px = ScreenUtil.dip2px(i);
            this.f.setVisibility(0);
            this.f.getLayoutParams().height = dip2px;
            x xVar = this.v;
            if (xVar != null) {
                xVar.c(com.xunmeng.pinduoduo.app_subjects.d.d.b(this.s, !com.xunmeng.pinduoduo.app_subjects.splash.c.a(), dip2px));
            }
        } else {
            this.f.setVisibility(8);
            x xVar2 = this.v;
            if (xVar2 != null) {
                xVar2.c(com.xunmeng.pinduoduo.app_subjects.d.d.b(this.s, !com.xunmeng.pinduoduo.app_subjects.splash.c.a(), 0));
            }
        }
        aA(tabTopInfo);
        aP(tabTopInfo, z2);
        aw(tabTopInfo);
    }

    private void aw(TabTopInfo tabTopInfo) {
        SceneGroupSearchEntranceLayout sceneGroupSearchEntranceLayout;
        if (this.aj != null) {
            if (com.xunmeng.pinduoduo.app_subjects.d.c.a() && (sceneGroupSearchEntranceLayout = this.ao) != null && sceneGroupSearchEntranceLayout.getVisibility() == 0) {
                if (!TextUtils.isEmpty(tabTopInfo.leftTitleImageUrl) && tabTopInfo.leftTitleImageWidth > 0 && tabTopInfo.leftTitleImageHeight > 0) {
                    l.U(this.aj, 0);
                    this.l.setVisibility(8);
                    ViewGroup.LayoutParams layoutParams = this.aj.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = ScreenUtil.dip2px(22.0f);
                        layoutParams.width = (int) (((layoutParams.height * tabTopInfo.leftTitleImageWidth) * 1.0f) / tabTopInfo.leftTitleImageHeight);
                    }
                    GlideUtils.with(this.aj.getContext()).load(tabTopInfo.leftTitleImageUrl).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.aj);
                    return;
                }
                l.U(this.aj, 8);
                this.l.setVisibility(0);
                return;
            }
            l.U(this.aj, 8);
            this.l.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ay */
    public void ag(View view, NavigationInfo.NavigationItem navigationItem, Map<String, String> map) {
        if (navigationItem == null) {
            return;
        }
        EventTrackSafetyUtils.trackEvent(this.s, EventStat.Event.GENERAL_CLICK, map);
        if (!TextUtils.isEmpty(navigationItem.item_link_url)) {
            RouterService.getInstance().go(view.getContext(), navigationItem.item_link_url, map);
        } else if (!TextUtils.isEmpty(navigationItem.item_highlayer_url)) {
            HighLayerData highLayerData = new HighLayerData();
            highLayerData.setUrl(navigationItem.item_highlayer_url);
            if (navigationItem.item_ext != null) {
                highLayerData.setStatData(navigationItem.item_ext.toString());
            }
            highLayerData.setBlockLoading(1);
            highLayerData.setDisplayType(0);
            j.C(this.s.getActivity(), highLayerData);
        }
    }

    public void F(int i) {
        if (this.s.isAdded() && this.c != null) {
            int statusBarHeight = ScreenUtil.getStatusBarHeight(this.s.getActivity());
            this.c.g(i);
            int dimension = (int) this.s.getResources().getDimension(R.dimen.pdd_res_0x7f0800e1);
            if (com.xunmeng.pinduoduo.app_subjects.splash.c.a()) {
                dimension += statusBarHeight;
            }
            this.c.h(dimension + ScreenUtil.dip2px(4.0f));
        }
    }

    public void G() {
        if (this.s.isAdded() && this.r != null && this.s.getActivity() != null) {
            View decorView = this.s.getActivity().getWindow().getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1280);
            this.r.setPadding(0, 0, 0, 0);
            if (Build.VERSION.SDK_INT >= 20) {
                this.r.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group.a.4
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        return windowInsets.consumeSystemWindowInsets();
                    }
                });
            }
            this.d.setPadding(0, ScreenUtil.getStatusBarHeight(this.s.getActivity()), 0, 0);
            this.d.setFitsSystemWindows(false);
        }
    }

    public void H() {
        d dVar = this.c;
        if (dVar != null) {
            dVar.f();
        }
    }

    public void I(int i) {
        this.d.setBackgroundColor(i);
    }

    public void J(int i, boolean z) {
        com.xunmeng.pinduoduo.app_subjects.d.d.a(this.s, i, z);
    }

    public void K(int i) {
        this.v = x.a(this.s.getActivity(), this.s, (ViewGroup) this.r, i, "subjects", "10046", null);
    }

    public void L(int i) {
        this.s.showErrorStateView(-1);
        if (this.s.getErrorStateView() != null) {
            this.s.getErrorStateView().setTranslationY(this.t);
        }
    }

    public int M() {
        return this.q.getCurrentItem();
    }

    public void P() {
        com.xunmeng.pinduoduo.interfaces.l T;
        if (this.w && this.b != null) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Subjects, "SceneGroupUIController#onPageContentLoaded", new Runnable() { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group.a.5
                @Override // java.lang.Runnable
                public void run() {
                    a.this.b.d(true);
                    a.this.ac();
                    a.this.f7925a.b();
                }
            });
        }
        if (aa() && this.C != null && (T = T()) != null) {
            this.C.b(T.D());
        }
    }

    public void Q(int i) {
        if (this.z == 0) {
            this.C.b(i);
        }
    }

    public void R(int i) {
        this.q.setBackgroundColor(i);
    }

    public Fragment S(int i) {
        int b = this.h.b(i);
        if (b < 0) {
            PLog.logE("PddHome.SceneGroupUIController", "invalid tab index of " + i, "0");
            return null;
        }
        Fragment c = this.h.c(b, this.s);
        l.I(this.an, Integer.valueOf(b), com.xunmeng.pinduoduo.fragment.a.w(this.q.getId(), this.h.getItemId(b)));
        if (this.y == 2 && (c instanceof com.xunmeng.pinduoduo.interfaces.l)) {
            ((com.xunmeng.pinduoduo.interfaces.l) c).F(this.ar);
        }
        return c;
    }

    public com.xunmeng.pinduoduo.interfaces.l U(int i) {
        String str;
        if (!this.s.isAdded() || (str = (String) l.h(this.an, Integer.valueOf(i))) == null) {
            return null;
        }
        Fragment findFragmentByTag = this.s.getChildFragmentManager().findFragmentByTag(str);
        if (findFragmentByTag instanceof PlaceHolderFragment) {
            findFragmentByTag = findFragmentByTag.getChildFragmentManager().findFragmentByTag(((PlaceHolderFragment) findFragmentByTag).d());
        }
        if (!(findFragmentByTag instanceof com.xunmeng.pinduoduo.interfaces.l)) {
            return null;
        }
        return (com.xunmeng.pinduoduo.interfaces.l) findFragmentByTag;
    }

    public BaseFragment V() {
        String str;
        if (!this.s.isAdded() || (str = (String) l.h(this.an, Integer.valueOf(M()))) == null) {
            return null;
        }
        Fragment findFragmentByTag = this.s.getChildFragmentManager().findFragmentByTag(str);
        if (!(findFragmentByTag instanceof BaseFragment)) {
            return null;
        }
        return (BaseFragment) findFragmentByTag;
    }

    public void W(TabListApi tabListApi, boolean z) {
        boolean z2;
        boolean z3;
        this.u = tabListApi;
        boolean z4 = true;
        int i = 0;
        if (tabListApi.tab_list != null && l.u(tabListApi.tab_list) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (tabListApi.activity_scene != null && !TextUtils.isEmpty(tabListApi.activity_scene.hidden_banner_background) && tabListApi.top_info != null && g.d(tabListApi.top_info.style_type) && Y()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.w = z3;
        l.O(this.l, tabListApi.name);
        if (this.g == null) {
            FragmentActivity activity = this.s.getActivity();
            if (tabListApi.top_info != null) {
                z4 = false;
            }
            com.xunmeng.pinduoduo.app_subjects.general.a aVar = new com.xunmeng.pinduoduo.app_subjects.general.a(activity, z4);
            this.g = aVar;
            this.f.setAdapter(aVar);
            this.g.h(tabListApi.id);
            this.f.setLayoutManager(new LinearLayoutManager(this.s.getActivity(), 0, false));
            this.f.e(this.s);
            GeneralTabBar generalTabBar = this.f;
            com.xunmeng.pinduoduo.app_subjects.general.a aVar2 = this.g;
            RecyclerViewTrackableManager recyclerViewTrackableManager = new RecyclerViewTrackableManager(generalTabBar, aVar2, aVar2);
            recyclerViewTrackableManager.setOnScreenCalculator(new DefaultOnScreenCalculator());
            this.ai = new ImpressionTracker(recyclerViewTrackableManager);
            if (this.s.hasBecomeVisible()) {
                this.ai.startTracking();
            }
        }
        if (this.i == null) {
            com.xunmeng.pinduoduo.app_subjects.general.b bVar = new com.xunmeng.pinduoduo.app_subjects.general.b(this.s.getActivity());
            this.i = bVar;
            this.f.addItemDecoration(bVar);
        }
        au(tabListApi);
        this.g.y(tabListApi.getTabList());
        TabTopInfo tabTopInfo = tabListApi.top_info;
        if (tabTopInfo == null || !g.d(tabTopInfo.style_type)) {
            tabTopInfo = g.b();
        }
        if (this.D) {
            tabTopInfo = g.a(tabTopInfo);
        }
        this.g.i(tabTopInfo);
        av(tabTopInfo, z2, z);
        ax(tabListApi.navigation_item_info, z);
        aN(tabTopInfo);
        if (this.h == null) {
            com.xunmeng.pinduoduo.app_subjects.general.d dVar = new com.xunmeng.pinduoduo.app_subjects.general.d(this.s.getChildFragmentManager(), this.q);
            this.h = dVar;
            this.s.o(dVar);
            this.q.setAdapter(this.h);
            this.q.addOnPageChangeListener(this.s);
        }
        this.h.a(tabListApi, this.x, this.am, Z(), aa());
        int aD = aD(tabListApi);
        if (aD >= 0) {
            i = aD;
        }
        this.f.setSelectedTab(i);
        if (this.w) {
            BrandActivityTheme brandActivityTheme = tabListApi.activity_scene;
            d dVar2 = this.c;
            if (dVar2 != null) {
                dVar2.e(brandActivityTheme, this.aq);
            }
            com.xunmeng.pinduoduo.app_subjects.splash.b bVar2 = this.b;
            if (bVar2 != null) {
                bVar2.f(brandActivityTheme.display_time);
            }
        }
    }

    public boolean Y() {
        return !this.D;
    }

    public int Z() {
        float f;
        float dimension = this.s.getResources().getDimension(R.dimen.pdd_res_0x7f0800e5);
        float f2 = 0.0f;
        if (this.f.getVisibility() == 0) {
            f = this.f.getLayoutParams().height;
        } else {
            f = 0.0f;
        }
        if (com.xunmeng.pinduoduo.app_subjects.splash.c.a()) {
            f2 = ScreenUtil.getStatusBarHeight(this.s.getActivity());
        }
        return ScreenUtil.px2dip(dimension + f + f2);
    }

    public boolean aa() {
        if (this.y == 2) {
            return true;
        }
        return false;
    }

    public void ac() {
        if (A && this.b.e()) {
            long e = com.aimi.android.common.e.d.a().e("long_subjects_brand_banner_last_shown_time", 0L);
            long currentTimeMillis = System.currentTimeMillis();
            if (DateUtil.isSameDay(e, currentTimeMillis)) {
                return;
            }
            this.f7925a.a();
            A = false;
            com.aimi.android.common.e.d.a().l().putLong("long_subjects_brand_banner_last_shown_time", currentTimeMillis).commit();
        }
    }

    public void ad(boolean z, VisibleType visibleType) {
        ImpressionTracker impressionTracker = this.ai;
        if (impressionTracker != null) {
            if (z) {
                impressionTracker.startTracking();
            } else {
                impressionTracker.stopTracking();
            }
        }
    }

    public void ae() {
        ImpressionTracker impressionTracker = this.ai;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void af(com.xunmeng.pinduoduo.amui.popupwindow.a aVar) {
        SubjectsFragment subjectsFragment = this.s;
        if (subjectsFragment != null && subjectsFragment.isAdded()) {
            aVar.u();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.ao.getSearchBoxContainer()) {
            com.xunmeng.pinduoduo.app_subjects.searchbar.a.f(this.u, this.s);
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c;
        String str = message0.name;
        if (l.i(str) == -633459663 && l.R(str, "PDDUpdateNavigationBarNotification")) {
            c = 0;
        } else {
            c = 65535;
        }
        if (c == 0 && aa() && this.C != null) {
            int optInt = message0.payload.optInt("type", 0);
            this.z = optInt;
            aC(optInt);
        }
    }

    public a(SubjectsFragment subjectsFragment, a_1 a_1Var, String str) {
        this.s = subjectsFragment;
        this.x = a_1Var;
        this.am = str;
        this.D = com.xunmeng.pinduoduo.app_subjects.ui.a.a.a(a_1Var.q);
    }

    private int aH(String str, int i) {
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return i;
        }
    }

    private View as(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c074d, viewGroup, false);
        this.r = inflate;
        View findViewById = inflate.findViewById(R.id.pdd_res_0x7f090c47);
        if (findViewById != null) {
            if (this.D) {
                l.T(findViewById, 0);
            } else {
                l.T(findViewById, 8);
            }
        }
        if (com.xunmeng.pinduoduo.app_subjects.splash.c.a()) {
            this.t = ScreenUtil.getStatusBarHeight(this.s.getActivity());
        }
        this.ao = (SceneGroupSearchEntranceLayout) inflate.findViewById(R.id.pdd_res_0x7f090ff4);
        this.f7925a = (BrandFrameLayout) inflate.findViewById(R.id.pdd_res_0x7f0902a6);
        ViewGroup viewGroup2 = (ViewGroup) inflate.findViewById(R.id.pdd_res_0x7f0902ae);
        this.d = viewGroup2;
        viewGroup2.addOnLayoutChangeListener(this.ap);
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate.findViewById(R.id.pdd_res_0x7f0902af);
        this.j = constraintLayout;
        constraintLayout.setBackgroundColor(0);
        this.e = (ViewGroup) inflate.findViewById(R.id.pdd_res_0x7f0902a8);
        this.k = (ViewGroup) inflate.findViewById(R.id.pdd_res_0x7f0902a7);
        GeneralTabBar generalTabBar = (GeneralTabBar) inflate.findViewById(R.id.pdd_res_0x7f091615);
        this.f = generalTabBar;
        generalTabBar.setDividerView(inflate.findViewById(R.id.pdd_res_0x7f0902aa));
        SubjectsViewPager subjectsViewPager = (SubjectsViewPager) inflate.findViewById(R.id.pdd_res_0x7f091127);
        this.q = subjectsViewPager;
        this.s.n(subjectsViewPager);
        this.f.f(this.q);
        this.l = (TextView) inflate.findViewById(R.id.tv_title);
        this.aj = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090b00);
        this.m = inflate.findViewById(R.id.pdd_res_0x7f090f41);
        this.n = (IconView) inflate.findViewById(R.id.pdd_res_0x7f090c02);
        this.al = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f091096);
        this.o = inflate.findViewById(R.id.pdd_res_0x7f090dd7);
        IconView iconView = (IconView) inflate.findViewById(R.id.pdd_res_0x7f090afc);
        this.p = iconView;
        iconView.setVisibility(0);
        this.o.setOnClickListener(this.s);
        SubjectsFragment subjectsFragment = this.s;
        if (subjectsFragment != null && subjectsFragment.d()) {
            l.T(this.o, 8);
        }
        at(inflate);
        return inflate;
    }

    private void az(View view, String str, int i, String str2, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str3 = "scene_group" + this.x.q;
        if (!this.ah.g(str3)) {
            int i2 = -1;
            try {
                i2 = Color.parseColor(str2);
            } catch (Exception unused) {
            }
            com.xunmeng.pinduoduo.amui.popupwindow.b bVar = new com.xunmeng.pinduoduo.amui.popupwindow.b(view);
            com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.amui.popupwindow.SimpleTextPopupWindow");
            final com.xunmeng.pinduoduo.amui.popupwindow.a s = bVar.J(12, 5, 12, 6).G(17).D(str).F(i).E(i2).e(h.a("#CC000000")).g(4).o(272).i(257).j(-20).q(6).h(4).s(false);
            SubjectsFragment subjectsFragment = this.s;
            if (subjectsFragment != null && subjectsFragment.isAdded()) {
                s.t();
            }
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Subjects, "SceneGroupUIController#showViewBottomTips", new Runnable(this, s) { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group.c

                /* renamed from: a  reason: collision with root package name */
                private final a f7933a;
                private final com.xunmeng.pinduoduo.amui.popupwindow.a b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7933a.af(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7933a = this;
                    this.b = s;
                }
            }, j);
            this.ah.putBoolean(str3, true);
        }
    }

    public View E(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View as = as(layoutInflater, viewGroup);
        this.r = as;
        return as;
    }

    public void N(int i) {
        if (aa() && this.C != null) {
            this.z = 0;
            com.xunmeng.pinduoduo.interfaces.l T = T();
            if (T != null) {
                this.C.e(T.D());
                return;
            }
            this.C.e(0);
        }
    }

    public com.xunmeng.pinduoduo.interfaces.l T() {
        return U(M());
    }

    public boolean X() {
        return this.w;
    }

    public SceneGroupSearchEntranceLayout ab() {
        return this.ao;
    }
}
