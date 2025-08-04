package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class w7c extends nb8 implements t7c {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public s7c f;
    public int g;
    public final /* synthetic */ x7c h;

    public w7c(x7c x7cVar, String str, String str2) {
        this.h = x7cVar;
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.t7c
    public final int a() {
        return this.g;
    }

    @Override // defpackage.t7c
    public final void b(s7c s7cVar) {
        this.f = s7cVar;
        int i = s7cVar.e;
        s7cVar.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = s7cVar.d;
        s7cVar.d = i2 + 1;
        s7cVar.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            s7cVar.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                s7cVar.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                s7cVar.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // defpackage.t7c
    public final void c() {
        s7c s7cVar = this.f;
        if (s7cVar != null) {
            int i = this.g;
            int i2 = s7cVar.d;
            s7cVar.d = i2 + 1;
            s7cVar.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // defpackage.nb8
    public final void d() {
        x7c x7cVar = this.h;
        x7cVar.z0.remove(this);
        c();
        x7cVar.m();
    }

    @Override // defpackage.nb8
    public final void e() {
        this.c = true;
        s7c s7cVar = this.f;
        if (s7cVar != null) {
            s7cVar.a(this.g);
        }
    }

    @Override // defpackage.nb8
    public final void f(int i) {
        s7c s7cVar = this.f;
        if (s7cVar != null) {
            s7cVar.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // defpackage.nb8
    public final void g() {
        h(0);
    }

    @Override // defpackage.nb8
    public final void h(int i) {
        this.c = false;
        s7c s7cVar = this.f;
        if (s7cVar != null) {
            int i2 = this.g;
            Bundle bundleG = wn6.g(i, "unselectReason");
            int i3 = s7cVar.d;
            s7cVar.d = i3 + 1;
            s7cVar.b(6, i3, i2, null, bundleG);
        }
    }

    @Override // defpackage.nb8
    public final void i(int i) {
        s7c s7cVar = this.f;
        if (s7cVar != null) {
            s7cVar.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
