package defpackage;

/* loaded from: classes2.dex */
public final class t8d extends t81 {
    public final mge b;
    public final Integer c;

    public t8d(mge mgeVar, Integer num) {
        super(14);
        this.b = mgeVar;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t8d)) {
            return false;
        }
        t8d t8dVar = (t8d) obj;
        return hhd.f(this.b, t8dVar.b) && hhd.f(this.c, t8dVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        Integer num = this.c;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ShowSnackbar(title=" + this.b + ", icon=" + this.c + ")";
    }
}
