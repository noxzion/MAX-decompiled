package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class ol0 {
    public final int a;
    public final CharSequence b;

    public ol0(int i, CharSequence charSequence) {
        this.a = i;
        this.b = charSequence;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ol0)) {
            return false;
        }
        ol0 ol0Var = (ol0) obj;
        if (this.a != ol0Var.a) {
            return false;
        }
        CharSequence charSequence = this.b;
        String string = charSequence != null ? charSequence.toString() : null;
        CharSequence charSequence2 = ol0Var.b;
        String string2 = charSequence2 != null ? charSequence2.toString() : null;
        return (string == null && string2 == null) || (string != null && string.equals(string2));
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.a);
        CharSequence charSequence = this.b;
        return Arrays.hashCode(new Object[]{numValueOf, charSequence != null ? charSequence.toString() : null});
    }
}
