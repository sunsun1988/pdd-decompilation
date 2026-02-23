package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity.CenterTemplateInfo;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity.ChatFloorInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k {
    private Context b;
    private ViewGroup c;
    private boolean d;
    private a.AbstractC0525a e;
    private LstMessage f;
    private int g;
    private JsonObject h;

    private JsonObject i() {
        ViewGroup viewGroup;
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("message", com.xunmeng.pinduoduo.chat.api.foundation.f.f(this.f));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("platform", "Android");
        jsonObject2.addProperty("appVersion", VersionUtils.getVersionName(this.b));
        jsonObject2.addProperty("localName", com.aimi.android.common.auth.b.v());
        jsonObject2.addProperty("localAvatar", com.aimi.android.common.auth.b.p());
        if (this.c != null) {
            int px2dip = ScreenUtil.px2dip(viewGroup.getLayoutParams().width);
            if (!this.d) {
                px2dip -= 5;
            }
            jsonObject2.addProperty("maxWidth", Integer.valueOf(px2dip));
        }
        jsonObject.add("deviceInfo", jsonObject2);
        jsonObject.addProperty("updateStyle", Integer.valueOf(this.g));
        return jsonObject;
    }

    public View a(ChatFloorInfo chatFloorInfo) {
        if (this.h == null) {
            this.h = i();
        }
        JsonObject jsonObject = this.h;
        jsonObject.add("template", com.xunmeng.pinduoduo.chat.api.foundation.f.f(chatFloorInfo));
        a aVar = new a();
        aVar.b(this.b, this.c, this.e);
        aVar.c(chatFloorInfo, jsonObject);
        View view = aVar.f10435a;
        view.setTag(aVar);
        return view;
    }

    public k(Context context, ViewGroup viewGroup, boolean z, Message message, a.AbstractC0525a abstractC0525a) {
        this.b = context;
        this.c = viewGroup;
        this.d = z;
        this.e = abstractC0525a;
        this.f = message.getLstMessage();
        this.g = ((CenterTemplateInfo) message.getInfo(CenterTemplateInfo.class)).getUpdateStyle();
    }
}
