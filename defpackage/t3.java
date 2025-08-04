package defpackage;

/* loaded from: classes.dex */
public final class t3 implements xs4 {
    public final /* synthetic */ int a;
    public final wx1 b;
    public final yze c;
    public final String d;
    public String e;
    public ape f;
    public int g;
    public int h;
    public boolean i;
    public long j;
    public vu5 k;
    public int l;
    public long m;

    public t3(String str, int i) {
        this.a = i;
        switch (i) {
            case 1:
                byte[] bArr = new byte[16];
                this.b = new wx1(bArr, 16, 1, (byte) 0);
                this.c = new yze(bArr);
                this.g = 0;
                this.h = 0;
                this.i = false;
                this.m = -9223372036854775807L;
                this.d = str;
                break;
            default:
                byte[] bArr2 = new byte[128];
                this.b = new wx1(bArr2, 128, 1, (byte) 0);
                this.c = new yze(bArr2);
                this.g = 0;
                this.m = -9223372036854775807L;
                this.d = str;
                break;
        }
    }

    private final void b() {
    }

    private final void c() {
    }

    @Override // defpackage.xs4
    public final void a() {
        switch (this.a) {
            case 0:
                this.g = 0;
                this.h = 0;
                this.i = false;
                this.m = -9223372036854775807L;
                break;
            default:
                this.g = 0;
                this.h = 0;
                this.i = false;
                this.m = -9223372036854775807L;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03bb  */
    @Override // defpackage.xs4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(defpackage.yze r21) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t3.g(yze):void");
    }

    @Override // defpackage.xs4
    public final void h(int i, long j) {
        switch (this.a) {
            case 0:
                if (j != -9223372036854775807L) {
                    this.m = j;
                    break;
                }
                break;
            default:
                if (j != -9223372036854775807L) {
                    this.m = j;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xs4
    public final void i() {
        int i = this.a;
    }

    @Override // defpackage.xs4
    public final void l(h75 h75Var, pse pseVar) {
        switch (this.a) {
            case 0:
                pseVar.a();
                pseVar.b();
                this.e = pseVar.f;
                pseVar.b();
                this.f = h75Var.B(pseVar.e, 1);
                break;
            default:
                pseVar.a();
                pseVar.b();
                this.e = pseVar.f;
                pseVar.b();
                this.f = h75Var.B(pseVar.e, 1);
                break;
        }
    }
}
