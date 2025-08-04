package defpackage;

/* loaded from: classes2.dex */
public final class rt8 {
    public final CharSequence a;
    public final Integer b;

    public rt8(CharSequence charSequence, Integer num) {
        this.a = charSequence;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rt8)) {
            return false;
        }
        rt8 rt8Var = (rt8) obj;
        return hhd.f(this.a, rt8Var.a) && hhd.f(this.b, rt8Var.b);
    }

    public final int hashCode() {
        CharSequence charSequence = this.a;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "InputTextData(inputText=" + ((Object) this.a) + ", inputCursorPosition=" + this.b + ")";
    }
}
