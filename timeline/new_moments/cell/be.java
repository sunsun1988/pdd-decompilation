package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendSelectAtFriendInfo;
import com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class be extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.bd> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23915a;
    private final TextWrapperView g;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(final com.xunmeng.pinduoduo.social.new_moments.a.bd bdVar) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{bdVar}, this, f23915a, false, 23579).f1422a) {
            return;
        }
        if (bdVar.f22316a != null && bdVar.b != null) {
            this.g.d(bdVar.b, com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), bdVar.f22316a), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bdVar.f22316a).h(bf.f23916a).j(null));
            TextWrapperView textWrapperView = this.g;
            if (!textWrapperView.f()) {
                i = 8;
            }
            textWrapperView.setVisibility(i);
            this.g.setTextWrapperCallback(new TextWrapperView.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.be.1
                public static com.android.efix.a f;

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                public void a(int i2) {
                    FriendSelectAtFriendInfo friendSelectAtFriendInfo;
                    if (!com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f, false, 23584).f1422a && 11 == i2 && (friendSelectAtFriendInfo = (FriendSelectAtFriendInfo) JSONFormatUtils.fromJson(bdVar.b.getPageTransparentInfo(), FriendSelectAtFriendInfo.class)) != null) {
                        com.xunmeng.pinduoduo.timeline.b.k.d(be.this.itemView.getContext(), friendSelectAtFriendInfo);
                    }
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                public void b(Object obj, boolean z) {
                    if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23586).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.social.common.view.template.w.b(this, obj, z);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                public void c(Object obj, boolean z) {
                    if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23589).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.social.common.view.template.w.c(this, obj, z);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                public void d(TextView textView, String str) {
                    if (com.android.efix.d.c(new Object[]{textView, str}, this, f, false, 23598).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.social.common.view.template.w.d(this, textView, str);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                public boolean e(String str, int i2, Map map) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i2), map}, this, f, false, 23599);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    return com.xunmeng.pinduoduo.social.common.view.template.w.e(this, str, i2, map);
                }
            });
            return;
        }
        this.g.setVisibility(8);
    }

    public be(View view) {
        super(view);
        this.g = (TextWrapperView) view.findViewById(R.id.pdd_res_0x7f09068a);
    }
}
