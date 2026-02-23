package com.xunmeng.pinduoduo.chat.camera.c;

import android.app.Activity;
import android.os.Build;
import com.xunmeng.pinduoduo.basekit.c.d;
import com.xunmeng.pinduoduo.basekit.c.f;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public int f9739a;
    public int b;

    private boolean c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 24 && activity.isInMultiWindowMode()) {
            return true;
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_camera_multi_window_6310", true) && f.d(activity)) {
            return true;
        }
        return false;
    }

    public a(Activity activity) {
        this.f9739a = 1080;
        this.b = 1920;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_camera_opt_folder_6040", true) && d.b() != -1) {
            this.f9739a = ScreenUtil.getDisplayWidth(activity);
            this.b = ScreenUtil.getDisplayHeight(activity);
        } else if (Build.VERSION.SDK_INT >= 17 && com.xunmeng.pinduoduo.chat.camera.b.a.a()) {
            if (c(activity)) {
                this.f9739a = Math.max(ScreenUtil.getDisplayWidth(activity), this.f9739a);
                this.b = Math.max(ScreenUtil.getDisplayHeight(activity), this.b);
                return;
            }
            this.f9739a = ScreenUtil.getFullScreenWidth(activity);
            this.b = ScreenUtil.getFullScreenHeight(activity);
        }
    }
}
