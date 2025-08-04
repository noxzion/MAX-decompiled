package defpackage;

import android.content.res.ColorStateList;

/* loaded from: classes2.dex */
public final class b9a extends nn implements mhe {
    public final void b(boolean z, pda pdaVar) {
        int i;
        if (z) {
            pdaVar.getIcon();
            i = -16745729;
        } else {
            i = pdaVar.h().j;
        }
        setButtonTintList(ColorStateList.valueOf(i));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        b(isChecked(), pdaVar);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        b(z, km4.y0.r(this));
    }
}
