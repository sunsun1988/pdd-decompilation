package com.xunmeng.pinduoduo.social.common.util;

import android.content.Context;
import android.content.ContextWrapper;
import android.support.v4.app.Fragment;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bn {
    private static String c(BaseActivity baseActivity) {
        if (baseActivity == null) {
            return null;
        }
        Fragment currentFragment = baseActivity.currentFragment();
        if (currentFragment instanceof PDDFragment) {
            return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((PDDFragment) currentFragment).getPageContext()).h(bo.f22135a).j(null);
        }
        return null;
    }

    public static String a(Context context) {
        if (context instanceof BaseActivity) {
            return c((BaseActivity) context);
        }
        if (context instanceof ContextWrapper) {
            a(((ContextWrapper) context).getBaseContext());
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String b(Map map) {
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "page_sn");
    }
}
