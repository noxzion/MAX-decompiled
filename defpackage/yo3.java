package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class yo3 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yo3(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                return hrd.a((tf3) ((ap3) this.c).a.a.get(Long.valueOf(this.b)));
            case 1:
                if (((jba) obj) != jba.X) {
                    fgb fgbVar = (fgb) this.c;
                    h5b h5bVar = fgbVar.T0;
                    boolean z = h5bVar.p() && h5bVar.q();
                    luf lufVar = (luf) fgbVar.X.getValue();
                    long j = this.b;
                    lufVar.a(new f0d(j, z));
                    if (z) {
                        taf.o(fgbVar.F0, new vdb(j, fgbVar.b));
                    }
                }
                return jue.a;
            default:
                ((Long) obj).getClass();
                lyd lydVar = (lyd) this.c;
                int i = 0;
                for (Object obj2 : ((vxd) lydVar.x0.getValue()).b) {
                    int i2 = i + 1;
                    if (i < 0) {
                        p23.G();
                        throw null;
                    }
                    pg7 pg7Var = (pg7) obj2;
                    boolean z2 = pg7Var instanceof hud;
                    long j2 = this.b;
                    if ((z2 && ((hud) pg7Var).a == j2) || ((pg7Var instanceof ix1) && ((ix1) pg7Var).b.a == j2)) {
                        lydVar.A0.m(null, new uxd(j2, i, 0, 4));
                    }
                    i = i2;
                }
                return jue.a;
        }
    }
}
