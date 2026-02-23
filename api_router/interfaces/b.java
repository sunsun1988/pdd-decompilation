package com.xunmeng.pinduoduo.api_router.interfaces;

import android.content.Context;
import android.support.v4.app.Fragment;
import com.aimi.android.common.entity.ForwardProps;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface b {
    Fragment createFragment(Context context, ForwardProps forwardProps);

    Fragment createRouterFragment(Context context, ForwardProps forwardProps);

    Map<String, com.xunmeng.pinduoduo.router.e.a> getCurUrlTranLinkCallbackMap();

    ForwardProps getForwardProps(String str, Map<String, Object> map);

    ForwardProps getForwardProps(String str, JSONObject jSONObject);

    Fragment getFragment(Context context, String str, JSONObject jSONObject);

    String getLastBootUrl();

    String getLastDeeplink(int i);

    String getLastDeeplinkInterceptId();

    String getSourceApplication();

    boolean go(Context context, String str, Map<String, String> map);

    boolean go(d dVar);

    void reportDeepLink(String str, String str2, String str3);

    boolean rewrite(Context context, boolean z);

    void setLastBootUrl(String str);

    void setLastDeeplink(String str);

    void setLastDeeplinkInterceptId();

    void setSourceApplication(String str);

    ForwardProps url2ForwardProps(String str);

    void url2ForwardPropsWithUrlTrans(String str, com.xunmeng.pinduoduo.router.e.a aVar);

    void url2ForwardPropsWithUrlTrans(String str, String str2, com.xunmeng.pinduoduo.router.e.a aVar);

    void url2ForwardPropsWithUrlTrans(String str, String str2, com.xunmeng.pinduoduo.router.e.a aVar, com.xunmeng.pinduoduo.router.e.b bVar);
}
