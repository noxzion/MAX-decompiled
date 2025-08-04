package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class z3g implements s5g, tx9, kx9, gx9 {
    public final /* synthetic */ int a;
    public final Executor b;
    public final Object c;
    public final Object o;

    public z3g(Executor executor, gx9 gx9Var) {
        this.a = 0;
        this.c = new Object();
        this.b = executor;
        this.o = gx9Var;
    }

    @Override // defpackage.tx9
    public void a(Object obj) {
        ((n6g) this.o).n(obj);
    }

    @Override // defpackage.s5g
    public final void b(Task task) {
        switch (this.a) {
            case 0:
                if (((n6g) task).d) {
                    synchronized (this.c) {
                        try {
                            if (((gx9) this.o) != null) {
                                this.b.execute(new lde(18, this));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            case 1:
                synchronized (this.c) {
                    try {
                        if (((hx9) this.o) == null) {
                            return;
                        }
                        this.b.execute(new mzf(this, task, 3));
                        return;
                    } finally {
                    }
                }
            case 2:
                if (task.h() || ((n6g) task).d) {
                    return;
                }
                synchronized (this.c) {
                    try {
                        if (((kx9) this.o) != null) {
                            this.b.execute(new c4g(this, task));
                        }
                    } finally {
                    }
                }
                return;
            case 3:
                if (task.h()) {
                    synchronized (this.c) {
                        try {
                            if (((tx9) this.o) != null) {
                                this.b.execute(new mzf(this, task, 4));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            default:
                this.b.execute(new mzf(this, task, 5));
                return;
        }
    }

    @Override // defpackage.gx9
    public void d() {
        ((n6g) this.o).o();
    }

    @Override // defpackage.kx9
    public void onFailure(Exception exc) {
        ((n6g) this.o).m(exc);
    }

    public z3g(Executor executor, hx9 hx9Var) {
        this.a = 1;
        this.c = new Object();
        this.b = executor;
        this.o = hx9Var;
    }

    public z3g(Executor executor, kx9 kx9Var) {
        this.a = 2;
        this.c = new Object();
        this.b = executor;
        this.o = kx9Var;
    }

    public z3g(Executor executor, tx9 tx9Var) {
        this.a = 3;
        this.c = new Object();
        this.b = executor;
        this.o = tx9Var;
    }

    public z3g(Executor executor, y1e y1eVar, n6g n6gVar) {
        this.a = 4;
        this.b = executor;
        this.c = y1eVar;
        this.o = n6gVar;
    }
}
