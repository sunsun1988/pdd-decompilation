package com.xunmeng.pinduoduo.popup.i;

import android.app.Activity;
import android.support.v4.app.FragmentManager;
import com.xunmeng.pinduoduo.popup.container.UniPopupContainer;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface e {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void a(boolean z);
    }

    void a();

    void a(b bVar);

    boolean a(PopupEntity popupEntity);

    void b(b bVar);

    boolean b();

    boolean c();

    Activity getActivity();

    FragmentManager getFragmentManager();

    Map<String, String> getPageContext();

    com.aimi.android.common.interfaces.c getPageContextDelegate();

    String getPageSn();

    UniPopupContainer getUniPopupContainer();
}
