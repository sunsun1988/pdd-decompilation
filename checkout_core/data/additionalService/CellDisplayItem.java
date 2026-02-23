package com.xunmeng.pinduoduo.checkout_core.data.additionalService;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CellDisplayItem {
    @SerializedName("float_sub_title_desc")
    private Object floatSubTitleDesc;
    @SerializedName("float_title_desc")
    private Object floatTitleDesc;
    @SerializedName("item_id")
    private String itemId;
    @SerializedName("main_sub_title_desc")
    private TitleDesc mainSubTitleDesc;
    @SerializedName("main_title_desc")
    private TitleDesc mainTitleDesc;
    @SerializedName("selected")
    private boolean selected;

    public void setSelected(boolean z) {
        this.selected = z;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class TitleDesc {
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String text;
        @SerializedName("text_format")
        private TextFormat textFormat;

        /* compiled from: Pdd */
        /* loaded from: classes4.dex */
        public static class TextFormat {
            @SerializedName("color")
            private String color;
            @SerializedName("font_size")
            private int fontSize;

            public String getColor() {
                return this.color;
            }

            public int getFontSize() {
                return this.fontSize;
            }
        }

        public String getText() {
            return this.text;
        }

        public TextFormat getTextFormat() {
            return this.textFormat;
        }
    }

    public String getItemId() {
        return this.itemId;
    }

    public TitleDesc getMainSubTitleDesc() {
        return this.mainSubTitleDesc;
    }

    public TitleDesc getMainTitleDesc() {
        return this.mainTitleDesc;
    }

    public boolean isSelected() {
        return this.selected;
    }
}
