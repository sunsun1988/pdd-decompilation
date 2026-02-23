package com.xunmeng.pinduoduo.chat.chatBiz.conversation.c;

import com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.HomePageProps;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ad {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10234a;
    public com.xunmeng.android_ui.smart_list.business.bottom_recommend.l b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final ad f10235a = new ad();
    }

    public void d(final HomePageProps homePageProps) {
        if (com.android.efix.d.c(new Object[]{homePageProps}, this, f10234a, false, 21494).f1422a) {
            return;
        }
        this.b = (com.xunmeng.android_ui.smart_list.business.bottom_recommend.l) new com.xunmeng.android_ui.smart_list.business.bottom_recommend.a().i(homePageProps.getListAdapter()).h(homePageProps.getListAdapter().e()).l(4).k(new com.xunmeng.android_ui.smart_list.a() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.ad.1
            public static com.android.efix.a u;

            @Override // com.xunmeng.android_ui.smart_list.a
            public BaseFragment i() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 21493);
                if (c.f1422a) {
                    return (BaseFragment) c.b;
                }
                return homePageProps.getFragment();
            }

            @Override // com.xunmeng.android_ui.smart_list.a
            public IDataLoaderStateListener r() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 21501);
                if (c.f1422a) {
                    return (IDataLoaderStateListener) c.b;
                }
                return homePageProps.getLoaderStateListener();
            }

            @Override // com.xunmeng.android_ui.smart_list.a
            public int f() {
                return 0;
            }
        }).p();
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.I()) {
            this.b.setClassicalRecTitleVisibility(false);
        }
    }

    public void e() {
        this.b = null;
    }

    private ad() {
    }

    public static ad c() {
        return a.f10235a;
    }
}
