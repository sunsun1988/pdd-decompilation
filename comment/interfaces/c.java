package com.xunmeng.pinduoduo.comment.interfaces;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface c extends com.aimi.android.common.mvp.a {
    void ac(CommentGoodsEntity commentGoodsEntity);

    void ah(HttpError httpError);

    void am(JSONObject jSONObject);

    Object an();
}
