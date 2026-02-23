package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.c;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ez extends BaseShareViewHolder {
    private TextView c;
    private View d;
    private TextView e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(View view) {
        if (this.e.getContext() instanceof Activity) {
            com.xunmeng.pinduoduo.volantis.a.g(this.e.getContext()).p((Activity) this.e.getContext());
        }
    }

    public void a(LstMessage lstMessage) {
        String placeHolder;
        int indexOf;
        String content = lstMessage.getContent();
        if (com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.c.a()) {
            if (!TextUtils.isEmpty(content) && !TextUtils.isEmpty(com.xunmeng.pinduoduo.aop_defensor.l.l(content)) && com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.c.a()) {
                this.c.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, content);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.d, 0);
                placeHolder = "当前版本无法查看完整消息，请点击升级拼多多App";
            } else {
                this.c.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.d, 8);
                placeHolder = ImString.getString((int) R.string.app_chat_type_not_support);
            }
        } else {
            this.c.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.d, 8);
            placeHolder = lstMessage.getPlaceHolder();
        }
        if (TextUtils.isEmpty(placeHolder)) {
            indexOf = -1;
        } else {
            indexOf = placeHolder.indexOf("请点击升级拼多多App");
        }
        if (indexOf != -1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(placeHolder);
            spannableStringBuilder.setSpan(new c.b(this.e.getContext().getResources().getColor(R.color.pdd_res_0x7f06029a), this.e.getContext().getResources().getColor(17170445), new c.a(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.fa

                /* renamed from: a  reason: collision with root package name */
                private final ez f14199a;

                @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.c.a
                public void onClick(View view) {
                    this.f14199a.b(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14199a = this;
                }
            }), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m("请点击升级拼多多App") + indexOf, 33);
            this.e.setMovementMethod(LinkMovementMethod.getInstance());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, spannableStringBuilder);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, placeHolder);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, int i) {
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091811);
        this.d = view.findViewById(R.id.pdd_res_0x7f091cd2);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091c34);
    }
}
