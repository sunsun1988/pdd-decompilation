package com.xunmeng.pinduoduo.timeline.remindlist.b;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.timeline.remindlist.RemindListFragment;
import com.xunmeng.pinduoduo.timeline.remindlist.constant.RemindListConsts;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class be extends RecyclerView.ViewHolder {
    private final TextView d;
    private final WeakReference<RemindListFragment> e;

    public static be a(ViewGroup viewGroup, WeakReference<RemindListFragment> weakReference) {
        return new be(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0819, viewGroup, false), weakReference);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(WeakReference weakReference, View view) {
        RemindListFragment remindListFragment;
        if (weakReference != null && (remindListFragment = (RemindListFragment) weakReference.get()) != null) {
            if (remindListFragment.U() == 0) {
                if (remindListFragment.getActivity() != null && remindListFragment.i()) {
                    remindListFragment.getActivity().onBackPressed();
                    return;
                }
                return;
            }
            MessageCenter.getInstance().send(new Message0("TIMELINE_UNREAD_REMIND_POPUP_CLOSE"));
        }
    }

    public void b(String str, boolean z) {
        int i;
        TextView textView = this.d;
        if (TextUtils.isEmpty(str)) {
            str = ImString.get(R.string.app_social_common_no_pin_circle_notify);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e).h(bg.f24545a).h(bh.f24546a).h(bi.f24547a).j(-1));
        PLog.logI("remindlist_RemindEmptyHolder", "bindData: totalHeight = " + b + "， hasTopCell = " + z, "0");
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (b > 0) {
            if (z) {
                i = RemindListConsts.x + RemindListConsts.y;
            } else {
                i = 0;
            }
            layoutParams.height = b - i;
            this.itemView.setLayoutParams(layoutParams);
        }
    }

    private be(View view, final WeakReference<RemindListFragment> weakReference) {
        super(view);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f09191a);
        this.e = weakReference;
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f090375);
        if (flexibleTextView != null) {
            flexibleTextView.setOnClickListener(new View.OnClickListener(weakReference) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.bf

                /* renamed from: a  reason: collision with root package name */
                private final WeakReference f24544a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    be.c(this.f24544a, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24544a = weakReference;
                }
            });
        }
    }
}
