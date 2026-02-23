package com.xunmeng.pinduoduo.timeline.remindlist.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.view.AvatarCombineLayout2;
import com.xunmeng.pinduoduo.timeline.remindlist.RemindListFragment;
import com.xunmeng.pinduoduo.timeline.remindlist.constant.RemindListConsts;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.LeftModuleData;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.Remind;
import java.lang.ref.WeakReference;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class cp extends cs {
    private AvatarCombineLayout2 p;

    public static cp a(ViewGroup viewGroup, WeakReference<RemindListFragment> weakReference, com.xunmeng.pinduoduo.timeline.remindlist.service.a<Remind> aVar) {
        return new cp(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c055a, viewGroup, false), weakReference, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    public Map<String, String> f(Remind remind) {
        if (remind != null && remind.getLefArea() != null) {
            com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(this.itemView.getContext(), remind.getRemindSn(), remind.getInteractionStorageType()).append("like_remind_number", com.xunmeng.pinduoduo.aop_defensor.l.u(remind.getLefArea().getFriendList())).pageElSn(6700574).click().track();
        }
        return super.f(remind);
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    public int n(LeftModuleData leftModuleData) {
        AvatarCombineLayout2 avatarCombineLayout2 = this.p;
        if (avatarCombineLayout2 != null) {
            com.xunmeng.pinduoduo.social.common.util.as.k(avatarCombineLayout2);
            this.p.a(a.b.h(leftModuleData.getFriendList()).m(cr.f24568a).j());
        }
        return RemindListConsts.c;
    }

    protected cp(View view, WeakReference<RemindListFragment> weakReference, com.xunmeng.pinduoduo.timeline.remindlist.service.a<Remind> aVar) {
        super(view, weakReference, aVar);
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e65);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.D, 4);
        this.F.setVisibility(8);
        if (this.N != null) {
            this.N.setPadding(0, 0, 0, ScreenUtil.dip2px(12.0f));
            if (viewStub != null) {
                viewStub.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.cq

                    /* renamed from: a  reason: collision with root package name */
                    private final cp f24567a;

                    @Override // android.view.ViewStub.OnInflateListener
                    public void onInflate(ViewStub viewStub2, View view2) {
                        this.f24567a.o(viewStub2, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24567a = this;
                    }
                });
                viewStub.inflate();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    protected boolean d(View view, Remind remind) {
        if (remind.getLefArea() != null) {
            com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(this.itemView.getContext(), remind.getRemindSn(), remind.getInteractionStorageType()).append("like_remind_number", com.xunmeng.pinduoduo.aop_defensor.l.u(remind.getLefArea().getFriendList())).pageElSn(6700574).click().track();
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(ViewStub viewStub, View view) {
        AvatarCombineLayout2 avatarCombineLayout2 = (AvatarCombineLayout2) view.findViewById(R.id.pdd_res_0x7f090302);
        this.p = avatarCombineLayout2;
        if (avatarCombineLayout2 != null) {
            avatarCombineLayout2.setVisibility(0);
            this.p.setOnClickListener(this.V);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    protected boolean c() {
        return false;
    }
}
