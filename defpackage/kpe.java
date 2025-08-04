package defpackage;

import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public class kpe {
    public HashMap A;
    public HashSet B;
    public int e;
    public int f;
    public int g;
    public int h;
    public ws6 l;
    public int m;
    public ws6 n;
    public int o;
    public int p;
    public int q;
    public ws6 r;
    public ipe s;
    public ws6 t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;

    public kpe() {
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        this.l = e8cVar;
        this.m = 0;
        this.n = e8cVar;
        this.o = 0;
        this.p = Integer.MAX_VALUE;
        this.q = Integer.MAX_VALUE;
        this.r = e8cVar;
        this.s = ipe.d;
        this.t = e8cVar;
        this.u = 0;
        this.v = 0;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = new HashMap();
        this.B = new HashSet();
    }

    public static e8c e(String[] strArr) {
        ts6 ts6VarI = ws6.i();
        for (String str : strArr) {
            str.getClass();
            ts6VarI.a(oze.T(str));
        }
        return ts6VarI.j();
    }

    public void a(fpe fpeVar) {
        this.A.put(fpeVar.a, fpeVar);
    }

    public mpe b() {
        return new mpe(this);
    }

    public kpe c() {
        this.A.clear();
        return this;
    }

    public final void d(mpe mpeVar) {
        this.a = mpeVar.a;
        this.b = mpeVar.b;
        this.c = mpeVar.c;
        this.d = mpeVar.d;
        this.e = mpeVar.e;
        this.f = mpeVar.f;
        this.g = mpeVar.g;
        this.h = mpeVar.h;
        this.i = mpeVar.i;
        this.j = mpeVar.j;
        this.k = mpeVar.k;
        this.l = mpeVar.l;
        this.m = mpeVar.m;
        this.n = mpeVar.n;
        this.o = mpeVar.o;
        this.p = mpeVar.p;
        this.q = mpeVar.q;
        this.r = mpeVar.r;
        this.s = mpeVar.s;
        this.t = mpeVar.t;
        this.u = mpeVar.u;
        this.v = mpeVar.v;
        this.w = mpeVar.w;
        this.x = mpeVar.x;
        this.y = mpeVar.y;
        this.z = mpeVar.z;
        this.B = new HashSet(mpeVar.B);
        this.A = new HashMap(mpeVar.A);
    }

    public kpe f(int i, int i2) {
        this.i = i;
        this.j = i2;
        this.k = true;
        return this;
    }
}
