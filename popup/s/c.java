package com.xunmeng.pinduoduo.popup.s;

import android.support.v4.app.Fragment;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface c extends com.xunmeng.pinduoduo.popup.s.a {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(c cVar);
    }

    void addListener(a aVar);

    String getCreateFrom();

    com.xunmeng.pinduoduo.popup.page.a getDelegate();

    Fragment getHostFragment();

    Map<String, String> getPageContext();

    Map<String, String> getPassThoughParams();

    Map<String, String> getReferPageContext();
}
