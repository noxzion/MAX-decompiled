package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class i2g implements s5g, tx9, kx9, gx9 {
    public final /* synthetic */ int a;
    public final Executor b;
    public final cr3 c;
    public final n6g o;

    public /* synthetic */ i2g(Executor executor, cr3 cr3Var, n6g n6gVar, int i) {
        this.a = i;
        this.b = executor;
        this.c = cr3Var;
        this.o = n6gVar;
    }

    @Override // defpackage.tx9
    public void a(Object obj) {
        this.o.n(obj);
    }

    @Override // defpackage.s5g
    public final void b(Task task) {
        switch (this.a) {
            case 0:
                this.b.execute(new mzf(this, task, 1));
                break;
            default:
                this.b.execute(new q36((Object) this, (Object) task, false, 29));
                break;
        }
    }

    @Override // defpackage.gx9
    public void d() {
        this.o.o();
    }

    @Override // defpackage.kx9
    public void onFailure(Exception exc) {
        this.o.m(exc);
    }
}
