package defpackage;

import java.util.Arrays;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public abstract class p3 {
    public q3[] a;
    public int b;
    public int c;
    public e1e o;

    public final q3 e() {
        q3 q3VarH;
        e1e e1eVar;
        synchronized (this) {
            try {
                q3[] q3VarArrJ = this.a;
                if (q3VarArrJ == null) {
                    q3VarArrJ = j();
                    this.a = q3VarArrJ;
                } else if (this.b >= q3VarArrJ.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(q3VarArrJ, q3VarArrJ.length * 2);
                    this.a = (q3[]) objArrCopyOf;
                    q3VarArrJ = (q3[]) objArrCopyOf;
                }
                int i = this.c;
                do {
                    q3VarH = q3VarArrJ[i];
                    if (q3VarH == null) {
                        q3VarH = h();
                        q3VarArrJ[i] = q3VarH;
                    }
                    i++;
                    if (i >= q3VarArrJ.length) {
                        i = 0;
                    }
                } while (!q3VarH.a(this));
                this.c = i;
                this.b++;
                e1eVar = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (e1eVar != null) {
            e1eVar.y(1);
        }
        return q3VarH;
    }

    public abstract q3 h();

    public final zqd i() {
        e1e e1eVar;
        synchronized (this) {
            e1eVar = this.o;
            if (e1eVar == null) {
                int i = this.b;
                e1eVar = new e1e(1, Integer.MAX_VALUE, 2);
                e1eVar.g(Integer.valueOf(i));
                this.o = e1eVar;
            }
        }
        return e1eVar;
    }

    public abstract q3[] j();

    public final void k(q3 q3Var) {
        e1e e1eVar;
        int i;
        Continuation[] continuationArrB;
        synchronized (this) {
            try {
                int i2 = this.b - 1;
                this.b = i2;
                e1eVar = this.o;
                if (i2 == 0) {
                    this.c = 0;
                }
                continuationArrB = q3Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrB) {
            if (continuation != null) {
                continuation.resumeWith(jue.a);
            }
        }
        if (e1eVar != null) {
            e1eVar.y(-1);
        }
    }
}
