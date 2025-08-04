package defpackage;

import android.util.SparseLongArray;
import androidx.media3.common.VideoFrameProcessingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class xw2 implements vy3, wy3, g1e, l4f, f75, g75, h75, i75, d28 {
    public final /* synthetic */ int a;
    public long b;
    public Object c;

    public /* synthetic */ xw2(int i, Object obj) {
        this.a = i;
        this.c = obj;
    }

    @Override // defpackage.vy3
    public boolean A() {
        switch (this.a) {
        }
        return true;
    }

    @Override // defpackage.h75
    public ape B(int i, int i2) {
        return ((h75) this.c).B(i, i2);
    }

    @Override // defpackage.vy3
    public long C() {
        switch (this.a) {
        }
        return 0L;
    }

    @Override // defpackage.vy3
    public long D(long j) {
        switch (this.a) {
            case 2:
                return ((by2) this.c).a;
            default:
                return ((cy2) this.c).a;
        }
    }

    @Override // defpackage.vy3
    public long E(long j, long j2) {
        switch (this.a) {
            case 2:
                return ((by2) this.c).a;
            default:
                return ((cy2) this.c).a;
        }
    }

    @Override // defpackage.l4f
    public void F(long j) {
        vhd vhdVar = (vhd) this.c;
        if (vhdVar.A0) {
            c(new VideoFrameProcessingException("onOutputFrameAvailableForRendering() received after onEnded()"));
            return;
        }
        if (j == 0) {
            vhdVar.C0 = true;
        }
        this.b = j;
        ((vhd) this.c).Y.execute(new q50(this, j, 7));
    }

    @Override // defpackage.l4f
    public void J() {
    }

    @Override // defpackage.h75
    public void K(utc utcVar) {
        ((h75) this.c).K(new kqd(this, utcVar));
    }

    @Override // defpackage.l4f
    public void L() {
        vhd vhdVar = (vhd) this.c;
        if (vhdVar.A0) {
            c(new VideoFrameProcessingException("onEnded() received multiple times"));
            return;
        }
        vhdVar.A0 = true;
        vhdVar.Y.execute(new pzb(17, this));
    }

    @Override // defpackage.i75
    public void M(vtc vtcVar) {
        ((i75) this.c).M(new lqd(this, vtcVar, vtcVar));
    }

    public void P(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        xw2 xw2Var = (xw2) this.c;
        if (xw2Var != null) {
            xw2Var.P(i - 64);
        }
    }

    public int Q(int i) {
        xw2 xw2Var = (xw2) this.c;
        if (xw2Var == null) {
            if (i >= 64) {
                return Long.bitCount(this.b);
            }
            return Long.bitCount(((1 << i) - 1) & this.b);
        }
        if (i < 64) {
            return Long.bitCount(((1 << i) - 1) & this.b);
        }
        return Long.bitCount(this.b) + xw2Var.Q(i - 64);
    }

    public void R() {
        if (((xw2) this.c) == null) {
            this.c = new xw2(0);
        }
    }

    public boolean S(int i) {
        if (i < 64) {
            return ((1 << i) & this.b) != 0;
        }
        R();
        return ((xw2) this.c).S(i - 64);
    }

    public int T(long j) {
        long jU = U();
        long jO = 0;
        int i = 0;
        gg ggVar = (gg) this.c;
        if (jU == 0) {
            long jO2 = 0;
            while (true) {
                jO2 += ggVar.o(i);
                int i2 = i + 1;
                if (0 < jO2) {
                    return i;
                }
                i = i2;
            }
        } else {
            if (ggVar.I() != 0 && j / jU >= ggVar.I()) {
                return -1;
            }
            long j2 = j % jU;
            while (true) {
                jO += ggVar.o(i);
                int i3 = i + 1;
                if (j2 < jO) {
                    return i;
                }
                i = i3;
            }
        }
    }

    public long U() {
        long j = this.b;
        if (j != -1) {
            return j;
        }
        this.b = 0L;
        int iC = ((gg) this.c).c();
        for (int i = 0; i < iC; i++) {
            this.b += r0.o(i);
        }
        return this.b;
    }

    public long V(long j) {
        long jU = U();
        long jO = 0;
        if (jU == 0) {
            return -1L;
        }
        gg ggVar = (gg) this.c;
        if (!(ggVar.I() == 0) && j / jU >= ggVar.I()) {
            return -1L;
        }
        long j2 = j % jU;
        int iC = ggVar.c();
        for (int i = 0; i < iC && jO <= j2; i++) {
            jO += ggVar.o(i);
        }
        return (jO - j2) + j;
    }

    public void W(int i, boolean z) {
        if (i >= 64) {
            R();
            ((xw2) this.c).W(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            b0(i);
        } else {
            P(i);
        }
        if (z2 || ((xw2) this.c) != null) {
            R();
            ((xw2) this.c).W(0, z2);
        }
    }

    public void X(String str) {
        long seconds = TimeUnit.NANOSECONDS.toSeconds(System.nanoTime() - this.b);
        float nanos = (r0 - TimeUnit.SECONDS.toNanos(seconds)) / TimeUnit.MILLISECONDS.toNanos(1L);
        ((xwb) this.c).log("OKRTCCall", me4.i(str, " completed in ", seconds == 0 ? String.format(Locale.ROOT, "%.1f ms", Float.valueOf(nanos)) : String.format(Locale.ROOT, "%d seconds and %.1f ms", Long.valueOf(seconds), Float.valueOf(nanos))));
    }

    public ye6 Y() {
        ArrayList arrayList = new ArrayList(20);
        while (true) {
            String strG = ((at0) this.c).G(this.b);
            this.b -= strG.length();
            if (strG.length() == 0) {
                break;
            }
            int iZ = h0e.Z(strG, ':', 1, false, 4);
            if (iZ != -1) {
                String strSubstring = strG.substring(0, iZ);
                String strSubstring2 = strG.substring(iZ + 1);
                arrayList.add(strSubstring);
                arrayList.add(h0e.B0(strSubstring2).toString());
            } else if (strG.charAt(0) == ':') {
                String strSubstring3 = strG.substring(1);
                arrayList.add("");
                arrayList.add(h0e.B0(strSubstring3).toString());
            } else {
                arrayList.add("");
                arrayList.add(h0e.B0(strG).toString());
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return new ye6((String[]) array);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public boolean Z(int i) {
        if (i >= 64) {
            R();
            return ((xw2) this.c).Z(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        xw2 xw2Var = (xw2) this.c;
        if (xw2Var != null) {
            if (xw2Var.S(0)) {
                b0(63);
            }
            ((xw2) this.c).Z(0);
        }
        return z;
    }

    public void a0() {
        this.b = 0L;
        xw2 xw2Var = (xw2) this.c;
        if (xw2Var != null) {
            xw2Var.a0();
        }
    }

    @Override // defpackage.vy3
    public long b(long j) {
        switch (this.a) {
            case 2:
                return ((by2) this.c).e[(int) j] - this.b;
            default:
                return ((cy2) this.c).X[(int) j] - this.b;
        }
    }

    public void b0(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            R();
            ((xw2) this.c).b0(i - 64);
        }
    }

    @Override // defpackage.l4f
    public void c(VideoFrameProcessingException videoFrameProcessingException) {
        ((vhd) this.c).Y.execute(new sbc(this, 20, videoFrameProcessingException));
    }

    public void c0(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.c;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        if (j2 == -9223372036854775807L || j > j2) {
            sparseLongArray.put(i, j);
            if (j2 == -9223372036854775807L || j2 == this.b) {
                int i2 = oze.a;
                if (sparseLongArray.size() == 0) {
                    throw new NoSuchElementException();
                }
                long jMin = Long.MAX_VALUE;
                for (int i3 = 0; i3 < sparseLongArray.size(); i3++) {
                    jMin = Math.min(jMin, sparseLongArray.valueAt(i3));
                }
                this.b = jMin;
            }
        }
    }

    @Override // defpackage.d28
    /* renamed from: d */
    public wxa mo1d() {
        return wxa.d;
    }

    @Override // defpackage.d28
    public long e() {
        return this.b;
    }

    @Override // defpackage.d28
    public void f(wxa wxaVar) {
    }

    @Override // defpackage.f75
    public long g() {
        switch (this.a) {
            case 11:
                return ((f75) this.c).g() - this.b;
            default:
                return ((g75) this.c).g() - this.b;
        }
    }

    @Override // defpackage.g1e
    public int h(long j) {
        return this.b > j ? 0 : -1;
    }

    @Override // defpackage.f75
    public boolean i(byte[] bArr, int i, int i2, boolean z) {
        switch (this.a) {
            case 11:
                return ((f75) this.c).i(bArr, i, i2, z);
            default:
                return ((g75) this.c).i(bArr, i, i2, z);
        }
    }

    @Override // defpackage.vy3
    public long j(long j, long j2) {
        switch (this.a) {
            case 2:
                return ((by2) this.c).d[(int) j];
            default:
                return ((cy2) this.c).o[(int) j];
        }
    }

    @Override // defpackage.g1e
    public long k(int i) {
        swb.e(i == 0);
        return this.b;
    }

    @Override // defpackage.vy3
    public long l(long j, long j2) {
        switch (this.a) {
        }
        return 0L;
    }

    @Override // defpackage.f75
    public void m(int i, byte[] bArr, int i2) {
        switch (this.a) {
            case 11:
                ((f75) this.c).m(i, bArr, i2);
                break;
            default:
                ((g75) this.c).m(i, bArr, i2);
                break;
        }
    }

    @Override // defpackage.vy3
    public long n(long j, long j2) {
        switch (this.a) {
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.l4f
    public void o(int i, int i2) {
        ((vhd) this.c).Y.execute(new as0(this, i, i2, 4));
    }

    @Override // defpackage.vy3
    public mxb p(long j) {
        return new mxb(((by2) this.c).c[(int) j], null, r7.b[r8]);
    }

    @Override // defpackage.g1e
    public List q(long j) {
        if (j >= this.b) {
            return (ws6) this.c;
        }
        po5 po5Var = ws6.b;
        return e8c.X;
    }

    @Override // defpackage.f75
    public boolean r(byte[] bArr, int i, int i2, boolean z) {
        switch (this.a) {
            case 11:
                return ((f75) this.c).r(bArr, i, i2, z);
            default:
                return ((g75) this.c).r(bArr, i, i2, z);
        }
    }

    @Override // defpackage.iz3
    public int read(byte[] bArr, int i, int i2) {
        switch (this.a) {
            case 11:
                return ((f75) this.c).read(bArr, i, i2);
            default:
                return ((g75) this.c).read(bArr, i, i2);
        }
    }

    @Override // defpackage.f75
    public void readFully(byte[] bArr, int i, int i2) {
        switch (this.a) {
            case 11:
                ((f75) this.c).readFully(bArr, i, i2);
                break;
            default:
                ((g75) this.c).readFully(bArr, i, i2);
                break;
        }
    }

    @Override // defpackage.f75
    public long s() {
        switch (this.a) {
            case 11:
                return ((f75) this.c).s() - this.b;
            default:
                return ((g75) this.c).s() - this.b;
        }
    }

    @Override // defpackage.f75
    public void t(int i) {
        switch (this.a) {
            case 11:
                ((f75) this.c).t(i);
                break;
            default:
                ((g75) this.c).t(i);
                break;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                if (((xw2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((xw2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override // defpackage.g1e
    public int u() {
        return 1;
    }

    @Override // defpackage.vy3
    public long v(long j, long j2) {
        switch (this.a) {
            case 2:
                return mze.f(((by2) this.c).e, j + this.b, true);
            default:
                return oze.f(((cy2) this.c).X, j + this.b, true);
        }
    }

    @Override // defpackage.h75
    public void w() {
        switch (this.a) {
            case 13:
                ((h75) this.c).w();
                break;
            default:
                ((i75) this.c).w();
                break;
        }
    }

    @Override // defpackage.f75
    public long x() {
        switch (this.a) {
            case 11:
                return ((f75) this.c).x() - this.b;
            default:
                return ((g75) this.c).x() - this.b;
        }
    }

    @Override // defpackage.f75
    public void y() {
        switch (this.a) {
            case 11:
                ((f75) this.c).y();
                break;
            default:
                ((g75) this.c).y();
                break;
        }
    }

    @Override // defpackage.f75
    public void z(int i) {
        switch (this.a) {
            case 11:
                ((f75) this.c).z(i);
                break;
            default:
                ((g75) this.c).z(i);
                break;
        }
    }

    public /* synthetic */ xw2(long j, Object obj, int i) {
        this.a = i;
        this.b = j;
        this.c = obj;
    }

    @Override // defpackage.i75
    /* renamed from: B, reason: collision with other method in class */
    public bpe mo130B(int i, int i2) {
        return ((i75) this.c).mo130B(i, i2);
    }

    @Override // defpackage.wy3
    /* renamed from: p, reason: collision with other method in class */
    public nxb mo131p(long j) {
        return new nxb(((cy2) this.c).c[(int) j], null, r7.b[r8]);
    }

    public /* synthetic */ xw2(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }

    public xw2(kqc kqcVar, sic sicVar) {
        this.a = 9;
        this.c = new AtomicInteger(0);
        int iIntValue = ((Number) kqcVar.invoke()).intValue() + 1;
        ((lqc) sicVar.b).j(iIntValue, "request_id");
        this.b = iIntValue << 32;
    }

    public xw2(wf wfVar) {
        this.a = 4;
        this.c = wfVar;
        this.b = -1L;
    }

    public xw2(at0 at0Var) {
        this.a = 7;
        this.c = at0Var;
        this.b = 262144;
    }

    public xw2(q74 q74Var, long j) {
        this.a = 11;
        this.c = q74Var;
        swb.e(q74Var.o >= j);
        this.b = j;
    }

    public xw2(r74 r74Var, long j) {
        this.a = 12;
        this.c = r74Var;
        oyb.d(r74Var.o >= j);
        this.b = j;
    }

    public xw2(int i) {
        this.a = i;
        switch (i) {
            case 6:
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                this.c = new SparseLongArray();
                break;
            default:
                this.b = 0L;
                break;
        }
    }
}
