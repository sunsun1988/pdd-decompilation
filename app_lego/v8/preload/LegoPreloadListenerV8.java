package com.xunmeng.pinduoduo.app_lego.v8.preload;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.lego.debug.ILegoDebugServiceCore;
import com.xunmeng.pinduoduo.router.preload.IPreloadListener;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class LegoPreloadListenerV8 implements IPreloadListener {
    public static String handleLegoUrl(Bundle bundle, String str, String str2, com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        String str3 = SystemClock.elapsedRealtime() + com.pushsdk.a.d;
        bq b = bi.b(str, str2, dVar.h());
        i.l().b(str3, b);
        bundle.putString("lego_preload_key", str3);
        b.E(null);
        return str3;
    }

    public static String handleLegoUrlWithData(Bundle bundle, String str, JSONObject jSONObject, String str2, String str3, boolean z, com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        String str4 = SystemClock.elapsedRealtime() + com.pushsdk.a.d;
        bq c = bi.c(str, str2, str3, dVar.h(), z);
        i.l().b(str4, c);
        bundle.putString("lego_preload_key", str4);
        c.E(jSONObject);
        return str4;
    }

    public static String handleSSR(Bundle bundle, JSONObject jSONObject, com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        ILegoDebugServiceCore c;
        JSONObject liveloadInfo;
        dVar.i("lego_load_process", "start handleSSR");
        String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        String n = i.n(optString, jSONObject.optString("lego_ssr_api"));
        String optString2 = jSONObject.optString("_cs_preload_id");
        try {
            if (com.xunmeng.pinduoduo.lego.dependency.a.g().e() && (c = com.xunmeng.pinduoduo.lego.v8.e.a.b().c()) != null && c.isLiveloadOn() && (liveloadInfo = c.getLiveloadInfo(n)) != null) {
                optString = cc.d(optString, liveloadInfo.optString(BaseFragment.EXTRA_KEY_PUSH_URL));
                jSONObject.put("lego_ssr_local", liveloadInfo.optString("lego_ssr_local"));
                JSONObject optJSONObject = liveloadInfo.optJSONObject("lego_index_data");
                if (optJSONObject != null) {
                    jSONObject.put("lego_index_data", optJSONObject);
                }
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        String str = SystemClock.elapsedRealtime() + com.pushsdk.a.d;
        bq a2 = bi.a(n, optString, str, dVar.h());
        if (!TextUtils.isEmpty(optString2) && (a2 instanceof v)) {
            ((v) a2).D(optString2);
        }
        if (a2.E(jSONObject)) {
            i.l().b(str, a2);
            bundle.putString("lego_preload_key", str);
            dVar.i("lego_load_process", "end handleSSR");
            return str;
        }
        dVar.i("lego_load_process", "end handleSSR");
        return null;
    }

    public static void invokeSSRPreload(Bundle bundle, JSONObject jSONObject, com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        if (bundle == null) {
            return;
        }
        bundle.putLong("_lego_router", SystemClock.elapsedRealtime());
        bundle.putLong("_lego_router_start", System.currentTimeMillis());
        preloadForSubject(bundle, jSONObject, dVar);
        bundle.putLong("_lego_preload_end", SystemClock.elapsedRealtime());
    }

    private static void preloadForSubject(Bundle bundle, JSONObject jSONObject, com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        if (bundle != null && bundle.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            ForwardProps forwardProps = (ForwardProps) bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            String props = forwardProps.getProps();
            try {
                if (!TextUtils.isEmpty(props)) {
                    jSONObject2 = new JSONObject(props);
                } else {
                    jSONObject2 = new JSONObject();
                }
                if (jSONObject != null) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        jSONObject2.putOpt(next, jSONObject.optString(next));
                    }
                }
                if (!jSONObject2.has(BaseFragment.EXTRA_KEY_PUSH_URL) && !TextUtils.isEmpty(forwardProps.getUrl())) {
                    jSONObject2.put(BaseFragment.EXTRA_KEY_PUSH_URL, forwardProps.getUrl());
                }
                String string = bundle.getString("lego_index_data");
                if (TextUtils.isEmpty(string)) {
                    jSONObject3 = null;
                } else {
                    jSONObject3 = new JSONObject(string);
                }
                jSONObject2.putOpt("lego_index_data", jSONObject3);
                handleSSR(bundle, jSONObject2, dVar);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public void preload(Bundle bundle) {
        JSONObject jSONObject;
        String str;
        String h = com.xunmeng.pinduoduo.lego.v8.utils.k.h();
        bundle.putString("lego_track_token", h);
        com.xunmeng.pinduoduo.lego.v8.utils.j jVar = new com.xunmeng.pinduoduo.lego.v8.utils.j(h);
        jVar.i("lego_load_process", "start preload");
        if (bundle != null && bundle.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            bundle.putLong("_lego_router", SystemClock.elapsedRealtime());
            bundle.putLong("_lego_router_start", System.currentTimeMillis());
            ForwardProps forwardProps = (ForwardProps) bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            if (bundle.containsKey("lego_preload_key")) {
                StringBuilder sb = new StringBuilder();
                sb.append("preload is processing, skip! ");
                if (forwardProps != null) {
                    str = forwardProps.getUrl();
                } else {
                    str = "props is null";
                }
                sb.append(str);
                com.xunmeng.pinduoduo.lego.log.d.f("legoV8.preload", sb.toString());
                return;
            }
            String props = forwardProps.getProps();
            if (!TextUtils.isEmpty(props)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(props);
                    if (!jSONObject2.has(BaseFragment.EXTRA_KEY_PUSH_URL) && !TextUtils.isEmpty(forwardProps.getUrl())) {
                        jSONObject2.put(BaseFragment.EXTRA_KEY_PUSH_URL, forwardProps.getUrl());
                    }
                    String string = bundle.getString("lego_index_data");
                    if (TextUtils.isEmpty(string)) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject(string);
                    }
                    jSONObject2.putOpt("lego_index_data", jSONObject);
                    if (!TextUtils.isEmpty(jSONObject2.optString("lego_ssr_api")) || TextUtils.isEmpty(jSONObject2.optString("lego_url"))) {
                        handleSSR(bundle, jSONObject2, jVar);
                    }
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }
        jVar.i("lego_load_process", "end preload");
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean csEnable() {
        return com.xunmeng.pinduoduo.router.preload.a.c(this);
    }

    static {
        com.xunmeng.pinduoduo.lego.util.a.b();
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean enable() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public String owner() {
        return "pdd_lego_v8_container";
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean radical() {
        return true;
    }
}
