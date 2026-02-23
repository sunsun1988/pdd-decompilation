package com.xunmeng.pinduoduo.goods.util;

import android.app.Activity;
import android.support.v4.app.Fragment;
import android.view.View;
import android.view.Window;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class az {
    public static View a(Object obj) {
        Activity activity;
        Window window;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Fragment) {
            activity = ((Fragment) obj).getActivity();
        } else if (obj instanceof android.app.Fragment) {
            activity = ((android.app.Fragment) obj).getActivity();
        } else if (obj instanceof Activity) {
            activity = (Activity) obj;
        } else {
            activity = null;
        }
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.peekDecorView();
    }

    public static String b(Object obj) {
        if (obj == null) {
            return "page == null";
        }
        Activity activity = null;
        if (obj instanceof Fragment) {
            activity = ((Fragment) obj).getActivity();
        } else if (obj instanceof android.app.Fragment) {
            activity = ((android.app.Fragment) obj).getActivity();
        } else if (obj instanceof Activity) {
            activity = (Activity) obj;
        }
        if (activity == null) {
            return "activity == null";
        }
        Window window = activity.getWindow();
        if (window == null) {
            return "window == null";
        }
        if (window.peekDecorView() == null) {
            return "decorView == null";
        }
        return "ok";
    }
}
