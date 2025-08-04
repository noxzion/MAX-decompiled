package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class bie implements y4b {
    public final /* synthetic */ int a;
    public final y4b b;
    public final Object c;

    public /* synthetic */ bie(y4b y4bVar, Object obj, int i) {
        this.a = i;
        this.b = y4bVar;
        this.c = obj;
    }

    @Override // defpackage.y4b
    public final void a(ah0 ah0Var, z4b z4bVar) {
        switch (this.a) {
            case 0:
                n06.s();
                v4b v4bVar = (v4b) this.c;
                ji0 ji0Var = (ji0) z4bVar;
                ji0Var.A0.v.getClass();
                ik7 ik7Var = new ik7(ah0Var, ji0Var.c, z4bVar, this);
                ji0Var.a(new um6(ik7Var, 4, this));
                synchronized (v4bVar) {
                    ((Executor) v4bVar.b).execute(ik7Var);
                }
                return;
            default:
                this.b.a(new pq0(this, ah0Var, z4bVar), z4bVar);
                return;
        }
    }
}
