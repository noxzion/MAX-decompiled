package defpackage;

import org.apache.http.entity.ContentLengthStrategy;

/* loaded from: classes2.dex */
public final class e49 implements pi7 {
    public final l34 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public int g;

    public e49(ve veVar) {
        String name = e49.class.getName();
        this.a = new l34(1);
        this.b = veVar.a * 1000;
        this.c = veVar.b * 1000;
        this.d = veVar.c * 1000;
        this.e = veVar.d * 1000;
        this.f = veVar.e;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, toString(), null);
        }
    }

    @Override // defpackage.pi7
    public final boolean a() {
        return false;
    }

    @Override // defpackage.pi7
    public final boolean b(long j) {
        char c = j > this.c ? (char) 0 : j < this.b ? (char) 2 : (char) 1;
        return c == 2 || (c == 1 && !(this.a.a() >= this.g));
    }

    @Override // defpackage.pi7
    public final void c(cza czaVar) {
        this.g = 0;
        l34 l34Var = this.a;
        synchronized (l34Var) {
            if (l34Var.b) {
                l34Var.c(0);
            }
        }
    }

    @Override // defpackage.pi7
    public final void d(cza czaVar) {
        this.g = 0;
        l34 l34Var = this.a;
        synchronized (l34Var) {
            if (l34Var.b) {
                l34Var.c(0);
            }
        }
    }

    @Override // defpackage.pi7
    public final boolean e(long j, boolean z) {
        long j2 = z ? this.e : this.d;
        return j2 <= 0 || j >= j2;
    }

    @Override // defpackage.pi7
    public final long f() {
        return 0L;
    }

    @Override // defpackage.pi7
    public final void g(cza czaVar) {
        this.g = 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.pi7
    public final void h(cza czaVar, qi0[] qi0VarArr, g55[] g55VarArr) {
        int i;
        int i2;
        this.g = 0;
        int length = qi0VarArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            g55 g55Var = g55VarArr[i3];
            if (g55Var != null) {
                xu5 xu5VarJ = g55Var.j();
                int i4 = this.g;
                int i5 = xu5VarJ.o;
                if (i5 == -1) {
                    int i6 = qi0VarArr[i3].b;
                    i = 65536;
                    switch (i6) {
                        case ContentLengthStrategy.CHUNKED /* -2 */:
                            i = 0;
                            break;
                        case -1:
                        default:
                            throw new IllegalArgumentException(wn6.h(i6, "Unexpected type of the track="));
                        case 0:
                            i2 = 5373952;
                            i = i2;
                            break;
                        case 1:
                        case 3:
                            break;
                        case 2:
                            i2 = 5242880;
                            i = i2;
                            break;
                        case 4:
                        case 5:
                        case 6:
                            i = 131072;
                            break;
                    }
                } else {
                    i = this.f * i5;
                }
                this.g = i4 + i;
            }
        }
        this.a.c(this.g);
    }

    @Override // defpackage.pi7
    public final l34 j() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MinSizeLoadControl(\n        minBufferUs=");
        sb.append(this.b);
        sb.append("\n        maxBufferUs=");
        sb.append(this.c);
        sb.append("\n        playbackBufferUs=");
        sb.append(this.d);
        sb.append("\n        playbackBufferAfterRebufferUs=");
        sb.append(this.e);
        sb.append("\n        formatMaxInputSizeScaleUpFactor=");
        return wn6.j(sb, this.f, "\n        )\n        ");
    }
}
