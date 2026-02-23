package com.xunmeng.pinduoduo.app_push_base.utils;

import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.push.PushEntity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        private CharSequence c;
        private CharSequence d;

        public a(CharSequence charSequence, CharSequence charSequence2) {
            this.c = charSequence;
            this.d = charSequence2;
        }

        public CharSequence a() {
            return this.c;
        }

        public CharSequence b() {
            return this.d;
        }
    }

    public static a a(String str, String str2, String str3, String str4) {
        return new a(f(str, str2), c(str3, str4));
    }

    public static a b(PushEntity pushEntity) {
        return new a(e(pushEntity), d(pushEntity));
    }

    private static String h(PushEntity pushEntity) {
        if (pushEntity == null) {
            return com.pushsdk.a.d;
        }
        return i(pushEntity.getMessage(), pushEntity.getHw_real_message());
    }

    private static List<Integer> j() {
        ArrayList arrayList = new ArrayList();
        String configuration = Configuration.getInstance().getConfiguration("notify.hw_replace_white_list", "26,27,28,29");
        if (TextUtils.isEmpty(configuration)) {
            for (int i = 26; i <= 29; i++) {
                arrayList.add(Integer.valueOf(i));
            }
            return arrayList;
        }
        for (String str : l.k(configuration, ",")) {
            arrayList.add(Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.a(str)));
        }
        return arrayList;
    }

    private static CharSequence c(String str, String str2) {
        return i(str, str2);
    }

    private static CharSequence d(PushEntity pushEntity) {
        return h(pushEntity);
    }

    private static CharSequence e(PushEntity pushEntity) {
        return f(pushEntity.getTitle(), pushEntity.getHw_real_title());
    }

    private static CharSequence f(String str, String str2) {
        if (RomOsUtil.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072eu", "0");
            return g(str, str2);
        }
        return str;
    }

    private static String g(String str, String str2) {
        if (AbTest.instance().isFlowControl("ab_hw_replace_title_5270", true)) {
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            if (!RomOsUtil.a()) {
                return str;
            }
            if (j().contains(Integer.valueOf(Build.VERSION.SDK_INT))) {
                return str2;
            }
        }
        return str;
    }

    private static String i(String str, String str2) {
        if (AbTest.instance().isFlowControl("ab_hw_replace_message_5240", true)) {
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            if (!RomOsUtil.a()) {
                return str;
            }
            if (j().contains(Integer.valueOf(Build.VERSION.SDK_INT))) {
                return str2;
            }
        }
        return str;
    }
}
