package defpackage;

import android.util.Pair;
import android.view.Surface;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class m8f {
    public final l13 a;
    public final xu5 b;
    public final List c;
    public final iqe d;
    public final s39 e;
    public final String f;
    public final int g;
    public p4e h;
    public volatile w54 i;
    public volatile int j;
    public volatile boolean k;

    public m8f(l13 l13Var, xu5 xu5Var, ws6 ws6Var, iqe iqeVar, s39 s39Var) {
        z23 z23Var = xu5Var.A;
        oyb.d(z23Var != null);
        this.a = l13Var;
        this.b = xu5Var;
        this.c = ws6Var;
        this.d = iqeVar;
        this.e = s39Var;
        String str = xu5Var.n;
        str.getClass();
        String str2 = iqeVar.c;
        String str3 = "video/hevc";
        if (str2 != null) {
            str = str2;
        } else if (c49.i(str)) {
            str = "video/hevc";
        }
        int i = iqeVar.d;
        if (i != 0 || !z23.g(z23Var) || !by4.g(str, z23Var).isEmpty()) {
            str3 = str;
        } else if (by4.g("video/hevc", z23Var).isEmpty()) {
            i = 2;
            str3 = str;
        }
        Pair pairCreate = Pair.create(str3, Integer.valueOf(i));
        this.f = (String) pairCreate.first;
        this.g = ((Integer) pairCreate.second).intValue();
    }

    public final p4e a(int i, int i2) {
        z23 z23Var;
        if (this.k) {
            return null;
        }
        p4e p4eVar = this.h;
        if (p4eVar != null) {
            return p4eVar;
        }
        if (i < i2) {
            this.j = 90;
            i2 = i;
            i = i2;
        }
        if (this.b.w % 180 == this.j % 180) {
            this.j = this.b.w;
        }
        uu5 uu5Var = new uu5();
        uu5Var.s = i;
        uu5Var.t = i2;
        uu5Var.v = 0;
        uu5Var.u = this.b.v;
        uu5Var.m = c49.l(this.f);
        xu5 xu5Var = this.b;
        if ((!z23.g(xu5Var.A) || this.g == 0) && !z23.i.equals(xu5Var.A)) {
            z23Var = xu5Var.A;
            z23Var.getClass();
        } else {
            z23Var = z23.h;
        }
        uu5Var.z = z23Var;
        uu5Var.i = this.b.j;
        xu5 xu5Var2 = new xu5(uu5Var);
        l13 l13Var = this.a;
        uu5 uu5VarA = xu5Var2.a();
        uu5VarA.m = c49.l(qjc.i(xu5Var2, this.c));
        this.i = l13Var.n(new xu5(uu5VarA));
        xu5 xu5Var3 = this.i.c;
        s39 s39Var = this.e;
        iqe iqeVar = this.d;
        boolean z = this.j != 0;
        int i3 = this.g;
        wx wxVarA = iqeVar.a();
        if (iqeVar.d != i3) {
            wxVarA.b = i3;
        }
        if (!oze.a(xu5Var2.n, xu5Var3.n)) {
            wxVarA.d(xu5Var3.n);
        }
        if (z) {
            int i4 = xu5Var2.t;
            int i5 = xu5Var3.t;
            if (i4 != i5) {
                wxVarA.a = i5;
            }
        } else {
            int i6 = xu5Var2.u;
            int i7 = xu5Var3.u;
            if (i6 != i7) {
                wxVarA.a = i7;
            }
        }
        s39Var.h(wxVarA.a());
        Surface surface = this.i.e;
        oyb.l(surface);
        this.h = new p4e(surface, xu5Var3.t, xu5Var3.u, this.j);
        if (this.k) {
            this.i.h();
        }
        return this.h;
    }

    public final void b() {
        if (this.i != null) {
            w54 w54Var = this.i;
            if (!w54Var.i.get()) {
                try {
                    Thread.sleep(30L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            LinkedHashMap linkedHashMap = b24.a;
            try {
                synchronized (b24.class) {
                    synchronized (b24.class) {
                    }
                    w54Var.d.signalEndOfInputStream();
                }
                w54Var.d.signalEndOfInputStream();
            } catch (RuntimeException e) {
                ez3.u(e, "MediaCodec error");
                throw w54Var.a(e);
            }
        }
    }
}
