package com.xunmeng.pinduoduo.social.common.side;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SideBarIndex {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class CharBarIndex implements IBarIndex {
        private int firstPos;
        private String word;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                return TextUtils.equals(this.word, ((CharBarIndex) obj).word);
            }
            return false;
        }

        public int hashCode() {
            String str = this.word;
            if (str == null) {
                return 0;
            }
            return l.i(str);
        }

        public CharBarIndex(String str) {
            this.word = str;
        }

        public void setFirstPos(int i) {
            this.firstPos = i;
        }

        public void setWord(String str) {
            this.word = str;
        }

        @Override // com.xunmeng.pinduoduo.social.common.side.SideBarIndex.IBarIndex
        public int getFirstPos() {
            return this.firstPos;
        }

        public String getWord() {
            return this.word;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class DrawableBarIndex implements IBarIndex {
        private int firstPos;
        private String hints;
        private String iconAfterTitle;
        private boolean isPopupShowing;
        private String onClickShowText;
        private int selected;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.selected == ((DrawableBarIndex) obj).getSelected();
        }

        public boolean valid() {
            if (this.selected != 0) {
                return true;
            }
            return false;
        }

        public DrawableBarIndex(int i, String str) {
            this.selected = i;
            this.hints = str;
        }

        public void setFirstPos(int i) {
            this.firstPos = i;
        }

        public void setHints(String str) {
            this.hints = str;
        }

        public void setIconAfterTitle(String str) {
            this.iconAfterTitle = str;
        }

        public void setOnClickShowText(String str) {
            this.onClickShowText = str;
        }

        public void setPopupShowing(boolean z) {
            this.isPopupShowing = z;
        }

        public void setSelected(int i) {
            this.selected = i;
        }

        @Override // com.xunmeng.pinduoduo.social.common.side.SideBarIndex.IBarIndex
        public int getFirstPos() {
            return this.firstPos;
        }

        public String getHints() {
            return this.hints;
        }

        public String getIconAfterTitle() {
            return this.iconAfterTitle;
        }

        public String getOnClickShowText() {
            return this.onClickShowText;
        }

        public int getSelected() {
            return this.selected;
        }

        public int hashCode() {
            return this.selected;
        }

        public boolean isPopupShowing() {
            return this.isPopupShowing;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface IBarIndex {
        int getFirstPos();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a implements IBarIndex {
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass();
        }

        @Override // com.xunmeng.pinduoduo.social.common.side.SideBarIndex.IBarIndex
        public int getFirstPos() {
            return -1;
        }

        public int hashCode() {
            return 0;
        }
    }
}
