package com.xunmeng.pinduoduo.timeline.media_browser;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.stat.EventTrackInfo;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.media_browser.DanMuComponent;
import com.xunmeng.pinduoduo.social.common.media_browser.EntranceComponent;
import com.xunmeng.pinduoduo.social.common.media_browser.ShareProgressComponent;
import com.xunmeng.pinduoduo.social.common.media_browser.gq;
import com.xunmeng.pinduoduo.social.common.util.bp;
import com.xunmeng.pinduoduo.timeline.big_image.BigPageExtraResp;
import com.xunmeng.pinduoduo.timeline.big_imge.BigPageExtraReq;
import com.xunmeng.pinduoduo.timeline.entity.PhotoSearchInfo;
import com.xunmeng.pinduoduo.timeline.media_browser.PxqMediaBrowserFragment;
import com.xunmeng.pinduoduo.timeline.media_browser.component.PxqBottomInputComponent;
import com.xunmeng.pinduoduo.timeline.media_browser.component.PxqGoodsCardComponent;
import com.xunmeng.pinduoduo.timeline.media_browser.component.PxqMallThumbUpComponent;
import com.xunmeng.pinduoduo.timeline.media_browser.component.PxqShareComponent;
import com.xunmeng.pinduoduo.timeline.media_browser.component.PxqThumbUpComponent;
import com.xunmeng.pinduoduo.timeline.media_browser.component.PxqUserInfoComponent;
import com.xunmeng.pinduoduo.timeline.view.b.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PxqMediaBrowserFragment extends PxqBaseMediaBrowserFragment {
    private int aA;
    private long aB;
    private int aC;
    private User aD;
    private PxqMediaBrowserViewModel aE;
    private PxqShareComponent aF;
    private long aG;
    private String az;
    @EventTrackInfo(key = "page_sn", value = "29561")
    private String pageSn;
    @EventTrackInfo(key = "from_business")
    private String trackFromBusiness = com.pushsdk.a.d;
    private Boolean aH = null;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.media_browser.PxqMediaBrowserFragment$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements f.a {
        AnonymousClass1() {
        }

        @Override // com.xunmeng.pinduoduo.timeline.view.b.f.a
        public void c(final PhotoSearchInfo photoSearchInfo) {
            com.xunmeng.pinduoduo.social.common.util.bp.a("PxqMediaBrowserFragment", PxqMediaBrowserFragment.this.getActivity(), new bp.a(this, photoSearchInfo) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.as
                private final PxqMediaBrowserFragment.AnonymousClass1 b;
                private final PhotoSearchInfo c;

                @Override // com.xunmeng.pinduoduo.social.common.util.bp.a
                public void a() {
                    this.b.d(this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = photoSearchInfo;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(final PhotoSearchInfo photoSearchInfo) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(PxqMediaBrowserFragment.this.aF).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(photoSearchInfo) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.at
                private final PhotoSearchInfo b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((PxqShareComponent) obj).handleDownloadFile(false, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.b).h(au.f23517a).j(com.pushsdk.a.d), AppShareChannel.T_SAVE_TO_GALLERY);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = photoSearchInfo;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.timeline.view.b.f.a
        public void b() {
        }
    }

    private com.xunmeng.pinduoduo.social.common.media_browser.a.a aJ() {
        return new com.xunmeng.pinduoduo.social.common.media_browser.a.a() { // from class: com.xunmeng.pinduoduo.timeline.media_browser.PxqMediaBrowserFragment.2

            /* compiled from: Pdd */
            /* renamed from: com.xunmeng.pinduoduo.timeline.media_browser.PxqMediaBrowserFragment$2$1  reason: invalid class name */
            /* loaded from: classes6.dex */
            public class AnonymousClass1 implements com.xunmeng.pinduoduo.social.common.media_browser.a.d {
                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c q(final String str, final long j) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075gC\u0005\u0007%s", "0", Long.valueOf(j));
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this, j, str) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.bc
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;
                        private final long c;
                        private final String d;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.u(this.c, this.d, map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = j;
                            this.d = str;
                        }
                    };
                }

                AnonymousClass1() {
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void A(final long j, final String str, Map map) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, j, str) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.bg
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;
                        private final long c;
                        private final String d;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            this.b.B(this.c, this.d, (EventTrackSafetyUtils.Builder) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = j;
                            this.d = str;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void C(final Moment.Goods goods, final long j, Map map) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, goods, j) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.bi
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;
                        private final Moment.Goods c;
                        private final long d;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            this.b.D(this.c, this.d, (EventTrackSafetyUtils.Builder) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = goods;
                            this.d = j;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void E(Map map) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.bl
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            this.b.F((EventTrackSafetyUtils.Builder) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void F(EventTrackSafetyUtils.Builder builder) {
                    String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(PxqMediaBrowserFragment.this.n().h).h(bm.f23522a).j(com.pushsdk.a.d);
                    String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(PxqMediaBrowserFragment.this.n().h).h(bn.f23523a).j(com.pushsdk.a.d);
                    String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(PxqMediaBrowserFragment.this.n().f).h(bo.f23524a).h(bp.f23525a).j(com.pushsdk.a.d);
                    Map<String, String> track = builder.pageElSn(1090159).append("tl_type", PxqMediaBrowserFragment.this.aA).appendSafely("goods_id", str).click().track();
                    if (TextUtils.isEmpty(str2)) {
                        str2 = PageUrlJoint.goodsDetail("pdd_goods_detail", str);
                    }
                    RouterService.getInstance().go(PxqMediaBrowserFragment.this.getContext(), str2, track);
                    com.xunmeng.pinduoduo.social.common.util.z.b(PxqMediaBrowserFragment.this.getContext(), "click", String.valueOf(29561), String.valueOf(1090159), str3, str, PxqMediaBrowserFragment.this.aB, PxqMediaBrowserFragment.this.az);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void G(Map map) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(bq.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void N(Map map) {
                    PxqMediaBrowserFragment.this.aM(true, map);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void O(Map map) {
                    PxqMediaBrowserFragment.this.aM(false, map);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void P(Map map) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(bw.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void R(Map map) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(bx.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void T(Map map) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(by.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void V(Map map) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(bz.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void X(Map map) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(ca.b);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c a() {
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.av
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.X(map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c b() {
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.aw
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.V(map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c d() {
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.bh
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.T(map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c e() {
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.bs
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.R(map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c f() {
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.cb
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.P(map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c g() {
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.cc
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.O(map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c h() {
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.cd
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.N(map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c i() {
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.ce
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.I(map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c j() {
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.cf
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.G(map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c l() {
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.cg
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.E(map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c m(boolean z) {
                    boolean z2;
                    final Moment.Goods goods;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075g4", "0");
                    final long j = PxqMediaBrowserFragment.this.n().e;
                    List<Moment.Goods> list = PxqMediaBrowserFragment.this.n().i;
                    if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        goods = (Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
                    } else {
                        goods = null;
                    }
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this, goods, j) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.ax
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;
                        private final Moment.Goods c;
                        private final long d;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.C(this.c, this.d, map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = goods;
                            this.d = j;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c n() {
                    boolean z;
                    Moment.Goods goods;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075g5", "0");
                    final long j = PxqMediaBrowserFragment.this.n().e;
                    List<Moment.Goods> list = PxqMediaBrowserFragment.this.n().i;
                    if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        goods = (Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
                    } else {
                        goods = null;
                    }
                    final String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(goods).h(ay.f23518a).j(com.pushsdk.a.d);
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this, j, str) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.az
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;
                        private final long c;
                        private final String d;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.A(this.c, this.d, map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = j;
                            this.d = str;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c o() {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075gh", "0");
                    final long j = PxqMediaBrowserFragment.this.n().e;
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this, j) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.ba
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;
                        private final long c;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.y(this.c, map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = j;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c p() {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075gB", "0");
                    final long j = PxqMediaBrowserFragment.this.n().e;
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this, j) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.bb
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;
                        private final long c;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.w(this.c, map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = j;
                        }
                    };
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void u(final long j, final String str, Map map) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(j, str) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.bd
                        private final long b;
                        private final String c;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            ((EventTrackSafetyUtils.Builder) obj).pageElSn(8211434).append("video_play_duration", (Object) Long.valueOf(this.b)).op(IEventTrack.Op.EVENT).subOp("video_pause").appendSafely("goods_id", this.c).track();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = j;
                            this.c = str;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void w(final long j, Map map) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, j) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.be
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;
                        private final long c;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            this.b.x(this.c, (EventTrackSafetyUtils.Builder) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = j;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void y(final long j, Map map) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, j) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.bf
                        private final PxqMediaBrowserFragment.AnonymousClass2.AnonymousClass1 b;
                        private final long c;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            this.b.z(this.c, (EventTrackSafetyUtils.Builder) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = j;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void B(long j, String str, EventTrackSafetyUtils.Builder builder) {
                    builder.pageElSn(8183241).append("tl_type", PxqMediaBrowserFragment.this.aA).append("mall_id", (Object) Long.valueOf(j)).appendSafely("goods_id", str).impr().track();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void D(Moment.Goods goods, long j, EventTrackSafetyUtils.Builder builder) {
                    String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(goods).h(bj.f23520a).j(com.pushsdk.a.d);
                    String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(goods).h(bk.f23521a).j(com.pushsdk.a.d);
                    Map<String, String> track = builder.pageElSn(8183241).append("tl_type", PxqMediaBrowserFragment.this.aA).append("mall_id", (Object) Long.valueOf(j)).appendSafely("goods_id", str).click().track();
                    if (TextUtils.isEmpty(str2)) {
                        str2 = PageUrlJoint.goodsDetail("pdd_goods_detail", str);
                    }
                    RouterService.getInstance().go(PxqMediaBrowserFragment.this.getContext(), str2, track);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void I(Map map) {
                    final int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(map).h(br.f23526a).g(bt.f23527a).h(bu.f23528a).j(-1));
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(PxqMediaBrowserFragment.this.getContext(), PxqMediaBrowserFragment.this.aO())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(b) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.bv
                        private final int b;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            ((EventTrackSafetyUtils.Builder) obj).pageElSn(3461800).append("type", this.b).click().track();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = b;
                        }
                    });
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c c() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.c(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c k() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.k(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c r() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.r(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c s() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.s(this);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void x(long j, EventTrackSafetyUtils.Builder builder) {
                    builder.pageElSn(8183242).append("tl_type", PxqMediaBrowserFragment.this.aA).append("mall_id", (Object) Long.valueOf(j)).impr().track();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void z(long j, EventTrackSafetyUtils.Builder builder) {
                    builder.pageElSn(8183242).append("tl_type", PxqMediaBrowserFragment.this.aA).append("mall_id", (Object) Long.valueOf(j)).click().track();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public static final /* synthetic */ Integer K(Object obj) {
                    return (Integer) obj;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public static final /* synthetic */ boolean L(Object obj) {
                    return obj instanceof Integer;
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> b() {
                return new PxqUserInfoComponent();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> c() {
                if (PxqMediaBrowserFragment.this.s()) {
                    return null;
                }
                return new DanMuComponent();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> d() {
                if (PxqMediaBrowserFragment.this.s()) {
                    return null;
                }
                return new EntranceComponent();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> e() {
                if (PxqMediaBrowserFragment.this.s()) {
                    return new PxqGoodsCardComponent();
                }
                return null;
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> f() {
                PxqMediaBrowserFragment.this.K = new PxqBottomInputComponent();
                return PxqMediaBrowserFragment.this.K;
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> g() {
                if (PxqMediaBrowserFragment.this.s()) {
                    return new PxqMallThumbUpComponent();
                }
                return new PxqThumbUpComponent();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> h() {
                if (PxqMediaBrowserFragment.this.s()) {
                    return null;
                }
                PxqMediaBrowserFragment.this.aF = new PxqShareComponent();
                return PxqMediaBrowserFragment.this.aF;
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> i() {
                return new ShareProgressComponent();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public com.xunmeng.pinduoduo.social.common.media_browser.a.d j() {
                return new AnonymousClass1();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent a() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.a(this);
            }
        };
    }

    private void aK() {
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aD).h(w.f23626a).j(null);
        if (TextUtils.isEmpty(this.az)) {
            return;
        }
        BigPageExtraReq bigPageExtraReq = new BigPageExtraReq();
        bigPageExtraReq.setBroadcastSn(this.az);
        bigPageExtraReq.setBroadcastScid(str);
        final ArrayList arrayList = new ArrayList(1);
        arrayList.add(bigPageExtraReq);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aE).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(arrayList) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.x
            private final List b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((PxqMediaBrowserViewModel) obj).b(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = arrayList;
            }
        });
    }

    private void aL() {
        if (TextUtils.equals(this.l, "pxq_album_video")) {
            this.trackFromBusiness = "app_timeline_album_video";
        } else if (TextUtils.equals(this.l, "pxq_magic_video")) {
            this.trackFromBusiness = "app_timeline_magic_video";
        } else if (TextUtils.equals(this.l, "pxq_comment_video")) {
            this.trackFromBusiness = "app_timeline_evaluate_video";
        } else if (TextUtils.equals(this.l, "pxq_magic_photo")) {
            this.trackFromBusiness = "app_timeline_magic_photo";
        } else if (TextUtils.equals(this.l, "pxq_mood")) {
            this.trackFromBusiness = "app_timeline_mood";
        } else if (TextUtils.equals(this.l, "pxq_mall_update")) {
            this.trackFromBusiness = "app_timeline_mall_update";
        } else {
            this.trackFromBusiness = com.pushsdk.a.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Y(boolean z, long j, String str, long j2, EventTrackSafetyUtils.Builder builder) {
        int i;
        if (z) {
            i = 8211391;
        } else {
            i = 8074942;
        }
        builder.pageElSn(i).append("tl_type", this.aA).append("mall_id", (Object) Long.valueOf(j)).appendSafely("goods_id", str).append("exposure_duration", (Object) Long.valueOf(j2)).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void af(Bundle bundle) {
        this.g.f21888a = this.k;
        this.g.b = this.l;
        this.g.c = this.az;
        this.g.d = this.aC;
        this.g.k = this;
        this.g.j = getPhotoBrowserConfig();
        this.g.e = bundle.getLong("mall_id", 0L);
        this.g.g = (Review) JSONFormatUtils.fromJson(bundle.getString("review_info"), Review.class);
        this.g.h = (Moment.Goods) JSONFormatUtils.fromJson(bundle.getString("goods_info", com.pushsdk.a.d), Moment.Goods.class);
        this.g.i = JSONFormatUtils.fromJson2List(bundle.getString("mall_goods_list_info", com.pushsdk.a.d), Moment.Goods.class);
        this.g.o = bundle.getBoolean("quoted");
        this.g.n = bundle.getBoolean("browser_loop");
        this.g.l = getPagerAdapter();
        this.g.m = aJ();
        this.g.f = com.xunmeng.pinduoduo.social.common.media_browser.b.b.c().d(this.aD).e(bundle.getString("media_hint", com.pushsdk.a.d));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ah(com.xunmeng.pinduoduo.social.common.vo.b bVar) {
        this.f.broadcastEvent(Event.obtain("event_big_page_extra", (BigPageExtraResp) bVar.c));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ai(JSONObject jSONObject) {
        if (jSONObject != null) {
            M(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ak(Bundle bundle) {
        this.az = bundle.getString("unique_sn", com.pushsdk.a.d);
        this.aA = bundle.getInt("feed_type");
        this.aB = bundle.getLong("moment_timestamp");
        this.aC = bundle.getInt("moment_storage_type");
        this.aD = (User) JSONFormatUtils.fromJson(bundle.getString("from_user", com.pushsdk.a.d), User.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ ReviewPicInfo al(boolean z, List list) {
        int i;
        if (z) {
            i = this.h - 1;
        } else {
            i = this.h;
        }
        return (ReviewPicInfo) com.xunmeng.pinduoduo.social.common.util.a.h(list, i);
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.social.common.media_browser.fq.a
    public boolean e() {
        if (TextUtils.equals(this.l, "pxq_comment_video") || TextUtils.equals(this.l, "pxq_comment_buy_food")) {
            final boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(n().g).h(p.f23620a).h(q.f23621a).j(false));
            ReviewPicInfo reviewPicInfo = (ReviewPicInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(n().g).h(ab.f23504a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this, g) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.al

                /* renamed from: a  reason: collision with root package name */
                private final PxqMediaBrowserFragment f23511a;
                private final boolean b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f23511a.al(this.b, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23511a = this;
                    this.b = g;
                }
            }).j(null);
            if (reviewPicInfo != null) {
                com.xunmeng.pinduoduo.timeline.view.b.f.g(getActivity(), new PhotoSearchInfo(reviewPicInfo.getUrl(), reviewPicInfo.getWidth(), reviewPicInfo.getHeight(), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(n().h).h(am.f23512a).j(com.pushsdk.a.d)), true, new AnonymousClass1());
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment
    public com.xunmeng.pinduoduo.social.common.media_browser.b.a n() {
        if (this.g != null) {
            return this.g;
        }
        this.g = new com.xunmeng.pinduoduo.social.common.media_browser.b.a();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).h(t.f23624a).h(u.f23625a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.v
            private final PxqMediaBrowserFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.af((Bundle) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        return this.g;
    }

    private void aI() {
        aK();
        this.aE.a().observe(getViewLifecycleOwner(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.s

            /* renamed from: a  reason: collision with root package name */
            private final PxqMediaBrowserFragment f23623a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f23623a.ag((com.xunmeng.pinduoduo.social.common.vo.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23623a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aM(boolean z, Map<String, Object> map) {
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(map).h(y.f23627a).g(z.f23628a).h(aa.f23503a).j(null);
        EventTrackSafetyUtils.Builder appendSafely = EventTrackSafetyUtils.with(getContext()).pageElSn(3004606).append("type", 0).appendSafely("jump_to", str);
        if (z) {
            appendSafely.click().track();
        } else {
            appendSafely.impr().track();
        }
        if (TextUtils.equals(this.l, "pxq_magic_photo")) {
            EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(getContext()).pageElSn(5125655).append("type", 0).append("jump_to", str);
            if (z) {
                append.click().track();
            } else {
                append.impr().track();
            }
        } else if (TextUtils.equals(this.l, "pxq_mood")) {
            EventTrackSafetyUtils.Builder append2 = EventTrackSafetyUtils.with(getContext()).pageElSn(5125654).append("type", 0).append("jump_to", str);
            if (z) {
                append2.click().track();
            } else {
                append2.impr().track();
            }
        }
    }

    private void aN() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(getContext(), aO())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.ac
            private final PxqMediaBrowserFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.aa((EventTrackSafetyUtils.Builder) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.xunmeng.pinduoduo.social.common.media_browser.c.a aO() {
        return com.xunmeng.pinduoduo.social.common.media_browser.c.a.e().g((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aD).h(ad.f23505a).j(null)).f(this.az).i(this.aC).h(this.aB).j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ PxqMediaBrowserViewModel aj(FragmentActivity fragmentActivity) {
        return (PxqMediaBrowserViewModel) ViewModelProviders.of(fragmentActivity).get(PxqMediaBrowserViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aa(EventTrackSafetyUtils.Builder builder) {
        builder.pageElSn(97522).appendSafely("goods_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(n().h).h(ai.f23509a).j(null)).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ag(com.xunmeng.pinduoduo.social.common.vo.a aVar) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(aj.f23510a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.ak
            private final PxqMediaBrowserFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.ah((com.xunmeng.pinduoduo.social.common.vo.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    public void initViews(View view) {
        super.initViews(view);
        aI();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        L();
        this.aE.c(getTag(), n().c, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aD).h(r.f23622a).j(com.pushsdk.a.d), this.aB);
        aN();
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).h(an.f23513a).h(ao.f23514a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.ap
            private final PxqMediaBrowserFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.ak((Bundle) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        aL();
        this.aE = (PxqMediaBrowserViewModel) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).h(aq.f23515a).j(null);
        registerEvent(BotMessageConstants.MOMENTS_ADD_LIKE, BotMessageConstants.MOMENTS_DELETE_LIKE, BotMessageConstants.MOMENTS_ADD_COMMENT, BotMessageConstants.MOMENTS_DELETE_COMMENT, "moments_add_local_comment", "moments_update_work_spec_and_timeline");
        if (com.xunmeng.pinduoduo.social.common.util.ci.ar() && getActivity() != null) {
            com.xunmeng.pinduoduo.social.common.l.b.a().c("moments_add_local_comment", getActivity(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.ar

                /* renamed from: a  reason: collision with root package name */
                private final PxqMediaBrowserFragment f23516a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f23516a.ai((JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23516a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        boolean z;
        Moment.Goods goods;
        super.onPause();
        if (s()) {
            final long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) - this.aG;
            if (c > 0) {
                final boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(n().g).h(ae.f23506a).h(af.f23507a).j(false));
                final long j = n().e;
                List<Moment.Goods> list = n().i;
                if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    goods = (Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
                } else {
                    goods = null;
                }
                final String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(goods).h(ag.f23508a).j(com.pushsdk.a.d);
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(gq.i(getContext(), aO())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, g, j, str, c) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.ah
                    private final PxqMediaBrowserFragment b;
                    private final boolean c;
                    private final long d;
                    private final String e;
                    private final long f;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.Y(this.c, this.d, this.e, this.f, (EventTrackSafetyUtils.Builder) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = g;
                        this.d = j;
                        this.e = str;
                        this.f = c;
                    }
                });
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (r() && message0 != null && !TextUtils.isEmpty(message0.name)) {
            String str = message0.name;
            char c = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
                case -2132148801:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.MOMENTS_DELETE_LIKE)) {
                        c = 1;
                        break;
                    }
                    break;
                case -270792799:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_add_local_comment")) {
                        c = 2;
                        break;
                    }
                    break;
                case 202740503:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.MOMENTS_DELETE_COMMENT)) {
                        c = 4;
                        break;
                    }
                    break;
                case 532144385:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.MOMENTS_ADD_LIKE)) {
                        c = 0;
                        break;
                    }
                    break;
                case 1165414549:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.MOMENTS_ADD_COMMENT)) {
                        c = 3;
                        break;
                    }
                    break;
                case 1822879081:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_update_work_spec_and_timeline")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            if (c != 0 && c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c != 4) {
                            if (c == 5) {
                                P(message0.payload);
                                return;
                            }
                            return;
                        }
                        O(message0.payload);
                        return;
                    }
                    N(message0.payload);
                    return;
                }
                M(message0.payload);
            } else if (TextUtils.equals(message0.payload.optString("broadcast_sn"), n().c)) {
                this.f.broadcastEvent(Event.obtain("event_sync_quote", Boolean.valueOf(TextUtils.equals(message0.name, BotMessageConstants.MOMENTS_ADD_LIKE))));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.aG = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String ab(Object obj) {
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean ac(Object obj) {
        return obj instanceof String;
    }
}
