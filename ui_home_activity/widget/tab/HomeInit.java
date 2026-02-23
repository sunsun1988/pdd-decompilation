package com.xunmeng.pinduoduo.ui_home_activity.widget.tab;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bumptech.glide.load.resource.bitmap.h;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.component.ShadowRoundRectLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.o;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePicPreloadInfo;
import com.xunmeng.pinduoduo.app_default_home.icon.CustomScrollingWrapperView;
import com.xunmeng.pinduoduo.app_default_home.util.DefaultHomeDataUtil;
import com.xunmeng.pinduoduo.app_default_home.util.b;
import com.xunmeng.pinduoduo.app_default_home.util.c;
import com.xunmeng.pinduoduo.app_default_home.widget.DefaultHomeLayoutFactory;
import com.xunmeng.pinduoduo.app_dynamic_view.widgets.TemplateLoadingView;
import com.xunmeng.pinduoduo.app_home.k;
import com.xunmeng.pinduoduo.app_home.widget.HomeLayoutFactory;
import com.xunmeng.pinduoduo.appinit.annotations.a;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.e.i;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.diskcache.f;
import com.xunmeng.pinduoduo.home.base.d.e;
import com.xunmeng.pinduoduo.home.base.entity.HomeTabList;
import com.xunmeng.pinduoduo.home.base.util.g;
import com.xunmeng.pinduoduo.lego.service.ILegoPreCreateService;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.badge.view.PxqEntryView;
import com.xunmeng.pinduoduo.ui.activity.HomeActivity;
import com.xunmeng.pinduoduo.ui_home_activity.widget.MainFrameContainerView;
import com.xunmeng.pinduoduo.ui_home_activity.widget.SpecialMainFrameContainerView;
import com.xunmeng.pinduoduo.util_home_activity.HomeActivityUtil;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class HomeInit implements a {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class d_1 implements Runnable {
        private static Boolean b;

        /* renamed from: a  reason: collision with root package name */
        private final Context f25116a;

        public static boolean a() {
            if (b == null) {
                b = Boolean.valueOf(i.a("exp_home_high_prio_tab_6830", false));
            }
            return p.g(b);
        }

        public d_1(Context context) {
            this.f25116a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            View mainFrameContainerView;
            if (HomeDataManager.isHomeTabInitiated()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075sQ", "0");
                return;
            }
            try {
                if (a()) {
                    Process.setThreadPriority(-10);
                }
                HomeDataManager.initHomeTabList();
                HomeTabList homeTabList = HomeDataManager.getHomeTabList();
                if (com.xunmeng.pinduoduo.app_home.a.a.a()) {
                    mainFrameContainerView = new SpecialMainFrameContainerView(this.f25116a);
                } else {
                    mainFrameContainerView = new MainFrameContainerView(this.f25116a);
                }
                ((PddTabView) mainFrameContainerView.findViewById(R.id.pdd_res_0x7f09022f)).a(homeTabList, 0, true);
                e.c(R.id.pdd_res_0x7f090230, mainFrameContainerView);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075tn", "0");
            } catch (Exception e) {
                PLog.e("PddHome.HomeInit", e);
            }
            if (a()) {
                Process.setThreadPriority(0);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075to", "0");
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class e_1 implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final Context f25117a;

        @Override // java.lang.Runnable
        public void run() {
            HomeInit.a(this.f25117a);
        }

        public e_1(Context context) {
            this.f25117a = context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class h_1 implements Runnable {
        private static Boolean b;

        /* renamed from: a  reason: collision with root package name */
        private final Context f25118a;

        private static void c(Context context) {
            for (int i = 0; i < 2; i++) {
                try {
                    FrameLayout frameLayout = new FrameLayout(context);
                    TemplateLoadingView templateLoadingView = new TemplateLoadingView(context);
                    templateLoadingView.setId(R.id.pdd_res_0x7f09163a);
                    frameLayout.addView(templateLoadingView);
                    e.e("default_home_header_lego_container" + R.layout.pdd_res_0x7f0c01cd + i, frameLayout);
                } catch (Exception unused) {
                }
            }
        }

        private static void a(Context context) {
            if (e.f16345a) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00075tr", "0");
                return;
            }
            if (b.j()) {
                Process.setThreadPriority(-10);
            }
            HomeActivity.n = HomeActivityUtil.generateHomeFragment(context);
            k.b(k.c(context));
            a(context, "home_layout_key", true);
            a(context, "default_home_layout_key", true);
            if (b.n()) {
                d(context);
                try {
                    b(context);
                } catch (Exception unused) {
                }
                c(context);
            }
            if (b.j()) {
                com.xunmeng.pinduoduo.q.b.a().o("commonKey28", "1");
                for (int i = 0; i < 4; i++) {
                    a(context, "quick_entrance_item" + i, a());
                }
                a(context, "quick_entrance_collapse_item", a());
            }
            if (b.l()) {
                e(context);
            }
            if (b.j()) {
                Process.setThreadPriority(0);
            }
        }

        private static void a(Context context, String str, boolean z) {
            if (z && e.f16345a) {
                PLog.logE("PddHome.HomeInit", "home page already created, will not inflate " + str, "0");
                return;
            }
            try {
                PLog.logI("PddHome.HomeInit", "preload layout start for layout:" + str, "0");
                View a2 = a(context, str);
                if (a2 != null) {
                    e.e(str, a2);
                }
                PLog.logI("PddHome.HomeInit", "preload layout end for layout:" + str, "0");
            } catch (Exception e) {
                PLog.e("PddHome.HomeInit", e);
            }
        }

        public static boolean a() {
            if (b == null) {
                b = Boolean.valueOf(i.a("ab_home_preload_check_created_6840", true));
            }
            return p.g(b);
        }

        private static void b(Context context) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setId(R.id.pdd_res_0x7f090340);
            linearLayout.setBackgroundColor(-1);
            linearLayout.setOrientation(1);
            View view = new View(context);
            view.setId(R.id.pdd_res_0x7f091d48);
            view.setBackgroundColor(-723724);
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, com.xunmeng.android_ui.a.a.j));
            linearLayout.addView(view);
            CustomScrollingWrapperView customScrollingWrapperView = new CustomScrollingWrapperView(context, null);
            customScrollingWrapperView.setId(R.id.pdd_res_0x7f0914be);
            customScrollingWrapperView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            linearLayout.addView(customScrollingWrapperView);
            PDDRecyclerView pDDRecyclerView = new PDDRecyclerView(context);
            pDDRecyclerView.setId(R.id.pdd_res_0x7f0912d5);
            pDDRecyclerView.setMinimumHeight(ScreenUtil.dip2px(140.0f));
            pDDRecyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            pDDRecyclerView.setOverScrollMode(2);
            customScrollingWrapperView.addView(pDDRecyclerView);
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(R.id.pdd_res_0x7f09021c);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            customScrollingWrapperView.addView(frameLayout);
            ImageView imageView = new ImageView(context);
            imageView.setId(R.id.pdd_res_0x7f09021d);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ScreenUtil.dip2px(69.0f), com.xunmeng.android_ui.a.a.h);
            layoutParams.gravity = 1;
            layoutParams.topMargin = ScreenUtil.dip2px(5.0f);
            layoutParams.bottomMargin = com.xunmeng.android_ui.a.a.h;
            imageView.setLayoutParams(layoutParams);
            linearLayout.addView(imageView);
            e.e("quick_entrance_container", linearLayout);
        }

        private static void d(Context context) {
            try {
                PxqEntryView pxqEntryView = new PxqEntryView(context);
                pxqEntryView.setId(R.id.pdd_res_0x7f091d63);
                e.e("default_home_pxq_entrance", pxqEntryView);
            } catch (Exception unused) {
            }
        }

        private static void e(Context context) {
            int i;
            try {
                if (com.xunmeng.pinduoduo.home.base.d.a.b() > 1.0d) {
                    i = 4;
                } else {
                    i = 2;
                }
                PLog.logI("PddHome.HomeInit", "preload xml start for layout: default_home_goods, count " + i, "0");
                for (int i2 = 0; i2 < i; i2++) {
                    View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c01bd, (ViewGroup) new ShadowRoundRectLayout(context), false);
                    if (inflate != null) {
                        e.e("default_home_goods" + i2, inflate);
                    }
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075us", "0");
            } catch (Exception e) {
                PLog.e("PddHome.HomeInit", e);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            a(this.f25118a);
        }

        public h_1(Context context) {
            this.f25118a = context;
        }

        private static View a(Context context, String str) {
            char c;
            int i = l.i(str);
            if (i != 1550717738) {
                if (i != 1649974572) {
                    if (i == 1882855726 && l.R(str, "quick_entrance_collapse_item")) {
                        c = 2;
                    }
                    c = 65535;
                } else {
                    if (l.R(str, "default_home_layout_key")) {
                        c = 1;
                    }
                    c = 65535;
                }
            } else {
                if (l.R(str, "home_layout_key")) {
                    c = 0;
                }
                c = 65535;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (str.startsWith("quick_entrance_item")) {
                            return com.xunmeng.pinduoduo.app_home.widget.a.a(context);
                        }
                        return null;
                    }
                    return com.xunmeng.pinduoduo.app_home.widget.a.b(context);
                }
                return DefaultHomeLayoutFactory.createDefaultHomeLayout(context);
            }
            return HomeLayoutFactory.createHomeLayout(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a_1 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            com.xunmeng.pinduoduo.app_default_home.dualcolumn.k.m();
            com.xunmeng.pinduoduo.app_dynamic_view.e.e.f(new HashMap(), com.pushsdk.a.d);
            ((ILegoPreCreateService) Router.build("lego.ILegoPreCreateService").getModuleService(ILegoPreCreateService.class)).preCreateLegoResource();
            o.c(SystemClock.elapsedRealtime() - elapsedRealtime);
        }

        private a_1() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b_1 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            HomeDataManager.initHomePageData();
            HomeDataManager.initHomeBodyData();
        }

        private b_1() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class c_1 implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final Context f25115a;

        public c_1(Context context) {
            this.f25115a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HomeDataManager.getIsElderMode()) {
                return;
            }
            com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_image_preload_start");
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075sU", "0");
            HomePicPreloadInfo loadHomePicPreloadInfo = DefaultHomeDataUtil.loadHomePicPreloadInfo();
            h hVar = new h(this.f25115a);
            if (loadHomePicPreloadInfo != null) {
                int i = loadHomePicPreloadInfo.iconSize;
                Iterator V = l.V(loadHomePicPreloadInfo.iconUrlList);
                while (V.hasNext()) {
                    String str = (String) V.next();
                    if (TextUtils.isEmpty(str) || !str.contains(".gif")) {
                        GlideUtils.with(this.f25115a).load(str).cacheConfig(f.f()).transform(hVar).imageBusinessType("home_launch_render_icon_preload").ignoreComponentPackage().override(i, i).childThreadPreload().preload();
                    }
                }
            }
            if (c.d()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075th", "0");
                HomeInit.a("fresh", this.f25115a);
                HomeInit.a("billion", this.f25115a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class f_1 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (!HomeDataManager.getIsElderMode() && Build.VERSION.SDK_INT >= 26) {
                com.xunmeng.pinduoduo.app_default_home.dualcolumn.header.a.a().e();
            }
        }

        private f_1() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class g_1 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (HomeDataManager.getIsElderMode()) {
                return;
            }
            com.xunmeng.pinduoduo.app_default_home.e.a.b().c();
        }

        private g_1() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Context context) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075sY", "0");
        if (g.b() && com.xunmeng.pinduoduo.e.e.a("ab_app_home_enable_snapshot_5730", false, true)) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomeInit#SnapShotPreloadRunnable", new g_1());
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomeInit#HomeTabInitRunnable", new d_1(context));
        ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomeInit#HomePageDataInitRunnable", new b_1());
        ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomeInit#XmlLayoutPreloadRunnable", new h_1(context));
        ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomeInit#HomePicPreloadRunnable", new c_1(context));
        if (Build.VERSION.SDK_INT >= 26 && com.xunmeng.pinduoduo.app_default_home.dualcolumn.header.a.b()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomeInit#LegoPicPreloadRunnable", new f_1());
        }
        if (c.n()) {
            com.xunmeng.pinduoduo.q.b.a().o("commonKey27", "1");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075tc", "0");
            ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomeInit#HomeBodyDataRequestPreload", new a_1());
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().o("commonKey27", "0");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075td", "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(String str, Context context) {
        String b = new MMKVCompat.a(MMKVModuleSource.Home, "lego_pic_url_module").f().b(str);
        if (TextUtils.isEmpty(b)) {
            PLog.logI("PddHome.HomeInit", "cached pic info is null, key = " + str, "0");
            return;
        }
        Iterator V = l.V(JSONFormatUtils.fromJson2List(b, String.class));
        while (V.hasNext()) {
            String str2 = (String) V.next();
            if (TextUtils.isEmpty(str2) || !str2.contains(".gif")) {
                GlideUtils.with(context).load(str2).imageBusinessType("home_launch_render_icon_preload").ignoreComponentPackage().childThreadPreload().preload();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        if (com.xunmeng.pinduoduo.e.e.c("ab_app_home_init_task_optimize_6370", false)) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomeInit#HomeInitTasksPreload", new e_1(context));
        } else {
            a(context);
        }
    }
}
