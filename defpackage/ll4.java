package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class ll4 extends Thread implements sl4 {
    public final int X;
    public volatile jl4 Y;
    public volatile boolean Z;
    public final pl4 a;
    public final tl4 b;
    public final ol4 c;
    public final boolean o;
    public Exception w0;
    public long x0 = -1;

    public ll4(pl4 pl4Var, tl4 tl4Var, ol4 ol4Var, boolean z, int i, jl4 jl4Var) {
        this.a = pl4Var;
        this.b = tl4Var;
        this.c = ol4Var;
        this.o = z;
        this.X = i;
        this.Y = jl4Var;
    }

    public final void a(boolean z) {
        if (z) {
            this.Y = null;
        }
        if (this.Z) {
            return;
        }
        this.Z = true;
        this.b.cancel();
        interrupt();
    }

    public final void b(float f, long j, long j2) {
        this.c.a = j2;
        this.c.b = f;
        if (j != this.x0) {
            this.x0 = j;
            jl4 jl4Var = this.Y;
            if (jl4Var != null) {
                jl4Var.obtainMessage(11, (int) (j >> 32), (int) j, this).sendToTarget();
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws InterruptedException, IOException {
        try {
            if (this.o) {
                this.b.remove();
            } else {
                long j = -1;
                int i = 0;
                while (!this.Z) {
                    try {
                        this.b.a(this);
                        break;
                    } catch (IOException e) {
                        if (!this.Z) {
                            long j2 = this.c.a;
                            if (j2 != j) {
                                i = 0;
                                j = j2;
                            }
                            int i2 = i + 1;
                            if (i2 > this.X) {
                                throw e;
                            }
                            Thread.sleep(Math.min(i * 1000, 5000));
                            i = i2;
                        }
                    }
                }
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (Exception e2) {
            this.w0 = e2;
        }
        jl4 jl4Var = this.Y;
        if (jl4Var != null) {
            jl4Var.obtainMessage(10, this).sendToTarget();
        }
    }
}
