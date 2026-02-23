package com.xunmeng.pinduoduo.common_upgrade.b;

import com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback;
import com.xunmeng.basiccomponent.irisinterface.downloader.d;
import com.xunmeng.basiccomponent.irisinterface.downloader.e;
import com.xunmeng.pinduoduo.common_upgrade.upgrade.bean.BaseUpgradeInfo;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface a<T extends BaseUpgradeInfo> {
    String a();

    boolean d();

    String e();

    void f(String str);

    boolean g(e eVar);

    void h(e eVar);

    void i(Exception exc);

    int j();

    DownloadCallback<d> k();

    T l();
}
