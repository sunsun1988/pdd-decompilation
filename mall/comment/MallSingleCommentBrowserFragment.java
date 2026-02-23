package com.xunmeng.pinduoduo.mall.comment;

import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mall.c.ac;
import com.xunmeng.pinduoduo.mall.c.ad;
import com.xunmeng.pinduoduo.mall.entity.Comment;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.mall.entity.ao;
import com.xunmeng.pinduoduo.util.ab;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallSingleCommentBrowserFragment extends MallBaseCommentBrowserFragment {
    private static int T;
    private String Q;
    private String R;
    private int S = -1;
    @EventTrackInfo(key = "page_name", value = "mall_comment_view")
    private String r;
    @EventTrackInfo(key = "page_sn", value = "114550")
    private String s;
    @EventTrackInfo(key = "mall_id")
    private String t;

    private void U() {
        this.o.c(new ao.a().a(this.t).b(this.i).c(this.j).d());
    }

    private void V() {
        String extraParams;
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this).pageElSn(6712615);
        if (this.f17505a == null) {
            extraParams = com.pushsdk.a.d;
        } else {
            extraParams = this.f17505a.getExtraParams();
        }
        pageElSn.append("exps", extraParams).append("goods_id", this.j).click().track();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        String extraParams;
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this).pageElSn(6712617);
        if (this.f17505a == null) {
            extraParams = com.pushsdk.a.d;
        } else {
            extraParams = this.f17505a.getExtraParams();
        }
        pageElSn.append("exps", extraParams).op(IEventTrack.Op.UP_SLIDE).track();
    }

    private void X() {
        String extraParams;
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this).pageElSn(6712617);
        if (this.f17505a == null) {
            extraParams = com.pushsdk.a.d;
        } else {
            extraParams = this.f17505a.getExtraParams();
        }
        pageElSn.append("exps", extraParams).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment
    public void A() {
        String extraParams;
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this).pageElSn(6712618);
        if (this.f17505a == null) {
            extraParams = com.pushsdk.a.d;
        } else {
            extraParams = this.f17505a.getExtraParams();
        }
        pageElSn.append("exps", extraParams).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment, com.xunmeng.pinduoduo.mall.comment.r
    public void I(com.xunmeng.pinduoduo.mall.entity.l lVar) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int i;
        if (isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            if (lVar == null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
                return;
            }
            MallCommentInfoEntity.CommentEntity commentEntity = new MallCommentInfoEntity.CommentEntity();
            boolean z4 = true;
            if (lVar.b == null) {
                z = true;
            } else {
                z = false;
            }
            if (lVar.c == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (lVar.f17604a == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            String str9 = com.pushsdk.a.d;
            if (z) {
                str = com.pushsdk.a.d;
            } else {
                str = lVar.b.b;
            }
            commentEntity.setAvatar(str);
            if (z) {
                str2 = com.pushsdk.a.d;
            } else {
                str2 = lVar.b.f17605a;
            }
            commentEntity.setName(str2);
            if (z2) {
                str3 = com.pushsdk.a.d;
            } else {
                str3 = lVar.c.f17607a;
            }
            commentEntity.setReviewId(str3);
            if (z3) {
                str4 = com.pushsdk.a.d;
            } else {
                str4 = lVar.f17604a.g;
            }
            commentEntity.setSpecs(str4);
            MallCommentInfoEntity.GoodsEntity goodsEntity = new MallCommentInfoEntity.GoodsEntity();
            if (z3) {
                str5 = com.pushsdk.a.d;
            } else {
                str5 = lVar.f17604a.d;
            }
            goodsEntity.setPicUrl(str5);
            if (z3) {
                str6 = com.pushsdk.a.d;
            } else {
                str6 = lVar.f17604a.e;
            }
            goodsEntity.setGoodsUrl(str6);
            if (z3) {
                str7 = com.pushsdk.a.d;
            } else {
                str7 = lVar.f17604a.b;
            }
            goodsEntity.setPrice(str7);
            if (z3) {
                str8 = com.pushsdk.a.d;
            } else {
                str8 = lVar.f17604a.f17606a + com.pushsdk.a.d;
            }
            goodsEntity.setGoodsId(str8);
            if (z3) {
                i = 0;
            } else {
                i = lVar.f17604a.c;
            }
            goodsEntity.priceType = i;
            commentEntity.setGoodsInfo(goodsEntity);
            ArrayList arrayList = new ArrayList();
            if (!z2 && lVar.c.d != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(lVar.c.d);
                while (V.hasNext()) {
                    Comment.PicturesEntity picturesEntity = (Comment.PicturesEntity) V.next();
                    if (picturesEntity != null) {
                        Comment.PicturesEntity picturesEntity2 = new Comment.PicturesEntity();
                        picturesEntity2.url = picturesEntity.url;
                        arrayList.add(picturesEntity2);
                    }
                }
            }
            commentEntity.setCommentPictures(arrayList);
            if (lVar.c != null) {
                str9 = lVar.c.b;
            }
            y(commentEntity, str9);
            LinkedList linkedList = new LinkedList();
            ad.d(linkedList, commentEntity, arrayList, false);
            if ((z2 || lVar.c.e == null) ? false : false) {
                ad.c(linkedList, commentEntity, lVar.c.e, false);
            }
            ArrayList arrayList2 = new ArrayList(linkedList);
            getPhotoBrowserConfig().setDataList(arrayList2);
            getPhotoBrowserConfig().setEnableDrag(false);
            getPagerAdapter().p(com.xunmeng.pinduoduo.app_base_photo_browser.a.a(arrayList2));
            D(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment, com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    public void initViews(View view) {
        super.initViews(view);
        IconView iconView = (IconView) view.findViewById(R.id.pdd_res_0x7f090bd3);
        iconView.getClass();
        IconView iconView2 = iconView;
        iconView2.setTextColor(ab.b(ac.b("#ffffff"), ac.b("#4dffffff")));
        iconView.getClass();
        iconView2.setVisibility(0);
        iconView.getClass();
        iconView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.comment.o

            /* renamed from: a  reason: collision with root package name */
            private final MallSingleCommentBrowserFragment f17526a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f17526a.L(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17526a = this;
            }
        });
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090a6f);
        findViewById.getClass();
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.comment.p

            /* renamed from: a  reason: collision with root package name */
            private final MallSingleCommentBrowserFragment f17527a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f17527a.u(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17527a = this;
            }
        });
        this.d.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.mall.comment.MallSingleCommentBrowserFragment.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1 || action == 3) {
                        if (MallSingleCommentBrowserFragment.this.S != -1 && ((int) (MallSingleCommentBrowserFragment.this.S - motionEvent.getRawY())) > MallSingleCommentBrowserFragment.T) {
                            MallSingleCommentBrowserFragment.this.W();
                        }
                        MallSingleCommentBrowserFragment.this.S = -1;
                        return false;
                    }
                    return false;
                }
                MallSingleCommentBrowserFragment.this.S = (int) motionEvent.getRawY();
                return false;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment, com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        T = ViewConfiguration.get(this.n).getScaledTouchSlop();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        B(i);
        D(i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_id", this.t);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", this.j);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "review_id", this.Q);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "review_img_url", this.R);
        this.o.f(this, hashMap);
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment
    public void v() {
        String props;
        ForwardProps forwardProps = getForwardProps();
        if (forwardProps != null && (props = forwardProps.getProps()) != null) {
            try {
                JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(props);
                this.t = a2.optString("mall_id");
                this.i = a2.optString("msn");
                this.j = a2.optString("goods_id");
                this.Q = a2.optString("review_id");
                this.R = a2.optString("review_img_url");
                this.l = a2.optInt("mall_comment_type");
            } catch (JSONException e) {
                PLog.logE("MallSingleCommentBrowserFragment", Log.getStackTraceString(e), "0");
            }
        }
        U();
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment
    public void x(String str) {
        String extraParams;
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this).pageElSn(6712614);
        if (this.f17505a == null) {
            extraParams = com.pushsdk.a.d;
        } else {
            extraParams = this.f17505a.getExtraParams();
        }
        pageElSn.append("exps", extraParams).impr().track();
        X();
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment
    public void z() {
        String extraParams;
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this).pageElSn(6712615);
        if (this.f17505a == null) {
            extraParams = com.pushsdk.a.d;
        } else {
            extraParams = this.f17505a.getExtraParams();
        }
        pageElSn.append("exps", extraParams).append("goods_id", this.j).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void L(View view) {
        G();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(View view) {
        G();
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment
    public void q(MallCommentInfoEntity.CommentEntity commentEntity, MallCommentInfoEntity.GoodsEntity goodsEntity) {
        V();
    }
}
