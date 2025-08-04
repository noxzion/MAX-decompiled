package defpackage;

import android.text.Layout;

/* loaded from: classes.dex */
public final class zse {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public kfe r;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(zse zseVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (zseVar != null) {
            if (!this.c && zseVar.c) {
                this.b = zseVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = zseVar.h;
            }
            if (this.i == -1) {
                this.i = zseVar.i;
            }
            if (this.a == null && (str = zseVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = zseVar.f;
            }
            if (this.g == -1) {
                this.g = zseVar.g;
            }
            if (this.n == -1) {
                this.n = zseVar.n;
            }
            if (this.o == null && (alignment2 = zseVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = zseVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = zseVar.q;
            }
            if (this.j == -1) {
                this.j = zseVar.j;
                this.k = zseVar.k;
            }
            if (this.r == null) {
                this.r = zseVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = zseVar.s;
            }
            if (!this.e && zseVar.e) {
                this.d = zseVar.d;
                this.e = true;
            }
            if (this.m != -1 || (i = zseVar.m) == -1) {
                return;
            }
            this.m = i;
        }
    }
}
