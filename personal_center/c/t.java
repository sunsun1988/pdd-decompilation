package com.xunmeng.pinduoduo.personal_center.c;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.personal_center.entity.UserBannerData;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class t extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public View f19156a;
    public UserBannerData b;
    public Context c;
    private View h;
    private m i;
    private com.xunmeng.pinduoduo.app_dynamic_view.b.d j;

    public static boolean d(UserBannerData userBannerData) {
        if (userBannerData != null && !TextUtils.isEmpty(userBannerData.name) && !TextUtils.isEmpty(userBannerData.url)) {
            return true;
        }
        return false;
    }

    public void e(UserBannerData userBannerData) {
        if (userBannerData != null && com.xunmeng.pinduoduo.app_dynamic_view.e.e.b(userBannerData) && com.xunmeng.pinduoduo.app_dynamic_view.a.a.b(userBannerData.getDynamicTemplateEntity())) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f19156a, 0);
            f(userBannerData.trackInfo).impr().track();
            this.b = userBannerData;
            if (this.i == null) {
                this.i = new m();
            }
            if (!com.xunmeng.pinduoduo.personal_center.util.a.b()) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f19156a.getLayoutParams();
                marginLayoutParams.height = ScreenUtil.dip2px(61.0f);
                this.f19156a.setLayoutParams(marginLayoutParams);
            }
            float displayWidth = ScreenUtil.getDisplayWidth(this.c) / 5;
            float dip2px = ((this.b.index * displayWidth) + (displayWidth / 2.0f)) - ScreenUtil.dip2px(5.0f);
            JSONObject jSONObjectData = this.b.getJSONObjectData();
            if (jSONObjectData != null) {
                try {
                    jSONObjectData.put("tips_margin_left", ScreenUtil.px2dip(dip2px));
                    jSONObjectData.put("native_compress_zone", com.xunmeng.pinduoduo.personal_center.util.h.b());
                } catch (JSONException e) {
                    Logger.e("UserBannerHolder", e);
                }
            }
            com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> a2 = this.i.a(this.h, this.b);
            int displayWidth2 = ScreenUtil.getDisplayWidth(this.c);
            int b = com.xunmeng.pinduoduo.personal_center.util.i.a(this.b, new com.xunmeng.pinduoduo.app_dynamic_view.e.a(displayWidth2, 0)).b();
            if (b == 0) {
                b = ScreenUtil.dip2px(61.0f);
            }
            a2.al(this.j);
            a2.u(displayWidth2, b);
            a2.bindData(this.b);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.f19156a, 8);
    }

    public void g(String str) {
        UserBannerData userBannerData = this.b;
        if (userBannerData != null && TextUtils.equals(str, userBannerData.name)) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Personal, "UserBannerHolder#hide", new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.c.t.2
                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(t.this.f19156a, 8);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t.this.f19156a.getLayoutParams();
                    marginLayoutParams.height = 0;
                    t.this.f19156a.setLayoutParams(marginLayoutParams);
                }
            }, 1000L);
        }
    }

    public t(View view) {
        super(view);
        this.j = new com.xunmeng.pinduoduo.app_dynamic_view.b.d() { // from class: com.xunmeng.pinduoduo.personal_center.c.t.1
            @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.d
            public void b(Context context, List<Object> list) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074mb", "0");
                ThreadPool.getInstance().uiTask(ThreadBiz.Personal, "UserBannerHolder#OnCustomNotification", new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.c.t.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (t.this.b == null) {
                            return;
                        }
                        t.this.f(t.this.b.trackInfo).click().track();
                        if (!TextUtils.isEmpty(t.this.b.url)) {
                            RouterService.getInstance().builder(t.this.c, t.this.b.url).E().r();
                            t.this.g(t.this.b.name);
                        }
                    }
                });
            }
        };
        this.c = view.getContext();
        this.f19156a = view.findViewById(R.id.pdd_res_0x7f090fa6);
        this.h = view.findViewById(R.id.pdd_res_0x7f091da3);
    }

    public IEventTrack.Builder f(JsonElement jsonElement) {
        IEventTrack.Builder with = ITracker.event().with(this.c);
        if (jsonElement != null) {
            try {
                for (Map.Entry<String, JsonElement> entry : jsonElement.getAsJsonObject().entrySet()) {
                    with.append(entry.getKey(), entry.getValue().getAsString());
                }
            } catch (Exception e) {
                Logger.e("UserBannerHolder", e);
            }
        }
        return with;
    }
}
