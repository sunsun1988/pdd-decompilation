package com.xunmeng.pinduoduo.social.common.view.template;

import android.content.Context;
import android.support.v4.util.Pair;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.amui.flexibleview.a.a;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.User;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.entity.template.ComplexElementDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import com.xunmeng.pinduoduo.social.common.media_browser.gv;
import com.xunmeng.pinduoduo.social.common.util.bu;
import com.xunmeng.pinduoduo.social.common.view.SquareFrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class VideoTypeView extends FlexibleLinearLayout {
    private static int h = 7;
    private SquareFrameLayout i;
    private ImageView j;
    private ImageView k;
    private FlexibleView l;
    private RoundedImageView m;
    private TextView n;
    private Pair<Integer, Integer> o;
    private String p;
    private String q;
    private String r;
    private String s;
    private String t;
    private boolean u;

    public VideoTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ReviewPicInfo e(List list) {
        return (ReviewPicInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    public void a(UniversalDetailConDef universalDetailConDef, Moment moment) {
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.o = null;
        this.u = false;
        z();
        if (universalDetailConDef == null) {
            setVisibility(8);
            return;
        }
        UniversalElementDef video = universalDetailConDef.getVideo();
        List<ComplexElementDef> complexContent = universalDetailConDef.getComplexContent();
        if (video == null && com.xunmeng.pinduoduo.social.common.util.a.c(complexContent)) {
            setVisibility(8);
            return;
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
        Review review = moment.getReview();
        if (review == null) {
            review = new Review();
        }
        if (TextUtils.isEmpty(review.getReview_id())) {
            review.setReview_id(moment.getDefaultReviewId());
        }
        if (video != null) {
            Review.ReviewVideo reviewVideo = new Review.ReviewVideo();
            reviewVideo.setUrl(video.getUrl());
            reviewVideo.setWidth(video.getWidth());
            reviewVideo.setHeight(video.getHeight());
            this.p = video.getCoverImgUrl();
            reviewVideo.setCoverImageUrl(video.getCoverImgUrl());
            reviewVideo.setCoverImageWidth(String.valueOf(video.getCoverImgWidth()));
            reviewVideo.setCoverImageHeight(String.valueOf(video.getCoverImgHeight()));
            reviewVideo.setNeedTranscode(Boolean.valueOf(video.isNeedTranscode()));
            this.q = video.getLinkUrl();
            this.s = video.getGoodsId();
            this.t = video.getMallId();
            this.r = video.getTrackMark();
            if (!TextUtils.isEmpty(reviewVideo.getUrl())) {
                this.u = false;
                review.setReviewVideo(reviewVideo);
                review.setReviewPicInfos(null);
            } else {
                this.u = true;
                review.setReviewVideo(null);
                UniversalElementDef patchUniversalElementDef = UniversalElementDef.patchUniversalElementDef("image", "https://funimg.pddpic.com/2020-06-08/bcc44544-6b55-4f2c-8c19-cf6fe3a72e6f.png", 1125, 1125);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(ReviewPicInfo.patchReviewPicInfo(patchUniversalElementDef.getImgUrl(), this.q, this.s, this.t, patchUniversalElementDef.getImgWidth(), patchUniversalElementDef.getImgHeight(), null, patchUniversalElementDef.getEffectInfo()));
                review.setReviewPicInfos(arrayList);
            }
        } else {
            this.u = false;
            review.setReviewVideo(null);
            review.setReviewPicInfos(null);
        }
        moment.setReview(review);
        w(moment);
        if (complexContent != null && !complexContent.isEmpty() && !this.u) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(complexContent);
            while (V.hasNext()) {
                ComplexElementDef complexElementDef = (ComplexElementDef) V.next();
                if (complexElementDef != null && !TextUtils.isEmpty(complexElementDef.getType()) && TextUtils.equals(complexElementDef.getType(), "video_header")) {
                    x(complexElementDef, moment);
                }
            }
            return;
        }
        this.l.setVisibility(8);
        this.m.setVisibility(8);
        this.n.setVisibility(8);
    }

    private void x(ComplexElementDef complexElementDef, final Moment moment) {
        if (complexElementDef == null) {
            this.m.setVisibility(8);
            this.n.setVisibility(8);
            return;
        }
        int height = complexElementDef.getHeight();
        String[] colorRange = complexElementDef.getColorRange();
        if (height != 0 && colorRange != null && colorRange.length >= 2) {
            if (this.o.first != null) {
                ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
                layoutParams.width = com.xunmeng.pinduoduo.aop_defensor.p.b(this.o.first);
                layoutParams.height = ScreenUtil.dip2px(height);
                this.l.setVisibility(0);
                int[] iArr = new int[colorRange.length];
                for (int i = 0; i < colorRange.length; i++) {
                    iArr[i] = com.xunmeng.pinduoduo.social.common.util.c.m(colorRange[i], -15395562);
                }
                this.l.getRender().as().g(iArr).o();
            }
        } else {
            this.l.setVisibility(8);
        }
        List<UniversalElementDef> content = complexElementDef.getContent();
        if (!com.xunmeng.pinduoduo.social.common.util.a.c(content)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(content); i2++) {
                UniversalElementDef universalElementDef = (UniversalElementDef) com.xunmeng.pinduoduo.aop_defensor.l.y(content, i2);
                if (universalElementDef != null) {
                    String type = universalElementDef.getType();
                    if (!TextUtils.isEmpty(type)) {
                        if (TextUtils.equals(type, PayChannel.IconContentVO.TYPE_TEXT)) {
                            String text = universalElementDef.getText();
                            int fontSize = universalElementDef.getFontSize();
                            String fontColor = universalElementDef.getFontColor();
                            if (!TextUtils.isEmpty(text) && fontSize != 0) {
                                SpannableString spannableString = new SpannableString(text);
                                spannableString.setSpan(new AbsoluteSizeSpan(fontSize, true), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(text), 33);
                                spannableString.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.social.common.util.c.m(fontColor, -15395562)), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(text), 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                            }
                        } else if (TextUtils.equals(type, User.ROLE_USER)) {
                            String imgUrl = universalElementDef.getImgUrl();
                            int imgWidth = universalElementDef.getImgWidth();
                            final String linkUrl = universalElementDef.getLinkUrl();
                            String userName = universalElementDef.getUserName();
                            int fontSize2 = universalElementDef.getFontSize();
                            String fontColor2 = universalElementDef.getFontColor();
                            if (!TextUtils.isEmpty(userName) && fontSize2 != 0) {
                                if (com.xunmeng.pinduoduo.aop_defensor.l.m(userName) > h) {
                                    userName = com.xunmeng.pinduoduo.amui.b.e.a(userName, 0, 5) + "...";
                                }
                                SpannableString spannableString2 = new SpannableString(userName);
                                spannableString2.setSpan(new AbsoluteSizeSpan(fontSize2, true), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(userName), 33);
                                spannableString2.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.social.common.util.c.m(fontColor2, -15395562)), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(userName), 33);
                                spannableStringBuilder.append((CharSequence) spannableString2);
                            }
                            if (!TextUtils.isEmpty(imgUrl)) {
                                if (imgWidth > 0) {
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.m.getLayoutParams();
                                    float f = imgWidth;
                                    marginLayoutParams.width = ScreenUtil.dip2px(f);
                                    marginLayoutParams.height = ScreenUtil.dip2px(f);
                                    marginLayoutParams.rightMargin = ScreenUtil.dip2px(4.0f);
                                    this.m.setVisibility(0);
                                    com.xunmeng.pinduoduo.social.common.util.e.e(getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(imgUrl).centerCrop().into(this.m);
                                } else {
                                    this.m.setVisibility(8);
                                }
                            } else {
                                this.m.setVisibility(8);
                            }
                            if (this.m.getVisibility() == 0) {
                                this.m.setOnClickListener(new View.OnClickListener(this, linkUrl, moment) { // from class: com.xunmeng.pinduoduo.social.common.view.template.as

                                    /* renamed from: a  reason: collision with root package name */
                                    private final VideoTypeView f22227a;
                                    private final String b;
                                    private final Moment c;

                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View view) {
                                        this.f22227a.b(this.b, this.c, view);
                                    }

                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    {
                                        this.f22227a = this;
                                        this.b = linkUrl;
                                        this.c = moment;
                                    }
                                });
                            }
                        }
                    }
                }
            }
            if (!spannableStringBuilder.toString().isEmpty()) {
                this.n.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, spannableStringBuilder);
                return;
            }
            this.n.setVisibility(8);
            return;
        }
        this.m.setVisibility(8);
        this.n.setVisibility(8);
    }

    private void y() {
        this.i.setVisibility(8);
    }

    private void z() {
        this.i.setVisibility(8);
        this.l.setVisibility(8);
        this.m.setVisibility(8);
        this.n.setVisibility(8);
    }

    public VideoTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        v(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c057f, (ViewGroup) this, true));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean f(List list) {
        return !list.isEmpty();
    }

    private void v(View view) {
        this.i = (SquareFrameLayout) view.findViewById(R.id.pdd_res_0x7f090685);
        this.j = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909a9);
        this.k = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909aa);
        this.l = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091ed8);
        this.m = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909ad);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091706);
    }

    private void w(final Moment moment) {
        int i;
        y();
        final Review review = moment.getReview();
        if (review != null) {
            i = review.getShowCount();
        } else {
            i = 0;
        }
        if (i > 0) {
            final AtomicReference atomicReference = new AtomicReference(Float.valueOf(1.0f));
            if (bu.a(review.getReviewVideo())) {
                if (com.xunmeng.pinduoduo.social.common.util.ap.b(moment)) {
                    this.o = com.xunmeng.pinduoduo.social.common.util.as.h(review.getReviewVideo().getWidth(), review.getReviewVideo().getHeight());
                } else {
                    this.o = com.xunmeng.pinduoduo.social.common.util.as.c(review.getReviewVideo().getWidth(), review.getReviewVideo().getHeight());
                }
                if (this.o.first != null && this.o.second != null) {
                    int b = com.xunmeng.pinduoduo.aop_defensor.p.b(this.o.first);
                    int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b(this.o.second);
                    atomicReference.set(Float.valueOf((b2 * 1.0f) / b));
                    review.getReviewVideo().setOverrideWidth(b);
                    review.getReviewVideo().setOverrideHeight(b2);
                }
                if (this.o.first != null && this.o.second != null) {
                    ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
                    layoutParams.width = com.xunmeng.pinduoduo.aop_defensor.p.b(this.o.first);
                    layoutParams.height = com.xunmeng.pinduoduo.aop_defensor.p.b(this.o.second);
                    this.i.setLayoutParams(layoutParams);
                    this.i.setRatio(com.xunmeng.pinduoduo.aop_defensor.p.d((Float) atomicReference.get()));
                    this.i.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.U(this.k, 0);
                }
                if (!TextUtils.isEmpty(this.p)) {
                    GlideUtils.Builder diskCacheStrategy = com.xunmeng.pinduoduo.social.common.util.e.c(getContext()).load(this.p).centerCrop().diskCacheStrategy(DiskCacheStrategy.SOURCE);
                    if (this.o.first != null && this.o.second != null) {
                        diskCacheStrategy.override(com.xunmeng.pinduoduo.aop_defensor.p.b(this.o.first), com.xunmeng.pinduoduo.aop_defensor.p.b(this.o.second));
                    }
                    diskCacheStrategy.imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN);
                    diskCacheStrategy.build().into(this.j);
                }
                this.i.setOnClickListener(new View.OnClickListener(this, moment, review) { // from class: com.xunmeng.pinduoduo.social.common.view.template.ao

                    /* renamed from: a  reason: collision with root package name */
                    private final VideoTypeView f22224a;
                    private final Moment b;
                    private final Review c;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f22224a.g(this.b, this.c, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22224a = this;
                        this.b = moment;
                        this.c = review;
                    }
                });
                return;
            } else if (this.u) {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(review.getReviewPicInfos()).g(ap.f22225a).h(aq.f22226a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, moment, atomicReference, review) { // from class: com.xunmeng.pinduoduo.social.common.view.template.ar
                    private final VideoTypeView b;
                    private final Moment c;
                    private final AtomicReference d;
                    private final Review e;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.c(this.c, this.d, this.e, (ReviewPicInfo) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = moment;
                        this.d = atomicReference;
                        this.e = review;
                    }
                });
                return;
            } else {
                this.i.setVisibility(8);
                return;
            }
        }
        this.i.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(String str, Moment moment, View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && !TextUtils.isEmpty(str)) {
            RouterService.getInstance().go(getContext(), str, com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), moment).pageElSn(2413097).click().track());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(final Moment moment, AtomicReference atomicReference, final Review review, ReviewPicInfo reviewPicInfo) {
        Pair<Integer, Integer> f;
        if (com.xunmeng.pinduoduo.social.common.util.ap.b(moment)) {
            f = com.xunmeng.pinduoduo.social.common.util.as.h(reviewPicInfo.getWidth(), reviewPicInfo.getHeight());
        } else {
            f = com.xunmeng.pinduoduo.social.common.util.as.f(reviewPicInfo.getWidth(), reviewPicInfo.getHeight());
        }
        if (f.first != null && f.second != null) {
            this.i.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.k, 8);
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b(f.first);
            int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b(f.second);
            atomicReference.set(Float.valueOf((b2 * 1.0f) / b));
            reviewPicInfo.setOverrideWidth(b);
            reviewPicInfo.setOverrideHeight(b2);
            this.i.setBackgroundColor(-1);
            ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
            layoutParams.width = b;
            layoutParams.height = b2;
            this.i.setLayoutParams(layoutParams);
            this.i.setRatio(com.xunmeng.pinduoduo.aop_defensor.p.d((Float) atomicReference.get()));
            if (!TextUtils.isEmpty(reviewPicInfo.getUrl())) {
                GlideUtils.Builder diskCacheStrategy = com.xunmeng.pinduoduo.social.common.util.e.c(getContext()).load(reviewPicInfo.getUrl()).override(b, b2).centerCrop().diskCacheStrategy(DiskCacheStrategy.SOURCE);
                diskCacheStrategy.imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN);
                reviewPicInfo.setThumbnailUrl(diskCacheStrategy.getRealLoadUrl());
                diskCacheStrategy.build().into(this.j);
                this.i.setOnClickListener(new View.OnClickListener(this, moment, review) { // from class: com.xunmeng.pinduoduo.social.common.view.template.at

                    /* renamed from: a  reason: collision with root package name */
                    private final VideoTypeView f22228a;
                    private final Moment b;
                    private final Review c;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f22228a.d(this.b, this.c, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22228a = this;
                        this.b = moment;
                        this.c = review;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(Moment moment, Review review, View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && moment != null) {
            gv.a.L().ah(false).R(0).T(false).Q(review).ai(moment.getGoods()).O(Collections.singletonList(this.i)).S(com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), moment).pageElSn(2413097).append("review_type", com.xunmeng.pinduoduo.arch.foundation.b.f.c(review).h(au.f22229a).j(-1)).append("review_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(review).h(av.f22230a).j(com.pushsdk.a.d)).click().track()).aj(moment).M("pxq_media_browser").ak().f(getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(Moment moment, Review review, View view) {
        String str;
        if (!com.xunmeng.pinduoduo.util.aa.a() && !TextUtils.isEmpty(this.q)) {
            RouterService routerService = RouterService.getInstance();
            Context context = getContext();
            String str2 = this.q;
            EventTrackSafetyUtils.Builder pageElSn = com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), moment).pageElSn(2413097);
            if (!TextUtils.isEmpty(this.r)) {
                str = this.r;
            } else {
                str = com.pushsdk.a.d;
            }
            routerService.go(context, str2, pageElSn.append("track_mark", str).append("review_type", com.xunmeng.pinduoduo.arch.foundation.b.f.c(review).h(aw.f22231a).j(-1)).append("review_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(review).h(ax.f22232a).j(com.pushsdk.a.d)).click().track());
        }
    }
}
