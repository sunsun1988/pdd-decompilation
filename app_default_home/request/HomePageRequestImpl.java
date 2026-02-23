package com.xunmeng.pinduoduo.app_default_home.request;

import android.os.Looper;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.aimi.android.common.util.RandomUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_default_home.bottomTip.BottomTipPresenter;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePageData;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePageDataApi;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePicPreloadInfo;
import com.xunmeng.pinduoduo.app_default_home.icon.QuickEntrance;
import com.xunmeng.pinduoduo.app_default_home.request.HomePageRequestImpl;
import com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest;
import com.xunmeng.pinduoduo.app_default_home.util.DefaultHomeDataUtil;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.home.base.entity.HomeTabList;
import com.xunmeng.pinduoduo.home.base.util.HomeDataUtil;
import com.xunmeng.pinduoduo.home.base.util.m;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomePageRequestImpl implements IHomePageRequest {
    public static com.android.efix.a efixTag;
    private String launchLink;
    private String referPageUrl;
    private List<IHomePageRequest.b> mIHomeTabCallBacks = new ArrayList(1);
    private List<IHomePageRequest.a> mIHomePageCallBacks = new ArrayList(2);
    private long lastRequestHeaderTime = Long.MAX_VALUE;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_default_home.request.HomePageRequestImpl$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends CMTCallback<HomePageDataApi> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f7253a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: e */
        public void onResponseSuccess(int i, final HomePageDataApi homePageDataApi) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), homePageDataApi}, this, f7253a, false, 3663).f1422a) {
                return;
            }
            if (homePageDataApi != null && homePageDataApi.result != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000723c", "0");
                com.xunmeng.pinduoduo.app_default_home.d.b.a(homePageDataApi.result);
                HomePageRequestImpl homePageRequestImpl = HomePageRequestImpl.this;
                final String str = this.b;
                final String str2 = this.c;
                homePageRequestImpl.invokeOnUi(new Runnable(this, homePageDataApi, str, str2) { // from class: com.xunmeng.pinduoduo.app_default_home.request.e

                    /* renamed from: a  reason: collision with root package name */
                    private final HomePageRequestImpl.AnonymousClass1 f7260a;
                    private final HomePageDataApi b;
                    private final String c;
                    private final String d;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7260a.i(this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7260a = this;
                        this.b = homePageDataApi;
                        this.c = str;
                        this.d = str2;
                    }
                });
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000723b", "0");
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: f */
        public HomePageDataApi parseResponseString(String str) throws Throwable {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f7253a, false, 3666);
            if (c.f1422a) {
                return (HomePageDataApi) c.b;
            }
            HomePageDataApi homePageDataApi = (HomePageDataApi) super.parseResponseString(str);
            if (homePageDataApi != null && homePageDataApi.result != null) {
                homePageDataApi.result.parse();
            }
            return homePageDataApi;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(final Exception exc) {
            if (com.android.efix.d.c(new Object[]{exc}, this, f7253a, false, 3664).f1422a) {
                return;
            }
            super.onFailure(exc);
            HomePageRequestImpl homePageRequestImpl = HomePageRequestImpl.this;
            final String str = this.b;
            final String str2 = this.c;
            homePageRequestImpl.invokeOnUi(new Runnable(this, str, exc, str2) { // from class: com.xunmeng.pinduoduo.app_default_home.request.f

                /* renamed from: a  reason: collision with root package name */
                private final HomePageRequestImpl.AnonymousClass1 f7261a;
                private final String b;
                private final Exception c;
                private final String d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7261a.h(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7261a = this;
                    this.b = str;
                    this.c = exc;
                    this.d = str2;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(final int i, final HttpError httpError) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f7253a, false, 3665).f1422a) {
                return;
            }
            super.onResponseError(i, httpError);
            HomePageRequestImpl homePageRequestImpl = HomePageRequestImpl.this;
            final String str = this.b;
            final String str2 = this.c;
            homePageRequestImpl.invokeOnUi(new Runnable(this, str, i, httpError, str2) { // from class: com.xunmeng.pinduoduo.app_default_home.request.g

                /* renamed from: a  reason: collision with root package name */
                private final HomePageRequestImpl.AnonymousClass1 f7262a;
                private final String b;
                private final int c;
                private final HttpError d;
                private final String e;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7262a.g(this.b, this.c, this.d, this.e);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7262a = this;
                    this.b = str;
                    this.c = i;
                    this.d = httpError;
                    this.e = str2;
                }
            });
        }

        AnonymousClass1(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(String str, int i, HttpError httpError, String str2) {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("head_first_request_result", "0");
            HomePageRequestImpl.this.dispatchOnResponseError(str, i, httpError, str2);
            if (NetworkDowngradeManager.e().h() && DefaultHomeDataUtil.getHomePageData() == null) {
                HomePageRequestImpl.this.loadHomePageDataDowngrade(str, str2);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(String str, Exception exc, String str2) {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("head_first_request_result", "0");
            HomePageRequestImpl.this.dispatchOnFailure(str, exc, str2);
            if (NetworkDowngradeManager.e().h() && DefaultHomeDataUtil.getHomePageData() == null) {
                HomePageRequestImpl.this.loadHomePageDataDowngrade(str, str2);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void i(HomePageDataApi homePageDataApi, String str, String str2) {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("head_first_request_result", "1");
            com.xunmeng.pinduoduo.app_default_home.d.a.a().b("head_first_request_success");
            HomePageRequestImpl.this.consumeHomePageDataResponse(homePageDataApi.result, str, str2);
        }
    }

    private void appendCommonParams(Map<String, String> map, boolean z, String str, int i, Map<String, String> map2) {
        String str2;
        if (com.android.efix.d.c(new Object[]{map, new Byte(z ? (byte) 1 : (byte) 0), str, new Integer(i), map2}, this, efixTag, false, 3680).f1422a) {
            return;
        }
        l.I(map, "client_time", System.currentTimeMillis() + com.pushsdk.a.d);
        if (GlideUtils.isWebpSupport()) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        l.I(map, "support_formats", str2);
        l.I(map, "nuz_version", "2");
        l.I(map, "list_id", str);
        if (!z) {
            l.I(map, "unsupport_lego", "1");
        }
        l.I(map, "install_token", DeviceUtil.getUUID(NewBaseApplication.getContext()));
        l.I(map, "scale", ScreenUtil.getDisplayDensity() + com.pushsdk.a.d);
        l.I(map, "top_opt_version", "2");
        appendHeadRefererParams(map, i);
        if (BottomTipPresenter.isSupportBottomTip()) {
            BottomTipPresenter.appendParams(map);
        }
        com.xunmeng.pinduoduo.app_dynamic_view.e.e.f(map, "index.html?dy_sub_page=home");
        if (com.xunmeng.pinduoduo.app_default_home.util.b.u() && com.aimi.android.common.auth.b.S() && com.xunmeng.pinduoduo.app_dynamic_view.e.e.h()) {
            l.I(map, com.xunmeng.pinduoduo.app_dynamic_view.e.e.e(), com.xunmeng.pinduoduo.app_dynamic_view.e.e.d());
            l.I(map, "page_id", "index.html?dy_sub_page=home");
        }
        com.xunmeng.pinduoduo.app_default_home.util.i.l(map, map2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r3, "push") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008c, code lost:
        if (r2 != 1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void appendHeadRefererParams(java.util.Map<java.lang.String, java.lang.String> r9, int r10) {
        /*
            r8 = this;
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r9
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r10)
            r4 = 1
            r1[r4] = r3
            com.android.efix.a r3 = com.xunmeng.pinduoduo.app_default_home.request.HomePageRequestImpl.efixTag
            r5 = 3709(0xe7d, float:5.197E-42)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r8, r3, r2, r5)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L1b
            return
        L1b:
            java.lang.String r1 = r8.referPageUrl
            java.lang.String r3 = "refer_page_url"
            com.xunmeng.pinduoduo.app_default_home.util.i.m(r9, r3, r1)
            java.lang.String r1 = java.lang.String.valueOf(r10)
            java.lang.String r3 = "req_action_type"
            com.xunmeng.pinduoduo.app_default_home.util.i.m(r9, r3, r1)
            r1 = 10
            if (r10 != r1) goto Lb6
            java.lang.String r10 = r8.launchLink
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            java.lang.String r1 = ""
            if (r10 != 0) goto La2
            java.lang.String r10 = r8.launchLink
            android.net.Uri r10 = com.xunmeng.pinduoduo.aop_defensor.r.a(r10)
            java.lang.String r3 = "pr_page_from"
            java.lang.String r3 = r10.getQueryParameter(r3)     // Catch: java.lang.Exception -> L46
            goto L60
        L46:
            r3 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "getQueryParameter exception: "
            r5.append(r6)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.lang.String r5 = "PddHome.HomePageRequestImpl"
            java.lang.String r6 = "0"
            com.tencent.mars.xlog.PLog.logE(r5, r3, r6)
            r3 = r1
        L60:
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto L91
            r5 = -1
            int r6 = com.xunmeng.pinduoduo.aop_defensor.l.i(r3)
            r7 = -907987547(0xffffffffc9e135a5, float:-1844916.6)
            if (r6 == r7) goto L7f
            r7 = 3452698(0x34af1a, float:4.83826E-39)
            if (r6 == r7) goto L76
            goto L89
        L76:
            java.lang.String r6 = "push"
            boolean r3 = com.xunmeng.pinduoduo.aop_defensor.l.R(r3, r6)
            if (r3 == 0) goto L89
            goto L8a
        L7f:
            java.lang.String r2 = "scheme"
            boolean r2 = com.xunmeng.pinduoduo.aop_defensor.l.R(r3, r2)
            if (r2 == 0) goto L89
            r2 = 1
            goto L8a
        L89:
            r2 = -1
        L8a:
            if (r2 == 0) goto L8f
            if (r2 == r4) goto L92
            goto L91
        L8f:
            r0 = 3
            goto L92
        L91:
            r0 = 1
        L92:
            if (r0 == r4) goto La1
            java.lang.String r10 = r10.getPath()
            java.lang.String r10 = android.net.Uri.encode(r10)
            java.lang.String r2 = "jump_link"
            com.xunmeng.pinduoduo.app_default_home.util.i.m(r9, r2, r10)
        La1:
            r4 = r0
        La2:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r4)
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            java.lang.String r0 = "launch_channel"
            com.xunmeng.pinduoduo.app_default_home.util.i.m(r9, r0, r10)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_default_home.request.HomePageRequestImpl.appendHeadRefererParams(java.util.Map, int):void");
    }

    private void appendRefreshModuleParams(Map<String, String> map, String str, String str2, Map<String, String> map2) {
        String str3;
        if (com.android.efix.d.c(new Object[]{map, str, str2, map2}, this, efixTag, false, 3683).f1422a) {
            return;
        }
        l.I(map, "module_names", str);
        l.I(map, "list_id", str2);
        l.I(map, "client_time", System.currentTimeMillis() + com.pushsdk.a.d);
        if (GlideUtils.isWebpSupport()) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        l.I(map, "support_formats", str3);
        l.I(map, "nuz_version", "2");
        l.I(map, "install_token", DeviceUtil.getUUID(NewBaseApplication.getContext()));
        com.xunmeng.pinduoduo.app_default_home.util.i.m(map, "req_action_type", String.valueOf(com.xunmeng.pinduoduo.app_default_home.g.b().G()));
        com.xunmeng.pinduoduo.app_dynamic_view.e.e.f(map, "index.html?dy_sub_page=home");
        if (com.xunmeng.pinduoduo.app_default_home.util.b.u() && com.aimi.android.common.auth.b.S() && com.xunmeng.pinduoduo.app_dynamic_view.e.e.h()) {
            l.I(map, com.xunmeng.pinduoduo.app_dynamic_view.e.e.e(), com.xunmeng.pinduoduo.app_dynamic_view.e.e.d());
            l.I(map, "page_id", "index.html?dy_sub_page=home");
        }
        com.xunmeng.pinduoduo.app_default_home.util.i.l(map, map2);
    }

    private void dispatchOnResponseSuccess(HomePageData homePageData, HomeTabList homeTabList, String str, String str2, boolean z) {
        if (com.android.efix.d.c(new Object[]{homePageData, homeTabList, str, str2, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 3701).f1422a) {
            return;
        }
        PLog.logI("PddHome.HomePageRequestImpl", "dispatchOnResponseSuccess, fromCache = " + z + ", listId = " + str2, "0");
        homePageData.fromCache = z;
        homePageData.setDataListId(str2);
        if (!z && l.u(this.mIHomeTabCallBacks) > 0 && homeTabList != null) {
            Iterator V = l.V(this.mIHomeTabCallBacks);
            while (V.hasNext()) {
                IHomePageRequest.b bVar = (IHomePageRequest.b) V.next();
                if (bVar != null) {
                    bVar.onResponseSuccess(homeTabList);
                }
            }
        }
        if (l.u(this.mIHomePageCallBacks) > 0) {
            Iterator V2 = l.V(this.mIHomePageCallBacks);
            while (V2.hasNext()) {
                IHomePageRequest.a aVar = (IHomePageRequest.a) V2.next();
                if (aVar != null) {
                    aVar.q(homePageData, str, z, str2);
                }
            }
        }
    }

    private String extractPicUrl(HomePageData homePageData) {
        boolean z = true;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homePageData}, this, efixTag, false, 3708);
        if (c.f1422a) {
            return (String) c.b;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723s", "0");
        HomePicPreloadInfo homePicPreloadInfo = new HomePicPreloadInfo();
        if (homePageData.icon_set != null) {
            int i = 10;
            if (l.u(homePageData.icon_set) >= 10) {
                if ((AbTest.isTrue("ab_home_icon_preload_opt_6840", false) && com.xunmeng.pinduoduo.app_default_home.icon.e.g(homePageData)) ? false : false) {
                    i = 4;
                }
                for (int i2 = 0; i2 < i; i2++) {
                    homePicPreloadInfo.iconUrlList.add(((QuickEntrance) l.y(homePageData.icon_set, i2)).icon);
                }
            }
        }
        return JSONFormatUtils.toJson(homePicPreloadInfo);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest
    public void addHomePageCallBack(IHomePageRequest.a aVar) {
        if (!com.android.efix.d.c(new Object[]{aVar}, this, efixTag, false, 3694).f1422a && aVar != null) {
            this.mIHomePageCallBacks.add(aVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest
    public void addHomeTabCallBack(IHomePageRequest.b bVar) {
        if (!com.android.efix.d.c(new Object[]{bVar}, this, efixTag, false, 3693).f1422a && bVar != null) {
            this.mIHomeTabCallBacks.add(bVar);
        }
    }

    public void consumeHomePageDataResponse(final HomePageData homePageData, final String str, final String str2) {
        if (com.android.efix.d.c(new Object[]{homePageData, str, str2}, this, efixTag, false, 3686).f1422a) {
            return;
        }
        HomeTabList transform = DefaultHomeDataUtil.transform(homePageData);
        if (HomeDataUtil.checkValid(transform)) {
            com.xunmeng.pinduoduo.home.base.util.e.s(transform.bottom_tabs);
            com.xunmeng.pinduoduo.home.base.util.e.t(transform);
            if (HomeDataUtil.checkValid(transform)) {
                new m().b(transform, new ICommonCallBack(this, homePageData, str, str2) { // from class: com.xunmeng.pinduoduo.app_default_home.request.a

                    /* renamed from: a  reason: collision with root package name */
                    private final HomePageRequestImpl f7256a;
                    private final HomePageData b;
                    private final String c;
                    private final String d;

                    @Override // com.aimi.android.common.callback.ICommonCallBack
                    public void invoke(int i, Object obj) {
                        this.f7256a.lambda$consumeHomePageDataResponse$0$HomePageRequestImpl(this.b, this.c, this.d, i, (HomeTabList) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7256a = this;
                        this.b = homePageData;
                        this.c = str;
                        this.d = str2;
                    }
                });
                return;
            }
        }
        com.xunmeng.pinduoduo.home.base.g.a.a(230, "empty tab list", null);
    }

    public void dispatchOnFailure(String str, Exception exc, String str2) {
        if (com.android.efix.d.c(new Object[]{str, exc, str2}, this, efixTag, false, 3704).f1422a) {
            return;
        }
        PLog.logE("PddHome.HomePageRequestImpl", "dispatchOnFailure, Exception = " + exc, "0");
        if (l.u(this.mIHomePageCallBacks) > 0) {
            Iterator V = l.V(this.mIHomePageCallBacks);
            while (V.hasNext()) {
                IHomePageRequest.a aVar = (IHomePageRequest.a) V.next();
                if (aVar != null) {
                    aVar.r(str, exc, str2);
                }
            }
        }
    }

    public void dispatchOnPartRefreshResponseSuccess(HomePageData homePageData, String str) {
        if (com.android.efix.d.c(new Object[]{homePageData, str}, this, efixTag, false, 3699).f1422a) {
            return;
        }
        PLog.logI("PddHome.HomePageRequestImpl", "dispatchOnPartRefreshResponseSuccess, listId = " + str, "0");
        if (l.u(this.mIHomePageCallBacks) > 0) {
            Iterator V = l.V(this.mIHomePageCallBacks);
            while (V.hasNext()) {
                IHomePageRequest.a aVar = (IHomePageRequest.a) V.next();
                if (aVar != null) {
                    aVar.t(homePageData);
                }
            }
        }
    }

    public void dispatchOnResponseError(String str, int i, HttpError httpError, String str2) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i), httpError, str2}, this, efixTag, false, 3706).f1422a) {
            return;
        }
        PLog.logE("PddHome.HomePageRequestImpl", "dispatchOnResponseError, httpError = " + httpError, "0");
        if (l.u(this.mIHomePageCallBacks) > 0) {
            Iterator V = l.V(this.mIHomePageCallBacks);
            while (V.hasNext()) {
                IHomePageRequest.a aVar = (IHomePageRequest.a) V.next();
                if (aVar != null) {
                    aVar.s(str, i, httpError, str2);
                }
            }
        }
    }

    public void invokeOnUi(Runnable runnable) {
        if (com.android.efix.d.c(new Object[]{runnable}, this, efixTag, false, 3685).f1422a) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            HandlerBuilder.getMainHandler(ThreadBiz.Home).post("HomePageRequestImpl#invokeOnUi", runnable);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest
    public void loadHomePageData(Map<String, String> map, Object obj, boolean z, int i) {
        String str;
        if (com.android.efix.d.c(new Object[]{map, obj, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i)}, this, efixTag, false, 3684).f1422a) {
            return;
        }
        this.lastRequestHeaderTime = System.currentTimeMillis();
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("head_first_request_start");
        if (com.aimi.android.common.auth.b.S()) {
            str = "/api/alexa/homepage/hub/elder";
        } else {
            str = "/api/alexa/homepage/hub";
        }
        String i2 = com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%08d", Integer.valueOf(RandomUtils.getInstance().nextInt(100000000)));
        HashMap hashMap = new HashMap(12);
        appendCommonParams(hashMap, z, i2, i, map);
        String i3 = com.xunmeng.pinduoduo.aj.b.i(str, hashMap);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723g\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), i3);
        HttpCall.get().method("GET").url(i3).tag(obj).callbackOnMain(!com.xunmeng.pinduoduo.e.i.a("ab_not_callback_on_main_for_homepage_hub_67800", false)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new AnonymousClass1(i3, i2)).build().execute();
    }

    public void loadHomePageDataDowngrade(final String str, final String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, efixTag, false, 3688).f1422a && NetworkDowngradeManager.e().h()) {
            NetworkDowngradeManager.e().q(str, "GET", new HashMap(), new CMTCallback<HomePageDataApi>() { // from class: com.xunmeng.pinduoduo.app_default_home.request.HomePageRequestImpl.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f7254a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: e */
                public void onResponseSuccess(int i, HomePageDataApi homePageDataApi) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), homePageDataApi}, this, f7254a, false, 3667).f1422a) {
                        return;
                    }
                    if (homePageDataApi != null && homePageDataApi.result != null) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u0007239", "0");
                        HomePageRequestImpl.this.consumeHomePageDataResponse(homePageDataApi.result, str, str2);
                        return;
                    }
                    PLog.logE(com.pushsdk.a.d, "\u0005\u0007238", "0");
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest
    public void loadHomePageDataFromCache() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 3690).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomePageRequestImpl#loadHomePageDataFromCache", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.request.b

            /* renamed from: a  reason: collision with root package name */
            private final HomePageRequestImpl f7257a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7257a.lambda$loadHomePageDataFromCache$2$HomePageRequestImpl();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7257a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest
    public void loadRefreshPartModuleData(Object obj, final HomePageData homePageData, final String str, Map<String, String> map, final boolean z) {
        if (com.android.efix.d.c(new Object[]{obj, homePageData, str, map, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 3691).f1422a) {
            return;
        }
        final String i = com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%08d", Integer.valueOf(RandomUtils.getInstance().nextInt(100000000)));
        HashMap hashMap = new HashMap(12);
        appendRefreshModuleParams(hashMap, str, i, map);
        if (homePageData.isDoubleColumn(str)) {
            l.I(hashMap, "double_column", "1");
        }
        HttpCall.get().method("GET").tag(obj).url(com.xunmeng.pinduoduo.aj.b.i("/api/alexa/homepage/hub/refresh", hashMap)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<HomePageDataApi>() { // from class: com.xunmeng.pinduoduo.app_default_home.request.HomePageRequestImpl.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7255a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: g */
            public void onResponseSuccess(int i2, HomePageDataApi homePageDataApi) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), homePageDataApi}, this, f7255a, false, 3671).f1422a) {
                    return;
                }
                if (homePageDataApi != null && homePageDataApi.result != null) {
                    if (!homePageData.mergePartModuleData(homePageDataApi.result, str, z)) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000723F", "0");
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        PLog.logE(com.pushsdk.a.d, "\u0005\u000724f", "0");
                        return;
                    } else {
                        HomePageRequestImpl.this.dispatchOnPartRefreshResponseSuccess(homePageData, i);
                        HomePageRequestImpl.this.saveHomePageData(homePageData);
                        return;
                    }
                }
                PLog.logE(com.pushsdk.a.d, "\u0005\u000723E", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: h */
            public HomePageDataApi parseResponseString(String str2) throws Throwable {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str2}, this, f7255a, false, 3675);
                if (c.f1422a) {
                    return (HomePageDataApi) c.b;
                }
                HomePageDataApi homePageDataApi = (HomePageDataApi) super.parseResponseString(str2);
                if (homePageDataApi != null && homePageDataApi.result != null) {
                    homePageDataApi.result.parse();
                }
                return homePageDataApi;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f7255a, false, 3673).f1422a) {
                    return;
                }
                super.onFailure(exc);
                PLog.logE("PddHome.HomePageRequestImpl", "loadRefreshPartModuleData, onFailure, e =" + exc, "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), httpError}, this, f7255a, false, 3674).f1422a) {
                    return;
                }
                super.onResponseError(i2, httpError);
                PLog.logE("PddHome.HomePageRequestImpl", "loadRefreshPartModuleData, onResponseError, httpError =" + httpError, "0");
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest
    public void removeRequestCallBack(IHomePageRequest.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, efixTag, false, 3697).f1422a) {
            return;
        }
        this.mIHomePageCallBacks.remove(aVar);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest
    public void removeRequestCallBack(IHomePageRequest.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, efixTag, false, 3696).f1422a) {
            return;
        }
        this.mIHomeTabCallBacks.remove(bVar);
    }

    public void saveHomePageData(final HomePageData homePageData) {
        if (com.android.efix.d.c(new Object[]{homePageData}, this, efixTag, false, 3707).f1422a) {
            return;
        }
        if (com.aimi.android.common.auth.b.S()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000723r", "0");
        } else if (homePageData == null) {
        } else {
            ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomePageRequestImpl#saveHomePageData", new Runnable(this, homePageData) { // from class: com.xunmeng.pinduoduo.app_default_home.request.c

                /* renamed from: a  reason: collision with root package name */
                private final HomePageRequestImpl f7258a;
                private final HomePageData b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7258a.lambda$saveHomePageData$3$HomePageRequestImpl(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7258a = this;
                    this.b = homePageData;
                }
            });
            DefaultHomeDataUtil.updateHomePageData(homePageData);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$consumeHomePageDataResponse$0$HomePageRequestImpl(HomePageData homePageData, String str, String str2, int i, HomeTabList homeTabList) {
        if (i != 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000723M", "0");
            com.xunmeng.pinduoduo.home.base.util.b.a("error download tab image", "code " + i, 103);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723N", "0");
        dispatchOnResponseSuccess(homePageData, homeTabList, str, str2, false);
        saveHomePageData(homePageData);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$loadHomePageDataFromCache$1$HomePageRequestImpl(HomePageData homePageData) {
        if (l.u(this.mIHomePageCallBacks) > 0) {
            Iterator V = l.V(this.mIHomePageCallBacks);
            while (V.hasNext()) {
                IHomePageRequest.a aVar = (IHomePageRequest.a) V.next();
                if (aVar != null) {
                    aVar.q(homePageData, null, homePageData.fromCache, homePageData.getDataListId());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$loadHomePageDataFromCache$2$HomePageRequestImpl() {
        final HomePageData loadHomePageData = DefaultHomeDataUtil.loadHomePageData();
        if (loadHomePageData != null) {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_home_header_cache_exists", "1");
            HandlerBuilder.getMainHandler(ThreadBiz.Home).post("HomePageRequestImpl#loadHomePageDataFromCache", new Runnable(this, loadHomePageData) { // from class: com.xunmeng.pinduoduo.app_default_home.request.d

                /* renamed from: a  reason: collision with root package name */
                private final HomePageRequestImpl f7259a;
                private final HomePageData b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7259a.lambda$loadHomePageDataFromCache$1$HomePageRequestImpl(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7259a = this;
                    this.b = loadHomePageData;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$saveHomePageData$3$HomePageRequestImpl(HomePageData homePageData) {
        try {
            com.xunmeng.pinduoduo.home.base.d.d.b("cache_key_home_header_data", JSONFormatUtils.toJson(homePageData));
            String extractPicUrl = extractPicUrl(homePageData);
            if (AbTest.isTrue("ab_home_save_pic_data_opt_8640", false)) {
                com.xunmeng.pinduoduo.home.base.d.d.b("cache_key_home_pic_preload_data", extractPicUrl);
            } else {
                com.aimi.android.common.util.c.f1119a.put("cache_key_home_pic_preload_data", extractPicUrl);
            }
        } catch (Exception e) {
            PLog.logE("PddHome.HomePageRequestImpl", "saveHomePageData() current crash, e = " + e, "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest
    public void reset() {
        this.lastRequestHeaderTime = Long.MAX_VALUE;
        this.launchLink = null;
        this.referPageUrl = null;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest
    public void setLaunchLink(String str) {
        this.launchLink = str;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest
    public void setReferPageUrl(String str) {
        this.referPageUrl = str;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest
    public long getLastRequestTime() {
        return this.lastRequestHeaderTime;
    }
}
