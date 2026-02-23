package com.xunmeng.pinduoduo.api_review.review.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static Boolean d;
    private static Boolean e;
    private static Boolean f;

    public static Boolean a() {
        if (d == null) {
            d = Boolean.valueOf(AbTest.instance().isFlowControl("ab_goods_comment_chosen_pic_video_6220", false));
        }
        return d;
    }

    public static Boolean b() {
        if (e == null) {
            e = Boolean.valueOf(AbTest.instance().isFlowControl("ab_goods_comment_new_create_pics_6230", false));
        }
        return e;
    }

    public static boolean c() {
        if (f == null) {
            f = Boolean.valueOf(AbTest.instance().getGrayValue("ab_goods_review_request_permission_with_scene_654", true));
        }
        return p.g(f);
    }
}
