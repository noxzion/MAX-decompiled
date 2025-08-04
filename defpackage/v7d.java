package defpackage;

/* loaded from: classes2.dex */
public final class v7d extends h05 {
    public final String a;
    public final mge b;

    public v7d(String str, hge hgeVar) {
        this.a = str;
        this.b = hgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v7d)) {
            return false;
        }
        v7d v7dVar = (v7d) obj;
        return hhd.f(this.a, v7dVar.a) && hhd.f(this.b, v7dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CopyToClipboard(textToCopy=" + this.a + ", snackbarTitle=" + this.b + ")";
    }
}
