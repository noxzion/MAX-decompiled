package defpackage;

import java.io.InputStream;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class jk7 implements y4b {
    public final Executor a;
    public final qe4 b;

    public jk7(Executor executor, qe4 qe4Var) {
        this.a = executor;
        this.b = qe4Var;
    }

    @Override // defpackage.y4b
    public final void a(ah0 ah0Var, z4b z4bVar) {
        ji0 ji0Var = (ji0) z4bVar;
        c5b c5bVar = ji0Var.c;
        ji0Var.h("local", "fetch");
        ik7 ik7Var = new ik7(this, ah0Var, c5bVar, z4bVar, e(), ji0Var.a, c5bVar, z4bVar);
        ji0Var.a(new fk7(ik7Var, 1));
        this.a.execute(ik7Var);
    }

    public final ax4 c(InputStream inputStream, int i) {
        t54 t54VarO0;
        qe4 qe4Var = this.b;
        try {
            if (i <= 0) {
                qe4Var.getClass();
                kl8 kl8Var = new kl8((il8) qe4Var.b);
                try {
                    ((og0) qe4Var.c).j(inputStream, kl8Var);
                    jl8 jl8VarN = kl8Var.n();
                    kl8Var.close();
                    t54VarO0 = e13.o0(jl8VarN);
                } catch (Throwable th) {
                    kl8Var.close();
                    throw th;
                }
            } else {
                qe4Var.getClass();
                kl8 kl8Var2 = new kl8((il8) qe4Var.b, i);
                try {
                    ((og0) qe4Var.c).j(inputStream, kl8Var2);
                    jl8 jl8VarN2 = kl8Var2.n();
                    kl8Var2.close();
                    t54VarO0 = e13.o0(jl8VarN2);
                } catch (Throwable th2) {
                    kl8Var2.close();
                    throw th2;
                }
            }
            t54 t54Var = t54VarO0;
            ax4 ax4Var = new ax4(t54Var);
            g13.b(inputStream);
            e13.S(t54Var);
            return ax4Var;
        } catch (Throwable th3) {
            g13.b(inputStream);
            e13.S(null);
            throw th3;
        }
    }

    public abstract ax4 d(tr6 tr6Var);

    public abstract String e();
}
