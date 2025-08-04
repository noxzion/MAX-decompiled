package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class hn8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ mn8 b;

    public /* synthetic */ hn8(mn8 mn8Var, int i) {
        this.a = i;
        this.b = mn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        mn8 mn8Var = this.b;
        switch (i) {
            case 0:
                mn8Var.setCornersForCollage(mn8Var.y0);
                break;
            default:
                mn8Var.N();
                break;
        }
    }
}
