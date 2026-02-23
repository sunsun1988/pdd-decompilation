package com.xunmeng.pinduoduo.opensdk;

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class BaseSdkReq implements Serializable {
    public String appId;
    public String pkgName;
    public String pkgSignature;
    public String referrer;
    public String sdkVersion;

    public abstract boolean checkArgs();

    public abstract int getOptype();

    public abstract int getSupportFlag();

    public void fromBundle(Bundle bundle) {
        this.appId = bundle.getString("_pdd_req_app_id_");
        this.pkgName = bundle.getString("_pdd_req_pkg_name_");
        this.pkgSignature = bundle.getString("_pdd_req_pkg_signature_");
        this.sdkVersion = bundle.getString("_pdd_req_pkg_version_");
        this.referrer = bundle.getString("_pdd_req_referrer_");
    }

    public void toBundle(Bundle bundle) {
        bundle.putString("_pdd_req_app_id_", this.appId);
        bundle.putString("_pdd_req_pkg_name_", this.pkgName);
        bundle.putString("_pdd_req_pkg_signature_", this.pkgSignature);
        bundle.putString("_pdd_req_pkg_version_", this.sdkVersion);
        bundle.putInt("_pdd_op_type_", getOptype());
    }
}
