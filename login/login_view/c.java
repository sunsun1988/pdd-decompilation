package com.xunmeng.pinduoduo.login.login_view;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private Context i;
    private String j;

    public void a() {
        NewEventTrackerUtils.with(this.i).append("page_sn", 10169).append("page_el_sn", 4908739).append(BaseFragment.EXTRA_KEY_SCENE, this.j).impr().track();
    }

    public void b() {
        NewEventTrackerUtils.with(this.i).append("page_sn", 10169).append("page_el_sn", 4908739).append(BaseFragment.EXTRA_KEY_SCENE, this.j).click().track();
    }

    public void c() {
        NewEventTrackerUtils.with(this.i).append("page_sn", 10169).append("page_el_sn", 4908728).append(BaseFragment.EXTRA_KEY_SCENE, this.j).impr().track();
    }

    public void d() {
        NewEventTrackerUtils.with(this.i).append("page_sn", 10169).append("page_el_sn", 4908728).append(BaseFragment.EXTRA_KEY_SCENE, this.j).click().track();
    }

    public void e() {
        NewEventTrackerUtils.with(this.i).append("page_sn", 10169).append("page_el_sn", 4908740).append(BaseFragment.EXTRA_KEY_SCENE, this.j).impr().track();
    }

    public void f() {
        NewEventTrackerUtils.with(this.i).append("page_sn", 10169).append("page_el_sn", 4908740).append(BaseFragment.EXTRA_KEY_SCENE, this.j).click().track();
    }

    public void g() {
        NewEventTrackerUtils.with(this.i).append("page_sn", 10169).append("page_el_sn", 4908741).append(BaseFragment.EXTRA_KEY_SCENE, this.j).impr().track();
    }

    public void h() {
        NewEventTrackerUtils.with(this.i).append("page_sn", 10169).append("page_el_sn", 4908741).append(BaseFragment.EXTRA_KEY_SCENE, this.j).click().track();
    }

    public c(Context context, String str) {
        this.i = context;
        if (TextUtils.equals(str, "17")) {
            this.j = "personal";
        } else if (TextUtils.equals(str, GalerieService.APPID_C)) {
            this.j = "chat";
        } else if (TextUtils.equals(str, "22")) {
            this.j = "live";
        } else if (TextUtils.equals(str, "23")) {
            this.j = "home_subscribe";
        } else {
            this.j = "unknown";
        }
    }
}
