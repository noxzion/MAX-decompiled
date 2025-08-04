package defpackage;

import android.opengl.GLES30;
import android.util.Pair;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public final /* synthetic */ class fc4 implements i4f {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fc4(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }

    @Override // defpackage.i4f
    public final void run() throws GlUtil$GlException {
        switch (this.a) {
            case 0:
                jc4 jc4Var = (jc4) this.c;
                long j = this.b;
                synchronized (jc4Var) {
                    while (jc4Var.i.f() < jc4Var.i.b && jc4Var.j.f() <= j) {
                        try {
                            bq0 bq0Var = jc4Var.i;
                            ArrayDeque arrayDeque = (ArrayDeque) bq0Var.e;
                            oyb.k(!arrayDeque.isEmpty());
                            ((ArrayDeque) bq0Var.d).add((p96) arrayDeque.remove());
                            jc4Var.j.h();
                            GLES30.glDeleteSync(jc4Var.k.h());
                            gt0.g();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    jc4Var.b();
                }
                return;
            case 1:
                rc4 rc4Var = (rc4) this.c;
                tg5 tg5Var = rc4Var.i;
                if (tg5Var.p != null) {
                    return;
                }
                oyb.k(!tg5Var.r);
                ConcurrentLinkedQueue concurrentLinkedQueue = tg5Var.l;
                Pair pair = (Pair) concurrentLinkedQueue.remove();
                tg5Var.k(rc4Var.b, (p96) pair.first, ((Long) pair.second).longValue(), this.b);
                if (concurrentLinkedQueue.isEmpty() && tg5Var.x) {
                    nc4 nc4Var = tg5Var.A;
                    nc4Var.getClass();
                    nc4Var.a();
                    tg5Var.x = false;
                    return;
                }
                return;
            default:
                tg5 tg5Var2 = (tg5) this.c;
                oyb.k(tg5Var2.p != null);
                while (true) {
                    bq0 bq0Var2 = tg5Var2.m;
                    if (bq0Var2.f() >= bq0Var2.b) {
                        return;
                    }
                    xx xxVar = tg5Var2.n;
                    if (xxVar.f() > this.b) {
                        return;
                    }
                    ArrayDeque arrayDeque2 = (ArrayDeque) bq0Var2.e;
                    oyb.k(!arrayDeque2.isEmpty());
                    ((ArrayDeque) bq0Var2.d).add((p96) arrayDeque2.remove());
                    xxVar.h();
                    GLES30.glDeleteSync(tg5Var2.o.h());
                    gt0.g();
                    tg5Var2.y.i();
                }
        }
    }
}
