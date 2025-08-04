package defpackage;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.cloudmessaging.zzt;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final /* synthetic */ class c4g implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c4g(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                o5g o5gVar = (o5g) this.b;
                IBinder iBinder = (IBinder) this.c;
                synchronized (o5gVar) {
                    if (iBinder == null) {
                        o5gVar.a(0, "Null service connection");
                    } else {
                        try {
                            o5gVar.c = new f2b(iBinder);
                            o5gVar.a = 2;
                            ((ScheduledExecutorService) o5gVar.Y.c).execute(new i4g(o5gVar, 0));
                        } catch (RemoteException e) {
                            o5gVar.a(0, e.getMessage());
                        }
                    }
                }
                return;
            case 1:
                synchronized (((z3g) this.c).c) {
                    try {
                        kx9 kx9Var = (kx9) ((z3g) this.c).o;
                        if (kx9Var != null) {
                            Exception excE = ((Task) this.b).e();
                            a24.o(excE);
                            kx9Var.onFailure(excE);
                        }
                    } finally {
                    }
                }
                return;
            case 2:
                o5g o5gVar2 = (o5g) this.b;
                int i = ((v5g) this.c).a;
                synchronized (o5gVar2) {
                    v5g v5gVar = (v5g) o5gVar2.X.get(i);
                    if (v5gVar != null) {
                        o5gVar2.X.remove(i);
                        v5gVar.c(new zzt("Timed out waiting for response", null));
                        o5gVar2.c();
                    }
                }
                return;
            default:
                n6g n6gVar = (n6g) this.b;
                try {
                    n6gVar.n(((Callable) this.c).call());
                    return;
                } catch (Exception e2) {
                    n6gVar.m(e2);
                    return;
                } catch (Throwable th) {
                    n6gVar.m(new RuntimeException(th));
                    return;
                }
        }
    }

    public c4g(z3g z3gVar, Task task) {
        this.a = 1;
        this.c = z3gVar;
        this.b = task;
    }
}
