package com.xunmeng.pinduoduo.mall.comment;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallCommentBrowserItemConfig extends PhotoBrowserItemConfig {
    public MallCommentInfoEntity.CommentEntity comment;
    private boolean isAppend;

    public String getCommentDesc() {
        MallCommentInfoEntity.AppendEntity appendEntity;
        MallCommentInfoEntity.CommentEntity commentEntity = this.comment;
        if (commentEntity == null) {
            return com.pushsdk.a.d;
        }
        if (!this.isAppend) {
            return commentEntity.getComment();
        }
        List<MallCommentInfoEntity.AppendEntity> appendList = commentEntity.getAppendList();
        if (appendList == null || appendList.isEmpty() || (appendEntity = (MallCommentInfoEntity.AppendEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(appendList, 0)) == null) {
            return com.pushsdk.a.d;
        }
        String appendComment = appendEntity.getAppendComment();
        if (TextUtils.isEmpty(appendComment)) {
            return com.pushsdk.a.d;
        }
        return appendComment;
    }

    public MallCommentBrowserItemConfig(MallCommentInfoEntity.CommentEntity commentEntity, boolean z, String str, String str2) {
        this.comment = commentEntity;
        this.isAppend = z;
        setImgUrl(str);
        setVideoUrl(str2);
    }
}
