package com.xunmeng.pinduoduo.lego.service;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import com.xunmeng.router.ModuleService;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface ILegoFactory extends ModuleService {
    void callFunction(Object obj, JSONObject jSONObject) throws Exception;

    Object callFunctionWithResult(Object obj, JSONObject jSONObject) throws Exception;

    ILegoFactory customAction(int i, com.xunmeng.pinduoduo.lego.v8.g.b bVar);

    ILegoFactory customApi(b bVar);

    ILegoFactory data(JSONObject jSONObject);

    void dismiss();

    c getBundleInfo();

    Fragment getFragment();

    ILegoFactory listener(com.xunmeng.pinduoduo.lego.service.a.b bVar);

    ILegoFactory loadInto(Context context, FragmentManager fragmentManager, int i);

    ILegoFactory notNestedFragment();

    ILegoFactory pageContextDelegate(com.aimi.android.common.interfaces.c cVar);

    void sendExprEvent(String str, Object obj);

    void sendNotification(String str, Object obj);

    ILegoFactory url(String str);
}
