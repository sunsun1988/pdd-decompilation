package com.xunmeng.pinduoduo.app_album.album.jsphoto;

import android.content.Context;
import android.content.Intent;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_album.album.b.a_1;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMPhoto implements android.arch.lifecycle.f, com.xunmeng.pinduoduo.interfaces.g, com.xunmeng.pinduoduo.web.o.a {
    private BaseFragment fragment;
    private boolean isGetUrl;
    private Page mPage;
    private H5ImageOption mPhotoOption;
    private g photoV2Presenter;
    private Map<String, ICommonCallBack> bridgeCallbackMap = new HashMap();
    private String myScene = "album";

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void get(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        Logger.logI("Album.AMPhoto", "album jsapi: get, data: " + data, "0");
        if (iCommonCallBack != null && data != null) {
            this.isGetUrl = false;
            Map<String, ICommonCallBack> map = this.bridgeCallbackMap;
            if (map != null) {
                l.I(map, "am_photo", iCommonCallBack);
            }
            if (!l.R(com.pushsdk.a.d, data.optString(BaseFragment.EXTRA_KEY_SCENE))) {
                this.myScene = data.optString(BaseFragment.EXTRA_KEY_SCENE);
            }
            this.mPhotoOption = (H5ImageOption) JSONFormatUtils.fromJson(data.toString(), H5ImageOption.class);
            try {
                JSONObject jSONObject = data.getJSONObject("option");
                if (jSONObject != null) {
                    this.mPhotoOption.setWidth(jSONObject.optInt("min", 720));
                    this.mPhotoOption.setMax_image_size(jSONObject.optInt("max_image_size", 122880));
                }
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            H5ImageOption h5ImageOption = this.mPhotoOption;
            if (h5ImageOption != null) {
                c.d(this.fragment, h5ImageOption.getSource(), iCommonCallBack, this.myScene);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.g
    public Context getActivityContext() {
        return this.fragment.getContext();
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getUrl(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        Logger.logI("Album.AMPhoto", "album jsapi: getUrl, data: " + data, "0");
        if (iCommonCallBack != null && data != null) {
            this.isGetUrl = true;
            Map<String, ICommonCallBack> map = this.bridgeCallbackMap;
            if (map != null) {
                l.I(map, "am_photo", iCommonCallBack);
            }
            if (!l.R(com.pushsdk.a.d, data.optString(BaseFragment.EXTRA_KEY_SCENE))) {
                this.myScene = data.optString(BaseFragment.EXTRA_KEY_SCENE);
            }
            H5ImageOption h5ImageOption = (H5ImageOption) JSONFormatUtils.fromJson(data.toString(), H5ImageOption.class);
            this.mPhotoOption = h5ImageOption;
            if (h5ImageOption != null) {
                c.d(this.fragment, h5ImageOption.getSource(), iCommonCallBack, this.myScene);
            }
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getV2(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (!check(this.fragment) && iCommonCallBack != null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        Logger.logI("Album.AMPhoto", "album jsapi: getV2, data: " + data, "0");
        if (data != null) {
            Map<String, ICommonCallBack> map = this.bridgeCallbackMap;
            if (map != null) {
                l.I(map, "am_photo", iCommonCallBack);
            }
            g gVar = new g(this.fragment, data, iCommonCallBack);
            this.photoV2Presenter = gVar;
            gVar.c();
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void multiGetWithUrl(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (!check(this.fragment) && iCommonCallBack != null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        Logger.logI("Album.AMPhoto", "album jsapi: multiGetWithUrl, data: " + data, "0");
        if (data != null) {
            Map<String, ICommonCallBack> map = this.bridgeCallbackMap;
            if (map != null) {
                l.I(map, "am_photo", iCommonCallBack);
            }
            int optInt = data.optInt("max_images_count");
            String optString = data.optString("bucket_tag");
            String optString2 = data.optString("active_color");
            if (!l.R(com.pushsdk.a.d, data.optString(BaseFragment.EXTRA_KEY_SCENE))) {
                this.myScene = data.optString(BaseFragment.EXTRA_KEY_SCENE);
            }
            c.e(this.fragment, optInt, optString2, optString, iCommonCallBack, this.myScene);
        }
    }

    @Override // com.xunmeng.pinduoduo.web.o.a
    public void onResult(int i, int i2, Intent intent) {
        g gVar;
        Logger.logI("Album.AMPhoto", "requestCode: " + i + ", resultCode: " + i2 + ", data: " + intent, "0");
        if (i != 10001 && i != 10002) {
            if (i == 1001 && i2 == -1) {
                ArrayList<String> k = com.xunmeng.pinduoduo.aop_defensor.j.k(intent, "select_result");
                ArrayList h = com.xunmeng.pinduoduo.aop_defensor.j.h(intent, "select_result_images");
                ICommonCallBack callbackFromKey = getCallbackFromKey("am_photo");
                if (callbackFromKey != null) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArray2 = new JSONArray();
                    if (k != null) {
                        Iterator V = l.V(k);
                        while (V.hasNext()) {
                            jSONArray.put((String) V.next());
                        }
                    }
                    if (h != null) {
                        Iterator V2 = l.V(h);
                        while (V2.hasNext()) {
                            a_1 a_1Var = (a_1) V2.next();
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put(BaseFragment.EXTRA_KEY_PUSH_URL, a_1Var.a());
                                jSONObject2.put("image_width", a_1Var.b());
                                jSONObject2.put("image_height", a_1Var.c());
                                jSONObject2.put("from_type", a_1Var.d());
                                jSONArray2.put(jSONObject2);
                            } catch (JSONException e) {
                                ThrowableExtension.printStackTrace(e);
                            }
                        }
                    }
                    try {
                        jSONObject.put("urls", jSONArray);
                        jSONObject.put("images", jSONArray2);
                    } catch (JSONException e2) {
                        ThrowableExtension.printStackTrace(e2);
                    }
                    callbackFromKey.invoke(0, jSONObject);
                    return;
                }
                return;
            } else if ((i == 20007 || i == 20006 || i == 20008 || i == 20005) && (gVar = this.photoV2Presenter) != null) {
                gVar.f(i, i2, intent);
                return;
            } else {
                return;
            }
        }
        new a(this, this.mPhotoOption, this.isGetUrl, this.mPage, this.myScene).onResult(i, i2, intent);
    }

    public AMPhoto(Page page) {
        this.fragment = (BaseFragment) page.l();
        this.mPage = page;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.g
    public ICommonCallBack getCallbackFromKey(String str) {
        Map<String, ICommonCallBack> map;
        if (!TextUtils.isEmpty(str) && (map = this.bridgeCallbackMap) != null) {
            return (ICommonCallBack) l.h(map, str);
        }
        return null;
    }
}
