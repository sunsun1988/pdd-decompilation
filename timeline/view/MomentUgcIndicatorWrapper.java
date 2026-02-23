package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleFrameLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.timeline.entity.UgcEntity;
import com.xunmeng.pinduoduo.timeline.entity.UgcExtraInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentUgcIndicatorWrapper extends FlexibleFrameLayout {
    private TextView h;
    private final Map<Integer, String> i;
    private final Map<Integer, TextView> j;

    public MomentUgcIndicatorWrapper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void k(List<UgcEntity> list) {
        this.i.clear();
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                UgcEntity ugcEntity = (UgcEntity) V.next();
                if (ugcEntity != null) {
                    String parentTitle = ugcEntity.getParentTitle();
                    if (!ugcEntity.getRecStarFriends().isEmpty()) {
                        UgcExtraInfo extraInfo = ugcEntity.getExtraInfo();
                        if (extraInfo != null) {
                            parentTitle = extraInfo.getRecSubscribeParentTitle();
                        } else {
                            parentTitle = com.pushsdk.a.d;
                        }
                    }
                    if (!TextUtils.isEmpty(parentTitle)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(this.i, Integer.valueOf(ugcEntity.getType()), parentTitle);
                    }
                }
            }
        }
    }

    private void l() {
        if (this.i.isEmpty()) {
            removeAllViews();
            return;
        }
        if (m()) {
            this.j.clear();
            removeAllViews();
        }
        for (Map.Entry<Integer, String> entry : this.i.entrySet()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b(entry.getKey());
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                TextView d = d(b);
                if (d != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(d, value);
                } else {
                    n(b, value);
                }
            }
        }
    }

    private boolean m() {
        Boolean bool = (Boolean) b.a.a(new com.xunmeng.pinduoduo.amui.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.view.be
            private final MomentUgcIndicatorWrapper b;

            @Override // com.xunmeng.pinduoduo.amui.a.a
            public Object a() {
                return this.b.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).b("MomentUgcIndicatorWrapper");
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            return true;
        }
        return false;
    }

    private void n(int i, String str) {
        FlexibleTextView flexibleTextView = new FlexibleTextView(getContext());
        flexibleTextView.setSingleLine();
        flexibleTextView.setMaxLines(1);
        com.xunmeng.pinduoduo.aop_defensor.l.O(flexibleTextView, str);
        flexibleTextView.setTextSize(1, 13.0f);
        flexibleTextView.setTextColor(-8947849);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        flexibleTextView.setLayoutParams(layoutParams);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.j, Integer.valueOf(i), flexibleTextView);
        if (26 == i) {
            this.h = flexibleTextView;
        }
        flexibleTextView.setVisibility(4);
        addView(flexibleTextView);
    }

    public void a(final List<UgcEntity> list) {
        if (list != null && !list.isEmpty()) {
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, list) { // from class: com.xunmeng.pinduoduo.timeline.view.bd
                private final MomentUgcIndicatorWrapper b;
                private final List c;

                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    this.b.g(this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = list;
                }
            }).c("MomentUgcIndicatorWrapper");
        }
    }

    public void b(HashMap<Integer, Pair<Integer, Integer>> hashMap) {
        Map.Entry<Integer, Pair<Integer, Integer>> next;
        if (hashMap != null && !hashMap.isEmpty()) {
            Iterator<Map.Entry<Integer, Pair<Integer, Integer>>> it = hashMap.entrySet().iterator();
            while (it.hasNext() && (next = it.next()) != null && 26 != com.xunmeng.pinduoduo.aop_defensor.p.b(next.getKey())) {
                c(com.xunmeng.pinduoduo.aop_defensor.p.b(next.getKey()), next.getValue());
            }
        }
    }

    public TextView d(int i) {
        return (TextView) com.xunmeng.pinduoduo.aop_defensor.l.h(this.j, Integer.valueOf(i));
    }

    public void e(int i) {
        if (this.h == null) {
            return;
        }
        int dip2px = ScreenUtil.dip2px(12.0f);
        if (i < dip2px) {
            i = dip2px;
        }
        this.h.setVisibility(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = i;
        this.h.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Boolean f() {
        boolean z = true;
        if (com.xunmeng.pinduoduo.aop_defensor.l.M(this.i) < com.xunmeng.pinduoduo.aop_defensor.l.M(this.j)) {
            return true;
        }
        Iterator<Map.Entry<Integer, TextView>> it = this.j.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                Map.Entry<Integer, TextView> next = it.next();
                if (!TextUtils.equals((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(this.i, next.getKey()), next.getValue().getText())) {
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        return Boolean.valueOf(z);
    }

    public MomentUgcIndicatorWrapper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
    }

    public void c(int i, Pair<Integer, Integer> pair) {
        TextView d = d(i);
        if (d == null || pair == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.first) == 0 && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second) == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(d, 4);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(d, 0);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.getLayoutParams();
        layoutParams.leftMargin = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.first);
        d.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(List list) {
        k(list);
        l();
    }
}
