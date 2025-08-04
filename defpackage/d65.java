package defpackage;

/* loaded from: classes2.dex */
public final class d65 extends lbe {
    public final Long c;
    public final String o;

    public d65(String str, Long l) {
        this.c = l;
        this.o = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d65)) {
            return false;
        }
        d65 d65Var = (d65) obj;
        return hhd.f(this.c, d65Var.c) && hhd.f(this.o, d65Var.o);
    }

    public final int hashCode() {
        Long l = this.c;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.o;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // defpackage.eae
    public final String toString() {
        return "Response(botId=" + this.c + ", startParams=" + this.o + ")";
    }
}
