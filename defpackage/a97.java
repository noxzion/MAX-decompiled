package defpackage;

import android.text.SpannableStringBuilder;

/* loaded from: classes.dex */
public final class a97 {
    public static final a97 f = new a97(null, null, false, false, ize.o);
    public final le1 a;
    public final CharSequence b;
    public final boolean c;
    public final boolean d;
    public final ize e;

    public a97(le1 le1Var, SpannableStringBuilder spannableStringBuilder, boolean z, boolean z2, ize izeVar) {
        this.a = le1Var;
        this.b = spannableStringBuilder;
        this.c = z;
        this.d = z2;
        this.e = izeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a97)) {
            return false;
        }
        a97 a97Var = (a97) obj;
        return hhd.f(this.a, a97Var.a) && hhd.f(this.b, a97Var.b) && this.c == a97Var.c && this.d == a97Var.d && this.e == a97Var.e;
    }

    public final int hashCode() {
        le1 le1Var = this.a;
        int iHashCode = (le1Var == null ? 0 : le1Var.hashCode()) * 31;
        CharSequence charSequence = this.b;
        return this.e.hashCode() + th2.f(th2.f((iHashCode + (charSequence != null ? charSequence.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "LabelSpeakerState(participantId=" + this.a + ", title=" + ((Object) this.b) + ", isPinned=" + this.c + ", isTalking=" + this.d + ", action=" + this.e + ")";
    }
}
