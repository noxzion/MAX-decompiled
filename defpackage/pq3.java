package defpackage;

/* loaded from: classes2.dex */
public final class pq3 {
    public final int a;
    public final mge b;
    public final Integer c;
    public final Integer d;
    public final Integer e;

    public /* synthetic */ pq3(int i, mge mgeVar, Integer num, Integer num2, int i2) {
        this(i, mgeVar, (Integer) null, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pq3)) {
            return false;
        }
        pq3 pq3Var = (pq3) obj;
        return this.a == pq3Var.a && hhd.f(this.b, pq3Var.b) && hhd.f(this.c, pq3Var.c) && hhd.f(this.d, pq3Var.d) && hhd.f(this.e, pq3Var.e);
    }

    public final int hashCode() {
        int iE = c3d.e(Integer.hashCode(this.a) * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.e;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "ContextMenuAction(id=" + this.a + ", text=" + this.b + ", textColor=" + this.c + ", icon=" + this.d + ", iconColor=" + this.e + ")";
    }

    public pq3(int i, mge mgeVar, Integer num, Integer num2, Integer num3) {
        this.a = i;
        this.b = mgeVar;
        this.c = num;
        this.d = num2;
        this.e = num3;
    }
}
