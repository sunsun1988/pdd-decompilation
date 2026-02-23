package com.xunmeng.pinduoduo.express.util;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.express.entry.CabinetInfo;
import com.xunmeng.pinduoduo.express.entry.NewShipping;
import com.xunmeng.pinduoduo.express.entry.NewTrace;
import com.xunmeng.pinduoduo.permission.PermissionManager;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static boolean a(CabinetInfo cabinetInfo) {
        if (cabinetInfo == null || cabinetInfo.result == null || cabinetInfo.result.status != 0 || cabinetInfo.result.getCnInOutBound() == null) {
            return a.g() ? cabinetInfo == null || cabinetInfo.result == null || !(cabinetInfo.result.status == 1 || cabinetInfo.result.status == 2 || cabinetInfo.result.status == 3 || cabinetInfo.result.status == 4) : cabinetInfo == null || cabinetInfo.result == null || !(cabinetInfo.result.status == 1 || cabinetInfo.result.status == 2 || cabinetInfo.result.status == 3);
        }
        return false;
    }

    public static boolean c(NewShipping newShipping, CabinetInfo cabinetInfo) {
        if (newShipping == null || newShipping.cabinetInfo == null || com.xunmeng.pinduoduo.aop_defensor.l.u(newShipping.cabinetInfo.getPhoneProtectInfos()) <= 0 || cabinetInfo == null || a(cabinetInfo) || newShipping == null || TextUtils.isEmpty(newShipping.cabinetInfo.phone_protect_content) || d(newShipping.shippingStatus)) {
            return !(newShipping == null || newShipping.cabinetInfo == null || TextUtils.isEmpty(newShipping.cabinetInfo.phone_protect_content) || d(newShipping.shippingStatus)) || b(newShipping);
        }
        return false;
    }

    public static boolean f(Context context) {
        if (context == null || PermissionManager.hasNotificationPermission(context)) {
            return false;
        }
        if (!com.aimi.android.common.e.d.a().R()) {
            return DateUtil.differentDaysByMillisecond(System.currentTimeMillis(), com.aimi.android.common.e.d.a().L()) > 29;
        }
        com.aimi.android.common.e.d.a().S(false);
        return true;
    }

    public static boolean l(NewShipping newShipping) {
        if (newShipping == null) {
            return false;
        }
        if (newShipping.titleType != 100 || TextUtils.isEmpty(newShipping.title) || TextUtils.isEmpty(newShipping.titleUrl)) {
            return (newShipping.titleType == 200 || newShipping.titleType == 300) && !TextUtils.isEmpty(newShipping.title);
        }
        return true;
    }

    public static boolean b(NewShipping newShipping) {
        if (newShipping != null && newShipping.cabinetInfo != null && !TextUtils.isEmpty(newShipping.cabinetInfo.virtualNumber) && !TextUtils.isEmpty(newShipping.cabinetInfo.vnCabinetAddress) && !TextUtils.isEmpty(newShipping.cabinetInfo.vnProtectContent)) {
            return true;
        }
        return false;
    }

    public static boolean d(int i) {
        if (i == 10) {
            return true;
        }
        return false;
    }

    public static boolean e(NewTrace.TrackEvent trackEvent) {
        if (trackEvent != null && !TextUtils.isEmpty(trackEvent.getEventDesc())) {
            return true;
        }
        return false;
    }

    public static boolean g(NewShipping newShipping) {
        if (newShipping != null && newShipping.isShowPostmanInfo && !TextUtils.isEmpty(newShipping.postmanContact) && !TextUtils.isEmpty(newShipping.postmanInfo) && !d(newShipping.shippingStatus)) {
            return true;
        }
        return false;
    }

    public static boolean h(NewShipping newShipping) {
        if (newShipping != null && newShipping.timeForecast != null && !TextUtils.isEmpty(newShipping.timeForecast.getTypeTimeForecastDesc())) {
            return true;
        }
        return false;
    }

    public static boolean i(NewShipping newShipping) {
        if (newShipping != null && newShipping.postmanReward != null && !TextUtils.isEmpty(newShipping.postmanReward.postmanRewardTitle) && !TextUtils.isEmpty(newShipping.postmanReward.postmanRewardUrl)) {
            return true;
        }
        return false;
    }

    public static boolean j(CabinetInfo.ScanCodeInfo scanCodeInfo) {
        if (scanCodeInfo != null && scanCodeInfo.showScan && !TextUtils.isEmpty(scanCodeInfo.scanCodeDisplay)) {
            return true;
        }
        return false;
    }

    public static boolean k(NewShipping newShipping) {
        if (newShipping != null && newShipping.gisTrace != null && !TextUtils.isEmpty(newShipping.gisTrace.traces)) {
            return true;
        }
        return false;
    }
}
