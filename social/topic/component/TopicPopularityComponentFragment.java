package com.xunmeng.pinduoduo.social.topic.component;

import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.stat.EventTrackInfo;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.topic.a.aj;
import com.xunmeng.pinduoduo.social.topic.component.element.TopicMomentListComponent;
import com.xunmeng.pinduoduo.social.topic.component.element.TopicPageHeadComponent;
import com.xunmeng.pinduoduo.social.topic.component.element.TopicTitleComponent;
import com.xunmeng.pinduoduo.social.topic.entity.TopicRankResponse;
import com.xunmeng.pinduoduo.social.topic.entity.TopicResponse;
import com.xunmeng.pinduoduo.social.topic.viewmodel.TopicPopularityRankViewModel;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicPopularityComponentFragment extends AbsTopicMomentComponentFragment<com.xunmeng.pinduoduo.social.topic.e.j, TopicPopularityRankViewModel> {
    @EventTrackInfo(key = "page_sn", value = "115610")
    private String pageSn;

    @Override // com.xunmeng.pinduoduo.social.topic.component.AbsTopicMomentComponentFragment
    protected com.xunmeng.pinduoduo.social.topic.component.c.b c(boolean z) {
        com.xunmeng.pinduoduo.social.topic.component.c.b bVar = new com.xunmeng.pinduoduo.social.topic.component.c.b();
        bVar.g = z;
        bVar.b = this;
        com.xunmeng.pinduoduo.social.topic.component.c.a aVar = new com.xunmeng.pinduoduo.social.topic.component.c.a();
        aVar.c = new com.xunmeng.pinduoduo.social.topic.component.d.a();
        aVar.b = false;
        bVar.d = aVar;
        bVar.c = new aj(getActivity());
        bVar.e = this.n;
        bVar.f22478a = new com.xunmeng.pinduoduo.social.topic.component.b.c() { // from class: com.xunmeng.pinduoduo.social.topic.component.TopicPopularityComponentFragment.1
            @Override // com.xunmeng.pinduoduo.social.topic.component.b.c
            public com.xunmeng.pinduoduo.social.topic.component.b.e b() {
                return new com.xunmeng.pinduoduo.social.topic.component.b.e() { // from class: com.xunmeng.pinduoduo.social.topic.component.TopicPopularityComponentFragment.1.1
                    @Override // com.xunmeng.pinduoduo.social.topic.component.b.e
                    public AbsUiComponent<com.xunmeng.pinduoduo.social.topic.component.c.b> b() {
                        return new TopicPageHeadComponent();
                    }

                    @Override // com.xunmeng.pinduoduo.social.topic.component.b.e
                    public AbsUiComponent<com.xunmeng.pinduoduo.social.topic.component.c.b> d() {
                        return new TopicTitleComponent();
                    }

                    @Override // com.xunmeng.pinduoduo.social.topic.component.b.e
                    public AbsUiComponent<com.xunmeng.pinduoduo.social.topic.component.c.b> c() {
                        return null;
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.social.topic.component.b.c
            public com.xunmeng.pinduoduo.social.topic.component.b.f c() {
                return new com.xunmeng.pinduoduo.social.topic.component.b.f() { // from class: com.xunmeng.pinduoduo.social.topic.component.TopicPopularityComponentFragment.1.2
                    @Override // com.xunmeng.pinduoduo.social.topic.component.b.f
                    public AbsUiComponent<com.xunmeng.pinduoduo.social.topic.component.c.b> b() {
                        return new TopicMomentListComponent();
                    }

                    @Override // com.xunmeng.pinduoduo.social.topic.component.b.f
                    public AbsUiComponent<com.xunmeng.pinduoduo.social.topic.component.c.b> c() {
                        return null;
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.social.topic.component.b.c
            public com.xunmeng.pinduoduo.social.topic.component.b.h d() {
                return new com.xunmeng.pinduoduo.social.topic.component.b.h() { // from class: com.xunmeng.pinduoduo.social.topic.component.TopicPopularityComponentFragment.1.3
                    @Override // com.xunmeng.pinduoduo.social.topic.component.b.h
                    public boolean b() {
                        return true;
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.social.topic.component.b.c
            public com.xunmeng.pinduoduo.social.topic.component.b.a e() {
                return z.f22563a;
            }
        };
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(android.arch.lifecycle.j jVar, com.xunmeng.pinduoduo.social.common.vo.b bVar) {
        boolean z;
        if (bVar != null) {
            TopicResponse topicResponse = new TopicResponse();
            if (bVar.c != 0) {
                topicResponse.setList(((TopicRankResponse) bVar.c).getMomentList());
                if (!TextUtils.isEmpty(((TopicRankResponse) bVar.c).getCursor()) && ((TopicRankResponse) bVar.c).isHasMore()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    topicResponse.setCursor(((TopicRankResponse) bVar.c).getCursor());
                } else {
                    topicResponse.setCursor(null);
                }
                i((TopicRankResponse) bVar.c);
            }
            jVar.setValue(new com.xunmeng.pinduoduo.social.common.vo.b(bVar.f22251a, topicResponse, bVar.b));
        }
    }

    private void i(TopicRankResponse topicRankResponse) {
        final String title = topicRankResponse.getTitle();
        final String subTitle = topicRankResponse.getSubTitle();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(d().getProps()).h(w.f22561a).h(x.f22562a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(title, subTitle) { // from class: com.xunmeng.pinduoduo.social.topic.component.y
            private final String b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((MutableLiveData) obj).setValue(Pair.create(this.b, this.c));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = title;
                this.c = subTitle;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (this.n != 0) {
            showLoading(com.pushsdk.a.d, new String[0]);
            final android.arch.lifecycle.j jVar = new android.arch.lifecycle.j();
            jVar.a(((TopicPopularityRankViewModel) this.n).R(), new Observer(this, jVar) { // from class: com.xunmeng.pinduoduo.social.topic.component.v

                /* renamed from: a  reason: collision with root package name */
                private final TopicPopularityComponentFragment f22560a;
                private final android.arch.lifecycle.j b;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f22560a.h(this.b, (com.xunmeng.pinduoduo.social.common.vo.b) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22560a = this;
                    this.b = jVar;
                }
            });
            d().getProps().f = jVar;
            d().onActivityCreated();
            ((TopicPopularityRankViewModel) this.n).c();
        }
    }
}
