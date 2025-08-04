package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public final /* synthetic */ class qx4 implements tn1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ tx4 b;

    public /* synthetic */ qx4(tx4 tx4Var, int i) {
        this.a = i;
        this.b = tx4Var;
    }

    @Override // defpackage.tn1
    public final String z(final sn1 sn1Var) {
        switch (this.a) {
            case 0:
                final tx4 tx4Var = this.b;
                final int i = 0;
                tx4Var.o.h.execute(new Runnable() { // from class: rx4
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                sn1Var.b(tx4Var.b);
                                break;
                            default:
                                final tx4 tx4Var2 = tx4Var;
                                gs0 gs0Var = tx4Var2.b;
                                gs0 gs0Var2 = gs0.a;
                                sn1 sn1Var2 = sn1Var;
                                if (gs0Var != gs0Var2) {
                                    if (gs0Var != gs0.b) {
                                        sn1Var2.d(new IllegalStateException("Unknown state: " + tx4Var2.b));
                                        break;
                                    } else {
                                        sn1Var2.d(new IllegalStateException("BufferProvider is not active."));
                                        break;
                                    }
                                } else {
                                    xx4 xx4Var = tx4Var2.o;
                                    final ch7 ch7VarA = xx4Var.a();
                                    ct0.C(ch7VarA, sn1Var2);
                                    final int i2 = 0;
                                    sn1Var2.a(new Runnable() { // from class: sx4
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i2) {
                                                case 0:
                                                    tx4 tx4Var3 = tx4Var2;
                                                    tx4Var3.getClass();
                                                    ch7 ch7Var = ch7VarA;
                                                    if (!ch7Var.cancel(true)) {
                                                        e07.p(null, ch7Var.isDone());
                                                        try {
                                                            ((bx6) ch7Var.get()).a();
                                                            break;
                                                        } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                            String str = tx4Var3.o.a;
                                                            e.toString();
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    tx4Var2.c.remove(ch7VarA);
                                                    break;
                                            }
                                        }
                                    }, pa2.j());
                                    tx4Var2.c.add(ch7VarA);
                                    final int i3 = 1;
                                    ch7VarA.c(new Runnable() { // from class: sx4
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i3) {
                                                case 0:
                                                    tx4 tx4Var3 = tx4Var2;
                                                    tx4Var3.getClass();
                                                    ch7 ch7Var = ch7VarA;
                                                    if (!ch7Var.cancel(true)) {
                                                        e07.p(null, ch7Var.isDone());
                                                        try {
                                                            ((bx6) ch7Var.get()).a();
                                                            break;
                                                        } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                            String str = tx4Var3.o.a;
                                                            e.toString();
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    tx4Var2.c.remove(ch7VarA);
                                                    break;
                                            }
                                        }
                                    }, xx4Var.h);
                                    break;
                                }
                        }
                    }
                });
                return "fetchData";
            default:
                final tx4 tx4Var2 = this.b;
                final int i2 = 1;
                tx4Var2.o.h.execute(new Runnable() { // from class: rx4
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                sn1Var.b(tx4Var2.b);
                                break;
                            default:
                                final tx4 tx4Var22 = tx4Var2;
                                gs0 gs0Var = tx4Var22.b;
                                gs0 gs0Var2 = gs0.a;
                                sn1 sn1Var2 = sn1Var;
                                if (gs0Var != gs0Var2) {
                                    if (gs0Var != gs0.b) {
                                        sn1Var2.d(new IllegalStateException("Unknown state: " + tx4Var22.b));
                                        break;
                                    } else {
                                        sn1Var2.d(new IllegalStateException("BufferProvider is not active."));
                                        break;
                                    }
                                } else {
                                    xx4 xx4Var = tx4Var22.o;
                                    final ch7 ch7VarA = xx4Var.a();
                                    ct0.C(ch7VarA, sn1Var2);
                                    final int i22 = 0;
                                    sn1Var2.a(new Runnable() { // from class: sx4
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i22) {
                                                case 0:
                                                    tx4 tx4Var3 = tx4Var22;
                                                    tx4Var3.getClass();
                                                    ch7 ch7Var = ch7VarA;
                                                    if (!ch7Var.cancel(true)) {
                                                        e07.p(null, ch7Var.isDone());
                                                        try {
                                                            ((bx6) ch7Var.get()).a();
                                                            break;
                                                        } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                            String str = tx4Var3.o.a;
                                                            e.toString();
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    tx4Var22.c.remove(ch7VarA);
                                                    break;
                                            }
                                        }
                                    }, pa2.j());
                                    tx4Var22.c.add(ch7VarA);
                                    final int i3 = 1;
                                    ch7VarA.c(new Runnable() { // from class: sx4
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i3) {
                                                case 0:
                                                    tx4 tx4Var3 = tx4Var22;
                                                    tx4Var3.getClass();
                                                    ch7 ch7Var = ch7VarA;
                                                    if (!ch7Var.cancel(true)) {
                                                        e07.p(null, ch7Var.isDone());
                                                        try {
                                                            ((bx6) ch7Var.get()).a();
                                                            break;
                                                        } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                            String str = tx4Var3.o.a;
                                                            e.toString();
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    tx4Var22.c.remove(ch7VarA);
                                                    break;
                                            }
                                        }
                                    }, xx4Var.h);
                                    break;
                                }
                        }
                    }
                });
                return "acquireBuffer";
        }
    }
}
