package defpackage;

import android.text.Layout;

/* loaded from: classes.dex */
public final class yse {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public jfe r;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(yse yseVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (yseVar != null) {
            if (!this.c && yseVar.c) {
                this.b = yseVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = yseVar.h;
            }
            if (this.i == -1) {
                this.i = yseVar.i;
            }
            if (this.a == null && (str = yseVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = yseVar.f;
            }
            if (this.g == -1) {
                this.g = yseVar.g;
            }
            if (this.n == -1) {
                this.n = yseVar.n;
            }
            if (this.o == null && (alignment2 = yseVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = yseVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = yseVar.q;
            }
            if (this.j == -1) {
                this.j = yseVar.j;
                this.k = yseVar.k;
            }
            if (this.r == null) {
                this.r = yseVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = yseVar.s;
            }
            if (!this.e && yseVar.e) {
                this.d = yseVar.d;
                this.e = true;
            }
            if (this.m != -1 || (i = yseVar.m) == -1) {
                return;
            }
            this.m = i;
        }
    }
}
