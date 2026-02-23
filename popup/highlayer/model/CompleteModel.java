package com.xunmeng.pinduoduo.popup.highlayer.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CompleteModel {
    public static final int TYPE_BUSINESS_DISMISS_MAX = 99;
    public static final int TYPE_BUSINESS_DISMISS_MIN = 0;
    public static final int TYPE_CONFIRM_DISMISS = 1;
    public static final int TYPE_DISMISS = 0;
    public static final int TYPE_DISMISS_AND_FORWARD = 3;
    public static final int TYPE_DISMISS_WITH_HOST = 2;
    public static final int TYPE_DISMISS_WITH_HOST_AND_FORWARD = 4;
    public static final int TYPE_RECORD_DISMISS = 5;
    public static final int TYPE_SDK_BACK_PRESS = -3;
    public static final int TYPE_SDK_COMPLETE = -8;
    public static final int TYPE_SDK_DISMISS_BY_HOST = -11;
    public static final int TYPE_SDK_DISMISS_BY_TEMPLATE_PAGE_FORCE_FINISHED = -12;
    public static final int TYPE_SDK_DISMISS_MAX = -1;
    public static final int TYPE_SDK_DISMISS_MIN = -99;
    public static final int TYPE_SDK_HOST_DESTROY = -4;
    public static final int TYPE_SDK_HOST_INVISIBLE = -5;
    public static final int TYPE_SDK_HOT_UPDATE = -7;
    public static final int TYPE_SDK_LOAD_ERROR_COMMON = -2;
    public static final int TYPE_SDK_LOAD_ERROR_TIMEOUT = -1;
    public static final int TYPE_SDK_MAKE_WAY_FOR_CIPHER = -9;
    public static final int TYPE_SDK_SCREEN_EXCEPTION_DETECT = -10;
    public static final int TYPE_SDK_TOKEN_CHANGE = -6;
    public static final int TYPE_TIMEOUT_DISMISS = 6;
    @SerializedName("anim_type")
    public String animType;
    @SerializedName("transient_refer")
    public Map<String, String> referExtra;
    @SerializedName("stat_ext")
    public Map<String, String> statExt;
    @SerializedName("type")
    public int type;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    public String url;

    public CompleteModel() {
        this(0);
    }

    public CompleteModel(int i) {
        this(i, a.d);
    }

    public static boolean isBusinessDismiss(int i) {
        if (i >= 0 && i <= 99) {
            return true;
        }
        return false;
    }

    public static boolean isCommonSdkDismiss(int i) {
        if (i >= -99 && i <= -1) {
            return true;
        }
        return false;
    }

    public static CompleteModel newModel(int i) {
        return new CompleteModel(i);
    }

    public static CompleteModel newModel(int i, String str) {
        return new CompleteModel(i, str);
    }

    public ForwardModel getForwardModel() {
        ForwardModel forwardModel = new ForwardModel(this.url, this.referExtra);
        if (!TextUtils.isEmpty(this.animType)) {
            forwardModel.setAnimType(this.animType);
        }
        return forwardModel;
    }

    public CompleteModel(int i, String str) {
        this.url = a.d;
        this.referExtra = new HashMap();
        this.statExt = new HashMap();
        this.type = i;
        this.url = str;
    }

    public void setAnimType(String str) {
        this.animType = str;
    }

    public void setReferExtra(Map<String, String> map) {
        this.referExtra = map;
    }

    public String getAnimType() {
        return this.animType;
    }

    public Map<String, String> getReferExtra() {
        return this.referExtra;
    }
}
