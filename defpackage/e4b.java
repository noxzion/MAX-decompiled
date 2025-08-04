package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class e4b {
    public static final e4b f = new e4b();
    public vn1 b;
    public hv1 d;
    public final Object a = new Object();
    public final uwb c = new uwb(2);
    public final HashMap e = new HashMap();

    public static final ht1 a(e4b e4bVar, wu1 wu1Var) {
        e4bVar.getClass();
        Iterator it = wu1Var.a.iterator();
        while (it.hasNext()) {
            o90 o90Var = zt1.a;
            if (!hhd.f(o90Var, o90Var)) {
                synchronized (r55.a) {
                }
            }
        }
        return it1.a;
    }

    public static final void b(e4b e4bVar, int i) {
        hv1 hv1Var = e4bVar.d;
        if (hv1Var == null) {
            return;
        }
        zd2 zd2Var = hv1Var.f;
        if (zd2Var == null) {
            throw new IllegalStateException("CameraX not initialized yet.");
        }
        ope opeVar = (ope) zd2Var.c;
        if (i != opeVar.b) {
            Iterator it = ((ArrayList) opeVar.o).iterator();
            while (it.hasNext()) {
                bv1 bv1Var = (bv1) it.next();
                int i2 = opeVar.b;
                synchronized (bv1Var.b) {
                    boolean z = true;
                    bv1Var.c = i == 2 ? 2 : 1;
                    boolean z2 = i2 != 2 && i == 2;
                    if (i2 != 2 || i == 2) {
                        z = false;
                    }
                    if (z2 || z) {
                        bv1Var.b();
                    }
                }
            }
        }
        if (opeVar.b == 2 && i != 2) {
            ((ArrayList) opeVar.Y).clear();
        }
        opeVar.b = i;
    }

    public final qb7 c(nc7 nc7Var, wu1 wu1Var, jg8 jg8Var) {
        int i;
        Trace.beginSection(am7.C("CX:bindToLifecycle-UseCaseGroup"));
        try {
            hv1 hv1Var = this.d;
            if (hv1Var == null) {
                i = 0;
            } else {
                zd2 zd2Var = hv1Var.f;
                if (zd2Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                i = ((ope) zd2Var.c).b;
            }
            if (i == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first.");
            }
            b(this, 1);
            ybf ybfVar = (ybf) jg8Var.c;
            List list = (List) jg8Var.o;
            mye[] myeVarArr = (mye[]) ((List) jg8Var.b).toArray(new mye[0]);
            return d(nc7Var, wu1Var, ybfVar, list, (mye[]) Arrays.copyOf(myeVarArr, myeVarArr.length));
        } finally {
            Trace.endSection();
        }
    }

    public final qb7 d(nc7 nc7Var, wu1 wu1Var, ybf ybfVar, List list, mye... myeVarArr) {
        qb7 qb7VarJ;
        Collection<qb7> collectionUnmodifiableCollection;
        boolean zContains;
        Trace.beginSection(am7.C("CX:bindToLifecycle-internal"));
        try {
            gt0.i();
            hu1 hu1VarC = wu1Var.c(this.d.a.G());
            hu1VarC.o(true);
            fcc fccVarE = e(wu1Var);
            uwb uwbVar = this.c;
            w80 w80VarT = ev1.t(fccVarE, null);
            synchronized (uwbVar.b) {
                qb7VarJ = (qb7) ((HashMap) uwbVar.c).get(new v90(nc7Var, w80VarT));
            }
            uwb uwbVar2 = this.c;
            synchronized (uwbVar2.b) {
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(((HashMap) uwbVar2.c).values());
            }
            Iterator it = cs.X(myeVarArr).iterator();
            while (it.hasNext()) {
                mye myeVar = (mye) it.next();
                for (qb7 qb7Var : collectionUnmodifiableCollection) {
                    synchronized (qb7Var.a) {
                        zContains = ((ArrayList) qb7Var.c.w()).contains(myeVar);
                    }
                    if (zContains && !qb7Var.equals(qb7VarJ)) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{myeVar}, 1)));
                    }
                }
            }
            if (qb7VarJ == null) {
                uwb uwbVar3 = this.c;
                hv1 hv1Var = this.d;
                zd2 zd2Var = hv1Var.f;
                if (zd2Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                ope opeVar = (ope) zd2Var.c;
                mn mnVar = hv1Var.g;
                if (mnVar == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                ls1 ls1Var = hv1Var.h;
                if (ls1Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                qb7VarJ = uwbVar3.j(nc7Var, new ev1(hu1VarC, null, fccVarE, null, opeVar, mnVar, ls1Var));
            }
            qb7 qb7Var2 = qb7VarJ;
            if (myeVarArr.length != 0) {
                uwb uwbVar4 = this.c;
                List listB = p23.B(Arrays.copyOf(myeVarArr, myeVarArr.length));
                zd2 zd2Var2 = this.d.f;
                if (zd2Var2 == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                uwbVar4.h(qb7Var2, ybfVar, list, listB, (ope) zd2Var2.c);
            }
            return qb7Var2;
        } finally {
            Trace.endSection();
        }
    }

    public final fcc e(wu1 wu1Var) {
        Object fccVar;
        Trace.beginSection(am7.C("CX:getCameraInfo"));
        try {
            fu1 fu1VarP = wu1Var.c(this.d.a.G()).p();
            ht1 ht1VarA = a(this, wu1Var);
            w80 w80Var = new w80(fu1VarP.d(), ht1VarA.a);
            synchronized (this.a) {
                fccVar = this.e.get(w80Var);
                if (fccVar == null) {
                    fccVar = new fcc(fu1VarP, ht1VarA);
                    this.e.put(w80Var, fccVar);
                }
            }
            return (fcc) fccVar;
        } finally {
            Trace.endSection();
        }
    }

    public final void f() {
        Trace.beginSection(am7.C("CX:unbindAll"));
        try {
            gt0.i();
            b(this, 0);
            this.c.r();
        } finally {
            Trace.endSection();
        }
    }
}
