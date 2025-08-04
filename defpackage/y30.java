package defpackage;

import android.util.SparseArray;
import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class y30 implements ob6 {
    public final h50 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public duf f;
    public n24 g;
    public f50 h;
    public boolean i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public boolean n;
    public boolean o;

    public y30(h50 h50Var, gs4 gs4Var, xu5 xu5Var) throws AudioProcessor$UnhandledAudioFormatException {
        h50 h50Var2 = new h50(xu5Var);
        oyb.c(h50Var2, (h50Var2.c == -1 || h50Var2.a == -1 || h50Var2.b == -1) ? false : true);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            n24 n24Var = new n24(2);
            n24Var.X = byteBufferOrder;
            this.b.add(n24Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        this.f = new duf(h50Var2);
        f50 f50VarK = k(gs4Var, xu5Var, h50Var2, h50Var);
        this.h = f50VarK;
        f50VarK.b();
        h50 h50Var3 = this.h.d;
        this.a = h50Var3;
        oyb.c(h50Var3, h50Var3.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.l = -9223372036854775807L;
    }

    public static f50 k(gs4 gs4Var, xu5 xu5Var, h50 h50Var, h50 h50Var2) throws AudioProcessor$UnhandledAudioFormatException {
        int i;
        a39 a39Var;
        ts6 ts6Var = new ts6(4);
        if (gs4Var.d && xu5Var != null && (a39Var = xu5Var.k) != null) {
            ts6Var.a(new lmd(new rcc(a39Var)));
        }
        ts6Var.e(gs4Var.g.a);
        int i2 = h50Var2.a;
        if (i2 != -1) {
            qld qldVar = new qld();
            qldVar.b = i2;
            ts6Var.a(qldVar);
        }
        int i3 = h50Var2.b;
        if (i3 == 1 || i3 == 2) {
            i12 i12Var = new i12();
            j12 j12VarA = j12.a(1, i3);
            SparseArray sparseArray = i12Var.i;
            sparseArray.put(j12VarA.a, j12VarA);
            j12 j12VarA2 = j12.a(2, i3);
            sparseArray.put(j12VarA2.a, j12VarA2);
            ts6Var.a(i12Var);
        }
        f50 f50Var = new f50(ts6Var.j());
        h50 h50VarA = f50Var.a(h50Var);
        if ((i2 == -1 || i2 == h50VarA.a) && ((i3 == -1 || i3 == h50VarA.b) && ((i = h50Var2.c) == -1 || i == h50VarA.c))) {
            return f50Var;
        }
        throw new AudioProcessor$UnhandledAudioFormatException("Audio can not be modified to match downstream format", h50Var);
    }

    @Override // defpackage.mx9
    public final void b(gs4 gs4Var, long j, xu5 xu5Var, boolean z) {
        if (xu5Var == null) {
            oyb.j("Could not generate silent audio because duration is unknown.", j != -9223372036854775807L);
        } else {
            oyb.k(c49.h(xu5Var.n));
            h50 h50Var = new h50(xu5Var);
            if (h50Var.c != -1 && h50Var.a != -1 && h50Var.b != -1) {
                z = true;
            }
            oyb.j(h50Var, z);
        }
        this.d.add(new x30(gs4Var, j, xu5Var, z));
    }

    @Override // defpackage.ojc
    public final n24 d() {
        if (this.d.isEmpty()) {
            return (n24) this.b.peek();
        }
        return null;
    }

    @Override // defpackage.ojc
    public final boolean f() {
        oyb.k(this.d.isEmpty());
        n24 n24Var = (n24) this.b.remove();
        this.c.add(n24Var);
        this.e.compareAndSet(-9223372036854775807L, n24Var.Z);
        return true;
    }

    public final void i() {
        duf dufVar = this.f;
        long j = this.l;
        long j2 = this.m;
        long jY = j - oze.Y(((h50) dufVar.a).a, j2 / r5.d);
        h50 h50Var = (h50) dufVar.a;
        ((AtomicLong) dufVar.c).addAndGet(h50Var.d * oze.a0(jY, h50Var.a, 1000000L, RoundingMode.CEILING));
        this.n = true;
        if (this.o) {
            this.k = true;
        }
    }

    public final void j(n24 n24Var) {
        n24Var.v();
        n24Var.Z = 0L;
        this.b.add(n24Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.nio.ByteBuffer l() {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y30.l():java.nio.ByteBuffer");
    }

    public final boolean m() {
        ByteBuffer byteBuffer;
        if (!this.i) {
            return false;
        }
        n24 n24Var = this.g;
        if ((n24Var == null || (byteBuffer = n24Var.X) == null || !byteBuffer.hasRemaining()) && !this.f.q() && this.c.isEmpty()) {
            return this.h.f() && !this.h.e();
        }
        return true;
    }

    public final boolean n() {
        if (!this.n) {
            long j = this.l;
            if (j != -9223372036854775807L) {
                long j2 = this.m;
                if (j - oze.Y(((h50) this.f.a).a, j2 / r6.d) > 2000) {
                    return true;
                }
            }
        }
        return false;
    }
}
