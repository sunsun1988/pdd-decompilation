package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    @SerializedName("append_list")
    private List<MallCommentInfoEntity.AppendEntity> b;
    @SerializedName("empty_comment_text")
    private String c;

    public List<MallCommentInfoEntity.AppendEntity> a() {
        List<MallCommentInfoEntity.AppendEntity> list = this.b;
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            ((MallCommentInfoEntity.AppendEntity) V.next()).setEmptyCommentText(this.c);
        }
        return this.b;
    }
}
