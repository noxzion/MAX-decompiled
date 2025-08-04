package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class cr1 implements Runnable {
    public final /* synthetic */ pye X;
    public final /* synthetic */ va0 Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ int a;
    public final /* synthetic */ lr1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ c2d o;

    public /* synthetic */ cr1(lr1 lr1Var, String str, c2d c2dVar, pye pyeVar, va0 va0Var, List list, int i) {
        this.a = i;
        this.b = lr1Var;
        this.c = str;
        this.o = c2dVar;
        this.X = pyeVar;
        this.Y = va0Var;
        this.Z = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                lr1 lr1Var = this.b;
                String str = this.c;
                c2d c2dVar = this.o;
                pye pyeVar = this.X;
                va0 va0Var = this.Y;
                List list = this.Z;
                lr1Var.getClass();
                lr1Var.toString();
                lr1Var.a.N(str, c2dVar, pyeVar, va0Var, list);
                lr1Var.q();
                lr1Var.D();
                lr1Var.K();
                if (lr1Var.W0 == 9) {
                    lr1Var.B();
                    break;
                }
                break;
            case 1:
                lr1 lr1Var2 = this.b;
                lr1Var2.getClass();
                lr1Var2.toString();
                lr1Var2.a.N(this.c, this.o, this.X, this.Y, this.Z);
                lr1Var2.K();
                break;
            default:
                lr1 lr1Var3 = this.b;
                lr1Var3.getClass();
                lr1Var3.toString();
                LinkedHashMap linkedHashMap = (LinkedHashMap) lr1Var3.a.b;
                String str2 = this.c;
                nye nyeVar = (nye) linkedHashMap.get(str2);
                c2d c2dVar2 = this.o;
                pye pyeVar2 = this.X;
                va0 va0Var2 = this.Y;
                List list2 = this.Z;
                if (nyeVar == null) {
                    nyeVar = new nye(c2dVar2, pyeVar2, va0Var2, list2);
                    linkedHashMap.put(str2, nyeVar);
                }
                nyeVar.f = true;
                lr1Var3.a.N(str2, c2dVar2, pyeVar2, va0Var2, list2);
                lr1Var3.K();
                break;
        }
    }
}
