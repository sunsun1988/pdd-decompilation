package com.xunmeng.pinduoduo.popup.u;

import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {
    public static int a() {
        if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("uni_popup").b("android.permission.ACCESS_FINE_LOCATION")) == f.a.d) {
            return 2;
        }
        if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("uni_popup").b("android.permission.ACCESS_COARSE_LOCATION")) != f.a.d) {
            return 0;
        }
        return 3;
    }

    public static int b() {
        if (com.xunmeng.pinduoduo.address.lbs.d.b(NewBaseApplication.getContext())) {
            return 1;
        }
        return 0;
    }

    public static int c() {
        boolean z;
        if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("uni_popup").d()) == f.a.d) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return 1;
        }
        return 3;
    }

    public static int d() {
        if (com.xunmeng.pinduoduo.float_window_base.d.a.a(NewBaseApplication.getContext())) {
            return 3;
        }
        return 0;
    }

    public static int e() {
        if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("uni_popup").b("android.permission.READ_CONTACTS")) == f.a.d) {
            return 1;
        }
        return 0;
    }
}
