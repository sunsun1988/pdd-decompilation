package com.xunmeng.pinduoduo.comment.fragment;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventTrackInfo;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.entity.CommentCacheData;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.comment_base.extension.e;
import com.xunmeng.pinduoduo.rich.span.j;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.util.x;
import java.util.Iterator;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class OrderCommentFragment extends BaseOrderCommentFragment implements com.xunmeng.pinduoduo.comment.interfaces.b {
    @EventTrackInfo(key = "page_name", value = "comments")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10022")
    private String pageSn;

    private void bb(com.xunmeng.pinduoduo.comment_base.extension.e eVar) {
        int i;
        float f;
        float f2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (eVar.f13779a != null && com.xunmeng.pinduoduo.aop_defensor.l.u(eVar.f13779a) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(eVar.f13779a);
            while (V.hasNext()) {
                e.a aVar = (e.a) V.next();
                if (aVar != null) {
                    if (aVar.f13780a == 0) {
                        if (aVar.c != null && aVar.c.f13782a != null) {
                            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(aVar.c.f13782a);
                            if (aVar.c.c == 0) {
                                i = 17;
                            } else {
                                i = aVar.c.c;
                            }
                            spannableStringBuilder.append((CharSequence) com.xunmeng.pinduoduo.rich.g.a(aVar.c.f13782a).h(0, m, i).f(0, m, r.b(aVar.c.b, -15395562)).r());
                        }
                    } else if (aVar.f13780a == 1 && aVar.b != null) {
                        if (aVar.b.c == 0) {
                            f = 21.0f;
                        } else {
                            f = aVar.b.c;
                        }
                        int dip2px = ScreenUtil.dip2px(f);
                        if (aVar.b.b == 0) {
                            f2 = 18.0f;
                        } else {
                            f2 = aVar.b.b;
                        }
                        spannableStringBuilder.append((CharSequence) com.xunmeng.pinduoduo.rich.g.a(" ").k(0, 1, this.aN, new j.a().c(aVar.b.f13781a).e(dip2px).d(ScreenUtil.dip2px(f2)).f(ScreenUtil.dip2px(4.0f)).o()).r());
                    }
                }
            }
        }
        View findViewById = this.rootView.findViewById(R.id.pdd_res_0x7f091da2);
        if (findViewById != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) findViewById.getLayoutParams();
            int dip2px2 = ScreenUtil.dip2px(40.0f);
            marginLayoutParams.rightMargin = dip2px2;
            marginLayoutParams.leftMargin = dip2px2;
            findViewById.setLayoutParams(marginLayoutParams);
        }
        if (this.aN != null) {
            this.aN.getPaint().setFakeBoldText(true);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.aN, spannableStringBuilder);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment, com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.comment.interfaces.a
    public void P(boolean z) {
        int i;
        int i2;
        int i3;
        CommentGoodsEntity k = this.c.k();
        if (k.mainTitle != null && k.subTitle != null) {
            if (k.mainTitle.b == 2) {
                if (z) {
                    bb(k.mainTitle);
                } else if (this.aN != null) {
                    TextView textView = this.aN;
                    if (this.c.j().c) {
                        i3 = R.string.app_comment_submit_additional_comments_title;
                    } else {
                        i3 = R.string.app_comment_submit_comments_title;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString(i3));
                }
            }
            if (k.subTitle.b == 2 && this.aM != null && this.aQ != null && this.j != null) {
                View view = this.aM;
                if (!z && !k.isExpertValid() && !k.getReward().isValid()) {
                    i = 0;
                } else {
                    i = 8;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
                this.aQ.c(z);
                if (this.aR && this.e != null) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.e.getLayoutParams();
                    if (this.aQ.d(z)) {
                        i2 = ScreenUtil.dip2px(33.0f) + 0;
                    } else {
                        i2 = 0;
                    }
                    layoutParams.topMargin = i2;
                    this.e.setLayoutParams(layoutParams);
                    this.j.e(0);
                    return;
                }
                return;
            }
            return;
        }
        super.P(z);
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment
    public void aT(CommentGoodsEntity commentGoodsEntity) {
        if (commentGoodsEntity.subTitle != null && this.aP != null && this.aQ != null) {
            this.aQ.b(commentGoodsEntity.subTitle, this.aP.q(), this.c.S());
        } else {
            super.aT(commentGoodsEntity);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment
    public void aU(CommentGoodsEntity commentGoodsEntity) {
        if (commentGoodsEntity.mainTitle != null) {
            bb(commentGoodsEntity.mainTitle);
        } else {
            super.aU(commentGoodsEntity);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment
    public void aV() {
        int i;
        if (this.c.k().subTitle != null && this.j != null && this.aP != null) {
            if (this.aR && this.e != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.e.getLayoutParams();
                if (this.aQ != null && this.aQ.d(this.aP.q())) {
                    i = ScreenUtil.dip2px(33.0f) + 0;
                } else {
                    i = 0;
                }
                layoutParams.topMargin = i;
                this.e.setLayoutParams(layoutParams);
                this.j.e(0);
                return;
            }
            return;
        }
        super.aV();
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment
    public void aS(CommentGoodsEntity commentGoodsEntity) {
        if (commentGoodsEntity.getReward().showTips) {
            super.aS(commentGoodsEntity);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public void ai(JSONObject jSONObject) {
        super.ai(jSONObject);
        if (!x.a(getActivity())) {
            return;
        }
        com.xunmeng.pinduoduo.comment.f.i.c(this.orderSn);
        aj();
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.b
    public void ba(CommentCacheData commentCacheData) {
        if (commentCacheData.getComprehensiveRating() > 0) {
            this.n = true;
        }
        if (this.i != null && this.j != null && this.aP != null) {
            this.c.d(commentCacheData);
            this.i.setRating(commentCacheData.getComprehensiveRating());
            this.i.b(commentCacheData.getComprehensiveRating());
            ag();
            CharSequence c = com.xunmeng.pinduoduo.rich.e.c(this.g, new SpannableString(commentCacheData.comment), com.xunmeng.pinduoduo.rich.d.l());
            if (this.u && this.l != null && this.k != null) {
                this.l.i(commentCacheData);
                if (!this.c.k().getPhraseList().isEmpty()) {
                    this.l.m(this.c.k().getPhraseList(), this.c.k().phraseType);
                }
                this.k.h(commentCacheData);
            } else if (this.g != null) {
                this.g.setText(c);
            }
            this.j.i(commentCacheData.getImageInfo(), commentCacheData.videoInfo);
            if (commentCacheData.videoInfo != null) {
                this.v = commentCacheData.videoInfo.songId;
            }
            this.aP.o(commentCacheData.anonymousChecked, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment, com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).g();
        View initView = super.initView(layoutInflater, viewGroup, bundle);
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).h();
        return initView;
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).d();
        super.onActivityCreated(bundle);
        com.xunmeng.pinduoduo.comment.f.i.d(this.orderSn, this);
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).o();
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment, com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f0917f7) {
            if (!this.s) {
                aq();
                return;
            }
            return;
        }
        super.onClick(view);
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment, com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).e();
        this.c.j().c = false;
        com.xunmeng.pinduoduo.comment.c.a.a("comments", "10022");
        super.onCreate(bundle);
        this.c.n().pageSn = "10022";
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).f();
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).l();
        super.onResume();
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).m().C();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).j();
        super.onStart();
        com.xunmeng.pinduoduo.util.page_time.g.d(getActivity()).k();
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment
    public boolean aW() {
        return true;
    }
}
