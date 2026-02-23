package com.xunmeng.pinduoduo.comment.impl;

import com.aimi.android.common.e.c;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.comment.f.i;
import com.xunmeng.pinduoduo.comment_base.c.e;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.comment_base.extension.c;
import com.xunmeng.pinduoduo.comment_base.service.ICommentService;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommentServiceImpl implements ICommentService {
    @Override // com.xunmeng.pinduoduo.comment_base.service.ICommentService
    public void deleteOldCommentCache() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073af", "0");
        if (!com.xunmeng.pinduoduo.comment.f.a.j()) {
            return;
        }
        long i = com.xunmeng.pinduoduo.comment.f.a.i();
        e.n(StorageApi.p(SceneType.COMMENT).getAbsolutePath(), i, 0);
        if (com.xunmeng.pinduoduo.comment.f.a.n()) {
            e.n(StorageApi.p(SceneType.PICTURE_EDIT).getAbsolutePath(), com.xunmeng.pinduoduo.comment.f.a.l(), 1);
        }
        if (com.xunmeng.pinduoduo.comment.f.a.z()) {
            e.n(StorageApi.p(SceneType.COMMENT_CAMERA).getAbsolutePath(), com.xunmeng.pinduoduo.comment.f.a.m(), 2);
        }
        if (com.xunmeng.pinduoduo.comment.f.a.A()) {
            e.n(StorageApi.o(SceneType.PICTURE_EDIT).getAbsolutePath(), com.xunmeng.pinduoduo.comment.f.a.l(), 3);
            e.n(StorageApi.o(SceneType.COMMENT).getAbsolutePath(), i, 4);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment_base.service.ICommentService
    public boolean hasDraft(String str) {
        return i.h(str);
    }

    @Override // com.xunmeng.pinduoduo.comment_base.service.ICommentService
    public void loadCommentInfo(c cVar, CommonCallback<CommentGoodsEntity> commonCallback) {
        if (!c.a.K()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000739Y", "0");
            commonCallback.onFailure(new Exception("need login"));
            commonCallback.onEndCall();
            return;
        }
        Logger.logI("CommentServiceImpl", "loadGoods.params:" + cVar.toString(), "0");
        new b().a(cVar, commonCallback);
    }

    @Override // com.xunmeng.pinduoduo.comment_base.service.ICommentService
    public void deleteDraft(String str) {
        i.c(str);
    }
}
