package defpackage;

import android.graphics.SurfaceTexture;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class v65 implements i4f {
    public final /* synthetic */ int a;
    public final /* synthetic */ y65 b;

    public /* synthetic */ v65(y65 y65Var, int i) {
        this.a = i;
        this.b = y65Var;
    }

    @Override // defpackage.i4f
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.I0 = false;
                break;
            case 1:
                y65 y65Var = this.b;
                y65Var.F0 = null;
                if (!y65Var.E0 || !y65Var.y0.isEmpty()) {
                    y65Var.B();
                    break;
                } else {
                    y65Var.E0 = false;
                    Object obj = y65Var.X;
                    obj.getClass();
                    ((lh0) obj).c();
                    b24.a();
                    ScheduledFuture scheduledFuture = y65Var.H0;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    y65Var.H0 = null;
                    break;
                }
                break;
            case 2:
                y65 y65Var2 = this.b;
                ConcurrentLinkedQueue concurrentLinkedQueue = y65Var2.y0;
                int size = concurrentLinkedQueue.size();
                int i = y65Var2.D0;
                Locale locale = Locale.US;
                StringBuilder sbM = me4.m(size, "Forcing EOS after missing ", " frames for ");
                sbM.append(y65.L0);
                sbM.append(" ms, with available frame count: ");
                sbM.append(i);
                ez3.j0(sbM.toString());
                y65Var2.E0 = false;
                y65Var2.F0 = null;
                y65Var2.I0 = true;
                while (true) {
                    int i2 = y65Var2.D0;
                    if (i2 <= 0) {
                        concurrentLinkedQueue.clear();
                        y65Var2.z();
                        break;
                    } else {
                        y65Var2.D0 = i2 - 1;
                        y65Var2.w0.updateTexImage();
                        y65Var2.y0.remove();
                    }
                }
            case 3:
                y65 y65Var3 = this.b;
                if (!y65Var3.y0.isEmpty() || y65Var3.F0 != null) {
                    y65Var3.E0 = true;
                    ScheduledFuture scheduledFuture2 = y65Var3.H0;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    y65Var3.H0 = null;
                    y65Var3.H0 = y65Var3.z0.schedule(new oc4(16, y65Var3), y65.L0, TimeUnit.MILLISECONDS);
                    break;
                } else {
                    Object obj2 = y65Var3.X;
                    obj2.getClass();
                    ((lh0) obj2).c();
                    b24.a();
                    ScheduledFuture scheduledFuture3 = y65Var3.H0;
                    if (scheduledFuture3 != null) {
                        scheduledFuture3.cancel(false);
                    }
                    y65Var3.H0 = null;
                    break;
                }
                break;
            case 4:
                y65 y65Var4 = this.b;
                y65Var4.getClass();
                b24.a();
                if (!y65Var4.I0) {
                    if (y65Var4.E0) {
                        ScheduledFuture scheduledFuture4 = y65Var4.H0;
                        if (scheduledFuture4 != null) {
                            scheduledFuture4.cancel(false);
                        }
                        y65Var4.H0 = null;
                        y65Var4.H0 = y65Var4.z0.schedule(new oc4(16, y65Var4), y65.L0, TimeUnit.MILLISECONDS);
                    }
                    y65Var4.D0++;
                    y65Var4.B();
                    break;
                } else {
                    SurfaceTexture surfaceTexture = y65Var4.w0;
                    surfaceTexture.updateTexImage();
                    ez3.j0("Dropping frame received on SurfaceTexture after forcing EOS: " + (surfaceTexture.getTimestamp() / 1000));
                    break;
                }
            default:
                y65 y65Var5 = this.b;
                y65Var5.C0++;
                y65Var5.B();
                break;
        }
    }
}
