package defpackage;

/* loaded from: classes2.dex */
public final class rw4 implements uw4 {
    public final String a;
    public final CharSequence b;
    public final long c;
    public final mge d;
    public final mge e;

    public rw4(String str, CharSequence charSequence, long j, hge hgeVar, hge hgeVar2) {
        this.a = str;
        this.b = charSequence;
        this.c = j;
        this.d = hgeVar;
        this.e = hgeVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rw4)) {
            return false;
        }
        rw4 rw4Var = (rw4) obj;
        return hhd.f(this.a, rw4Var.a) && hhd.f(this.b, rw4Var.b) && this.c == rw4Var.c && hhd.f(this.d, rw4Var.d) && hhd.f(this.e, rw4Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CharSequence charSequence = this.b;
        return this.e.hashCode() + c3d.e(sxe.m((iHashCode + (charSequence != null ? charSequence.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "EmptyBot(avatar=" + this.a + ", avatarPlaceholder=" + ((Object) this.b) + ", avatarPlaceholderId=" + this.c + ", title=" + this.d + ", subtitle=" + this.e + ")";
    }
}
