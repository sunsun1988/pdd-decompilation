package com.xunmeng.pinduoduo.comment.f;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.comment_base.WorksTrackData;
import com.xunmeng.pinduoduo.effect.base.api.support.def.EffectBiz;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.upload_base.entity.UploadMessage;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static JSONObject b(JSONArray jSONArray, JSONArray jSONArray2, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("browse_items", jSONArray);
            jSONObject.put("current_index", i);
            jSONObject.put("show_indicator", true);
            jSONObject.put("show_label", false);
            jSONObject.put("is_loop", false);
            jSONObject.put("thumb_items", jSONArray2);
            jSONObject.put("biz_type", EffectBiz.EVALUATION.BROWSE.VALUE);
            jSONObject.put("scene_type", SceneType.COMMENT.name());
            jSONObject.put("delete_effect_filter_video", true);
        } catch (JSONException e) {
            Logger.e("Comment.CommentJsonUtil", e);
        }
        return jSONObject;
    }

    public static JSONArray c(List<UploadMessage> list, com.xunmeng.pinduoduo.comment.c.d dVar) {
        String str;
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            try {
                UploadMessage uploadMessage = (UploadMessage) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                if (uploadMessage != null) {
                    JSONObject jSONObject = new JSONObject();
                    WorksTrackData worksTrackData = (WorksTrackData) com.xunmeng.pinduoduo.aop_defensor.l.h(dVar.L(), uploadMessage.getContent());
                    if (worksTrackData != null) {
                        str = worksTrackData.getEffectInfo();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    jSONObject.put("effect_info", str);
                    jSONObject.put("output_path", com.xunmeng.pinduoduo.comment_base.c.e.e(i));
                    jSONArray.put(jSONObject);
                }
            } catch (JSONException e) {
                Logger.e("Comment.CommentJsonUtil", e);
            }
        }
        return jSONArray;
    }

    public static String a(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            return jsonElement.getAsString();
        }
        return com.pushsdk.a.d;
    }
}
