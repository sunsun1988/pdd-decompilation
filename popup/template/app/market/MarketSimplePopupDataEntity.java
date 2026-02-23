package com.xunmeng.pinduoduo.popup.template.app.market;

import com.xunmeng.pinduoduo.interfaces.n;
import com.xunmeng.pinduoduo.util.ac;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MarketSimplePopupDataEntity implements n {
    public MarketSimplePopupParamsData params;
    public String url;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class MarketSimplePopupParamsData {
        public String cross_pic;
        public int cross_pic_height;
        public int cross_pic_width;
        public int custom_cross = 0;
        public String main_pic;
        public int main_pic_height;
        public int main_pic_width;

        public boolean isDataValid() {
            if (ac.d(this.main_pic) || this.main_pic_width < 0 || this.main_pic_height < 0) {
                return false;
            }
            if (useCustomCross()) {
                if (ac.d(this.cross_pic) || this.cross_pic_width < 0 || this.cross_pic_height < 0) {
                    return false;
                }
                return true;
            }
            return true;
        }

        public boolean useCustomCross() {
            if (this.custom_cross == 1 && !ac.d(this.cross_pic) && this.cross_pic_height > 0 && this.cross_pic_width > 0) {
                return true;
            }
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.n
    public boolean checkValid() {
        return true;
    }
}
