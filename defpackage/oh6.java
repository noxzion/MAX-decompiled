package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class oh6 extends vh0 {
    public final List X;
    public final long Y;

    public oh6(long j, List list) {
        super(0L, list.size() - 1, 0);
        this.Y = j;
        this.X = list;
    }

    @Override // defpackage.z18, defpackage.a28
    public final long a() {
        c();
        return this.Y + ((ji6) this.X.get((int) this.o)).X;
    }

    @Override // defpackage.z18, defpackage.a28
    public final long b() {
        c();
        ji6 ji6Var = (ji6) this.X.get((int) this.o);
        return this.Y + ji6Var.X + ji6Var.c;
    }
}
