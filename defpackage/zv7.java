package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class zv7 {
    public final MaterialButton a;
    public ead b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public lw7 m;
    public boolean q;
    public RippleDrawable s;
    public int t;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean r = true;

    public zv7(MaterialButton materialButton, ead eadVar) {
        this.a = materialButton;
        this.b = eadVar;
    }

    public final pad a() {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.s.getNumberOfLayers() > 2 ? (pad) this.s.getDrawable(2) : (pad) this.s.getDrawable(1);
    }

    public final lw7 b(boolean z) {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (lw7) ((LayerDrawable) ((InsetDrawable) this.s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void c(ead eadVar) {
        this.b = eadVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(eadVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(eadVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(eadVar);
        }
    }

    public final void d(int i, int i2) {
        WeakHashMap weakHashMap = eaf.a;
        MaterialButton materialButton = this.a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    public final void e() {
        lw7 lw7Var = new lw7(this.b);
        MaterialButton materialButton = this.a;
        lw7Var.j(materialButton.getContext());
        um4.h(lw7Var, this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            um4.i(lw7Var, mode);
        }
        float f = this.h;
        ColorStateList colorStateList = this.k;
        lw7Var.a.k = f;
        lw7Var.invalidateSelf();
        lw7Var.n(colorStateList);
        lw7 lw7Var2 = new lw7(this.b);
        lw7Var2.setTint(0);
        float f2 = this.h;
        int iR = this.n ? vx3.r(materialButton, wlb.colorSurface) : 0;
        lw7Var2.a.k = f2;
        lw7Var2.invalidateSelf();
        lw7Var2.n(ColorStateList.valueOf(iR));
        lw7 lw7Var3 = new lw7(this.b);
        this.m = lw7Var3;
        um4.g(lw7Var3, -1);
        ColorStateList colorStateListValueOf = this.l;
        if (colorStateListValueOf == null) {
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateListValueOf, new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{lw7Var2, lw7Var}), this.c, this.e, this.d, this.f), this.m);
        this.s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        lw7 lw7VarB = b(false);
        if (lw7VarB != null) {
            lw7VarB.k(this.t);
            lw7VarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        lw7 lw7VarB = b(false);
        lw7 lw7VarB2 = b(true);
        if (lw7VarB != null) {
            float f = this.h;
            ColorStateList colorStateList = this.k;
            lw7VarB.a.k = f;
            lw7VarB.invalidateSelf();
            lw7VarB.n(colorStateList);
            if (lw7VarB2 != null) {
                float f2 = this.h;
                int iR = this.n ? vx3.r(this.a, wlb.colorSurface) : 0;
                lw7VarB2.a.k = f2;
                lw7VarB2.invalidateSelf();
                lw7VarB2.n(ColorStateList.valueOf(iR));
            }
        }
    }
}
