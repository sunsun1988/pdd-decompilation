package com.xunmeng.pinduoduo.app_default_home.util;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyData;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePageData;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePicPreloadInfo;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.home.base.entity.HomeBottomTab;
import com.xunmeng.pinduoduo.home.base.entity.HomeTabList;
import com.xunmeng.pinduoduo.home.base.util.HomeDataUtil;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.SmallCircleInfo;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService;
import com.xunmeng.router.Router;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class DefaultHomeDataUtil {
    private static final String CACHE_KEY_HOME_HEADER_DATA = "cache_key_home_header_data";
    private static final String CACHE_KEY_HOME_PIC_PRELOAD_DATA = "cache_key_home_pic_preload_data";
    private static final String KEY_HOME_BODY_DATA = "key_home_body_data";
    private static final String TAG = "PddHome.DefaultHomeDataUtil";
    public static com.android.efix.a efixTag;
    private static volatile HomeBodyData mHomeBodyData;
    private static volatile HomePageData mHomePageData;
    private static volatile SmallCircleInfo mSmallCircleInfo;

    public static boolean checkValid(HomePageData homePageData) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homePageData}, null, efixTag, true, 3742);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (homePageData == null || homePageData.bottom_tabs == null || com.xunmeng.pinduoduo.aop_defensor.l.u(homePageData.bottom_tabs) <= 0 || com.xunmeng.pinduoduo.aop_defensor.l.y(homePageData.bottom_tabs, 0) == null || ((HomeBottomTab) com.xunmeng.pinduoduo.aop_defensor.l.y(homePageData.bottom_tabs, 0)).group != 0 || homePageData.getAllTopOpts() == null || com.xunmeng.pinduoduo.aop_defensor.l.u(homePageData.getAllTopOpts()) <= 0) ? false : true;
    }

    public static HomeBodyData loadHomeBodyData() {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, efixTag, true, 3740);
        if (c.f1422a) {
            return (HomeBodyData) c.b;
        }
        if (mHomeBodyData != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000724u", "0");
            return mHomeBodyData;
        }
        synchronized (HomeBodyData.class) {
            if (mHomeBodyData != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000724u", "0");
                return mHomeBodyData;
            }
            try {
                str = com.aimi.android.common.util.c.f1119a.get(MD5Utils.digest(KEY_HOME_BODY_DATA));
            } catch (Exception e) {
                PLog.e(TAG, e);
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007253", "0");
                return null;
            }
            try {
                HomeBodyData homeBodyData = (HomeBodyData) JSONFormatUtils.fromJson(str, HomeBodyData.class);
                if (homeBodyData != null) {
                    homeBodyData.parse(true);
                    mHomeBodyData = homeBodyData;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000725z", "0");
                    return homeBodyData;
                }
            } catch (Exception e2) {
                PLog.e(TAG, e2);
            }
            return null;
        }
    }

    public static HomePageData loadHomePageData() {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, efixTag, true, 3738);
        if (c.f1422a) {
            return (HomePageData) c.b;
        }
        if (mHomePageData != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000723T", "0");
            return mHomePageData;
        }
        synchronized (HomePageData.class) {
            if (mHomePageData != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000723T", "0");
                return mHomePageData;
            }
            try {
                str = com.xunmeng.pinduoduo.home.base.d.d.c(CACHE_KEY_HOME_HEADER_DATA);
            } catch (Exception e) {
                PLog.e(TAG, e);
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000723Y", "0");
                return null;
            }
            try {
                HomePageData homePageData = (HomePageData) JSONFormatUtils.fromJson(str, HomePageData.class);
                if (checkValid(homePageData)) {
                    mHomePageData = homePageData;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000724t", "0");
                    return homePageData;
                }
            } catch (Exception e2) {
                PLog.e(TAG, e2);
            }
            return null;
        }
    }

    public static SmallCircleInfo loadSmallCircleInfo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, efixTag, true, 3743);
        if (c.f1422a) {
            return (SmallCircleInfo) c.b;
        }
        if (mSmallCircleInfo != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000726H", "0");
            return mSmallCircleInfo;
        }
        synchronized (SmallCircleInfo.class) {
            if (mSmallCircleInfo != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000726H", "0");
                return mSmallCircleInfo;
            }
            JSONObject momentsEntryInfo = ((TimelineService) Router.build("app_route_timeline_service").getModuleService(TimelineService.class)).getMomentsEntryInfo();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000727L", "0");
            mSmallCircleInfo = (SmallCircleInfo) JSONFormatUtils.fromJson(momentsEntryInfo, SmallCircleInfo.class);
            return mSmallCircleInfo;
        }
    }

    public static void reset() {
        if (com.android.efix.d.c(new Object[0], null, efixTag, true, 3747).f1422a) {
            return;
        }
        if (mHomePageData != null) {
            mHomePageData.fromCache = true;
        }
        if (mHomeBodyData != null && com.xunmeng.pinduoduo.aop_defensor.l.u(mHomeBodyData.getBodyEntityList()) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(mHomeBodyData.getBodyEntityList());
            while (V.hasNext()) {
                HomeBodyEntity homeBodyEntity = (HomeBodyEntity) V.next();
                if (homeBodyEntity.fullSpan) {
                    V.remove();
                } else {
                    homeBodyEntity.fromCache = true;
                }
            }
        }
    }

    public static HomeTabList transform(HomePageData homePageData) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homePageData}, null, efixTag, true, 3745);
        if (c.f1422a) {
            return (HomeTabList) c.b;
        }
        if (homePageData == null) {
            return null;
        }
        HomeTabList homeTabList = new HomeTabList();
        homeTabList.home_screen_skin = homePageData.home_screen_skin;
        homeTabList.bottom_skin = homePageData.bottom_skin;
        if (com.xunmeng.pinduoduo.app_default_home.c.c.h()) {
            homeTabList.top_skin = homePageData.top_skin;
        } else {
            homeTabList.top_skin = null;
        }
        if (com.xunmeng.pinduoduo.app_default_home.c.c.j()) {
            if (com.aimi.android.common.auth.b.S()) {
                homeTabList.bottom_tabs = HomeDataUtil.getElderDefaultBottomTabs();
            } else {
                homeTabList.bottom_tabs = HomeDataUtil.getDefaultTabs();
            }
            homeTabList.setSelectedBottomSkin(HomeDataUtil.getDefaultBottomSelectedSkin());
            homeTabList.buffer_bottom_tabs = null;
        } else {
            homeTabList.bottom_tabs = homePageData.bottom_tabs;
            homeTabList.buffer_bottom_tabs = homePageData.buffer_bottom_tabs;
            homeTabList.setSelectedBottomSkin(homePageData.getSelectedBottomSkin());
        }
        homeTabList.top_opt_preload_num = homePageData.top_opt_preload_num;
        homeTabList.skin_apply_mode = homePageData.getSkinMode();
        if (com.xunmeng.pinduoduo.app_default_home.c.c.i()) {
            homeTabList.setAllTopOpts(HomeDataUtil.getDefaultAllTopTabs());
        } else {
            homeTabList.setAllTopOpts(homePageData.getAllTopOpts());
            homeTabList.setPreloadTopTabList(homePageData.getPreloadTopTabList());
        }
        homeTabList.setDisplayMode(homePageData.getDisplayMode());
        homeTabList.setDisplayModeInfo(homePageData.getDisplayModeInfo());
        homeTabList.refresh();
        return homeTabList;
    }

    public static HomePicPreloadInfo loadHomePicPreloadInfo() {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, efixTag, true, 3741);
        if (c.f1422a) {
            return (HomePicPreloadInfo) c.b;
        }
        try {
            str = com.aimi.android.common.util.c.f1119a.get(CACHE_KEY_HOME_PIC_PRELOAD_DATA);
        } catch (Exception e) {
            PLog.e(TAG, e);
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007266", "0");
            return null;
        }
        try {
            return (HomePicPreloadInfo) JSONFormatUtils.fromJson(str, HomePicPreloadInfo.class);
        } catch (Exception e2) {
            PLog.e(TAG, e2);
            return null;
        }
    }

    public static void updateHomeBodyData(HomeBodyData homeBodyData) {
        mHomeBodyData = homeBodyData;
    }

    public static void updateHomePageData(HomePageData homePageData) {
        mHomePageData = homePageData;
    }

    public static void updateSmallCircleInfo(SmallCircleInfo smallCircleInfo) {
        mSmallCircleInfo = smallCircleInfo;
    }

    public static HomeBodyData getHomeBodyData() {
        return mHomeBodyData;
    }

    public static HomePageData getHomePageData() {
        return mHomePageData;
    }

    public static SmallCircleInfo getSmallCircleInfo() {
        return mSmallCircleInfo;
    }
}
