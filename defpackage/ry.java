package defpackage;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class ry {
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final qy b;
    public final nj4 c;

    public ry(nj4 nj4Var, nj4 nj4Var2, nj4 nj4Var3, nj4 nj4Var4, nj4 nj4Var5, nj4 nj4Var6, nj4 nj4Var7, nj4 nj4Var8) {
        this.b = new qy(nj4Var2, nj4Var3, nj4Var4, nj4Var5, nj4Var6, nj4Var8, nj4Var7);
        this.c = nj4Var;
    }

    public final j8e a(o10 o10Var) {
        oy hpaVar;
        oy ic5Var;
        p10 p10Var = new p10();
        p10Var.a(o10Var);
        jj7 jj7VarC = p10Var.c();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < jj7VarC.v(); i++) {
            o10 o10VarU = jj7VarC.u(i);
            String str = o10VarU.q;
            oy oyVar = (oy) this.a.get(str);
            if (oyVar == null || oyVar.b) {
                qy qyVar = this.b;
                qyVar.getClass();
                j10 j10Var = o10VarU.a;
                int i2 = j10Var == null ? -1 : py.$EnumSwitchMapping$0[j10Var.ordinal()];
                nj4 nj4Var = qyVar.b;
                if (i2 != 1) {
                    k77[] k77VarArr = qy.h;
                    if (i2 != 2) {
                        if (i2 == 3) {
                            k77 k77Var = k77VarArr[0];
                            pk pkVar = (pk) qyVar.c.get();
                            k77 k77Var2 = k77VarArr[2];
                            jc5 jc5Var = (jc5) qyVar.e.get();
                            k77 k77Var3 = k77VarArr[3];
                            ic5Var = new ic5(o10VarU, pkVar, jc5Var, (tt0) qyVar.f.get());
                        } else if (i2 == 4) {
                            k77 k77Var4 = k77VarArr[2];
                            jc5 jc5Var2 = (jc5) qyVar.e.get();
                            k77 k77Var5 = k77VarArr[3];
                            ic5Var = new z10(o10VarU, jc5Var2, (tt0) qyVar.f.get());
                        } else if (i2 != 5) {
                            hpaVar = null;
                        } else {
                            r7e r7eVar = new r7e(new nl1(29, qyVar.a));
                            r7e r7eVar2 = new r7e(new nl1(29, nj4Var));
                            k77 k77Var6 = k77VarArr[4];
                            ic5Var = new ssd(o10VarU, r7eVar, r7eVar2, (bf5) qyVar.g.get());
                        }
                        hpaVar = ic5Var;
                    } else {
                        k77 k77Var7 = k77VarArr[0];
                        pk pkVar2 = (pk) qyVar.c.get();
                        k77 k77Var8 = k77VarArr[1];
                        f03 f03Var = (f03) qyVar.d.get();
                        k77 k77Var9 = k77VarArr[2];
                        jc5 jc5Var3 = (jc5) qyVar.e.get();
                        k77 k77Var10 = k77VarArr[3];
                        hpaVar = new r1f(o10VarU, pkVar2, f03Var, jc5Var3, (tt0) qyVar.f.get());
                    }
                } else {
                    hpaVar = new hpa(o10VarU, new r7e(new nl1(29, nj4Var)));
                }
                if (hpaVar != null) {
                    this.a.put(str, hpaVar);
                    arrayList2.add(hpaVar);
                    arrayList.add(str);
                }
            } else {
                arrayList2.add(oyVar);
                arrayList.add(str);
            }
        }
        return new j8e(this.c, arrayList2, arrayList);
    }
}
