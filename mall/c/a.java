package com.xunmeng.pinduoduo.mall.c;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String a(MallCommentInfoEntity.CommentEntity commentEntity) {
        JsonObject exps;
        return (commentEntity == null || (exps = commentEntity.getExps()) == null) ? com.pushsdk.a.d : exps.toString();
    }

    public static String b(MallCommentInfoEntity.CommentEntity commentEntity) {
        if (commentEntity == null) {
            return com.pushsdk.a.d;
        }
        if (!TextUtils.isEmpty(commentEntity.getReviewId())) {
            return commentEntity.getReviewId();
        }
        return commentEntity.getPgcId();
    }
}
