package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class r03 extends ax5 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public r03(vje vjeVar, long j, long j2) throws IOException {
        super(vjeVar);
        boolean z = false;
        z = false;
        z = false;
        final int i = 1;
        if (vjeVar.i() != 1) {
            final int i2 = z ? 1 : 0;
            throw new IOException(i2) { // from class: androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException
                {
                    super("Illegal clipping: ".concat(i2 != 0 ? i2 != 1 ? i2 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count"));
                }
            };
        }
        tje tjeVarN = vjeVar.n(0, new tje(), 0L);
        long jMax = Math.max(0L, j);
        if (!tjeVarN.k && jMax != 0 && !tjeVarN.h) {
            throw new IOException(i) { // from class: androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException
                {
                    super("Illegal clipping: ".concat(i != 0 ? i != 1 ? i != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count"));
                }
            };
        }
        long jMax2 = j2 == Long.MIN_VALUE ? tjeVarN.m : Math.max(0L, j2);
        long j3 = tjeVarN.m;
        if (j3 != -9223372036854775807L) {
            jMax2 = jMax2 > j3 ? j3 : jMax2;
            if (jMax > jMax2) {
                final int i3 = 2;
                throw new IOException(i3) { // from class: androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException
                    {
                        super("Illegal clipping: ".concat(i3 != 0 ? i3 != 1 ? i3 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count"));
                    }
                };
            }
        }
        this.f = jMax;
        this.g = jMax2;
        this.h = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
        if (tjeVarN.i && (jMax2 == -9223372036854775807L || (j3 != -9223372036854775807L && jMax2 == j3))) {
            z = true;
        }
        this.i = z;
    }

    @Override // defpackage.ax5, defpackage.vje
    public final qje g(int i, qje qjeVar, boolean z) {
        this.e.g(0, qjeVar, z);
        long j = qjeVar.e - this.f;
        long j2 = this.h;
        qjeVar.j(qjeVar.a, qjeVar.b, 0, j2 == -9223372036854775807L ? -9223372036854775807L : j2 - j, j, w8.g, false);
        return qjeVar;
    }

    @Override // defpackage.ax5, defpackage.vje
    public final tje n(int i, tje tjeVar, long j) {
        this.e.n(0, tjeVar, 0L);
        long j2 = tjeVar.p;
        long j3 = this.f;
        tjeVar.p = j2 + j3;
        tjeVar.m = this.h;
        tjeVar.i = this.i;
        long j4 = tjeVar.l;
        if (j4 != -9223372036854775807L) {
            long jMax = Math.max(j4, j3);
            tjeVar.l = jMax;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                jMax = Math.min(jMax, j5);
            }
            tjeVar.l = jMax - j3;
        }
        long jH0 = oze.h0(j3);
        long j6 = tjeVar.e;
        if (j6 != -9223372036854775807L) {
            tjeVar.e = j6 + jH0;
        }
        long j7 = tjeVar.f;
        if (j7 != -9223372036854775807L) {
            tjeVar.f = j7 + jH0;
        }
        return tjeVar;
    }
}
