package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class gt3 {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public gt3(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
    }

    public final ms9 a(ys8 ys8Var) {
        nv9 nv9VarR;
        ArrayList arrayListY;
        int i = 1;
        udd.p("gt3", "convertVideo: messageUpload = %s", ys8Var);
        int i2 = ys8Var.d;
        if (i2 != 2 && i2 != 9) {
            return ms9.m(ys8Var);
        }
        l7c l7cVar = new l7c();
        l7cVar.a = ys8Var;
        if (ys8Var.e == null) {
            xs8 xs8VarA = ys8Var.a();
            l10 l10Var = new l10(1);
            ys8 ys8Var2 = (ys8) l7cVar.a;
            qjb qjbVar = ((qpc) ((ip) this.a.getValue())).p().a;
            u98 u98Var = (u98) this.c.getValue();
            String str = ys8Var2.b;
            xh0 xh0Var = (xh0) u98Var;
            xh0Var.getClass();
            Object next = null;
            try {
                arrayListY = ete.y(Uri.parse(str), xh0Var.a, xh0Var);
            } catch (Throwable th) {
                udd.s("xh0", "getAvailableQualitiesForVideo: failed", th);
                arrayListY = null;
            }
            if (arrayListY != null) {
                Iterator it = arrayListY.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        qjb qjbVar2 = ((rjb) next).a;
                        do {
                            Object next2 = it.next();
                            qjb qjbVar3 = ((rjb) next2).a;
                            if (qjbVar2.compareTo(qjbVar3) > 0) {
                                next = next2;
                                qjbVar2 = qjbVar3;
                            }
                        } while (it.hasNext());
                    }
                }
                rjb rjbVar = (rjb) next;
                if (rjbVar != null) {
                    qjb qjbVar4 = rjbVar.a;
                    if (qjbVar4.compareTo(qjbVar) >= 0) {
                        qjbVar = qjbVar4;
                    }
                }
            }
            l10Var.a = qjbVar;
            xs8VarA.e = new f3f(l10Var);
            l7cVar.a = new ys8(xs8VarA);
        }
        Object obj = l7cVar.a;
        f3f f3fVar = ((ys8) obj).e;
        if (f3fVar == null) {
            return ms9.m(obj);
        }
        l10 l10Var2 = new l10(1);
        l10Var2.a = f3fVar.a;
        l10Var2.b = f3fVar.b;
        l10Var2.c = f3fVar.c;
        l10Var2.d = f3fVar.d;
        f3f f3fVar2 = new f3f(l10Var2);
        f2b f2bVar = new f2b(13);
        f2bVar.b = ((ys8) l7cVar.a).b;
        f2bVar.c = f3fVar2;
        a3f a3fVar = new a3f(f2bVar);
        j3f j3fVar = (j3f) this.b.getValue();
        synchronized (j3fVar) {
            udd.p("j3f", "convertVideo: %s", a3fVar);
            nv9VarR = (ms9) j3fVar.i.get(a3fVar);
            if (nv9VarR == null) {
                nx7 nx7Var = new nx7(new jx7(j3fVar.b.a(), 2, new g3f(a3fVar, 1)), new are(23), 1);
                are areVar = new are(21);
                gf6 gf6Var = z3d.j;
                z26 z26Var = z3d.i;
                Object jx7Var = new jx7(new xx7(new zx7(nx7Var, areVar, gf6Var, z26Var), new ox7(new rz3(j3fVar, 9, a3fVar))), 1, new i3f(j3fVar, 0));
                ts9 ts9Var = new ts9(new ts9(new kt9(jx7Var instanceof f36 ? ((f36) jx7Var).c() : new n73(i, jx7Var), gf6Var, new joc(j3fVar, 22, a3fVar), z26Var), gf6Var, new ace(j3fVar, 6, a3fVar), 2), new i3f(j3fVar, i), z26Var, 2);
                fja.D(1, "bufferSize");
                gf6 gf6Var2 = new gf6(14);
                AtomicReference atomicReference = new AtomicReference();
                nv9VarR = new uu9(new dv9(new av9(atomicReference, gf6Var2), ts9Var, atomicReference, gf6Var2)).r(j3fVar.f);
                j3fVar.i.put(a3fVar, nv9VarR);
            }
        }
        return new au9(new kt9(nv9VarR, g02.c, z3d.j, z3d.i), new mb1(7, l7cVar), 3);
    }
}
