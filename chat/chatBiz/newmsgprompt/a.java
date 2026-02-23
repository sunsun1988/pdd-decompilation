package com.xunmeng.pinduoduo.chat.chatBiz.newmsgprompt;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public int f10447a;
    public int b;
    private Boolean e;

    private boolean f() {
        if (this.e == null) {
            this.e = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s(ImString.getString((int) R.string.ab_chat_support_new_msg_prompt_4830), true));
        }
        return p.g(this.e);
    }

    public boolean c() {
        if (f() && this.b - this.f10447a >= 5) {
            return true;
        }
        return false;
    }

    public a(PDDFragment pDDFragment) {
    }

    public void d() {
    }
}
