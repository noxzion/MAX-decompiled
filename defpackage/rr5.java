package defpackage;

/* loaded from: classes.dex */
public final class rr5 implements pg7 {
    public final String X;
    public final qr5 Y;
    public final int Z;
    public final long a;
    public final CharSequence b;
    public final int c;
    public final CharSequence o;
    public final long w0;

    public rr5(long j, CharSequence charSequence, int i, CharSequence charSequence2, String str, qr5 qr5Var, int i2) {
        this.a = j;
        this.b = charSequence;
        this.c = i;
        this.o = charSequence2;
        this.X = str;
        this.Y = qr5Var;
        this.Z = i2;
        this.w0 = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr5)) {
            return false;
        }
        rr5 rr5Var = (rr5) obj;
        return this.a == rr5Var.a && hhd.f(this.b, rr5Var.b) && this.c == rr5Var.c && hhd.f(this.o, rr5Var.o) && hhd.f(this.X, rr5Var.X) && hhd.f(this.Y, rr5Var.Y) && this.Z == rr5Var.Z;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.w0;
    }

    public final int hashCode() {
        int iD = c3d.d(this.c, me4.f(this.b, Long.hashCode(this.a) * 31, 31), 31);
        CharSequence charSequence = this.o;
        int iHashCode = (iD + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        String str = this.X;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        qr5 qr5Var = this.Y;
        return Integer.hashCode(this.Z) + ((iHashCode2 + (qr5Var != null ? qr5Var.hashCode() : 0)) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.Z;
    }

    public final String toString() {
        return "FolderWidgetItem(id=" + this.a + ", name=" + ((Object) this.b) + ", backgroundColor=" + this.c + ", description=" + ((Object) this.o) + ", iconUrl=" + this.X + ", clickAction=" + this.Y + ", viewType=" + this.Z + ")";
    }
}
