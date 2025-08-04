package defpackage;

/* loaded from: classes.dex */
public final class tq5 implements pg7 {
    public final CharSequence X;
    public final boolean Y;
    public final int Z;
    public final long a;
    public final String b;
    public final CharSequence c;
    public final long o;

    public tq5(long j, String str, CharSequence charSequence, long j2, CharSequence charSequence2, boolean z, int i) {
        this.a = j;
        this.b = str;
        this.c = charSequence;
        this.o = j2;
        this.X = charSequence2;
        this.Y = z;
        this.Z = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tq5)) {
            return false;
        }
        tq5 tq5Var = (tq5) obj;
        return this.a == tq5Var.a && hhd.f(this.b, tq5Var.b) && hhd.f(this.c, tq5Var.c) && this.o == tq5Var.o && hhd.f(this.X, tq5Var.X) && this.Y == tq5Var.Y && this.Z == tq5Var.Z;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        return Integer.hashCode(this.Z) + th2.f(me4.f(this.X, sxe.m(me4.f(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.o), 31), 31, this.Y);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.Z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FolderMemberItem(itemId=");
        sb.append(this.a);
        sb.append(", avatarUrl=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append((Object) this.c);
        sb.append(", avatarSourceId=");
        sb.append(this.o);
        sb.append(", abbreviation=");
        sb.append((Object) this.X);
        sb.append(", isVerified=");
        sb.append(this.Y);
        sb.append(", viewType=");
        return wn6.j(sb, this.Z, ")");
    }
}
