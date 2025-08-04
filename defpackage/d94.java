package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import org.apache.http.entity.ContentLengthStrategy;

/* loaded from: classes.dex */
public final class d94 implements pi7 {
    public final l34 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final HashMap j;
    public long k;

    public d94(l34 l34Var, int i, int i2, int i3, int i4, boolean z) {
        l("bufferForPlaybackMs", i3, 0, "0");
        l("bufferForPlaybackAfterRebufferMs", i4, 0, "0");
        l("minBufferMs", i, i3, "bufferForPlaybackMs");
        l("minBufferMs", i, i4, "bufferForPlaybackAfterRebufferMs");
        l("maxBufferMs", i2, i, "minBufferMs");
        l("backBufferDurationMs", 0, 0, "0");
        this.a = l34Var;
        this.b = oze.S(i);
        this.c = oze.S(i2);
        this.d = oze.S(i3);
        this.e = oze.S(i4);
        this.f = -1;
        this.g = z;
        this.h = oze.S(0);
        this.i = false;
        this.j = new HashMap();
        this.k = -1L;
    }

    public static void l(String str, int i, int i2, String str2) {
        oyb.c(str + " cannot be less than " + str2, i >= i2);
    }

    @Override // defpackage.pi7
    public final boolean a() {
        return this.i;
    }

    @Override // defpackage.pi7
    public final void c(cza czaVar) {
        if (this.j.remove(czaVar) != null) {
            boolean zIsEmpty = this.j.isEmpty();
            l34 l34Var = this.a;
            if (zIsEmpty) {
                synchronized (l34Var) {
                    if (l34Var.b) {
                        l34Var.c(0);
                    }
                }
            } else {
                l34Var.c(m());
            }
        }
        if (this.j.isEmpty()) {
            this.k = -1L;
        }
    }

    @Override // defpackage.pi7
    public final void d(cza czaVar) {
        if (this.j.remove(czaVar) != null) {
            boolean zIsEmpty = this.j.isEmpty();
            l34 l34Var = this.a;
            if (!zIsEmpty) {
                l34Var.c(m());
                return;
            }
            synchronized (l34Var) {
                if (l34Var.b) {
                    l34Var.c(0);
                }
            }
        }
    }

    @Override // defpackage.pi7
    public final long f() {
        return this.h;
    }

    @Override // defpackage.pi7
    public final void g(cza czaVar) {
        long id = Thread.currentThread().getId();
        long j = this.k;
        oyb.j("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        this.k = id;
        HashMap map = this.j;
        if (!map.containsKey(czaVar)) {
            map.put(czaVar, new b94());
        }
        b94 b94Var = (b94) map.get(czaVar);
        b94Var.getClass();
        int i = this.f;
        if (i == -1) {
            i = 13107200;
        }
        b94Var.b = i;
        b94Var.a = false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.pi7
    public final void h(cza czaVar, qi0[] qi0VarArr, g55[] g55VarArr) {
        b94 b94Var = (b94) this.j.get(czaVar);
        b94Var.getClass();
        int iMax = this.f;
        if (iMax == -1) {
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = 13107200;
                if (i < qi0VarArr.length) {
                    if (g55VarArr[i] != null) {
                        switch (qi0VarArr[i].b) {
                            case ContentLengthStrategy.CHUNKED /* -2 */:
                                i3 = 0;
                                i2 += i3;
                                break;
                            case -1:
                            default:
                                throw new IllegalArgumentException();
                            case 0:
                                i3 = 144310272;
                                i2 += i3;
                                break;
                            case 1:
                                i2 += i3;
                                break;
                            case 2:
                                i3 = 131072000;
                                i2 += i3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                i3 = 131072;
                                i2 += i3;
                                break;
                        }
                    }
                    i++;
                } else {
                    iMax = Math.max(13107200, i2);
                }
            }
        }
        b94Var.b = iMax;
        boolean zIsEmpty = this.j.isEmpty();
        l34 l34Var = this.a;
        if (!zIsEmpty) {
            l34Var.c(m());
            return;
        }
        synchronized (l34Var) {
            if (l34Var.b) {
                l34Var.c(0);
            }
        }
    }

    @Override // defpackage.pi7
    public final boolean i(oi7 oi7Var) {
        b94 b94Var = (b94) this.j.get(oi7Var.a);
        b94Var.getClass();
        boolean z = true;
        boolean z2 = this.a.a() >= m();
        float f = oi7Var.c;
        long j = this.c;
        long jMin = this.b;
        if (f > 1.0f) {
            jMin = Math.min(oze.A(f, jMin), j);
        }
        long jMax = Math.max(jMin, 500000L);
        long j2 = oi7Var.b;
        if (j2 < jMax) {
            if (!this.g && z2) {
                z = false;
            }
            b94Var.a = z;
            if (!z && j2 < 500000) {
                ez3.j0("Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j2 >= j || z2) {
            b94Var.a = false;
        }
        return b94Var.a;
    }

    @Override // defpackage.pi7
    public final l34 j() {
        return this.a;
    }

    @Override // defpackage.pi7
    public final boolean k(oi7 oi7Var) {
        long jE = oze.E(oi7Var.c, oi7Var.b);
        long jMin = oi7Var.d ? this.e : this.d;
        long j = oi7Var.e;
        if (j != -9223372036854775807L) {
            jMin = Math.min(j / 2, jMin);
        }
        return jMin <= 0 || jE >= jMin || (!this.g && this.a.a() >= m());
    }

    public final int m() {
        Iterator it = this.j.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((b94) it.next()).b;
        }
        return i;
    }
}
