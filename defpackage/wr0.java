package defpackage;

import androidx.work.WorkRequest;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class wr0 implements at0, zs0, Cloneable, ByteChannel {
    public kuc a;
    public long b;

    @Override // defpackage.zs0
    public final /* bridge */ /* synthetic */ zs0 A(int i) {
        x0(i);
        return this;
    }

    public final void A0(String str) {
        z0(0, str.length(), str);
    }

    @Override // defpackage.at0
    public final boolean B() {
        return this.b == 0;
    }

    public final void B0(int i) {
        String str;
        int i2 = 0;
        if (i < 128) {
            u0(i);
            return;
        }
        if (i < 2048) {
            kuc kucVarR0 = r0(2);
            int i3 = kucVarR0.c;
            byte[] bArr = kucVarR0.a;
            bArr[i3] = (byte) ((i >> 6) | 192);
            bArr[1 + i3] = (byte) ((i & 63) | 128);
            kucVarR0.c = i3 + 2;
            this.b += 2;
            return;
        }
        if (55296 <= i && 57343 >= i) {
            u0(63);
            return;
        }
        if (i < 65536) {
            kuc kucVarR02 = r0(3);
            int i4 = kucVarR02.c;
            byte[] bArr2 = kucVarR02.a;
            bArr2[i4] = (byte) ((i >> 12) | 224);
            bArr2[1 + i4] = (byte) (((i >> 6) & 63) | 128);
            bArr2[2 + i4] = (byte) ((i & 63) | 128);
            kucVarR02.c = i4 + 3;
            this.b += 3;
            return;
        }
        if (i <= 1114111) {
            kuc kucVarR03 = r0(4);
            int i5 = kucVarR03.c;
            byte[] bArr3 = kucVarR03.a;
            bArr3[i5] = (byte) ((i >> 18) | 240);
            bArr3[1 + i5] = (byte) (((i >> 12) & 63) | 128);
            bArr3[2 + i5] = (byte) (((i >> 6) & 63) | 128);
            bArr3[3 + i5] = (byte) ((i & 63) | 128);
            kucVarR03.c = i5 + 4;
            this.b += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i != 0) {
            char[] cArr = vx3.a;
            char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
            while (i2 < 8 && cArr2[i2] == '0') {
                i2++;
            }
            str = new String(cArr2, i2, 8 - i2);
        } else {
            str = "0";
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // defpackage.zs0
    public final /* bridge */ /* synthetic */ zs0 C(int i) {
        u0(i);
        return this;
    }

    @Override // defpackage.zs0
    public final zs0 E() {
        return this;
    }

    @Override // defpackage.at0
    public final String G(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(us8.i(j, "limit < 0: ").toString());
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        byte b = (byte) 10;
        long jU = U(b, 0L, j2);
        if (jU != -1) {
            return es0.a(this, jU);
        }
        if (j2 < this.b && S(j2 - 1) == ((byte) 13) && S(j2) == b) {
            return es0.a(this, j2);
        }
        wr0 wr0Var = new wr0();
        o(wr0Var, 0L, Math.min(32, this.b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.b, j) + " content=" + wr0Var.e(wr0Var.b).d() + (char) 8230);
    }

    @Override // defpackage.at0
    public final long K(yw ywVar) {
        long j = this.b;
        if (j > 0) {
            ywVar.N(this, j);
        }
        return j;
    }

    @Override // defpackage.zs0
    public final /* bridge */ /* synthetic */ zs0 L(String str) {
        A0(str);
        return this;
    }

    @Override // defpackage.zs0
    public final /* bridge */ /* synthetic */ zs0 M(uu0 uu0Var) {
        s0(uu0Var);
        return this;
    }

    @Override // defpackage.fjd
    public final void N(wr0 wr0Var, long j) {
        kuc kucVarB;
        if (wr0Var == this) {
            throw new IllegalArgumentException("source == this".toString());
        }
        oyb.i(wr0Var.b, 0L, j);
        while (j > 0) {
            kuc kucVar = wr0Var.a;
            int i = kucVar.c;
            int i2 = kucVar.b;
            if (j < i - i2) {
                kuc kucVar2 = this.a;
                kuc kucVar3 = kucVar2 != null ? kucVar2.g : null;
                if (kucVar3 != null && kucVar3.e) {
                    if ((kucVar3.c + j) - (kucVar3.d ? 0 : kucVar3.b) <= 8192) {
                        kucVar.d(kucVar3, (int) j);
                        wr0Var.b -= j;
                        this.b += j;
                        return;
                    }
                }
                int i3 = (int) j;
                if (i3 <= 0 || i3 > i - i2) {
                    throw new IllegalArgumentException("byteCount out of range".toString());
                }
                if (i3 >= 1024) {
                    kucVarB = kucVar.c();
                } else {
                    kucVarB = bvc.b();
                    int i4 = kucVar.b;
                    cs.S(kucVar.a, i4, kucVarB.a, i4 + i3);
                }
                kucVarB.c = kucVarB.b + i3;
                kucVar.b += i3;
                kucVar.g.b(kucVarB);
                wr0Var.a = kucVarB;
            }
            kuc kucVar4 = wr0Var.a;
            long j2 = kucVar4.c - kucVar4.b;
            wr0Var.a = kucVar4.a();
            kuc kucVar5 = this.a;
            if (kucVar5 == null) {
                this.a = kucVar4;
                kucVar4.g = kucVar4;
                kucVar4.f = kucVar4;
            } else {
                kucVar5.g.b(kucVar4);
                kuc kucVar6 = kucVar4.g;
                if (kucVar6 == kucVar4) {
                    throw new IllegalStateException("cannot compact".toString());
                }
                if (kucVar6.e) {
                    int i5 = kucVar4.c - kucVar4.b;
                    if (i5 <= (8192 - kucVar6.c) + (kucVar6.d ? 0 : kucVar6.b)) {
                        kucVar4.d(kucVar6, i5);
                        kucVar4.a();
                        bvc.a(kucVar4);
                    }
                }
            }
            wr0Var.b -= j2;
            this.b += j2;
            j -= j2;
        }
    }

    @Override // defpackage.at0
    public final String O(Charset charset) {
        return o0(this.b, charset);
    }

    @Override // defpackage.zs0
    public final /* bridge */ /* synthetic */ zs0 P(long j) {
        w0(j);
        return this;
    }

    @Override // defpackage.at0
    public final void Q(wr0 wr0Var, long j) throws EOFException {
        long j2 = this.b;
        if (j2 >= j) {
            wr0Var.N(this, j);
        } else {
            wr0Var.N(this, j2);
            throw new EOFException();
        }
    }

    @Override // defpackage.at0
    public final void R(long j) throws EOFException {
        while (j > 0) {
            kuc kucVar = this.a;
            if (kucVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, kucVar.c - kucVar.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            int i = kucVar.b + iMin;
            kucVar.b = i;
            if (i == kucVar.c) {
                this.a = kucVar.a();
                bvc.a(kucVar);
            }
        }
    }

    public final byte S(long j) {
        oyb.i(this.b, j, 1L);
        kuc kucVar = this.a;
        kucVar.getClass();
        long j2 = this.b;
        if (j2 - j < j) {
            while (j2 > j) {
                kucVar = kucVar.g;
                j2 -= kucVar.c - kucVar.b;
            }
            return kucVar.a[(int) ((kucVar.b + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = kucVar.c;
            int i2 = kucVar.b;
            long j4 = (i - i2) + j3;
            if (j4 > j) {
                return kucVar.a[(int) ((i2 + j) - j3)];
            }
            kucVar = kucVar.f;
            j3 = j4;
        }
    }

    public final long U(byte b, long j, long j2) {
        kuc kucVar;
        long j3 = j;
        long j4 = j2;
        long j5 = 0;
        if (!(0 <= j3 && j4 >= j3)) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.b);
            hr1.s(sb, " fromIndex=", j3, " toIndex=");
            sb.append(j4);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j6 = this.b;
        if (j4 > j6) {
            j4 = j6;
        }
        if (j3 != j4 && (kucVar = this.a) != null) {
            if (j6 - j3 < j3) {
                while (j6 > j3) {
                    kucVar = kucVar.g;
                    j6 -= kucVar.c - kucVar.b;
                }
                while (j6 < j4) {
                    byte[] bArr = kucVar.a;
                    int iMin = (int) Math.min(kucVar.c, (kucVar.b + j4) - j6);
                    for (int i = (int) ((kucVar.b + j3) - j6); i < iMin; i++) {
                        if (bArr[i] == b) {
                            return (i - kucVar.b) + j6;
                        }
                    }
                    j6 += kucVar.c - kucVar.b;
                    kucVar = kucVar.f;
                    j3 = j6;
                }
            } else {
                while (true) {
                    long j7 = (kucVar.c - kucVar.b) + j5;
                    if (j7 > j3) {
                        break;
                    }
                    kucVar = kucVar.f;
                    j5 = j7;
                }
                while (j5 < j4) {
                    byte[] bArr2 = kucVar.a;
                    int iMin2 = (int) Math.min(kucVar.c, (kucVar.b + j4) - j5);
                    for (int i2 = (int) ((kucVar.b + j3) - j5); i2 < iMin2; i2++) {
                        if (bArr2[i2] == b) {
                            return (i2 - kucVar.b) + j5;
                        }
                    }
                    j5 += kucVar.c - kucVar.b;
                    kucVar = kucVar.f;
                    j3 = j5;
                }
            }
        }
        return -1L;
    }

    @Override // defpackage.at0
    public final String X() {
        return G(Long.MAX_VALUE);
    }

    @Override // defpackage.zs0
    public final /* bridge */ /* synthetic */ zs0 b0(int i, byte[] bArr, int i2) {
        write(bArr, i, i2);
        return this;
    }

    @Override // defpackage.tld
    public final long c(wr0 wr0Var, long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(us8.i(j, "byteCount < 0: ").toString());
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        wr0Var.N(this, j);
        return j;
    }

    public final Object clone() {
        wr0 wr0Var = new wr0();
        if (this.b != 0) {
            kuc kucVar = this.a;
            kuc kucVarC = kucVar.c();
            wr0Var.a = kucVarC;
            kucVarC.g = kucVarC;
            kucVarC.f = kucVarC;
            for (kuc kucVar2 = kucVar.f; kucVar2 != kucVar; kucVar2 = kucVar2.f) {
                kucVarC.g.b(kucVar2.c());
            }
            wr0Var.b = this.b;
        }
        return wr0Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.fjd
    public final void close() {
    }

    @Override // defpackage.at0
    public final int d0(gga ggaVar) throws EOFException {
        int iB = es0.b(this, ggaVar, false);
        if (iB == -1) {
            return -1;
        }
        R(ggaVar.a[iB].c());
        return iB;
    }

    @Override // defpackage.at0
    public final uu0 e(long j) throws EOFException {
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(us8.i(j, "byteCount: ").toString());
        }
        if (this.b < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new uu0(n0(j));
        }
        uu0 uu0VarQ0 = q0((int) j);
        R(j);
        return uu0VarQ0;
    }

    public final int e0(byte[] bArr, int i, int i2) {
        oyb.i(bArr.length, i, i2);
        kuc kucVar = this.a;
        if (kucVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, kucVar.c - kucVar.b);
        int i3 = kucVar.b;
        System.arraycopy(kucVar.a, i3, bArr, i, (i3 + iMin) - i3);
        int i4 = kucVar.b + iMin;
        kucVar.b = i4;
        this.b -= iMin;
        if (i4 != kucVar.c) {
            return iMin;
        }
        this.a = kucVar.a();
        bvc.a(kucVar);
        return iMin;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wr0) {
                long j = this.b;
                wr0 wr0Var = (wr0) obj;
                if (j == wr0Var.b) {
                    if (j != 0) {
                        kuc kucVar = this.a;
                        kuc kucVar2 = wr0Var.a;
                        int i = kucVar.b;
                        int i2 = kucVar2.b;
                        long j2 = 0;
                        while (j2 < this.b) {
                            long jMin = Math.min(kucVar.c - i, kucVar2.c - i2);
                            long j3 = 0;
                            while (j3 < jMin) {
                                int i3 = i + 1;
                                byte b = kucVar.a[i];
                                int i4 = i2 + 1;
                                if (b == kucVar2.a[i2]) {
                                    j3++;
                                    i2 = i4;
                                    i = i3;
                                }
                            }
                            if (i == kucVar.c) {
                                kuc kucVar3 = kucVar.f;
                                i = kucVar3.b;
                                kucVar = kucVar3;
                            }
                            if (i2 == kucVar2.c) {
                                kucVar2 = kucVar2.f;
                                i2 = kucVar2.b;
                            }
                            j2 += jMin;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.zs0, defpackage.fjd, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.at0
    public final wr0 getBuffer() {
        return this;
    }

    @Override // defpackage.at0
    public final void h0(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    public final int hashCode() {
        kuc kucVar = this.a;
        if (kucVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = kucVar.c;
            for (int i3 = kucVar.b; i3 < i2; i3++) {
                i = (i * 31) + kucVar.a[i3];
            }
            kucVar = kucVar.f;
        } while (kucVar != this.a);
        return i;
    }

    @Override // defpackage.zs0
    public final /* bridge */ /* synthetic */ zs0 i0(long j) {
        v0(j);
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9 A[EDGE_INSN: B:44:0x00a9->B:38:0x00a9 BREAK  A[LOOP:0: B:5:0x000f->B:46:?], SYNTHETIC] */
    @Override // defpackage.at0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long j0() throws java.io.EOFException {
        /*
            r18 = this;
            r0 = r18
            r1 = 4
            r3 = 1
            long r4 = r0.b
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto Lb0
            r4 = r6
            r8 = 0
            r9 = 0
        Lf:
            kuc r10 = r0.a
            byte[] r11 = r10.a
            int r12 = r10.b
            int r13 = r10.c
        L17:
            if (r12 >= r13) goto L6e
            r14 = r11[r12]
            r15 = 48
            byte r15 = (byte) r15
            if (r14 < r15) goto L28
            r2 = 57
            byte r2 = (byte) r2
            if (r14 > r2) goto L28
            int r2 = r14 - r15
            goto L42
        L28:
            r2 = 97
            byte r2 = (byte) r2
            if (r14 < r2) goto L37
            r15 = 102(0x66, float:1.43E-43)
            byte r15 = (byte) r15
            if (r14 > r15) goto L37
        L32:
            int r2 = r14 - r2
            int r2 = r2 + 10
            goto L42
        L37:
            r2 = 65
            byte r2 = (byte) r2
            if (r14 < r2) goto L6b
            r15 = 70
            byte r15 = (byte) r15
            if (r14 > r15) goto L6b
            goto L32
        L42:
            r16 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r16 = r4 & r16
            int r15 = (r16 > r6 ? 1 : (r16 == r6 ? 0 : -1))
            if (r15 != 0) goto L50
            long r4 = r4 << r1
            long r14 = (long) r2
            long r4 = r4 | r14
            int r12 = r12 + r3
            int r8 = r8 + r3
            goto L17
        L50:
            wr0 r0 = new wr0
            r0.<init>()
            r0.w0(r4)
            r0.u0(r14)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.p0()
            java.lang.String r2 = "Number too large: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L6b:
            if (r8 == 0) goto L70
            r9 = r3
        L6e:
            r11 = 0
            goto L95
        L70:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            char[] r2 = defpackage.vx3.a
            int r1 = r14 >> 4
            r1 = r1 & 15
            char r1 = r2[r1]
            r4 = r14 & 15
            char r2 = r2[r4]
            r4 = 2
            char[] r4 = new char[r4]
            r11 = 0
            r4[r11] = r1
            r4[r3] = r2
            java.lang.String r1 = new java.lang.String
            r1.<init>(r4)
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L95:
            if (r12 != r13) goto La1
            kuc r2 = r10.a()
            r0.a = r2
            defpackage.bvc.a(r10)
            goto La3
        La1:
            r10.b = r12
        La3:
            if (r9 != 0) goto La9
            kuc r2 = r0.a
            if (r2 != 0) goto Lf
        La9:
            long r1 = r0.b
            long r6 = (long) r8
            long r1 = r1 - r6
            r0.b = r1
            return r4
        Lb0:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr0.j0():long");
    }

    @Override // defpackage.at0
    public final InputStream l0() {
        return new pr0(this, 0);
    }

    public final void m() throws EOFException {
        R(this.b);
    }

    public final void m0(nr0 nr0Var) {
        if (nr0Var.a != null) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        nr0Var.a = this;
        nr0Var.b = true;
    }

    public final long n() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        kuc kucVar = this.a.g;
        if (kucVar.c < 8192 && kucVar.e) {
            j -= r2 - kucVar.b;
        }
        return j;
    }

    public final byte[] n0(long j) throws EOFException {
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(us8.i(j, "byteCount: ").toString());
        }
        if (this.b < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    public final void o(wr0 wr0Var, long j, long j2) {
        oyb.i(this.b, j, j2);
        if (j2 == 0) {
            return;
        }
        wr0Var.b += j2;
        kuc kucVar = this.a;
        while (true) {
            long j3 = kucVar.c - kucVar.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            kucVar = kucVar.f;
        }
        while (j2 > 0) {
            kuc kucVarC = kucVar.c();
            int i = kucVarC.b + ((int) j);
            kucVarC.b = i;
            kucVarC.c = Math.min(i + ((int) j2), kucVarC.c);
            kuc kucVar2 = wr0Var.a;
            if (kucVar2 == null) {
                kucVarC.g = kucVarC;
                kucVarC.f = kucVarC;
                wr0Var.a = kucVarC;
            } else {
                kucVar2.g.b(kucVarC);
            }
            j2 -= kucVarC.c - kucVarC.b;
            kucVar = kucVar.f;
            j = 0;
        }
    }

    public final String o0(long j, Charset charset) throws EOFException {
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(us8.i(j, "byteCount: ").toString());
        }
        if (this.b < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        kuc kucVar = this.a;
        int i = kucVar.b;
        if (i + j > kucVar.c) {
            return new String(n0(j), charset);
        }
        int i2 = (int) j;
        String str = new String(kucVar.a, i, i2, charset);
        int i3 = kucVar.b + i2;
        kucVar.b = i3;
        this.b -= j;
        if (i3 == kucVar.c) {
            this.a = kucVar.a();
            bvc.a(kucVar);
        }
        return str;
    }

    @Override // defpackage.tld
    public final xje p() {
        return xje.d;
    }

    public final String p0() {
        return o0(this.b, e22.a);
    }

    public final uu0 q0(int i) {
        if (i == 0) {
            return uu0.o;
        }
        oyb.i(this.b, 0L, i);
        kuc kucVar = this.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = kucVar.c;
            int i6 = kucVar.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            kucVar = kucVar.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        kuc kucVar2 = this.a;
        int i7 = 0;
        while (i2 < i) {
            bArr[i7] = kucVar2.a;
            i2 += kucVar2.c - kucVar2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = kucVar2.b;
            kucVar2.d = true;
            i7++;
            kucVar2 = kucVar2.f;
        }
        return new cvc(bArr, iArr);
    }

    public final kuc r0(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        kuc kucVar = this.a;
        if (kucVar == null) {
            kuc kucVarB = bvc.b();
            this.a = kucVarB;
            kucVarB.g = kucVarB;
            kucVarB.f = kucVarB;
            return kucVarB;
        }
        kuc kucVar2 = kucVar.g;
        if (kucVar2.c + i <= 8192 && kucVar2.e) {
            return kucVar2;
        }
        kuc kucVarB2 = bvc.b();
        kucVar2.b(kucVarB2);
        return kucVarB2;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        kuc kucVar = this.a;
        if (kucVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), kucVar.c - kucVar.b);
        byteBuffer.put(kucVar.a, kucVar.b, iMin);
        int i = kucVar.b + iMin;
        kucVar.b = i;
        this.b -= iMin;
        if (i == kucVar.c) {
            this.a = kucVar.a();
            bvc.a(kucVar);
        }
        return iMin;
    }

    @Override // defpackage.at0
    public final byte readByte() throws EOFException {
        long j = this.b;
        if (j == 0) {
            throw new EOFException();
        }
        kuc kucVar = this.a;
        int i = kucVar.b;
        int i2 = kucVar.c;
        int i3 = i + 1;
        byte b = kucVar.a[i];
        this.b = j - 1;
        if (i3 == i2) {
            this.a = kucVar.a();
            bvc.a(kucVar);
        } else {
            kucVar.b = i3;
        }
        return b;
    }

    @Override // defpackage.at0
    public final void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iE0 = e0(bArr, i, bArr.length - i);
            if (iE0 == -1) {
                throw new EOFException();
            }
            i += iE0;
        }
    }

    @Override // defpackage.at0
    public final int readInt() throws EOFException {
        long j = this.b;
        if (j < 4) {
            throw new EOFException();
        }
        kuc kucVar = this.a;
        int i = kucVar.b;
        int i2 = kucVar.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = kucVar.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = i4 | (bArr[i3] & 255);
        this.b = j - 4;
        if (i5 == i2) {
            this.a = kucVar.a();
            bvc.a(kucVar);
        } else {
            kucVar.b = i5;
        }
        return i6;
    }

    @Override // defpackage.at0
    public final long readLong() throws EOFException {
        long j = this.b;
        if (j < 8) {
            throw new EOFException();
        }
        kuc kucVar = this.a;
        int i = kucVar.b;
        int i2 = kucVar.c;
        if (i2 - i < 8) {
            return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        }
        byte[] bArr = kucVar.a;
        int i3 = i + 7;
        long j2 = ((bArr[i + 1] & 255) << 48) | ((bArr[i] & 255) << 56) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
        int i4 = i + 8;
        long j3 = j2 | (bArr[i3] & 255);
        this.b = j - 8;
        if (i4 == i2) {
            this.a = kucVar.a();
            bvc.a(kucVar);
        } else {
            kucVar.b = i4;
        }
        return j3;
    }

    @Override // defpackage.at0
    public final short readShort() throws EOFException {
        long j = this.b;
        if (j < 2) {
            throw new EOFException();
        }
        kuc kucVar = this.a;
        int i = kucVar.b;
        int i2 = kucVar.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        int i3 = i + 1;
        byte[] bArr = kucVar.a;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.b = j - 2;
        if (i5 == i2) {
            this.a = kucVar.a();
            bvc.a(kucVar);
        } else {
            kucVar.b = i5;
        }
        return (short) i6;
    }

    public final void s0(uu0 uu0Var) {
        uu0Var.k(this, uu0Var.c());
    }

    public final void t0(tld tldVar) {
        while (tldVar.c(this, 8192) != -1) {
        }
    }

    public final String toString() {
        long j = this.b;
        if (j <= Integer.MAX_VALUE) {
            return q0((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.b).toString());
    }

    public final void u0(int i) {
        kuc kucVarR0 = r0(1);
        int i2 = kucVarR0.c;
        kucVarR0.c = i2 + 1;
        kucVarR0.a[i2] = (byte) i;
        this.b++;
    }

    public final void v0(long j) {
        int i;
        byte[] bArr;
        if (j == 0) {
            u0(48);
            return;
        }
        boolean z = false;
        int i2 = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                z0(0, 20, "-9223372036854775808");
                return;
            }
            z = true;
        }
        if (j < 100000000) {
            if (j >= WorkRequest.MIN_BACKOFF_MILLIS) {
                i = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
            } else if (j >= 100) {
                i = j < 1000 ? 3 : 4;
            } else if (j >= 10) {
                i2 = 2;
            }
            i2 = i;
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                i2 = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
                i2 = i;
            }
        } else if (j >= 1000000000000000L) {
            i2 = j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j < 10000000000000L) {
            i2 = 13;
        } else {
            i = j < 100000000000000L ? 14 : 15;
            i2 = i;
        }
        if (z) {
            i2++;
        }
        kuc kucVarR0 = r0(i2);
        int i3 = kucVarR0.c + i2;
        while (true) {
            bArr = kucVarR0.a;
            if (j == 0) {
                break;
            }
            long j2 = 10;
            i3--;
            bArr[i3] = es0.a[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i3 - 1] = (byte) 45;
        }
        kucVarR0.c += i2;
        this.b += i2;
    }

    public final void w0(long j) {
        if (j == 0) {
            u0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        kuc kucVarR0 = r0(i);
        int i2 = kucVarR0.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            kucVarR0.a[i3] = es0.a[(int) (15 & j)];
            j >>>= 4;
        }
        kucVarR0.c += i;
        this.b += i;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            kuc kucVarR0 = r0(1);
            int iMin = Math.min(i, 8192 - kucVarR0.c);
            byteBuffer.get(kucVarR0.a, kucVarR0.c, iMin);
            i -= iMin;
            kucVarR0.c += iMin;
        }
        this.b += iRemaining;
        return iRemaining;
    }

    @Override // defpackage.zs0
    public final zs0 x() {
        return this;
    }

    public final void x0(int i) {
        kuc kucVarR0 = r0(4);
        int i2 = kucVarR0.c;
        byte[] bArr = kucVarR0.a;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        kucVarR0.c = i2 + 4;
        this.b += 4;
    }

    @Override // defpackage.zs0
    public final /* bridge */ /* synthetic */ zs0 y(int i) {
        y0(i);
        return this;
    }

    public final void y0(int i) {
        kuc kucVarR0 = r0(2);
        int i2 = kucVarR0.c;
        byte[] bArr = kucVarR0.a;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        kucVarR0.c = i2 + 2;
        this.b += 2;
    }

    public final void z0(int i, int i2, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(wn6.h(i, "beginIndex < 0: ").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(me4.g("endIndex < beginIndex: ", i2, i, " < ").toString());
        }
        if (i2 > str.length()) {
            StringBuilder sbM = me4.m(i2, "endIndex > string.length: ", " > ");
            sbM.append(str.length());
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                kuc kucVarR0 = r0(1);
                int i3 = kucVarR0.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                byte[] bArr = kucVarR0.a;
                bArr[i + i3] = (byte) cCharAt;
                while (i4 < iMin) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) cCharAt2;
                    i4++;
                }
                int i5 = kucVarR0.c;
                int i6 = (i3 + i4) - i5;
                kucVarR0.c = i5 + i6;
                this.b += i6;
                i = i4;
            } else {
                if (cCharAt < 2048) {
                    kuc kucVarR02 = r0(2);
                    int i7 = kucVarR02.c;
                    byte[] bArr2 = kucVarR02.a;
                    bArr2[i7] = (byte) ((cCharAt >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt & '?') | 128);
                    kucVarR02.c = i7 + 2;
                    this.b += 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    kuc kucVarR03 = r0(3);
                    int i8 = kucVarR03.c;
                    byte[] bArr3 = kucVarR03.a;
                    bArr3[i8] = (byte) ((cCharAt >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt & '?') | 128);
                    kucVarR03.c = i8 + 3;
                    this.b += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt > 56319 || 56320 > cCharAt3 || 57343 < cCharAt3) {
                        u0(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        kuc kucVarR04 = r0(4);
                        int i11 = kucVarR04.c;
                        byte[] bArr4 = kucVarR04.a;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        kucVarR04.c = i11 + 4;
                        this.b += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    @Override // defpackage.zs0
    public final zs0 write(byte[] bArr) {
        write(bArr, 0, bArr.length);
        return this;
    }

    public final void write(byte[] bArr, int i, int i2) {
        long j = i2;
        oyb.i(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            kuc kucVarR0 = r0(1);
            int iMin = Math.min(i3 - i, 8192 - kucVarR0.c);
            int i4 = i + iMin;
            System.arraycopy(bArr, i, kucVarR0.a, kucVarR0.c, i4 - i);
            kucVarR0.c += iMin;
            i = i4;
        }
        this.b += j;
    }
}
