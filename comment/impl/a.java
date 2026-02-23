package com.xunmeng.pinduoduo.comment.impl;

import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private final JSONObject b = new JSONObject();

    private void c(com.xunmeng.pinduoduo.comment_base.extension.a aVar) throws JSONException {
        String str;
        this.b.put("goods_id", aVar.e);
        this.b.put("require_id", aVar.h);
        this.b.put("order_sn", aVar.f);
        this.b.put("page_sn", aVar.f13775a);
        this.b.put(CommentInfo.CARD_COMMENT, aVar.g);
        this.b.put("refer_page_sn", aVar.b);
        this.b.put("review_source", aVar.d);
        if (!aVar.c) {
            this.b.put("comprehensive_dsr", aVar.i);
            this.b.put("is_comprehensive", aVar.m);
            this.b.put("phrase_type", aVar.j);
            this.b.put("phrase_num", aVar.k);
            if (aVar.l != null && l.u(aVar.l) > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator V = l.V(aVar.l);
                while (V.hasNext()) {
                    jSONArray.put((String) V.next());
                }
                this.b.put("click_phrase_list", jSONArray);
            }
        }
        if (aVar.n != null && l.u(aVar.n) > 0) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator V2 = l.V(aVar.n);
            boolean z = false;
            while (V2.hasNext()) {
                com.xunmeng.pinduoduo.comment_base.extension.b bVar = (com.xunmeng.pinduoduo.comment_base.extension.b) V2.next();
                if (bVar != null && bVar.g == 1) {
                    String str2 = "extension_info";
                    if (bVar.f13776a && !z) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, bVar.f);
                        jSONObject.put("width", bVar.b);
                        jSONObject.put("height", bVar.c);
                        if (bVar.b <= 0 || bVar.c <= 0) {
                            str = "extension_info";
                            com.xunmeng.pinduoduo.comment_base.a.i(bVar.b, bVar.c);
                        } else {
                            str = "extension_info";
                        }
                        jSONObject.put(Consts.DURATION, bVar.h);
                        jSONObject.put("size", bVar.e);
                        jSONObject.put("cover_image_url", bVar.i);
                        jSONObject.put("cover_image_width", bVar.j);
                        jSONObject.put("cover_image_height", bVar.k);
                        if (!TextUtils.isEmpty(bVar.o) && !TextUtils.equals(bVar.o, "0")) {
                            jSONObject.put("music_id", bVar.o);
                        }
                        if (!TextUtils.isEmpty(bVar.p)) {
                            jSONObject.put("song_id", bVar.p);
                        }
                        if (com.xunmeng.pinduoduo.comment.f.a.v()) {
                            str2 = str;
                            jSONObject.put(str2, bVar.r());
                        } else {
                            str2 = str;
                        }
                        this.b.put("video", jSONObject);
                        z = true;
                    }
                    if (!bVar.f13776a) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(BaseFragment.EXTRA_KEY_PUSH_URL, bVar.f);
                        jSONObject2.put("width", bVar.b);
                        jSONObject2.put("height", bVar.c);
                        jSONObject2.put("type", 0);
                        if (!TextUtils.isEmpty(bVar.n)) {
                            jSONObject2.put("effect_info", bVar.n);
                        }
                        if (com.xunmeng.pinduoduo.comment.f.a.v()) {
                            jSONObject2.put(str2, bVar.r());
                        }
                        jSONArray2.put(jSONObject2);
                    }
                }
            }
            if (jSONArray2.length() > 0) {
                this.b.put("pictures", jSONArray2);
            }
        }
        this.b.put("reward_type", aVar.o);
        if (aVar.p != null && l.u(aVar.p) > 0) {
            JSONArray jSONArray3 = new JSONArray();
            Iterator V3 = l.V(aVar.p);
            while (V3.hasNext()) {
                jSONArray3.put((String) V3.next());
            }
            this.b.put("remind_scid_list", jSONArray3);
        }
        this.b.put("anonymous", aVar.q ? 1 : 0);
        this.b.put("timeline_sync_type", aVar.r);
        this.b.put("pxq_extended_info", aVar.s);
    }

    public JSONObject a(com.xunmeng.pinduoduo.comment_base.extension.a aVar, CommonCallback commonCallback) {
        String c;
        try {
            c(aVar);
        } catch (JSONException e) {
            Logger.i("CommentCommitter", e);
        }
        String jSONObject = this.b.toString();
        if (aVar.c) {
            c = com.xunmeng.pinduoduo.comment.d.a.b();
        } else {
            c = com.xunmeng.pinduoduo.comment.d.a.c();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073al\u0005\u0007%s\u0005\u0007%s", "0", c, jSONObject);
        HttpCall.get().method("POST").url(c).params(jSONObject).header(c.b()).callback(commonCallback).build().execute();
        return this.b;
    }
}
