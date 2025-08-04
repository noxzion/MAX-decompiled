package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class tv1 extends uv1 {
    public final /* synthetic */ boolean X;
    public final /* synthetic */ itf c;
    public final /* synthetic */ String o;

    public tv1(itf itfVar, String str, boolean z) {
        this.c = itfVar;
        this.o = str;
        this.X = z;
    }

    @Override // defpackage.uv1
    public final void c() {
        itf itfVar = this.c;
        WorkDatabase workDatabase = itfVar.c;
        workDatabase.c();
        try {
            Iterator it = workDatabase.y().k(this.o).iterator();
            while (it.hasNext()) {
                uv1.b(itfVar, (String) it.next());
            }
            workDatabase.r();
            workDatabase.l();
            if (this.X) {
                dnc.a(itfVar.b, itfVar.c, itfVar.e);
            }
        } catch (Throwable th) {
            workDatabase.l();
            throw th;
        }
    }
}
