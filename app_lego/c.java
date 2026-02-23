package com.xunmeng.pinduoduo.app_lego;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static void a(BaseFragment baseFragment, JSONObject jSONObject) {
        if (baseFragment != null && jSONObject != null) {
            ShareService.getInstance().showSharePopup(baseFragment.getContext(), new ai.b().f(jSONObject.optString("title", null)).g(jSONObject.optString("message", null)).i(jSONObject.optString("shareURL", null)).h(jSONObject.optString("thumbnailURL", null)).A());
        }
    }
}
