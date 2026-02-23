package com.xunmeng.pinduoduo.friend.j;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r extends p {

    /* renamed from: a  reason: collision with root package name */
    protected String f15496a;
    protected IconView b;
    public TextView c;
    protected View d;
    protected int e;
    protected IconView f;
    protected IconView g;
    protected View h;
    protected TextView i;
    protected com.xunmeng.pinduoduo.mmkv.a j;
    public boolean k;

    public void n(int i, String str) {
        this.e = i;
        this.f15496a = str;
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.d, 8);
        if (i != 7) {
            if (i != 22) {
                if (i != 18) {
                    if (i == 19) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, ImString.get(R.string.app_friend_title_friends_active_request));
                        return;
                    }
                    return;
                }
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
                this.b.setVisibility(8);
                this.f.setVisibility(8);
                this.g.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.d, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, ImString.get(R.string.app_friend_title_friends_from_scan));
                return;
            }
        }
        this.e = 18;
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
        this.b.setVisibility(0);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, ImString.get(R.string.app_friend_title_friends_from_contact_v2));
        if (this.k) {
            this.i.setVisibility(0);
        } else {
            this.i.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(View view, View view2) {
        String str;
        Message0 message0 = new Message0();
        int i = this.e;
        if (i != 18) {
            if (i != 19) {
                if (i != 22) {
                    str = com.pushsdk.a.d;
                } else {
                    str = "IM_ITEM_CLICK_TO_SCAN";
                }
            } else {
                EventTrackSafetyUtils.with(view.getContext()).pageElSn(5339476).click().track();
                str = "IM_ITEM_CLICK_TO_ACTIVE_APPLY";
            }
        } else {
            EventTrackSafetyUtils.with(view2.getContext()).pageElSn(788440).append("bubble_guidance", this.k ? 1 : 0).click().track();
            if (this.k) {
                this.k = false;
                com.xunmeng.pinduoduo.social.common.util.y.g(true);
            }
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(2256594).click().track();
            str = "IM_ITEM_CLICK_TO_CONTACT";
        }
        message0.put("from", this.f15496a);
        message0.name = str;
        MessageCenter.getInstance().send(message0);
    }

    public r(final View view) {
        super(view);
        this.j = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_friend").f();
        this.d = view.findViewById(R.id.pdd_res_0x7f091085);
        this.b = (IconView) view.findViewById(R.id.pdd_res_0x7f09090b);
        this.g = (IconView) view.findViewById(R.id.pdd_res_0x7f090a98);
        this.h = view.findViewById(R.id.pdd_res_0x7f090720);
        this.f = (IconView) view.findViewById(R.id.pdd_res_0x7f09090d);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f09090c);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09196e);
        this.i = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_friend_contact_guide_title_v2));
        this.i.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.friend.j.r.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.util.y.g(true);
                r.this.k = false;
                Message0 message0 = new Message0();
                message0.put("from", r.this.f15496a);
                message0.name = "IM_ITEM_CLICK_TO_CONTACT";
                MessageCenter.getInstance().send(message0);
                EventTrackSafetyUtils.with(view2.getContext()).pageElSn(788440).append("bubble_guidance", 1).click().track();
            }
        });
        view.findViewById(R.id.pdd_res_0x7f090f92).setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.friend.j.s

            /* renamed from: a  reason: collision with root package name */
            private final r f15498a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15498a.o(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15498a = this;
                this.b = view;
            }
        });
    }

    public static r m(ViewGroup viewGroup) {
        return new r(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0272, viewGroup, false));
    }
}
