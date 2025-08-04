package defpackage;

/* loaded from: classes.dex */
public final class rxb {
    public final int a;
    public final oxb b;
    public final CharSequence c;
    public final boolean d;

    public rxb(int i, oxb oxbVar, CharSequence charSequence, boolean z) {
        this.a = i;
        this.b = oxbVar;
        this.c = charSequence;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rxb)) {
            return false;
        }
        rxb rxbVar = (rxb) obj;
        return this.a == rxbVar.a && this.b == rxbVar.b && hhd.f(this.c, rxbVar.c) && this.d == rxbVar.d;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31;
        CharSequence charSequence = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31);
    }

    public final String toString() {
        return "RateCallButtonData(id=" + this.a + ", size=" + this.b + ", text=" + ((Object) this.c) + ", isEnabled=" + this.d + ")";
    }
}
