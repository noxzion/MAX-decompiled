package defpackage;

import android.os.Handler;

/* loaded from: classes.dex */
public final class k4b implements nc7 {
    public static final k4b w0 = new k4b();
    public Handler X;
    public int a;
    public int b;
    public boolean c = true;
    public boolean o = true;
    public final pc7 Y = new pc7(this);
    public final eq6 Z = new eq6(27, this);

    @Override // defpackage.nc7
    public final pc7 R() {
        return this.Y;
    }

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (!this.c) {
                this.X.removeCallbacks(this.Z);
            } else {
                this.Y.d(nb7.ON_RESUME);
                this.c = false;
            }
        }
    }
}
