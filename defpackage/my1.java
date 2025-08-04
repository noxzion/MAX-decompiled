package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final /* synthetic */ class my1 implements i4f {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ my1(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.i4f
    public final void run() throws GlUtil$GlException {
        switch (this.a) {
            case 0:
                ((o96) ((w4g) this.b).b).b((p96) this.c);
                return;
            case 1:
                y65 y65Var = (y65) this.b;
                y65Var.C0 = 0;
                y65Var.X = (u65) ((o96) this.c);
                return;
            case 2:
                tg5 tg5Var = (tg5) this.b;
                p4e p4eVar = (p4e) this.c;
                synchronized (tg5Var) {
                    try {
                        if (tg5Var.p != null) {
                            return;
                        }
                        if (oze.a(tg5Var.D, p4eVar)) {
                            return;
                        }
                        p4e p4eVar2 = tg5Var.D;
                        if (p4eVar2 != null && (p4eVar == null || !p4eVar2.a.equals(p4eVar.a))) {
                            tg5Var.i();
                        }
                        p4e p4eVar3 = tg5Var.D;
                        tg5Var.C = (p4eVar3 != null && p4eVar != null && p4eVar3.b == p4eVar.b && p4eVar3.c == p4eVar.c && p4eVar3.d == p4eVar.d) ? false : true;
                        tg5Var.D = p4eVar;
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 3:
                ope opeVar = (ope) this.b;
                opeVar.getClass();
                Pair pair = (Pair) this.c;
                ((o96) opeVar.X).a((h96) opeVar.o, (p96) pair.first, ((Long) pair.second).longValue());
                return;
            case 4:
                la9 la9Var = ((xee) this.b).X;
                la9Var.getClass();
                int i = ((p96) this.c).a;
                gt0.n();
                pqe pqeVar = la9Var.a;
                SparseArray sparseArray = pqeVar.B0;
                oyb.k(oze.l(sparseArray, i));
                na9 na9Var = (na9) sparseArray.get(i);
                na9Var.a.d(na9Var.b);
                sparseArray.remove(i);
                pqeVar.b();
                return;
            default:
                ew0 ew0Var = (ew0) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                synchronized (ew0Var.Z) {
                    ew0Var.Y = false;
                }
                countDownLatch.countDown();
                return;
        }
    }
}
