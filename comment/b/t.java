package com.xunmeng.pinduoduo.comment.b;

import android.content.res.Resources;
import android.support.constraint.ConstraintLayout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.RoundCornerImageView;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t {
    private final ConstraintLayout c;
    private final RoundCornerImageView d;
    private final TextView e;

    public int b() {
        ConstraintLayout constraintLayout = this.c;
        if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
            return this.c.getHeight();
        }
        return 0;
    }

    public t(View view, boolean z) {
        int i;
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0904be);
        this.c = constraintLayout;
        this.d = (RoundCornerImageView) view.findViewById(R.id.pdd_res_0x7f090bd1);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091ae8);
        if (constraintLayout != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            constraintLayout.setVisibility(i);
        }
    }

    public void a(CommentGoodsEntity.RequireReviewMsgInfo requireReviewMsgInfo) {
        if (requireReviewMsgInfo.isValid()) {
            String senderNickName = requireReviewMsgInfo.getSenderNickName();
            String msgText = requireReviewMsgInfo.getMsgText();
            GlideUtils.with(NewBaseApplication.c()).load(requireReviewMsgInfo.getSenderAvatar()).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).transform(new com.xunmeng.pinduoduo.glide.a(NewBaseApplication.c())).build().into(this.d);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String str = senderNickName + "：";
            SpannableString spannableString = new SpannableString(str);
            Resources resources = NewBaseApplication.c().getResources();
            spannableString.setSpan(new ForegroundColorSpan(resources.getColor(R.color.pdd_res_0x7f0600f3)), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 33);
            SpannableString spannableString2 = new SpannableString(msgText);
            spannableString2.setSpan(new ForegroundColorSpan(resources.getColor(R.color.pdd_res_0x7f0600f2)), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(msgText), 33);
            spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) spannableString2);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, spannableStringBuilder);
            com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(3299983).impr();
            return;
        }
        ConstraintLayout constraintLayout = this.c;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
    }
}
