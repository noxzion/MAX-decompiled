package defpackage;

import android.media.MediaCodec;
import android.util.SparseArray;
import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import androidx.media3.transformer.ExportException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class y50 extends qjc {
    public final w54 e;
    public final h50 f;
    public final n24 g;
    public final n24 h;
    public final w30 i;
    public final y30 j;
    public final xu5 k;
    public boolean l;
    public long m;

    public y50(xu5 xu5Var, xu5 xu5Var2, iqe iqeVar, gs4 gs4Var, ws6 ws6Var, gf6 gf6Var, l13 l13Var, ad9 ad9Var, s39 s39Var) {
        super(xu5Var, ad9Var);
        w30 w30Var = new w30(gf6Var, ws6Var);
        this.i = w30Var;
        this.k = xu5Var2;
        this.j = w30Var.i(gs4Var, xu5Var2);
        h50 h50Var = ((f50) w30Var.f).d;
        this.f = h50Var;
        oyb.k(!h50Var.equals(h50.e));
        uu5 uu5Var = new uu5();
        String str = iqeVar.b;
        if (str == null) {
            str = xu5Var.n;
            str.getClass();
        }
        uu5Var.m = c49.l(str);
        uu5Var.B = h50Var.a;
        uu5Var.A = h50Var.b;
        uu5Var.C = h50Var.c;
        uu5Var.i = xu5Var2.j;
        xu5 xu5Var3 = new xu5(uu5Var);
        uu5 uu5VarA = xu5Var3.a();
        uu5VarA.m = c49.l(qjc.i(xu5Var3, ad9Var.b.b(1)));
        w54 w54VarF = l13Var.f(new xu5(uu5VarA));
        this.e = w54VarF;
        this.g = new n24(0);
        this.h = new n24(0);
        xu5 xu5Var4 = w54VarF.c;
        if (!oze.a(xu5Var3.n, xu5Var4.n)) {
            wx wxVarA = iqeVar.a();
            wxVarA.b(xu5Var4.n);
            iqeVar = wxVarA.a();
        }
        s39Var.h(iqeVar);
    }

    @Override // defpackage.qjc
    public final ob6 j(gs4 gs4Var, xu5 xu5Var, int i) {
        if (this.l) {
            return this.i.i(gs4Var, xu5Var);
        }
        this.l = true;
        oyb.k(xu5Var.equals(this.k));
        return this.j;
    }

    @Override // defpackage.qjc
    public final n24 k() {
        n24 n24Var = this.h;
        w54 w54Var = this.e;
        ByteBuffer byteBufferC = w54Var.c();
        n24Var.X = byteBufferC;
        if (byteBufferC == null) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = w54Var.f(false) ? w54Var.a : null;
        bufferInfo.getClass();
        n24Var.Z = bufferInfo.presentationTimeUs;
        n24Var.b = 1;
        return n24Var;
    }

    @Override // defpackage.qjc
    public final xu5 l() throws ExportException {
        w54 w54Var = this.e;
        w54Var.f(false);
        return w54Var.j;
    }

    @Override // defpackage.qjc
    public final boolean m() {
        return this.e.d();
    }

    @Override // defpackage.qjc
    public final boolean n() throws MediaCodec.CryptoException, ExportException {
        boolean z;
        ByteBuffer byteBufferD;
        ByteBuffer byteBuffer;
        w30 w30Var = this.i;
        long j = -9223372036854775807L;
        if (w30Var.b) {
            z = true;
        } else {
            boolean z2 = w30Var.a;
            i44 i44Var = (i44) w30Var.e;
            if (!z2) {
                try {
                    i44Var.d((h50) w30Var.g);
                    w30Var.a = true;
                } catch (AudioProcessor$UnhandledAudioFormatException e) {
                    throw ExportException.b(e, "Error while configuring mixer");
                }
            }
            w30Var.b = true;
            int i = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) w30Var.d;
                if (i >= arrayList.size()) {
                    break;
                }
                v30 v30Var = (v30) arrayList.get(i);
                if (v30Var.b == -1) {
                    y30 y30Var = v30Var.a;
                    try {
                        y30Var.l();
                        long j2 = y30Var.e.get();
                        if (j2 == -9223372036854775807L) {
                            w30Var.b = false;
                        } else if (j2 != Long.MIN_VALUE) {
                            v30Var.b = i44Var.a(y30Var.a, j2);
                        }
                    } catch (AudioProcessor$UnhandledAudioFormatException e2) {
                        throw ExportException.b(e2, "Unhandled format while adding source " + v30Var.b);
                    }
                }
                i++;
            }
            z = w30Var.b;
        }
        if (z) {
            if (!((i44) w30Var.e).e()) {
                int i2 = 0;
                while (true) {
                    ArrayList arrayList2 = (ArrayList) w30Var.d;
                    if (i2 >= arrayList2.size()) {
                        break;
                    }
                    v30 v30Var2 = (v30) arrayList2.get(i2);
                    int i3 = v30Var2.b;
                    i44 i44Var2 = (i44) w30Var.e;
                    i44Var2.c();
                    SparseArray sparseArray = i44Var2.c;
                    if (oze.l(sparseArray, i3)) {
                        y30 y30Var2 = v30Var2.a;
                        if (!y30Var2.m() && y30Var2.d.isEmpty() && (y30Var2.l == j ? y30Var2.j || y30Var2.k : y30Var2.o && (y30Var2.j || y30Var2.k))) {
                            i44Var2.c();
                            long j3 = i44Var2.l;
                            SparseArray sparseArray2 = i44Var2.c;
                            oyb.j("Source not found.", oze.l(sparseArray2, i3));
                            i44Var2.l = Math.max(j3, ((h44) sparseArray2.get(i3)).a);
                            sparseArray.delete(i3);
                            v30Var2.b = -1;
                            w30Var.c++;
                        } else {
                            try {
                                i44Var2.f(i3, y30Var2.l());
                            } catch (AudioProcessor$UnhandledAudioFormatException e3) {
                                throw ExportException.b(e3, "AudioGraphInput (sourceId=" + i3 + ") reconfiguration");
                            }
                        }
                    }
                    i2++;
                    j = -9223372036854775807L;
                }
            }
            if (!((ByteBuffer) w30Var.h).hasRemaining()) {
                i44 i44Var3 = (i44) w30Var.e;
                i44Var3.c();
                if (i44Var3.e()) {
                    byteBuffer = k50.a;
                } else {
                    long jMin = i44Var3.k;
                    if (i44Var3.c.size() == 0) {
                        jMin = Math.min(jMin, i44Var3.l);
                    }
                    for (int i4 = 0; i4 < i44Var3.c.size(); i4++) {
                        jMin = Math.min(jMin, ((h44) i44Var3.c.valueAt(i4)).a);
                    }
                    if (jMin <= i44Var3.j) {
                        byteBuffer = k50.a;
                    } else {
                        ir1 ir1Var = i44Var3.g[0];
                        long jMin2 = Math.min(jMin, ir1Var.b);
                        ByteBuffer byteBufferDuplicate = ((ByteBuffer) ir1Var.c).duplicate();
                        byteBufferDuplicate.position(((int) (i44Var3.j - ir1Var.a)) * i44Var3.e.d).limit(((int) (jMin2 - ir1Var.a)) * i44Var3.e.d);
                        ByteBuffer byteBufferOrder = byteBufferDuplicate.slice().order(ByteOrder.nativeOrder());
                        if (jMin2 == ir1Var.b) {
                            ir1[] ir1VarArr = i44Var3.g;
                            ir1 ir1Var2 = ir1VarArr[1];
                            ir1VarArr[0] = ir1Var2;
                            ir1VarArr[1] = i44Var3.b(ir1Var2.b);
                        }
                        i44Var3.j = jMin2;
                        i44Var3.i = Math.min(i44Var3.k, jMin2 + i44Var3.f);
                        byteBufferOrder.remaining();
                        LinkedHashMap linkedHashMap = b24.a;
                        synchronized (b24.class) {
                        }
                        byteBuffer = byteBufferOrder;
                    }
                }
                w30Var.h = byteBuffer;
            }
            if (((f50) w30Var.f).f()) {
                boolean zH = w30Var.h();
                f50 f50Var = (f50) w30Var.f;
                if (zH) {
                    f50Var.h();
                } else {
                    f50Var.i((ByteBuffer) w30Var.h);
                }
                byteBufferD = ((f50) w30Var.f).d();
            } else {
                byteBufferD = (ByteBuffer) w30Var.h;
            }
        } else {
            byteBufferD = k50.a;
        }
        if (!this.e.e(this.g)) {
            return false;
        }
        w30 w30Var2 = this.i;
        f50 f50Var2 = (f50) w30Var2.f;
        if (f50Var2.f() ? f50Var2.e() : w30Var2.h()) {
            b24.a();
            n24 n24Var = this.g;
            ByteBuffer byteBuffer2 = n24Var.X;
            byteBuffer2.getClass();
            oyb.k(byteBuffer2.position() == 0);
            long j4 = this.m;
            h50 h50Var = this.f;
            n24Var.Z = ((j4 / h50Var.d) * 1000000) / h50Var.a;
            n24Var.a(4);
            n24Var.y();
            this.e.g(n24Var);
            return false;
        }
        if (!byteBufferD.hasRemaining()) {
            return false;
        }
        n24 n24Var2 = this.g;
        ByteBuffer byteBuffer3 = n24Var2.X;
        byteBuffer3.getClass();
        int iLimit = byteBufferD.limit();
        byteBufferD.limit(Math.min(iLimit, byteBuffer3.capacity() + byteBufferD.position()));
        byteBuffer3.put(byteBufferD);
        long j5 = this.m;
        h50 h50Var2 = this.f;
        n24Var2.Z = ((j5 / h50Var2.d) * 1000000) / h50Var2.a;
        this.m = j5 + byteBuffer3.position();
        n24Var2.b = 0;
        n24Var2.y();
        byteBufferD.limit(iLimit);
        this.e.g(n24Var2);
        return true;
    }

    @Override // defpackage.qjc
    public final void o() {
        w30 w30Var;
        ArrayList arrayList;
        int i = 0;
        while (true) {
            w30Var = this.i;
            arrayList = (ArrayList) w30Var.d;
            if (i >= arrayList.size()) {
                break;
            }
            ((v30) arrayList.get(i)).a.h.j();
            i++;
        }
        arrayList.clear();
        i44 i44Var = (i44) w30Var.e;
        i44Var.c.clear();
        i44Var.d = 0;
        h50 h50Var = h50.e;
        i44Var.e = h50Var;
        i44Var.f = -1;
        i44Var.g = new ir1[0];
        i44Var.h = -9223372036854775807L;
        i44Var.i = -1L;
        i44Var.j = 0L;
        i44Var.k = Long.MAX_VALUE;
        i44Var.l = i44Var.a ? Long.MAX_VALUE : 0L;
        ((f50) w30Var.f).j();
        w30Var.c = 0;
        w30Var.h = k50.a;
        w30Var.g = h50Var;
        this.e.h();
    }

    @Override // defpackage.qjc
    public final void p() throws ExportException {
        this.e.i();
    }
}
