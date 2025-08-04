package defpackage;

import android.util.Pair;
import androidx.work.impl.WorkDatabase;
import java.io.IOException;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class xe8 implements Runnable {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object o;

    public /* synthetic */ xe8(WorkDatabase workDatabase, ztf ztfVar, ztf ztfVar2, List list, String str, Set set, boolean z) {
        this.a = 3;
        this.o = workDatabase;
        this.X = ztfVar;
        this.Y = ztfVar2;
        this.Z = str;
        this.b = set;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                af8 af8Var = (af8) this.o;
                ((bf8) this.X).u(af8Var.b, (re8) af8Var.c, (xi7) this.Y, (i78) this.Z, (IOException) this.b, this.c);
                return;
            case 1:
                jn jnVar = (jn) this.o;
                ((cf8) this.X).g(jnVar.b, (se8) jnVar.c, (yi7) this.Y, (i78) this.Z, (IOException) this.b, this.c);
                return;
            case 2:
                g44 g44Var = (g44) ((pf8) ((otf) this.o).b).j;
                Pair pair = (Pair) this.X;
                g44Var.g(((Integer) pair.first).intValue(), (se8) pair.second, (yi7) this.Y, (i78) this.Z, (IOException) this.b, this.c);
                return;
            default:
                WorkDatabase workDatabase = (WorkDatabase) this.o;
                buf bufVarY = workDatabase.y();
                duf dufVarZ = workDatabase.z();
                ztf ztfVar = (ztf) this.Y;
                ztf ztfVarB = ztf.b((ztf) this.X, null, ztfVar.b, null, null, ztfVar.k, ztfVar.n, ztfVar.t + 1, 515069);
                aec aecVar = (aec) bufVarY.a;
                aecVar.b();
                aecVar.c();
                try {
                    ((f74) bufVarY.c).B(ztfVarB);
                    aecVar.r();
                    aecVar.l();
                    aec aecVar2 = (aec) dufVarZ.a;
                    aecVar2.b();
                    rtf rtfVar = (rtf) dufVarZ.c;
                    yz5 yz5VarF = rtfVar.f();
                    String str = (String) this.Z;
                    yz5VarF.f(1, str);
                    aecVar2.c();
                    try {
                        yz5VarF.n();
                        aecVar2.r();
                        aecVar2.l();
                        rtfVar.u(yz5VarF);
                        dufVarZ.s(str, (Set) this.b);
                        if (this.c) {
                            return;
                        }
                        bufVarY.n(-1L, str);
                        workDatabase.x().l(str);
                        return;
                    } catch (Throwable th) {
                        aecVar2.l();
                        rtfVar.u(yz5VarF);
                        throw th;
                    }
                } catch (Throwable th2) {
                    aecVar.l();
                    throw th2;
                }
        }
    }

    public /* synthetic */ xe8(Object obj, Object obj2, Object obj3, Object obj4, IOException iOException, boolean z, int i) {
        this.a = i;
        this.o = obj;
        this.X = obj2;
        this.Y = obj3;
        this.Z = obj4;
        this.b = iOException;
        this.c = z;
    }
}
