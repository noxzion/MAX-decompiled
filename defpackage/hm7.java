package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class hm7 {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final gm7 e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final long o;
    public final long p;
    public final long q;
    public final boolean r;

    public hm7(fm7 fm7Var) {
        this.a = fm7Var.a;
        this.b = fm7Var.b;
        this.c = fm7Var.c;
        this.d = fm7Var.d;
        this.e = fm7Var.e;
        this.f = fm7Var.f;
        this.g = fm7Var.g;
        this.h = fm7Var.h;
        this.i = fm7Var.i;
        this.j = fm7Var.j;
        this.k = fm7Var.k;
        this.l = fm7Var.l;
        this.m = fm7Var.m;
        this.n = fm7Var.n;
        this.o = fm7Var.o;
        this.p = fm7Var.p;
        this.q = fm7Var.q;
        this.r = fm7Var.r;
    }

    public final av7 a(ArrayList arrayList) {
        av7 av7Var;
        long j = this.h;
        if (j != -1) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                av7Var = (av7) it.next();
                if (av7Var.c == j) {
                    break;
                }
            }
            av7Var = null;
        } else {
            av7Var = null;
        }
        return (av7Var == null && arrayList.size() == 1) ? (av7) arrayList.get(0) : av7Var;
    }
}
