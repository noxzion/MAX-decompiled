package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public abstract class qid implements z24 {
    public final pid a;

    public qid() {
        pid pidVar = new pid();
        e(pidVar);
        this.a = pidVar;
    }

    @Override // defpackage.z24
    public final g34 a() {
        return this.a;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        if (this.a.a.contains(c34Var)) {
            return new j34(str, c34Var, bundle, 0, c(), d(bundle), 8);
        }
        return null;
    }

    public abstract h34 c();

    public abstract i34 d(Bundle bundle);

    public abstract void e(pid pidVar);
}
