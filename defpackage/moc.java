package defpackage;

import android.os.Handler;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public final /* synthetic */ class moc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ noc b;

    public /* synthetic */ moc(noc nocVar, int i) {
        this.a = i;
        this.b = nocVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        int i = this.a;
        noc nocVar = this.b;
        switch (i) {
            case 0:
                if (nocVar.Z) {
                    py5 py5Var = nocVar.o;
                    if (py5Var != null) {
                        py5Var.o.c(new oy5(py5Var, 0));
                    }
                    ty5 ty5Var = nocVar.X;
                    if (ty5Var != null) {
                        ty5Var.c.c(new sy5(ty5Var, 1));
                    }
                    if (nocVar.Y != null) {
                        nocVar.Y.c(false);
                    }
                }
                py5 py5Var2 = nocVar.o;
                if (py5Var2 != null) {
                    py5Var2.Z = null;
                    py5Var2.o.a(new oy5(py5Var2, 1));
                }
                ty5 ty5Var2 = nocVar.X;
                if (ty5Var2 != null) {
                    ty5Var2.c.c(new sy5(ty5Var2, 1));
                    ty5Var2.c.a(new sy5(ty5Var2, 2));
                }
                if (nocVar.Y != null) {
                    nocVar.Y.c(false);
                }
                py5 py5Var3 = nocVar.o;
                if (py5Var3 != null) {
                    jr3 jr3Var = py5Var3.o;
                    jr3Var.getClass();
                    try {
                        ((CountDownLatch) jr3Var.d).await();
                    } catch (InterruptedException unused) {
                    }
                }
                nocVar.o = null;
                nocVar.X = null;
                nocVar.Y = null;
                nocVar.c = true;
                break;
            case 1:
                py5 py5Var4 = nocVar.o;
                if (py5Var4 != null) {
                    py5Var4.o.c(new oy5(py5Var4, 0));
                }
                ty5 ty5Var3 = nocVar.X;
                if (ty5Var3 != null) {
                    ty5Var3.c.c(new sy5(ty5Var3, 1));
                }
                if (nocVar.Y != null) {
                    nocVar.Y.c(false);
                    break;
                }
                break;
            default:
                double dB = nocVar.o.w0.b();
                double dB2 = nocVar.X.y0.b();
                double dB3 = nocVar.X.z0.b();
                double dB4 = nocVar.Y.f.b();
                nocVar.a.log("SSStat", "capturer: " + dB + " , encoder: " + dB2 + " | " + dB3 + " , sender: " + dB4);
                ((Handler) nocVar.b.b).postDelayed(nocVar.w0, 1000L);
                break;
        }
    }
}
