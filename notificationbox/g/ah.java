package com.xunmeng.pinduoduo.notificationbox.g;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.cmt.CMTCallback;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage;
import com.xunmeng.pinduoduo.notificationbox.entity.AgreeRefundInfo;
import com.xunmeng.pinduoduo.notificationbox.entity.CellActionInfo;
import com.xunmeng.pinduoduo.notificationbox.entity.ExtensionInfo;
import com.xunmeng.pinduoduo.notificationbox.entity.HotAreaInfo;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationTemplate;
import com.xunmeng.pinduoduo.push.PushEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ah {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18476a;
    String b;
    String c;
    long d = Long.MAX_VALUE;
    private boolean p = com.xunmeng.pinduoduo.apollo.a.l().s("ab_msg_fix_delete_order_error_5910", true);

    public static boolean j(MsgboxMessage msgboxMessage) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{msgboxMessage}, null, f18476a, true, 10101);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (msgboxMessage == null) {
            return false;
        }
        if (msgboxMessage.getDeleted() == 1) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074ef\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", msgboxMessage.getCid(), msgboxMessage.getOrderSn(), msgboxMessage.getMsgFoldSign());
            return false;
        }
        return true;
    }

    private List<NotificationItem> q(List<MsgboxMessage> list, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, f18476a, false, 10095);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                MsgboxMessage msgboxMessage = (MsgboxMessage) V.next();
                if (j(msgboxMessage)) {
                    if (z && this.d > msgboxMessage.getTimeStamp()) {
                        this.d = msgboxMessage.getTimeStamp();
                    }
                    arrayList.add(r(msgboxMessage));
                }
            }
        }
        return arrayList;
    }

    private NotificationItem r(MsgboxMessage msgboxMessage) {
        ExtensionInfo extensionInfo;
        CellActionInfo cellActionInfo;
        AgreeRefundInfo agreeRefundInfo;
        ExtensionInfo extensionInfo2;
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{msgboxMessage}, this, f18476a, false, 10096);
        if (c.f1422a) {
            return (NotificationItem) c.b;
        }
        PushEntity pushEntity = (PushEntity) JSONFormatUtils.fromJson(msgboxMessage.getExtra(), PushEntity.class);
        JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(msgboxMessage.getExtra(), JsonObject.class);
        NotificationItem notificationItem = new NotificationItem(pushEntity, msgboxMessage.getNotificationId(), msgboxMessage.getTimeStamp());
        if (pushEntity != null) {
            notificationItem.orderSn = msgboxMessage.getOrderSn();
            notificationItem.setFoldBean(new com.xunmeng.pinduoduo.notificationbox.entity.a(msgboxMessage.getOrderSn(), msgboxMessage.getMsgFoldSign()));
            NotificationTemplate fromJson = NotificationTemplate.fromJson(pushEntity.getTemplate());
            if (fromJson != null) {
                fromJson.timeStamp = notificationItem.timeStamp;
                if (msgboxMessage.getStatus() == 1) {
                    z = true;
                }
                fromJson.hasRead = z;
                fromJson.cid = msgboxMessage.getCid();
                fromJson.notificationId = msgboxMessage.getNotificationId();
                fromJson.pushEntity = pushEntity;
                notificationItem.setTemplate(fromJson);
            }
        }
        if (jsonObject != null) {
            if (jsonObject.has("_message_data_source_desc")) {
                notificationItem.expressMessageSource = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "_message_data_source_desc");
            }
            if (jsonObject.has("client_extension_v2")) {
                JsonObject g = com.xunmeng.pinduoduo.basekit.util.l.g(jsonObject, "client_extension_v2");
                if (g != null && (extensionInfo2 = (ExtensionInfo) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.basekit.util.l.j(g, "order_extension"), ExtensionInfo.class)) != null && !TextUtils.isEmpty(extensionInfo2.guideText) && !TextUtils.isEmpty(extensionInfo2.linkUrl)) {
                    extensionInfo2.type = 2;
                    notificationItem.setExtensionInfo(extensionInfo2);
                }
            } else if (jsonObject.has("client_extension") && (extensionInfo = (ExtensionInfo) JSONFormatUtils.fromJson(jsonObject.getAsJsonObject("client_extension"), ExtensionInfo.class)) != null && !TextUtils.isEmpty(extensionInfo.guideText)) {
                extensionInfo.type = 1;
                notificationItem.setExtensionInfo(extensionInfo);
            }
            if (jsonObject.has("hot_area")) {
                try {
                    HotAreaInfo hotAreaInfo = (HotAreaInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d((JsonElement) m.b.a(jsonObject).g(ai.f18478a).b(), HotAreaInfo.class);
                    if (hotAreaInfo != null) {
                        notificationItem.setHotAreaInfo(hotAreaInfo);
                    }
                } catch (Exception e) {
                    PLog.e("OrderMsgModel", "parse hot area info error, ", e);
                }
            }
            if (jsonObject.has("agree_refund_hot_area") && (agreeRefundInfo = (AgreeRefundInfo) m.b.a(jsonObject).g(aj.f18479a).g(ak.f18480a).b()) != null && (!TextUtils.isEmpty(agreeRefundInfo.getPreferentialTip()) || !TextUtils.isEmpty(agreeRefundInfo.getImmediatelySendBackTip()))) {
                notificationItem.setAgreeRefundHotArea(agreeRefundInfo);
            }
            if (jsonObject.has("cell_action_info") && (cellActionInfo = (CellActionInfo) m.b.a(jsonObject).g(al.f18481a).g(am.f18482a).b()) != null) {
                notificationItem.cellActionInfo = cellActionInfo;
            }
            if (jsonObject.has("mall_id")) {
                notificationItem.mallId = jsonObject.get("mall_id").getAsLong();
            }
        }
        return notificationItem;
    }

    private String s(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f18476a, false, 10104);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return "(user_id is null or user_id = '')";
        }
        return "user_id = ? ";
    }

    private String t(Set<String> set) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{set}, this, f18476a, false, 10106);
        if (c.f1422a) {
            return (String) c.b;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : set) {
            if (i != set.size() - 1) {
                sb.append("?,");
            } else {
                sb.append("?");
            }
            i++;
        }
        return sb.toString();
    }

    public List<NotificationItem> e(Set<String> set) {
        int u;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{set}, this, f18476a, false, 10085);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (set != null && set.size() > 0) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.b)) {
                arrayList.add(this.b);
            }
            arrayList.add(this.c);
            arrayList.addAll(set);
            StringBuilder sb = new StringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                sb.append((String) V.next());
                sb.append(",");
            }
            String t = t(set);
            String str = s(this.b) + " and msg_group = ?  and s_1 in (" + t + ") or s_2 in (" + t + ")";
            List<MsgboxMessage> A = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().A(str, (String[]) arrayList.toArray(new String[0]), null, null);
            Object[] objArr = new Object[3];
            if (A == null) {
                u = 0;
            } else {
                u = com.xunmeng.pinduoduo.aop_defensor.l.u(A);
            }
            objArr[0] = Integer.valueOf(u);
            objArr[1] = str;
            objArr[2] = sb.toString();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074dk\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            return q(A, false);
        }
        return new ArrayList();
    }

    public List<NotificationItem> f(Set<String> set) {
        int u;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{set}, this, f18476a, false, 10086);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (set != null && set.size() > 0) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.b)) {
                arrayList.add(this.b);
            }
            arrayList.add(this.c);
            arrayList.add(Long.toString(this.d));
            arrayList.addAll(set);
            StringBuilder sb = new StringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                sb.append((String) V.next());
                sb.append(",");
            }
            String t = t(set);
            String str = s(this.b) + " and msg_group = ? and time_stamp < ?  and (s_1 not in (" + t + ") or s_1 is null or s_1 = '')  and (s_2 not in (" + t + ") or s_2 is null or s_2 = '')";
            List<MsgboxMessage> A = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().A(str, (String[]) arrayList.toArray(new String[0]), "time_stamp DESC", "0, 24");
            Object[] objArr = new Object[3];
            if (A == null) {
                u = 0;
            } else {
                u = com.xunmeng.pinduoduo.aop_defensor.l.u(A);
            }
            objArr[0] = Integer.valueOf(u);
            objArr[1] = str;
            objArr[2] = sb.toString();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074dJ\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            return q(A, true);
        }
        return new ArrayList();
    }

    public List<NotificationItem> g(boolean z) {
        long j;
        int i;
        int u;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f18476a, false, 10087);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            j = Long.MAX_VALUE;
        } else {
            j = this.d;
        }
        if (!TextUtils.isEmpty(this.b)) {
            arrayList.add(this.b);
        }
        arrayList.add(this.c);
        arrayList.add(Long.toString(j));
        StringBuilder sb = new StringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V.hasNext()) {
            sb.append((String) V.next());
            sb.append(",");
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String str = s(this.b) + " and msg_group = ? and time_stamp < ? ";
        if (z) {
            i = 1;
        } else {
            i = 24;
        }
        List<MsgboxMessage> A = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().A(str, strArr, "time_stamp DESC", "0," + i);
        Object[] objArr = new Object[4];
        if (A == null) {
            u = 0;
        } else {
            u = com.xunmeng.pinduoduo.aop_defensor.l.u(A);
        }
        objArr[0] = Integer.valueOf(u);
        objArr[1] = Boolean.valueOf(z);
        objArr[2] = str;
        objArr[3] = sb.toString();
        PLog.logI("OrderMsgModel", "load query size: %d, forReceiveNew: %b, whereClause: %s, whereArgs: %s ", "0", objArr);
        return q(A, true);
    }

    public void h(com.xunmeng.pinduoduo.notificationbox.entity.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f18476a, false, 10089).f1422a || this.p) {
            return;
        }
        try {
            String str = null;
            if (!TextUtils.isEmpty(aVar.b)) {
                List<MsgboxMessage> g = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().g(aVar.b);
                if (g != null) {
                    for (MsgboxMessage msgboxMessage : g) {
                        com.xunmeng.pinduoduo.chat.messagebox.service.g.a(com.aimi.android.common.auth.b.g()).b().n(msgboxMessage, null);
                    }
                }
                str = "msgFoldSign";
            } else if (!TextUtils.isEmpty(aVar.f18466a)) {
                List<MsgboxMessage> f = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().f(aVar.f18466a);
                if (f != null) {
                    for (MsgboxMessage msgboxMessage2 : f) {
                        if (TextUtils.isEmpty(msgboxMessage2.getMsgFoldSign())) {
                            com.xunmeng.pinduoduo.chat.messagebox.service.g.a(com.aimi.android.common.auth.b.g()).b().n(msgboxMessage2, null);
                        }
                    }
                }
                str = "orderSn";
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074dR\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", aVar.c(), 0, str);
        } catch (Exception e) {
            PLog.e("OrderMsgModel", "removePushNotificationByMsgFoldSign, ", e);
        }
    }

    public void i(List<NotificationTemplate> list, final String str, final String str2) {
        if (com.android.efix.d.c(new Object[]{list, str, str2}, this, f18476a, false, 10092).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                NotificationTemplate notificationTemplate = (NotificationTemplate) V.next();
                arrayList.add(notificationTemplate.cid);
                arrayList2.add(notificationTemplate.notificationId);
            }
        }
        if (this.p) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList2);
            while (V2.hasNext()) {
                MsgboxMessage d = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().d((String) V2.next());
                if (d != null) {
                    com.xunmeng.pinduoduo.chat.messagebox.service.g.a(com.aimi.android.common.auth.b.g()).b().n(d, null);
                }
            }
        }
        com.xunmeng.pinduoduo.notificationbox.utils.g.d(arrayList, new CMTCallback<Object>() { // from class: com.xunmeng.pinduoduo.notificationbox.g.ah.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            public void onResponseSuccess(int i, Object obj) {
                if (obj != null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074di\u0005\u0007%s", "0", obj.toString());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                PLog.logW(com.pushsdk.a.d, "\u0005\u00074dK\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Log.getStackTraceString(exc), str, str2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                PLog.logW(com.pushsdk.a.d, "\u0005\u00074dj\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ CellActionInfo k(JsonElement jsonElement) {
        return (CellActionInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonElement, CellActionInfo.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ AgreeRefundInfo m(JsonElement jsonElement) {
        return (AgreeRefundInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonElement, AgreeRefundInfo.class);
    }

    public ah(String str, String str2) {
        this.b = str;
        this.c = str2;
    }
}
