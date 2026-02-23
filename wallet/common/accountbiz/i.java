package com.xunmeng.pinduoduo.wallet.common.accountbiz;

import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.xunmeng.pinduoduo.wallet.common.bean.RichTextData;
import com.xunmeng.pinduoduo.wallet.common.bean.RichTextItemData;
import com.xunmeng.pinduoduo.wallet.common.util.i;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class i {
    public static void a(SpannableStringBuilder spannableStringBuilder, TextView textView, RichTextData richTextData) {
        b(spannableStringBuilder, textView, richTextData, null);
    }

    public static boolean c(RichTextData richTextData) {
        List<RichTextItemData> list;
        return (richTextData == null || (list = richTextData.itemList) == null || list.isEmpty()) ? false : true;
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, TextView textView, RichTextData richTextData, i.a aVar) {
        List<RichTextItemData> list = richTextData.itemList;
        if (list != null) {
            spannableStringBuilder.append((CharSequence) com.xunmeng.pinduoduo.wallet.common.util.i.a(list, true, textView, aVar));
        }
    }

    public static boolean d(List<RichTextItemData> list) {
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }
}
