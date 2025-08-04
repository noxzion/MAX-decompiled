package defpackage;

/* loaded from: classes.dex */
public final class ib4 extends wb4 implements Comparable {
    public final int X;
    public final int Y;

    public ib4(int i, uoe uoeVar, int i2, nb4 nb4Var, int i3) {
        super(i, uoeVar, i2);
        this.X = qi0.o(i3, nb4Var.t0) ? 1 : 0;
        this.Y = this.o.b();
    }

    @Override // defpackage.wb4
    public final int a() {
        return this.X;
    }

    @Override // defpackage.wb4
    public final /* bridge */ /* synthetic */ boolean b(wb4 wb4Var) {
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.Y, ((ib4) obj).Y);
    }
}
