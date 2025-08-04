package defpackage;

/* loaded from: classes.dex */
public final class kn5 extends an5 {
    public final /* synthetic */ int b;
    public final Object c;

    public /* synthetic */ kn5(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.an5
    public final void g(b1e b1eVar) {
        Object obj;
        Object obj2 = this.c;
        switch (this.b) {
            case 0:
                try {
                    obj = ((q3e) obj2).get();
                } catch (Throwable th) {
                    th = th;
                    ek8.a0(th);
                }
                if (obj == null) {
                    throw i15.b("Callable returned a null Throwable.");
                }
                h15 h15Var = i15.a;
                th = (Throwable) obj;
                vw4.b(th, b1eVar);
                return;
            case 1:
                b1eVar.e(new sn5(b1eVar, (Object[]) obj2));
                return;
            case 2:
                ((nv9) obj2).a(new un5(b1eVar));
                return;
            default:
                ((dhd) obj2).k(new vid(b1eVar));
                return;
        }
    }
}
