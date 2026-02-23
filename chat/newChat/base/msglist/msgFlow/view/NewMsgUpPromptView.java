package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NewMsgUpPromptView extends ConstraintLayout {
    private TextView q;
    private int r;
    private boolean s;
    private long t;

    public NewMsgUpPromptView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void n(int i) {
        String num;
        if (i <= 0) {
            return;
        }
        if (i > 99) {
            num = "99+";
        } else {
            num = Integer.toString(i);
        }
        l.O(this.q, ImString.format(R.string.app_chat_new_msg_prompt, num));
        if (this.r == 0) {
            this.r = ScreenUtil.dip2px(103.0f);
        }
        this.s = true;
        if (getVisibility() != 0) {
            setVisibility(0);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "translationX", this.r, 0.0f);
            ofFloat.setDuration(200L);
            ofFloat.start();
        }
    }

    public void o() {
        if (!this.s) {
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "translationX", 0.0f, this.r);
        ofFloat.setDuration(200L);
        ofFloat.addListener(new ah() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.view.NewMsgUpPromptView.1
            @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                NewMsgUpPromptView.this.setVisibility(8);
                NewMsgUpPromptView.this.s = false;
            }
        });
        ofFloat.start();
    }

    public NewMsgUpPromptView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = 0;
        this.s = true;
        u(context);
    }

    private void u(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c00d6, (ViewGroup) this, true);
        l.T(inflate.findViewById(R.id.pdd_res_0x7f090ac8), 8);
        l.T(inflate.findViewById(R.id.pdd_res_0x7f090aca), 0);
        this.q = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0919c2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r = i;
    }

    public void setDismissTargetId(long j) {
        this.t = j;
    }

    public long getDismissTargetId() {
        return this.t;
    }
}
