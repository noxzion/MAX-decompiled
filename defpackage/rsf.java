package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;

/* loaded from: classes.dex */
public final class rsf extends Binder {
    public final za6 c;

    public rsf(za6 za6Var) {
        this.c = za6Var;
    }

    public final void a(ssf ssfVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        Intent intent = ssfVar.a;
        zy4 zy4Var = (zy4) this.c.a;
        zy4Var.getClass();
        vde vdeVar = new vde();
        zy4Var.a.execute(new px4(zy4Var, intent, vdeVar, 2));
        vdeVar.a.b(new gr(2), new xle(18, ssfVar));
    }
}
