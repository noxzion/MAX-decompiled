package defpackage;

/* loaded from: classes2.dex */
public final class yh8 implements pg7 {
    public final b7d X;
    public final long Y;
    public final int Z = s6a.a;
    public final int a;
    public final mge b;
    public final d7d c;
    public final Integer o;

    public yh8(int i, mge mgeVar, d7d d7dVar, Integer num, b7d b7dVar) {
        this.a = i;
        this.b = mgeVar;
        this.c = d7dVar;
        this.o = num;
        this.X = b7dVar;
        this.Y = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh8)) {
            return false;
        }
        yh8 yh8Var = (yh8) obj;
        return this.a == yh8Var.a && hhd.f(this.b, yh8Var.b) && this.c == yh8Var.c && hhd.f(this.o, yh8Var.o) && hhd.f(this.X, yh8Var.X);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.Y;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + c3d.e(Integer.hashCode(this.a) * 31, 31, this.b)) * 31;
        Integer num = this.o;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        b7d b7dVar = this.X;
        return iHashCode2 + (b7dVar != null ? b7dVar.hashCode() : 0);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.Z;
    }

    public final String toString() {
        return "MemberListActionItem(id=" + this.a + ", text=" + this.b + ", type=" + this.c + ", startIconRes=" + this.o + ", endViewType=" + this.X + ")";
    }
}
