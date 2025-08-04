package defpackage;

/* loaded from: classes2.dex */
public final class zab extends abb {
    public final mge a;
    public final int b;

    public zab(int i, hge hgeVar) {
        this.a = hgeVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zab)) {
            return false;
        }
        zab zabVar = (zab) obj;
        return hhd.f(this.a, zabVar.a) && this.b == zabVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowSuccessSnackbar(title=" + this.a + ", icon=" + this.b + ")";
    }
}
