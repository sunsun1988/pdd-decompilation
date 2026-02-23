package com.xunmeng.pinduoduo.review.a;

import android.net.Uri;
import android.support.v4.app.DialogFragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.dialog.BottomDialog;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l implements BottomDialog.a {
    static final String b = ImString.get(R.string.app_review_current_spec);
    static final String c = ImString.get(R.string.app_review_all_spec);
    static final String d = ImString.get(R.string.app_review_item_anonymous_set);
    static final String e = ImString.get(R.string.app_review_item_anonymous_cancel);
    static final String f = ImString.get(R.string.app_review_item_more_report);
    public String g;
    public View.OnClickListener h;
    public View.OnClickListener i;
    public PDDFragment j;
    private Map<String, String> o;
    private final ICommentTrack p;

    private void q(String str, int i) {
        int r;
        if (this.j != null && (r = r(str)) != -1) {
            if (i == 0) {
                com.xunmeng.pinduoduo.review.k.e.f(this.j, this.p, String.valueOf(r));
            } else if (i == 1) {
                com.xunmeng.pinduoduo.review.k.e.g(this.j, this.p, String.valueOf(r));
            }
        }
    }

    private int r(String str) {
        if (TextUtils.equals(b, str)) {
            return 0;
        }
        if (TextUtils.equals(c, str)) {
            return 1;
        }
        if (TextUtils.equals(d, str)) {
            return 2;
        }
        if (TextUtils.equals(e, str)) {
            return 3;
        }
        if (TextUtils.equals(f, str)) {
            return 4;
        }
        if (TextUtils.equals("cancel", str)) {
            return 5;
        }
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.dialog.BottomDialog.a
    public void a(View view, final DialogFragment dialogFragment) {
        Map<String, String> map = this.o;
        if (map != null && !map.isEmpty()) {
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09180a);
            if (TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_data"))) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_data"));
            }
            Button button = (Button) view.findViewById(R.id.pdd_res_0x7f09159b);
            View findViewById = view.findViewById(R.id.pdd_res_0x7f091588);
            if (TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_sku_filter"))) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
                button.setVisibility(8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
                button.setVisibility(0);
                button.setText((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_sku_filter"));
                q((String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_sku_filter"), 0);
                button.setOnClickListener(new View.OnClickListener(this, dialogFragment) { // from class: com.xunmeng.pinduoduo.review.a.m

                    /* renamed from: a  reason: collision with root package name */
                    private final l f19747a;
                    private final DialogFragment b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f19747a.n(this.b, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f19747a = this;
                        this.b = dialogFragment;
                    }
                });
            }
            Button button2 = (Button) view.findViewById(R.id.pdd_res_0x7f091599);
            View findViewById2 = view.findViewById(R.id.pdd_res_0x7f091582);
            if (TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_anonymous"))) {
                button2.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 8);
            } else {
                button2.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 0);
                button2.setText((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_anonymous"));
                q((String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_anonymous"), 0);
                button2.setOnClickListener(new View.OnClickListener(this, dialogFragment) { // from class: com.xunmeng.pinduoduo.review.a.n

                    /* renamed from: a  reason: collision with root package name */
                    private final l f19748a;
                    private final DialogFragment b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f19748a.m(this.b, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f19748a = this;
                        this.b = dialogFragment;
                    }
                });
            }
            Button button3 = (Button) view.findViewById(R.id.pdd_res_0x7f09159d);
            View findViewById3 = view.findViewById(R.id.pdd_res_0x7f091592);
            if (TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_report"))) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById3, 8);
                button3.setVisibility(8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById3, 0);
                button3.setVisibility(0);
                button3.setText((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_report"));
                q((String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_report"), 0);
                button3.setOnClickListener(new View.OnClickListener(this, dialogFragment) { // from class: com.xunmeng.pinduoduo.review.a.o

                    /* renamed from: a  reason: collision with root package name */
                    private final l f19749a;
                    private final DialogFragment b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f19749a.l(this.b, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f19749a = this;
                        this.b = dialogFragment;
                    }
                });
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.M(this.o) == 1) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view.findViewById(R.id.pdd_res_0x7f091585), 8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view.findViewById(R.id.pdd_res_0x7f091585), 0);
            }
            view.findViewById(R.id.pdd_res_0x7f090383).setOnClickListener(new View.OnClickListener(this, dialogFragment) { // from class: com.xunmeng.pinduoduo.review.a.p

                /* renamed from: a  reason: collision with root package name */
                private final l f19750a;
                private final DialogFragment b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f19750a.k(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19750a = this;
                    this.b = dialogFragment;
                }
            });
            q("cancel", 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(DialogFragment dialogFragment, View view) {
        q("cancel", 1);
        com.xunmeng.pinduoduo.review.utils.f.f(dialogFragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(DialogFragment dialogFragment, View view) {
        q((String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_report"), 1);
        if (dialogFragment != null) {
            com.xunmeng.pinduoduo.review.utils.f.f(dialogFragment);
        }
        RouterService.getInstance().go(view.getContext(), new Uri.Builder().appendPath(ImString.getString((int) R.string.app_review_report_url)).appendQueryParameter("review_id", this.g).appendQueryParameter("_t_timestamp", "comm_comment_report").build().toString(), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(DialogFragment dialogFragment, View view) {
        q((String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_anonymous"), 1);
        if (dialogFragment != null) {
            com.xunmeng.pinduoduo.review.utils.f.f(dialogFragment);
        }
        View.OnClickListener onClickListener = this.i;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(DialogFragment dialogFragment, View view) {
        q((String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, "type_sku_filter"), 1);
        if (dialogFragment != null) {
            com.xunmeng.pinduoduo.review.utils.f.f(dialogFragment);
        }
        View.OnClickListener onClickListener = this.h;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(Map<String, String> map, ICommentTrack iCommentTrack) {
        this.o = map;
        this.p = iCommentTrack;
    }
}
