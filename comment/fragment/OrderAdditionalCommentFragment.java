package com.xunmeng.pinduoduo.comment.fragment;

import android.os.Bundle;
import android.widget.RelativeLayout;
import com.aimi.android.common.stat.EventTrackInfo;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.util.x;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class OrderAdditionalCommentFragment extends BaseOrderCommentFragment {
    @EventTrackInfo(key = "page_name", value = "additional_comments")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10042")
    private String pageSn;

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment
    public void aT(CommentGoodsEntity commentGoodsEntity) {
        if (this.c.S() == 4 && commentGoodsEntity.subTitle != null && this.aP != null && this.aQ != null) {
            this.aQ.b(commentGoodsEntity.subTitle, this.aP.q(), this.c.S());
        } else {
            super.aT(commentGoodsEntity);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment
    public void aV() {
        int i;
        if (this.c.k().subTitle != null && this.j != null) {
            if (this.aR && this.e != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.e.getLayoutParams();
                if (this.c.k().subTitle.f13779a != null && !this.c.k().subTitle.f13779a.isEmpty()) {
                    i = ScreenUtil.dip2px(33.0f) + 0;
                } else {
                    i = 0;
                }
                layoutParams.topMargin = i;
                this.e.setLayoutParams(layoutParams);
                this.j.e(0);
                return;
            }
            return;
        }
        super.aV();
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment, com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        this.c.j().c = true;
        com.xunmeng.pinduoduo.comment.c.a.a("additional_comments", "10042");
        super.onCreate(bundle);
        this.c.n().pageSn = "10042";
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment
    public void ai(JSONObject jSONObject) {
        super.ai(jSONObject);
        if (!x.a(getActivity())) {
            return;
        }
        aj();
    }

    @Override // com.xunmeng.pinduoduo.comment.fragment.BaseOrderCommentFragment
    public boolean aW() {
        return true;
    }
}
