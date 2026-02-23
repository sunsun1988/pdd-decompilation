package com.xunmeng.pinduoduo.social.common.view.template;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.amui.flexibleview.a.a;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.entity.UniversalTemplateTrackInfo;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.timeline.view.BaseImgsTypeView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class ImgsTypeView extends BaseImgsTypeView {

    /* renamed from: a  reason: collision with root package name */
    protected final boolean f22211a;
    protected List<UniversalElementDef> b;
    protected UniversalElementDef c;
    protected String d;
    protected UniversalTemplateTrackInfo e;

    /* JADX INFO: Access modifiers changed from: protected */
    public void i() {
        this.c = null;
        this.s = null;
        List<UniversalElementDef> list = this.b;
        if (list != null) {
            list.clear();
        }
        this.d = null;
        this.e = null;
    }

    protected abstract EventTrackSafetyUtils.Builder j();

    protected abstract void k();

    /* JADX INFO: Access modifiers changed from: protected */
    public Review h(Review review, String str, UniversalDetailConDef universalDetailConDef) {
        String str2;
        JsonObject jsonObject;
        JsonObject trackInfo;
        JsonObject jsonObject2;
        if (universalDetailConDef == null) {
            return review;
        }
        if (TextUtils.isEmpty(review.getReview_id())) {
            review.setReview_id(str);
        }
        List<UniversalElementDef> content = universalDetailConDef.getContent();
        if (content != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
            while (V.hasNext()) {
                UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
                if (universalElementDef != null) {
                    String type = universalElementDef.getType();
                    if (!TextUtils.isEmpty(type)) {
                        if (TextUtils.equals(type, "image")) {
                            this.b.add(universalElementDef);
                        } else if (TextUtils.equals(type, "video")) {
                            this.c = universalElementDef;
                        }
                    }
                }
            }
        }
        if (this.c != null) {
            Review.ReviewVideo reviewVideo = new Review.ReviewVideo();
            reviewVideo.setUrl(this.c.getUrl());
            reviewVideo.setLinkUrl(this.c.getLinkUrl());
            reviewVideo.setGoodsId(this.c.getGoodsId());
            reviewVideo.setWidth(this.c.getWidth());
            reviewVideo.setHeight(this.c.getHeight());
            reviewVideo.setCoverImageUrl(this.c.getCoverImgUrl());
            reviewVideo.setCoverImageWidth(String.valueOf(this.c.getCoverImgWidth()));
            reviewVideo.setCoverImageHeight(String.valueOf(this.c.getCoverImgHeight()));
            reviewVideo.setNeedTranscode(Boolean.valueOf(this.c.isNeedTranscode()));
            reviewVideo.setJumpType(this.c.getJumpType());
            if (this.c.getTrackInfo() != null) {
                jsonObject2 = this.c.getTrackInfo();
            } else if (universalDetailConDef.getTrackInfo() != null) {
                jsonObject2 = universalDetailConDef.getTrackInfo();
            } else {
                jsonObject2 = null;
            }
            reviewVideo.setTrackInfo(jsonObject2);
            this.s = this.c.getTrackMark();
            if (this.c.getBrowserParams() != null) {
                reviewVideo.setBrowserParams(JSONFormatUtils.toJson(this.c.getBrowserParams()));
            }
            if (!TextUtils.isEmpty(reviewVideo.getUrl())) {
                review.setReviewVideo(reviewVideo);
            } else {
                review.setReviewVideo(null);
                com.xunmeng.pinduoduo.aop_defensor.l.C(this.b, 0, UniversalElementDef.patchUniversalElementDef("image", "https://funimg.pddpic.com/2020-06-08/bcc44544-6b55-4f2c-8c19-cf6fe3a72e6f.png", 1125, 1125));
            }
        } else {
            review.setReviewVideo(null);
        }
        if (!this.b.isEmpty()) {
            ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(this.b));
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
            while (V2.hasNext()) {
                UniversalElementDef universalElementDef2 = (UniversalElementDef) V2.next();
                if (universalElementDef2 != null && !TextUtils.isEmpty(universalElementDef2.getImgUrl())) {
                    if (universalElementDef2.getBrowserParams() != null) {
                        str2 = JSONFormatUtils.toJson(universalElementDef2.getBrowserParams());
                    } else {
                        str2 = null;
                    }
                    if (universalElementDef2.getTrackInfo() != null) {
                        trackInfo = universalElementDef2.getTrackInfo();
                    } else if (universalDetailConDef.getTrackInfo() != null) {
                        trackInfo = universalDetailConDef.getTrackInfo();
                    } else {
                        jsonObject = null;
                        arrayList.add(ReviewPicInfo.patchReviewPicInfo(universalElementDef2.getJumpType(), universalElementDef2.getImgUrl(), universalElementDef2.getLinkUrl(), universalElementDef2.getGoodsId(), universalElementDef2.getMallId(), universalElementDef2.getImgWidth(), universalElementDef2.getImgHeight(), str2, universalElementDef2.getEffectInfo(), jsonObject));
                    }
                    jsonObject = trackInfo;
                    arrayList.add(ReviewPicInfo.patchReviewPicInfo(universalElementDef2.getJumpType(), universalElementDef2.getImgUrl(), universalElementDef2.getLinkUrl(), universalElementDef2.getGoodsId(), universalElementDef2.getMallId(), universalElementDef2.getImgWidth(), universalElementDef2.getImgHeight(), str2, universalElementDef2.getEffectInfo(), jsonObject));
                }
            }
            review.setReviewPicInfos(arrayList);
        } else {
            review.setReviewPicInfos(null);
        }
        return review;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        if (this.f22211a && !TextUtils.isEmpty(this.d) && !com.xunmeng.pinduoduo.util.aa.a()) {
            Map<String, String> map = null;
            UniversalTemplateTrackInfo universalTemplateTrackInfo = this.e;
            if (universalTemplateTrackInfo != null && universalTemplateTrackInfo.clickTrackRequired()) {
                map = j().pageElSn(this.e.getPageElSn()).append(com.xunmeng.pinduoduo.social.common.util.ae.e(this.e.getParams())).click().track();
            }
            RouterService.getInstance().go(getContext(), this.d, map);
        }
    }

    public ImgsTypeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22211a = ci.t();
        this.b = new ArrayList(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.view.BaseImgsTypeView
    public void f(View view) {
        super.f(view);
        this.o.setNestedScrollingEnabled(false);
        setEmptyAreaClickConsumer(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.h
            private final ImgsTypeView b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.l((View) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public void g(UniversalDetailConDef universalDetailConDef) {
        i();
        if (universalDetailConDef == null) {
            setVisibility(8);
            return;
        }
        List<UniversalElementDef> content = universalDetailConDef.getContent();
        if (content != null && !content.isEmpty()) {
            this.r = universalDetailConDef.getSlip();
            this.d = universalDetailConDef.getLinkUrl();
            this.e = com.xunmeng.pinduoduo.social.common.util.ae.b(universalDetailConDef);
            if (ci.W()) {
                float imageMaxSizeRadio = universalDetailConDef.getImageMaxSizeRadio();
                if (imageMaxSizeRadio <= 0.0f) {
                    imageMaxSizeRadio = 0.69f;
                }
                setRadioMaxWidth(imageMaxSizeRadio);
            }
            a.C0344a as = getRender().as();
            String outerBgColor = universalDetailConDef.getOuterBgColor();
            int i = -1;
            if (!TextUtils.isEmpty(outerBgColor)) {
                i = com.xunmeng.pinduoduo.social.common.util.c.m(outerBgColor, -1);
            }
            as.f(i);
            as.b(ScreenUtil.dip2px(universalDetailConDef.getRadiusTopLeft())).c(ScreenUtil.dip2px(universalDetailConDef.getRadiusTopRight())).d(ScreenUtil.dip2px(universalDetailConDef.getRadiusBottomLeft())).e(ScreenUtil.dip2px(universalDetailConDef.getRadiusBottomRight())).o();
            setPadding(ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingLeft()), ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingTop()), ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingRight()), ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingBottom()));
            k();
            return;
        }
        setVisibility(8);
    }
}
