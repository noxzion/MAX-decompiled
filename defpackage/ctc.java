package defpackage;

/* loaded from: classes2.dex */
public final class ctc implements dtc {
    public final int X;
    public final o7d a;
    public final a34 b;
    public final int c;
    public final long o;

    public ctc(o7d o7dVar, a34 a34Var, int i, long j, int i2) {
        this.a = o7dVar;
        this.b = a34Var;
        this.c = i;
        this.o = j;
        this.X = i2;
    }

    @Override // defpackage.dtc
    public final int a() {
        return this.X;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.o;
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.c;
    }
}
