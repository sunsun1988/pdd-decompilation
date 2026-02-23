package com.xunmeng.pinduoduo.app_default_home.entity;

import android.text.TextUtils;
import com.aimi.android.common.util.RandomUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_common_subjects.event.ActivityElementConfig;
import com.xunmeng.pinduoduo.app_default_home.banner.ActivityBannerInfo;
import com.xunmeng.pinduoduo.app_default_home.header.HeaderModuleInfo;
import com.xunmeng.pinduoduo.app_default_home.icon.HomeIconSkin;
import com.xunmeng.pinduoduo.app_default_home.icon.QuickEntrance;
import com.xunmeng.pinduoduo.app_default_home.icon.collapse.QuickIconCollapseZone;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.app_search_common.hot.HotQueryResponse;
import com.xunmeng.pinduoduo.home.base.entity.DisplayModeInfo;
import com.xunmeng.pinduoduo.home.base.entity.HomeBottomTab;
import com.xunmeng.pinduoduo.home.base.entity.HomeTopTab;
import com.xunmeng.pinduoduo.home.base.skin.SkinConfig;
import com.xunmeng.pinduoduo.home.base.skin.SkinHomeBaseListConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomePageData {
    private static final String TAG = "HomePageData";
    private static final String USER_TYPE_NEW = "NEW_USER";
    private static final String USER_TYPE_UNKNOWN = "UNKNOW";
    @SerializedName("all_top_opts")
    private List<HomeTopTab> allTopOpts;
    @SerializedName("billion_subsidy_for_lite")
    public a billionLiteEntranceInfo;
    @SerializedName("user_homepage_new_user_coupon_vo")
    public DynamicViewEntity bottomTipEntity;
    public SkinConfig bottom_skin;
    public List<HomeBottomTab> bottom_tabs;
    public List<HomeBottomTab> buffer_bottom_tabs;
    private transient String dataListId;
    @SerializedName("display_mode")
    private int displayMode;
    @SerializedName("special_display_mode_info")
    private DisplayModeInfo displayModeInfo;
    @SerializedName("dy_module")
    public Map<String, DynamicViewEntity> dyModule;
    public List<ActivityElementConfig> floating_banner;
    @SerializedName("recommend_fresh_for_lite")
    public a freshLiteEntranceInfo;
    public SkinHomeBaseListConfig home_screen_skin;
    @SerializedName("icon_fold_zone")
    public QuickIconCollapseZone iconCollapseZone;
    public List<QuickEntrance> icon_set;
    public HomeIconSkin icon_set_skin;
    public List<ActivityBannerInfo> irregular_banner;
    @SerializedName("module_order")
    public List<HeaderModuleInfo> module_order;
    public JsonElement new_user_zone;
    public JsonElement new_user_zone_v2;
    @SerializedName("opt_user_tags")
    private List<String> optUserTags;
    @SerializedName("preload_top_tab_id_list")
    private List<String> preloadTopTabList;
    public HotQueryResponse search_bar_hot_query;
    @SerializedName("selected_bottom_skin")
    private JsonElement selectedBottomSkin;
    @SerializedName("template_ext")
    public JsonElement templateExt;
    @SerializedName("timeline_visible")
    public boolean timeLineVisible;
    public SkinConfig top_skin;
    @SerializedName("user_type")
    private String userType;
    public int top_opt_preload_num = -1;
    public transient boolean fromCache = true;
    public boolean carousel_banner_visible = true;
    @SerializedName("skin_apply_mode")
    private int skin_apply_mode = 0;

    private boolean isDoubleColumnDifferent(HomePageData homePageData, String str) {
        List<HeaderModuleInfo> list = homePageData.module_order;
        if (list == null || l.u(list) <= 0) {
            return false;
        }
        Iterator V = l.V(homePageData.module_order);
        while (V.hasNext()) {
            HeaderModuleInfo headerModuleInfo = (HeaderModuleInfo) V.next();
            if (headerModuleInfo != null && TextUtils.equals(headerModuleInfo.module_name, str)) {
                boolean z = headerModuleInfo.doubleColumn;
                boolean isDoubleColumn = isDoubleColumn(str);
                if (z == isDoubleColumn) {
                    return false;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u000722A\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(isDoubleColumn), Boolean.valueOf(headerModuleInfo.doubleColumn), str);
                return true;
            }
        }
        return false;
    }

    public String getDataListId() {
        if (TextUtils.isEmpty(this.dataListId)) {
            return h.i(Locale.US, "%08d", Integer.valueOf(RandomUtils.getInstance().nextInt(100000000)));
        }
        return this.dataListId;
    }

    public List<ActivityBannerInfo> getIrregularBannerList() {
        List<ActivityBannerInfo> list = this.irregular_banner;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public List<String> getOptUserTags() {
        if (this.optUserTags == null) {
            this.optUserTags = new ArrayList();
        }
        return this.optUserTags;
    }

    public List<String> getPreloadTopTabList() {
        if (this.preloadTopTabList == null) {
            this.preloadTopTabList = new ArrayList();
        }
        return this.preloadTopTabList;
    }

    public String getUserType() {
        String str = this.userType;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public boolean isGrayMode() {
        DisplayModeInfo displayModeInfo;
        if (this.displayMode == 1 && (displayModeInfo = this.displayModeInfo) != null && displayModeInfo.isRightTime()) {
            return true;
        }
        return false;
    }

    public void parse() {
        Map<String, DynamicViewEntity> map = this.dyModule;
        if (map != null && l.M(map) > 0) {
            Iterator<Map.Entry<String, DynamicViewEntity>> it = this.dyModule.entrySet().iterator();
            while (it.hasNext()) {
                DynamicViewEntity value = it.next().getValue();
                if (!com.xunmeng.pinduoduo.app_dynamic_view.e.e.b(value) || !com.xunmeng.pinduoduo.app_dynamic_view.a.a.b(value.getDynamicTemplateEntity())) {
                    it.remove();
                }
            }
        }
    }

    public static boolean isSupportRenderCallback(DynamicViewEntity dynamicViewEntity) {
        DynamicTemplateEntity dynamicTemplateEntity = dynamicViewEntity.getDynamicTemplateEntity();
        if (dynamicTemplateEntity == null) {
            return false;
        }
        return com.xunmeng.pinduoduo.basekit.util.l.s(dynamicTemplateEntity.getFileInfo(), "render_callback", false);
    }

    public int getGrayModeGoodsCount() {
        DisplayModeInfo displayModeInfo;
        if (!isGrayMode() || (displayModeInfo = this.displayModeInfo) == null) {
            return 0;
        }
        return Math.max(displayModeInfo.getGrayGoodsCount(), 0);
    }

    public boolean isDoubleColumn(String str) {
        List<HeaderModuleInfo> list;
        if (!com.xunmeng.pinduoduo.app_default_home.util.b.c() || (list = this.module_order) == null || l.u(list) <= 0) {
            return false;
        }
        Iterator V = l.V(this.module_order);
        while (V.hasNext()) {
            HeaderModuleInfo headerModuleInfo = (HeaderModuleInfo) V.next();
            if (headerModuleInfo != null && TextUtils.equals(str, headerModuleInfo.module_name)) {
                return headerModuleInfo.doubleColumn;
            }
        }
        return false;
    }

    public boolean isNewUser() {
        if (!l.R(getUserType(), USER_TYPE_NEW) && !l.R(getUserType(), USER_TYPE_UNKNOWN)) {
            return false;
        }
        return true;
    }

    public boolean mergeDyModule(Map<String, DynamicViewEntity> map, String str, boolean z) {
        DynamicViewEntity dynamicViewEntity;
        if (TextUtils.isEmpty(str)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007231", "0");
            return false;
        }
        if (l.M(map) > 0 && (dynamicViewEntity = (DynamicViewEntity) l.h(map, str)) != null) {
            if (z) {
                if (this.dyModule == null) {
                    this.dyModule = new HashMap();
                }
                l.I(this.dyModule, str, dynamicViewEntity);
                return true;
            }
            Map<String, DynamicViewEntity> map2 = this.dyModule;
            if (map2 != null && l.h(map2, str) != null) {
                l.I(this.dyModule, str, dynamicViewEntity);
                return true;
            }
        }
        return false;
    }

    public boolean mergePartModuleData(HomePageData homePageData, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000722q", "0");
            return false;
        }
        PLog.logI(TAG, str, "0");
        List asList = Arrays.asList(l.k(str, ","));
        if (l.u(asList) <= 0) {
            return false;
        }
        Iterator V = l.V(asList);
        boolean z2 = false;
        while (V.hasNext()) {
            String str2 = (String) V.next();
            if (!TextUtils.isEmpty(str2)) {
                boolean z3 = true;
                if (l.R("new_user_zone", str2)) {
                    JsonElement jsonElement = homePageData.new_user_zone;
                    if (jsonElement != null && !jsonElement.isJsonNull() && com.xunmeng.pinduoduo.basekit.util.l.i(jsonElement, "template_name") != null) {
                        if (this.new_user_zone != null) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u000722r", "0");
                        } else {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u000722s", "0");
                        }
                        this.new_user_zone = jsonElement;
                    } else {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000722t", "0");
                        this.new_user_zone = null;
                    }
                    z2 = true;
                } else {
                    Map<String, DynamicViewEntity> map = homePageData.dyModule;
                    if (map != null && l.h(map, str2) != null) {
                        if (com.xunmeng.pinduoduo.app_default_home.util.b.g() && isDoubleColumnDifferent(homePageData, str2)) {
                            return false;
                        }
                        PLog.logI(TAG, "refresh dyModule, moduleName = " + str2, "0");
                        if (!mergeDyModule(homePageData.dyModule, str2, z) && !z2) {
                            z3 = false;
                        }
                        z2 = z3;
                    }
                }
            }
        }
        return z2;
    }

    public void setDataListId(String str) {
        this.dataListId = str;
    }

    public void setPreloadTopTabList(List<String> list) {
        this.preloadTopTabList = list;
    }

    public List<HomeTopTab> getAllTopOpts() {
        return this.allTopOpts;
    }

    public int getDisplayMode() {
        return this.displayMode;
    }

    public DisplayModeInfo getDisplayModeInfo() {
        return this.displayModeInfo;
    }

    public JsonElement getSelectedBottomSkin() {
        return this.selectedBottomSkin;
    }

    public int getSkinMode() {
        return this.skin_apply_mode;
    }
}
