package defpackage;

/* loaded from: classes2.dex */
public final class lyf implements jh7 {
    public final /* synthetic */ Object a;

    public /* synthetic */ lyf(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.jh7
    public void a(Object obj) {
        ih7 ih7Var;
        ud udVar = ((u2g) this.a).d;
        synchronized (udVar) {
            udVar.b = false;
            ih7Var = (ih7) ((lt4) udVar.c).c;
        }
        if (ih7Var != null) {
            ((l0g) udVar.o).b(ih7Var, 2441);
        }
    }
}
