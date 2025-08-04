package defpackage;

/* loaded from: classes2.dex */
public final class k33 {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final Integer L;
    public final Integer M;
    public final Integer N;
    public final Integer O;
    public final Integer P;
    public final int Q;
    public final int R;
    public final int S;
    public final t97 T;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public /* synthetic */ k33(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, int i32, int i33, int i34, int i35, int i36, int i37, Integer num, Integer num2, Integer num3, Integer num4, int i38) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, i37, (i38 & 32) != 0 ? null : num, (i38 & 64) != 0 ? null : num2, (i38 & 128) != 0 ? null : num3, (i38 & 256) != 0 ? null : num4, (Integer) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k33)) {
            return false;
        }
        k33 k33Var = (k33) obj;
        return this.a == k33Var.a && this.b == k33Var.b && this.c == k33Var.c && this.d == k33Var.d && this.e == k33Var.e && this.f == k33Var.f && this.g == k33Var.g && this.h == k33Var.h && this.i == k33Var.i && this.j == k33Var.j && this.k == k33Var.k && this.l == k33Var.l && this.m == k33Var.m && this.n == k33Var.n && this.o == k33Var.o && this.p == k33Var.p && this.q == k33Var.q && this.r == k33Var.r && this.s == k33Var.s && this.t == k33Var.t && this.u == k33Var.u && this.v == k33Var.v && this.w == k33Var.w && this.x == k33Var.x && this.y == k33Var.y && this.z == k33Var.z && this.A == k33Var.A && this.B == k33Var.B && this.C == k33Var.C && this.D == k33Var.D && this.E == k33Var.E && this.F == k33Var.F && this.G == k33Var.G && this.H == k33Var.H && this.I == k33Var.I && this.J == k33Var.J && this.K == k33Var.K && hhd.f(this.L, k33Var.L) && hhd.f(this.M, k33Var.M) && hhd.f(this.N, k33Var.N) && hhd.f(this.O, k33Var.O) && hhd.f(this.P, k33Var.P);
    }

    public final int hashCode() {
        int iD = c3d.d(this.K, c3d.d(this.J, c3d.d(this.I, c3d.d(this.H, c3d.d(this.G, c3d.d(this.F, c3d.d(this.E, c3d.d(this.D, c3d.d(this.C, c3d.d(this.B, c3d.d(this.A, c3d.d(this.z, c3d.d(this.y, c3d.d(this.x, c3d.d(this.w, c3d.d(this.v, c3d.d(this.u, c3d.d(this.t, c3d.d(this.s, c3d.d(this.r, c3d.d(this.q, c3d.d(this.p, c3d.d(this.o, c3d.d(this.n, c3d.d(this.m, c3d.d(this.l, c3d.d(this.k, c3d.d(this.j, c3d.d(this.i, c3d.d(this.h, c3d.d(this.g, c3d.d(this.f, c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        Integer num = this.L;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.M;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.N;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.O;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.P;
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        return "Colors(accent=" + this.a + ", accentText=" + this.b + ", background=" + this.c + ", bubbleBorderColor=" + wn6.j(new StringBuilder("BubbleBorderColor(_color="), this.d, ")") + ", bubbleBorderHighLight=" + this.e + ", bubbleClickableBackground=" + this.f + ", bubbleControlBackgroundColor=" + wn6.j(new StringBuilder("BubbleControlBackgroundColor(_color="), this.g, ")") + ", bubbleControlsText=" + this.h + ", bubbleDecoratorBackgroundColor=" + wn6.j(new StringBuilder("BubbleDecoratorBackgroundColor(_color="), this.i, ")") + ", bubbleDecoratorText=" + this.j + ", bubbleOuterBorder=" + this.k + ", bubbleSecondaryText=" + this.l + ", buttonTint=" + this.m + ", chatBackground=" + this.n + ", destructive=" + this.o + ", lightBadgeBackground=" + this.p + ", highlightBackground=" + this.q + ", incomingBubbleBackground=" + this.r + ", incomingBubbleBackgroundHighlighted=" + this.s + ", outgoingBubbleBackground=" + this.t + ", outgoingBubbleBackgroundHighlighted=" + this.u + ", primaryText=" + this.v + ", profileBackground=" + this.w + ", secondaryBackground=" + this.x + ", secondaryButton=" + this.y + ", secondaryText=" + this.z + ", separatorBackground=" + this.A + ", statusBarBackground=" + this.B + ", tertiaryText=" + this.C + ", toolbarBackground=" + this.D + ", unreadBackground=" + this.E + ", unreadBackgroundMuted=" + this.F + ", unreadText=" + this.G + ", callAccent=" + this.H + ", callBackground=" + this.I + ", callControl=" + this.J + ", groupCallBackground=" + this.K + ", switchThumb=" + this.L + ", switchThumbChecked=" + this.M + ", switchTrack=" + this.N + ", switchTrackChecked=" + this.O + ", switchTint=" + this.P + ")";
    }

    public k33(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, int i32, int i33, int i34, int i35, int i36, int i37, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = i9;
        this.j = i10;
        this.k = i11;
        this.l = i12;
        this.m = i13;
        this.n = i14;
        this.o = i15;
        this.p = i16;
        this.q = i17;
        this.r = i18;
        this.s = i19;
        this.t = i20;
        this.u = i21;
        this.v = i22;
        this.w = i23;
        this.x = i24;
        this.y = i25;
        this.z = i26;
        this.A = i27;
        this.B = i28;
        this.C = i29;
        this.D = i30;
        this.E = i31;
        this.F = i32;
        this.G = i33;
        this.H = i34;
        this.I = i35;
        this.J = i36;
        this.K = i37;
        this.L = num;
        this.M = num2;
        this.N = num3;
        this.O = num4;
        this.P = num5;
        this.Q = n1g.c0(i4, 0.1f);
        this.R = n1g.c0(i7, 0.5f);
        this.S = n1g.c0(i9, 0.45f);
        this.T = ez3.O(2, new nl1(16, this));
    }
}
