package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class y62 implements pg7 {
    public final long X;
    public final List Y;
    public final mge a;
    public final mge b;
    public final String c;
    public final CharSequence o;
    public final int Z = a7a.e;
    public final long w0 = Integer.hashCode(a7a.d);

    public y62(mge mgeVar, hge hgeVar, String str, CharSequence charSequence, long j, List list) {
        this.a = mgeVar;
        this.b = hgeVar;
        this.c = str;
        this.o = charSequence;
        this.X = j;
        this.Y = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y62)) {
            return false;
        }
        y62 y62Var = (y62) obj;
        return hhd.f(this.a, y62Var.a) && hhd.f(this.b, y62Var.b) && hhd.f(this.c, y62Var.c) && hhd.f(this.o, y62Var.o) && this.X == y62Var.X && hhd.f(this.Y, y62Var.Y);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.w0;
    }

    public final int hashCode() {
        int iE = c3d.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        CharSequence charSequence = this.o;
        return this.Y.hashCode() + sxe.m((iHashCode + (charSequence != null ? charSequence.hashCode() : 0)) * 31, 31, this.X);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.Z;
    }

    public final String toString() {
        return "ChatDescriptionViewListItem(title=" + this.a + ", subtitle=" + this.b + ", avatarUrl=" + this.c + ", avatarPlaceholder=" + ((Object) this.o) + ", avatarPlaceholderId=" + this.X + ", descriptionList=" + this.Y + ")";
    }
}
