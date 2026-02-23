package com.xunmeng.pinduoduo.app_storage.c;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_storage.entity.StorageDeleteConfig;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static boolean G() {
        return AbTest.isTrue("switch_to_internal_storage_6760", true);
    }

    public static boolean H() {
        return AbTest.isTrue("open_report_biz_clean_size_6770", true);
    }

    public static boolean A() {
        return AbTest.instance().isFlowControl("ab_upload_storage_size_60700", true);
    }

    public static boolean B() {
        return AbTest.instance().isFlowControl("app_storage_single_file_size_super_large_60500", false);
    }

    public static boolean C() {
        return AbTest.instance().isFlowControl("device_info_sd_available_size_insufficient_60600", false);
    }

    public static boolean D() {
        if (!AbTest.instance().isFlowControl("app_storage_clear_pxq_storage_cache_64800", false) && com.aimi.android.common.build.a.Y()) {
            return false;
        }
        return true;
    }

    public static boolean E() {
        if (!AbTest.instance().isFlowControl("app_storage_migrate_upload_to_titan_65400", false) && com.aimi.android.common.build.a.Y()) {
            return false;
        }
        return true;
    }

    public static boolean F() {
        return com.xunmeng.pinduoduo.device_strategy_service.a.a();
    }

    public static List<String> a() {
        return JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("device_info.storage_report_dirs_white_list_new", com.pushsdk.a.d), String.class);
    }

    public static Map<String, List<String>> b() {
        String configuration = Configuration.getInstance().getConfiguration("device_info.biz_dirs_sum", com.pushsdk.a.d);
        Logger.logI("Pdd.StorageAbUtil", "getBizDirsSum.config:" + configuration, "0");
        Map<String, List<String>> map = (Map) JSONFormatUtils.c(configuration, new TypeToken<Map<String, List<String>>>() { // from class: com.xunmeng.pinduoduo.app_storage.c.a_2$1
        });
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    public static Map<String, Long> c() {
        String configuration = Configuration.getInstance().getConfiguration("device_info.biz_exception_info", com.pushsdk.a.d);
        Logger.logI("Pdd.StorageAbUtil", "getStorageExceptionData.config:" + configuration, "0");
        Map<String, Long> map = (Map) JSONFormatUtils.c(configuration, new TypeToken<Map<String, Long>>() { // from class: com.xunmeng.pinduoduo.app_storage.c.a_2$2
        });
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    public static boolean d() {
        return AbTest.instance().isFlowControl("app_storage_monitor_storage_exception_5920", false);
    }

    public static boolean e() {
        return AbTest.instance().isFlowControl("app_storage_auto_clear_cache_63600", false);
    }

    public static long f() {
        float c = com.xunmeng.pinduoduo.basekit.commonutil.b.c(Configuration.getInstance().getConfiguration("device_info.auto_clear_cache_size_threshold", "1"));
        if (c <= 0.0f) {
            c = 1.0f;
        }
        return c * 1024.0f * 1024.0f * 1024.0f;
    }

    public static long g() {
        float c = com.xunmeng.pinduoduo.basekit.commonutil.b.c(Configuration.getInstance().getConfiguration("device_info.total_size_exception_threshold", GalerieService.APPID_C));
        if (c <= 0.0f) {
            c = 3.0f;
        }
        return c * 1024.0f * 1024.0f;
    }

    public static long h() {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("device_info.listener_biz_storage_again_gap", "2"));
        if (a2 <= 0) {
            a2 = 2;
        }
        return a2 * 60 * 1000;
    }

    public static List<StorageDeleteConfig> i() {
        String configuration = Configuration.getInstance().getConfiguration("device_info.deprecate_storage_new", com.pushsdk.a.d);
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(configuration)) {
            Logger.logI("Pdd.StorageAbUtil", "getDeprecatedStorage.new config:" + configuration, "0");
            List fromJson2List = JSONFormatUtils.fromJson2List(configuration, StorageDeleteConfig.class);
            Iterator V = l.V(fromJson2List);
            while (V.hasNext()) {
                StorageDeleteConfig storageDeleteConfig = (StorageDeleteConfig) V.next();
                if (storageDeleteConfig != null && storageDeleteConfig.filePath != null) {
                    storageDeleteConfig.filePath = new String(com.xunmeng.pinduoduo.basekit.commonutil.a.b(storageDeleteConfig.filePath));
                }
            }
            arrayList.addAll(fromJson2List);
        }
        String configuration2 = Configuration.getInstance().getConfiguration("device_info.deprecate_storage_5820", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(configuration2)) {
            arrayList.addAll(JSONFormatUtils.fromJson2List(configuration2, StorageDeleteConfig.class));
        }
        return arrayList;
    }

    public static long j() {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("device_info.clean_cache_storage_threshold", "2"));
        if (a2 <= 0) {
            a2 = 2;
        }
        return a2 * 1024 * 1024 * 1024;
    }

    public static long k() {
        long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(Configuration.getInstance().getConfiguration("device_info.sd_card_max_size", com.pushsdk.a.d));
        if (b <= 0) {
            return 1073741824L;
        }
        return b;
    }

    public static long l() {
        long a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("device_info.available_size_threshold_5660", GalerieService.APPID_OTHERS));
        if (a2 <= 0) {
            a2 = 10;
        }
        return a2 * 1024;
    }

    public static long m() {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("device_info.clean_cache_storage_on_bg_timestamp_threshold", "24"));
        if (a2 <= 0) {
            a2 = 24;
        }
        return a2 * 60 * 60 * 1000;
    }

    public static long n() {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("device_info.clean_cache_storage_on_bg_size_threshold", "100"));
        if (a2 <= 0) {
            a2 = 100;
        }
        return a2 * 1024 * 1024;
    }

    public static boolean o() {
        return AbTest.instance().isFlowControl("app_storage_report_app_exit_clear_cache_5950", true);
    }

    public static boolean p() {
        return AbTest.instance().isFlowControl("app_storage_register_app_exit_bg_msg_5870", false);
    }

    public static boolean q() {
        return AbTest.instance().isFlowControl("app_storage_clean_cache_in_big_data_size_6340", true);
    }

    public static boolean r() {
        return h.g(m.j().y("ab_preloader_expire_launch_clear_5970", "false"));
    }

    public static long s() {
        long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(Configuration.getInstance().getConfiguration("device_info.print_file_max_size", "50"));
        if (b <= 0) {
            b = 50;
        }
        return b * 1024 * 1024;
    }

    public static List<String> t() {
        return JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("device_info.large_file_dir_black_list", com.pushsdk.a.d), String.class);
    }

    public static long u() {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("device_info.ab_storage_opt_time_threshold", "24"));
        if (a2 <= 0) {
            a2 = 24;
        }
        return a2 * 60 * 60 * 1000;
    }

    public static float v() {
        float c = com.xunmeng.pinduoduo.basekit.commonutil.b.c(Configuration.getInstance().getConfiguration("device_info.ab_storage_opt_percent_threshold", "0.16"));
        if (c <= 0.0f) {
            return 0.16f;
        }
        return c;
    }

    public static int w() {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("device_info.ab_storage_opt_comp_size", "100"));
        if (a2 <= 0) {
            a2 = 100;
        }
        return a2 * 1024 * 1024;
    }

    public static long x() {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("device_info.ab_storage_opt_xlog_clean_keep_size", "200"));
        if (a2 <= 0) {
            a2 = CommandConfig.VIDEO_DUMP;
        }
        return a2 * 1024 * 1024;
    }

    public static int y() {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("device_info.ab_storage_opt_xlog_clean_keep_days", GalerieService.APPID_C));
        if (a2 <= 0) {
            return 3;
        }
        return a2;
    }

    public static int z() {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("device_info.ab_storage_opt_xlog_default_keep_days", "5"));
        if (a2 <= 0) {
            return 5;
        }
        return a2;
    }
}
