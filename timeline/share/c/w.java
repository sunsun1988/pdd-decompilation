package com.xunmeng.pinduoduo.timeline.share.c;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class w extends a {
    private Context t;
    private TextView u;
    private ImageView v;
    private JSONObject w;

    private void x(JSONObject jSONObject, String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("broadcast_sn", jSONObject.optString("broadcast_sn"));
        jsonObject.addProperty("friend_message", str);
        final com.google.gson.g gVar = new com.google.gson.g();
        a.b.h(this.f24866a).n(y.f24873a).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(gVar) { // from class: com.xunmeng.pinduoduo.timeline.share.c.z
            private final com.google.gson.g b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.c(((User) obj).getScid());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = gVar;
            }
        });
        jsonObject.add("share_friend_scid_list", gVar);
        HttpCall.get().method("post").params(jsonObject.toString()).url(com.xunmeng.pinduoduo.timeline.constant.b.ai()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.share.c.w.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                if (jSONObject2 != null && jSONObject2.optBoolean("executed")) {
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_share_publish_success_v2));
                    if (w.this.c != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put(BotMessageConstants.SHARE_RESULT, 0);
                            jSONObject3.put("share_user_list", w.this.f24866a);
                        } catch (JSONException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                        w.this.c.a(jSONObject3);
                        return;
                    }
                    return;
                }
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_share_publish_failed_v2));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_share_publish_failed_v2));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_share_publish_failed_v2));
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.share.c.a
    public void f(List<User> list, final JSONObject jSONObject) {
        this.f24866a = list;
        this.w = jSONObject;
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, jSONObject) { // from class: com.xunmeng.pinduoduo.timeline.share.c.x
            private final w b;
            private final JSONObject c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.s(this.c, (JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = jSONObject;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.timeline.share.c.a
    public void j(String str) {
        if (this.w != null && this.f24866a != null) {
            x(this.w, str);
        } else {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_share_publish_failed_v2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(JSONObject jSONObject, JSONObject jSONObject2) {
        String optString = jSONObject.optString("share_text");
        com.xunmeng.pinduoduo.social.common.util.e.c(this.t).load("https://funimg.pddpic.com/pxq/63585ff7-0d52-4beb-9bb6-82b6a2b130be.png.slim.png").build().into(this.v);
        this.u.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.u, optString);
    }

    public w(Context context) {
        this.t = context;
    }

    @Override // com.xunmeng.pinduoduo.timeline.share.c.a
    public void d(View view) {
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f091811);
        this.v = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
    }
}
