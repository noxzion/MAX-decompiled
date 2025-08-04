package defpackage;

/* loaded from: classes2.dex */
public final class umf {
    public final String a;
    public final stf b;

    public umf(String str, stf stfVar) {
        this.a = str;
        this.b = stfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof umf)) {
            return false;
        }
        umf umfVar = (umf) obj;
        return hhd.f(this.a, umfVar.a) && hhd.f(this.b, umfVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        stf stfVar = this.b;
        return iHashCode + (stfVar == null ? 0 : stfVar.hashCode());
    }

    public final String toString() {
        return "AuthBiometry(title=" + this.a + ", cryptoObject=" + this.b + ")";
    }
}
