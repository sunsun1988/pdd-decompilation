package com.xunmeng.pinduoduo.social.common.comment;

import com.xunmeng.pinduoduo.social.common.comment.y;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aa {
    public static y a(Moment moment, Comment comment, String str, List<CommentPostcard> list, int i, int i2) {
        return c(moment, comment, str, list, i, i2, true);
    }

    public static y b(Moment moment, Comment comment, String str, List<CommentPostcard> list, int i, int i2) {
        return c(moment, comment, str, list, i, i2, false);
    }

    private static y c(Moment moment, Comment comment, String str, List<CommentPostcard> list, int i, int i2, boolean z) {
        String str2;
        long j;
        y.a p = y.C().u(list).x(z).w(i2).v(i).s(comment).p(PostCommentProcedure.class);
        String str3 = null;
        if (moment != null) {
            str2 = moment.getBroadcastSn();
        } else {
            str2 = null;
        }
        y.a t = p.r(str2).t(str);
        if (moment != null) {
            str3 = moment.getMomentScid();
        }
        y.a o = t.o(str3);
        if (moment != null) {
            j = moment.getTimestamp();
        } else {
            j = 0;
        }
        return o.q(j).z();
    }
}
