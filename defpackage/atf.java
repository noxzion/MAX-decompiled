package defpackage;

import androidx.work.impl.WorkDatabase;

/* loaded from: classes.dex */
public final class atf implements ku5 {
    public final bee a;
    public final ju5 b;
    public final buf c;

    static {
        a24.e0("WMFgUpdater");
    }

    public atf(WorkDatabase workDatabase, ju5 ju5Var, bee beeVar) {
        this.b = ju5Var;
        this.a = beeVar;
        this.c = workDatabase.y();
    }
}
