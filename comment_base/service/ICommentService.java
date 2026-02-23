package com.xunmeng.pinduoduo.comment_base.service;

import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.comment_base.extension.c;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface ICommentService extends ModuleService {
    void deleteDraft(String str);

    void deleteOldCommentCache();

    boolean hasDraft(String str);

    void loadCommentInfo(c cVar, CommonCallback<CommentGoodsEntity> commonCallback);
}
