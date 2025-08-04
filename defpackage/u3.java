package defpackage;

/* loaded from: classes.dex */
public final class u3 implements ys4 {
    public final /* synthetic */ int a;
    public final wx1 b;
    public final ija c;
    public final String d;
    public final int e;
    public String f;
    public bpe g;
    public int h;
    public int i;
    public boolean j;
    public long k;
    public xu5 l;
    public int m;
    public long n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u3() {
        this(null, 0, 0);
        this.a = 0;
    }

    private final void b(boolean z) {
    }

    private final void c(boolean z) {
    }

    @Override // defpackage.ys4
    public final void a() {
        switch (this.a) {
            case 0:
                this.h = 0;
                this.i = 0;
                this.j = false;
                this.n = -9223372036854775807L;
                break;
            default:
                this.h = 0;
                this.i = 0;
                this.j = false;
                this.n = -9223372036854775807L;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03e6  */
    @Override // defpackage.ys4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(defpackage.ija r23) {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u3.f(ija):void");
    }

    @Override // defpackage.ys4
    public final void h(int i, long j) {
        switch (this.a) {
            case 0:
                this.n = j;
                break;
            default:
                this.n = j;
                break;
        }
    }

    @Override // defpackage.ys4
    public final void j(boolean z) {
        int i = this.a;
    }

    @Override // defpackage.ys4
    public final void k(i75 i75Var, pse pseVar) {
        switch (this.a) {
            case 0:
                pseVar.a();
                pseVar.b();
                this.f = pseVar.f;
                pseVar.b();
                this.g = i75Var.mo130B(pseVar.e, 1);
                break;
            default:
                pseVar.a();
                pseVar.b();
                this.f = pseVar.f;
                pseVar.b();
                this.g = i75Var.mo130B(pseVar.e, 1);
                break;
        }
    }

    public u3(String str, int i, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                wx1 wx1Var = new wx1(new byte[16], 16, 2, (byte) 0);
                this.b = wx1Var;
                this.c = new ija(wx1Var.b);
                this.h = 0;
                this.i = 0;
                this.j = false;
                this.n = -9223372036854775807L;
                this.d = str;
                this.e = i;
                break;
            default:
                wx1 wx1Var2 = new wx1(new byte[128], 128, 2, (byte) 0);
                this.b = wx1Var2;
                this.c = new ija(wx1Var2.b);
                this.h = 0;
                this.n = -9223372036854775807L;
                this.d = str;
                this.e = i;
                break;
        }
    }
}
