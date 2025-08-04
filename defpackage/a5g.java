package defpackage;

/* loaded from: classes.dex */
public final class a5g extends m4g {
    public final /* synthetic */ vde b;
    public final /* synthetic */ m4g c;
    public final /* synthetic */ f6g o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5g(f6g f6gVar, vde vdeVar, vde vdeVar2, n3g n3gVar) {
        super(vdeVar);
        this.b = vdeVar2;
        this.c = n3gVar;
        this.o = f6gVar;
    }

    @Override // defpackage.m4g
    public final void a() {
        synchronized (this.o.f) {
            try {
                f6g f6gVar = this.o;
                vde vdeVar = this.b;
                f6gVar.e.add(vdeVar);
                vdeVar.a.i(new v4b(f6gVar, 17, vdeVar));
                if (this.o.k.getAndIncrement() > 0) {
                    this.o.b.b("Already connected to the service.", new Object[0]);
                }
                f6g.b(this.o, this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
