package com.xunmeng.pinduoduo.mall.c;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.mall.comment.MallCommentBrowserItemConfig;
import com.xunmeng.pinduoduo.mall.entity.Comment;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ad {
    public static List<MallCommentBrowserItemConfig> a(List<MallCommentInfoEntity.CommentEntity> list, boolean z) {
        LinkedList linkedList = new LinkedList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            MallCommentInfoEntity.CommentEntity commentEntity = (MallCommentInfoEntity.CommentEntity) V.next();
            if (commentEntity != null) {
                linkedList.addAll(b(commentEntity, z));
            }
        }
        return linkedList;
    }

    public static List<MallCommentBrowserItemConfig> b(MallCommentInfoEntity.CommentEntity commentEntity, boolean z) {
        MallCommentInfoEntity.AppendEntity appendEntity;
        LinkedList linkedList = new LinkedList();
        if (commentEntity == null) {
            return linkedList;
        }
        if (z) {
            d(linkedList, commentEntity, commentEntity.getCommentPictures(), false);
            c(linkedList, commentEntity, commentEntity.getCommentVideo(), false);
        } else {
            c(linkedList, commentEntity, commentEntity.getCommentVideo(), false);
            d(linkedList, commentEntity, commentEntity.getCommentPictures(), false);
        }
        List<MallCommentInfoEntity.AppendEntity> appendList = commentEntity.getAppendList();
        if (appendList != null && !appendList.isEmpty() && (appendEntity = (MallCommentInfoEntity.AppendEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(appendList, 0)) != null) {
            if (z) {
                d(linkedList, commentEntity, appendEntity.getAppendPictures(), true);
                c(linkedList, commentEntity, appendEntity.getAppendVideo(), true);
            } else {
                c(linkedList, commentEntity, appendEntity.getAppendVideo(), true);
                d(linkedList, commentEntity, appendEntity.getAppendPictures(), true);
            }
        }
        if (commentEntity.isShowMoreAddComment()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(commentEntity.getAppendEntityList());
            while (V.hasNext()) {
                MallCommentInfoEntity.AppendEntity appendEntity2 = (MallCommentInfoEntity.AppendEntity) V.next();
                if (z) {
                    d(linkedList, commentEntity, appendEntity2.getAppendPictures(), true);
                    c(linkedList, commentEntity, appendEntity2.getAppendVideo(), true);
                } else {
                    c(linkedList, commentEntity, appendEntity2.getAppendVideo(), true);
                    d(linkedList, commentEntity, appendEntity2.getAppendPictures(), true);
                }
            }
        }
        return linkedList;
    }

    public static void c(List<MallCommentBrowserItemConfig> list, MallCommentInfoEntity.CommentEntity commentEntity, Comment.VideoEntity videoEntity, boolean z) {
        if (videoEntity != null && !TextUtils.isEmpty(videoEntity.getUrl())) {
            list.add(new MallCommentBrowserItemConfig(commentEntity, z, videoEntity.getCoverImageUrl(), videoEntity.getUrl()));
        }
    }

    public static void d(List<MallCommentBrowserItemConfig> list, MallCommentInfoEntity.CommentEntity commentEntity, List<Comment.PicturesEntity> list2, boolean z) {
        if (list2 != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
            while (V.hasNext()) {
                Comment.PicturesEntity picturesEntity = (Comment.PicturesEntity) V.next();
                if (picturesEntity != null && !TextUtils.isEmpty(picturesEntity.url)) {
                    list.add(new MallCommentBrowserItemConfig(commentEntity, z, picturesEntity.url, null));
                }
            }
        }
    }
}
