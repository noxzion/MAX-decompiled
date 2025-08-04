package defpackage;

/* loaded from: classes2.dex */
public final class udb extends t81 {
    public final long b;
    public final r6b c;
    public final boolean d;
    public final String e;

    public udb(long j, r6b r6bVar, boolean z, String str) {
        super(11);
        this.b = j;
        this.c = r6bVar;
        this.d = z;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof udb)) {
            return false;
        }
        udb udbVar = (udb) obj;
        return this.b == udbVar.b && this.c == udbVar.c && this.d == udbVar.d && hhd.f(this.e, udbVar.e);
    }

    public final int hashCode() {
        int iF = th2.f((this.c.hashCode() + (Long.hashCode(this.b) * 31)) * 31, 31, this.d);
        String str = this.e;
        return iF + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "OpenCall(id=" + this.b + ", type=" + this.c + ", isVideo=" + this.d + ", joinLink=" + this.e + ")";
    }
}
