package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class ys7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ zs7 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ys7(zs7 zs7Var, Object obj, int i) {
        this.a = i;
        this.b = zs7Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                super/*tt0*/.c(this.c);
                break;
            case 1:
                zs7 zs7Var = this.b;
                zs7Var.getClass();
                try {
                    super/*tt0*/.d(this.c);
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                zs7 zs7Var2 = this.b;
                zs7Var2.getClass();
                try {
                    super/*tt0*/.f(this.c);
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
