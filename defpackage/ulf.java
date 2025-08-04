package defpackage;

/* loaded from: classes2.dex */
public final class ulf implements wlf {
    public final String a;
    public final hnf b;

    public ulf(String str, hnf hnfVar) {
        this.a = str;
        this.b = hnfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ulf)) {
            return false;
        }
        ulf ulfVar = (ulf) obj;
        return hhd.f(this.a, ulfVar.a) && hhd.f(this.b, ulfVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        hnf hnfVar = this.b;
        return iHashCode + (hnfVar != null ? hnfVar.hashCode() : 0);
    }

    public final String toString() {
        return "ShowShareDialog(text=" + this.a + ", fileInfo=" + this.b + ")";
    }
}
