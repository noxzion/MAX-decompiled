package defpackage;

import android.os.Looper;
import androidx.media3.transformer.ExportException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class fyc implements at, zs {
    public static final xu5 z;
    public final ws6 a;
    public final boolean b;
    public final boolean c;
    public final ys d;
    public final s93 e;
    public final zs f;
    public final h8e g;
    public final HashMap h;
    public final HashMap i;
    public final ts6 j;
    public final AtomicInteger k;
    public final AtomicInteger l;
    public boolean m;
    public int n;
    public at o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public volatile boolean u;
    public volatile long v;
    public volatile long w;
    public volatile long x;
    public volatile boolean y;

    static {
        uu5 uu5Var = new uu5();
        uu5Var.m = c49.l("audio/mp4a-latm");
        uu5Var.B = 44100;
        uu5Var.A = 2;
        z = uu5Var.a();
    }

    public fyc(hs4 hs4Var, boolean z2, ys ysVar, s93 s93Var, nqe nqeVar, z7e z7eVar, Looper looper) {
        ws6 ws6Var = hs4Var.a;
        this.a = ws6Var;
        this.b = hs4Var.b;
        this.c = z2;
        this.d = ysVar;
        this.e = s93Var;
        this.f = nqeVar;
        this.g = z7eVar.a(looper, null);
        this.h = new HashMap();
        this.i = new HashMap();
        this.j = new ts6(4);
        this.k = new AtomicInteger();
        this.l = new AtomicInteger();
        this.m = true;
        this.o = ysVar.l((gs4) ws6Var.get(0), looper, this, s93Var);
    }

    @Override // defpackage.at
    public final int a(ii5 ii5Var) {
        if (this.b) {
            return 3;
        }
        int iA = this.o.a(ii5Var);
        int size = this.a.size();
        if (size == 1 || iA == 0) {
            return iA;
        }
        int i = (this.n * 100) / size;
        if (iA == 2) {
            i += ii5Var.b / size;
        }
        ii5Var.b = i;
        return 2;
    }

    @Override // defpackage.zs
    public final void b(int i) {
        this.k.set(i);
        this.l.set(i);
    }

    @Override // defpackage.zs
    public final ojc c(xu5 xu5Var) {
        eyc eycVar;
        int iR = pfa.r(xu5Var.n);
        oze.H(iR);
        LinkedHashMap linkedHashMap = b24.a;
        synchronized (b24.class) {
        }
        if (this.m) {
            ojc ojcVarC = this.f.c(xu5Var);
            if (ojcVarC == null) {
                return null;
            }
            eycVar = new eyc(this, ojcVarC, iR);
            this.h.put(Integer.valueOf(iR), eycVar);
            if (this.c && this.k.get() == 1 && iR == 2) {
                zs zsVar = this.f;
                uu5 uu5VarA = z.a();
                uu5VarA.m = c49.l("audio/raw");
                uu5VarA.C = 2;
                ojc ojcVarC2 = zsVar.c(new xu5(uu5VarA));
                oyb.l(ojcVarC2);
                this.h.put(1, new eyc(this, ojcVarC2, iR));
            }
        } else {
            oyb.j("Inputs with no video track are not supported when the output contains a video track", !(this.k.get() == 1 && iR == 1 && this.h.size() == 2));
            eycVar = (eyc) this.h.get(Integer.valueOf(iR));
            Locale locale = Locale.US;
            oyb.m(eycVar, "The preceding MediaItem does not contain any track of type " + iR + ". If the Composition contains a sequence that starts with items without audio tracks (like images), followed by items with audio tracks, Composition.Builder.experimentalSetForceAudioTrack() needs to be set to true.");
        }
        i(iR, xu5Var);
        if (this.k.get() == 1 && this.h.size() == 2) {
            Iterator it = this.h.entrySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) ((Map.Entry) it.next()).getKey()).intValue();
                if (iR != iIntValue) {
                    i(iIntValue, null);
                }
            }
        }
        return eycVar;
    }

    @Override // defpackage.zs
    public final void d(ExportException exportException) {
        this.f.d(exportException);
    }

    @Override // defpackage.at
    public final zs6 e() {
        return this.o.e();
    }

    @Override // defpackage.zs
    public final void f(long j) {
        oyb.c("Could not retrieve required duration for EditedMediaItem " + this.n, j != -9223372036854775807L || this.n == this.a.size() - 1);
        this.w = ((gs4) this.a.get(this.n)).b(j);
        this.v = j;
        if (this.a.size() != 1 || this.b) {
            return;
        }
        this.f.f(this.w);
    }

    @Override // defpackage.zs
    public final boolean g(int i, xu5 xu5Var) {
        int i2 = 0;
        boolean z2 = pfa.r(xu5Var.n) == 1;
        LinkedHashMap linkedHashMap = b24.a;
        synchronized (b24.class) {
        }
        if (!this.m) {
            return z2 ? this.q : this.r;
        }
        if (this.c && this.k.get() == 1 && !z2) {
            i2 = 1;
        }
        if (!this.p) {
            this.f.b(this.k.get() + i2);
            this.p = true;
        }
        boolean zG = this.f.g(i, xu5Var);
        if (z2) {
            this.q = zG;
        } else {
            this.r = zG;
        }
        if (i2 != 0) {
            this.f.g(2, z);
            this.q = true;
        }
        return zG;
    }

    public final void h() {
        int i = this.s;
        ws6 ws6Var = this.a;
        int size = ws6Var.size() * i;
        int i2 = this.n;
        if (size + i2 >= this.t) {
            l68 l68Var = ((gs4) ws6Var.get(i2)).a;
            zs6 zs6VarE = this.o.e();
            this.j.a(new n55((String) zs6VarE.get(1), (String) zs6VarE.get(2)));
            this.t++;
        }
    }

    public final void i(int i, xu5 xu5Var) {
        mx9 mx9Var = (mx9) this.i.get(Integer.valueOf(i));
        if (mx9Var == null) {
            return;
        }
        mx9Var.b((gs4) this.a.get(this.n), (i == 1 && this.b && this.q) ? -9223372036854775807L : this.v, xu5Var, this.n == this.a.size() - 1);
    }

    public final void j(long j, boolean z2) {
        this.x = j;
        this.y = z2;
    }

    @Override // defpackage.at
    public final void release() {
        this.o.release();
        this.u = true;
    }

    @Override // defpackage.at
    public final void start() {
        this.o.start();
        if (this.a.size() > 1 || this.b) {
            this.f.f(-9223372036854775807L);
        }
    }
}
