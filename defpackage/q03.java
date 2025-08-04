package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class q03 extends zw5 {
    public final long X;
    public final boolean Y;
    public final long c;
    public final long o;

    public q03(uje ujeVar, long j, long j2) throws IOException {
        super(ujeVar);
        boolean z = false;
        z = false;
        z = false;
        final int i = 1;
        if (ujeVar.i() != 1) {
            final int i2 = z ? 1 : 0;
            throw new IOException(i2) { // from class: com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                /* JADX WARN: Illegal instructions before constructor call */
                {
                    String str = i2 != 0 ? i2 != 1 ? i2 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
                    super(str.length() != 0 ? "Illegal clipping: ".concat(str) : new String("Illegal clipping: "));
                }
            };
        }
        sje sjeVarN = ujeVar.n(0, new sje(), 0L);
        long jMax = Math.max(0L, j);
        if (!sjeVarN.A0 && jMax != 0 && !sjeVarN.w0) {
            throw new IOException(i) { // from class: com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                /* JADX WARN: Illegal instructions before constructor call */
                {
                    String str = i != 0 ? i != 1 ? i != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
                    super(str.length() != 0 ? "Illegal clipping: ".concat(str) : new String("Illegal clipping: "));
                }
            };
        }
        long jMax2 = j2 == Long.MIN_VALUE ? sjeVarN.C0 : Math.max(0L, j2);
        long j3 = sjeVarN.C0;
        if (j3 != -9223372036854775807L) {
            jMax2 = jMax2 > j3 ? j3 : jMax2;
            if (jMax > jMax2) {
                final int i3 = 2;
                throw new IOException(i3) { // from class: com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        String str = i3 != 0 ? i3 != 1 ? i3 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
                        super(str.length() != 0 ? "Illegal clipping: ".concat(str) : new String("Illegal clipping: "));
                    }
                };
            }
        }
        this.c = jMax;
        this.o = jMax2;
        this.X = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
        if (sjeVarN.x0 && (jMax2 == -9223372036854775807L || (j3 != -9223372036854775807L && jMax2 == j3))) {
            z = true;
        }
        this.Y = z;
    }

    @Override // defpackage.zw5, defpackage.uje
    public final pje g(int i, pje pjeVar, boolean z) {
        this.b.g(0, pjeVar, z);
        long j = pjeVar.X - this.c;
        long j2 = this.X;
        pjeVar.h(pjeVar.a, pjeVar.b, 0, j2 == -9223372036854775807L ? -9223372036854775807L : j2 - j, j, v8.Y, false);
        return pjeVar;
    }

    @Override // defpackage.zw5, defpackage.uje
    public final sje n(int i, sje sjeVar, long j) {
        this.b.n(0, sjeVar, 0L);
        long j2 = sjeVar.F0;
        long j3 = this.c;
        sjeVar.F0 = j2 + j3;
        sjeVar.C0 = this.X;
        sjeVar.x0 = this.Y;
        long j4 = sjeVar.B0;
        if (j4 != -9223372036854775807L) {
            long jMax = Math.max(j4, j3);
            sjeVar.B0 = jMax;
            long j5 = this.o;
            if (j5 != -9223372036854775807L) {
                jMax = Math.min(jMax, j5);
            }
            sjeVar.B0 = jMax - j3;
        }
        long jM = mze.M(j3);
        long j6 = sjeVar.X;
        if (j6 != -9223372036854775807L) {
            sjeVar.X = j6 + jM;
        }
        long j7 = sjeVar.Y;
        if (j7 != -9223372036854775807L) {
            sjeVar.Y = j7 + jM;
        }
        return sjeVar;
    }
}
