package defpackage;

import android.text.SpannableStringBuilder;

/* loaded from: classes.dex */
public final class n91 extends r91 {
    public final CharSequence a;
    public final String b;

    public n91(SpannableStringBuilder spannableStringBuilder, String str) {
        this.a = spannableStringBuilder;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n91)) {
            return false;
        }
        n91 n91Var = (n91) obj;
        return hhd.f(this.a, n91Var.a) && hhd.f(this.b, n91Var.b);
    }

    public final int hashCode() {
        CharSequence charSequence = this.a;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "Name(name=" + ((Object) this.a) + ", accessibility=" + this.b + ")";
    }
}
