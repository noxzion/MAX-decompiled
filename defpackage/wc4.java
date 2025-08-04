package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class wc4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ xc4 b;

    public /* synthetic */ wc4(xc4 xc4Var, int i) {
        this.a = i;
        this.b = xc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        xc4 xc4Var = this.b;
        switch (i) {
            case 0:
                xc4Var.getClass();
                try {
                    xc4Var.e.get();
                    xc4.m.decrementAndGet();
                    xc4.l.get();
                    xc4Var.toString();
                    return;
                } catch (Exception e) {
                    xc4Var.toString();
                    synchronized (xc4Var.a) {
                        throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", xc4Var, Boolean.valueOf(xc4Var.c), Integer.valueOf(xc4Var.b)), e);
                    }
                }
            case 1:
                xc4Var.a();
                return;
            default:
                xc4Var.b();
                return;
        }
    }

    public /* synthetic */ wc4(xc4 xc4Var, String str) {
        this.a = 0;
        this.b = xc4Var;
    }
}
