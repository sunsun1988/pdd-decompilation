package com.xunmeng.pinduoduo.favorite.jsapi;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.j;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.f.c;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.impl.FavoriteServiceImpl;
import com.xunmeng.pinduoduo.interfaces.FavoriteService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDFavorite extends c {
    private FavoriteService favoriteService = new FavoriteServiceImpl();
    private BaseFragment fragment;

    private static HashMap<String, String> getExtraMap(JSONObject jSONObject) {
        String str;
        HashMap<String, String> hashMap = new HashMap<>(8);
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = jSONObject.opt(next);
                if (opt != null) {
                    str = opt.toString();
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(str)) {
                    l.K(hashMap, next, str);
                }
            }
        }
        return hashMap;
    }

    private String getId(int i, BridgeRequest bridgeRequest) {
        if (i == 0) {
            return bridgeRequest.optString("goods_id");
        }
        if (i == 1) {
            return bridgeRequest.optString("mall_id");
        }
        return a.d;
    }

    private void init() {
        if (this.fragment == null && (getFragment() instanceof BaseFragment)) {
            this.fragment = (BaseFragment) getFragment();
        }
    }

    @JsInterface
    public void add(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        init();
        if (this.fragment == null) {
            iCommonCallBack.invoke(60000, null);
        } else if (!j.l(NewBaseApplication.getContext())) {
            iCommonCallBack.invoke(60000, null);
        } else {
            int optInt = bridgeRequest.optInt("favorite_type");
            String optString = bridgeRequest.optString("like_from");
            String optString2 = bridgeRequest.optString("mall_sn");
            if (this.favoriteService != null) {
                if (!TextUtils.isEmpty(optString2)) {
                    this.favoriteService.mallPutWithFromV2(this.fragment.requestTag(), optString2, iCommonCallBack, optString, null);
                } else {
                    this.favoriteService.putWithFrom(this.fragment.requestTag(), optInt, getId(optInt, bridgeRequest), iCommonCallBack, optString);
                }
            }
        }
    }

    @JsInterface
    public void addAndCheckGoodToFavor(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        init();
        if (!x.c(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        String optString = bridgeRequest.optString("goods_id", a.d);
        if (TextUtils.isEmpty(optString)) {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        ((FavoriteService) Router.build("route_module_service_favorite").getModuleService(FavoriteService.class)).favAndCheck(JSONFormatUtils.json2Map(bridgeRequest.optJSONObject("extra_dic")), optString, iCommonCallBack, null);
    }

    @JsInterface
    public void cancel(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        init();
        if (this.fragment == null) {
            iCommonCallBack.invoke(60000, null);
        } else if (!j.l(NewBaseApplication.getContext())) {
            iCommonCallBack.invoke(60000, null);
        } else {
            int optInt = bridgeRequest.optInt("favorite_type");
            String optString = bridgeRequest.optString("like_from");
            String optString2 = bridgeRequest.optString("mall_sn");
            if (this.favoriteService != null) {
                if (!TextUtils.isEmpty(optString2)) {
                    this.favoriteService.mallCancelV2(this.fragment.requestTag(), optString2, iCommonCallBack, optString, null);
                } else {
                    this.favoriteService.cancel(this.fragment.requestTag(), optInt, getId(optInt, bridgeRequest), iCommonCallBack);
                }
            }
        }
    }

    @JsInterface
    public void follow(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        init();
        if (this.fragment == null) {
            iCommonCallBack.invoke(60000, null);
        } else if (!j.l(NewBaseApplication.getContext())) {
            iCommonCallBack.invoke(60000, null);
        } else {
            String optString = bridgeRequest.optString("publisher_id");
            int optInt = bridgeRequest.optInt("publisher_type");
            HashMap<String, String> extraMap = getExtraMap(bridgeRequest.optJSONObject("extra"));
            FavoriteService favoriteService = this.favoriteService;
            if (favoriteService != null) {
                favoriteService.unifyPut(this.fragment.requestTag(), optInt, optString, iCommonCallBack, extraMap);
            }
        }
    }

    @JsInterface
    public void unfollow(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        init();
        if (this.fragment == null) {
            iCommonCallBack.invoke(60000, null);
        } else if (!j.l(NewBaseApplication.getContext())) {
            iCommonCallBack.invoke(60000, null);
        } else {
            String optString = bridgeRequest.optString("publisher_id");
            int optInt = bridgeRequest.optInt("publisher_type");
            HashMap<String, String> extraMap = getExtraMap(bridgeRequest.optJSONObject("extra"));
            FavoriteService favoriteService = this.favoriteService;
            if (favoriteService != null) {
                favoriteService.unifyCancel(this.fragment.requestTag(), optInt, optString, iCommonCallBack, extraMap);
            }
        }
    }
}
