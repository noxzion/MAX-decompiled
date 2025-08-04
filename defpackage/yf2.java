package defpackage;

/* loaded from: classes.dex */
public final class yf2 {
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final xf2 d;

    public yf2(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, xf2 xf2Var) {
        this.a = charSequence;
        this.b = charSequence2;
        this.c = charSequence3;
        this.d = xf2Var;
    }

    public static yf2 a(yf2 yf2Var, xf2 xf2Var) {
        CharSequence charSequence = yf2Var.a;
        CharSequence charSequence2 = yf2Var.b;
        CharSequence charSequence3 = yf2Var.c;
        yf2Var.getClass();
        return new yf2(charSequence, charSequence2, charSequence3, xf2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yf2)) {
            return false;
        }
        yf2 yf2Var = (yf2) obj;
        return hhd.f(this.a, yf2Var.a) && hhd.f(this.b, yf2Var.b) && hhd.f(this.c, yf2Var.c) && hhd.f(this.d, yf2Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + me4.f(this.c, me4.f(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "InfoPanelState(author=" + ((Object) this.a) + ", dateText=" + ((Object) this.b) + ", captionText=" + ((Object) this.c) + ", frameState=" + this.d + ")";
    }
}
