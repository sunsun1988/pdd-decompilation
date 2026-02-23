package com.xunmeng.pinduoduo.chat.daren.plugin.headBanner;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.interfaces.FavoriteService;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private HeaderBannerComponent h;
    private MsgPageProps i;
    private FavoriteService j = (FavoriteService) Router.build("route_module_service_favorite").getModuleService(FavoriteService.class);

    private void k() {
        MsgPageProps msgPageProps = this.i;
        if (msgPageProps == null) {
            return;
        }
        this.j.getFollowStatus(com.pushsdk.a.d, 1, msgPageProps.uid, new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.chat.daren.plugin.headBanner.d

            /* renamed from: a  reason: collision with root package name */
            private final c f10728a;

            @Override // com.aimi.android.common.callback.ICommonCallBack
            public void invoke(int i, Object obj) {
                this.f10728a.f(i, (JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10728a = this;
            }
        }, l("2011930"));
    }

    private Map<String, String> l(String str) {
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "page_el_sn", str);
        l.I(hashMap, "page_sn", "43569");
        return hashMap;
    }

    public void c() {
        this.j.unifyPut(com.pushsdk.a.d, 1, this.i.uid, new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.chat.daren.plugin.headBanner.e

            /* renamed from: a  reason: collision with root package name */
            private final c f10729a;

            @Override // com.aimi.android.common.callback.ICommonCallBack
            public void invoke(int i, Object obj) {
                this.f10729a.d(i, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10729a = this;
            }
        }, l("2011931"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(int i, Object obj) {
        if (i == 0) {
            if (obj instanceof JSONObject) {
                try {
                    JSONObject jSONObject = ((JSONObject) obj).getJSONObject("result");
                    if (jSONObject != null && !TextUtils.isEmpty(jSONObject.getString(ErrorPayload.STYLE_TOAST))) {
                        ToastUtil.showCustomToast(jSONObject.getString(ErrorPayload.STYLE_TOAST));
                    }
                } catch (JSONException e) {
                    PLog.logE("HeaderBannerPresenter", Log.getStackTraceString(e), "0");
                }
            }
            this.h.refreshFollowLayout(true);
            return;
        }
        ToastUtil.showCustomToast("关注失败，请稍后重试");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(int i, JSONObject jSONObject) {
        if (i == 0 && jSONObject != null) {
            this.h.refreshFollowLayout(jSONObject.optBoolean("status"));
            return;
        }
        this.h.refreshFollowLayout(true);
    }

    public c(HeaderBannerComponent headerBannerComponent, MsgPageProps msgPageProps) {
        this.h = headerBannerComponent;
        this.i = msgPageProps;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(final int i, final Object obj) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("follow", new Runnable(this, i, obj) { // from class: com.xunmeng.pinduoduo.chat.daren.plugin.headBanner.f

            /* renamed from: a  reason: collision with root package name */
            private final c f10730a;
            private final int b;
            private final Object c;

            @Override // java.lang.Runnable
            public void run() {
                this.f10730a.e(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10730a = this;
                this.b = i;
                this.c = obj;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(final int i, final JSONObject jSONObject) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("HeaderBannerPresenter#isFollowed", new Runnable(this, i, jSONObject) { // from class: com.xunmeng.pinduoduo.chat.daren.plugin.headBanner.g

            /* renamed from: a  reason: collision with root package name */
            private final c f10731a;
            private final int b;
            private final JSONObject c;

            @Override // java.lang.Runnable
            public void run() {
                this.f10731a.g(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10731a = this;
                this.b = i;
                this.c = jSONObject;
            }
        });
    }

    public void a() {
        k();
    }

    public void b() {
        k();
    }
}
