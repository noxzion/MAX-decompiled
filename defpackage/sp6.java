package defpackage;

import android.graphics.Bitmap;
import androidx.media3.transformer.ExportException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class sp6 implements at {
    public final boolean a;
    public final gs4 b;
    public final wm0 c;
    public final zs d;
    public final ScheduledExecutorService e;
    public ojc f;
    public int g;
    public volatile int h;

    public sp6(gs4 gs4Var, zs zsVar, sz3 sz3Var, boolean z) {
        this.a = z;
        oyb.k(gs4Var.e != -9223372036854775807L);
        oyb.k(gs4Var.f != -2147483647);
        this.b = gs4Var;
        this.d = zsVar;
        this.c = sz3Var;
        this.e = Executors.newSingleThreadScheduledExecutor();
        this.g = 0;
    }

    @Override // defpackage.at
    public final int a(ii5 ii5Var) {
        if (this.g == 2) {
            ii5Var.b = this.h;
        }
        return this.g;
    }

    public final void b(final Bitmap bitmap, final xu5 xu5Var) {
        try {
            ojc ojcVar = this.f;
            if (ojcVar == null) {
                this.f = this.d.c(xu5Var);
                final int i = 0;
                this.e.schedule(new Runnable(this) { // from class: rp6
                    public final /* synthetic */ sp6 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                this.b.b(bitmap, xu5Var);
                                break;
                            default:
                                this.b.b(bitmap, xu5Var);
                                break;
                        }
                    }
                }, 10L, TimeUnit.MILLISECONDS);
                return;
            }
            int iG = ojcVar.g(bitmap, new je3(r3.f, 0L, this.b.e));
            if (iG == 1) {
                this.h = 100;
                this.f.e();
            } else if (iG == 2) {
                final int i2 = 1;
                this.e.schedule(new Runnable(this) { // from class: rp6
                    public final /* synthetic */ sp6 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                this.b.b(bitmap, xu5Var);
                                break;
                            default:
                                this.b.b(bitmap, xu5Var);
                                break;
                        }
                    }
                }, 10L, TimeUnit.MILLISECONDS);
            } else {
                if (iG != 3) {
                    throw new IllegalStateException();
                }
                this.h = 100;
            }
        } catch (ExportException e) {
            this.d.d(e);
        } catch (RuntimeException e2) {
            this.d.d(ExportException.a(e2, 1000));
        }
    }

    @Override // defpackage.at
    public final zs6 e() {
        return j8c.w0;
    }

    @Override // defpackage.at
    public final void release() {
        this.g = 0;
        this.e.shutdownNow();
    }

    @Override // defpackage.at
    public final void start() {
        this.g = 2;
        gs4 gs4Var = this.b;
        long j = gs4Var.e;
        zs zsVar = this.d;
        zsVar.f(j);
        zsVar.b(1);
        a68 a68Var = gs4Var.a.b;
        a68Var.getClass();
        swb.a(this.c.c(a68Var.a), new mod(18, this), this.e);
    }
}
