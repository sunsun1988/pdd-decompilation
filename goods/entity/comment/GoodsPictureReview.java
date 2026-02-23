package com.xunmeng.pinduoduo.goods.entity.comment;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsPictureReview {
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
    private List<Comment> data;
    @SerializedName("total_picture_num")
    private int totalPicNum;

    public List<Comment> getData() {
        return this.data;
    }

    public int getTotalPicNum() {
        return this.totalPicNum;
    }
}
