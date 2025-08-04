package defpackage;

import android.R;
import android.content.res.ColorStateList;

/* loaded from: classes.dex */
public final class jw7 extends nn {
    public static final int y0 = kvb.Widget_MaterialComponents_CompoundButton_RadioButton;
    public static final int[][] z0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList w0;
    public boolean x0;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.w0 == null) {
            int iR = vx3.r(this, wlb.colorControlActivated);
            int iR2 = vx3.r(this, wlb.colorOnSurface);
            int iR3 = vx3.r(this, wlb.colorSurface);
            this.w0 = new ColorStateList(z0, new int[]{vx3.C(iR3, 1.0f, iR), vx3.C(iR3, 0.54f, iR2), vx3.C(iR3, 0.38f, iR2), vx3.C(iR3, 0.38f, iR2)});
        }
        return this.w0;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.x0 && l93.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.x0 = z;
        if (z) {
            l93.c(this, getMaterialThemeColorsTintList());
        } else {
            l93.c(this, null);
        }
    }
}
