package defpackage;

/* loaded from: classes.dex */
public final class f5g extends m4g {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f5g(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.m4g
    public final void a() {
        switch (this.b) {
            case 0:
                synchronized (((f6g) this.c).f) {
                    try {
                        if (((f6g) this.c).k.get() > 0 && ((f6g) this.c).k.decrementAndGet() > 0) {
                            ((f6g) this.c).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        f6g f6gVar = (f6g) this.c;
                        if (f6gVar.m != null) {
                            f6gVar.b.b("Unbind from service.", new Object[0]);
                            f6g f6gVar2 = (f6g) this.c;
                            f6gVar2.a.unbindService(f6gVar2.l);
                            f6g f6gVar3 = (f6g) this.c;
                            f6gVar3.g = false;
                            f6gVar3.m = null;
                            f6gVar3.l = null;
                        }
                        ((f6g) this.c).c();
                        return;
                    } finally {
                    }
                }
            default:
                a6g a6gVar = (a6g) this.c;
                f6g f6gVar4 = (f6g) a6gVar.b;
                f6gVar4.b.b("unlinkToDeath", new Object[0]);
                f6gVar4.m.asBinder().unlinkToDeath(f6gVar4.j, 0);
                f6g f6gVar5 = (f6g) a6gVar.b;
                f6gVar5.m = null;
                f6gVar5.g = false;
                return;
        }
    }
}
