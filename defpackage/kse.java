package defpackage;

/* loaded from: classes.dex */
public final class kse {
    public final int a;
    public boolean b;
    public boolean c;
    public boolean d;
    public long e;
    public long f;
    public long g;
    public final Object h;
    public final Object i;

    public kse(int i) {
        switch (i) {
            case 1:
                this.a = 112800;
                this.h = new cke(0L);
                this.e = -9223372036854775807L;
                this.f = -9223372036854775807L;
                this.g = -9223372036854775807L;
                this.i = new ija();
                break;
            default:
                this.a = 112800;
                this.h = new bke(0L);
                this.e = -9223372036854775807L;
                this.f = -9223372036854775807L;
                this.g = -9223372036854775807L;
                this.i = new yze(3, false);
                break;
        }
    }

    public void a(q74 q74Var) {
        byte[] bArr = mze.f;
        yze yzeVar = (yze) this.i;
        yzeVar.getClass();
        yzeVar.F(bArr.length, bArr);
        this.b = true;
        q74Var.Y = 0;
    }

    public void b(r74 r74Var) {
        byte[] bArr = oze.f;
        ija ijaVar = (ija) this.i;
        ijaVar.getClass();
        ijaVar.E(bArr.length, bArr);
        this.b = true;
        r74Var.Y = 0;
    }
}
