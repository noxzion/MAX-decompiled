package defpackage;

/* loaded from: classes2.dex */
public final class vj3 extends lbe {
    public final uj3 c;

    public vj3(uj3 uj3Var) {
        this.c = uj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vj3) && hhd.f(this.c, ((vj3) obj).c);
    }

    public final int hashCode() {
        uj3 uj3Var = this.c;
        if (uj3Var == null) {
            return 0;
        }
        return uj3Var.hashCode();
    }

    @Override // defpackage.eae
    public final String toString() {
        return "CONTACT_INFO_BY_PHONE.Response(contact=" + String.valueOf(this.c) + ')';
    }
}
