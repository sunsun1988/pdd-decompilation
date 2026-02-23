package com.xunmeng.pinduoduo.popup.local;

import android.app.Activity;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.view.ViewGroup;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface b {
    com.xunmeng.pinduoduo.popup.highlayer.a a(Activity activity, HighLayerData highLayerData);

    com.xunmeng.pinduoduo.popup.highlayer.a b(Fragment fragment, HighLayerData highLayerData);

    com.xunmeng.pinduoduo.popup.highlayer.a c(Activity activity, ViewGroup viewGroup, FragmentManager fragmentManager, HighLayerData highLayerData);

    com.xunmeng.pinduoduo.popup.k.a d(Activity activity, a aVar);

    com.xunmeng.pinduoduo.popup.v.a e(Activity activity, Class<? extends com.xunmeng.pinduoduo.popup.template.app.a> cls, NativePopupData nativePopupData);
}
