package com.xunmeng.pinduoduo.chat.datasdk.b;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.IGlobalNotificationViewHolderService;
import com.xunmeng.pinduoduo.chat.datasdk.b.a;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10809a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.datasdk.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0531a {
        void a(int i);
    }

    public static void b(final GlobalEntity globalEntity, final ForwardProps forwardProps, final InterfaceC0531a interfaceC0531a) {
        if (!d.c(new Object[]{globalEntity, forwardProps, interfaceC0531a}, null, f10809a, true, 5155).f1422a && com.aimi.android.common.auth.b.K() && globalEntity != null) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("ShowNotificationHelper#show", new Runnable(globalEntity, forwardProps, interfaceC0531a) { // from class: com.xunmeng.pinduoduo.chat.datasdk.b.b

                /* renamed from: a  reason: collision with root package name */
                private final GlobalEntity f10810a;
                private final ForwardProps b;
                private final a.InterfaceC0531a c;

                @Override // java.lang.Runnable
                public void run() {
                    a.f(this.f10810a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10810a = globalEntity;
                    this.b = forwardProps;
                    this.c = interfaceC0531a;
                }
            });
        }
    }

    public static com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a c(int i) {
        e c = d.c(new Object[]{new Integer(i)}, null, f10809a, true, 5157);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a) c.b;
        }
        if (i != 1) {
            if (i != 7) {
                if (i != 10) {
                    if (i != 11) {
                        return null;
                    }
                    return new com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a() { // from class: com.xunmeng.pinduoduo.chat.datasdk.b.a.4
                        public static com.android.efix.a b;

                        @Override // com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a
                        public void a(GlobalEntity globalEntity, Context context) {
                            if (d.c(new Object[]{globalEntity, context}, this, b, false, 5156).f1422a) {
                                return;
                            }
                            JsonObject jsonObject = new JsonObject();
                            jsonObject.addProperty("host_id", globalEntity.getUid());
                            jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_NICKNAME, globalEntity.getName());
                            jsonObject.addProperty("avatar", globalEntity.getLogo());
                            JsonObject jsonObject2 = new JsonObject();
                            jsonObject2.add("chat_detail_ddmc", jsonObject);
                            String jsonObject3 = jsonObject2.toString();
                            ForwardProps forwardProps = new ForwardProps(PageUrlJoint.pageUrlWithSuffix("chat_detail_ddmc.html") + "host_id=" + globalEntity.getUid() + "&ts=" + System.currentTimeMillis());
                            forwardProps.setType("chat_detail_ddmc");
                            forwardProps.setProps(jsonObject3);
                            com.xunmeng.pinduoduo.router.a.a(forwardProps, "status_bar_notification");
                            com.xunmeng.pinduoduo.router.e.a(context, forwardProps, null);
                        }
                    };
                }
                return new com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a() { // from class: com.xunmeng.pinduoduo.chat.datasdk.b.a.1
                    public static com.android.efix.a b;

                    @Override // com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a
                    public void a(GlobalEntity globalEntity, Context context) {
                        if (d.c(new Object[]{globalEntity, context}, this, b, false, 5152).f1422a) {
                            return;
                        }
                        RouterService.getInstance().go(NewBaseApplication.getContext(), com.xunmeng.pinduoduo.router.a.b(new Uri.Builder().path("unique_logistic_chat.html").build().toString(), "status_bar_notification"), null);
                    }
                };
            }
            return new com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a() { // from class: com.xunmeng.pinduoduo.chat.datasdk.b.a.2
                public static com.android.efix.a b;

                @Override // com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a
                public void a(GlobalEntity globalEntity, Context context) {
                    if (d.c(new Object[]{globalEntity, context}, this, b, false, 5154).f1422a) {
                        return;
                    }
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("target_uin", globalEntity.getUid());
                    jsonObject.addProperty("avatar", globalEntity.getLogo());
                    jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_NICKNAME, globalEntity.getName());
                    ForwardProps forwardProps = new ForwardProps("pdd_chat_live_expert.html");
                    forwardProps.setType("pdd_chat_live_expert");
                    forwardProps.setProps(jsonObject.toString());
                    com.xunmeng.pinduoduo.router.a.a(forwardProps, "status_bar_notification");
                    com.xunmeng.pinduoduo.router.e.a(context, forwardProps, null);
                    NewEventTrackerUtils.with(NewBaseApplication.getContext()).pageElSn(2191468).click().track();
                }
            };
        }
        return new com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a() { // from class: com.xunmeng.pinduoduo.chat.datasdk.b.a.3
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a
            public void a(GlobalEntity globalEntity, Context context) {
                if (d.c(new Object[]{globalEntity, context}, this, b, false, 5153).f1422a || a.d(globalEntity, context)) {
                    return;
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("from", "global_notification");
                jsonObject.addProperty("mall_avatar", globalEntity.getLogo());
                jsonObject.addProperty("mall_id", globalEntity.getUid());
                jsonObject.addProperty("mall_name", globalEntity.getName());
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.add("chat", jsonObject);
                String jsonObject3 = jsonObject2.toString();
                ForwardProps forwardProps = new ForwardProps(PageUrlJoint.pageUrlWithSuffix("chat_detail.html") + "mall_id=" + globalEntity.getUid() + "&ts=" + System.currentTimeMillis());
                forwardProps.setType("chat");
                forwardProps.setProps(jsonObject3);
                com.xunmeng.pinduoduo.router.a.a(forwardProps, "status_bar_notification");
                com.xunmeng.pinduoduo.router.e.a(context, forwardProps, null);
            }
        };
    }

    public static boolean d(GlobalEntity globalEntity, Context context) {
        e c = d.c(new Object[]{globalEntity, context}, null, f10809a, true, 5159);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!com.xunmeng.pinduoduo.chat.base.c.a.q() || TextUtils.equals(globalEntity.getUid(), h()) || !TextUtils.equals(m.j().y("app_chat_enable_float_layer_mall_chat", "false"), "true")) {
            return false;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("from", "global_notification");
        jsonObject.addProperty("mall_avatar", globalEntity.getLogo());
        jsonObject.addProperty("mall_id", globalEntity.getUid());
        jsonObject.addProperty("mall_name", globalEntity.getName());
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("chat", jsonObject);
        String jsonObject3 = jsonObject2.toString();
        ForwardProps forwardProps = new ForwardProps(PageUrlJoint.pageUrlWithSuffix("mall_chat_float_layer.html") + "activity_style_=1&mall_id=" + globalEntity.getUid() + "&ts=" + System.currentTimeMillis());
        forwardProps.setType("mall_chat_float_layer");
        forwardProps.setProps(jsonObject3);
        com.xunmeng.pinduoduo.router.a.a(forwardProps, "status_bar_notification");
        Bundle bundle = new Bundle();
        bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity_style_", 1);
            RouterService.getInstance().builder(context, "mall_chat_float_layer.html").s(jSONObject).C(0, 0).A(bundle).r();
            return true;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private static String h() {
        e c = d.c(new Object[0], null, f10809a, true, 5158);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (NewAppConfig.c()) {
            return "1";
        }
        return "606";
    }

    public static synchronized void e(int i, com.xunmeng.pinduoduo.chat.api.service.globalNotificationService.a aVar) {
        synchronized (a.class) {
            if (d.c(new Object[]{new Integer(i), aVar}, null, f10809a, true, 5160).f1422a) {
                return;
            }
            if (aVar == null) {
                return;
            }
            ((IGlobalNotificationViewHolderService) Router.build("GlobalNotificationViewHolder").getGlobalService(IGlobalNotificationViewHolderService.class)).addNotificationClickListener(i, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(GlobalEntity globalEntity, InterfaceC0531a interfaceC0531a) {
        try {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("ShowNotificationHelper", "showDarenNotification  foreground:" + f.e(globalEntity));
            com.xunmeng.pinduoduo.chat.api.a.a.f(globalEntity, c(globalEntity.getType()));
            if (interfaceC0531a != null) {
                interfaceC0531a.a(0);
            }
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ShowNotificationHelper", com.pushsdk.a.d + l.s(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(final GlobalEntity globalEntity, ForwardProps forwardProps, final InterfaceC0531a interfaceC0531a) {
        if (!AppUtils.a(NewBaseApplication.getContext())) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("ShowNotificationHelper", "showNotification background:" + f.e(globalEntity));
            com.xunmeng.pinduoduo.chat.base.a.a.b().c(globalEntity, forwardProps);
            if (interfaceC0531a != null) {
                interfaceC0531a.a(1);
                return;
            }
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ShowNotificationHelper#foreground", new Runnable(globalEntity, interfaceC0531a) { // from class: com.xunmeng.pinduoduo.chat.datasdk.b.c

            /* renamed from: a  reason: collision with root package name */
            private final GlobalEntity f10811a;
            private final a.InterfaceC0531a b;

            @Override // java.lang.Runnable
            public void run() {
                a.g(this.f10811a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10811a = globalEntity;
                this.b = interfaceC0531a;
            }
        });
    }
}
