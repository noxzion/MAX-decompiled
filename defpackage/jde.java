package defpackage;

import bolts.Task;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class jde implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ wde b;
    public final /* synthetic */ dr3 c;
    public final /* synthetic */ Task o;

    public /* synthetic */ jde(wde wdeVar, dr3 dr3Var, Task task, int i) {
        this.a = i;
        this.b = wdeVar;
        this.c = dr3Var;
        this.o = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wde wdeVar = this.b;
                try {
                    wdeVar.c(this.c.a(this.o));
                    break;
                } catch (CancellationException unused) {
                    wdeVar.a();
                    return;
                } catch (Exception e) {
                    wdeVar.b(e);
                    return;
                }
            default:
                wde wdeVar2 = this.b;
                try {
                    Task task = (Task) this.c.a(this.o);
                    if (task == null) {
                        wdeVar2.c(null);
                    } else {
                        task.continueWith(new kde(0, this));
                    }
                    break;
                } catch (CancellationException unused2) {
                    wdeVar2.a();
                    return;
                } catch (Exception e2) {
                    wdeVar2.b(e2);
                    return;
                }
        }
    }
}
