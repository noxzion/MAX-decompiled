package defpackage;

/* loaded from: classes.dex */
public final class io5 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final long b;
    public final Object c;

    public io5(long j, d1e d1eVar) {
        this.c = d1eVar;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((d1e) this.c).i(this.b);
                break;
            default:
                ((wv9) this.c).a(this.b);
                break;
        }
    }

    public io5(long j, wv9 wv9Var) {
        this.b = j;
        this.c = wv9Var;
    }
}
