package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import com.google.android.exoplayer2.audio.AudioSink$ConfigurationException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class b54 {
    public int A;
    public long B;
    public long C;
    public long D;
    public long E;
    public int F;
    public boolean G;
    public boolean H;
    public long I;
    public float J;
    public i50[] K;
    public ByteBuffer[] L;
    public ByteBuffer M;
    public int N;
    public ByteBuffer O;
    public byte[] P;
    public int Q;
    public int R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public int W;
    public pb0 X;
    public boolean Y;
    public long Z;
    public final v20 a;
    public boolean a0;
    public final jj7 b;
    public boolean b0;
    public final boolean c;
    public final g12 d;
    public final cse e;
    public final i50[] f;
    public final i50[] g;
    public final ConditionVariable h;
    public final m60 i;
    public final ArrayDeque j;
    public final boolean k;
    public final int l;
    public ul7 m;
    public final x44 n;
    public final x44 o;
    public final om3 p;
    public bza q;
    public wwc r;
    public r44 s;
    public r44 t;
    public AudioTrack u;
    public j20 v;
    public t44 w;
    public t44 x;
    public vxa y;
    public ByteBuffer z;

    public b54(p44 p44Var) {
        this.a = p44Var.a;
        jj7 jj7Var = p44Var.b;
        this.b = jj7Var;
        int i = mze.a;
        this.c = i >= 21 && p44Var.c;
        this.k = i >= 23 && p44Var.d;
        this.l = i >= 29 ? p44Var.e : 0;
        this.p = p44Var.f;
        this.h = new ConditionVariable(true);
        this.i = new m60(new gvf(11, this));
        g12 g12Var = new g12();
        this.d = g12Var;
        cse cseVar = new cse();
        cseVar.m = mze.f;
        this.e = cseVar;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new bbc(), g12Var, cseVar);
        Collections.addAll(arrayList, (i50[]) jj7Var.a);
        this.f = (i50[]) arrayList.toArray(new i50[0]);
        this.g = new i50[]{new gj5()};
        this.J = 1.0f;
        this.v = j20.Z;
        this.W = 0;
        this.X = new pb0();
        vxa vxaVar = vxa.o;
        this.x = new t44(vxaVar, false, 0L, 0L);
        this.y = vxaVar;
        this.R = -1;
        this.K = new i50[0];
        this.L = new ByteBuffer[0];
        this.j = new ArrayDeque();
        this.n = new x44(0);
        this.o = new x44(0);
    }

    public static AudioFormat e(int i, int i2, int i3) {
        return new AudioFormat.Builder().setSampleRate(i).setChannelMask(i2).setEncoding(i3).build();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair f(defpackage.vu5 r12, defpackage.v20 r13) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b54.f(vu5, v20):android.util.Pair");
    }

    public static boolean o(AudioTrack audioTrack) {
        return mze.a >= 29 && audioTrack.isOffloadedPlayback();
    }

    public final void a(long j) {
        vxa vxaVar;
        boolean z;
        boolean zU = u();
        jj7 jj7Var = this.b;
        if (zU) {
            vxaVar = h().a;
            jj7Var.getClass();
            float f = vxaVar.a;
            pld pldVar = (pld) jj7Var.c;
            if (pldVar.c != f) {
                pldVar.c = f;
                pldVar.i = true;
            }
            float f2 = pldVar.d;
            float f3 = vxaVar.b;
            if (f2 != f3) {
                pldVar.d = f3;
                pldVar.i = true;
            }
        } else {
            vxaVar = vxa.o;
        }
        vxa vxaVar2 = vxaVar;
        int i = 0;
        if (u()) {
            z = h().b;
            ((fgd) jj7Var.b).m = z;
        } else {
            z = false;
        }
        this.j.add(new t44(vxaVar2, z, Math.max(0L, j), (j() * 1000000) / this.t.e));
        i50[] i50VarArr = this.t.i;
        ArrayList arrayList = new ArrayList();
        for (i50 i50Var : i50VarArr) {
            if (i50Var.isActive()) {
                arrayList.add(i50Var);
            } else {
                i50Var.flush();
            }
        }
        int size = arrayList.size();
        this.K = (i50[]) arrayList.toArray(new i50[size]);
        this.L = new ByteBuffer[size];
        while (true) {
            i50[] i50VarArr2 = this.K;
            if (i >= i50VarArr2.length) {
                break;
            }
            i50 i50Var2 = i50VarArr2[i];
            i50Var2.flush();
            this.L[i] = i50Var2.a();
            i++;
        }
        wwc wwcVar = this.r;
        if (wwcVar != null) {
            otf otfVar = ((l28) wwcVar.b).V1;
            Handler handler = (Handler) otfVar.a;
            if (handler != null) {
                handler.post(new t50(otfVar, z, 0));
            }
        }
    }

    public final void b(vu5 vu5Var, int[] iArr) {
        int i;
        int iIntValue;
        i50[] i50VarArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        i50[] i50VarArr2;
        int iJ;
        int[] iArr2;
        boolean zEquals = "audio/raw".equals(vu5Var.A0);
        int i11 = vu5Var.O0;
        int i12 = vu5Var.N0;
        if (zEquals) {
            int i13 = vu5Var.P0;
            swb.e(mze.B(i13));
            int iV = mze.v(i13, i12);
            i50[] i50VarArr3 = (this.c && (i13 == 536870912 || i13 == 805306368 || i13 == 4)) ? this.g : this.f;
            int i14 = vu5Var.Q0;
            cse cseVar = this.e;
            cseVar.i = i14;
            cseVar.j = vu5Var.R0;
            if (mze.a < 21 && i12 == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i15 = 0; i15 < 6; i15++) {
                    iArr2[i15] = i15;
                }
            } else {
                iArr2 = iArr;
            }
            this.d.i = iArr2;
            g50 g50Var = new g50(i11, i12, i13);
            for (i50 i50Var : i50VarArr3) {
                try {
                    g50 g50VarE = i50Var.e(g50Var);
                    if (i50Var.isActive()) {
                        g50Var = g50VarE;
                    }
                } catch (AudioProcessor$UnhandledAudioFormatException e) {
                    throw new AudioSink$ConfigurationException(e, vu5Var);
                }
            }
            int i16 = g50Var.c;
            int i17 = g50Var.b;
            int iO = mze.o(i17);
            int iV2 = mze.v(i16, i17);
            i2 = g50Var.a;
            i3 = i16;
            i50VarArr = i50VarArr3;
            i = iV;
            i5 = iO;
            i6 = iV2;
            i4 = 0;
        } else {
            i50[] i50VarArr4 = new i50[0];
            i = -1;
            if (v(vu5Var, this.v)) {
                String str = vu5Var.A0;
                str.getClass();
                int iB = b49.b(str, vu5Var.x0);
                iIntValue = mze.o(i12);
                i50VarArr = i50VarArr4;
                i2 = i11;
                i3 = iB;
                i4 = 1;
            } else {
                Pair pairF = f(vu5Var, this.a);
                if (pairF == null) {
                    String strValueOf = String.valueOf(vu5Var);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 37);
                    sb.append("Unable to configure passthrough for: ");
                    sb.append(strValueOf);
                    throw new AudioSink$ConfigurationException(sb.toString(), vu5Var);
                }
                int iIntValue2 = ((Integer) pairF.first).intValue();
                iIntValue = ((Integer) pairF.second).intValue();
                i50VarArr = i50VarArr4;
                i2 = i11;
                i3 = iIntValue2;
                i4 = 2;
            }
            i5 = iIntValue;
            i6 = -1;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i2, i5, i3);
        swb.h(minBufferSize != -2);
        double d = this.k ? 8.0d : 1.0d;
        this.p.getClass();
        if (i4 != 0) {
            if (i4 == 1) {
                i7 = i4;
                iJ = xie.l((50000000 * om3.f(i3)) / 1000000);
            } else {
                if (i4 != 2) {
                    throw new IllegalArgumentException();
                }
                iJ = xie.l(((i3 == 5 ? 500000 : 250000) * om3.f(i3)) / 1000000);
                i7 = i4;
            }
            i8 = i;
            i9 = i2;
            i10 = i3;
            i50VarArr2 = i50VarArr;
        } else {
            i7 = i4;
            long j = i2;
            i8 = i;
            i9 = i2;
            long j2 = i6;
            i10 = i3;
            i50VarArr2 = i50VarArr;
            iJ = mze.j(minBufferSize * 4, xie.l(((250000 * j) * j2) / 1000000), xie.l(((750000 * j) * j2) / 1000000));
        }
        int iMax = (((Math.max(minBufferSize, (int) (iJ * d)) + i6) - 1) / i6) * i6;
        if (i10 == 0) {
            String strValueOf2 = String.valueOf(vu5Var);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 48);
            sb2.append("Invalid output encoding (mode=");
            sb2.append(i7);
            sb2.append(") for: ");
            sb2.append(strValueOf2);
            throw new AudioSink$ConfigurationException(sb2.toString(), vu5Var);
        }
        if (i5 != 0) {
            this.a0 = false;
            r44 r44Var = new r44(vu5Var, i8, i7, i6, i9, i5, i10, iMax, i50VarArr2);
            if (n()) {
                this.s = r44Var;
                return;
            } else {
                this.t = r44Var;
                return;
            }
        }
        String strValueOf3 = String.valueOf(vu5Var);
        StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 54);
        sb3.append("Invalid output channel config (mode=");
        sb3.append(i7);
        sb3.append(") for: ");
        sb3.append(strValueOf3);
        throw new AudioSink$ConfigurationException(sb3.toString(), vu5Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c() throws java.lang.Exception {
        /*
            r9 = this;
            int r0 = r9.R
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.R = r2
        L9:
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            int r4 = r9.R
            i50[] r5 = r9.K
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.c()
        L1f:
            r9.q(r7)
            boolean r0 = r4.d()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.R
            int r0 = r0 + r1
            r9.R = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.O
            if (r0 == 0) goto L3b
            r9.w(r7, r0)
            java.nio.ByteBuffer r0 = r9.O
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.R = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b54.c():boolean");
    }

    public final void d() {
        if (n()) {
            this.B = 0L;
            this.C = 0L;
            this.D = 0L;
            this.E = 0L;
            this.b0 = false;
            this.F = 0;
            this.x = new t44(h().a, h().b, 0L, 0L);
            this.I = 0L;
            this.w = null;
            this.j.clear();
            this.M = null;
            this.N = 0;
            this.O = null;
            this.T = false;
            this.S = false;
            this.R = -1;
            this.z = null;
            this.A = 0;
            this.e.o = 0L;
            int i = 0;
            while (true) {
                i50[] i50VarArr = this.K;
                if (i >= i50VarArr.length) {
                    break;
                }
                i50 i50Var = i50VarArr[i];
                i50Var.flush();
                this.L[i] = i50Var.a();
                i++;
            }
            m60 m60Var = this.i;
            AudioTrack audioTrack = m60Var.c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.u.pause();
            }
            if (o(this.u)) {
                ul7 ul7Var = this.m;
                ul7Var.getClass();
                this.u.unregisterStreamEventCallback((z44) ul7Var.b);
                ((Handler) ul7Var.a).removeCallbacksAndMessages(null);
            }
            AudioTrack audioTrack2 = this.u;
            this.u = null;
            if (mze.a < 21 && !this.V) {
                this.W = 0;
            }
            r44 r44Var = this.s;
            if (r44Var != null) {
                this.t = r44Var;
                this.s = null;
            }
            m60Var.l = 0L;
            m60Var.w = 0;
            m60Var.v = 0;
            m60Var.m = 0L;
            m60Var.C = 0L;
            m60Var.F = 0L;
            m60Var.k = false;
            m60Var.c = null;
            m60Var.f = null;
            this.h.close();
            new l44(this, audioTrack2).start();
        }
        this.o.b = null;
        this.n.b = null;
    }

    public final int g(vu5 vu5Var) {
        if (!"audio/raw".equals(vu5Var.A0)) {
            return ((this.a0 || !v(vu5Var, this.v)) && f(vu5Var, this.a) == null) ? 0 : 2;
        }
        int i = vu5Var.P0;
        if (mze.B(i)) {
            return (i == 2 || (this.c && i == 4)) ? 2 : 1;
        }
        return 0;
    }

    public final t44 h() {
        t44 t44Var = this.w;
        if (t44Var != null) {
            return t44Var;
        }
        ArrayDeque arrayDeque = this.j;
        return !arrayDeque.isEmpty() ? (t44) arrayDeque.getLast() : this.x;
    }

    public final long i() {
        return this.t.c == 0 ? this.B / r0.b : this.C;
    }

    public final long j() {
        return this.t.c == 0 ? this.D / r0.d : this.E;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f5, code lost:
    
        if (r10.a() == 0) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02c0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k(java.nio.ByteBuffer r25, long r26, int r28) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 964
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b54.k(java.nio.ByteBuffer, long, int):boolean");
    }

    public final boolean l() {
        return n() && this.i.b(j());
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m() throws com.google.android.exoplayer2.audio.AudioSink$InitializationException {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b54.m():void");
    }

    public final boolean n() {
        return this.u != null;
    }

    public final void p() {
        if (this.T) {
            return;
        }
        this.T = true;
        long j = j();
        m60 m60Var = this.i;
        m60Var.z = m60Var.a();
        m60Var.x = SystemClock.elapsedRealtime() * 1000;
        m60Var.A = j;
        this.u.stop();
        this.A = 0;
    }

    public final void q(long j) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.K.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.L[i - 1];
            } else {
                byteBuffer = this.M;
                if (byteBuffer == null) {
                    byteBuffer = i50.a;
                }
            }
            if (i == length) {
                w(j, byteBuffer);
            } else {
                i50 i50Var = this.K[i];
                if (i > this.R) {
                    i50Var.b(byteBuffer);
                }
                ByteBuffer byteBufferA = i50Var.a();
                this.L[i] = byteBufferA;
                if (byteBufferA.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i--;
            }
        }
    }

    public final void r() {
        d();
        for (i50 i50Var : this.f) {
            i50Var.reset();
        }
        for (i50 i50Var2 : this.g) {
            i50Var2.reset();
        }
        this.U = false;
        this.a0 = false;
    }

    public final void s(vxa vxaVar, boolean z) {
        t44 t44VarH = h();
        if (vxaVar.equals(t44VarH.a) && z == t44VarH.b) {
            return;
        }
        t44 t44Var = new t44(vxaVar, z, -9223372036854775807L, -9223372036854775807L);
        if (n()) {
            this.w = t44Var;
        } else {
            this.x = t44Var;
        }
    }

    public final void t(vxa vxaVar) {
        if (n()) {
            try {
                this.u.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(vxaVar.a).setPitch(vxaVar.b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                oyb.b("Failed to set playback params", e);
            }
            vxaVar = new vxa(this.u.getPlaybackParams().getSpeed(), this.u.getPlaybackParams().getPitch());
            float f = vxaVar.a;
            m60 m60Var = this.i;
            m60Var.j = f;
            l60 l60Var = m60Var.f;
            if (l60Var != null) {
                l60Var.a();
            }
        }
        this.y = vxaVar;
    }

    public final boolean u() {
        if (!this.Y && "audio/raw".equals(this.t.a.A0)) {
            int i = this.t.a.P0;
            if (this.c) {
                int i2 = mze.a;
                if (i == 536870912 || i == 805306368 || i == 4) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean v(vu5 vu5Var, j20 j20Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i;
        int iO;
        int i2 = mze.a;
        if (i2 < 29 || (i = this.l) == 0) {
            return false;
        }
        String str = vu5Var.A0;
        str.getClass();
        int iB = b49.b(str, vu5Var.x0);
        if (iB == 0 || (iO = mze.o(vu5Var.N0)) == 0) {
            return false;
        }
        AudioFormat audioFormatE = e(vu5Var.O0, iO, iB);
        AudioAttributes audioAttributesA = j20Var.a();
        int playbackOffloadSupport = i2 >= 31 ? AudioManager.getPlaybackOffloadSupport(audioFormatE, audioAttributesA) : !AudioManager.isOffloadedPlaybackSupported(audioFormatE, audioAttributesA) ? 0 : (i2 == 30 && mze.d.startsWith("Pixel")) ? 2 : 1;
        if (playbackOffloadSupport == 0) {
            return false;
        }
        if (playbackOffloadSupport == 1) {
            return ((vu5Var.Q0 != 0 || vu5Var.R0 != 0) && (i == 1)) ? false : true;
        }
        if (playbackOffloadSupport == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(long r13, java.nio.ByteBuffer r15) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b54.w(long, java.nio.ByteBuffer):void");
    }
}
