package defpackage;

import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class n6g extends Task {
    public final Object a = new Object();
    public final ud b = new ud();
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    @Override // com.google.android.gms.tasks.Task
    public final n6g a(Executor executor, gx9 gx9Var) {
        this.b.y(new z3g(executor, gx9Var));
        q();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final n6g b(Executor executor, hx9 hx9Var) {
        this.b.y(new z3g(executor, hx9Var));
        q();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final n6g c(Executor executor, kx9 kx9Var) {
        this.b.y(new z3g(executor, kx9Var));
        q();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final n6g d(Executor executor, tx9 tx9Var) {
        this.b.y(new z3g(executor, tx9Var));
        q();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception e() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object f() {
        Object obj;
        synchronized (this.a) {
            try {
                a24.q("Task is not yet complete", this.c);
                if (this.d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean g() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean h() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } finally {
            }
        }
        return z;
    }

    public final n6g i(hx9 hx9Var) {
        this.b.y(new z3g(cee.a, hx9Var));
        q();
        return this;
    }

    public final n6g j(Executor executor, cr3 cr3Var) {
        n6g n6gVar = new n6g();
        this.b.y(new i2g(executor, cr3Var, n6gVar, 0));
        q();
        return n6gVar;
    }

    public final n6g k(Executor executor, cr3 cr3Var) {
        n6g n6gVar = new n6g();
        this.b.y(new i2g(executor, cr3Var, n6gVar, 1));
        q();
        return n6gVar;
    }

    public final n6g l(Executor executor, y1e y1eVar) {
        n6g n6gVar = new n6g();
        this.b.y(new z3g(executor, y1eVar, n6gVar));
        q();
        return n6gVar;
    }

    public final void m(Exception exc) {
        a24.p(exc, "Exception must not be null");
        synchronized (this.a) {
            p();
            this.c = true;
            this.f = exc;
        }
        this.b.z(this);
    }

    public final void n(Object obj) {
        synchronized (this.a) {
            p();
            this.c = true;
            this.e = obj;
        }
        this.b.z(this);
    }

    public final void o() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                this.d = true;
                this.b.z(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p() {
        if (this.c) {
            int i = DuplicateTaskCompletionException.a;
            if (!g()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excE = e();
        }
    }

    public final void q() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.z(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
