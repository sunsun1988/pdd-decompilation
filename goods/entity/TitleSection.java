package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.paypart.PayPart;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class TitleSection {
    @SerializedName("channel_icon_bef")
    private List<GoodsNameIconTag> channelIconBef;
    @SerializedName("green_icon")
    private GoodsEntity.ServicePromise greenIcon;
    @SerializedName("pay_part")
    private PayPart payPart;
    @SerializedName("suffix_tag_list")
    private List<UnifySuffixTag> suffixTagList;

    public List<GoodsNameIconTag> getChannelIconBef() {
        if (this.channelIconBef == null) {
            this.channelIconBef = Collections.emptyList();
        }
        CollectionUtils.removeNull(this.channelIconBef);
        return this.channelIconBef;
    }

    public List<UnifySuffixTag> getSuffixTagList() {
        if (this.suffixTagList == null) {
            this.suffixTagList = Collections.emptyList();
        }
        return this.suffixTagList;
    }

    public String toString() {
        return "TitleSection{channelIcon=" + this.channelIconBef + ", suffixTagList=" + this.suffixTagList + '}';
    }

    public GoodsEntity.ServicePromise getGreenIcon() {
        return this.greenIcon;
    }

    public PayPart getPayPart() {
        return this.payPart;
    }
}
