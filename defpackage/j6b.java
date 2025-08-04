package defpackage;

/* loaded from: classes2.dex */
public final class j6b {
    public final long a;
    public final CharSequence b;
    public final mge c;
    public final String d;
    public final long e;
    public final CharSequence f;

    public j6b(long j, CharSequence charSequence, lge lgeVar, String str, long j2, CharSequence charSequence2) {
        this.a = j;
        this.b = charSequence;
        this.c = lgeVar;
        this.d = str;
        this.e = j2;
        this.f = charSequence2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j6b)) {
            return false;
        }
        j6b j6bVar = (j6b) obj;
        return this.a == j6bVar.a && hhd.f(this.b, j6bVar.b) && hhd.f(this.c, j6bVar.c) && hhd.f(this.d, j6bVar.d) && this.e == j6bVar.e && hhd.f(this.f, j6bVar.f);
    }

    public final int hashCode() {
        int iE = c3d.e(me4.f(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c);
        String str = this.d;
        return this.f.hashCode() + sxe.m(th2.f((iE + (str == null ? 0 : str.hashCode())) * 31, 31, false), 31, this.e);
    }

    public final String toString() {
        return "ProfileContactCellItem(id=" + this.a + ", title=" + ((Object) this.b) + ", subtitle=" + this.c + ", avatarUrl=" + this.d + ", isOnline=false, avatarSourceId=" + this.e + ", abbreviation=" + ((Object) this.f) + ")";
    }
}
