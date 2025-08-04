package defpackage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ewe {
    public final zxe a;
    public final nce b;
    public final lce c;
    public final f03 d;
    public final pk e;
    public final qmc f;
    public final zpe g;
    public final ConcurrentHashMap h = new ConcurrentHashMap();
    public final zef i = new zef();

    public ewe(zxe zxeVar, lce lceVar, nce nceVar, zpe zpeVar, f03 f03Var, pk pkVar, qmc qmcVar) {
        this.a = zxeVar;
        this.c = lceVar;
        this.b = nceVar;
        this.g = zpeVar;
        this.d = f03Var;
        this.e = pkVar;
        this.f = qmcVar;
    }

    public final synchronized ms9 a(fwe fweVar) {
        for (Map.Entry entry : this.h.entrySet()) {
            if (((fwe) entry.getKey()).equals(fweVar)) {
                return (ms9) entry.getValue();
            }
        }
        return null;
    }

    public final void b(wve wveVar) {
        udd.p("ewe", "putUploadInRepository: started, upload=%s", wveVar);
        iu7.a0(this.a.a(wveVar).l(), z3d.j, new bwe(wveVar, 0), new f5(20, wveVar));
    }

    public final synchronized void c(fwe fweVar) {
        udd.q("ewe", "removeFromUploadObsCache: data=" + fweVar);
        this.h.remove(fweVar);
    }

    public final void d(fwe fweVar) {
        udd.p("ewe", "removeUploadFromRepository: started, data=%s", fweVar);
        iu7.a0(this.a.c(fweVar).l(), z3d.j, new dwe(fweVar, 0), new zve(fweVar, 1));
    }

    public final synchronized ms9 e(fwe fweVar) {
        int i = 6;
        int i2 = 2;
        int i3 = 1;
        synchronized (this) {
            ms9 ms9VarA = a(fweVar);
            if (ms9VarA != null) {
                udd.q("ewe", "upload: has upload for " + fweVar);
                return ms9VarA;
            }
            udd.p("ewe", "upload: %s", fweVar);
            lx7 lx7Var = new lx7(new o73(new jx7(new mv9(1, new dwe(fweVar, i3)), 2, new yve(this, i)), i3, new mv9(2, new m5(17, fweVar))), new yve(this, 7), 3);
            this.b.getClass();
            au9 au9Var = new au9(lx7Var, new kce(4), 6);
            joc jocVar = new joc(this, 11, fweVar);
            gf6 gf6Var = z3d.j;
            z26 z26Var = z3d.i;
            ts9 ts9Var = new ts9(new ts9(new kt9(au9Var, gf6Var, jocVar, z26Var), gf6Var, new ace(this, 5, fweVar), i2), new yve(this, 8), z26Var, i2);
            fja.D(1, "bufferSize");
            gf6 gf6Var2 = new gf6(14);
            AtomicReference atomicReference = new AtomicReference();
            ov9 ov9VarR = new uu9(new dv9(new av9(atomicReference, gf6Var2), ts9Var, atomicReference, gf6Var2)).r(this.f);
            synchronized (this) {
                this.h.put(fweVar, ov9VarR);
            }
            return ov9VarR;
        }
    }
}
