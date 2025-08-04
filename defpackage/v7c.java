package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class v7c extends mb8 implements t7c {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public s7c l;
    public final /* synthetic */ x7c n;
    public int j = -1;
    public int m = -1;

    public v7c(x7c x7cVar, String str) {
        this.n = x7cVar;
        this.f = str;
    }

    @Override // defpackage.t7c
    public final int a() {
        return this.m;
    }

    @Override // defpackage.t7c
    public final void b(s7c s7cVar) {
        u7c u7cVar = new u7c(this);
        this.l = s7cVar;
        int i = s7cVar.e;
        s7cVar.e = i + 1;
        int i2 = s7cVar.d;
        s7cVar.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        s7cVar.b(11, i2, i, null, bundle);
        s7cVar.h.put(i2, u7cVar);
        this.m = i;
        if (this.i) {
            s7cVar.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                s7cVar.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                s7cVar.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // defpackage.t7c
    public final void c() {
        s7c s7cVar = this.l;
        if (s7cVar != null) {
            int i = this.m;
            int i2 = s7cVar.d;
            s7cVar.d = i2 + 1;
            s7cVar.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // defpackage.nb8
    public final void d() {
        x7c x7cVar = this.n;
        x7cVar.z0.remove(this);
        c();
        x7cVar.m();
    }

    @Override // defpackage.nb8
    public final void e() {
        this.i = true;
        s7c s7cVar = this.l;
        if (s7cVar != null) {
            s7cVar.a(this.m);
        }
    }

    @Override // defpackage.nb8
    public final void f(int i) {
        s7c s7cVar = this.l;
        if (s7cVar != null) {
            s7cVar.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // defpackage.nb8
    public final void g() {
        h(0);
    }

    @Override // defpackage.nb8
    public final void h(int i) {
        this.i = false;
        s7c s7cVar = this.l;
        if (s7cVar != null) {
            int i2 = this.m;
            Bundle bundleG = wn6.g(i, "unselectReason");
            int i3 = s7cVar.d;
            s7cVar.d = i3 + 1;
            s7cVar.b(6, i3, i2, null, bundleG);
        }
    }

    @Override // defpackage.nb8
    public final void i(int i) {
        s7c s7cVar = this.l;
        if (s7cVar != null) {
            s7cVar.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // defpackage.mb8
    public final String j() {
        return this.g;
    }

    @Override // defpackage.mb8
    public final String k() {
        return this.h;
    }

    @Override // defpackage.mb8
    public final void m(String str) {
        s7c s7cVar = this.l;
        if (s7cVar != null) {
            int i = this.m;
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = s7cVar.d;
            s7cVar.d = i2 + 1;
            s7cVar.b(12, i2, i, null, bundle);
        }
    }

    @Override // defpackage.mb8
    public final void n(String str) {
        s7c s7cVar = this.l;
        if (s7cVar != null) {
            int i = this.m;
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = s7cVar.d;
            s7cVar.d = i2 + 1;
            s7cVar.b(13, i2, i, null, bundle);
        }
    }

    @Override // defpackage.mb8
    public final void o(List list) {
        s7c s7cVar = this.l;
        if (s7cVar != null) {
            int i = this.m;
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = s7cVar.d;
            s7cVar.d = i2 + 1;
            s7cVar.b(14, i2, i, null, bundle);
        }
    }
}
