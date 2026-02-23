package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendSelectAtFriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bj extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.bf> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23919a;
    private final TextWrapperView l;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(final com.xunmeng.pinduoduo.social.new_moments.a.bf bfVar) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{bfVar}, this, f23919a, false, 23591).f1422a) {
            return;
        }
        if (bfVar.f22316a != null && bfVar.b != null) {
            this.l.d(bfVar.b, com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), bfVar.f22316a), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bfVar.f22316a).h(bk.f23920a).j(null));
            this.l.setTextWrapperCallback(new TextWrapperView.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.bj.1
                public static com.android.efix.a f;

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                public void a(int i2) {
                    JsonElement jsonElement;
                    FriendSelectAtFriendInfo friendSelectAtFriendInfo;
                    if (com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f, false, 23594).f1422a) {
                        return;
                    }
                    if (9 == i2) {
                        Moment moment = (Moment) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bfVar).h(bl.f23921a).j(null);
                        if (bj.this.x != null) {
                            bj.this.x.l(moment, 2);
                        }
                    } else if (11 == i2 && (jsonElement = (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bfVar).h(bm.f23922a).h(bn.f23923a).j(null)) != null && (friendSelectAtFriendInfo = (FriendSelectAtFriendInfo) JSONFormatUtils.fromJson(jsonElement, FriendSelectAtFriendInfo.class)) != null) {
                        com.xunmeng.pinduoduo.timeline.b.k.d(bj.this.itemView.getContext(), friendSelectAtFriendInfo);
                    }
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                public void b(Object obj, boolean z) {
                    if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23595).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.social.common.view.template.w.b(this, obj, z);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                public void c(Object obj, boolean z) {
                    if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23596).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.social.common.view.template.w.c(this, obj, z);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                public void d(TextView textView, String str) {
                    if (com.android.efix.d.c(new Object[]{textView, str}, this, f, false, 23605).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.social.common.view.template.w.d(this, textView, str);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                public boolean e(String str, int i2, Map map) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i2), map}, this, f, false, 23607);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    return com.xunmeng.pinduoduo.social.common.view.template.w.e(this, str, i2, map);
                }
            });
            TextWrapperView textWrapperView = this.l;
            if (!textWrapperView.f()) {
                i = 8;
            }
            textWrapperView.setVisibility(i);
            return;
        }
        this.l.setVisibility(8);
    }

    public bj(View view) {
        super(view);
        this.l = (TextWrapperView) view.findViewById(R.id.pdd_res_0x7f090dcd);
    }
}
