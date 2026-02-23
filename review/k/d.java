package com.xunmeng.pinduoduo.review.k;

import android.text.TextUtils;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.review.fragment.CommentListFragment;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.util.x;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends Trackable<Comment> {
    private int c;
    private String d;

    private void e(PDDFragment pDDFragment, String str) {
        if (this.elaspedTime > 3600000) {
            NewEventTrackerUtils.with(pDDFragment).pageElSn(68020).append("comment_id", this.d).appendSafely("exps", str).appendSafely("rev_rank", (Object) Integer.valueOf(this.c)).impr().track();
            return;
        }
        HashMap hashMap = new HashMap(4);
        l.I(hashMap, "is_count_time_impr", String.valueOf(true));
        l.I(hashMap, "browse_time", String.valueOf(this.elaspedTime));
        NewEventTrackerUtils.with(pDDFragment).pageElSn(68020).append("comment_id", this.d).appendSafely("exps", str).appendSafely("rev_rank", (Object) Integer.valueOf(this.c)).append(hashMap).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public String toString() {
        return "review_id=" + this.d;
    }

    public d(Comment comment, String str, int i) {
        super(comment);
        this.d = str;
        this.c = i;
    }

    public void a(PDDFragment pDDFragment, String str) {
        String str2;
        List<com.xunmeng.pinduoduo.api_review.entity.a> commentReplyList;
        if (!x.c(pDDFragment) || TextUtils.isEmpty(this.d)) {
            return;
        }
        if (com.xunmeng.pinduoduo.review.c.a.l()) {
            e(pDDFragment, str);
        } else {
            NewEventTrackerUtils.with(pDDFragment).impr().pageElSn(68020).append("comment_id", this.d).appendSafely("exps", str).appendSafely("rev_rank", (Object) Integer.valueOf(this.c)).track();
        }
        e.d(pDDFragment, str);
        if (this.t != 0 && ((Comment) this.t).getExpertStatus() == 3 && !TextUtils.isEmpty(((Comment) this.t).getExpertCategoryText())) {
            e.t(pDDFragment);
        }
        if (this.t != 0 && ((Comment) this.t).isPxqTag() && !TextUtils.isEmpty(((Comment) this.t).getPxqTagUrl())) {
            e.w(pDDFragment);
        }
        e.o(pDDFragment, this.d);
        if (this.t != 0 && ((Comment) this.t).isShowInteractInfo() && (((commentReplyList = ((Comment) this.t).getCommentReplyList()) != null && !commentReplyList.isEmpty()) || ((Comment) this.t).getMerchantReply() != null)) {
            e.r(pDDFragment, this.d);
        }
        if (com.xunmeng.pinduoduo.review.h.e.x().d && this.t != 0 && ((Comment) this.t).getAppendNum() != 0) {
            e.E(pDDFragment, false);
        }
        if (this.t != 0 && !TextUtils.isEmpty(((Comment) this.t).groupSkuText)) {
            if (pDDFragment instanceof CommentListFragment) {
                str2 = ((CommentListFragment) pDDFragment).A().b;
            } else {
                str2 = com.pushsdk.a.d;
            }
            e.x(pDDFragment, str2);
        }
    }

    public void b(PDDFragment pDDFragment, String str) {
        if (!x.c(pDDFragment) || TextUtils.isEmpty(this.d)) {
            return;
        }
        NewEventTrackerUtils.with(pDDFragment).impr().pageElSn(522769).append("comment_id", this.d).appendSafely("exps", str).appendSafely("rev_rank", (Object) Integer.valueOf(this.c)).track();
    }
}
