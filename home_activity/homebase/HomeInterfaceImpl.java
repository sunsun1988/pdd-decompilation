package com.xunmeng.pinduoduo.home_activity.homebase;

import android.text.TextUtils;
import com.pushsdk.a;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePageData;
import com.xunmeng.pinduoduo.app_default_home.util.DefaultHomeDataUtil;
import com.xunmeng.pinduoduo.home.api.IHome;
import com.xunmeng.pinduoduo.home.base.entity.HomeBottomTab;
import com.xunmeng.pinduoduo.home.base.util.e;
import com.xunmeng.pinduoduo.ui_home_activity.widget.tab.HomeDataManager;
import com.xunmeng.pinduoduo.util_home_activity.HomeActivityUtil;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class HomeInterfaceImpl implements IHome {
    private IHome.c mBottomTabManager;
    private Map<String, Map<String, String>> bottomTabLinkExtMap = new HashMap();
    private Set<IHome.b> mHomeSwitchTabListeners = new HashSet();
    private Set<IHome.a> mHomeStartListeners = new HashSet();

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public void addHomeOnStartListener(IHome.a aVar) {
        if (aVar != null) {
            this.mHomeStartListeners.add(aVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public void addHomeSwitchTabListener(IHome.b bVar) {
        if (bVar != null) {
            this.mHomeSwitchTabListeners.add(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public void changeBottomSkin(String str, boolean z) {
        IHome.c cVar = this.mBottomTabManager;
        if (cVar != null) {
            cVar.a(str, z);
        }
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public boolean isLinkInHome(String str) {
        PLog.logI(a.d, "\u0005\u00073Hb", "0");
        if (str == null) {
            PLog.logE(a.d, "\u0005\u00073Hc", "0");
            return false;
        }
        List<HomeBottomTab> list = HomeDataManager.getHomeTabList().bottom_tabs;
        if (list != null && !list.isEmpty()) {
            int u = l.u(list);
            for (int i = 0; i < u; i++) {
                HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(list, i);
                if (homeBottomTab != null) {
                    PLog.logI("PddHome.HomeInterfaceImpl", "isLinkInHome() bottomTab is " + homeBottomTab.link + ", tabPos = " + i, "0");
                    if (e.r(str, homeBottomTab.link)) {
                        return true;
                    }
                }
            }
            PLog.logI("PddHome.HomeInterfaceImpl", "isLinkInHome() false link is " + str, "0");
            return false;
        }
        PLog.logE(a.d, "\u0005\u00073Hd", "0");
        return false;
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public void onStart(int i) {
        PLog.logI("PddHome.HomeInterfaceImpl", "onStart scene = " + i, "0");
        for (IHome.a aVar : this.mHomeStartListeners) {
            aVar.a(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public void removeHomeOnStartListener(IHome.a aVar) {
        this.mHomeStartListeners.remove(aVar);
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public void removeHomeSwitchTabListener(IHome.b bVar) {
        this.mHomeSwitchTabListeners.remove(bVar);
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public void reset() {
        PLog.logI("PddHome.HomeInterfaceImpl", "reset", "0");
        this.mBottomTabManager = null;
        this.bottomTabLinkExtMap.clear();
        this.mHomeSwitchTabListeners.clear();
        this.mHomeStartListeners.clear();
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public void switchTab(String str, String str2) {
        PLog.logI("PddHome.HomeInterfaceImpl", "switchTab：preTab=" + str + ",curTab=" + str2, "0");
        for (IHome.b bVar : this.mHomeSwitchTabListeners) {
            if (bVar != null) {
                bVar.b(str, str2);
            }
        }
    }

    private boolean isSupportSelectedBottomSkin(int i) {
        boolean z;
        if (HomeDataManager.getSelectedTabSkinByGroup(i) != null) {
            z = true;
        } else {
            z = false;
        }
        PLog.logI("PddHome.HomeInterfaceImpl", "isSupportSelectedBottomSkin = " + z + ", group = " + i, "0");
        return z;
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public Map<String, String> getBottomTabExtMap(String str) {
        if (!TextUtils.isEmpty(str)) {
            return (Map) l.h(this.bottomTabLinkExtMap, str);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public String getBottomTabUrl(int i) {
        HomeBottomTab homeBottomTab;
        List<HomeBottomTab> list = HomeDataManager.getHomeTabList().bottom_tabs;
        if (list != null && i >= 0 && i < l.u(list) && (homeBottomTab = (HomeBottomTab) l.y(list, i)) != null) {
            return homeBottomTab.link;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public boolean isGrayMode() {
        HomePageData homePageData = DefaultHomeDataUtil.getHomePageData();
        if (homePageData != null) {
            return homePageData.isGrayMode();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public boolean isSupportSelectedBottomSkin(String str) {
        List<HomeBottomTab> list;
        if (!TextUtils.isEmpty(str) && (list = HomeDataManager.getHomeTabList().bottom_tabs) != null) {
            int u = l.u(list);
            for (int i = 0; i < u; i++) {
                HomeBottomTab homeBottomTab = (HomeBottomTab) l.y(list, i);
                if (homeBottomTab != null && e.r(str, homeBottomTab.link)) {
                    return isSupportSelectedBottomSkin(homeBottomTab.group);
                }
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public void setBottomTabExtMap(String str, Map<String, String> map) {
        if (!TextUtils.isEmpty(str) && map != null) {
            String urlPath = HomeActivityUtil.getUrlPath(str);
            if (TextUtils.isEmpty(urlPath)) {
                PLog.logE(a.d, "\u0005\u00073Hp", "0");
            } else {
                l.I(this.bottomTabLinkExtMap, urlPath, map);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome
    public void setIBottomTabManager(IHome.c cVar) {
        this.mBottomTabManager = cVar;
    }
}
