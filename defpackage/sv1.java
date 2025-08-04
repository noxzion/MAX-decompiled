package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* loaded from: classes.dex */
public final class sv1 extends uv1 {
    public final /* synthetic */ itf c;
    public final /* synthetic */ UUID o;

    public sv1(itf itfVar, UUID uuid) {
        this.c = itfVar;
        this.o = uuid;
    }

    @Override // defpackage.uv1
    public final void c() {
        itf itfVar = this.c;
        WorkDatabase workDatabase = itfVar.c;
        workDatabase.c();
        try {
            uv1.b(itfVar, this.o.toString());
            workDatabase.r();
            workDatabase.l();
            dnc.a(itfVar.b, itfVar.c, itfVar.e);
        } catch (Throwable th) {
            workDatabase.l();
            throw th;
        }
    }
}
