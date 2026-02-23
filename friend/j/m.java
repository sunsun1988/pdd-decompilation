package com.xunmeng.pinduoduo.friend.j;

import android.app.Activity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m extends p {

    /* renamed from: a  reason: collision with root package name */
    public LinearLayout f15491a;
    public TextView b;
    public RecyclerView c;
    public TextView d;
    public LinearLayout e;
    public LinearLayout f;
    private TextView m;
    private int n;
    private com.xunmeng.pinduoduo.friend.adapter.r o;
    private final Activity p;

    public void i(int i) {
        l(true);
        if (i > 0) {
            this.e.setVisibility(0);
            this.f.setVisibility(8);
            this.f15491a.setVisibility(0);
            int i2 = this.n;
            if (i2 > 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, ImString.format(R.string.app_friend_has_read_count_v3, Integer.valueOf(i2)));
                return;
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, com.pushsdk.a.d);
                return;
            }
        }
        this.e.setVisibility(8);
        this.f.setVisibility(0);
        int i3 = this.n;
        if (i3 > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, ImString.format(R.string.app_friend_has_read_count_v2, Integer.valueOf(i3)));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, com.pushsdk.a.d);
        }
    }

    public void h(List<FriendInfo> list, int i, int i2, com.xunmeng.pinduoduo.friend.adapter.ap apVar) {
        if (AbTest.isTrue("ab_timeline_friend_page_hide_unread_application_6650", true)) {
            this.n = i2;
            list = null;
        } else {
            this.n = i;
        }
        if (list != null) {
            this.o.a(list, apVar);
            i(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
            return;
        }
        i(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        com.xunmeng.pinduoduo.friend.g.a.b(this.p, com.pushsdk.a.d);
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(99792);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_section", "friend_req_list");
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_element", "more_btn");
        EventTrackSafetyUtils.trackEvent(this.p, EventStat.Event.FRIENDS_REQUEST_ITEM_CLK, pageMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        com.xunmeng.pinduoduo.friend.g.a.b(this.p, com.pushsdk.a.d);
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(99792);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_section", "friend_req_list");
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_element", "more_btn");
        EventTrackSafetyUtils.trackEvent(this.p, EventStat.Event.FRIENDS_REQUEST_ITEM_CLK, pageMap);
    }

    public m(View view) {
        super(view);
        Activity activity = (Activity) view.getContext();
        this.p = activity;
        this.f15491a = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f54);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091b2b);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0908bd);
        this.e = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f92);
        this.f = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090eef);
        this.c = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09146a);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f0918e9);
        this.o = new com.xunmeng.pinduoduo.friend.adapter.r();
        this.c.setLayoutManager(new LinearLayoutManager(activity, 1, false));
        this.c.setAdapter(this.o);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.friend.j.n

            /* renamed from: a  reason: collision with root package name */
            private final m f15492a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15492a.k(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15492a = this;
            }
        });
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.friend.j.o

            /* renamed from: a  reason: collision with root package name */
            private final m f15493a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15493a.j(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15493a = this;
            }
        });
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f09192a), ImString.get(R.string.app_friend_label_apply_friend));
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f0919cc), ImString.get(R.string.app_friend_label_apply_friend));
    }

    public static m g(ViewGroup viewGroup) {
        return new m(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0271, viewGroup, false));
    }
}
