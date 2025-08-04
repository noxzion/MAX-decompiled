package defpackage;

import java.util.Collections;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final /* synthetic */ class ace implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ace(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.j6
    public final void run() throws Throwable {
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                vl9 vl9Var = (vl9) ((szc) ((bce) obj2).i.getValue()).l.get();
                tl9 tl9Var = (tl9) obj;
                ((j2b) vl9Var.a()).a.k("user.draftsLastSync", Long.valueOf(tl9Var.X));
                if (!((j2b) vl9Var.a()).b.s()) {
                    udd.q(vl9.e, "onNotifDraft: Drafts sync disabled");
                    break;
                } else {
                    k77 k77Var = vl9.d[2];
                    ((ck4) vl9Var.c.get()).a(Long.valueOf(tl9Var.c), Long.valueOf(tl9Var.o), tl9Var.Y);
                    break;
                }
            case 1:
                sl9 sl9Var = (sl9) ((szc) ((bce) obj2).i.getValue()).a.get();
                sl9Var.getClass();
                StringBuilder sb = new StringBuilder("onNotifDebug, response = ");
                q14 q14Var = (q14) obj;
                sb.append(q14Var);
                udd.q(sl9.e, sb.toString());
                ii5 ii5Var = q14Var.c;
                if (!hhd.f(ii5Var, ii5.f)) {
                    if (hhd.f(ii5Var, ii5.g)) {
                        k77[] k77VarArr = sl9.d;
                        k77 k77Var2 = k77VarArr[0];
                        ((hz3) ((a04) sl9Var.b.get())).e.a();
                        k77 k77Var3 = k77VarArr[1];
                        ((voa) ((noa) sl9Var.c.get())).c();
                        break;
                    }
                } else {
                    ((r4a) sl9Var.a).c(new HandledException("onNotifDebug"), true);
                    break;
                }
                break;
            case 2:
                ep1 ep1Var = (ep1) ((so1) ((bce) obj2).n.getValue());
                xs7.E(ep1Var.a, ((n3a) ((pae) ep1Var.r.getValue())).c().getImmediate(), null, new ap1((df1) obj, ep1Var, null), 2);
                break;
            case 3:
                om9 om9Var = (om9) ((szc) ((bce) obj2).i.getValue()).g.get();
                om9Var.getClass();
                nm9 nm9Var = (nm9) obj;
                udd.p(om9.d, "onNotifMsgDeleteRange: %s", nm9Var);
                k77[] k77VarArr2 = om9.c;
                k77 k77Var4 = k77VarArr2[0];
                nj4 nj4Var = om9Var.a;
                ((t52) nj4Var.get()).c0(Collections.singletonList(nm9Var.c));
                k77 k77Var5 = k77VarArr2[0];
                i22 i22VarY = ((t52) nj4Var.get()).y(nm9Var.c.a);
                if (i22VarY != null) {
                    k77 k77Var6 = k77VarArr2[1];
                    ((to8) om9Var.b.get()).b(i22VarY.a, nm9Var.o, nm9Var.X);
                    k77 k77Var7 = k77VarArr2[0];
                    ((t52) nj4Var.get()).v(i22VarY.a);
                    break;
                }
                break;
            case 4:
                km9 km9Var = (km9) ((szc) ((bce) obj2).i.getValue()).n.get();
                km9Var.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder("got ");
                fm9 fm9Var = (fm9) obj;
                sb2.append(fm9Var);
                udd.q("km9", sb2.toString());
                xs7.E(km9Var.g, null, null, new im9(jCurrentTimeMillis, fm9Var, km9Var, null), 3);
                break;
            case 5:
                ewe eweVar = (ewe) obj2;
                eweVar.getClass();
                StringBuilder sb3 = new StringBuilder("onDisposeUpload: data=");
                fwe fweVar = (fwe) obj;
                sb3.append(fweVar);
                udd.n("ewe", sb3.toString());
                eweVar.c(fweVar);
                break;
            default:
                j3f j3fVar = (j3f) obj2;
                j3fVar.getClass();
                a3f a3fVar = (a3f) obj;
                udd.p("j3f", "onDispose: conversionData = %s", a3fVar);
                j3fVar.a(a3fVar);
                break;
        }
    }
}
