package com.xunmeng.pinduoduo.chat.foundation.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.stat.EventStat;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.chat.base.legoBuiltIn.LegoBuiltInM2TemplateEnum;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatPureLegoView extends LegoView {
    private String aj;
    private LegoBuiltInM2TemplateEnum ak;
    private String al;
    private com.xunmeng.pinduoduo.chat.api.foundation.c<JsonObject> am;
    private Parser.Node an;

    public static ChatPureLegoView a(String str, Context context, LegoBuiltInM2TemplateEnum legoBuiltInM2TemplateEnum) {
        ChatPureLegoView chatPureLegoView = new ChatPureLegoView(context, ILegoModuleService.Biz.CHAT, "ChatPureLegoView");
        chatPureLegoView.setName(str);
        chatPureLegoView.setTemplate(legoBuiltInM2TemplateEnum);
        return chatPureLegoView;
    }

    private void ao() {
        k(3001, new com.xunmeng.pinduoduo.lego.service.a(this) { // from class: com.xunmeng.pinduoduo.chat.foundation.widget.e
            private final ChatPureLegoView b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return this.b.h(list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        k(3002, new com.xunmeng.pinduoduo.lego.service.a(this) { // from class: com.xunmeng.pinduoduo.chat.foundation.widget.f
            private final ChatPureLegoView b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return this.b.g(list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        y(3004, new com.xunmeng.pinduoduo.lego.v8.g.a(this) { // from class: com.xunmeng.pinduoduo.chat.foundation.widget.g
            private final ChatPureLegoView b;

            @Override // com.xunmeng.pinduoduo.lego.v8.g.a
            public Object a(List list, Context context) {
                return this.b.f(list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public static ChatPureLegoView b(String str, Context context, String str2) {
        ChatPureLegoView chatPureLegoView = new ChatPureLegoView(context, ILegoModuleService.Biz.CHAT, "ChatPureLegoView");
        chatPureLegoView.setName(str);
        chatPureLegoView.setTemplateStr(str2);
        return chatPureLegoView;
    }

    private void setName(String str) {
        this.aj = "app_chat_scene_lego_pure_" + str;
    }

    public void e(String str, Object obj) {
        try {
            if (this.an == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, obj);
            getLegoContext().cf().k(this.an, jSONObject);
        } catch (Exception e) {
            PLog.logE("ChatPureLegoView", Log.getStackTraceString(e), "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object g(List list, Context context) throws Exception {
        if (list != null && list.size() > 0 && (list.get(0) instanceof JSONObject)) {
            JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.c((JSONObject) list.get(0), JsonObject.class);
            String str = this.aj;
            PLog.logI(str, "chatTrack data:" + com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), "0");
            String j = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "op");
            int q = com.xunmeng.pinduoduo.basekit.util.l.q(jsonObject, "page_el_sn");
            Map<String, String> a2 = com.xunmeng.pinduoduo.chat.base.c.d.a(jsonObject.toString(), this.aj);
            if (!TextUtils.isEmpty(j) && q > 0) {
                EventTrackSafetyUtils.with(getContext()).op(EventStat.Op.valueOf(j.toUpperCase())).pageElSn(q).append(a2).track();
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object h(List list, Context context) throws Exception {
        if (list != null && list.size() > 0 && (list.get(0) instanceof JSONObject)) {
            JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.c((JSONObject) list.get(0), JsonObject.class);
            String str = this.aj;
            PLog.logI(str, "callback data:" + com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), "0");
            com.xunmeng.pinduoduo.chat.api.foundation.c<JsonObject> cVar = this.am;
            if (cVar != null) {
                cVar.accept(jsonObject);
                return null;
            }
            return null;
        }
        return null;
    }

    public void c(JsonObject jsonObject) {
        JsonObject d;
        ao();
        n nVar = new n();
        nVar.g(this.aj);
        nVar.i(false);
        if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
            setConfig(nVar);
        } else {
            getLegoContext().bt(nVar);
        }
        String str = this.al;
        if (str == null) {
            str = com.xunmeng.pinduoduo.chat.base.legoBuiltIn.e.c(this.ak);
        }
        if (com.xunmeng.pinduoduo.chat.api.debug.a.a() && (d = com.xunmeng.pinduoduo.chat.base.legoBuiltIn.e.d(this.ak)) != null) {
            jsonObject = d;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            j(str);
            l(jsonObject);
        } catch (Exception e) {
            PLog.logI(this.aj, "\u0005\u00072YA\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object f(List list, Context context) throws Exception {
        if (list.size() == 3) {
            Parser.Node node = (Parser.Node) list.get(0);
            Parser.Node node2 = (Parser.Node) list.get(1);
            this.an = (Parser.Node) list.get(2);
            return null;
        }
        return null;
    }

    private void setTemplate(LegoBuiltInM2TemplateEnum legoBuiltInM2TemplateEnum) {
        this.ak = legoBuiltInM2TemplateEnum;
    }

    public void d(com.xunmeng.pinduoduo.chat.api.foundation.c<JsonObject> cVar) {
        this.am = cVar;
    }

    public void setTemplateStr(String str) {
        this.al = str;
    }

    public ChatPureLegoView(Context context, ILegoModuleService.Biz biz, String str) {
        super(context, biz, str);
    }
}
