package defpackage;

/* loaded from: classes.dex */
public final class c94 {
    public final l34 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public int j;
    public boolean k;

    public c94(l34 l34Var, int i, int i2, int i3, int i4) {
        a("bufferForPlaybackMs", i3, 0, "0");
        a("bufferForPlaybackAfterRebufferMs", i4, 0, "0");
        a("minBufferMs", i, i3, "bufferForPlaybackMs");
        a("minBufferMs", i, i4, "bufferForPlaybackAfterRebufferMs");
        a("maxBufferMs", i2, i, "minBufferMs");
        a("backBufferDurationMs", 0, 0, "0");
        this.a = l34Var;
        this.b = mze.D(i);
        this.c = mze.D(i2);
        this.d = mze.D(i3);
        this.e = mze.D(i4);
        this.f = -1;
        this.j = 13107200;
        this.g = false;
        this.h = mze.D(0);
        this.i = false;
    }

    public static void a(String str, int i, int i2, String str2) {
        boolean z = i >= i2;
        StringBuilder sb = new StringBuilder(str2.length() + str.length() + 21);
        sb.append(str);
        sb.append(" cannot be less than ");
        sb.append(str2);
        swb.d(sb.toString(), z);
    }

    public final void b(boolean z) {
        int i = this.f;
        if (i == -1) {
            i = 13107200;
        }
        this.j = i;
        this.k = false;
        if (z) {
            l34 l34Var = this.a;
            synchronized (l34Var) {
                if (l34Var.b) {
                    l34Var.c(0);
                }
            }
        }
    }
}
