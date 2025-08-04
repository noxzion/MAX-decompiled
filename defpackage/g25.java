package defpackage;

/* loaded from: classes.dex */
public final class g25 implements pg7 {
    public final int X;
    public final boolean Y;
    public final boolean Z;
    public final String a;
    public final int b;
    public final long c;
    public final int o;
    public final long w0;

    public g25(String str, int i, int i2, long j, boolean z, boolean z2, int i3) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.o = i2;
        this.X = i3;
        this.Y = z;
        this.Z = z2;
        this.w0 = str.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g25)) {
            return false;
        }
        g25 g25Var = (g25) obj;
        return hhd.f(this.a, g25Var.a) && this.b == g25Var.b && this.c == g25Var.c && this.o == g25Var.o && this.X == g25Var.X && this.Y == g25Var.Y && this.Z == g25Var.Z;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.w0;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.Z) + th2.f(c3d.d(this.X, c3d.d(this.o, sxe.m(c3d.d(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31), 31), 31, this.Y);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExecutorState(name=");
        sb.append(this.a);
        sb.append(", numberOfIdleThreads=");
        sb.append(this.b);
        sb.append(", completedTasksCount=");
        sb.append(this.c);
        sb.append(", activeTasksCount=");
        sb.append(this.o);
        sb.append(", tasksInQueue=");
        sb.append(this.X);
        sb.append(", shutdown=");
        sb.append(this.Y);
        sb.append(", terminated=");
        return hr1.j(sb, this.Z, ")");
    }
}
