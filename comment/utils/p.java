package com.xunmeng.pinduoduo.comment.utils;

import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public static final int f13734a = ScreenUtil.dip2px(150.0f);
    public static final int b = ScreenUtil.dip2px(190.5f);
    public static final int c = ScreenUtil.dip2px(193.0f);
    public static final int d = ScreenUtil.dip2px(236.0f);
    public static final int e = ScreenUtil.dip2px(49.0f);
    public static String f = CommentInfo.CARD_COMMENT;
    public static String g = "video";
    public static String h = "js_video_edit";

    public static int i(int i) {
        if (i == 1) {
            return c;
        }
        if (i == 2) {
            return d;
        }
        if (i == 0) {
            return b;
        }
        return f13734a;
    }
}
