package com.xunmeng.pinduoduo.chat.base.lego;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.router.Router;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class t {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object B(HashSet hashSet, List list, Context context) throws Exception {
        String str;
        Object[] objArr = new Object[1];
        if (list != null) {
            str = list.toString();
        } else {
            str = com.pushsdk.a.d;
        }
        objArr[0] = str;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072QS\u0005\u0007%s", "0", objArr);
        if (list != null && list.size() > 0) {
            String obj = list.get(0).toString();
            if (!TextUtils.isEmpty(obj)) {
                return Boolean.valueOf(hashSet.contains(Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.a(obj))));
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object A(List list, Context context) throws Exception {
        if (list != null && list.size() > 0) {
            ToastUtil.showCustomToast(list.get(0).toString());
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object l(List list, Context context) throws Exception {
        if (list != null && list.size() > 2) {
            return SourceReFormat.formatPrice(((Double) list.get(0)).longValue(), ((Boolean) list.get(1)).booleanValue(), ((Boolean) list.get(2)).booleanValue());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object n(List list, Context context) throws Exception {
        if (list != null && list.size() >= 2) {
            long j = 0;
            if (list.get(0) instanceof Long) {
                j = ((Long) list.get(0)).longValue();
            }
            JsonObject jsonObject = new JsonObject();
            com.google.gson.g gVar = new com.google.gson.g();
            if (list.get(1) instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) list.get(1);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty(BaseFragment.EXTRA_KEY_PUSH_URL, jSONArray.optString(i));
                    gVar.d(jsonObject2);
                }
                jsonObject.add("browse_items", gVar);
            }
            jsonObject.addProperty("current_index", Long.valueOf(j));
            Bundle bundle = new Bundle();
            bundle.putString("photo_browse", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
            Router.build("PhotoBrowseActivity").with(bundle).go(context);
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object r(Context context, List list, Context context2) throws Exception {
        String str;
        String str2;
        if (list != null && list.size() > 0) {
            try {
                String obj = list.get(0).toString();
                int size = list.size();
                String str3 = com.pushsdk.a.d;
                if (size > 1) {
                    str = list.get(1).toString();
                } else {
                    str = com.pushsdk.a.d;
                }
                if (list.size() > 2) {
                    str2 = list.get(2).toString();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                if (list.size() > 3) {
                    str3 = list.get(3).toString();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("activity_style_", 1);
                jSONObject.put("lego_template_name", obj);
                jSONObject.put("lego_param", str);
                jSONObject.put("lego_user_info", str3);
                jSONObject.put("lego_data", str2);
                new com.xunmeng.pinduoduo.api_router.interfaces.d(context, "message_box_menu_alert.html").s(jSONObject).r();
                return null;
            } catch (Exception e) {
                PLog.e("LegoActionRegister", "chatTemplateShowLegoPopup error: ", e);
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object s(final LegoView legoView, final List list, Context context) throws Exception {
        String str;
        String str2;
        if (list != null && list.size() > 0) {
            try {
                String node = ((Parser.Node) list.get(0)).toString();
                int size = list.size();
                String str3 = com.pushsdk.a.d;
                if (size > 1) {
                    str = ((Parser.Node) list.get(1)).toString();
                } else {
                    str = com.pushsdk.a.d;
                }
                if (list.size() > 2) {
                    str2 = ((Parser.Node) list.get(2)).toString();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                if (list.size() > 3) {
                    str3 = ((Parser.Node) list.get(3)).toString();
                }
                AlertDialogHelper.build(legoView.getContext()).title(node).content(str).confirm(str2).onConfirm(new View.OnClickListener(list, legoView) { // from class: com.xunmeng.pinduoduo.chat.base.lego.x

                    /* renamed from: a  reason: collision with root package name */
                    private final List f9039a;
                    private final LegoView b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        t.v(this.f9039a, this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9039a = list;
                        this.b = legoView;
                    }
                }).cancel(str3).onCancel(new View.OnClickListener(list, legoView) { // from class: com.xunmeng.pinduoduo.chat.base.lego.y

                    /* renamed from: a  reason: collision with root package name */
                    private final List f9040a;
                    private final LegoView b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        t.u(this.f9040a, this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9040a = list;
                        this.b = legoView;
                    }
                }).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener(list, legoView) { // from class: com.xunmeng.pinduoduo.chat.base.lego.z

                    /* renamed from: a  reason: collision with root package name */
                    private final List f9041a;
                    private final LegoView b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        t.t(this.f9041a, this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9041a = list;
                        this.b = legoView;
                    }
                }).show();
                return null;
            } catch (Exception e) {
                PLog.e("LegoActionRegister", "showPDDAlert error:", e);
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object w(Context context, final List list, Context context2) throws Exception {
        if (list != null && list.size() > 0) {
            try {
                JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(list.get(0).toString(), JsonObject.class);
                final String asString = jsonObject.get("key").getAsString();
                String asString2 = jsonObject.get("title").getAsString();
                String asString3 = jsonObject.get("message").getAsString();
                String asString4 = jsonObject.get("ok").getAsString();
                AlertDialogHelper.build(context).title(asString2).content(asString3).confirm(asString4).onConfirm(new View.OnClickListener(list, asString) { // from class: com.xunmeng.pinduoduo.chat.base.lego.aa

                    /* renamed from: a  reason: collision with root package name */
                    private final List f8992a;
                    private final String b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        t.z(this.f8992a, this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8992a = list;
                        this.b = asString;
                    }
                }).cancel(jsonObject.get("cancel").getAsString()).onCancel(new View.OnClickListener(list, asString) { // from class: com.xunmeng.pinduoduo.chat.base.lego.ab

                    /* renamed from: a  reason: collision with root package name */
                    private final List f8993a;
                    private final String b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        t.y(this.f8993a, this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8993a = list;
                        this.b = asString;
                    }
                }).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener(list, asString) { // from class: com.xunmeng.pinduoduo.chat.base.lego.ac

                    /* renamed from: a  reason: collision with root package name */
                    private final List f8994a;
                    private final String b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        t.x(this.f8994a, this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8994a = list;
                        this.b = asString;
                    }
                }).show();
                return null;
            } catch (Exception e) {
                PLog.logE("LegoActionRegister", Log.getStackTraceString(e), "0");
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void x(List list, String str, View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("optType", 1);
            jSONObject.put(ErrorPayload.STYLE_ALERT, com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
            AMNotification.get().broadcast(str, jSONObject);
        } catch (JSONException e) {
            PLog.logE("LegoActionRegister", "AlertDialogHelper " + e.getMessage(), "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void y(List list, String str, View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("optType", 1);
            jSONObject.put(ErrorPayload.STYLE_ALERT, com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
            AMNotification.get().broadcast(str, jSONObject);
        } catch (JSONException e) {
            PLog.logE("LegoActionRegister", "AlertDialogHelper " + e.getMessage(), "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void z(List list, String str, View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("optType", 0);
            jSONObject.put(ErrorPayload.STYLE_ALERT, com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
            AMNotification.get().broadcast(str, jSONObject);
        } catch (JSONException e) {
            PLog.logE("LegoActionRegister", "showPDDAlert " + e.getMessage(), "0");
        }
    }

    public com.xunmeng.pinduoduo.lego.service.a a(final HashSet<Integer> hashSet) {
        return new com.xunmeng.pinduoduo.lego.service.a(hashSet) { // from class: com.xunmeng.pinduoduo.chat.base.lego.u
            private final HashSet b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return t.B(this.b, list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = hashSet;
            }
        };
    }

    public com.xunmeng.pinduoduo.lego.service.a c(final Context context) {
        return new com.xunmeng.pinduoduo.lego.service.a(context) { // from class: com.xunmeng.pinduoduo.chat.base.lego.ad
            private final Context b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context2) {
                return t.w(this.b, list, context2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = context;
            }
        };
    }

    public com.xunmeng.pinduoduo.lego.v8.g.a d(final LegoView legoView) {
        return new com.xunmeng.pinduoduo.lego.v8.g.a(legoView) { // from class: com.xunmeng.pinduoduo.chat.base.lego.ae
            private final LegoView b;

            @Override // com.xunmeng.pinduoduo.lego.v8.g.a
            public Object a(List list, Context context) {
                return t.s(this.b, list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = legoView;
            }
        };
    }

    public com.xunmeng.pinduoduo.lego.service.a e(final Context context) {
        return new com.xunmeng.pinduoduo.lego.service.a(context) { // from class: com.xunmeng.pinduoduo.chat.base.lego.af
            private final Context b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context2) {
                return t.r(this.b, list, context2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = context;
            }
        };
    }

    public com.xunmeng.pinduoduo.lego.service.a f(final Context context) {
        return new com.xunmeng.pinduoduo.lego.service.a(context) { // from class: com.xunmeng.pinduoduo.chat.base.lego.ag
            private final Context b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context2) {
                return t.q(this.b, list, context2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = context;
            }
        };
    }

    public com.xunmeng.pinduoduo.lego.service.a g(final Context context) {
        return new com.xunmeng.pinduoduo.lego.service.a(context) { // from class: com.xunmeng.pinduoduo.chat.base.lego.ah
            private final Context b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context2) {
                return t.p(this.b, list, context2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = context;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object m(List list, Context context) throws Exception {
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            return new SimpleDateFormat(BotDateUtil.FORMAT_TIME).format(new Date(((Double) list.get(0)).longValue() * 1000));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object o(List list, Context context) throws Exception {
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            com.xunmeng.pinduoduo.clipboard.f.g((String) list.get(0), "com.xunmeng.pinduoduo.chat.base.lego.BaseLegoFunctionRegister");
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object p(Context context, List list, Context context2) throws Exception {
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(context);
            Map<String, String> a2 = com.xunmeng.pinduoduo.chat.base.c.d.a(list.get(0).toString(), "LegoActionRegister");
            if (a2 != null) {
                with.getEventMap().putAll(a2);
            }
            with.click().track();
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object q(Context context, List list, Context context2) throws Exception {
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(context);
            Map<String, String> a2 = com.xunmeng.pinduoduo.chat.base.c.d.a(list.get(0).toString(), "LegoActionRegister");
            if (a2 != null) {
                with.getEventMap().putAll(a2);
            }
            with.impr().track();
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void t(List list, LegoView legoView, View view) {
        try {
            if (list.size() > 5) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", true);
                legoView.getLegoContext().cf().k((Parser.Node) list.get(5), jSONObject);
            }
        } catch (Exception e) {
            PLog.e("LegoActionRegister", "showPDDAlert, click confirm error: ", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void u(List list, LegoView legoView, View view) {
        try {
            if (list.size() > 5) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", true);
                legoView.getLegoContext().cf().k((Parser.Node) list.get(5), jSONObject);
            }
        } catch (Exception e) {
            PLog.e("LegoActionRegister", "showPDDAlert, click confirm error: ", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void v(List list, LegoView legoView, View view) {
        try {
            if (list.size() > 4) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", true);
                legoView.getLegoContext().cf().k((Parser.Node) list.get(4), jSONObject);
            }
        } catch (Exception e) {
            PLog.e("LegoActionRegister", "showPDDAlert, click confirm error: ", e);
        }
    }

    public com.xunmeng.pinduoduo.lego.service.a h(Context context) {
        return ai.b;
    }

    public com.xunmeng.pinduoduo.lego.service.a b() {
        return v.b;
    }

    public com.xunmeng.pinduoduo.lego.service.a i() {
        return aj.b;
    }

    public com.xunmeng.pinduoduo.lego.service.a j() {
        return ak.b;
    }

    public com.xunmeng.pinduoduo.lego.service.a k() {
        return w.b;
    }
}
