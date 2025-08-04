package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class mm7 implements km7 {
    public static final /* synthetic */ int w0 = 0;
    public final fq3 X;
    public final fq3 Y;
    public final fq3 Z;
    public final Set a = Collections.newSetFromMap(new ConcurrentHashMap());
    public final Set b = Collections.newSetFromMap(new ConcurrentHashMap());
    public final Set c = Collections.newSetFromMap(new ConcurrentHashMap());
    public final Context o;

    public mm7(Context context, t97 t97Var, t97 t97Var2) {
        this.o = context;
        Objects.requireNonNull(t97Var);
        this.X = new fq3(new dz0(1, t97Var));
        this.Y = new fq3(new xz(this, t97Var, context, 13));
        Objects.requireNonNull(t97Var2);
        this.Z = new fq3(new dz0(2, t97Var2));
    }

    @Override // defpackage.km7
    public final void U0() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((km7) it.next()).U0();
        }
        Iterator it2 = this.b.iterator();
        while (it2.hasNext()) {
            ((km7) it2.next()).U0();
        }
        Iterator it3 = this.c.iterator();
        while (it3.hasNext()) {
            ((km7) it3.next()).U0();
        }
    }

    public final void a(km7 km7Var) {
        if (!urd.j(this.o, urd.e)) {
            udd.q("mm7", "start: no permissions");
            km7Var.U0();
            return;
        }
        ua6 ua6Var = (ua6) this.X.get();
        za6 za6Var = new za6(km7Var);
        l0g l0gVar = ua6Var.a;
        l0gVar.getClass();
        bq0 bq0Var = new bq0();
        bq0Var.c = true;
        bq0Var.d = dr9.w0;
        bq0Var.b = 2414;
        n6g n6gVarC = l0gVar.c(0, bq0Var.a());
        n6gVarC.i(new sa6(za6Var));
        n6gVarC.c(cee.a, new sa6(za6Var));
    }

    public final void b(km7 km7Var) {
        synchronized (this.c) {
            try {
                if (this.c.isEmpty()) {
                    wf6 wf6Var = (wf6) this.Y.get();
                    wf6Var.getClass();
                    at7.L(new lm7(wf6Var, 1));
                    udd.q("mm7", "requestHighAccuracyUpdates");
                }
                this.c.add(km7Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(km7 km7Var) {
        synchronized (this.c) {
            try {
                this.c.remove(km7Var);
                if (this.c.isEmpty() && this.Y.b != null) {
                    wf6 wf6Var = (wf6) this.Y.get();
                    wf6Var.getClass();
                    at7.L(new lm7(wf6Var, 0));
                    udd.q("mm7", "stopHighAccuracyUpdates");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.km7
    public final void p1(dm7 dm7Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((km7) it.next()).p1(dm7Var);
        }
        Iterator it2 = this.b.iterator();
        while (it2.hasNext()) {
            ((km7) it2.next()).p1(dm7Var);
        }
        Iterator it3 = this.c.iterator();
        while (it3.hasNext()) {
            ((km7) it3.next()).p1(dm7Var);
        }
    }
}
