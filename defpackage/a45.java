package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class a45 implements lh7, kh7, nf3, of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ a45(int i, int i2, int i3) {
        this.a = i3;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.nf3, defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 3:
                ((qza) obj).L(this.b, this.c);
                break;
            case 4:
                ((qza) obj).t0(this.b, this.c);
                break;
            default:
                m00 m00Var = (m00) obj;
                boolean zK = ete.K(m00Var);
                if (m00Var.d != null || zK) {
                    int i = this.b;
                    int i2 = this.c;
                    if (!zK) {
                        k10 k10VarA = m00Var.c().a();
                        k10VarA.o = i;
                        k10VarA.p = i2;
                        m00Var.d = new n10(k10VarA);
                        break;
                    } else {
                        k10 k10VarA2 = m00Var.b().d.d.a();
                        k10VarA2.o = i;
                        k10VarA2.p = i2;
                        n10 n10Var = new n10(k10VarA2);
                        m00 m00VarJ = m00Var.b().d.j();
                        m00VarJ.d = n10Var;
                        o10 o10VarA = m00VarJ.a();
                        u00 u00VarA = m00Var.b().a();
                        u00VarA.e = o10VarA;
                        m00Var.r = new v00(u00VarA);
                        break;
                    }
                }
        }
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((hya) obj).m(this.b, this.c);
                break;
            case 1:
                ((gya) obj).m(this.b, this.c);
                break;
            default:
                ((hya) obj).m(this.b, this.c);
                break;
        }
    }
}
