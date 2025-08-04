package defpackage;

import org.webrtc.PeerConnectionFactory;

/* loaded from: classes2.dex */
public final class rk9 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final PeerConnectionFactory.EnhancerKind e;
    public final String f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final boolean l;
    public final Runnable m;
    public final int n;

    public rk9(boolean z, boolean z2, boolean z3, boolean z4, PeerConnectionFactory.EnhancerKind enhancerKind, String str, int i, int i2, int i3, int i4, int i5, boolean z5, tg0 tg0Var, int i6) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = enhancerKind;
        this.f = str;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.l = z5;
        this.m = tg0Var;
        this.n = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rk9)) {
            return false;
        }
        rk9 rk9Var = (rk9) obj;
        rk9Var.getClass();
        return this.a == rk9Var.a && this.b == rk9Var.b && this.c == rk9Var.c && this.d == rk9Var.d && this.e == rk9Var.e && hhd.f(this.f, rk9Var.f) && this.g == rk9Var.g && this.h == rk9Var.h && this.i == rk9Var.i && this.j == rk9Var.j && this.k == rk9Var.k && this.l == rk9Var.l && hhd.f(this.m, rk9Var.m) && this.n == rk9Var.n;
    }

    public final int hashCode() {
        int iF = th2.f(th2.f(th2.f(th2.f(Boolean.hashCode(false) * 31, 31, this.a), 31, this.b), 31, this.c), 31, this.d);
        PeerConnectionFactory.EnhancerKind enhancerKind = this.e;
        int iHashCode = (iF + (enhancerKind == null ? 0 : enhancerKind.hashCode())) * 31;
        String str = this.f;
        int iF2 = th2.f(am7.a(this.k, am7.a(this.j, am7.a(this.i, am7.a(this.h, am7.a(this.g, (iHashCode + (str == null ? 0 : str.hashCode())) * 31))))), 31, this.l);
        Runnable runnable = this.m;
        int iHashCode2 = (iF2 + (runnable == null ? 0 : runnable.hashCode())) * 31;
        int i = this.n;
        return iHashCode2 + (i != 0 ? hr1.t(i) : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NoiseSuppressorActiveState(noiseSuppressorStuttering=false, serversideBasic=");
        sb.append(this.a);
        sb.append(", serversideAnn=");
        sb.append(this.b);
        sb.append(", clientsidePlatform=");
        sb.append(this.c);
        sb.append(", clientsideAnn=");
        sb.append(this.d);
        sb.append(", enhancerKind=");
        sb.append(this.e);
        sb.append(", filePath=");
        sb.append(this.f);
        sb.append(", inputSampleRate=");
        sb.append(this.g);
        sb.append(", outputSampleRate=");
        sb.append(this.h);
        sb.append(", fallbackTimeLimitMillis=");
        sb.append(this.i);
        sb.append(", fallbackStutterCountMillis=");
        sb.append(this.j);
        sb.append(", fallbackTimeframeMillis=");
        sb.append(this.k);
        sb.append(", logTimings=");
        sb.append(this.l);
        sb.append(", onNoiseSuppressorDisabledDueToStutter=");
        sb.append(this.m);
        sb.append(", kind=");
        int i = this.n;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "PIPELINE" : "BASELINE" : "NONE");
        sb.append(")");
        return sb.toString();
    }
}
