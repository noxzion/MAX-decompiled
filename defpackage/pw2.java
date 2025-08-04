package defpackage;

import androidx.appcompat.widget.AppCompatCheckBox;

/* loaded from: classes.dex */
public final class pw2 extends AppCompatCheckBox {
    public int w0;

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        return super.getCompoundPaddingLeft() + this.w0;
    }

    public final int getPaddingBetweenCheckbox() {
        return this.w0;
    }

    public final void setPaddingBetweenCheckbox(int i) {
        this.w0 = i;
        invalidate();
        requestLayout();
    }
}
