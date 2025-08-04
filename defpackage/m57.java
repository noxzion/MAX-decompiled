package defpackage;

/* loaded from: classes2.dex */
public final class m57 extends o57 {
    public final p57 d;

    public m57(p57 p57Var) {
        super("client", 1, p57Var);
        this.d = p57Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m57) && hhd.f(this.d, ((m57) obj).d);
    }

    public final int hashCode() {
        p57 p57Var = this.d;
        if (p57Var == null) {
            return 0;
        }
        return p57Var.hashCode();
    }

    @Override // defpackage.o57
    public final p57 l() {
        return this.d;
    }

    public final String toString() {
        return "ClientError(reason=" + this.d + ")";
    }
}
