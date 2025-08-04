package defpackage;

/* loaded from: classes2.dex */
public final class yyb {
    public final zyb a;
    public final ryb b;

    public yyb(zyb zybVar, ryb rybVar) {
        this.a = zybVar;
        this.b = rybVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yyb)) {
            return false;
        }
        yyb yybVar = (yyb) obj;
        return this.a == yybVar.a && hhd.f(this.b, yybVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ReactionData(type=" + this.a + ", id=" + ((Object) this.b) + ")";
    }
}
