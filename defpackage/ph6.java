package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class ph6 extends vh0 {
    public final List X;
    public final long Y;

    public ph6(long j, List list) {
        super(0L, list.size() - 1, 1);
        this.Y = j;
        this.X = list;
    }

    @Override // defpackage.z18, defpackage.a28
    public final long a() {
        c();
        return this.Y + ((ki6) this.X.get((int) this.o)).X;
    }

    @Override // defpackage.z18, defpackage.a28
    public final long b() {
        c();
        ki6 ki6Var = (ki6) this.X.get((int) this.o);
        return this.Y + ki6Var.X + ki6Var.c;
    }
}
