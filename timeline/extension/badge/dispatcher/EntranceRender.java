package com.xunmeng.pinduoduo.timeline.extension.badge.dispatcher;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.i;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.k;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.pdd_av_foundation.pddlivescene.entity.LiveBubbleEventVO;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.home.base.skin.SmallCircleSkin;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.rich.span.j;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.Entrance;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.EntranceBriefElement;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.SmallCircleInfo;
import com.xunmeng.pinduoduo.timeline.extension.utils.ExtensionAbUtils;
import com.xunmeng.pinduoduo.timeline.extension.utils.ExtensionMeasureUtils;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class EntranceRender {
    protected static final float LOGO_VIEW_WIDTH = 39.0f;
    private static final String TAG = "EntranceRender";
    private Context context;
    private final boolean enableEntranceImageFitXy = ExtensionAbUtils.enableEntranceImageFitXy();
    public SmallCircleInfo smallCircleInfo;
    public SmallCircleSkin smallCircleSkin;

    public int getLogoPaddingLeft(SmallCircleSkin smallCircleSkin) {
        int i;
        if (smallCircleSkin != null) {
            i = Math.max(smallCircleSkin.marginLeft, 0);
        } else {
            i = 0;
        }
        float f = i;
        return Math.max(((((ScreenUtil.getDisplayWidth(this.context) - (ScreenUtil.dip2px(f) * 2)) / 5) - ScreenUtil.dip2px(LOGO_VIEW_WIDTH)) / 2) + ScreenUtil.dip2px(f), 0);
    }

    private void handleRemoteEntranceInAdvance(Entrance entrance) {
        int dip2px;
        int i;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075by", "0");
        List<EntranceBriefElement> content = entrance.getContent();
        if (content != null && !content.isEmpty()) {
            Iterator V = l.V(content);
            int i2 = 0;
            while (V.hasNext()) {
                EntranceBriefElement entranceBriefElement = (EntranceBriefElement) V.next();
                if (entranceBriefElement != null && !TextUtils.isEmpty(entranceBriefElement.getType())) {
                    String type = entranceBriefElement.getType();
                    if (TextUtils.equals("avatar_list", type)) {
                        List<String> avatarList = entranceBriefElement.getAvatarList();
                        if (avatarList != null && !avatarList.isEmpty()) {
                            float avatarOffset = entranceBriefElement.getAvatarOffset();
                            int avatarSize = entranceBriefElement.getAvatarSize();
                            int i3 = (int) ((1.0f - avatarOffset) * avatarSize);
                            int i4 = 0;
                            for (int i5 = 0; i5 < l.u(avatarList); i5++) {
                                if (!TextUtils.isEmpty((String) l.y(avatarList, i5))) {
                                    if (i5 == 0) {
                                        i = avatarSize;
                                    } else {
                                        i = i3;
                                    }
                                    i4 += i;
                                }
                            }
                            dip2px = ScreenUtil.dip2px(i4);
                            i2 += dip2px;
                        }
                    } else {
                        if (TextUtils.equals("red_point", type)) {
                            dip2px = ScreenUtil.dip2px(entranceBriefElement.getWidth());
                        } else if (TextUtils.equals(LiveBubbleEventVO.BUBBLE_KEY, type)) {
                            dip2px = ScreenUtil.dip2px(18.0f);
                        } else if (TextUtils.equals("image", type)) {
                            dip2px = ScreenUtil.dip2px(entranceBriefElement.getImageWidth());
                        } else if (TextUtils.equals("space", type)) {
                            dip2px = ScreenUtil.dip2px(entranceBriefElement.getWidth());
                        }
                        i2 += dip2px;
                    }
                }
            }
            Iterator V2 = l.V(content);
            while (V2.hasNext()) {
                EntranceBriefElement entranceBriefElement2 = (EntranceBriefElement) V2.next();
                if (entranceBriefElement2 != null && !TextUtils.isEmpty(entranceBriefElement2.getType())) {
                    String type2 = entranceBriefElement2.getType();
                    if (TextUtils.equals(PayChannel.IconContentVO.TYPE_TEXT, type2)) {
                        String text = entranceBriefElement2.getText();
                        if (!TextUtils.isEmpty(text)) {
                            int fontSize = entranceBriefElement2.getFontSize();
                            TextPaint textPaint = new TextPaint();
                            textPaint.setTextSize(ScreenUtil.dip2px(fontSize));
                            int max = Math.max(0, getMaxTipBriefWidthV2() - i2);
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bS\u0005\u0007%s", "0", Integer.valueOf(max));
                            float f = max;
                            if (textPaint.measureText(text) < f) {
                                entranceBriefElement2.setText(text);
                                return;
                            } else {
                                entranceBriefElement2.setText(ExtensionMeasureUtils.ellipsizeWithPointer(textPaint, f, text, false).toString());
                                return;
                            }
                        }
                        return;
                    } else if (TextUtils.equals("text_bubble", type2)) {
                        String text2 = entranceBriefElement2.getText();
                        if (!TextUtils.isEmpty(text2)) {
                            int dip2px2 = i2 + ScreenUtil.dip2px(16.0f);
                            int fontSize2 = entranceBriefElement2.getFontSize();
                            TextPaint textPaint2 = new TextPaint();
                            textPaint2.setTextSize(ScreenUtil.dip2px(fontSize2));
                            int max2 = Math.max(0, getMaxTipBriefWidthV2() - dip2px2);
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075c4\u0005\u0007%s", "0", Integer.valueOf(max2));
                            float f2 = max2;
                            if (textPaint2.measureText(text2) < f2) {
                                entranceBriefElement2.setText(text2);
                                return;
                            } else {
                                entranceBriefElement2.setText(ExtensionMeasureUtils.ellipsizeWithPointer(textPaint2, f2, text2, false).toString());
                                return;
                            }
                        }
                        return;
                    }
                }
            }
        }
    }

    private void patchRemoteEntranceTrackParams(SmallCircleInfo smallCircleInfo) {
        int i;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075cp", "0");
        SmallCircleSkin smallCircleSkin = this.smallCircleSkin;
        if (smallCircleSkin != null) {
            i = smallCircleSkin.getCellHeight();
        } else {
            i = 0;
        }
        if (i <= 0) {
            i = 52;
        }
        Map<String, JsonElement> map = smallCircleInfo.trackMap;
        if (map != null) {
            try {
                l.I(map, "entry_view_height_new", new k().a(String.valueOf(i)));
            } catch (JsonIOException unused) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00075cB", "0");
            } catch (JsonSyntaxException unused2) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00075cA", "0");
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void updateViewImpl(TextView textView, Entrance entrance) {
        char c;
        Iterator it;
        String str;
        String str2;
        int measureTextHeightWithFontPadding;
        int measureTextWidth;
        int i;
        String str3;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075aq", "0");
        if (entrance == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ar", "0");
            return;
        }
        List<EntranceBriefElement> content = entrance.getContent();
        if (content == null || content.isEmpty()) {
            return;
        }
        g.a d = g.d(this.context);
        StringBuilder sb = new StringBuilder();
        Iterator V = l.V(content);
        while (V.hasNext()) {
            EntranceBriefElement entranceBriefElement = (EntranceBriefElement) V.next();
            if (entranceBriefElement != null) {
                String type = entranceBriefElement.getType();
                switch (l.i(type)) {
                    case -1378241396:
                        if (l.R(type, LiveBubbleEventVO.BUBBLE_KEY)) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1174360098:
                        if (l.R(type, "text_bubble")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3556653:
                        if (l.R(type, PayChannel.IconContentVO.TYPE_TEXT)) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 100313435:
                        if (l.R(type, "image")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 109637894:
                        if (l.R(type, "space")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 397055940:
                        if (l.R(type, "avatar_list")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1421475938:
                        if (l.R(type, "red_point")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                String str4 = null;
                switch (c) {
                    case 0:
                        it = V;
                        int dip2px = ScreenUtil.dip2px(entranceBriefElement.getAvatarSize());
                        List<String> avatarList = entranceBriefElement.getAvatarList();
                        float avatarOffset = entranceBriefElement.getAvatarOffset();
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075az\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", avatarList, Float.valueOf(avatarOffset), Integer.valueOf(dip2px));
                        if (avatarList != null && !avatarList.isEmpty()) {
                            sb.append("#");
                            d.n(sb.length() - l.m("#"), sb.length(), new com.xunmeng.pinduoduo.rich.span.a(textView, avatarList, dip2px, dip2px, (int) (dip2px * avatarOffset), new CircleAvatarTransform(this.context, ScreenUtil.dip2px(0.5f), this.context.getResources().getColor(R.color.pdd_res_0x7f060283), ScreenUtil.dip2px(1.0f), -1)));
                            break;
                        }
                        break;
                    case 1:
                        it = V;
                        int width = entranceBriefElement.getWidth();
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075aT\u0005\u0007%s", "0", Integer.valueOf(width));
                        sb.append("#");
                        d.n(sb.length() - l.m("#"), sb.length(), new o(ScreenUtil.dip2px(width)));
                        break;
                    case 2:
                        it = V;
                        String text = entranceBriefElement.getText();
                        int fontSize = entranceBriefElement.getFontSize();
                        SmallCircleSkin smallCircleSkin = this.smallCircleSkin;
                        if (smallCircleSkin != null) {
                            str4 = smallCircleSkin.tipIconColor;
                        }
                        String fontColor = entranceBriefElement.getFontColor();
                        if (!TextUtils.isEmpty(str4)) {
                            fontColor = str4;
                        }
                        int b = r.b(fontColor, -6513508);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075aU\u0005\u0007%s\u0005\u0007%s", "0", text, Integer.valueOf(fontSize));
                        if (!TextUtils.isEmpty(text)) {
                            sb.append(text);
                            int length = sb.length() - l.m(text);
                            int length2 = sb.length();
                            d.n(length, length2, new AbsoluteSizeSpan(fontSize, true));
                            d.n(length, length2, new ForegroundColorSpan(b));
                            break;
                        }
                        break;
                    case 3:
                        it = V;
                        String imageUrl = entranceBriefElement.getImageUrl();
                        int imageWidth = entranceBriefElement.getImageWidth();
                        int imageHeight = entranceBriefElement.getImageHeight();
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075b2\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", imageUrl, Integer.valueOf(imageWidth), Integer.valueOf(imageHeight));
                        if (!TextUtils.isEmpty(imageUrl) && imageWidth > 0 && imageHeight > 0) {
                            sb.append("#");
                            j.a e = new j.a().c(imageUrl).d(ScreenUtil.dip2px(imageWidth)).e(ScreenUtil.dip2px(imageHeight));
                            if (this.enableEntranceImageFitXy) {
                                e.i(new i(textView.getContext()));
                            }
                            d.i(sb.length() - l.m("#"), sb.length(), textView, e.o());
                            break;
                        }
                        break;
                    case 4:
                        it = V;
                        int width2 = entranceBriefElement.getWidth();
                        int height = entranceBriefElement.getHeight();
                        SmallCircleSkin smallCircleSkin2 = this.smallCircleSkin;
                        if (smallCircleSkin2 == null) {
                            str = null;
                        } else {
                            str = smallCircleSkin2.bubbleBgColor;
                        }
                        int b2 = r.b(str, -2085340);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bo\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(width2), Integer.valueOf(height));
                        if (width2 > 0 && height > 0) {
                            sb.append("#");
                            int length3 = sb.length() - l.m("#");
                            int length4 = sb.length();
                            int dip2px2 = ScreenUtil.dip2px(width2);
                            int dip2px3 = ScreenUtil.dip2px(height) / 2;
                            int i2 = dip2px2 / 2;
                            d.n(length3, length4, com.xunmeng.pinduoduo.rich.span.i.m().b(b2).c(dip2px3).d(dip2px3).e(dip2px3).f(i2).g(i2).a());
                            break;
                        }
                        break;
                    case 5:
                        String text2 = entranceBriefElement.getText();
                        int fontSize2 = entranceBriefElement.getFontSize();
                        SmallCircleSkin smallCircleSkin3 = this.smallCircleSkin;
                        if (smallCircleSkin3 != null) {
                            str2 = smallCircleSkin3.bubbleBgColor;
                        } else {
                            str2 = null;
                        }
                        String bgColor = entranceBriefElement.getBgColor();
                        if (TextUtils.isEmpty(str2)) {
                            str2 = bgColor;
                        }
                        SmallCircleSkin smallCircleSkin4 = this.smallCircleSkin;
                        if (smallCircleSkin4 != null) {
                            str4 = smallCircleSkin4.bubbleFontColor;
                        }
                        String fontColor2 = entranceBriefElement.getFontColor();
                        if (!TextUtils.isEmpty(str4)) {
                            fontColor2 = str4;
                        }
                        int b3 = r.b(str2, -2085340);
                        int b4 = r.b(fontColor2, -1);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bx\u0005\u0007%s", "0", text2);
                        if (!TextUtils.isEmpty(text2)) {
                            sb.append(text2);
                            int length5 = sb.length() - l.m(text2);
                            int length6 = sb.length();
                            d.n(length5, length6, new AbsoluteSizeSpan(fontSize2, true));
                            d.n(length5, length6, new ForegroundColorSpan(b4));
                            int dip2px4 = ScreenUtil.dip2px(1.0f);
                            int dip2px5 = ScreenUtil.dip2px(5.0f);
                            TextPaint textPaint = new TextPaint();
                            float f = fontSize2;
                            it = V;
                            textPaint.setTextSize(ScreenUtil.dip2px(f));
                            if (((int) ExtensionMeasureUtils.measureTextWidth(textPaint, text2)) + (dip2px5 * 2) >= ((int) ExtensionMeasureUtils.measureTextHeightWithFontPadding(textPaint)) + (dip2px4 * 2)) {
                                i = dip2px5;
                            } else {
                                i = Math.round((measureTextHeightWithFontPadding - measureTextWidth) / 2);
                            }
                            d.n(length5, length6, com.xunmeng.pinduoduo.rich.span.i.m().b(b3).c(Math.round(measureTextHeightWithFontPadding / 2)).f(i).g(i).d(dip2px4).e(dip2px4).j(text2).k(ScreenUtil.dip2px(f)).l(b4).m(false).a());
                            break;
                        }
                        it = V;
                        break;
                    case 6:
                        String text3 = entranceBriefElement.getText();
                        int fontSize3 = entranceBriefElement.getFontSize();
                        SmallCircleSkin smallCircleSkin5 = this.smallCircleSkin;
                        if (smallCircleSkin5 != null) {
                            str3 = smallCircleSkin5.bubbleBgColor;
                        } else {
                            str3 = null;
                        }
                        String bgColor2 = entranceBriefElement.getBgColor();
                        if (TextUtils.isEmpty(str3)) {
                            str3 = bgColor2;
                        }
                        SmallCircleSkin smallCircleSkin6 = this.smallCircleSkin;
                        if (smallCircleSkin6 != null) {
                            str4 = smallCircleSkin6.bubbleFontColor;
                        }
                        String fontColor3 = entranceBriefElement.getFontColor();
                        if (!TextUtils.isEmpty(str4)) {
                            fontColor3 = str4;
                        }
                        int b5 = r.b(str3, -2085340);
                        int b6 = r.b(fontColor3, -1);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075aU\u0005\u0007%s\u0005\u0007%s", "0", text3, Integer.valueOf(fontSize3));
                        if (!TextUtils.isEmpty(text3)) {
                            sb.append(text3);
                            int length7 = sb.length() - l.m(text3);
                            int length8 = sb.length();
                            int dip2px6 = ScreenUtil.dip2px(3.0f);
                            int dip2px7 = ScreenUtil.dip2px(8.0f);
                            d.n(length7, length8, com.xunmeng.pinduoduo.rich.span.i.m().b(b5).c(ScreenUtil.dip2px(11.0f)).f(dip2px7).g(dip2px7).d(dip2px6).e(dip2px6).j(text3).k(ScreenUtil.dip2px(fontSize3)).l(b6).m(false).a());
                        }
                        it = V;
                        break;
                    default:
                        it = V;
                        break;
                }
                V = it;
            }
        }
        if (TextUtils.isEmpty(sb.toString())) {
            return;
        }
        textView.setVisibility(0);
        d.d(sb.toString());
        d.q(textView);
    }

    public int getMaxTipBriefWidth() {
        int i;
        SmallCircleSkin smallCircleSkin = this.smallCircleSkin;
        if (smallCircleSkin != null && smallCircleSkin.marginRight > 0) {
            i = this.smallCircleSkin.marginRight;
        } else {
            i = 0;
        }
        return Math.max(ScreenUtil.getDisplayWidth(this.context) - (getLogoPaddingLeft(this.smallCircleSkin) + ScreenUtil.dip2px((((((6 + LOGO_VIEW_WIDTH) + 48.0f) + 22.0f) + 3.0f) + i) + 16)), 0);
    }

    public int getMaxTipBriefWidthV2() {
        int i;
        SmallCircleSkin smallCircleSkin = this.smallCircleSkin;
        if (smallCircleSkin != null) {
            i = Math.max(smallCircleSkin.marginRight, 0);
        } else {
            i = 0;
        }
        return Math.max(ScreenUtil.getDisplayWidth(this.context) - (getLogoPaddingLeft(this.smallCircleSkin) + ScreenUtil.dip2px(((((((6 + LOGO_VIEW_WIDTH) + 48.0f) + 22.0f) + 2.0f) + 3.0f) + i) + 10)), 0);
    }

    public HashMap<String, String> getStatMap(Map<String, JsonElement> map) {
        Set<Map.Entry<String, JsonElement>> entrySet;
        if (map != null && (entrySet = map.entrySet()) != null && !entrySet.isEmpty()) {
            HashMap<String, String> hashMap = new HashMap<>();
            for (Map.Entry<String, JsonElement> entry : entrySet) {
                l.K(hashMap, entry.getKey(), com.xunmeng.pinduoduo.basekit.util.l.b(entry.getValue()));
            }
            return hashMap;
        }
        return null;
    }

    public void updateView(TextView textView) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075am", "0");
        SmallCircleInfo smallCircleInfo = this.smallCircleInfo;
        if (smallCircleInfo == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075an", "0");
            return;
        }
        Entrance entrance = smallCircleInfo.entrance;
        if (entrance != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ao", "0");
            handleRemoteEntranceInAdvance(entrance);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ap", "0");
            entrance = Entrance.patchDefaultEntrance();
            entrance.setUrl(this.smallCircleInfo.routeUrl);
            entrance.setStatus(-1);
        }
        patchRemoteEntranceTrackParams(this.smallCircleInfo);
        updateViewImpl(textView, entrance);
    }

    public EntranceRender(Context context) {
        this.context = context;
    }

    public void setCircleData(SmallCircleInfo smallCircleInfo) {
        this.smallCircleInfo = smallCircleInfo;
    }

    public void setSkin(SmallCircleSkin smallCircleSkin) {
        this.smallCircleSkin = smallCircleSkin;
    }
}
