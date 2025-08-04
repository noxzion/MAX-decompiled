package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class u50 implements Runnable {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long o;

    public /* synthetic */ u50(Object obj, Object obj2, long j, long j2, int i) {
        this.a = i;
        this.X = obj;
        this.b = obj2;
        this.c = j;
        this.o = j2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Object obj = this.b;
        Object obj2 = this.X;
        switch (this.a) {
            case 0:
                otf otfVar = (otf) obj2;
                otfVar.getClass();
                int i = mze.a;
                f44 f44Var = ((g45) otfVar.b).a.G0;
                fd fdVarP = f44Var.P();
                f44Var.Q(fdVarP, 1008, new no3(fdVarP, (String) obj, this.o, this.c));
                break;
            case 1:
                qe4 qe4Var = (qe4) obj2;
                qe4Var.getClass();
                int i2 = oze.a;
                g44 g44Var = ((h45) qe4Var.c).a.H0;
                gd gdVarI = g44Var.I();
                g44Var.J(gdVarI, 1008, new o34(gdVarI, (String) obj, this.o, this.c, 0));
                break;
            case 2:
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    ((nec) obj).f(this.c, this.o, (ym8) it.next(), false);
                }
                break;
            case 3:
                v4b v4bVar = (v4b) obj2;
                v4bVar.getClass();
                int i3 = oze.a;
                g44 g44Var2 = ((h45) v4bVar.c).a.H0;
                gd gdVarI2 = g44Var2.I();
                g44Var2.J(gdVarI2, 1016, new o34(gdVarI2, (String) obj, this.o, this.c, 2));
                break;
            default:
                d4b d4bVar = (d4b) obj2;
                d4bVar.getClass();
                int i4 = mze.a;
                f44 f44Var2 = ((g45) d4bVar.c).a.G0;
                fd fdVarP2 = f44Var2.P();
                f44Var2.Q(fdVarP2, 1016, new q52(fdVarP2, (String) obj, this.o, this.c));
                break;
        }
    }
}
