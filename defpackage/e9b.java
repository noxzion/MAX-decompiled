package defpackage;

/* loaded from: classes2.dex */
public final class e9b extends t81 {
    public final mge b;
    public final Integer c;

    public e9b(mge mgeVar, Integer num) {
        super(9);
        this.b = mgeVar;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e9b)) {
            return false;
        }
        e9b e9bVar = (e9b) obj;
        return hhd.f(this.b, e9bVar.b) && hhd.f(this.c, e9bVar.c);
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
