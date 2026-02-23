package com.xunmeng.pinduoduo.mall.s;

import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.IEvent;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mall.entity.Comment;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends Trackable<MallCommentInfoEntity.CommentEntity> {
    private int c;
    private int d;

    private void e(MallCommentInfoEntity.CommentEntity commentEntity, Comment.VideoEntity videoEntity, boolean z, PDDFragment pDDFragment) {
        String extraParams;
        ICommentTrack iCommentTrack = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);
        iCommentTrack.parseExtraParams(commentEntity.getExps());
        EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(pDDFragment);
        int i = 1;
        if (this.d == 1) {
            with.pageElSn(7815548);
        } else {
            with.pageElSn(4147662);
        }
        if (iCommentTrack == null) {
            extraParams = com.pushsdk.a.d;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        EventTrackSafetyUtils.Builder append = with.append("exps", extraParams).append("review_video_url", videoEntity.getUrl()).append("review_id", commentEntity.getReviewId()).append("pgc_id", commentEntity.getPgcId());
        if (z) {
            i = 2;
        }
        append.append("review_type", i).impr().track();
    }

    private Map<String, String> j(MallCommentInfoEntity.CommentEntity commentEntity) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "exps", com.xunmeng.pinduoduo.mall.c.a.a(commentEntity));
        l.I(hashMap, "review_id", com.xunmeng.pinduoduo.mall.c.a.b(commentEntity));
        return hashMap;
    }

    public void b(PDDFragment pDDFragment) {
        MallCommentInfoEntity.CommentEntity commentEntity;
        MallCommentInfoEntity.AppendEntity appendEntity;
        Comment.VideoEntity appendVideo;
        if (pDDFragment == null || (commentEntity = (MallCommentInfoEntity.CommentEntity) this.t) == null) {
            return;
        }
        Map<String, String> j = j(commentEntity);
        if (this.d == 1) {
            l.I(j, "page_el_sn", "7815544");
        } else {
            l.I(j, "page_el_sn", "1204072");
        }
        l.I(j, "op", EventStat.Op.IMPR.value());
        EventTrackSafetyUtils.trackEvent(pDDFragment, (IEvent) null, j);
        Comment.VideoEntity commentVideo = commentEntity.getCommentVideo();
        if (commentVideo != null) {
            e(commentEntity, commentVideo, false, pDDFragment);
        }
        List<MallCommentInfoEntity.AppendEntity> appendList = commentEntity.getAppendList();
        if (appendList != null && !appendList.isEmpty() && (appendEntity = (MallCommentInfoEntity.AppendEntity) l.y(appendList, 0)) != null && (appendVideo = appendEntity.getAppendVideo()) != null) {
            e(commentEntity, appendVideo, true, pDDFragment);
        }
        EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(pDDFragment);
        if (this.d == 1) {
            with.pageElSn(7815546);
        } else {
            with.pageElSn(1204073);
        }
        with.append(j(commentEntity)).append("idx", a()).impr().track();
        f(commentEntity, pDDFragment);
        g(commentEntity, pDDFragment);
        h(commentEntity, pDDFragment);
        i(commentEntity, pDDFragment);
    }

    private void f(MallCommentInfoEntity.CommentEntity commentEntity, PDDFragment pDDFragment) {
        int i;
        if (commentEntity.getAppendNum() > 0) {
            EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(pDDFragment);
            if (!commentEntity.isShowMoreAddComment()) {
                i = 5444168;
            } else {
                i = 5444169;
            }
            with.pageElSn(i).append(j(commentEntity)).impr().track();
        }
    }

    private void g(MallCommentInfoEntity.CommentEntity commentEntity, PDDFragment pDDFragment) {
        int i;
        String str;
        MallCommentInfoEntity.GoodsEntity goodsInfo = commentEntity.getGoodsInfo();
        if (goodsInfo == null) {
            return;
        }
        JsonElement jsonElement = commentEntity.getpRec();
        EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(pDDFragment);
        if (this.d == 1) {
            with.pageElSn(7815545);
            with.append("idx", this.c);
        } else {
            if (goodsInfo.isOnSale()) {
                i = 1204074;
            } else {
                i = 1353344;
            }
            with.pageElSn(i);
        }
        EventTrackSafetyUtils.Builder append = with.append(j(commentEntity)).append("goods_id", goodsInfo.getGoodsId());
        if (jsonElement != null) {
            str = jsonElement.toString();
        } else {
            str = com.pushsdk.a.d;
        }
        append.append("p_rec", str).impr().track();
    }

    private void h(MallCommentInfoEntity.CommentEntity commentEntity, PDDFragment pDDFragment) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(1204987).append(j(commentEntity)).impr().track();
    }

    private void i(MallCommentInfoEntity.CommentEntity commentEntity, PDDFragment pDDFragment) {
        List<Comment.PicturesEntity> commentPictures = commentEntity.getCommentPictures();
        if (commentPictures != null && l.u(commentPictures) != 0) {
            EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(pDDFragment);
            if (this.d == 1) {
                with.pageElSn(7815547);
            } else {
                with.pageElSn(1204946);
            }
            with.append(j(commentEntity)).impr().track();
        }
    }

    public int a() {
        return this.c;
    }
}
