package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.FriendSelectAtFriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class kj extends jx<com.xunmeng.pinduoduo.social.new_moments.a.ak> {
    public static com.android.efix.a o;
    private final TextWrapperView q;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.cell.jx, com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: p */
    public void e(final com.xunmeng.pinduoduo.social.new_moments.a.ak akVar) {
        int i;
        int i2;
        float f;
        if (com.android.efix.d.c(new Object[]{akVar}, this, o, false, 23782).f1422a) {
            return;
        }
        super.e(akVar);
        UniversalDetailConDef universalDetailConDef = akVar.b;
        if (universalDetailConDef == null) {
            return;
        }
        Integer marginTop = universalDetailConDef.getMarginTop();
        if (marginTop != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b(marginTop);
        } else {
            i = -1;
        }
        final Moment moment = akVar.f22316a;
        this.q.d(universalDetailConDef, com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), moment), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(kk.f24123a).j(null));
        this.q.setTextWrapperCallback(new TextWrapperView.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.kj.1
            public static com.android.efix.a f;

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void a(int i3) {
                JsonElement jsonElement;
                FriendSelectAtFriendInfo friendSelectAtFriendInfo;
                if (com.android.efix.d.c(new Object[]{new Integer(i3)}, this, f, false, 23784).f1422a) {
                    return;
                }
                if (9 == i3) {
                    kj.this.W(moment);
                } else if (11 == i3 && (jsonElement = (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(akVar).h(kl.f24124a).h(km.f24125a).j(null)) != null && (friendSelectAtFriendInfo = (FriendSelectAtFriendInfo) JSONFormatUtils.fromJson(jsonElement, FriendSelectAtFriendInfo.class)) != null) {
                    com.xunmeng.pinduoduo.timeline.b.k.d(kj.this.itemView.getContext(), friendSelectAtFriendInfo);
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void b(Object obj, boolean z) {
                if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23785).f1422a) {
                    return;
                }
                kj.this.U(obj);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void c(Object obj, boolean z) {
                if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23792).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.view.template.w.c(this, obj, z);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void d(TextView textView, String str) {
                if (com.android.efix.d.c(new Object[]{textView, str}, this, f, false, 23786).f1422a) {
                    return;
                }
                kj.this.V(textView, str);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public boolean e(String str, int i3, Map map) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i3), map}, this, f, false, 23810);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return com.xunmeng.pinduoduo.social.common.view.template.w.e(this, str, i3, map);
            }
        });
        if (TextUtils.equals(universalDetailConDef.getType(), "text_link_area")) {
            i = Math.max(i - 1, -1);
            i2 = -2;
        } else {
            i2 = -1;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.q.getLayoutParams();
        marginLayoutParams.width = i2;
        if (-1 != i) {
            f = i;
        } else {
            f = 12.0f;
        }
        marginLayoutParams.topMargin = ScreenUtil.dip2px(f);
        this.q.setLayoutParams(marginLayoutParams);
    }

    public kj(View view) {
        super(view);
        this.q = (TextWrapperView) view.findViewById(R.id.pdd_res_0x7f09068c);
    }
}
