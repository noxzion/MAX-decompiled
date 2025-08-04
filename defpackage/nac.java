package defpackage;

/* loaded from: classes.dex */
public final class nac extends d8 {
    public final /* synthetic */ byte[] f;
    public final /* synthetic */ lg8 g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;

    public nac(byte[] bArr, lg8 lg8Var, int i, int i2) {
        super(3);
        this.f = bArr;
        this.g = lg8Var;
        this.h = i;
        this.i = i2;
    }

    @Override // defpackage.d8
    public final void J(zs0 zs0Var) {
        int i = this.h;
        zs0Var.b0(this.i, this.f, i);
    }

    @Override // defpackage.d8
    public final long h() {
        return this.h;
    }

    @Override // defpackage.d8
    public final lg8 i() {
        return this.g;
    }
}
