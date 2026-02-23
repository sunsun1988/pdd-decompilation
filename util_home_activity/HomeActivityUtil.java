package com.xunmeng.pinduoduo.util_home_activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_home.HomeFragment;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.home.base.entity.HomeBottomTab;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class HomeActivityUtil {
    private static final String TAG = "PddHome.HomeActivityUtil";

    public static boolean isDifferentBottomTabs(List<HomeBottomTab> list, List<HomeBottomTab> list2) {
        int u;
        if (list2 == null) {
            return true;
        }
        if (list == null || l.u(list) == l.u(list2)) {
            if (list == null) {
                u = 0;
            } else {
                u = l.u(list);
            }
            for (int i = 0; i < u; i++) {
                if (!isSameBottomTab((HomeBottomTab) l.y(list, i), (HomeBottomTab) l.y(list2, i))) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public static boolean isInMagicWindow(Activity activity) {
        if (activity == null) {
            return false;
        }
        String configuration = activity.getResources().getConfiguration().toString();
        if (TextUtils.isEmpty(configuration)) {
            return false;
        }
        return configuration.contains("hwMultiwindow-magic") || configuration.contains("miui-magic-windows") || configuration.contains("hw-magic-windows");
    }

    public static String badgeString(int i) {
        if (i < 0) {
            return "0";
        }
        if (!com.aimi.android.common.auth.b.K()) {
            if (i > 10) {
                return "10+ ";
            }
            return String.valueOf(i);
        } else if (i > 99) {
            return "99+";
        } else {
            return String.valueOf(i);
        }
    }

    public static Fragment generateHomeFragment(Context context) {
        if (context == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075wn", "0");
            return null;
        }
        ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps("index.html");
        HomeFragment homeFragment = new HomeFragment();
        if (url2ForwardProps != null) {
            url2ForwardProps = mergeForwardProps(url2ForwardProps, generatePropsMap(false, false));
        }
        Bundle arguments = homeFragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putSerializable(BaseFragment.EXTRA_KEY_PROPS, url2ForwardProps);
        homeFragment.setArguments(arguments);
        return homeFragment;
    }

    public static Map<String, Object> generatePropsMap(boolean z, boolean z2) {
        HashMap hashMap = new HashMap(4);
        l.I(hashMap, "hide_back_button", true);
        l.I(hashMap, "IS_CREATE_MANUALLY", Boolean.valueOf(z2));
        if (z) {
            l.I(hashMap, "IS_INSET_WEBVIEW", true);
            l.I(hashMap, "IS_FAKE_ISOLATE", true);
            l.I(hashMap, "pr_page_scene", "tab");
        }
        return hashMap;
    }

    public static boolean isSameBottomTab(HomeBottomTab homeBottomTab, HomeBottomTab homeBottomTab2) {
        if (!TextUtils.equals(homeBottomTab.title, homeBottomTab2.title) || homeBottomTab.style != homeBottomTab2.style || !TextUtils.equals(homeBottomTab.image, homeBottomTab2.image) || !TextUtils.equals(homeBottomTab.image_selected, homeBottomTab2.image_selected) || !TextUtils.equals(homeBottomTab.gif_image, homeBottomTab2.gif_image)) {
            return false;
        }
        return TextUtils.equals(homeBottomTab.gif_image_selected, homeBottomTab2.gif_image_selected);
    }

    public static ForwardProps mergeForwardProps(ForwardProps forwardProps, ForwardProps forwardProps2) {
        JSONObject a2;
        JSONObject a3;
        if (forwardProps2 != null && forwardProps != null) {
            try {
                if (TextUtils.isEmpty(forwardProps.getProps())) {
                    a2 = new JSONObject();
                } else {
                    a2 = k.a(forwardProps.getProps());
                }
                if (TextUtils.isEmpty(forwardProps2.getProps())) {
                    a3 = new JSONObject();
                } else {
                    a3 = k.a(forwardProps2.getProps());
                }
                Iterator<String> keys = a3.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    a2.put(next, a3.opt(next));
                }
                forwardProps2.setProps(a2.toString());
            } catch (JSONException e) {
                PLog.e(TAG, e);
            }
            return forwardProps2;
        }
        return forwardProps;
    }

    public static ForwardProps mergeForwardProps(ForwardProps forwardProps, Map<String, Object> map) {
        JSONObject a2;
        if (map != null && forwardProps != null) {
            try {
                if (TextUtils.isEmpty(forwardProps.getProps())) {
                    a2 = new JSONObject();
                } else {
                    a2 = k.a(forwardProps.getProps());
                }
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    a2.put(entry.getKey(), entry.getValue());
                }
                forwardProps.setProps(a2.toString());
            } catch (JSONException e) {
                PLog.e(TAG, e);
            }
        }
        return forwardProps;
    }

    public static Uri replaceUriParameter(Uri uri, String str, String str2) {
        String a2;
        if (uri != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Uri.Builder clearQuery = uri.buildUpon().clearQuery();
            for (String str3 : queryParameterNames) {
                if (l.R(str3, str)) {
                    a2 = str2;
                } else {
                    a2 = q.a(uri, str3);
                }
                clearQuery.appendQueryParameter(str3, a2);
            }
            return clearQuery.build();
        }
        return uri;
    }

    public static void addJsonObjectToMap(Map<String, String> map, JsonObject jsonObject) {
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (!TextUtils.isEmpty(key) && value != null && !TextUtils.isEmpty(value.toString())) {
                    l.I(map, key, com.xunmeng.pinduoduo.basekit.util.l.b(value));
                }
            }
        }
    }

    public static BitmapDrawable getNewSizeDrawable(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = width;
        int displayDensity = (int) ((ScreenUtil.getDisplayDensity() * f) / 3.0f);
        float f2 = height;
        int displayDensity2 = (int) ((ScreenUtil.getDisplayDensity() * f2) / 3.0f);
        if (width > 0 && height > 0 && displayDensity > 0 && displayDensity2 > 0) {
            float f3 = displayDensity / f;
            float f4 = displayDensity2 / f2;
            Matrix matrix = new Matrix();
            matrix.postScale(f3, f4);
            return new BitmapDrawable(NewBaseApplication.getContext().getResources(), Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
        }
        return new BitmapDrawable(NewBaseApplication.getContext().getResources(), bitmap);
    }

    public static String getUrlPath(String str) {
        if (!TextUtils.isEmpty(str)) {
            return r.a(com.xunmeng.pinduoduo.router.utils.b.a(str)).getPath();
        }
        return null;
    }
}
