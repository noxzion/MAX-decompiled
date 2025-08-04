package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class cs0 {
    public final mxa a;
    public final te b;
    public final ii5 c;
    public final gg d;
    public final int e;
    public final ConcurrentHashMap f;
    public volatile int g;
    public volatile boolean h;
    public final ii5 i;
    public int j;
    public Map k;
    public Set l;

    public cs0(mxa mxaVar, te teVar, ii5 ii5Var, gg ggVar, int i) {
        this.a = mxaVar;
        this.b = teVar;
        this.c = ii5Var;
        this.d = ggVar;
        int iD = (d(ggVar) * i) / 1000;
        iD = iD < 1 ? 1 : iD;
        this.e = iD;
        this.f = new ConcurrentHashMap();
        this.i = new ii5(ggVar.c(), 5);
        this.j = -1;
        this.k = iw4.a;
        this.l = qw4.a;
        a(d(ggVar));
        this.g = (int) (iD * 0.5f);
    }

    public static int d(gg ggVar) {
        return (int) gwf.h(TimeUnit.SECONDS.toMillis(1L) / (ggVar.i() / ggVar.c()), 1L);
    }

    public final void a(int i) {
        gg ggVar = this.d;
        int i2 = ggVar.i();
        int I = ggVar.I();
        if (I < 1) {
            I = 1;
        }
        int i3 = i2 * I;
        int iC = ggVar.c();
        int iD = d(ggVar);
        if (i > iD) {
            i = iD;
        }
        ii5 ii5Var = this.c;
        ii5Var.getClass();
        int i4 = i >= 1 ? i : 1;
        int i5 = ii5Var.b;
        if (i4 > i5) {
            i4 = i5;
        }
        float fG = gwf.g((i3 / 1000.0f) * i4, 0.0f);
        float f = iC;
        if (fG > f) {
            fG = f;
        }
        float f2 = f / fG;
        int i6 = 0;
        fz6 fz6VarS = gwf.S(0, iC);
        int iS = ju7.S(q23.H(fz6VarS, 10));
        if (iS < 16) {
            iS = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
        Iterator it = fz6VarS.iterator();
        while (true) {
            ez6 ez6Var = (ez6) it;
            if (!ez6Var.c) {
                this.k = linkedHashMap;
                this.l = o23.w0(linkedHashMap.values());
                return;
            } else {
                Object next = ez6Var.next();
                int iIntValue = ((Number) next).intValue();
                if (((int) (iIntValue % f2)) == 0) {
                    i6 = iIntValue;
                }
                linkedHashMap.put(next, Integer.valueOf(i6));
            }
        }
    }

    public final xf b(int i) {
        xf xfVar;
        ii5 ii5Var = this.i;
        Iterator it = new fz6(0, ii5Var.b, 1).iterator();
        do {
            xfVar = null;
            if (!((ez6) it).c) {
                break;
            }
            int iA = ii5Var.a(i - ((ez6) it).a());
            bs0 bs0Var = (bs0) this.f.get(Integer.valueOf(iA));
            if (bs0Var != null) {
                if (bs0Var.b || !bs0Var.a.m0()) {
                    bs0Var = null;
                }
                if (bs0Var != null) {
                    xfVar = new xf(iA, (t54) bs0Var.a);
                }
            }
        } while (xfVar == null);
        return xfVar;
    }

    public final gz5 c(int i) {
        xf xfVarB = b(i);
        if (xfVarB == null) {
            return new gz5(3, null);
        }
        e13 e13VarClone = xfVarB.b.clone();
        this.j = xfVarB.a;
        return new gz5(2, e13VarClone);
    }

    public final void e(int i, int i2) {
        if (this.h) {
            return;
        }
        this.h = true;
        ExecutorService executorService = jg.a;
        jg.a.execute(new as0(this, i, i2, 0));
    }

    public final void f(int i, e13 e13Var) {
        e13 e13Var2;
        e13 e13VarN;
        xf xfVarB = b(i);
        te teVar = this.b;
        if (xfVarB != null && (e13Var2 = xfVarB.b) != null && (e13VarN = e13Var2.n()) != null) {
            try {
                int i2 = xfVarB.a;
                if (i2 < i) {
                    Bitmap bitmap = (Bitmap) e13VarN.e0();
                    if (e13Var.m0() && !e13Var.e0().equals(bitmap)) {
                        Canvas canvas = new Canvas((Bitmap) e13Var.e0());
                        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    }
                    Iterator it = new fz6(i2 + 1, i, 1).iterator();
                    while (((ez6) it).c) {
                        teVar.d((Bitmap) e13Var.e0(), ((ez6) it).a());
                    }
                    urd.l(e13VarN, null);
                    return;
                }
                urd.l(e13VarN, null);
            } finally {
            }
        }
        if (e13Var.m0()) {
            new Canvas((Bitmap) e13Var.e0()).drawColor(0, PorterDuff.Mode.CLEAR);
        }
        Iterator it2 = new fz6(0, i, 1).iterator();
        while (((ez6) it2).c) {
            teVar.d((Bitmap) e13Var.e0(), ((ez6) it2).a());
        }
    }
}
