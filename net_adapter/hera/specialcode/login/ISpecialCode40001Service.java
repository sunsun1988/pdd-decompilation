package com.xunmeng.pinduoduo.net_adapter.hera.specialcode.login;

import com.xunmeng.router.GlobalService;
import okhttp3.af;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface ISpecialCode40001Service extends GlobalService {
    public static final String KEY = "SpecialCode40001ServiceForRouter";

    boolean currentIsLogin();

    boolean isDowngradeResponse(String str, int i);

    boolean isNativeRequest(af afVar);

    void launchLoginIfNeed(int i, int i2, af afVar);

    boolean useLoginTokenService();
}
