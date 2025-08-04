package defpackage;

import android.util.ArrayMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class wq1 extends ps1 {
    public final /* synthetic */ int a = 0;
    public Object b;
    public Object c;

    public /* synthetic */ wq1() {
    }

    @Override // defpackage.ps1
    public void a(int i) {
        switch (this.a) {
            case 0:
                Iterator it = ((HashSet) this.b).iterator();
                while (it.hasNext()) {
                    ps1 ps1Var = (ps1) it.next();
                    try {
                        ((Executor) ((ArrayMap) this.c).get(ps1Var)).execute(new n30(i, 4, ps1Var));
                    } catch (RejectedExecutionException unused) {
                    }
                }
                break;
        }
    }

    @Override // defpackage.ps1
    public final void b(int i, ws1 ws1Var) {
        switch (this.a) {
            case 0:
                Iterator it = ((HashSet) this.b).iterator();
                while (it.hasNext()) {
                    ps1 ps1Var = (ps1) it.next();
                    try {
                        ((Executor) ((ArrayMap) this.c).get(ps1Var)).execute(new wg1(ps1Var, i, ws1Var, 2));
                    } catch (RejectedExecutionException unused) {
                    }
                }
                break;
            default:
                ((sn1) this.b).b(null);
                ((fu1) this.c).s(this);
                break;
        }
    }

    @Override // defpackage.ps1
    public void c(int i, bqc bqcVar) {
        switch (this.a) {
            case 0:
                Iterator it = ((HashSet) this.b).iterator();
                while (it.hasNext()) {
                    ps1 ps1Var = (ps1) it.next();
                    try {
                        ((Executor) ((ArrayMap) this.c).get(ps1Var)).execute(new wg1(ps1Var, i, bqcVar, 1));
                    } catch (RejectedExecutionException unused) {
                    }
                }
                break;
        }
    }

    public wq1(sn1 sn1Var, fu1 fu1Var) {
        this.b = sn1Var;
        this.c = fu1Var;
    }
}
