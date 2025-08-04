package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.a;

/* loaded from: classes.dex */
public final class fy5 implements le6, zkc, cbf {
    public pc7 X = null;
    public ud Y = null;
    public final a a;
    public final bbf b;
    public final Runnable c;
    public zaf o;

    public fy5(a aVar, bbf bbfVar, oc4 oc4Var) {
        this.a = aVar;
        this.b = bbfVar;
        this.c = oc4Var;
    }

    @Override // defpackage.nc7
    public final pc7 R() {
        b();
        return this.X;
    }

    public final void a(nb7 nb7Var) {
        this.X.d(nb7Var);
    }

    public final void b() {
        if (this.X == null) {
            this.X = new pc7(this);
            ud udVar = new ud(this);
            this.Y = udVar;
            udVar.s();
            this.c.run();
        }
    }

    @Override // defpackage.le6
    public final zaf n() {
        Application application;
        a aVar = this.a;
        zaf zafVarN = aVar.n();
        if (!zafVarN.equals(aVar.k1)) {
            this.o = zafVarN;
            return zafVarN;
        }
        if (this.o == null) {
            Context applicationContext = aVar.V0().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.o = new alc(application, aVar, aVar.Z);
        }
        return this.o;
    }

    @Override // defpackage.le6
    public final pb9 o() {
        Application application;
        a aVar = this.a;
        Context applicationContext = aVar.V0().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        pb9 pb9Var = new pb9(0);
        if (application != null) {
            pb9Var.a(yaf.d, application);
        }
        pb9Var.a(gp0.h, aVar);
        pb9Var.a(gp0.i, this);
        Bundle bundle = aVar.Z;
        if (bundle != null) {
            pb9Var.a(gp0.j, bundle);
        }
        return pb9Var;
    }

    @Override // defpackage.cbf
    public final bbf v() {
        b();
        return this.b;
    }

    @Override // defpackage.zkc
    public final mm y() {
        b();
        return (mm) this.Y.o;
    }
}
