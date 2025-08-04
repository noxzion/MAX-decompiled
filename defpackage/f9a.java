package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class f9a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ g9a b;

    public /* synthetic */ f9a(g9a g9aVar, int i) {
        this.a = i;
        this.b = g9aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                g9a g9aVar = this.b;
                if (!g9aVar.c.get()) {
                    g9aVar.b.execute(new t50((Object) g9aVar, true, 10));
                    break;
                }
                break;
            default:
                g9a g9aVar2 = this.b;
                if (!g9aVar2.c.get()) {
                    g9aVar2.b.execute(new t50((Object) g9aVar2, false, 10));
                    break;
                }
                break;
        }
    }
}
