package defpackage;

/* loaded from: classes2.dex */
public final class o2c implements Comparable {
    public final i22 a;
    public final tf3 b;

    public o2c(i22 i22Var, tf3 tf3Var) {
        this.a = i22Var;
        this.b = tf3Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        o2c o2cVar = (o2c) obj;
        i22 i22Var = this.a;
        long j = i22Var != null ? i22Var.b.Y : this.b.a.c.r;
        i22 i22Var2 = o2cVar.a;
        return pfa.f(i22Var2 != null ? i22Var2.b.Y : o2cVar.b.a.c.r, j);
    }
}
