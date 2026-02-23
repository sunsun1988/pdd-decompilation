package com.xunmeng.pinduoduo.review.k;

import android.text.TextUtils;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.review.entity.CommentPicture;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static void h(PDDFragment pDDFragment, ICommentTrack iCommentTrack, Comment comment, int i) {
        String extraParams;
        String url;
        Comment.VideoEntity videoEntity = null;
        if (iCommentTrack == null) {
            extraParams = null;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        if (i == 1) {
            videoEntity = comment.video;
        } else if (comment.append != null) {
            videoEntity = comment.append.video;
        }
        EventTrackSafetyUtils.Builder appendSafely = NewEventTrackerUtils.with(pDDFragment).pageElSn(822215).appendSafely("exps", extraParams).appendSafely("review_id", comment.review_id);
        if (videoEntity == null) {
            url = com.pushsdk.a.d;
        } else {
            url = videoEntity.getUrl();
        }
        appendSafely.appendSafely("review_video_url", url).appendSafely("review_type", (Object) Integer.valueOf(i)).click().track();
    }

    public static void a(PDDFragment pDDFragment, String str, int i, String str2, ICommentTrack iCommentTrack) {
        String extraParams;
        if (iCommentTrack == null) {
            extraParams = null;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        NewEventTrackerUtils.with(pDDFragment).click().pageElSn(99821).pageSection("comment_tag_list").pageElement("comment_tag").appendSafely("tag_id", str).appendSafely("cmnt_cnt", (Object) Integer.valueOf(i)).appendSafely("tag_name", str2).appendSafely("exps", extraParams).track();
    }

    public static void b(PDDFragment pDDFragment, String str, int i, String str2, ICommentTrack iCommentTrack) {
        String extraParams;
        if (iCommentTrack == null) {
            extraParams = null;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        NewEventTrackerUtils.with(pDDFragment).impr().pageElSn(99821).pageSection("comment_tag_list").pageElement("comment_tag").appendSafely("tag_id", str).appendSafely("cmnt_cnt", (Object) Integer.valueOf(i)).appendSafely("tag_name", str2).appendSafely("exps", extraParams).track();
    }

    public static void c(PDDFragment pDDFragment, ICommentTrack iCommentTrack) {
        String extraParams;
        if (iCommentTrack == null) {
            extraParams = null;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        NewEventTrackerUtils.with(pDDFragment).click().pageElSn(51756).pageSection("comment_tag_list").appendSafely("exps", extraParams).track();
    }

    public static void e(PDDFragment pDDFragment, ICommentTrack iCommentTrack) {
        String extraParams;
        if (iCommentTrack == null) {
            extraParams = null;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        NewEventTrackerUtils.with(pDDFragment).pageElSn(352757).appendSafely("exps", extraParams).click().track();
    }

    public static void f(PDDFragment pDDFragment, ICommentTrack iCommentTrack, String str) {
        String extraParams;
        if (iCommentTrack == null) {
            extraParams = null;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        NewEventTrackerUtils.with(pDDFragment).pageElSn(699523).appendSafely("exps", extraParams).appendSafely("action_status", str).impr().track();
    }

    public static void g(PDDFragment pDDFragment, ICommentTrack iCommentTrack, String str) {
        String extraParams;
        if (iCommentTrack == null) {
            extraParams = null;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        NewEventTrackerUtils.with(pDDFragment).pageElSn(699523).appendSafely("exps", extraParams).appendSafely("action_status", str).click().track();
    }

    public static void i(PDDFragment pDDFragment, ICommentTrack iCommentTrack, String str, String str2, boolean z) {
        String extraParams;
        int i;
        if (iCommentTrack == null) {
            extraParams = null;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        EventTrackSafetyUtils.Builder appendSafely = NewEventTrackerUtils.with(pDDFragment).pageElSn(822772).appendSafely("exps", extraParams).appendSafely("review_id", str).appendSafely("review_video_url", str2);
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        appendSafely.appendSafely("review_type", (Object) Integer.valueOf(i)).impr().track();
    }

    public static void j(PDDFragment pDDFragment, ICommentTrack iCommentTrack) {
        String extraParams;
        if (iCommentTrack == null) {
            extraParams = null;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        NewEventTrackerUtils.with(pDDFragment).pageElSn(979111).appendSafely("exps", extraParams).impr().track();
    }

    public static void k(PDDFragment pDDFragment, ICommentTrack iCommentTrack) {
        String extraParams;
        if (iCommentTrack == null) {
            extraParams = null;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        NewEventTrackerUtils.with(pDDFragment).pageElSn(979111).appendSafely("exps", extraParams).click().track();
    }

    public static void l(PDDFragment pDDFragment, ICommentTrack iCommentTrack, String str) {
        String extraParams;
        if (iCommentTrack == null) {
            extraParams = null;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        NewEventTrackerUtils.with(pDDFragment).pageElSn(352195).appendSafely("exps", extraParams).appendSafely("goods_id", str).click().track();
    }

    public static void m(PDDFragment pDDFragment, CommentPicture commentPicture, int i) {
        com.xunmeng.pinduoduo.api_review.entity.c cVar = commentPicture.commentVideo;
        Comment comment = commentPicture.comment;
        if (cVar != null && comment != null && !TextUtils.isEmpty(cVar.e)) {
            NewEventTrackerUtils.with(pDDFragment).pageElSn(1601342).appendSafely("music_id", cVar.e).appendSafely("music_status", (Object) Integer.valueOf(i)).appendSafely("review_id", comment.review_id).click().track();
        }
    }

    public static void A(PDDFragment pDDFragment, String str) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2819468).appendSafely("review_id", str).click().track();
    }

    public static void B(PDDFragment pDDFragment, String str) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2827800).appendSafely("review_id", str).click().track();
    }

    public static void C(PDDFragment pDDFragment, int i) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2834605).appendSafely("review_share_type", (Object) Integer.valueOf(i)).click().track();
    }

    public static void D(PDDFragment pDDFragment, String str) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2835868).appendSafely("review_id", str).click().track();
    }

    public static void E(PDDFragment pDDFragment, boolean z) {
        int i;
        EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(pDDFragment);
        if (z) {
            i = 3201661;
        } else {
            i = 3201660;
        }
        with.pageElSn(i).impr().click().track();
    }

    public static void F(PDDFragment pDDFragment, boolean z) {
        int i;
        EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(pDDFragment);
        if (z) {
            i = 3201661;
        } else {
            i = 3201660;
        }
        with.pageElSn(i).impr().click().track();
    }

    public static void G(PDDFragment pDDFragment) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(3443807).click().track();
    }

    public static void d(PDDFragment pDDFragment, String str) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(352757).appendSafely("exps", str).impr().track();
    }

    public static void n(PDDFragment pDDFragment, String str, int i, int i2, String str2, int i3) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(454279).appendSafely("rev_id", str).appendSafely("rev_rank", (Object) Integer.valueOf(i)).appendSafely("is_append", (Object) Integer.valueOf(i2)).appendSafely("pic_id", str2).appendSafely("pic_rank", (Object) Integer.valueOf(i3 + 1)).click().track();
    }

    public static void o(PDDFragment pDDFragment, String str) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2160261).appendSafely("review_id", str).impr().track();
    }

    public static void p(PDDFragment pDDFragment, String str) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2160261).appendSafely("review_id", str).click().track();
    }

    public static void q(PDDFragment pDDFragment, String str) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2160262).appendSafely("review_id", str).click().track();
    }

    public static void r(PDDFragment pDDFragment, String str) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2160288).appendSafely("review_id", str).impr().track();
    }

    public static void s(PDDFragment pDDFragment, String str) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2160288).appendSafely("review_id", str).click().track();
    }

    public static void t(PDDFragment pDDFragment) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2347813).impr().track();
    }

    public static void u(PDDFragment pDDFragment) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2347813).click().track();
    }

    public static void v(PDDFragment pDDFragment) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2709934).click().track();
    }

    public static void w(PDDFragment pDDFragment) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2709934).impr().track();
    }

    public static void x(PDDFragment pDDFragment, String str) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(7902056).append("goods_id", str).impr().track();
    }

    public static void y(PDDFragment pDDFragment, String str) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(7902056).append("goods_id", str).click().track();
    }

    public static void z(PDDFragment pDDFragment, String str) {
        NewEventTrackerUtils.with(pDDFragment).pageElSn(2819469).appendSafely("review_id", str).click().track();
    }
}
