package com.xunmeng.pinduoduo.social.topic.service;

import android.util.Pair;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentInfo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface l {
    void A(CommentInfo commentInfo, Comment comment, int i);

    void B(String str, int i);

    void x(CommentInfo commentInfo, boolean z, Pair<List<Comment>, Comment> pair);

    void z(boolean z, String str, int i);
}
