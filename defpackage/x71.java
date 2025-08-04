package defpackage;

import android.text.SpannableString;

/* loaded from: classes.dex */
public final class x71 {
    public static final x71 c = new x71(null, y71.a);
    public final CharSequence a;
    public final y71 b;

    public x71(SpannableString spannableString, y71 y71Var) {
        this.a = spannableString;
        this.b = y71Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x71)) {
            return false;
        }
        x71 x71Var = (x71) obj;
        return hhd.f(this.a, x71Var.a) && this.b == x71Var.b;
    }

    public final int hashCode() {
        CharSequence charSequence = this.a;
        return this.b.hashCode() + ((charSequence == null ? 0 : charSequence.hashCode()) * 31);
    }

    public final String toString() {
        return "CallIndicatorState(title=" + ((Object) this.a) + ", indicatorState=" + this.b + ")";
    }
}
