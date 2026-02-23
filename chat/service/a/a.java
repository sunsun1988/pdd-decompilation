package com.xunmeng.pinduoduo.chat.service.a;

import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.datasdk.b.a;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.foundation.utils.av;
import com.xunmeng.pinduoduo.chat.foundation.utils.z;
import com.xunmeng.pinduoduo.chat.mallsdk.i;
import com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.MallRecordInfo;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MallUserInfo;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.pinduoduo.entity.SimpleMallInfo;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static Pair<GlobalEntity, ForwardProps> q(String str, LstMessage lstMessage, String str2, String str3) {
        if (lstMessage != null) {
            String uid = lstMessage.getFrom().getUid();
            if (TextUtils.equals(lstMessage.getFrom().getUid(), "8")) {
                if (TextUtils.isEmpty(str3)) {
                    str3 = "物流客服";
                }
                if (TextUtils.isEmpty(str2)) {
                    str2 = lstMessage.getAvatar();
                }
            }
            GlobalEntity globalEntity = new GlobalEntity();
            int o = o(str);
            globalEntity.setType(o);
            globalEntity.setUid(uid);
            globalEntity.setName(str3);
            globalEntity.setLogo(str2);
            globalEntity.setMsg(s(lstMessage));
            globalEntity.setSendTime(TimeStamp.getRealLocalTimeV2());
            d(o, globalEntity);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("target_uin", globalEntity.getUid());
            jsonObject.addProperty("avatar", globalEntity.getLogo());
            jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_NICKNAME, globalEntity.getName());
            jsonObject.addProperty("host_id", globalEntity.getUid());
            ForwardProps p = p(str);
            if (p == null) {
                return null;
            }
            p.setProps(jsonObject.toString());
            return new Pair<>(globalEntity, p);
        }
        return null;
    }

    public static void d(int i, GlobalEntity globalEntity) {
        if (i == 10 || i == 7 || i == 1 || i == 11) {
            com.xunmeng.pinduoduo.chat.datasdk.b.a.e(i, com.xunmeng.pinduoduo.chat.datasdk.b.a.c(i));
        }
    }

    private static void l(LstMessage lstMessage) {
        if (lstMessage != null) {
            String uid = lstMessage.getFrom().getUid();
            if (!l.R(uid, com.aimi.android.common.auth.b.g())) {
                GlobalEntity globalEntity = new GlobalEntity();
                globalEntity.setType(1);
                globalEntity.setUid(uid);
                globalEntity.setName(lstMessage.getMall_name());
                globalEntity.setLogo(lstMessage.getLogo());
                globalEntity.setMsg(s(lstMessage));
                MallUserInfo b = b(lstMessage);
                if (z.c() && b != null && !TextUtils.isEmpty(b.getNickname()) && !TextUtils.isEmpty(b.getAvatar()) && !TextUtils.isEmpty(lstMessage.getMall_name())) {
                    globalEntity.setLogo(b.getAvatar());
                    globalEntity.setName(av.a(lstMessage.getMall_name(), 10, com.pushsdk.a.d) + "·" + b.getNickname());
                }
                globalEntity.setSendTime(TimeStamp.getRealLocalTimeV2());
                d(1, globalEntity);
                com.xunmeng.pinduoduo.chat.api.a.a.f(globalEntity, com.xunmeng.pinduoduo.chat.datasdk.b.a.c(1));
                t.a(90465, 66, 1);
            }
        }
    }

    private static MallRecordInfo n(String str) {
        PLog.logD("ChatShowNotificationHelper", "no local mall info " + str, "0");
        String call = HttpCall.get().url(com.xunmeng.pinduoduo.t.a.w(str)).method("get").header(com.xunmeng.pinduoduo.t.a.c()).build().call();
        PLog.logD("ChatShowNotificationHelper", "response " + call, "0");
        if (!TextUtils.isEmpty(call) && m(call)) {
            List g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(call, SimpleMallInfo.class);
            if (l.u(g) > 0) {
                SimpleMallInfo simpleMallInfo = (SimpleMallInfo) l.y(g, 0);
                MallRecordInfo mallRecordInfo = new MallRecordInfo();
                mallRecordInfo.setMallId(simpleMallInfo.getMallId());
                mallRecordInfo.setMallName(simpleMallInfo.getMallName());
                mallRecordInfo.setMallAvatar(simpleMallInfo.getLogo());
                i.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).e().h(mallRecordInfo);
                return mallRecordInfo;
            }
            return null;
        }
        return null;
    }

    public static void a(final LstMessage lstMessage) {
        final String mall_id = lstMessage.getFrom().getMall_id();
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ChatShowNotificationHelper#showNewNotification", new Runnable(mall_id, lstMessage) { // from class: com.xunmeng.pinduoduo.chat.service.a.b

            /* renamed from: a  reason: collision with root package name */
            private final String f12784a;
            private final LstMessage b;

            @Override // java.lang.Runnable
            public void run() {
                a.g(this.f12784a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12784a = mall_id;
                this.b = lstMessage;
            }
        });
    }

    public static MallUserInfo b(LstMessage lstMessage) {
        if (z.c() && lstMessage != null && !z.d()) {
            return i.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(2)).b().l(lstMessage.getMallId(), lstMessage.getFrom().getCs_uid());
        }
        return null;
    }

    public static void c(final String str, final LstMessage lstMessage, final String str2, final String str3) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ChatShowNotificationHelper#showDataSDKNotification", new Runnable(str, lstMessage, str2, str3) { // from class: com.xunmeng.pinduoduo.chat.service.a.c

            /* renamed from: a  reason: collision with root package name */
            private final String f12785a;
            private final LstMessage b;
            private final String c;
            private final String d;

            @Override // java.lang.Runnable
            public void run() {
                a.e(this.f12785a, this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12785a = str;
                this.b = lstMessage;
                this.c = str2;
                this.d = str3;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(String str, final LstMessage lstMessage, String str2, String str3) {
        Pair<GlobalEntity, ForwardProps> q = q(str, lstMessage, str2, str3);
        if (q != null) {
            com.xunmeng.pinduoduo.chat.datasdk.b.a.b((GlobalEntity) q.first, (ForwardProps) q.second, new a.InterfaceC0531a(lstMessage) { // from class: com.xunmeng.pinduoduo.chat.service.a.d
                private final LstMessage b;

                @Override // com.xunmeng.pinduoduo.chat.datasdk.b.a.InterfaceC0531a
                public void a(int i) {
                    a.r(this.b.getMsg_id());
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = lstMessage;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(String str, final LstMessage lstMessage) {
        MallRecordInfo f = i.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).e().f(str);
        if (f == null) {
            f = n(str);
        }
        if (f != null) {
            lstMessage.setMall_name(f.getMallName());
            lstMessage.setLogo(f.getMallAvatar());
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "ChatShowNotificationHelper#showNewNotification2", new Runnable(lstMessage) { // from class: com.xunmeng.pinduoduo.chat.service.a.e

            /* renamed from: a  reason: collision with root package name */
            private final LstMessage f12786a;

            @Override // java.lang.Runnable
            public void run() {
                a.h(this.f12786a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12786a = lstMessage;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(final LstMessage lstMessage) {
        if (com.aimi.android.common.g.c.f().g()) {
            PLog.logI("ChatShowNotificationHelper", "showNewNotification background:" + com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage), "0");
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ChatShowNotificationHelper#showNewNotification3", new Runnable(lstMessage) { // from class: com.xunmeng.pinduoduo.chat.service.a.f

                /* renamed from: a  reason: collision with root package name */
                private final LstMessage f12787a;

                @Override // java.lang.Runnable
                public void run() {
                    a.j(this.f12787a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12787a = lstMessage;
                }
            });
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ChatShowNotificationHelper#showNewNotification5", new Runnable(lstMessage) { // from class: com.xunmeng.pinduoduo.chat.service.a.g

            /* renamed from: a  reason: collision with root package name */
            private final LstMessage f12788a;

            @Override // java.lang.Runnable
            public void run() {
                a.i(this.f12788a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12788a = lstMessage;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void i(LstMessage lstMessage) {
        if (!com.aimi.android.common.auth.b.K()) {
            return;
        }
        PLog.logI("ChatShowNotificationHelper", "showNewNotification  foreground:" + com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage), "0");
        try {
            l(lstMessage);
        } catch (Exception e) {
            PLog.e("ChatShowNotificationHelper", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(final LstMessage lstMessage) {
        final String str;
        MallUserInfo b = b(lstMessage);
        final String str2 = null;
        if (b != null) {
            str = b.getAvatar();
        } else {
            str = null;
        }
        if (b != null) {
            str2 = b.getNickname();
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "ChatShowNotificationHelper#showNewNotification4", new Runnable(lstMessage, str, str2) { // from class: com.xunmeng.pinduoduo.chat.service.a.h

            /* renamed from: a  reason: collision with root package name */
            private final LstMessage f12789a;
            private final String b;
            private final String c;

            @Override // java.lang.Runnable
            public void run() {
                a.k(this.f12789a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12789a = lstMessage;
                this.b = str;
                this.c = str2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k(LstMessage lstMessage, String str, String str2) {
        com.xunmeng.pinduoduo.chat.base.a.a.b().d(com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage), 1, str, str2);
        t.a(90465, 67, 1);
    }

    private static boolean m(String str) {
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_fix_error_response_6090", true) || !str.contains(Consts.ERRPR_CODE) || com.xunmeng.pinduoduo.basekit.util.l.o((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class), Consts.ERRPR_CODE) <= 0) {
            return true;
        }
        return false;
    }

    private static int o(String str) {
        int g = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(str);
        if (g == 0) {
            return 7;
        }
        if (g == 7) {
            return 10;
        }
        if (g != 9) {
            return 7;
        }
        return 11;
    }

    private static ForwardProps p(String str) {
        int g = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(str);
        if (g == 0) {
            ForwardProps forwardProps = new ForwardProps("pdd_chat_live_expert.html");
            forwardProps.setType("pdd_chat_live_expert");
            return forwardProps;
        } else if (g == 7) {
            ForwardProps forwardProps2 = new ForwardProps("unique_logistic_chat.html");
            forwardProps2.setType("unique_logistic_chat");
            return forwardProps2;
        } else if (g == 9) {
            ForwardProps forwardProps3 = new ForwardProps("chat_detail_ddmc.html");
            forwardProps3.setType("chat_detail_ddmc");
            return forwardProps3;
        } else {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(String str) {
        NewEventTrackerUtils.with(NewBaseApplication.getContext()).pageElSn(2191468).append("message_id", str).impr().track();
    }

    private static String s(LstMessage lstMessage) {
        int type = lstMessage.getType();
        if (type != 0) {
            if (type != 1) {
                if (type != 5) {
                    if (type != 6) {
                        if (type != 8) {
                            if (type != 48 && type != 52) {
                                if (type != 64) {
                                    if (type != 77) {
                                        return ImString.get(R.string.im_msg_global_notification_default);
                                    }
                                    if (com.xunmeng.pinduoduo.chat.base.c.a.i()) {
                                        if (!TextUtils.isEmpty(lstMessage.getContent())) {
                                            return lstMessage.getContent();
                                        }
                                        return ImString.get(R.string.im_msg_global_notification_default);
                                    }
                                    return ImString.get(R.string.im_msg_global_notification_default);
                                } else if (com.xunmeng.pinduoduo.chat.base.c.a.e()) {
                                    if (!TextUtils.isEmpty(lstMessage.getContent())) {
                                        return lstMessage.getContent();
                                    }
                                    return ImString.get(R.string.im_msg_global_notification_default);
                                } else {
                                    return ImString.get(R.string.im_msg_global_notification_default);
                                }
                            }
                        } else {
                            String content = lstMessage.getContent();
                            if (TextUtils.isEmpty(content)) {
                                return ImString.get(R.string.im_msg_global_notification_default);
                            }
                            return content;
                        }
                    }
                    return lstMessage.getContent();
                }
                return ImString.get(R.string.im_msg_global_notification_gif);
            }
            return ImString.get(R.string.im_msg_global_notification_image);
        } else if (lstMessage.isRichText()) {
            String content2 = lstMessage.getContent();
            if (TextUtils.isEmpty(content2)) {
                return ImString.get(R.string.im_msg_global_notification_default);
            }
            return content2;
        } else if (lstMessage.getSub_type() != -1) {
            int sub_type = lstMessage.getSub_type();
            if (sub_type != 0) {
                if (sub_type != 1) {
                    if (sub_type != 2) {
                        if (sub_type != 9) {
                            return ImString.get(R.string.im_msg_global_notification_default);
                        }
                        return lstMessage.getContent();
                    }
                } else {
                    return ImString.get(R.string.im_msg_global_notification_group);
                }
            }
            return ImString.get(R.string.im_msg_global_notification_goods);
        } else if (lstMessage.getIs_faq() == 1) {
            return ImString.get(R.string.im_msg_global_notification_default);
        } else {
            if (lstMessage.is_system_hint()) {
                return ImString.get(R.string.im_msg_global_notification_default);
            }
            return lstMessage.getContent();
        }
    }
}
