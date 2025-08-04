package defpackage;

import android.content.ContentResolver;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class gk7 implements wie {
    public final Executor a;
    public final qe4 b;
    public final ContentResolver c;

    public gk7(Executor executor, qe4 qe4Var, ContentResolver contentResolver) {
        this.a = executor;
        this.b = qe4Var;
        this.c = contentResolver;
    }

    @Override // defpackage.y4b
    public final void a(ah0 ah0Var, z4b z4bVar) {
        ji0 ji0Var = (ji0) z4bVar;
        c5b c5bVar = ji0Var.c;
        ji0Var.h("local", "exif");
        ek7 ek7Var = new ek7(this, ah0Var, c5bVar, z4bVar, ji0Var.a);
        ji0Var.a(new fk7(ek7Var, 0));
        this.a.execute(ek7Var);
    }

    @Override // defpackage.wie
    public final boolean b(hbc hbcVar) {
        return vx3.A(512, 512, hbcVar);
    }
}
