package defpackage;

/* loaded from: classes.dex */
public final class ew9 extends qr4 {
    public final qr4 Y;
    public final float Z;

    public ew9(bv7 bv7Var, float f) {
        super(0);
        this.Y = bv7Var;
        this.Z = f;
    }

    @Override // defpackage.qr4
    public final boolean o() {
        return this.Y.o();
    }

    @Override // defpackage.qr4
    public final void q(float f, float f2, float f3, nad nadVar) {
        this.Y.q(f, f2 - this.Z, f3, nadVar);
    }
}
