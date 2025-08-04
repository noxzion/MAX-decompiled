package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import java.util.UUID;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final /* synthetic */ class mzf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mzf(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws q4g {
        switch (this.a) {
            case 0:
                lt4 lt4Var = (lt4) this.b;
                jh7 jh7Var = (jh7) this.c;
                Object obj = lt4Var.b;
                if (obj == null) {
                    jh7Var.getClass();
                    return;
                }
                try {
                    jh7Var.a(obj);
                    return;
                } catch (RuntimeException e) {
                    jh7Var.getClass();
                    throw e;
                }
            case 1:
                if (((n6g) ((Task) this.b)).d) {
                    ((i2g) this.c).o.o();
                    return;
                }
                try {
                    ((i2g) this.c).o.n(((i2g) this.c).c.l((Task) this.b));
                    return;
                } catch (RuntimeExecutionException e2) {
                    if (e2.getCause() instanceof Exception) {
                        ((i2g) this.c).o.m((Exception) e2.getCause());
                        return;
                    } else {
                        ((i2g) this.c).o.m(e2);
                        return;
                    }
                } catch (Exception e3) {
                    ((i2g) this.c).o.m(e3);
                    return;
                }
            case 2:
                w4g w4gVar = (w4g) this.b;
                Context context = (Context) w4gVar.b;
                String string = w4g.y(context).getString("app_set_id", null);
                long j = w4g.y((Context) w4gVar.b).getLong("app_set_id_last_used_time", -1L);
                long j2 = j != -1 ? 33696000000L + j : -1L;
                vde vdeVar = (vde) this.c;
                if (string == null || System.currentTimeMillis() > j2) {
                    string = UUID.randomUUID().toString();
                    try {
                        if (!context.getSharedPreferences("app_set_id_storage", 0).edit().putString("app_set_id", string).commit()) {
                            String strValueOf = String.valueOf(context.getPackageName());
                            if (strValueOf.length() != 0) {
                                "Failed to store app set ID generated for App ".concat(strValueOf);
                            }
                            throw new q4g("Failed to store the app set ID.");
                        }
                        w4g.z(context);
                        if (!context.getSharedPreferences("app_set_id_storage", 0).edit().putLong("app_set_id_creation_time", System.currentTimeMillis()).commit()) {
                            String strValueOf2 = String.valueOf(context.getPackageName());
                            if (strValueOf2.length() != 0) {
                                "Failed to store app set ID creation time for App ".concat(strValueOf2);
                            }
                            throw new q4g("Failed to store the app set ID creation time.");
                        }
                    } catch (q4g e4) {
                        vdeVar.a(e4);
                        return;
                    }
                } else {
                    try {
                        w4g.z(context);
                    } catch (q4g e5) {
                        vdeVar.a(e5);
                        return;
                    }
                }
                vdeVar.b(new np(string, 1));
                return;
            case 3:
                synchronized (((z3g) this.c).c) {
                    try {
                        hx9 hx9Var = (hx9) ((z3g) this.c).o;
                        if (hx9Var != null) {
                            hx9Var.l((Task) this.b);
                        }
                    } finally {
                    }
                }
                return;
            case 4:
                synchronized (((z3g) this.c).c) {
                    try {
                        tx9 tx9Var = (tx9) ((z3g) this.c).o;
                        if (tx9Var != null) {
                            tx9Var.a(((Task) this.b).f());
                        }
                    } finally {
                    }
                }
                return;
            default:
                z3g z3gVar = (z3g) this.c;
                try {
                    n6g n6gVarO = ((y1e) z3gVar.c).o(((Task) this.b).f());
                    mh4 mh4Var = cee.b;
                    n6gVarO.d(mh4Var, z3gVar);
                    n6gVarO.c(mh4Var, z3gVar);
                    n6gVarO.a(mh4Var, z3gVar);
                    return;
                } catch (RuntimeExecutionException e6) {
                    if (e6.getCause() instanceof Exception) {
                        z3gVar.onFailure((Exception) e6.getCause());
                        return;
                    } else {
                        z3gVar.onFailure(e6);
                        return;
                    }
                } catch (CancellationException unused) {
                    z3gVar.d();
                    return;
                } catch (Exception e7) {
                    z3gVar.onFailure(e7);
                    return;
                }
        }
    }

    public /* synthetic */ mzf(s5g s5gVar, Task task, int i) {
        this.a = i;
        this.c = s5gVar;
        this.b = task;
    }
}
