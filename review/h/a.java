package com.xunmeng.pinduoduo.review.h;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.review.entity.CommentPicture;
import com.xunmeng.pinduoduo.review.utils.r;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static String f19865a;
    protected static Stack<Long> c = new Stack<>();
    public boolean d = false;
    public String e = com.pushsdk.a.d;
    protected ICommentTrack b = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);

    public static List<CommentPicture> h(Comment comment, int[] iArr) {
        int i;
        int i2;
        List<Comment.MoreAppendEntity> moreAppendEntity;
        int i3;
        int i4;
        CommentPicture commentPicture;
        CommentPicture commentPicture2;
        CommentPicture commentPicture3;
        if (p.g(com.xunmeng.pinduoduo.api_review.review.a.a.b())) {
            return i(comment, iArr);
        }
        boolean g = p.g(com.xunmeng.pinduoduo.api_review.review.a.a.a());
        LinkedList linkedList = new LinkedList();
        if (comment == null) {
            return linkedList;
        }
        int i5 = 0;
        if (!g && comment.video != null) {
            linkedList.add(new CommentPicture(com.pushsdk.a.d, comment, false, 0, q(comment.video)));
            i = 1;
        } else {
            i = 0;
        }
        if (comment.pictures != null) {
            Iterator V = l.V(comment.pictures);
            while (V.hasNext()) {
                Comment.PicturesEntity picturesEntity = (Comment.PicturesEntity) V.next();
                if (picturesEntity != null && !TextUtils.isEmpty(picturesEntity.url)) {
                    commentPicture3 = new CommentPicture(picturesEntity.url, comment, false, i);
                    commentPicture3.setPictureEntity(picturesEntity);
                } else {
                    commentPicture3 = new CommentPicture(com.pushsdk.a.d, comment, false, i);
                }
                linkedList.add(commentPicture3);
                i++;
            }
        }
        int i6 = i;
        if (g && comment.video != null) {
            r.f(linkedList, comment.video.getPosition(), new CommentPicture(com.pushsdk.a.d, comment, false, i6, q(comment.video)));
            i6++;
        }
        if (!g && comment.append != null && comment.append.video != null) {
            linkedList.add(new CommentPicture(com.pushsdk.a.d, comment, true, i6, q(comment.append.video)));
            i6++;
        }
        if (comment.append != null && comment.append.pictures != null) {
            Iterator V2 = l.V(comment.append.pictures);
            int i7 = i6;
            while (V2.hasNext()) {
                Comment.PicturesEntity picturesEntity2 = (Comment.PicturesEntity) V2.next();
                if (picturesEntity2 != null && !TextUtils.isEmpty(picturesEntity2.url)) {
                    commentPicture2 = new CommentPicture(picturesEntity2.url, comment, true, i7);
                    commentPicture2.setPictureEntity(picturesEntity2);
                } else {
                    commentPicture2 = new CommentPicture(com.pushsdk.a.d, comment, true, i7);
                }
                linkedList.add(commentPicture2);
                i7++;
            }
            i2 = i7;
        } else {
            i2 = i6;
        }
        if (g && comment.append != null && comment.append.video != null) {
            r.f(linkedList, i6 + comment.append.video.getPosition(), new CommentPicture(com.pushsdk.a.d, comment, true, i2, q(comment.append.video)));
            i2++;
        }
        if (iArr != null) {
            iArr[0] = 0;
        }
        if (comment.getMoreAppendEntity() != null && (moreAppendEntity = comment.getMoreAppendEntity()) != null) {
            Iterator V3 = l.V(moreAppendEntity);
            int i8 = i2;
            while (V3.hasNext()) {
                Comment.MoreAppendEntity moreAppendEntity2 = (Comment.MoreAppendEntity) V3.next();
                Comment.VideoEntity video = moreAppendEntity2.getVideo();
                if (!g && video != null) {
                    linkedList.add(new CommentPicture(com.pushsdk.a.d, comment, true, i8, q(video), true, moreAppendEntity2.getComment()));
                    i3 = i8 + 1;
                    if (iArr != null) {
                        iArr[i5] = l.b(iArr, i5) + 1;
                    }
                } else {
                    i3 = i8;
                }
                List<Comment.PicturesEntity> pictures = moreAppendEntity2.getPictures();
                if (pictures != null) {
                    Iterator V4 = l.V(pictures);
                    i4 = i3;
                    while (V4.hasNext()) {
                        Comment.PicturesEntity picturesEntity3 = (Comment.PicturesEntity) V4.next();
                        if (picturesEntity3 != null && !TextUtils.isEmpty(picturesEntity3.url)) {
                            if (iArr != null) {
                                iArr[i5] = l.b(iArr, i5) + 1;
                            }
                            CommentPicture commentPicture4 = new CommentPicture(picturesEntity3.url, comment, true, i4, (com.xunmeng.pinduoduo.api_review.entity.c) null, true, moreAppendEntity2.getComment());
                            commentPicture4.setPictureEntity(picturesEntity3);
                            commentPicture = commentPicture4;
                        } else {
                            commentPicture = new CommentPicture(com.pushsdk.a.d, comment, true, i4, (com.xunmeng.pinduoduo.api_review.entity.c) null, true, moreAppendEntity2.getComment());
                        }
                        linkedList.add(commentPicture);
                        i4++;
                        i5 = 0;
                    }
                } else {
                    i4 = i3;
                }
                if (g && video != null) {
                    r.f(linkedList, i8 + video.getPosition(), new CommentPicture(com.pushsdk.a.d, comment, true, i4, q(video), true, moreAppendEntity2.getComment()));
                    i4++;
                    if (iArr != null) {
                        iArr[0] = l.b(iArr, 0) + 1;
                        i8 = i4;
                        i5 = 0;
                    }
                }
                i8 = i4;
                i5 = 0;
            }
        }
        Iterator V5 = l.V(linkedList);
        int i9 = 0;
        while (V5.hasNext()) {
            CommentPicture commentPicture5 = (CommentPicture) V5.next();
            if (commentPicture5 != null) {
                commentPicture5.index = i9;
                i9++;
            }
        }
        return linkedList;
    }

    public static List<CommentPicture> i(Comment comment, int[] iArr) {
        LinkedList linkedList = new LinkedList();
        if (comment == null) {
            return linkedList;
        }
        m(linkedList, comment.video, comment.pictures, comment, false);
        if (comment.append != null) {
            m(linkedList, comment.append.video, comment.append.pictures, comment, true);
        }
        if (iArr != null) {
            iArr[0] = 0;
        }
        List<Comment.MoreAppendEntity> moreAppendEntity = comment.getMoreAppendEntity();
        if (moreAppendEntity != null && !moreAppendEntity.isEmpty()) {
            Iterator V = l.V(moreAppendEntity);
            while (V.hasNext()) {
                n(linkedList, (Comment.MoreAppendEntity) V.next(), comment, iArr);
            }
        }
        return linkedList;
    }

    private static String k(List<SpecsEntity> list) {
        StringBuilder sb = new StringBuilder();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            SpecsEntity specsEntity = (SpecsEntity) V.next();
            if (specsEntity != null) {
                if (sb.length() != 0) {
                    sb.append("  ");
                }
                sb.append(StringUtil.opt(specsEntity.getSpec_key(), com.pushsdk.a.d));
                sb.append(com.xunmeng.pinduoduo.review.constants.b.b());
                sb.append(StringUtil.opt(specsEntity.getSpec_value(), com.pushsdk.a.d));
            }
        }
        return sb.toString();
    }

    private static String l(List<SpecsEntity> list) {
        StringBuilder sb = new StringBuilder(ImString.getString((int) R.string.app_review_spec_start_text));
        for (int i = 0; i < l.u(list); i++) {
            SpecsEntity specsEntity = (SpecsEntity) l.y(list, i);
            if (specsEntity != null) {
                if (i != 0) {
                    sb.append("；");
                }
                sb.append(StringUtil.opt(specsEntity.getSpec_value(), com.pushsdk.a.d));
            }
        }
        return sb.toString();
    }

    private static void m(List<CommentPicture> list, Comment.VideoEntity videoEntity, List<Comment.PicturesEntity> list2, Comment comment, boolean z) {
        if (videoEntity == null && list2 == null) {
            return;
        }
        if (list2 != null && !list2.isEmpty()) {
            if (videoEntity == null) {
                Iterator V = l.V(list2);
                while (V.hasNext()) {
                    o(list, comment, (Comment.PicturesEntity) V.next(), z, false, null, null);
                }
                return;
            }
            int u = l.u(list2);
            int min = Math.min(u, videoEntity.getPosition());
            for (int i = 0; i <= u; i++) {
                if (i == min) {
                    p(list, comment, videoEntity, z, false, null, null);
                }
                if (i < u) {
                    o(list, comment, (Comment.PicturesEntity) l.y(list2, i), z, false, null, null);
                }
            }
            return;
        }
        p(list, comment, videoEntity, z, false, null, null);
    }

    private static void n(List<CommentPicture> list, Comment.MoreAppendEntity moreAppendEntity, Comment comment, int[] iArr) {
        int i;
        if (moreAppendEntity == null) {
            return;
        }
        String comment2 = moreAppendEntity.getComment();
        Comment.VideoEntity video = moreAppendEntity.getVideo();
        List<Comment.PicturesEntity> pictures = moreAppendEntity.getPictures();
        if (video == null && pictures == null) {
            return;
        }
        if (pictures != null && !pictures.isEmpty()) {
            if (video == null) {
                Iterator V = l.V(pictures);
                while (V.hasNext()) {
                    o(list, comment, (Comment.PicturesEntity) V.next(), true, true, comment2, iArr);
                }
                return;
            }
            int u = l.u(pictures);
            int position = video.getPosition();
            if (position < 0) {
                i = 0;
            } else if (position > u) {
                i = u;
            } else {
                i = position;
            }
            for (int i2 = 0; i2 <= u; i2++) {
                if (i2 == i) {
                    p(list, comment, video, true, true, comment2, iArr);
                }
                if (i2 < u) {
                    o(list, comment, (Comment.PicturesEntity) l.y(pictures, i2), true, true, comment2, iArr);
                }
            }
            return;
        }
        p(list, comment, video, true, true, comment2, iArr);
    }

    private static void o(List<CommentPicture> list, Comment comment, Comment.PicturesEntity picturesEntity, boolean z, boolean z2, String str, int[] iArr) {
        if (picturesEntity != null && !TextUtils.isEmpty(picturesEntity.url)) {
            list.add(new CommentPicture(comment, (com.xunmeng.pinduoduo.api_review.entity.c) null, picturesEntity, l.u(list), z, z2, str));
            if (iArr != null) {
                iArr[0] = l.b(iArr, 0) + 1;
            }
        }
    }

    private static void p(List<CommentPicture> list, Comment comment, Comment.VideoEntity videoEntity, boolean z, boolean z2, String str, int[] iArr) {
        if (videoEntity != null) {
            list.add(new CommentPicture(comment, q(videoEntity), (Comment.PicturesEntity) null, l.u(list), z, z2, str));
            if (iArr != null) {
                iArr[0] = l.b(iArr, 0) + 1;
            }
        }
    }

    private static com.xunmeng.pinduoduo.api_review.entity.c q(Comment.VideoEntity videoEntity) {
        com.xunmeng.pinduoduo.api_review.entity.c cVar = new com.xunmeng.pinduoduo.api_review.entity.c();
        cVar.f6465a = videoEntity.getTranscodedUrl();
        cVar.c = videoEntity.getCoverImageUrl();
        cVar.b = 0;
        cVar.d = videoEntity.isPlayMusic();
        cVar.e = videoEntity.getMusicId();
        Comment.MusicInfo musicInfo = videoEntity.getMusicInfo();
        if (musicInfo != null) {
            cVar.f = musicInfo.getMusicName();
        }
        return cVar;
    }

    public static void f(List<Comment> list, String str, Map<String, String> map) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Comment comment = (Comment) V.next();
            if (comment == null) {
                V.remove();
            } else {
                List fromJson2List = JSONFormatUtils.fromJson2List(comment.specs, SpecsEntity.class);
                if (!fromJson2List.isEmpty()) {
                    comment.pddIndeedSpecA = k(fromJson2List);
                    comment.pddIndeedSpecC = l(fromJson2List);
                } else if (!TextUtils.isEmpty(comment.specs) && !l.R("[]", comment.specs)) {
                    comment.pddIndeedSpecA = comment.specs;
                    comment.pddIndeedSpecC = comment.specs;
                }
                comment.pddAppendGoodsId = str;
                comment.pddAppendQueryMap = map;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void g(List<Comment> list, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Comment comment = (Comment) V.next();
            if (comment == null || !TextUtils.equals(comment.sku_id, str)) {
                V.remove();
            }
        }
    }

    public static void j() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (c.size() == 5) {
            c.pop();
        }
        c.push(Long.valueOf(elapsedRealtime));
    }
}
