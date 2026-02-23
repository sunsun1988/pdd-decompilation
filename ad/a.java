package com.xunmeng.pinduoduo.ad;

import android.content.Context;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.router.e;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static boolean c(Context context, int i, String str) {
        return d(context, i, str, null);
    }

    public static boolean d(Context context, int i, String str, Runnable runnable) {
        if (i == 0) {
            return false;
        }
        if (i == 54001 && str != null && context != null) {
            if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_new_verify_address_4440", true)) {
                e.j(context, "verification.html?scene_type=" + str);
            }
            if (runnable != null) {
                runnable.run();
            }
            return true;
        } else if (i == 40001) {
            if (runnable != null) {
                runnable.run();
            }
            return true;
        } else {
            return false;
        }
    }

    public static void a(BaseFragment baseFragment) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(BotMessageConstants.SUCCESS_VERIFICATION_CRAWLER);
        arrayList.add(BotMessageConstants.LOGIN_STATUS_CHANGED);
        baseFragment.registerEvent(arrayList);
    }

    public static void b(BaseFragment baseFragment) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(BotMessageConstants.SUCCESS_VERIFICATION_CRAWLER);
        arrayList.add(BotMessageConstants.LOGIN_STATUS_CHANGED);
        baseFragment.unRegisterEvent(arrayList);
    }
}
