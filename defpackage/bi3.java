package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class bi3 implements of3, kh7, nf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ bi3(int i, boolean z) {
        this.a = 1;
        this.b = i;
        this.c = z;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 0:
                gi3 gi3Var = (gi3) obj;
                int i = gi3Var.m;
                boolean z = this.c;
                int i2 = this.b;
                gi3Var.m = z ? i2 | i : (~i2) & i;
                break;
            default:
                ((qza) obj).H(this.b, this.c);
                break;
        }
    }

    @Override // defpackage.kh7
    public void invoke(Object obj) {
        ((gya) obj).i(this.b, this.c);
    }

    public /* synthetic */ bi3(boolean z) {
        this.a = 0;
        this.c = z;
        this.b = 1;
    }

    public /* synthetic */ bi3(boolean z, int i) {
        this.a = 2;
        this.c = z;
        this.b = i;
    }
}
