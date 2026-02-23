package com.xunmeng.pinduoduo.ui_home_activity.widget.tab;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.IEvent;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.hybrid.module.AMNotification;
import com.bumptech.glide.load.resource.bitmap.j;
import com.bumptech.glide.request.target.Target;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.pushsdk.a;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_default_home.e.i;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.diskcache.f;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.home.api.IHome;
import com.xunmeng.pinduoduo.home.base.entity.HomeBottomTab;
import com.xunmeng.pinduoduo.home.base.entity.HomeTabList;
import com.xunmeng.pinduoduo.home.base.interfaces.IHomeBiz;
import com.xunmeng.pinduoduo.home.base.skin.SkinConfig;
import com.xunmeng.pinduoduo.home.base.skin.SkinUtil;
import com.xunmeng.pinduoduo.home.base.util.d;
import com.xunmeng.pinduoduo.home.base.util.e;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.activity.HomeActivity;
import com.xunmeng.pinduoduo.ui_home_activity.b.c;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.pinduoduo.util_home_activity.HomeActivityUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* loaded from: classes6.dex */
public class PddTabView extends LinearLayout implements i {
    private static Boolean N;
    private int A;
    private int B;
    private Drawable C;
    private Map<String, Bitmap> D;
    private Map<String, View> E;
    private float F;
    private View G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private c L;
    private View.OnClickListener M;
    private AnimatorSet O;
    private AnimatorSet P;
    private int Q;
    private int R;
    private String S;
    private String T;

    /* renamed from: a  reason: collision with root package name */
    protected PddHandler f25120a;
    private final int e;
    private final int f;
    private final int g;
    private final ColorDrawable h;
    private int i;
    private int j;
    private Context k;
    private List<HomeBottomTab> l;
    private a_1 m;
    private int n;
    private int o;
    private Drawable p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;

    /* loaded from: classes6.dex */
    public interface a_1 {
        void a(int i);

        void b(int i);
    }

    public PddTabView(Context context) {
        this(context, null);
    }

    public PddTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private TabIconUrl a(HomeBottomTab homeBottomTab, boolean z) {
        String str;
        String str2 = null;
        if (homeBottomTab == null) {
            return null;
        }
        if (this.H) {
            str = HomeDataManager.getSelectedModeImageUrl(c(this.n), homeBottomTab.group);
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (z) {
                str = homeBottomTab.image_selected;
            } else {
                str = homeBottomTab.image;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String c = d.c(str);
        if (!TextUtils.isEmpty(c)) {
            str = c;
        }
        if (this.K && !this.H) {
            if (z) {
                str2 = homeBottomTab.gif_image_selected;
            } else if (homeBottomTab.shouldShowGifImage()) {
                str2 = homeBottomTab.gif_image;
            }
        }
        return new TabIconUrl(str, str2);
    }

    private int d(int i) {
        for (int i2 = 0; i2 < l.u(this.l); i2++) {
            HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(this.l, i2);
            if (homeBottomTab != null && homeBottomTab.group == i) {
                return i2;
            }
        }
        return -1;
    }

    public void a(HomeTabList homeTabList, int i) {
        a(homeTabList, i, false);
    }

    public void a(HomeTabList homeTabList, int i, boolean z) {
        a(homeTabList, i, z, true);
    }

    public void d() {
        this.K = true;
        b();
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, IEvent iEvent) {
        HomeBottomTab homeBottomTab;
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_section", "app_tab_list");
        hashMap.putAll(e(i));
        if (i >= 0 && i < l.u(this.l) && (homeBottomTab = (HomeBottomTab) l.y(this.l, i)) != null) {
            Map<String, String> extMap = homeBottomTab.getExtMap();
            if (extMap != null) {
                hashMap.putAll(extMap);
            }
            Map<String, String> bottomTabExtMap = IHome.d.f16338a.getBottomTabExtMap(HomeActivityUtil.getUrlPath(homeBottomTab.link));
            if (bottomTabExtMap != null) {
                hashMap.putAll(bottomTabExtMap);
            }
        }
        NewEventTrackerUtils.trackEvent(this.k, iEvent, hashMap);
    }

    private void a(int i, HomeBottomTab homeBottomTab, View view, boolean z) {
        if (homeBottomTab != null && view != null) {
            ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f09022d);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f090233);
            boolean z2 = false;
            if (homeBottomTab.style == 1) {
                textView.setVisibility(8);
                l.O(textView, homeBottomTab.title);
            } else {
                String str = homeBottomTab.title;
                textView.setVisibility(0);
                l.O(textView, str);
            }
            c(view);
            if (i == this.n) {
                textView.setTextColor(this.u);
            } else {
                textView.setTextColor(this.t);
            }
            if (i == this.n) {
                z2 = true;
            }
            a(imageView, homeBottomTab, z2, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Drawable drawable, int i, int i2) {
        if (i > 0 && i2 > 0) {
            if (drawable == null) {
                PLog.logE(a.d, "\u0005\u00075uZ", "0");
                return;
            }
            float f = (this.f * 1.0f) / i;
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable});
            int i3 = this.g;
            int i4 = this.e;
            layerDrawable.setLayerInset(0, 0, i3 - i4, 0, i4 - ((int) (i2 * f)));
            SkinUtil.setBackgroundDrawableCompat(this, layerDrawable);
            return;
        }
        PLog.logE("PddHome.PDDTabView", "setBackgroundDrawableCompat imageWidth=" + i + ", imageHeight=" + i2, "0");
    }

    private void a(ImageView imageView, int i) {
        if (imageView == null) {
            return;
        }
        ViewParent parent = imageView.getParent();
        if (!(parent instanceof TabRelativeLayout)) {
            return;
        }
        TabRelativeLayout tabRelativeLayout = (TabRelativeLayout) parent;
        ViewGroup.LayoutParams layoutParams = tabRelativeLayout.getLayoutParams();
        int i2 = i + this.j;
        int i3 = this.i;
        if (i2 >= i3) {
            layoutParams.height = -1;
        } else {
            layoutParams.height = i3;
        }
        tabRelativeLayout.setLayoutParams(layoutParams);
    }

    private void a(ImageView imageView, TextView textView) {
        if (imageView != null && textView != null) {
            if (imageView.getVisibility() == 0) {
                imageView.setImageDrawable(this.p);
            }
            if (textView.getVisibility() == 0) {
                textView.setBackgroundDrawable(getBadgeBackground());
                textView.setTextColor(this.s);
            }
        }
    }

    private void a(ImageView imageView, HomeBottomTab homeBottomTab, boolean z, boolean z2) {
        if (homeBottomTab == null || !x.a(getContext())) {
            return;
        }
        if (imageView == null) {
            PLog.logE(a.d, "\u0005\u00075ti", "0");
            return;
        }
        TabIconUrl a2 = a(homeBottomTab, z);
        if (a2 != null && a2.isValid()) {
            final String imageUrl = a2.getImageUrl();
            if (TextUtils.isEmpty(imageUrl)) {
                PLog.logE(a.d, "\u0005\u00075tk", "0");
                return;
            }
            imageView.setTag(imageView.getId(), a2);
            int e = d.e();
            int f = d.f();
            if (l.h(this.D, imageUrl) != null) {
                a(imageView, (Bitmap) l.h(this.D, imageUrl));
                b(imageView, null, a2.getGifUrl(), homeBottomTab);
                return;
            } else if (imageUrl.startsWith("http")) {
                if (z2) {
                    Runnable runnable = new Runnable(imageUrl) { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView$$Lambda$1
                        private final String arg$1;

                        @Override // java.lang.Runnable
                        public void run() {
                            GlideUtils.with(NewBaseApplication.getContext()).load(this.arg$1).cacheConfig(f.f()).ignoreComponentPackage().childThreadPreload().preload();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.arg$1 = imageUrl;
                        }
                    };
                    if (a()) {
                        ThreadPool.getInstance().ioTask(ThreadBiz.Home, "PddTabView#loadImage", runnable);
                        return;
                    } else {
                        runnable.run();
                        return;
                    }
                }
                b(imageView, imageUrl, a2.getGifUrl(), homeBottomTab);
                return;
            } else {
                int a3 = b.a(imageUrl);
                if (a3 > 0) {
                    Object tag = imageView.getTag(imageView.getId());
                    if ((tag instanceof TabIconUrl) && ((TabIconUrl) tag).containsUrl(imageUrl)) {
                        imageView.setImageResource(a3);
                        a(imageView, e, f);
                    }
                    b(imageView, null, a2.getGifUrl(), homeBottomTab);
                    return;
                }
                a(imageView, imageUrl, imageUrl);
                return;
            }
        }
        PLog.logE(a.d, "\u0005\u00075tj", "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ICommonCallBack iCommonCallBack, int i, String str, Object obj) {
        if (iCommonCallBack != null && !TextUtils.isEmpty(str)) {
            try {
                iCommonCallBack.invoke(i, new JSONObject().put(str, obj));
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    private void a(SkinConfig skinConfig) {
        String str;
        this.Q = this.u;
        this.R = this.t;
        String str2 = null;
        if (skinConfig != null) {
            str = skinConfig.getBackgroundColorStr();
        } else {
            str = null;
        }
        this.S = str;
        if (skinConfig != null) {
            str2 = skinConfig.getBackgroundImageUrl();
        }
        this.T = str2;
    }

    private void a(boolean z, HomeBottomTab homeBottomTab, View view) {
        if (view != null && homeBottomTab != null) {
            ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f09022d);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f090233);
            textView.setSelected(z);
            if (z) {
                textView.setTextColor(this.u);
            } else {
                textView.setTextColor(this.t);
            }
            a(imageView, homeBottomTab, z, false);
            if (z) {
                b(view);
            }
        }
    }

    public static boolean a() {
        if (N == null) {
            N = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_iotask_preload_image_6840", false));
        }
        return p.g(N);
    }

    private boolean a(Canvas canvas, Paint paint) {
        if (TextUtils.isEmpty(this.T)) {
            return false;
        }
        try {
            Object fetch = GlideUtils.with(this.k).load(this.T).asBitmap().fetch(Integer.MIN_VALUE, Integer.MIN_VALUE);
            if (fetch instanceof Bitmap) {
                Bitmap bitmap = (Bitmap) fetch;
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width > 0 && height > 0) {
                    canvas.drawBitmap(bitmap, new Rect(0, 0, width, (int) (this.e / ((ScreenUtil.getDisplayWidthV2(this.k) * 1.0f) / width))), new Rect(0, 0, ScreenUtil.getDisplayWidthV2(this.k), this.e), paint);
                    return true;
                }
                PLog.logE("PddHome.PDDTabView", "imageWidth=" + width + ", imageHeight=" + height, "0");
                return false;
            }
        } catch (InterruptedException e) {
            ThrowableExtension.printStackTrace(e);
        } catch (ExecutionException e2) {
            ThrowableExtension.printStackTrace(e2);
        }
        return false;
    }

    private void b(View view) {
        if (view instanceof TabRelativeLayout) {
            ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f09022e);
            if (imageView.getVisibility() == 0) {
                PLog.logI(a.d, "\u0005\u00075ue", "0");
                l.U(imageView, 8);
                ((TabRelativeLayout) view).setBadgeNum(-1);
            }
        }
    }

    private int c(int i) {
        if (l.u(this.l) > 0 && i >= 0 && i < l.u(this.l)) {
            return ((HomeBottomTab) l.y(this.l, i)).group;
        }
        return -1;
    }

    private Map<String, String> e(int i) {
        HashMap hashMap = new HashMap();
        int childCount = getChildCount();
        if (i >= 0 && i < childCount) {
            View childAt = getChildAt(i);
            if (childAt instanceof TabRelativeLayout) {
                return ((TabRelativeLayout) childAt).getTrackInfo();
            }
            return hashMap;
        }
        return hashMap;
    }

    private void f() {
        View view = this.G;
        if (view != null) {
            view.setBackgroundColor(this.v);
        }
    }

    private void g() {
        int i;
        if (this.G == null) {
            PLog.logI(a.d, "\u0005\u00075vd", "0");
            return;
        }
        if (getHeight() > 0) {
            i = getHeight();
        } else {
            i = this.g;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.G, "translationY", i + 1, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "translationY", i, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.O = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
    }

    private Drawable getBadgeBackground() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(ScreenUtil.dip2px(10.0f));
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(ScreenUtil.dip2px(1.0f), this.q);
        gradientDrawable.setColor(this.r);
        return gradientDrawable;
    }

    private void h() {
        int i;
        if (this.G == null) {
            PLog.logI(a.d, "\u0005\u00075vz", "0");
            return;
        }
        if (getHeight() > 0) {
            i = getHeight();
        } else {
            i = this.g;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.G, "translationY", 0.0f, i + 1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "translationY", 0.0f, i);
        AnimatorSet animatorSet = new AnimatorSet();
        this.P = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
    }

    private void i() {
        c cVar = this.L;
        if (cVar != null) {
            cVar.a(this.l);
        }
    }

    public void a(int i) {
        View childAt;
        boolean z;
        PLog.logI("PddHome.PDDTabView", "notifyTabImage position = " + i, "0");
        int childCount = getChildCount();
        if (i < 0 || i >= childCount || (childAt = getChildAt(i)) == null) {
            return;
        }
        ImageView imageView = (ImageView) childAt.findViewById(R.id.pdd_res_0x7f09022d);
        HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(this.l, i);
        if (i == this.n) {
            z = true;
        } else {
            z = false;
        }
        a(imageView, homeBottomTab, z, false);
    }

    public void a(int i, HomeTabList homeTabList, boolean z) {
        if (this.n == i && !com.xunmeng.pinduoduo.util_home_activity.c.f()) {
            PLog.logE("PddHome.PDDTabView", "setChosenTabBackground curPosition == pos ==" + i, "0");
            return;
        }
        this.o = this.n;
        this.n = i;
        if (i >= 0 && i < l.u(this.l)) {
            a(homeTabList, z);
            int i2 = this.o;
            if (i2 != -1) {
                a(false, (HomeBottomTab) l.y(this.l, i2), getChildAt(this.o));
            }
            PLog.logI("PddHome.PDDTabView", "setChosenTabView curPosition == " + i + ", prePosition = " + this.o, "0");
            a(true, (HomeBottomTab) l.y(this.l, i), getChildAt(i));
            return;
        }
        PLog.logE("PddHome.PDDTabView", "setChosenTabBackground pos out of bounds: " + i, "0");
    }

    public void a(long j, ICommonCallBack iCommonCallBack, com.xunmeng.pinduoduo.home.api.c cVar) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.O;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            PLog.logI(a.d, "\u0005\u00075vN", "0");
            a(iCommonCallBack, 62003, "reason", "showAnimatorSet is running");
        } else if (c() && ((animatorSet = this.P) == null || !animatorSet.isRunning())) {
            PLog.logI(a.d, "\u0005\u00075w9", "0");
            a(iCommonCallBack, 62002, "reason", "tabBar is showing");
        } else if (this.G == null) {
            PLog.logI(a.d, "\u0005\u00075wa", "0");
            a(iCommonCallBack, 60000, "reason", "dividerView is null");
        } else {
            PLog.logI(a.d, "\u0005\u00075wb", "0");
            AnimatorSet animatorSet3 = this.P;
            if (animatorSet3 != null && animatorSet3.isRunning()) {
                this.P.cancel();
            }
            l.T(this.G, 0);
            setVisibility(0);
            if (this.O == null) {
                g();
            }
            AnimatorSet animatorSet4 = this.O;
            if (animatorSet4 != null) {
                a(animatorSet4, (ICommonCallBack<JSONObject>) iCommonCallBack, true, j, cVar);
            }
        }
    }

    public void a(View view) {
        this.G = view;
        f();
    }

    public void a(HomeTabList homeTabList, int i, boolean z, boolean z2) {
        this.E.clear();
        if (l.u(this.l) > 0) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount && i2 < l.u(this.l); i2++) {
                l.I(this.E, ((HomeBottomTab) l.y(this.l, i2)).link, getChildAt(i2));
            }
        }
        if (homeTabList.bottom_tabs != null) {
            this.l.clear();
            this.l.addAll(homeTabList.bottom_tabs);
        }
        removeAllViews();
        a(homeTabList.bottom_skin, false);
        setGrayMode(homeTabList.isGrayMode());
        int u = l.u(this.l);
        for (int i3 = 0; i3 < u; i3++) {
            HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(this.l, i3);
            TabRelativeLayout tabRelativeLayout = (TabRelativeLayout) l.h(this.E, homeBottomTab.link);
            if (tabRelativeLayout == null) {
                tabRelativeLayout = new TabRelativeLayout(this.k);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, this.i);
            layoutParams.weight = 1.0f;
            tabRelativeLayout.setLayoutParams(layoutParams);
            ImageView imageView = (ImageView) tabRelativeLayout.findViewById(R.id.pdd_res_0x7f09022d);
            if (imageView != null) {
                imageView.setTag(R.id.pdd_res_0x7f091126, homeBottomTab.getPageElSN());
            }
            a(i3, homeBottomTab, tabRelativeLayout, z);
            tabRelativeLayout.setOnClickListener(this.M);
            tabRelativeLayout.setTag(tabRelativeLayout.getId(), Integer.valueOf(i3));
            tabRelativeLayout.setTag(Integer.valueOf(homeBottomTab.group));
            addView(tabRelativeLayout, i3);
        }
        a((i < 0 || i >= u) ? 0 : 0, homeTabList, z2);
        this.E.clear();
    }

    public void a(HomeTabList homeTabList, HomeTabList homeTabList2, boolean z, int i, boolean z2) {
        if (z) {
            a(homeTabList2, i, false, z2);
        } else {
            boolean o = e.o(homeTabList, homeTabList2);
            boolean updateSelectedBottomSkinMap = HomeDataManager.updateSelectedBottomSkinMap(homeTabList2);
            PLog.logI("PddHome.PDDTabView", "onUpdateData bottom_tab_skin_changed =" + o + ", selectedBottomSkinChange = " + updateSelectedBottomSkinMap, "0");
            if (o || updateSelectedBottomSkinMap) {
                if (homeTabList2.bottom_tabs != null) {
                    setTabs(homeTabList2.bottom_tabs);
                }
                if (com.xunmeng.pinduoduo.home.base.util.c.b() && updateSelectedBottomSkinMap) {
                    a(homeTabList2, true);
                }
                a(homeTabList2);
            }
        }
        setGrayMode(homeTabList2.isGrayMode());
        i();
    }

    public void a(HomeTabList homeTabList, boolean z) {
        SkinConfig skinConfig;
        PLog.logI("PddHome.PDDTabView", "changeBottomSkin, applySelectedBottomSkin = " + z + ", mSelectedBottomSkinMode = " + this.H, "0");
        SkinConfig selectedTabSkinByGroup = HomeDataManager.getSelectedTabSkinByGroup(c(this.n));
        if (z && selectedTabSkinByGroup != null) {
            this.H = true;
            a(selectedTabSkinByGroup, true);
        } else if (this.H) {
            this.H = false;
            if (homeTabList != null) {
                skinConfig = homeTabList.bottom_skin;
            } else {
                skinConfig = null;
            }
            a(skinConfig, true);
        }
    }

    public void b(long j, ICommonCallBack iCommonCallBack, com.xunmeng.pinduoduo.home.api.c cVar) {
        AnimatorSet animatorSet = this.P;
        if (animatorSet != null && animatorSet.isRunning()) {
            PLog.logI(a.d, "\u0005\u00075wo", "0");
            a(iCommonCallBack, 62003, "reason", "hideAnimator is Running");
        } else if (!c()) {
            PLog.logI(a.d, "\u0005\u00075wK", "0");
            a(iCommonCallBack, 62002, "reason", "tabBar already hidden");
        } else if (this.G == null) {
            PLog.logI(a.d, "\u0005\u00075wL", "0");
            a(iCommonCallBack, 60000, "reason", "dividerView is null");
        } else {
            PLog.logI(a.d, "\u0005\u00075wM", "0");
            AnimatorSet animatorSet2 = this.O;
            if (animatorSet2 != null && animatorSet2.isRunning()) {
                this.O.cancel();
            }
            if (this.P == null) {
                h();
            }
            AnimatorSet animatorSet3 = this.P;
            if (animatorSet3 != null) {
                a(animatorSet3, (ICommonCallBack<JSONObject>) iCommonCallBack, false, j, cVar);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.e.i
    public Rect getRect() {
        Rect rect = new Rect();
        rect.left = getLeft();
        rect.top = getTop();
        rect.right = rect.left + getWidth();
        rect.bottom = rect.top + getHeight();
        return rect;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$decodeBitmap$2$PddTabView(String str, Bitmap bitmap, ImageView imageView) {
        PLog.logI("PddHome.PDDTabView", "decodeBitmap " + str + ", bitmap = " + bitmap, "0");
        if (bitmap != null) {
            l.I(this.D, str, bitmap);
            Object tag = imageView.getTag(imageView.getId());
            if ((tag instanceof String) && TextUtils.equals((String) tag, str)) {
                a(imageView, bitmap);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$0$PddTabView(Message message) {
        if (message.what == 0) {
            int i = message.arg1;
            a_1 a_1Var = this.m;
            if (a_1Var != null) {
                a_1Var.a(i);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        if (!this.I) {
            this.I = true;
            PLog.logI(a.d, "\u0005\u00075wZ", "0");
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Home).postAtFrontOfQueue("PddTabView#onDraw", PddTabView$$Lambda$5.$instance);
        }
        super.onDraw(canvas);
    }

    public void setTabs(List<HomeBottomTab> list) {
        this.l.clear();
        this.l.addAll(list);
    }

    public PddTabView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = (int) (getResources().getDimension(R.dimen.pdd_res_0x7f0800fc) + 0.5f);
        this.j = ScreenUtil.dip2px(19.0f);
        this.l = new CopyOnWriteArrayList();
        this.m = null;
        this.n = -1;
        this.o = -1;
        this.D = new HashMap();
        this.E = new HashMap();
        this.F = ScreenUtil.getDisplayDensity();
        this.K = false;
        this.f25120a = ThreadPool.getInstance().newMainHandler(ThreadBiz.Home, new PddHandler.b(this) { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView$$Lambda$0
            private final PddTabView arg$1;

            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                this.arg$1.lambda$new$0$PddTabView(message);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
            }
        });
        this.M = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HomeBottomTab homeBottomTab;
                Object tag = view.getTag(view.getId());
                if (tag instanceof Integer) {
                    int b = p.b((Integer) tag);
                    if (((HomeActivity) PddTabView.this.getContext()).q() != b) {
                        if (PddTabView.this.f25120a.hasMessages(0)) {
                            PddTabView.this.f25120a.removeMessages(0);
                        }
                        PddTabView.this.a(b, EventStat.Event.HOMEPAGE_FOOTER);
                        if (b >= 0 && b < l.u(PddTabView.this.l) && (homeBottomTab = (HomeBottomTab) l.y(PddTabView.this.l, b)) != null) {
                            homeBottomTab.markClickTime();
                        }
                        if (PddTabView.this.m != null) {
                            PddTabView.this.m.a(b);
                        }
                    } else if (PddTabView.this.f25120a.hasMessages(0)) {
                        PddTabView.this.f25120a.removeMessages(0);
                        PddTabView.this.a(b, EventStat.Event.HOMEPAGE_TAB_DBCLICK);
                        if (PddTabView.this.m != null) {
                            PddTabView.this.m.b(b);
                        }
                    } else {
                        Message obtain = Message.obtain();
                        obtain.what = 0;
                        obtain.arg1 = b;
                        PddTabView.this.f25120a.sendMessageDelayed("PddTabView#onClick", obtain, 300L);
                    }
                }
            }
        };
        this.k = context;
        setOrientation(0);
        setClipChildren(false);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setGravity(80);
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.pdd_res_0x7f0705b0);
        this.C = drawable;
        this.p = drawable;
        int color = getContext().getResources().getColor(R.color.pdd_res_0x7f060351);
        this.e = (int) (getResources().getDimension(R.dimen.pdd_res_0x7f0800fc) + 0.5f);
        this.g = (int) (getResources().getDimension(R.dimen.pdd_res_0x7f0800fd) + 0.5f);
        this.f = ScreenUtil.getDisplayWidth(getContext());
        this.B = color;
        this.r = color;
        this.z = -1;
        this.s = -1;
        this.A = -1;
        this.q = -1;
        int a2 = h.a("#666666");
        this.w = a2;
        this.t = a2;
        this.x = color;
        this.u = color;
        this.h = new ColorDrawable(-1);
        this.y = -2039584;
        this.L = new c(this);
    }

    private void a(final AnimatorSet animatorSet, final ICommonCallBack<JSONObject> iCommonCallBack, final boolean z, long j, final com.xunmeng.pinduoduo.home.api.c cVar) {
        if (animatorSet.getListeners() != null) {
            animatorSet.getListeners().clear();
        }
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                PLog.logI("PddHome.PDDTabView", "onAnimationCancel, showAnimator = " + z, "0");
                com.xunmeng.pinduoduo.home.api.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.a(animator);
                }
                PddTabView.this.a(iCommonCallBack, 62004, "reason", "The animation is canceled");
                if (animatorSet.getListeners() != null) {
                    animatorSet.getListeners().clear();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                PLog.logI("PddHome.PDDTabView", "onAnimationEnd, showAnimator = " + z, "0");
                HashMap hashMap = new HashMap(1);
                if (z) {
                    l.I(hashMap, "isHidden", "0");
                    AMNotification.get().broadcast("msg_bottom_tab_status_did_change", new JSONObject(hashMap));
                } else {
                    l.I(hashMap, "isHidden", "1");
                    AMNotification.get().broadcast("msg_bottom_tab_status_did_change", new JSONObject(hashMap));
                    if (PddTabView.this.G != null) {
                        l.T(PddTabView.this.G, 8);
                    }
                    PddTabView.this.setVisibility(8);
                }
                com.xunmeng.pinduoduo.home.api.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.b(animator);
                }
                PddTabView.this.a(iCommonCallBack, 0, "finish", (Object) true);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                PLog.logI("PddHome.PDDTabView", "onAnimationStart, showAnimator = " + z, "0");
                com.xunmeng.pinduoduo.home.api.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.c(animator);
                }
            }
        });
        if (j < 0) {
            j = 0;
        }
        animatorSet.setDuration(j);
        animatorSet.start();
    }

    private void a(ImageView imageView, int i, int i2) {
        int i3 = imageView.getLayoutParams().width;
        int i4 = imageView.getLayoutParams().height;
        if (i != i3 || i2 != i4) {
            imageView.getLayoutParams().width = i;
            imageView.getLayoutParams().height = i2;
            imageView.requestLayout();
        }
        a(imageView, i2);
    }

    private void a(ImageView imageView, Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = this.F;
        a(imageView, (int) ((width * f) / 3.0f), (int) ((height * f) / 3.0f));
        imageView.setImageBitmap(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ImageView imageView, com.bumptech.glide.load.resource.a.b bVar, String str) {
        int intrinsicWidth = bVar.getIntrinsicWidth();
        int intrinsicHeight = bVar.getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            float f = this.F;
            a(imageView, (int) ((intrinsicWidth * f) / 3.0f), (int) ((intrinsicHeight * f) / 3.0f));
        } else {
            PLog.logW("PddHome.PDDTabView", "bindDrawable invalid width = " + intrinsicWidth + ", invalid height = " + intrinsicHeight, "0");
        }
        imageView.setImageDrawable(bVar);
        if (bVar instanceof j) {
            Bitmap c = ((j) bVar).c();
            if (c != null) {
                l.I(this.D, str, c);
            }
        } else if (bVar instanceof com.bumptech.glide.load.resource.c.c) {
            PLog.logI(a.d, "\u0005\u00075ty", "0");
            bVar.start();
        }
    }

    private void a(final ImageView imageView, final String str, final String str2) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Home, "PddTabView#decodeBitmap", new Runnable(this, str2, str, imageView) { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView$$Lambda$2
            private final PddTabView arg$1;
            private final String arg$2;
            private final String arg$3;
            private final ImageView arg$4;

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$decodeBitmap$3$PddTabView(this.arg$2, this.arg$3, this.arg$4);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = str2;
                this.arg$3 = str;
                this.arg$4 = imageView;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void lambda$glideLoadImageAndGifEnsureUIThread$4$PddTabView(final ImageView imageView, String str, String str2, final HomeBottomTab homeBottomTab) {
        final String str3;
        GlideUtils.c cVar;
        if (!TextUtils.isEmpty(str2)) {
            str3 = str2;
        } else {
            str3 = str;
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            cVar = GlideUtils.c.a(NewBaseApplication.getContext(), str).cacheConfig(f.f());
        } else {
            cVar = null;
        }
        GlideUtils.with(NewBaseApplication.getContext()).load(str3).cacheConfig(f.f()).ignoreComponentPackage().thumbnail(cVar).pageSn(10002L).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView.2
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                String str4;
                if (obj != null) {
                    str4 = obj.toString();
                } else {
                    str4 = str3;
                }
                PLog.logE("PddHome.PDDTabView", "glideLoadImageAndGif " + str4 + " load failed", "0");
                com.xunmeng.pinduoduo.home.base.util.b.b("tab_img_load_fail", str4);
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                String str4;
                String str5;
                StringBuilder sb = new StringBuilder();
                sb.append("glideLoadImageAndGif ");
                if (obj2 != null) {
                    str4 = obj2.toString();
                } else {
                    str4 = str3;
                }
                sb.append(str4);
                sb.append(" onResourceReady");
                PLog.logD("PddHome.PDDTabView", sb.toString(), "0");
                if (obj instanceof com.bumptech.glide.load.resource.a.b) {
                    if (obj2 instanceof String) {
                        str5 = (String) obj2;
                    } else {
                        str5 = a.d;
                    }
                    ImageView imageView2 = imageView;
                    Object tag = imageView2.getTag(imageView2.getId());
                    if ((tag instanceof TabIconUrl) && ((TabIconUrl) tag).containsUrl(str5)) {
                        PddTabView.this.a(imageView, (com.bumptech.glide.load.resource.a.b) obj, str5);
                        if ((obj instanceof com.bumptech.glide.load.resource.c.c) && PddTabView.this.L != null && homeBottomTab != null) {
                            PddTabView.this.L.b(homeBottomTab.group, homeBottomTab);
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
        }).into(new EmptyTarget());
    }

    private void a(SkinConfig skinConfig, Drawable drawable) {
        setTag(R.id.pdd_res_0x7f090234, null);
        if (skinConfig != null) {
            String backgroundColorStr = skinConfig.getBackgroundColorStr();
            final String backgroundImageUrl = skinConfig.getBackgroundImageUrl();
            if (TextUtils.isEmpty(backgroundColorStr) && TextUtils.isEmpty(backgroundImageUrl)) {
                a(drawable, this.f, this.e);
                return;
            }
            a(new ColorDrawable(h.a(backgroundColorStr)), this.f, this.e);
            if (!TextUtils.isEmpty(backgroundImageUrl)) {
                setTag(R.id.pdd_res_0x7f090234, backgroundImageUrl);
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    lambda$applyBackground$5$PddTabView(backgroundImageUrl);
                    return;
                } else {
                    this.f25120a.post("PddTabView#applyBackground", new Runnable(this, backgroundImageUrl) { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView$$Lambda$4
                        private final PddTabView arg$1;
                        private final String arg$2;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.arg$1.lambda$applyBackground$5$PddTabView(this.arg$2);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.arg$1 = this;
                            this.arg$2 = backgroundImageUrl;
                        }
                    });
                    return;
                }
            }
            return;
        }
        a(drawable, this.f, this.e);
    }

    private void a(SkinConfig skinConfig, boolean z) {
        boolean z2;
        if (!x.a(getContext())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("applySkinConfig, skinConfig is null ? ");
        if (skinConfig == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", refreshTabs =");
        sb.append(z);
        sb.append(", mSelectedBottomSkinMode = ");
        sb.append(this.H);
        PLog.logI("PddHome.PDDTabView", sb.toString(), "0");
        if (skinConfig != null) {
            this.u = skinConfig.getSelectedTextColor(this.x);
            this.t = skinConfig.getNormalTextColor(this.w);
            Drawable redDotDrawable = skinConfig.getRedDotDrawable();
            if (redDotDrawable != null) {
                this.p = redDotDrawable;
            } else {
                this.p = this.C;
            }
            this.q = skinConfig.getBadgeBorderColor(this.A);
            this.r = skinConfig.getBadgeBackgroundColor(this.B);
            this.s = skinConfig.getBadgeTextColor(this.z);
            this.v = skinConfig.getDividerColor(this.y);
        } else {
            this.u = this.x;
            this.t = this.w;
            this.p = this.C;
            this.q = this.A;
            this.r = this.B;
            this.s = this.z;
            this.v = this.y;
        }
        a(skinConfig, this.h);
        if (z && getChildCount() > 0) {
            e();
        }
        f();
        if (com.xunmeng.pinduoduo.home.base.util.a.a()) {
            int i = this.n;
            if (i == -1 || c(i) == 0) {
                a(skinConfig);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void lambda$applyBackground$5$PddTabView(final String str) {
        if (TextUtils.isEmpty(str)) {
            PLog.logE(a.d, "\u0005\u00075uB", "0");
        } else {
            GlideUtils.with(getContext()).load(str).ignoreComponentPackage().into(new com.bumptech.glide.request.target.h<Drawable>() { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView.3
                @Override // com.bumptech.glide.request.target.Target
                /* renamed from: a */
                public void onResourceReady(Drawable drawable, com.bumptech.glide.request.a.e<? super Drawable> eVar) {
                    Object tag = PddTabView.this.getTag(R.id.pdd_res_0x7f090234);
                    if ((tag instanceof String) && TextUtils.equals(str, (String) tag)) {
                        int intrinsicWidth = drawable.getIntrinsicWidth();
                        int intrinsicHeight = drawable.getIntrinsicHeight();
                        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                            PddTabView.this.a(drawable, intrinsicWidth, intrinsicHeight);
                            return;
                        }
                        PLog.logE("SkinUtil", "imageWidth=" + intrinsicWidth + ", imageHeight=" + intrinsicHeight, "0");
                    }
                }
            });
        }
    }

    private void b(final ImageView imageView, final String str, final String str2, final HomeBottomTab homeBottomTab) {
        if (getContext() == null) {
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            lambda$glideLoadImageAndGifEnsureUIThread$4$PddTabView(imageView, str, str2, homeBottomTab);
        } else {
            this.f25120a.post("PddTabView#glideLoadImageEnsureUIThread", new Runnable(this, imageView, str, str2, homeBottomTab) { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView$$Lambda$3
                private final PddTabView arg$1;
                private final ImageView arg$2;
                private final String arg$3;
                private final String arg$4;
                private final HomeBottomTab arg$5;

                @Override // java.lang.Runnable
                public void run() {
                    this.arg$1.lambda$glideLoadImageAndGifEnsureUIThread$4$PddTabView(this.arg$2, this.arg$3, this.arg$4, this.arg$5);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.arg$1 = this;
                    this.arg$2 = imageView;
                    this.arg$3 = str;
                    this.arg$4 = str2;
                    this.arg$5 = homeBottomTab;
                }
            });
        }
    }

    private void c(View view) {
        String str;
        String badgeNum;
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f090233);
        if (textView != null) {
            str = textView.getText();
        } else {
            str = a.d;
        }
        if (!TextUtils.isEmpty(str)) {
            if (view instanceof TabRelativeLayout) {
                if (!TextUtils.isEmpty(((TabRelativeLayout) view).getBadgeNum())) {
                    str = ((Object) str) + a.d + ((Object) badgeNum);
                }
            }
            view.setContentDescription(str);
        }
    }

    private void e() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            a(i, (HomeBottomTab) l.y(this.l, i), childAt, false);
            a((ImageView) childAt.findViewById(R.id.pdd_res_0x7f09022e), (TextView) childAt.findViewById(R.id.pdd_res_0x7f090232));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$onDraw$6$PddTabView() {
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("tab_after_ondraw");
        PLog.logI(a.d, "\u0005\u00075x0", "0");
    }

    public void a(int i, IHomeBiz.a.C0678a c0678a) {
        int childCount = getChildCount();
        if (i >= 0 && i < childCount && c0678a != null) {
            View childAt = getChildAt(i);
            if (childAt instanceof TabRelativeLayout) {
                ImageView imageView = (ImageView) childAt.findViewById(R.id.pdd_res_0x7f09022e);
                TextView textView = (TextView) childAt.findViewById(R.id.pdd_res_0x7f090232);
                if (imageView != null && textView != null) {
                    l.U(imageView, 8);
                    textView.setVisibility(8);
                    TabRelativeLayout tabRelativeLayout = (TabRelativeLayout) childAt;
                    tabRelativeLayout.setBadgeNum(-1);
                    if (c0678a.f16352a) {
                        String badgeString = HomeActivityUtil.badgeString(c0678a.b);
                        if (!TextUtils.isEmpty(badgeString)) {
                            if (TextUtils.equals("0", badgeString)) {
                                l.U(imageView, 0);
                            } else {
                                textView.setVisibility(0);
                                l.O(textView, badgeString);
                            }
                            tabRelativeLayout.setBadgeNum(c0678a.b);
                        }
                    }
                    a(imageView, textView);
                    c(childAt);
                }
            }
        }
    }

    public void a(HomeTabList homeTabList) {
        if (!x.a(getContext()) || homeTabList == null) {
            return;
        }
        PLog.logI("PddHome.PDDTabView", "onSkinChange, mSelectedBottomSkinMode = " + this.H, "0");
        if (this.H) {
            a(HomeDataManager.getSelectedTabSkinByGroup(c(this.n)), true);
        } else {
            a(homeTabList.bottom_skin, true);
        }
    }

    public Map<String, String> b(int i) {
        return e(d(i));
    }

    public void b() {
        ImageView imageView;
        boolean z;
        int childCount = getChildCount();
        int u = l.u(this.l);
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null) {
                if (i >= u) {
                    HashMap hashMap = new HashMap(3);
                    l.I(hashMap, "msg_details", "tab view count error");
                    l.I(hashMap, "child_count", childCount + a.d);
                    l.I(hashMap, "tab_size", u + a.d);
                    com.xunmeng.pinduoduo.app_default_home.util.d.e(301, "tab_view_error", hashMap);
                    PLog.logE("PddHome.PDDTabView", "ensureTabImage, index out of bounds i = " + i + ", tabSize = " + u, "0");
                    return;
                }
                HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(this.l, i);
                if (homeBottomTab != null && (imageView = (ImageView) childAt.findViewById(R.id.pdd_res_0x7f09022d)) != null) {
                    Drawable drawable = imageView.getDrawable();
                    boolean z2 = true;
                    if (this.K && homeBottomTab.shouldShowGifImage()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ((!z || !(drawable instanceof com.bumptech.glide.load.resource.c.c)) && (z || drawable == null)) {
                        PLog.logI("PddHome.PDDTabView", "ensureTabImage, reload tab icon, tab = " + homeBottomTab.link, "0");
                        if (i != this.n) {
                            z2 = false;
                        }
                        a(imageView, homeBottomTab, z2, false);
                    }
                }
            }
        }
    }

    public boolean c() {
        View view;
        if (getVisibility() == 0 && (view = this.G) != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.e.i
    public void drawCanvas(Canvas canvas) {
        String str;
        Bitmap bitmap;
        int i;
        int a2;
        canvas.save();
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        canvas.save();
        canvas.translate(0.0f, this.g - this.e);
        if (!a(canvas, paint)) {
            if (TextUtils.isEmpty(this.S)) {
                a2 = -1;
            } else {
                a2 = h.a(this.S);
            }
            ColorDrawable colorDrawable = new ColorDrawable(a2);
            colorDrawable.setBounds(0, 0, getWidth(), this.e);
            colorDrawable.draw(canvas);
        }
        canvas.restore();
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setTextSize(ScreenUtil.dip2px(10.0f));
        paint2.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
        float f = ((fontMetrics.bottom - fontMetrics.top) / 2.0f) - fontMetrics.bottom;
        int childCount = getChildCount();
        ArrayList arrayList = new ArrayList(this.l);
        if (childCount <= l.u(arrayList)) {
            for (int i2 = 0; i2 < childCount; i2++) {
                if (getChildAt(i2) instanceof TabRelativeLayout) {
                    TabRelativeLayout tabRelativeLayout = (TabRelativeLayout) getChildAt(i2);
                    int height = getHeight() - tabRelativeLayout.getHeight();
                    canvas.translate(0.0f, height);
                    HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(arrayList, i2);
                    if (homeBottomTab.group != 0) {
                        str = homeBottomTab.image;
                    } else {
                        str = homeBottomTab.image_selected;
                    }
                    String c = d.c(str);
                    if (!TextUtils.isEmpty(c)) {
                        int a3 = b.a(c);
                        if (a3 > 0) {
                            bitmap = BitmapFactory.decodeResource(getResources(), a3);
                        } else {
                            bitmap = BitmapFactory.decodeFile(c);
                        }
                    } else {
                        bitmap = (Bitmap) l.h(this.D, str);
                    }
                    if (bitmap == null) {
                        canvas.restore();
                        draw(canvas);
                        return;
                    }
                    Rect imageRect = tabRelativeLayout.getImageRect();
                    canvas.drawBitmap(bitmap, (Rect) null, imageRect, paint);
                    if (homeBottomTab.style == 0) {
                        float height2 = ((tabRelativeLayout.getHeight() + imageRect.bottom) / 2.0f) + f;
                        if (homeBottomTab.group == 0) {
                            i = this.Q;
                        } else {
                            i = this.R;
                        }
                        paint2.setColor(i);
                        canvas.drawText(homeBottomTab.title, tabRelativeLayout.getWidth() / 2.0f, height2, paint2);
                    }
                    canvas.translate(tabRelativeLayout.getWidth(), -height);
                }
            }
            canvas.restore();
            return;
        }
        throw new RuntimeException("tabList and tabView not match");
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.e.i
    public Rect getSnapshotRect() {
        return com.xunmeng.pinduoduo.app_default_home.e.j.b(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$decodeBitmap$3$PddTabView(String str, final String str2, final ImageView imageView) {
        final Bitmap decodeFile = BitmapFactory.decodeFile(str);
        this.f25120a.post("PddTabView#decodeBitmap2", new Runnable(this, str2, decodeFile, imageView) { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView$$Lambda$6
            private final PddTabView arg$1;
            private final String arg$2;
            private final Bitmap arg$3;
            private final ImageView arg$4;

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$decodeBitmap$2$PddTabView(this.arg$2, this.arg$3, this.arg$4);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = str2;
                this.arg$3 = decodeFile;
                this.arg$4 = imageView;
            }
        });
    }

    public void setGrayMode(boolean z) {
        if (!com.xunmeng.pinduoduo.app_default_home.c.c.g()) {
            if (this.J) {
                this.J = false;
                com.xunmeng.pinduoduo.home.base.util.f.d(this, false);
            }
        } else if (z != this.J) {
            this.J = z;
            com.xunmeng.pinduoduo.home.base.util.f.d(this, z);
        }
    }

    public void setOnTabChangeListener(a_1 a_1Var) {
        this.m = a_1Var;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.e.i
    public void setSnapshotRect(Rect rect) {
        com.xunmeng.pinduoduo.app_default_home.e.j.a(this, rect);
    }

    public int getPddTabViewBgHeight() {
        return this.e;
    }

    public List<HomeBottomTab> getTabs() {
        return this.l;
    }
}
