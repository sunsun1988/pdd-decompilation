package com.xunmeng.pinduoduo.chat.mall.base;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.router.ModuleService;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallPageRouterInterception implements com.xunmeng.pinduoduo.api_router.interceptor.c, ModuleService {
    private static List<String> officialMallIdList;

    private List<String> getOfficialListMallId() {
        if (officialMallIdList == null) {
            String y = com.xunmeng.pinduoduo.apollo.a.l().y("chat.platform_mall_id_config", com.xunmeng.pinduoduo.chat.api.foundation.f.e(Arrays.asList("1", "606", "320267938")));
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072YU\u0005\u0007%s", "0", y);
            officialMallIdList = com.xunmeng.pinduoduo.chat.api.foundation.f.g(y, String.class);
        }
        return officialMallIdList;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interceptor.c
    public boolean onPageIntercept(Context context, Bundle bundle) {
        ForwardProps forwardProps = (ForwardProps) bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
        if (forwardProps == null || !com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_mall_chat_page_override_6010", false)) {
            return false;
        }
        String url = forwardProps.getUrl();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Z5\u0005\u0007%s\u0005\u0007%s", "0", forwardProps.getType(), url);
        if (!TextUtils.isEmpty(url)) {
            if (getOfficialListMallId().contains(com.xunmeng.pinduoduo.aop_defensor.q.a(com.xunmeng.pinduoduo.aop_defensor.r.a(com.xunmeng.pinduoduo.api_router.interfaces.c.b(url)), "mall_id"))) {
                forwardProps.setType("official_chat");
            } else {
                forwardProps.setType("mall_chat");
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interceptor.c
    public boolean onFragmentIntercept(Context context, Bundle bundle) {
        return com.xunmeng.pinduoduo.api_router.interceptor.d.a(this, context, bundle);
    }
}
