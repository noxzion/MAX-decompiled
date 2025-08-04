package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class qa5 implements cr3, of3, m48, ld8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ qa5(o48 o48Var, Object obj, int i) {
        this.a = i;
        this.c = o48Var;
        this.o = obj;
        this.b = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d0  */
    @Override // defpackage.of3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void accept(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qa5.accept(java.lang.Object):void");
    }

    @Override // defpackage.ld8
    public void b(ic8 ic8Var) {
        md8 md8Var = (md8) this.c;
        md8Var.getClass();
        a4d a4dVarQ = md8Var.f.q(ic8Var, ws6.n((l68) this.o), -1, -9223372036854775807L);
        ud udVar = new ud(md8Var, ic8Var, this.b, 13);
        a4dVarQ.c(new p36(a4dVarQ, 0, udVar), lh4.a);
    }

    @Override // defpackage.m48
    public void f(nn6 nn6Var, int i) {
        switch (this.a) {
            case 2:
                o48 o48Var = (o48) this.c;
                o48Var.getClass();
                nn6Var.d(o48Var.c, i, ((k20) this.o).c(), this.b);
                break;
            case 3:
                o48 o48Var2 = (o48) this.c;
                o48Var2.getClass();
                ts6 ts6VarI = ws6.i();
                int i2 = 0;
                while (true) {
                    List list = (List) this.o;
                    if (i2 >= list.size()) {
                        nn6Var.J(o48Var2.c, i, new it0(ts6VarI.j()), this.b);
                        break;
                    } else {
                        ts6VarI.a(((l68) list.get(i2)).d(true));
                        i2++;
                    }
                }
            default:
                o48 o48Var3 = (o48) this.c;
                o48Var3.getClass();
                nn6Var.l0(o48Var3.c, i, ((l68) this.o).d(true), this.b);
                break;
        }
    }

    @Override // defpackage.cr3
    public Object l(Task task) {
        if (((Integer) task.f()).intValue() != 402) {
            return task;
        }
        return afc.k((Context) this.c, (Intent) this.o, this.b).j(new gr(2), new g95(26));
    }

    public /* synthetic */ qa5(v6a v6aVar, boolean z, LinkedHashSet linkedHashSet) {
        this.a = 6;
        this.c = v6aVar;
        this.b = z;
        this.o = linkedHashSet;
    }

    public /* synthetic */ qa5(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.o = obj2;
        this.b = z;
    }
}
