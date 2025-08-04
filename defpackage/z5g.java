package defpackage;

/* loaded from: classes.dex */
public final class z5g extends j5g {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z5g(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.j5g
    public final void a() {
        switch (this.b) {
            case 0:
                synchronized (((r6g) this.c).f) {
                    try {
                        if (((r6g) this.c).k.get() > 0 && ((r6g) this.c).k.decrementAndGet() > 0) {
                            ((r6g) this.c).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        r6g r6gVar = (r6g) this.c;
                        if (r6gVar.m != null) {
                            r6gVar.b.b("Unbind from service.", new Object[0]);
                            r6g r6gVar2 = (r6g) this.c;
                            r6gVar2.a.unbindService(r6gVar2.l);
                            r6g r6gVar3 = (r6g) this.c;
                            r6gVar3.g = false;
                            r6gVar3.m = null;
                            r6gVar3.l = null;
                        }
                        ((r6g) this.c).d();
                        return;
                    } finally {
                    }
                }
            default:
                a6g a6gVar = (a6g) this.c;
                r6g r6gVar4 = (r6g) a6gVar.b;
                r6gVar4.b.b("unlinkToDeath", new Object[0]);
                r6gVar4.m.asBinder().unlinkToDeath(r6gVar4.j, 0);
                r6g r6gVar5 = (r6g) a6gVar.b;
                r6gVar5.m = null;
                r6gVar5.g = false;
                return;
        }
    }
}
