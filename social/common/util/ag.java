package com.xunmeng.pinduoduo.social.common.util;

import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.social.common.entity.ImgsVideoTrackEntity;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.entity.TemplateRelatedGoodsEntity;
import com.xunmeng.pinduoduo.social.common.entity.template.ComplexElementDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import com.xunmeng.pinduoduo.social.common.r.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ag {
    public static TemplateRelatedGoodsEntity b(Moment moment) {
        List<UniversalDetailConDef> templateDetail;
        String str = null;
        if (moment == null || (templateDetail = moment.getTemplateDetail()) == null || templateDetail.isEmpty()) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(templateDetail);
        String str2 = null;
        String str3 = null;
        while (V.hasNext()) {
            UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
            if (universalDetailConDef != null) {
                String type = universalDetailConDef.getType();
                if (!TextUtils.isEmpty(type) && TextUtils.equals(type, "card")) {
                    str3 = universalDetailConDef.getOrientation();
                    str = universalDetailConDef.getGoodsId();
                    str2 = universalDetailConDef.getMallId();
                }
            }
        }
        return TemplateRelatedGoodsEntity.patchTemplateRelatedGoodsEntity(str, str2, str3);
    }

    public static boolean c(Moment moment) {
        List<UniversalDetailConDef> templateDetail;
        if (moment == null || (templateDetail = moment.getTemplateDetail()) == null || templateDetail.isEmpty()) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(templateDetail);
        while (V.hasNext()) {
            UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
            if (universalDetailConDef != null) {
                String type = universalDetailConDef.getType();
                if (!TextUtils.isEmpty(type) && TextUtils.equals(type, "title")) {
                    List<UniversalElementDef> content = universalDetailConDef.getContent();
                    return (content == null || content.isEmpty()) ? false : true;
                }
            }
        }
        return false;
    }

    public static String d(Moment moment) {
        String str = null;
        if (moment == null) {
            return null;
        }
        List<UniversalDetailConDef> templateDetail = moment.getTemplateDetail();
        if (templateDetail != null && !templateDetail.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(templateDetail);
            while (V.hasNext()) {
                UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
                if (universalDetailConDef != null) {
                    String type = universalDetailConDef.getType();
                    if (!TextUtils.isEmpty(type) && TextUtils.equals(type, "card")) {
                        str = universalDetailConDef.getMallId();
                    }
                }
            }
        }
        return str;
    }

    public static String e(Moment moment) {
        String str = null;
        if (moment == null) {
            return null;
        }
        List<UniversalDetailConDef> templateDetail = moment.getTemplateDetail();
        if (templateDetail != null && !templateDetail.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(templateDetail);
            while (V.hasNext()) {
                UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
                if (universalDetailConDef != null) {
                    String type = universalDetailConDef.getType();
                    if (!TextUtils.isEmpty(type) && TextUtils.equals(type, "card")) {
                        str = universalDetailConDef.getBrandId();
                    }
                }
            }
        }
        return str;
    }

    public static List<ImgsVideoTrackEntity> f(Moment moment) {
        List<UniversalDetailConDef> templateDetail;
        if (moment == null || (templateDetail = moment.getTemplateDetail()) == null || templateDetail.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(templateDetail);
        UniversalElementDef universalElementDef = null;
        while (V.hasNext()) {
            UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
            if (universalDetailConDef != null) {
                String type = universalDetailConDef.getType();
                if (!TextUtils.isEmpty(type) && TextUtils.equals(type, "image_area")) {
                    List<UniversalElementDef> content = universalDetailConDef.getContent();
                    if (content == null || content.isEmpty()) {
                        return null;
                    }
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
                    while (V2.hasNext()) {
                        UniversalElementDef universalElementDef2 = (UniversalElementDef) V2.next();
                        if (universalElementDef2 != null) {
                            String type2 = universalElementDef2.getType();
                            if (!TextUtils.isEmpty(type2)) {
                                if (TextUtils.equals(type2, "image")) {
                                    arrayList2.add(universalElementDef2);
                                } else if (TextUtils.equals(type2, "video")) {
                                    universalElementDef = universalElementDef2;
                                }
                            }
                        }
                    }
                    if (universalElementDef != null) {
                        arrayList.add(ImgsVideoTrackEntity.patchImgsVideoTrackEntity(universalElementDef.getGoodsId(), universalElementDef.getMallId(), true));
                    }
                    if (!arrayList2.isEmpty()) {
                        Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList2);
                        while (V3.hasNext()) {
                            UniversalElementDef universalElementDef3 = (UniversalElementDef) V3.next();
                            if (universalElementDef3 != null) {
                                arrayList.add(ImgsVideoTrackEntity.patchImgsVideoTrackEntity(universalElementDef3.getGoodsId(), universalElementDef3.getMallId(), false));
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static UniversalDetailConDef h(Moment moment) {
        if (moment == null) {
            return null;
        }
        List<UniversalDetailConDef> templateDetail = moment.getTemplateDetail();
        if (templateDetail != null && !templateDetail.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(templateDetail);
            while (V.hasNext()) {
                UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
                if (universalDetailConDef != null) {
                    String type = universalDetailConDef.getType();
                    if (!TextUtils.isEmpty(type) && TextUtils.equals(type, "title")) {
                        return universalDetailConDef;
                    }
                }
            }
            return null;
        }
        UniversalDetailConDef title = moment.getTitle();
        if (title != null) {
            String type2 = title.getType();
            if (TextUtils.isEmpty(type2) || !TextUtils.equals(type2, "title")) {
                return null;
            }
            return title;
        }
        return null;
    }

    public static boolean i(UniversalDetailConDef universalDetailConDef) {
        List<UniversalElementDef> content;
        if (universalDetailConDef == null || (content = universalDetailConDef.getContent()) == null || content.isEmpty()) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
        while (V.hasNext()) {
            UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
            if (universalElementDef != null) {
                String type = universalElementDef.getType();
                if (TextUtils.isEmpty(type)) {
                    continue;
                } else if (!TextUtils.equals(type, PayChannel.IconContentVO.TYPE_TEXT) && !TextUtils.equals(type, "tag")) {
                    if (TextUtils.equals(type, "image")) {
                        if (!TextUtils.isEmpty(universalElementDef.getImgUrl())) {
                            return true;
                        }
                    } else if (TextUtils.equals(type, "iconfont")) {
                        if (!TextUtils.isEmpty(universalElementDef.getIconValue())) {
                            return true;
                        }
                    } else if (TextUtils.equals(type, "avatar_list") && !a.c(universalElementDef.getAvatarList())) {
                        return true;
                    }
                } else if (!TextUtils.isEmpty(universalElementDef.getText())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String j(UniversalDetailConDef universalDetailConDef) {
        boolean z;
        String str = null;
        if (universalDetailConDef == null) {
            return null;
        }
        String type = universalDetailConDef.getType();
        if (TextUtils.isEmpty(type)) {
            return null;
        }
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(type, "text_area") && !com.xunmeng.pinduoduo.aop_defensor.l.R(type, "text_link_area")) {
            z = false;
        } else {
            z = true;
        }
        if (z && TextUtils.isEmpty(universalDetailConDef.getLinkUrl())) {
            List<UniversalElementDef> content = universalDetailConDef.getContent();
            if (content != null && !content.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
                while (V.hasNext()) {
                    UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
                    if (universalElementDef != null) {
                        String type2 = universalElementDef.getType();
                        if (!TextUtils.isEmpty(type2) && TextUtils.equals(type2, PayChannel.IconContentVO.TYPE_TEXT) && TextUtils.isEmpty(str) && TextUtils.isEmpty(universalElementDef.getLinkUrl())) {
                            str = universalElementDef.getText();
                        }
                    }
                }
            }
            return str;
        }
        return null;
    }

    public static boolean k(ComplexElementDef complexElementDef) {
        boolean z = false;
        if (complexElementDef == null) {
            return false;
        }
        List<UniversalElementDef> content = complexElementDef.getContent();
        if (content != null && !content.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
            while (V.hasNext()) {
                UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
                if (universalElementDef != null) {
                    String type = universalElementDef.getType();
                    if (!TextUtils.isEmpty(type) && TextUtils.equals(type, "avatar_list")) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public static void n(UniversalDetailConDef universalDetailConDef, Review review) {
        String str;
        if (universalDetailConDef == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007507", "0");
            return;
        }
        List<UniversalElementDef> content = universalDetailConDef.getContent();
        if (content != null && !content.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
            UniversalElementDef universalElementDef = null;
            while (V.hasNext()) {
                UniversalElementDef universalElementDef2 = (UniversalElementDef) V.next();
                if (universalElementDef2 != null) {
                    String type = universalElementDef2.getType();
                    if (!TextUtils.isEmpty(type)) {
                        if (TextUtils.equals(type, "image")) {
                            arrayList.add(universalElementDef2);
                        } else if (TextUtils.equals(type, "video")) {
                            universalElementDef = universalElementDef2;
                        }
                    }
                }
            }
            if (universalElementDef != null) {
                Review.ReviewVideo reviewVideo = new Review.ReviewVideo();
                reviewVideo.setUrl(universalElementDef.getUrl());
                reviewVideo.setLinkUrl(universalElementDef.getLinkUrl());
                reviewVideo.setGoodsId(universalElementDef.getGoodsId());
                reviewVideo.setWidth(universalElementDef.getWidth());
                reviewVideo.setHeight(universalElementDef.getHeight());
                reviewVideo.setCoverImageUrl(universalElementDef.getCoverImgUrl());
                reviewVideo.setCoverImageWidth(String.valueOf(universalElementDef.getCoverImgWidth()));
                reviewVideo.setCoverImageHeight(String.valueOf(universalElementDef.getCoverImgHeight()));
                reviewVideo.setNeedTranscode(Boolean.valueOf(universalElementDef.isNeedTranscode()));
                if (universalElementDef.getBrowserParams() != null) {
                    reviewVideo.setBrowserParams(JSONFormatUtils.toJson(universalElementDef.getBrowserParams()));
                }
                if (!TextUtils.isEmpty(reviewVideo.getUrl())) {
                    review.setReviewVideo(reviewVideo);
                } else {
                    review.setReviewVideo(null);
                    com.xunmeng.pinduoduo.aop_defensor.l.C(arrayList, 0, UniversalElementDef.patchUniversalElementDef("image", "https://funimg.pddpic.com/2020-06-08/bcc44544-6b55-4f2c-8c19-cf6fe3a72e6f.png", 1125, 1125));
                }
            } else {
                review.setReviewVideo(null);
            }
            if (!arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList));
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
                while (V2.hasNext()) {
                    UniversalElementDef universalElementDef3 = (UniversalElementDef) V2.next();
                    if (universalElementDef3 != null && !TextUtils.isEmpty(universalElementDef3.getImgUrl())) {
                        if (universalElementDef3.getBrowserParams() != null) {
                            str = JSONFormatUtils.toJson(universalElementDef3.getBrowserParams());
                        } else {
                            str = null;
                        }
                        arrayList2.add(ReviewPicInfo.patchReviewPicInfo(universalElementDef3.getImgUrl(), universalElementDef3.getLinkUrl(), universalElementDef3.getGoodsId(), universalElementDef3.getMallId(), universalElementDef3.getImgWidth(), universalElementDef3.getImgHeight(), str, universalElementDef3.getEffectInfo()));
                    }
                }
                review.setReviewPicInfos(arrayList2);
                return;
            }
            review.setReviewPicInfos(null);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007508", "0");
    }

    public static String[] p(String[] strArr, int i) {
        if (strArr != null && i >= 0 && i < strArr.length) {
            String[] strArr2 = new String[strArr.length - 1];
            int i2 = 0;
            for (int i3 = 0; i3 < strArr.length; i3++) {
                if (i3 != i) {
                    strArr2[i2] = strArr[i3];
                    i2++;
                }
            }
            return strArr2;
        }
        return strArr;
    }

    private static Pair<Integer, Integer> q(List<UniversalElementDef> list, int i) {
        TextPaint textPaint = new TextPaint();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        int i2 = 0;
        int i3 = 0;
        while (V.hasNext()) {
            UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
            if (universalElementDef != null) {
                String type = universalElementDef.getType();
                if (TextUtils.isEmpty(type)) {
                    continue;
                } else if (TextUtils.equals(type, "avatar_list")) {
                    int imgWidth = universalElementDef.getImgWidth();
                    List<String> avatarList = universalElementDef.getAvatarList();
                    if (avatarList != null) {
                        i3 = com.xunmeng.pinduoduo.aop_defensor.l.u(avatarList);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if (i4 == 0) {
                                i2 += ScreenUtil.dip2px(imgWidth);
                            } else {
                                i2 = (int) (i2 + (ScreenUtil.dip2px(imgWidth) * 0.65f));
                            }
                        }
                        if (i2 > i) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else if (TextUtils.equals(type, PayChannel.IconContentVO.TYPE_TEXT)) {
                    String text = universalElementDef.getText();
                    int fontSize = universalElementDef.getFontSize();
                    if (!TextUtils.isEmpty(text)) {
                        textPaint.setTextSize(ScreenUtil.dip2px(fontSize));
                        i2 = (int) (i2 + textPaint.measureText(text));
                        if (i2 > i) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else if (TextUtils.equals(type, "image")) {
                    String imgUrl = universalElementDef.getImgUrl();
                    int imgWidth2 = universalElementDef.getImgWidth();
                    if (!TextUtils.isEmpty(imgUrl) && (i2 = i2 + ScreenUtil.dip2px(imgWidth2)) > i) {
                        break;
                    }
                } else if (TextUtils.equals(type, "iconfont")) {
                    String iconValue = universalElementDef.getIconValue();
                    int fontSize2 = universalElementDef.getFontSize();
                    if (!TextUtils.isEmpty(iconValue) && (i2 = i2 + ScreenUtil.dip2px(fontSize2)) > i) {
                        break;
                    }
                } else if (TextUtils.equals(type, "space")) {
                    int width = universalElementDef.getWidth();
                    if (width > 0 && (i2 = i2 + ScreenUtil.dip2px(width)) > i) {
                        break;
                    }
                } else if (TextUtils.equals(type, "tag")) {
                    String text2 = universalElementDef.getText();
                    int fontSize3 = universalElementDef.getFontSize();
                    if (!TextUtils.isEmpty(text2)) {
                        textPaint.setTextSize(ScreenUtil.dip2px(fontSize3));
                        i2 = (int) (i2 + textPaint.measureText(text2));
                        if (i2 > i) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return new Pair<>(Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static String a(Moment moment) {
        List<UniversalDetailConDef> templateDetail = moment.getTemplateDetail();
        if (templateDetail == null || templateDetail.isEmpty()) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(templateDetail);
        while (V.hasNext()) {
            UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
            if (universalDetailConDef != null) {
                String type = universalDetailConDef.getType();
                if (!TextUtils.isEmpty(type) && (TextUtils.equals(type, "text_area") || TextUtils.equals(type, "text_link_area"))) {
                    if (!TextUtils.isEmpty(universalDetailConDef.getLinkUrl())) {
                        return null;
                    }
                    return j(universalDetailConDef);
                }
            }
        }
        return null;
    }

    public static boolean g(List<UniversalElementDef> list) {
        if (a.c(list)) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
            if (universalElementDef != null && !TextUtils.isEmpty(universalElementDef.getLinkUrl())) {
                return true;
            }
        }
        return false;
    }

    public static UniversalDetailConDef l(List<UniversalDetailConDef> list) {
        if (!a.c(list)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
                if (universalDetailConDef != null && TextUtils.equals(universalDetailConDef.getType(), "text_area")) {
                    return universalDetailConDef;
                }
            }
            return null;
        }
        return null;
    }

    public static int m(Moment moment, Review review) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V((List) a.C0881a.a(moment).g(ah.f22118a).c(new ArrayList(0)));
        while (V.hasNext()) {
            UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
            if (universalDetailConDef != null && TextUtils.equals("image_area", universalDetailConDef.getType())) {
                n(universalDetailConDef, review);
                return universalDetailConDef.getSlip();
            }
        }
        return 1;
    }

    public static void o(List<UniversalElementDef> list, int i) {
        if (a.c(list)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000750r", "0");
            return;
        }
        Pair<Integer, Integer> q = q(list, i);
        if (q == null) {
            return;
        }
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) q.first);
        int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) q.second);
        if (b <= i) {
            return;
        }
        if (b2 <= 1) {
            r(list);
            return;
        }
        s(list);
        int max = Math.max(0, b2 - 1);
        for (int i2 = 0; i2 < max; i2++) {
            Pair<Integer, Integer> q2 = q(list, i);
            if (q2 != null) {
                int b3 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) q2.first);
                int b4 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) q2.second);
                if (b3 > i) {
                    if (b4 <= 1) {
                        r(list);
                        return;
                    }
                    s(list);
                } else {
                    return;
                }
            }
        }
    }

    private static void r(List<UniversalElementDef> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
            if (universalElementDef != null) {
                String type = universalElementDef.getType();
                if (!TextUtils.isEmpty(type) && TextUtils.equals(type, PayChannel.IconContentVO.TYPE_TEXT)) {
                    universalElementDef.setFontSize(Math.max(0, universalElementDef.getFontSize() - 1));
                }
            }
        }
    }

    private static void s(List<UniversalElementDef> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
            if (universalElementDef != null) {
                String type = universalElementDef.getType();
                if (!TextUtils.isEmpty(type) && TextUtils.equals(type, "avatar_list")) {
                    String[] avatarListArray = universalElementDef.getAvatarListArray();
                    if (avatarListArray != null && avatarListArray.length > 0) {
                        universalElementDef.setAvatarList(p(avatarListArray, Math.max(0, avatarListArray.length - 1)));
                        return;
                    }
                    return;
                }
            }
        }
    }
}
