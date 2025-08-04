package defpackage;

import android.graphics.drawable.GradientDrawable;

/* loaded from: classes2.dex */
public final class f7e {
    public final GradientDrawable a;
    public final GradientDrawable b;
    public final GradientDrawable c;
    public final GradientDrawable d;

    public f7e(GradientDrawable gradientDrawable, GradientDrawable gradientDrawable2, GradientDrawable gradientDrawable3, GradientDrawable gradientDrawable4) {
        this.a = gradientDrawable;
        this.b = gradientDrawable2;
        this.c = gradientDrawable3;
        this.d = gradientDrawable4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7e)) {
            return false;
        }
        f7e f7eVar = (f7e) obj;
        return hhd.f(this.a, f7eVar.a) && hhd.f(this.b, f7eVar.b) && hhd.f(this.c, f7eVar.c) && hhd.f(this.d, f7eVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "StateDrawable(enabledChecked=" + this.a + ", enabledUnchecked=" + this.b + ", disabledChecked=" + this.c + ", disabledUnchecked=" + this.d + ")";
    }
}
