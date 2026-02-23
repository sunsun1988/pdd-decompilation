package com.xunmeng.pinduoduo.comment_base.b;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.image_compress.config.ImageCompressConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static ImageCompressConfig a() {
        boolean z;
        String configuration = Configuration.getInstance().getConfiguration("app_comment.upload_image_config", com.pushsdk.a.d);
        if (AbTest.instance().isFlowControl("ab_comment_new_image_compress_64100", false)) {
            configuration = ImString.getString((int) R.string.app_comment_new_image_compress);
        }
        Logger.logI("Comment.UploadImageController", "upload config string is " + configuration, "0");
        List list = null;
        if (!TextUtils.isEmpty(configuration)) {
            try {
                list = JSONFormatUtils.a(configuration, "upload_configs", new TypeToken<List<ImageCompressConfig>>() { // from class: com.xunmeng.pinduoduo.comment_base.b.a_1$1
                }.getType());
            } catch (Throwable th) {
                ThrowableExtension.printStackTrace(th);
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073bN", "0");
            }
        }
        ImageCompressConfig imageCompressConfig = new ImageCompressConfig();
        if (list != null) {
            Iterator V = l.V(list);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                ImageCompressConfig imageCompressConfig2 = (ImageCompressConfig) V.next();
                if (imageCompressConfig2 != null) {
                    if (!TextUtils.equals(imageCompressConfig2.getBusinessId(), CommentInfo.CARD_COMMENT) && !TextUtils.equals("*", imageCompressConfig2.getBusinessId())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        imageCompressConfig = imageCompressConfig2;
                        break;
                    }
                }
            }
        }
        Logger.logI("Comment.UploadImageController", "getDynamicConfig is " + imageCompressConfig.toString(), "0");
        return imageCompressConfig;
    }
}
