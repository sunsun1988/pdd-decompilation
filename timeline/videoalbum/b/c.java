package com.xunmeng.pinduoduo.timeline.videoalbum.b;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private static final String[] c = {"[大爱]", "[害羞]", "[耶]", "[嘻嘻]", "[偷笑]", "[愉快]", "[馋]", "[羡慕]", "[大笑]", "[鼓掌]", "[亲亲]", "[可怜]", "[玫瑰]", "[爱心]"};

    public static List<String> a() {
        String configuration = Configuration.getInstance().getConfiguration("timeline.comment_emoji_list", com.pushsdk.a.d);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075pz\u0005\u0007%s", "0", configuration);
        List fromJson2List = JSONFormatUtils.fromJson2List(configuration, String.class);
        if (com.xunmeng.pinduoduo.social.common.util.a.c(fromJson2List)) {
            fromJson2List = Arrays.asList(c);
        }
        ArrayList arrayList = new ArrayList(3);
        if (!com.xunmeng.pinduoduo.social.common.util.a.c(fromJson2List) && l.u(fromJson2List) >= 3) {
            int nextInt = new Random().nextInt(l.u(fromJson2List));
            int nextInt2 = new Random().nextInt(l.u(fromJson2List));
            int nextInt3 = new Random().nextInt(l.u(fromJson2List));
            while (nextInt == nextInt2) {
                nextInt2 = new Random().nextInt(l.u(fromJson2List));
            }
            while (true) {
                if (nextInt3 != nextInt && nextInt3 != nextInt2) {
                    break;
                }
                nextInt3 = new Random().nextInt(l.u(fromJson2List));
            }
            arrayList.add((String) l.y(fromJson2List, nextInt));
            arrayList.add((String) l.y(fromJson2List, nextInt2));
            arrayList.add((String) l.y(fromJson2List, nextInt3));
        } else {
            arrayList.add(ImString.getString((int) R.string.app_timeline_emoji_one));
            arrayList.add(ImString.getString((int) R.string.app_timeline_emoji_two));
            arrayList.add(ImString.getString((int) R.string.app_timeline_emoji_three));
        }
        return arrayList;
    }

    public static List<String> b() {
        String configuration = Configuration.getInstance().getConfiguration("timeline.photo_classify_biz_black_list", com.pushsdk.a.d);
        PLog.logI("MomentsRemoteConfigUtils", "getPhotoClassifyBizBlackList: photoClassifyBizConfigStr = " + configuration, "0");
        return JSONFormatUtils.fromJson2List(configuration, String.class);
    }
}
