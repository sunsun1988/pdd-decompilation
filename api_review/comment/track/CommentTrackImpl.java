package com.xunmeng.pinduoduo.api_review.comment.track;

import android.text.TextUtils;
import com.aimi.android.common.auth.b;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CommentTrackImpl implements ICommentTrack {
    private static JsonObject sCommentExps = null;
    private static String sCommentExpsStr = "";
    private static String sLastUid;

    @Override // com.xunmeng.pinduoduo.service.comment.ICommentTrack
    @Deprecated
    public void clear() {
        sLastUid = null;
        sCommentExps = null;
        sCommentExpsStr = null;
    }

    private void parseElement(JsonObject jsonObject, JsonObject jsonObject2) {
        if (jsonObject != null && jsonObject2 != null) {
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (!TextUtils.isEmpty(key) && (value instanceof JsonObject)) {
                    jsonObject2.add(key, value);
                }
            }
        }
    }

    private void parseCommentExps(JsonObject jsonObject) {
        String g = b.g();
        if (!TextUtils.equals(sLastUid, g)) {
            sLastUid = g;
            sCommentExps = null;
            sCommentExpsStr = null;
        }
        if (jsonObject == null) {
            return;
        }
        JsonObject jsonObject2 = sCommentExps;
        JsonObject jsonObject3 = new JsonObject();
        parseElement(jsonObject2, jsonObject3);
        parseElement(jsonObject, jsonObject3);
        sCommentExps = jsonObject3;
        sCommentExpsStr = jsonObject3.toString();
    }

    @Override // com.xunmeng.pinduoduo.service.comment.ICommentTrack
    public String getExtraParams() {
        String g = b.g();
        if (TextUtils.equals(sLastUid, g)) {
            return sCommentExpsStr;
        }
        sLastUid = g;
        sCommentExps = null;
        sCommentExpsStr = null;
        return a.d;
    }

    @Override // com.xunmeng.pinduoduo.service.comment.ICommentTrack
    public void parseExtraParams(JsonObject jsonObject) {
        parseCommentExps(jsonObject);
    }
}
