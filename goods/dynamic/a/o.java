package com.xunmeng.pinduoduo.goods.dynamic.a;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.goods.dynamic.section.aa;
import com.xunmeng.pinduoduo.goods.entity.comment.PgcInfo;
import com.xunmeng.pinduoduo.goods.entity.comment.PgcPicture;
import com.xunmeng.pinduoduo.goods.z.x;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o extends com.xunmeng.pinduoduo.goods.holder.a.b {
    private int e(com.xunmeng.pinduoduo.goods.model.m mVar) {
        PgcInfo x;
        int i;
        Comment.VideoEntity videoEntity;
        if (mVar != null && (x = com.xunmeng.pinduoduo.goods.dynamic.section.t.x(mVar)) != null) {
            List<Comment.VideoEntity> videos = x.getVideos();
            int i2 = 0;
            if (videos != null && !videos.isEmpty() && (videoEntity = (Comment.VideoEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(videos, 0)) != null && !TextUtils.isEmpty(videoEntity.getUrl())) {
                i = 1;
            } else {
                i = 0;
            }
            List<PgcPicture> images = x.getImages();
            if (images != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(images);
            }
            if (i + i2 < 3) {
                return 16452865;
            }
        }
        return 16452864;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b, com.xunmeng.pinduoduo.goods.dynamic.d.b
    public ItemFlex.d b() {
        return x.a();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    protected RecyclerView.ViewHolder c(int i, ViewGroup viewGroup, LayoutInflater layoutInflater) {
        if (e(n()) == 16452865) {
            return new aa(layoutInflater.inflate(R.layout.pdd_res_0x7f0c07a7, viewGroup, false));
        }
        return new com.xunmeng.pinduoduo.goods.dynamic.section.t(layoutInflater.inflate(R.layout.pdd_res_0x7f0c07a6, viewGroup, false));
    }
}
