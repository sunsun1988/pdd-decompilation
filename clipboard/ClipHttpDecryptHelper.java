package com.xunmeng.pinduoduo.clipboard;

import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ClipHttpDecryptHelper {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class BaseClipHttpResponseBean {
        @SerializedName("decrypt")
        public String decrypt;
        @SerializedName(Consts.ERRPR_CODE)
        public int errorCode;
        @SerializedName(Consts.ERROR_MSG)
        public String errorMsg;
        @SerializedName("success")
        public boolean success;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f13329a;
        public String b;

        public boolean c() {
            if (!TextUtils.isEmpty(this.f13329a) && !TextUtils.isEmpty(this.b)) {
                return true;
            }
            return false;
        }

        public HashMap<String, String> d() {
            HashMap<String, String> hashMap = new HashMap<>();
            l.K(hashMap, "scene_id", this.f13329a);
            l.K(hashMap, "encrypt", this.b);
            return hashMap;
        }
    }

    public static <T extends BaseClipHttpResponseBean> boolean a(a aVar, CommonCallback<T> commonCallback) {
        HashMap<String, String> c = com.xunmeng.pinduoduo.aj.c.c();
        HashMap<String, String> d = aVar.d();
        if (aVar.c() && d != null) {
            HttpCall.Builder method = HttpCall.get().method("POST");
            method.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/mashiro/pasteboard/decrypt").header(c).params(d).callback(commonCallback).build().execute();
            return true;
        }
        return false;
    }
}
