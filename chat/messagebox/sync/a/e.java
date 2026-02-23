package com.xunmeng.pinduoduo.chat.messagebox.sync.a;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.push.model.PushEntityControlExt;
import com.aimi.android.common.push.model.PushShowControl;
import com.aimi.android.common.util.RandomUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.basekit.util.r;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.push.IPushUtils;
import com.xunmeng.pinduoduo.push.PushEntity;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    private static final IPushUtils f = (IPushUtils) Router.build("PushUtils").getModuleService(IPushUtils.class);
    private static com.xunmeng.pinduoduo.mmkv.a g = new MMKVCompat.a(MMKVModuleSource.Chat, "titan_messagebox_showed_on_notification_bar").a(MMKVCompat.ProcessMode.multiProcess).f();

    public static void a(Context context, String str, boolean z, boolean z2) {
        try {
            if (p(new JSONObject(str))) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000730w", "0");
                return;
            }
        } catch (Exception e) {
            PLog.logE("MessageBoxService", "show " + l.s(e), "0");
        }
        PushEntityControlExt pushEntityControlExt = (PushEntityControlExt) new Gson().fromJson(str, (Class<Object>) PushEntityControlExt.class);
        if (pushEntityControlExt == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730T", "0");
            return;
        }
        String cid = pushEntityControlExt.getCid();
        if (q(context, str, pushEntityControlExt, cid)) {
            return;
        }
        int nextInt = RandomUtils.getInstance().nextInt();
        if (z && !k(pushEntityControlExt)) {
            s(str, null, pushEntityControlExt, nextInt, z2);
            r(context, pushEntityControlExt);
        }
        if (i(cid)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007310", "0");
            return;
        }
        if (!k(pushEntityControlExt)) {
            j(cid, true);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007311\u0005\u0007%s", "0", cid);
        b(context, nextInt, str);
        t.b(90465, 57);
        o(pushEntityControlExt);
    }

    public static void c(String str) {
        PushEntityControlExt pushEntityControlExt = (PushEntityControlExt) new Gson().fromJson(str, (Class<Object>) PushEntityControlExt.class);
        if (pushEntityControlExt == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000731q", "0");
            return;
        }
        long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
        jsonObject.addProperty("send_time", Long.valueOf(realLocalTimeV2 / 1000));
        jsonObject.addProperty("send_time_ms", Long.valueOf(realLocalTimeV2));
        s(com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), null, pushEntityControlExt, RandomUtils.getInstance().nextInt(), false);
    }

    private static String h(String str) {
        return "show_on_notification_bar_" + com.aimi.android.common.auth.b.g() + "_" + str;
    }

    private static void m(String str, String str2) {
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "cid", str);
        l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, str2);
        com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).d(26).g(hashMap).l();
    }

    private static boolean p(JSONObject jSONObject) throws JSONException {
        if (l.R("5", jSONObject.optString("msg_group"))) {
            String optString = jSONObject.optString("brand_info");
            if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(k.a(optString).optString("back_image"))) {
                return true;
            }
            return false;
        }
        return false;
    }

    private static void t(final String str, String str2, final PushEntityControlExt pushEntityControlExt, final int i, boolean z) {
        if (str != null && pushEntityControlExt != null) {
            final MsgboxMessage v = v(str, str2, pushEntityControlExt, i);
            Runnable runnable = new Runnable(str, pushEntityControlExt, i, v) { // from class: com.xunmeng.pinduoduo.chat.messagebox.sync.a.g

                /* renamed from: a  reason: collision with root package name */
                private final String f12011a;
                private final PushEntityControlExt b;
                private final int c;
                private final MsgboxMessage d;

                @Override // java.lang.Runnable
                public void run() {
                    e.d(this.f12011a, this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12011a = str;
                    this.b = pushEntityControlExt;
                    this.c = i;
                    this.d = v;
                }
            };
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_msgbox_insert_single_thread_6190", true)) {
                if (z) {
                    u(str, pushEntityControlExt, i, v);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u0007324\u0005\u0007%s", "0", v.getCid());
                    return;
                }
                com.xunmeng.pinduoduo.chat.sync.a.a.b().c(runnable);
                return;
            }
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MsgShowOnNotificationBar#saveInMainProcess", runnable);
        }
    }

    private static void w(String str, String str2, PushEntityControlExt pushEntityControlExt, int i) {
        if (str != null && pushEntityControlExt != null) {
            MsgboxMessage v = v(str, str2, pushEntityControlExt, i);
            PLog.logI(com.pushsdk.a.d, "\u0005\u000732A\u0005\u0007%s\u0005\u0007%s", "0", pushEntityControlExt.getOrderSn(), pushEntityControlExt.getMsgFoldSign());
            com.xunmeng.pinduoduo.chat.messagebox.service.g.a(com.aimi.android.common.auth.b.g()).b().k(v);
            a.c();
        }
    }

    public static void b(Context context, int i, String str) {
        if (com.xunmeng.pinduoduo.market_common_interface.c.a().b().dispatchMarketChannel()) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "notification_id", Integer.valueOf(i));
            com.xunmeng.pinduoduo.market_common_interface.c.a().b().onMessageReceive(str, hashMap);
            return;
        }
        f.showPushNotification(context, str, com.pushsdk.a.d, i, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(String str, PushEntityControlExt pushEntityControlExt, int i, MsgboxMessage msgboxMessage) {
        u(str, pushEntityControlExt, i, msgboxMessage);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000732Y\u0005\u0007%s", "0", msgboxMessage.getCid());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(PushEntityControlExt pushEntityControlExt) {
        if (pushEntityControlExt.getSend_time() > 1609430400) {
            n(pushEntityControlExt.getCid(), pushEntityControlExt.getContent());
            n(pushEntityControlExt.getCid(), new com.xunmeng.pinduoduo.chat.api.service.messagebox.b(pushEntityControlExt, 2).b());
            n(pushEntityControlExt.getCid(), new com.xunmeng.pinduoduo.chat.api.service.messagebox.b(pushEntityControlExt, 1).b());
        }
    }

    private static boolean i(String str) {
        return g.g(h(str));
    }

    private static void j(String str, boolean z) {
        g.putBoolean(h(str), z);
    }

    private static boolean k(PushEntity pushEntity) {
        if (pushEntity.getWaitTiming() == 1) {
            return true;
        }
        return false;
    }

    private static boolean l(String str) {
        JSONObject c = r.c(str);
        try {
            if (TextUtils.isEmpty(c.getString("msgid")) || TextUtils.isEmpty(c.getString("sub_channel")) || TextUtils.isEmpty(c.getString("_x_resource_show"))) {
                return false;
            }
            if (TextUtils.isEmpty(c.getString("_p_landing"))) {
                return false;
            }
            return true;
        } catch (JSONException e) {
            PLog.logE("MessageBoxService", Log.getStackTraceString(e), "0");
            return false;
        }
    }

    private static void n(String str, String str2) {
        if (!l(str2)) {
            m(str, str2);
        }
    }

    private static void o(final PushEntityControlExt pushEntityControlExt) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MsgShowOnNotificationBar#checkParamsValid", new Runnable(pushEntityControlExt) { // from class: com.xunmeng.pinduoduo.chat.messagebox.sync.a.f

            /* renamed from: a  reason: collision with root package name */
            private final PushEntityControlExt f12010a;

            @Override // java.lang.Runnable
            public void run() {
                e.e(this.f12010a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12010a = pushEntityControlExt;
            }
        });
    }

    private static boolean q(Context context, String str, PushEntityControlExt pushEntityControlExt, String str2) {
        if (!pushEntityControlExt.isExpired()) {
            return false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731w\u0005\u0007%s\u0005\u0007%s", "0", 6, pushEntityControlExt.getCid());
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731x\u0005\u0007%s", "0", str2);
        return true;
    }

    private static void r(Context context, PushEntityControlExt pushEntityControlExt) {
        String pushShowControl;
        boolean z;
        PushShowControl showControlModel = pushEntityControlExt.getShowControlModel();
        if (showControlModel == null) {
            pushShowControl = "null";
        } else {
            pushShowControl = showControlModel.toString();
        }
        PLog.logI("MessageBoxService", pushShowControl, "0");
        if (showControlModel == null) {
            return;
        }
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("push_message_has_replenish_510", true) ? !(showControlModel.isShowBackground() || showControlModel.isShowForeground()) : !(showControlModel.isShowBackground() || showControlModel.isShowForeground() || showControlModel.isShowBox())) {
            z = true;
        } else {
            z = false;
        }
        boolean a2 = AppUtils.a(context);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731Q\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Boolean.valueOf(a2));
        if (z && !a2) {
            MessageCenter.getInstance().send(new Message0("push_message_sync_except_box"));
        }
    }

    private static void s(String str, String str2, PushEntityControlExt pushEntityControlExt, int i, boolean z) {
        if (pushEntityControlExt.needSaveMessageBox()) {
            if (com.aimi.android.common.build.b.i()) {
                t(str, str2, pushEntityControlExt, i, z);
            } else {
                w(str, str2, pushEntityControlExt, i);
            }
        }
    }

    private static void u(String str, PushEntityControlExt pushEntityControlExt, int i, MsgboxMessage msgboxMessage) {
        if (!pushEntityControlExt.is_pdd_id_msg() || com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.chat.messagebox.service.g.a(com.aimi.android.common.auth.b.g()).b().k(msgboxMessage);
            a.b();
        }
        Message0 message0 = new Message0(BotMessageConstants.ON_PUSH_NOTIFICATION_RECEIVE);
        message0.put("msg_group", Integer.valueOf(msgboxMessage.getMsgGroup()));
        message0.put("notification_id", Integer.valueOf(i));
        message0.put("extra", str);
        MessageCenter.getInstance().send(message0);
    }

    private static MsgboxMessage v(String str, String str2, PushEntityControlExt pushEntityControlExt, int i) {
        long c;
        int a2;
        int i2;
        String uid = pushEntityControlExt.getUid();
        int msg_group = pushEntityControlExt.getMsg_group();
        String cid = pushEntityControlExt.getCid();
        String orderSn = pushEntityControlExt.getOrderSn();
        String msgFoldSign = pushEntityControlExt.getMsgFoldSign();
        if (com.xunmeng.pinduoduo.chat.messagebox.b.a.c() && pushEntityControlExt.getSend_time_ms() > 0) {
            c = pushEntityControlExt.getSend_time_ms();
        } else if (pushEntityControlExt.getSend_time() > 0) {
            c = DateUtil.getMills(pushEntityControlExt.getSend_time());
        } else {
            c = p.c(TimeStamp.getRealLocalTime());
        }
        long j = c;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000732q\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", pushEntityControlExt.getCid(), pushEntityControlExt.getTitle(), Boolean.valueOf(pushEntityControlExt.isFirstSyncMsg()), Boolean.valueOf(pushEntityControlExt.getIs_msg_sync_first_send()));
        if (pushEntityControlExt.isFirstSyncMsg()) {
            if (pushEntityControlExt.getIs_msg_sync_first_send()) {
                a2 = 0;
            } else {
                a2 = 1;
            }
        } else {
            a2 = d.a(pushEntityControlExt);
        }
        if (pushEntityControlExt.isRemindClosed()) {
            i2 = 1;
        } else {
            i2 = a2;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000732z\u0005\u0007%s\u0005\u0007%s", "0", pushEntityControlExt.getCid(), Integer.valueOf(i2));
        return new MsgboxMessage(com.pushsdk.a.d + i, str, str2, i2, j, uid, msg_group, cid, orderSn, msgFoldSign, new HashMap());
    }
}
