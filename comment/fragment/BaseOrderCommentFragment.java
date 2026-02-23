package com.xunmeng.pinduoduo.comment.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleImageView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_album_resource.IScreenShotService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.business_ui.components.btn.PddButtonDesign;
import com.xunmeng.pinduoduo.comment.b.n;
import com.xunmeng.pinduoduo.comment.b.s;
import com.xunmeng.pinduoduo.comment.b.t;
import com.xunmeng.pinduoduo.comment.b.u;
import com.xunmeng.pinduoduo.comment.b.x;
import com.xunmeng.pinduoduo.comment.e.c;
import com.xunmeng.pinduoduo.comment.ui.widget.RatingStarBar;
import com.xunmeng.pinduoduo.comment.widget.LockableNestedScrollView;
import com.xunmeng.pinduoduo.comment.widget.PasteObserverEditText;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.local.HighLayerData;
import com.xunmeng.pinduoduo.rich.emoji.EmojiEntity;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BaseOrderCommentFragment extends BaseCommentFragment {
    private static final int ba = ScreenUtil.dip2px(2.0f);
    protected View aM;
    protected TextView aN;
    protected u aO;
    protected com.xunmeng.pinduoduo.comment.b.a aP;
    protected x aQ;
    protected boolean aR;
    private LinearLayout bb;
    private LinearLayout bc;
    private FrameLayout bd;
    private TextView be;
    private TextView bf;
    private FlexibleImageView bg;
    private TextView bh;
    private t bi;
    private com.xunmeng.pinduoduo.comment.b.h bj;
    private com.xunmeng.pinduoduo.comment.b.f bk;
    private IScreenShotService bl;
    private final IScreenShotService.b bm = new IScreenShotService.b() { // from class: com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment.1
        @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService.b
        public void onShot(String str) {
            com.xunmeng.pinduoduo.comment.c.a.c().pddId().append("goods_id", BaseOrderCommentFragment.this.c.k().getGoodsId()).append("comments", BaseOrderCommentFragment.this.c.w()).op(EventStat.Op.EVENT).subOp("screenshot").track();
        }
    };
    private int bn;
    private int bo;

    /* JADX INFO: Access modifiers changed from: private */
    public void bp(String str) {
        int bq;
        if (this.bh != null && this.g != null) {
            if (aW()) {
                Editable editableText = this.g.getEditableText();
                this.bh.setVisibility(0);
                int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
                if (com.xunmeng.pinduoduo.comment.f.a.N()) {
                    m = com.xunmeng.pinduoduo.aop_defensor.l.m(StringUtil.removeBlanks(str));
                }
                if (m > 0 && m < b) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.bh, ImString.getString(R.string.app_comment_pgc_count_text, Integer.valueOf(m)));
                    return;
                } else if (m >= b) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.bh, bs(this.u, m));
                    ActivityToastUtil.showActivityToast(getActivity(), ImString.getString(R.string.app_comment_pgc_count_text_constant_toast, Integer.valueOf(b)));
                    if (!this.u && m > b && br() > (bq = bq(editableText, b)) && br() <= m) {
                        editableText.delete(bq, br());
                        return;
                    }
                    return;
                } else if (editableText.length() == 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.bh, com.pushsdk.a.d);
                    return;
                } else {
                    return;
                }
            }
            this.bh.setVisibility(8);
        }
    }

    private int br() {
        return this.bn + this.bo;
    }

    private SpannableString bs(boolean z, int i) {
        int i2;
        Object[] objArr = new Object[1];
        if (z) {
            i2 = i;
        } else {
            i2 = BaseCommentFragment.b;
        }
        objArr[0] = Integer.valueOf(i2);
        SpannableString spannableString = new SpannableString(ImString.getString(R.string.app_comment_pgc_count_text, objArr));
        int i3 = 5;
        if (com.xunmeng.pinduoduo.comment.f.a.R()) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.m(String.valueOf(i)) + 2;
        }
        spannableString.setSpan(new ForegroundColorSpan(-2085340), 2, i3, 33);
        return spannableString;
    }

    private void bt(int i, int i2) {
        this.bn = i;
        this.bo = i2;
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public void I() {
        if (!this.s) {
            ao();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.comment.interfaces.a
    public void N(List<JsonObject> list) {
        com.xunmeng.pinduoduo.comment.b.a aVar = this.aP;
        if (aVar != null) {
            aVar.j(list).build().a(this, 10000);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.comment.interfaces.a
    public void P(boolean z) {
        int i;
        if (this.aN != null && this.aM != null && this.c.k().getPxqInfo().e() && this.aQ != null) {
            String title = this.c.k().getTitle();
            boolean isEmpty = TextUtils.isEmpty(title);
            int i2 = R.string.app_comment_submit_comments_title;
            if (isEmpty) {
                title = ImString.getString((int) R.string.app_comment_submit_comments_title);
            }
            TextView textView = this.aN;
            if (!z) {
                if (this.c.j().c) {
                    i2 = R.string.app_comment_submit_additional_comments_title;
                }
                title = ImString.getString(i2);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, title);
            View view = this.aM;
            if (!z && !this.c.k().isExpertValid() && !this.c.k().getReward().isValid()) {
                i = 0;
            } else {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
            this.aQ.c(z);
            aV();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public void S() {
        com.xunmeng.pinduoduo.comment.b.f fVar = this.bk;
        if (fVar != null) {
            fVar.e();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public void T(int i) {
        int i2;
        com.xunmeng.pinduoduo.comment.b.f fVar = this.bk;
        if (fVar != null) {
            fVar.d(i);
        }
        if (this.h != null && this.j != null) {
            int ae = ae() + this.j.q();
            if (this.h.getVisibility() == 0) {
                i2 = this.h.getHeight();
            } else {
                i2 = 0;
            }
            int i3 = ae + i2;
            if (this.e != null) {
                this.e.fling(i3);
                this.e.smoothScrollTo(0, i3);
            }
        }
    }

    public void aS(CommentGoodsEntity commentGoodsEntity) {
        u uVar = this.aO;
        if (uVar != null) {
            uVar.f(commentGoodsEntity.getReward());
        }
        aa();
    }

    public void aT(CommentGoodsEntity commentGoodsEntity) {
        x xVar = this.aQ;
        if (xVar != null) {
            xVar.a(commentGoodsEntity.getPxqInfo(), getContext());
        }
    }

    public void aU(CommentGoodsEntity commentGoodsEntity) {
        if (this.aN != null && !TextUtils.isEmpty(commentGoodsEntity.getTitle())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.aN, commentGoodsEntity.getTitle());
        }
    }

    public void aV() {
        int i;
        if (this.aR && this.e != null && this.j != null && this.aQ != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.e.getLayoutParams();
            if (this.c.k().getPxqInfo().e() && this.aQ.e()) {
                i = ScreenUtil.dip2px(33.0f) + 0;
            } else {
                i = 0;
            }
            layoutParams.topMargin = i;
            this.e.setLayoutParams(layoutParams);
            this.j.e(0);
        }
    }

    public boolean aW() {
        return this.c.k().isExpertValid();
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public void aa() {
        CommentGoodsEntity.Reward reward = this.c.k().getReward();
        if (this.aO != null) {
            if (com.xunmeng.pinduoduo.comment.f.a.N()) {
                if (com.xunmeng.pinduoduo.comment.f.a.f() && reward.rewardPosition == 1) {
                    this.aO.h(reward, this.c.x(), com.xunmeng.pinduoduo.aop_defensor.l.u(this.c.o()), this.c.t());
                } else {
                    this.aO.g(reward, this.c.x(), com.xunmeng.pinduoduo.aop_defensor.l.u(this.c.o()), this.c.t());
                }
            } else if (com.xunmeng.pinduoduo.comment.f.a.f() && reward.rewardPosition == 1) {
                this.aO.h(reward, com.xunmeng.pinduoduo.aop_defensor.l.m(this.c.w()), com.xunmeng.pinduoduo.aop_defensor.l.u(this.c.o()), this.c.t());
            } else {
                this.aO.g(reward, com.xunmeng.pinduoduo.aop_defensor.l.m(this.c.w()), com.xunmeng.pinduoduo.aop_defensor.l.u(this.c.o()), this.c.t());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public void ab(com.xunmeng.pinduoduo.comment_base.extension.a aVar) {
        com.xunmeng.pinduoduo.comment.b.a aVar2 = this.aP;
        if (aVar2 != null) {
            aVar2.n(aVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public void ad(boolean z) {
        if (this.e != null) {
            this.e.setOnLayout(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public int ae() {
        t tVar = this.bi;
        if (tVar != null) {
            return tVar.b();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public void ao() {
        if (this.p != null && this.p.getPopupState() == PopupState.IMPRN) {
            return;
        }
        if (com.xunmeng.pinduoduo.comment.f.a.I() && this.u && this.l != null) {
            if (TextUtils.isEmpty(this.l.g())) {
                aq();
            }
        } else if (this.g != null && TextUtils.isEmpty(this.g.getText())) {
            this.g.setFocusable(true);
            this.g.requestFocus();
            aq();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public void ar() {
        if (this.s) {
            if (com.xunmeng.pinduoduo.comment.f.a.I() && this.u && this.l != null) {
                this.l.o();
            } else {
                v.a(getActivity(), this.g);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public int au() {
        com.xunmeng.pinduoduo.comment.b.a aVar = this.aP;
        if (aVar != null) {
            return aVar.l();
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Logger.logI("CommentFragment", "beforeTextChanged." + ((Object) charSequence) + ", start:" + i + ", count:" + i2 + ", after: " + i3, "0");
        bt(i, i3);
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.xunmeng.pinduoduo.comment.b.h hVar = this.bj;
        if (hVar != null && this.aO != null) {
            hVar.d();
            this.aO.i();
        }
        com.xunmeng.pinduoduo.comment.b.f fVar = this.bk;
        if (fVar != null && fVar.h()) {
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Logger.logI("CommentFragment", "onTextChanged.s" + ((Object) charSequence) + ", start:" + i + ", before:" + i2 + ", count:" + i3, "0");
        try {
            com.xunmeng.pinduoduo.rich.e.d(this.g, charSequence, i, i3 + i, com.xunmeng.pinduoduo.rich.d.l());
        } catch (Exception e) {
            Logger.e("CommentFragment", e);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public boolean y() {
        com.xunmeng.pinduoduo.comment.b.a aVar = this.aP;
        if (aVar != null && aVar.p()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public boolean z() {
        com.xunmeng.pinduoduo.comment.b.a aVar = this.aP;
        if (aVar != null && aVar.q()) {
            return true;
        }
        return false;
    }

    private int bq(Editable editable, int i) {
        int i2;
        int br = (br() - editable.length()) + i;
        List<EmojiEntity.Emoji> b = com.xunmeng.pinduoduo.rich.emoji.i.b();
        if (b == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000739C", "0");
            return br;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = br; i3 < editable.length() && i3 < br + 10; i3++) {
            char charAt = editable.charAt(i3);
            sb.append(charAt);
            if (charAt == ']' || charAt == '[') {
                break;
            }
        }
        int i4 = br - 1;
        while (true) {
            if (i4 < 0 || i4 < br - 10) {
                break;
            }
            char charAt2 = editable.charAt(i4);
            sb.insert(0, charAt2);
            if (charAt2 == '[' || charAt2 == ']') {
                break;
            }
            i4--;
        }
        String sb2 = sb.toString();
        Logger.logI("CommentFragment", "emo is %s", "0", sb2);
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(sb2) >= 2 && sb2.charAt(0) == '[' && sb2.charAt(com.xunmeng.pinduoduo.aop_defensor.l.m(sb2) - 1) == ']') {
            String b2 = com.xunmeng.pinduoduo.aop_defensor.i.b(sb2, 1, com.xunmeng.pinduoduo.aop_defensor.l.m(sb2) - 1);
            for (i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(b); i2++) {
                if (TextUtils.equals(b2, ((EmojiEntity.Emoji) com.xunmeng.pinduoduo.aop_defensor.l.y(b, i2)).desc)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073ax", "0");
                    return i4;
                }
            }
            return br;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073a9", "0");
        return br;
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.comment.interfaces.a
    public void E() {
        super.E();
        com.xunmeng.pinduoduo.comment.b.f fVar = this.bk;
        if (fVar != null) {
            fVar.g();
        }
        if (!this.s) {
            return;
        }
        ar();
        if (this.e != null) {
            this.e.fling(0);
            this.e.smoothScrollTo(0, 0);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.comment.interfaces.a
    public void F() {
        String str;
        FragmentActivity activity = getActivity();
        if (com.xunmeng.pinduoduo.util.x.a(activity) && this.c.k().isExpertValid()) {
            ar();
            String expectUrl = this.c.k().getExpectUrl();
            if (this.c.k().getExpertStatus() == 3) {
                com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(2357672).click().track();
                RouterService.getInstance().go(activity, expectUrl, null);
            } else {
                com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(2357671).click().track();
                HighLayerData highLayerData = new HighLayerData();
                highLayerData.setDisplayType(0);
                highLayerData.setUrl(expectUrl);
                highLayerData.setData("{}");
                StringBuilder sb = new StringBuilder();
                sb.append("{\"page_sn\":");
                if (this.c.j().c) {
                    str = "10022";
                } else {
                    str = "10042";
                }
                sb.append(str);
                sb.append("}");
                highLayerData.setStatData(sb.toString());
                highLayerData.setBlockLoading(1);
                highLayerData.setLoadingTimeout(5000);
                this.p = com.xunmeng.pinduoduo.popup.j.C(activity, highLayerData);
            }
        }
        E();
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public boolean Y(Editable editable, int i, final String str) {
        int length;
        if ((!com.xunmeng.pinduoduo.comment.f.a.S() || this.c.j().i > 3) && !DateUtil.isToday(com.xunmeng.pinduoduo.comment_base.c.a.a().p()) && this.c.l() && editable != null) {
            if (com.xunmeng.pinduoduo.comment.f.a.N()) {
                length = com.xunmeng.pinduoduo.aop_defensor.l.m(StringUtil.removeBlanks(String.valueOf(editable)));
            } else {
                length = editable.length();
            }
            if (this.c.k().isExpertPopWindowDataValid() && (length >= this.c.k().getExpertPopWindowTextNum() || i >= this.c.k().getExpertPopWindowPicVideoNum())) {
                int expertTextNum = this.c.k().getExpertTextNum() - length;
                int expertPicNum = this.c.k().getExpertPicNum() - i;
                Logger.logI(com.pushsdk.a.d, "\u0005\u000739w\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(length), Integer.valueOf(i));
                String str2 = null;
                if (this.c.k().lackWordsAndMedia(length, i)) {
                    str2 = ImString.getString(R.string.app_comment_expert_alert_lack_words_pic_video, Integer.valueOf(expertTextNum), Integer.valueOf(expertPicNum));
                } else if (this.c.k().lackWords(length, i)) {
                    str2 = ImString.getString(R.string.app_comment_expert_alert_lack_words, Integer.valueOf(expertTextNum));
                } else if (this.c.k().lackMedia(length, i)) {
                    str2 = ImString.getString(R.string.app_comment_expert_alert_lack_pic_video, Integer.valueOf(expertPicNum));
                }
                if (TextUtils.isEmpty(str2)) {
                    Z(str);
                    return true;
                }
                AlertDialogHelper.build(getContext()).title(Html.fromHtml(str2)).cancel(ImString.get(R.string.app_comment_expert_alert_submit)).onCancel(new View.OnClickListener(this, str) { // from class: com.xunmeng.pinduoduo.comment.fragment.l

                    /* renamed from: a  reason: collision with root package name */
                    private final BaseOrderCommentFragment f13575a;
                    private final String b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f13575a.aX(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f13575a = this;
                        this.b = str;
                    }
                }).showCloseBtn(true).confirm(ImString.get(R.string.app_comment_expert_alert_continue)).canceledOnTouchOutside(false).show();
                com.xunmeng.pinduoduo.comment_base.c.a.a().q(TimeStamp.getRealLocalTimeV2());
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean aY(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 && this.s) {
            ar();
            return false;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.comment.interfaces.c
    public void ac(CommentGoodsEntity commentGoodsEntity) {
        x xVar;
        super.ac(commentGoodsEntity);
        if (com.xunmeng.pinduoduo.util.x.a(getActivity()) && this.bi != null && this.bj != null && this.aP != null) {
            this.aR = true;
            String thumbUrl = this.c.k().getThumbUrl();
            if (!TextUtils.isEmpty(thumbUrl)) {
                GlideUtils.with(getContext()).load(thumbUrl).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).transform(new com.xunmeng.pinduoduo.glide.c(getContext(), ba)).build().into(this.bg);
            }
            aU(commentGoodsEntity);
            this.bi.a(this.c.k().getRequireReviewMsgInfo());
            aS(commentGoodsEntity);
            this.bj.c(this.c.k());
            this.aP.m(this.c.k(), this.c.j().c, false);
            if (this.aP.s()) {
                this.aP.r(true);
            }
            if (this.u && this.l != null) {
                this.l.m(this.c.k().getPhraseList(), this.c.k().phraseType);
            }
            aT(commentGoodsEntity);
            if (this.aM != null && (xVar = this.aQ) != null && xVar.f() != 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.aM, 0);
            }
            aV();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        super.afterTextChanged(editable);
        bp(editable.toString());
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.comment.interfaces.c
    public void ah(HttpError httpError) {
        if (!com.xunmeng.pinduoduo.util.x.a(getActivity())) {
            return;
        }
        if (httpError != null && httpError.getError_code() == 49001 && this.bb != null && this.bd != null) {
            this.m = false;
            this.bd.setVisibility(0);
            this.bb.setVisibility(8);
            return;
        }
        super.ah(httpError);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c01ae, viewGroup, false);
        this.aN = (TextView) this.rootView.findViewById(R.id.tv_title);
        this.bg = (FlexibleImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090aa5);
        this.bc = (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090e06);
        this.bd = (FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f0907c2);
        this.e = (LockableNestedScrollView) this.rootView.findViewById(R.id.pdd_res_0x7f0910ef);
        this.bb = (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090e0f);
        View findViewById = this.rootView.findViewById(R.id.pdd_res_0x7f0913c7);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        View findViewById2 = this.rootView.findViewById(R.id.pdd_res_0x7f0916da);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(this);
        }
        View findViewById3 = this.rootView.findViewById(R.id.pdd_res_0x7f0916d9);
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(this);
        }
        View findViewById4 = this.rootView.findViewById(R.id.pdd_res_0x7f0916d8);
        if (findViewById4 != null) {
            findViewById4.setOnClickListener(this);
        }
        this.f = (PddButtonDesign) this.rootView.findViewById(R.id.pdd_res_0x7f0917d1);
        this.i = (RatingStarBar) this.rootView.findViewById(R.id.pdd_res_0x7f0915ab);
        this.h = this.rootView.findViewById(R.id.pdd_res_0x7f090e0e);
        if (this.c.j().c) {
            View findViewById5 = this.rootView.findViewById(R.id.pdd_res_0x7f09020e);
            if (findViewById5 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById5, 8);
            }
            View findViewById6 = this.rootView.findViewById(R.id.pdd_res_0x7f091cfd);
            if (findViewById6 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById6, 0);
            }
        }
        TextView textView = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091aae);
        this.be = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        this.aM = this.rootView.findViewById(R.id.pdd_res_0x7f091951);
        TextView textView2 = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f0917cc);
        this.bf = textView2;
        if (textView2 != null) {
            if (this.c.j().c) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
        }
        this.bh = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f0917f7);
        this.g = (PasteObserverEditText) this.rootView.findViewById(R.id.pdd_res_0x7f09061e);
        this.bi = new t(this.rootView, !TextUtils.isEmpty(this.c.n().requireId));
        this.aO = new u(this.rootView, this);
        this.bj = new com.xunmeng.pinduoduo.comment.b.h(this.rootView, this);
        this.aQ = new x(this.rootView);
        this.bk = new com.xunmeng.pinduoduo.comment.b.f(this, this);
        com.xunmeng.pinduoduo.comment.b.a aVar = new com.xunmeng.pinduoduo.comment.b.a(this.rootView, this, this.c.n().orderSn);
        this.aP = aVar;
        aVar.r(false);
        this.k = new s(this.rootView, this);
        if (this.u && this.rootView != null) {
            this.l = new com.xunmeng.pinduoduo.comment.e.c(this.rootView, this, new c.a() { // from class: com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment.2
                @Override // com.xunmeng.pinduoduo.comment.e.c.a
                public void a(Editable editable) {
                    BaseOrderCommentFragment.this.c.y(editable.toString());
                    if (BaseOrderCommentFragment.this.l != null) {
                        String r = BaseOrderCommentFragment.this.l.r();
                        if (r != null) {
                            BaseOrderCommentFragment.this.bp(r);
                        }
                        BaseOrderCommentFragment.this.aa();
                    }
                }
            }, this);
            this.l.d();
            if (this.g != null) {
                this.g.setVisibility(8);
            }
        }
        this.j = new n(this.rootView, this, this.c);
        this.bk.f(this.rootView);
        LinearLayout linearLayout = this.bc;
        if (linearLayout != null && this.bh != null) {
            linearLayout.setOnClickListener(this);
            this.bh.setOnClickListener(this);
        }
        TextView textView3 = this.aN;
        if (textView3 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, ImString.getString(this.c.j().c ? R.string.app_comment_submit_additional_comments_title : R.string.app_comment_submit_comments_title));
        }
        String str = this.c.n().goodsPic;
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.with(getContext()).load(str).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).transform(new com.xunmeng.pinduoduo.glide.c(getContext(), ba)).build().into(this.bg);
        }
        if (this.e != null) {
            this.e.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.comment.fragment.k

                /* renamed from: a  reason: collision with root package name */
                private final BaseOrderCommentFragment f13574a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f13574a.aY(view, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13574a = this;
                }
            });
        }
        af();
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        com.xunmeng.pinduoduo.comment.b.a aVar = this.aP;
        if (aVar != null && i2 == -1 && intent != null) {
            aVar.k(i, intent);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        int id = view.getId();
        E();
        boolean z = this.c.j().c;
        if (id == R.id.pdd_res_0x7f090e06) {
            Logger.logI("CommentFragment", "onClick.comment back, isAdditional:" + z, "0");
            onBackPressed();
        } else if (id == R.id.pdd_res_0x7f0917d1) {
            Logger.logI("CommentFragment", "onClick.comment submit, isAdditional:" + z, "0");
            W();
        } else if (id == R.id.pdd_res_0x7f091aae || id == R.id.pdd_res_0x7f0913c7 || id == R.id.pdd_res_0x7f0916da || id == R.id.pdd_res_0x7f0916d9 || id == R.id.pdd_res_0x7f0916d8) {
            if (id == R.id.pdd_res_0x7f091aae) {
                str = "rating space";
            } else if (id == R.id.pdd_res_0x7f0913c7) {
                str = "title";
            } else if (id == R.id.pdd_res_0x7f0916da) {
                str = "anonymous space4";
            } else if (id == R.id.pdd_res_0x7f0916d9) {
                str = "anonymous space2";
            } else {
                str = "anonymous space";
            }
            Logger.logI("CommentFragment", "onClick.comment submit, isAdditional:" + z + ", type:" + str, "0");
            E();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IScreenShotService iScreenShotService = (IScreenShotService) Router.build("screen_service").getModuleService(IScreenShotService.class);
        this.bl = iScreenShotService;
        iScreenShotService.initService(getContext(), IScreenShotService.a.g().b(this.bm).a(false));
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.g != null) {
            this.g.removeOnEditTextContentChangeListener(this);
        }
        IScreenShotService iScreenShotService = this.bl;
        if (iScreenShotService != null) {
            iScreenShotService.destroy();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        IScreenShotService iScreenShotService = this.bl;
        if (iScreenShotService != null && iScreenShotService.isStarted()) {
            this.bl.stop();
            if (com.xunmeng.pinduoduo.comment.f.a.B()) {
                this.bl.setListener((IScreenShotService.b) null);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        IScreenShotService iScreenShotService = this.bl;
        if (iScreenShotService != null && !iScreenShotService.isStarted()) {
            this.bl.setListener(this.bm);
            this.bl.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aX(String str, View view) {
        Z(str);
    }
}
