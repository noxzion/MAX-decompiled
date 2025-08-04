package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class oy5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ py5 b;

    public /* synthetic */ oy5(py5 py5Var, int i) {
        this.a = i;
        this.b = py5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        py5 py5Var = this.b;
        switch (i) {
            case 0:
                py5Var.x0 = false;
                if (py5Var.Y != null) {
                    py5Var.Y.stopCapture();
                }
                py5Var.y0 = false;
                break;
            default:
                py5Var.x0 = false;
                if (py5Var.Y != null) {
                    py5Var.Y.stopCapture();
                }
                py5Var.Y = null;
                py5Var.y0 = false;
                if (py5Var.X != null) {
                    py5Var.X.dispose();
                }
                py5Var.X = null;
                break;
        }
    }
}
