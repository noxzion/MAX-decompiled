package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.gms.tasks.Task;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import one.me.sdk.emoji.sprite.IllegalWidthSpriteException;

/* loaded from: classes2.dex */
public final class it4 implements jtc, yx4, i75, iae, g1e, hx9 {
    public static it4 X;
    public static final le4 o = new le4();
    public Object a;
    public Object b;
    public Object c;

    public /* synthetic */ it4(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override // defpackage.i75
    /* renamed from: B */
    public bpe mo130B(int i, int i2) {
        i75 i75Var = (i75) this.a;
        if (i2 != 3) {
            return i75Var.mo130B(i, i2);
        }
        SparseArray sparseArray = (SparseArray) this.c;
        w1e w1eVar = (w1e) sparseArray.get(i);
        if (w1eVar != null) {
            return w1eVar;
        }
        w1e w1eVar2 = new w1e(i75Var.mo130B(i, i2), (s1e) this.b);
        sparseArray.put(i, w1eVar2);
        return w1eVar2;
    }

    @Override // defpackage.i75
    public void M(vtc vtcVar) {
        ((i75) this.a).M(vtcVar);
    }

    public xm1 a() {
        Objects.requireNonNull((ge1) this.a);
        Objects.requireNonNull((w8f) this.b);
        return new xm1(this);
    }

    @Override // defpackage.jtc
    public void b(bke bkeVar, h75 h75Var, pse pseVar) {
        this.b = bkeVar;
        pseVar.a();
        pseVar.b();
        ape apeVarB = h75Var.B(pseVar.e, 5);
        this.c = apeVarB;
        apeVarB.d((vu5) this.a);
    }

    @Override // defpackage.iae
    public void c(lbe lbeVar) {
        ybe ybeVar = (ybe) this.c;
        long j = ((ol) this.a).a;
        CopyOnWriteArraySet copyOnWriteArraySet = ybeVar.o;
        boolean zContains = copyOnWriteArraySet.contains(Long.valueOf(j));
        if (zContains) {
            copyOnWriteArraySet.remove(Long.valueOf(j));
            ((jee) ybeVar.X.getValue()).d(j);
        }
        if (zContains) {
            udd.q(ybe.F0, "executeTask: cancelling task after processing with requestId=" + ((ol) this.a).a);
            return;
        }
        if (!((ExecutorService) ((ybe) this.c).C0.getValue()).isShutdown()) {
            if (((qce) this.b).b().a.get()) {
                return;
            }
            ((ExecutorService) ((ybe) this.c).C0.getValue()).execute(new tbe(this, (ol) this.a, (qce) this.b, lbeVar));
            return;
        }
        ol olVar = (ol) this.a;
        if (olVar instanceof ip7) {
            ybe ybeVar2 = (ybe) this.c;
            ybeVar2.getClass();
            if (!(olVar instanceof ip7) || ybeVar2.b == null) {
                return;
            }
            udd.n(ybe.F0, "countDownSyncLogoutLatch");
            ybeVar2.b.countDown();
        }
    }

    @Override // defpackage.iae
    public void d(uae uaeVar) {
        if (((ExecutorService) ((ybe) this.c).C0.getValue()).isShutdown() || ((qce) this.b).b().a.get()) {
            return;
        }
        ((ExecutorService) ((ybe) this.c).C0.getValue()).execute(new ube(this, (qce) this.b, (ol) this.a, uaeVar));
    }

    public void e() {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        MediaCodec mediaCodec = (MediaCodec) this.a;
        int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, WorkRequest.MIN_BACKOFF_MILLIS);
        if (iDequeueOutputBuffer != -3) {
            k3f k3fVar = (k3f) this.b;
            if (iDequeueOutputBuffer == -2) {
                if (k3fVar != null) {
                    MediaFormat outputFormat = mediaCodec.getOutputFormat();
                    xc9 xc9Var = k3fVar.c;
                    xc9Var.a = ((MediaMuxer) xc9Var.f).addTrack(outputFormat);
                    return;
                }
                return;
            }
            if (iDequeueOutputBuffer == -1 || iDequeueOutputBuffer < 0) {
                return;
            }
            if (bufferInfo.size > 0 && k3fVar != null) {
                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                if ((bufferInfo.flags & 2) == 0) {
                    float f = (float) (((int) (((bufferInfo.presentationTimeUs / (k3fVar.y - k3fVar.x)) * 100.0d) * 100.0d)) / 100.0d);
                    of3 of3Var = (of3) k3fVar.w.b;
                    if (of3Var != null) {
                        try {
                            of3Var.accept(Float.valueOf(f));
                        } catch (Throwable th) {
                            udd.s("o6a", "convertVideo: progress accept failed", th);
                        }
                    }
                }
                xc9 xc9Var2 = k3fVar.c;
                if (xc9Var2.b()) {
                    boolean z = xc9Var2.c;
                    MediaMuxer mediaMuxer = (MediaMuxer) xc9Var2.f;
                    if (!z) {
                        mediaMuxer.start();
                        xc9Var2.c = true;
                    }
                    xc9Var2.a();
                    mediaMuxer.writeSampleData(xc9Var2.a, outputBuffer, bufferInfo);
                } else {
                    ((ArrayList) xc9Var2.g).add(new wc9(xc9Var2.a, outputBuffer, bufferInfo));
                }
            }
            mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
            if ((bufferInfo.flags & 4) == 0 || k3fVar == null) {
                return;
            }
            MediaCodec mediaCodec2 = (MediaCodec) k3fVar.h.a;
            if (mediaCodec2 != null) {
                mediaCodec2.stop();
            }
            MediaCodec mediaCodec3 = (MediaCodec) k3fVar.h.a;
            if (mediaCodec3 != null) {
                mediaCodec3.release();
            }
            k3fVar.g.a();
            ((MediaMuxer) k3fVar.c.f).stop();
            ((MediaMuxer) k3fVar.c.f).release();
            k3fVar.l = true;
        }
    }

    @Override // defpackage.iae
    public long f() {
        return ((ol) this.a).a;
    }

    @Override // defpackage.jtc
    public void g(yze yzeVar) {
        long jC;
        long j;
        swb.i((bke) this.b);
        int i = mze.a;
        bke bkeVar = (bke) this.b;
        synchronized (bkeVar) {
            try {
                long j2 = bkeVar.c;
                jC = j2 != -9223372036854775807L ? j2 + bkeVar.b : bkeVar.c();
            } finally {
            }
        }
        bke bkeVar2 = (bke) this.b;
        synchronized (bkeVar2) {
            j = bkeVar2.b;
        }
        if (jC == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        vu5 vu5Var = (vu5) this.a;
        if (j != vu5Var.E0) {
            tu5 tu5VarA = vu5Var.a();
            tu5VarA.o = j;
            vu5 vu5Var2 = new vu5(tu5VarA);
            this.a = vu5Var2;
            ((ape) this.c).d(vu5Var2);
        }
        int iC = yzeVar.c();
        ((ape) this.c).c(iC, yzeVar);
        ((ape) this.c).b(jC, 1, iC, 0, null);
    }

    @Override // defpackage.g1e
    public int h(long j) {
        long[] jArr = (long[]) this.c;
        int iB = mze.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public long i() {
        q74 q74Var = (q74) this.c;
        if (q74Var != null) {
            return q74Var.o;
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.zx4 j(int r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            java.lang.Object r2 = r0.c
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            boolean r3 = r2.containsKey(r3)
            if (r3 == 0) goto L1d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r20)
            java.lang.Object r0 = r2.get(r0)
            zx4 r0 = (defpackage.zx4) r0
            return r0
        L1d:
            java.lang.Object r3 = r0.a
            yx4 r3 = (defpackage.yx4) r3
            boolean r4 = r3.o(r1)
            if (r4 == 0) goto Ldb
            zx4 r3 = r3.r(r1)
            java.util.Objects.requireNonNull(r3)
            java.lang.Object r0 = r0.b
            xe6 r0 = (defpackage.xe6) r0
            java.lang.Class<androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk> r4 = androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk.class
            java.util.ArrayList r0 = r0.k(r4)
            java.util.Iterator r0 = r0.iterator()
        L3c:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L72
            java.lang.Object r4 = r0.next()
            androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk r4 = (androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk) r4
            if (r4 == 0) goto L3c
            r0 = 4
            if (r1 == r0) goto L68
            r0 = 5
            if (r1 == r0) goto L5e
            r0 = 6
            if (r1 == r0) goto L54
            goto L72
        L54:
            android.util.Size r0 = new android.util.Size
            r4 = 1440(0x5a0, float:2.018E-42)
            r6 = 1080(0x438, float:1.513E-42)
            r0.<init>(r4, r6)
            goto L73
        L5e:
            android.util.Size r0 = new android.util.Size
            r4 = 960(0x3c0, float:1.345E-42)
            r6 = 720(0x2d0, float:1.009E-42)
            r0.<init>(r4, r6)
            goto L73
        L68:
            android.util.Size r0 = new android.util.Size
            r4 = 640(0x280, float:8.97E-43)
            r6 = 480(0x1e0, float:6.73E-43)
            r0.<init>(r4, r6)
            goto L73
        L72:
            r0 = 0
        L73:
            if (r0 != 0) goto L77
            r5 = r3
            goto Ldc
        L77:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.List r6 = r3.d()
            java.util.Iterator r6 = r6.iterator()
        L84:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Lc3
            java.lang.Object r7 = r6.next()
            g90 r7 = (defpackage.g90) r7
            int r9 = r7.a
            int r13 = r0.getWidth()
            int r14 = r0.getHeight()
            g90 r15 = new g90
            int r12 = r7.i
            int r11 = r7.j
            java.lang.String r10 = r7.b
            int r8 = r7.c
            int r5 = r7.d
            r19 = r0
            int r0 = r7.g
            int r7 = r7.h
            r16 = r8
            r8 = r15
            r18 = r11
            r11 = r16
            r17 = r12
            r12 = r5
            r5 = r15
            r15 = r0
            r16 = r7
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r4.add(r5)
            r0 = r19
            goto L84
        Lc3:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto Lca
            goto Ldb
        Lca:
            int r0 = r3.a()
            int r5 = r3.b()
            java.util.List r3 = r3.c()
            f90 r5 = defpackage.f90.e(r0, r5, r3, r4)
            goto Ldc
        Ldb:
            r5 = 0
        Ldc:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r20)
            r2.put(r0, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.it4.j(int):zx4");
    }

    @Override // defpackage.g1e
    public long k(int i) {
        swb.e(i >= 0);
        long[] jArr = (long[]) this.c;
        swb.e(i < jArr.length);
        return jArr[i];
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        zgc zgcVar = (zgc) this.a;
        String str = (String) this.b;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.c;
        synchronized (zgcVar.a) {
            zgcVar.a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m() throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 1240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.it4.m():boolean");
    }

    public boolean n() throws IOException {
        String strTrim;
        if (((String) this.c) != null) {
            return true;
        }
        Queue queue = (Queue) this.b;
        if (!queue.isEmpty()) {
            String str = (String) queue.poll();
            str.getClass();
            this.c = str;
            return true;
        }
        do {
            String line = ((BufferedReader) this.a).readLine();
            this.c = line;
            if (line == null) {
                return false;
            }
            strTrim = line.trim();
            this.c = strTrim;
        } while (strTrim.isEmpty());
        return true;
    }

    @Override // defpackage.yx4
    public boolean o(int i) {
        return ((yx4) this.a).o(i) && j(i) != null;
    }

    public void p(oz3 oz3Var, Uri uri, Map map, long j, long j2, h75 h75Var) throws UnrecognizedInputFormatException {
        boolean z;
        boolean z2 = true;
        q74 q74Var = new q74(oz3Var, j, j2);
        this.c = q74Var;
        if (((d75) this.b) != null) {
            return;
        }
        d75[] d75VarArrB = ((j75) this.a).b(uri, map);
        if (d75VarArrB.length == 1) {
            this.b = d75VarArrB[0];
        } else {
            int length = d75VarArrB.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                d75 d75Var = d75VarArrB[i];
                try {
                } catch (EOFException unused) {
                    z = ((d75) this.b) != null || q74Var.o == j;
                } catch (Throwable th) {
                    if (((d75) this.b) == null && q74Var.o != j) {
                        z2 = false;
                    }
                    swb.h(z2);
                    q74Var.Y = 0;
                    throw th;
                }
                if (d75Var.h(q74Var)) {
                    this.b = d75Var;
                    q74Var.Y = 0;
                    break;
                } else {
                    z = ((d75) this.b) != null || q74Var.o == j;
                    swb.h(z);
                    q74Var.Y = 0;
                    i++;
                }
            }
            if (((d75) this.b) == null) {
                int i2 = mze.a;
                StringBuilder sb = new StringBuilder();
                for (int i3 = 0; i3 < d75VarArrB.length; i3++) {
                    sb.append(d75VarArrB[i3].getClass().getSimpleName());
                    if (i3 < d75VarArrB.length - 1) {
                        sb.append(", ");
                    }
                }
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder(me4.e(58, string));
                sb2.append("None of the available extractors (");
                sb2.append(string);
                sb2.append(") could read the stream.");
                String string2 = sb2.toString();
                uri.getClass();
                throw new UnrecognizedInputFormatException(string2, null, false, 1);
            }
        }
        ((d75) this.b).g(h75Var);
    }

    @Override // defpackage.g1e
    public List q(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            List list = (List) this.a;
            if (i >= list.size()) {
                break;
            }
            int i2 = i * 2;
            long[] jArr = (long[]) this.b;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                iqf iqfVar = (iqf) list.get(i);
                tw3 tw3Var = iqfVar.a;
                if (tw3Var.X == -3.4028235E38f) {
                    arrayList2.add(iqfVar);
                } else {
                    arrayList.add(tw3Var);
                }
            }
            i++;
        }
        Collections.sort(arrayList2, new xb4(29));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            rw3 rw3VarA = ((iqf) arrayList2.get(i3)).a.a();
            rw3VarA.e = (-1) - i3;
            rw3VarA.f = 1;
            arrayList.add(rw3VarA.a());
        }
        return arrayList;
    }

    @Override // defpackage.yx4
    public zx4 r(int i) {
        return j(i);
    }

    public String s() {
        if (!n()) {
            throw new NoSuchElementException();
        }
        String str = (String) this.c;
        this.c = null;
        return str;
    }

    public void t(nb7 nb7Var) {
        jr1 jr1Var = (jr1) this.c;
        if (jr1Var != null) {
            jr1Var.run();
        }
        jr1 jr1Var2 = new jr1((pc7) this.a, nb7Var);
        this.c = jr1Var2;
        ((Handler) this.b).postAtFrontOfQueue(jr1Var2);
    }

    @Override // defpackage.g1e
    public int u() {
        return ((long[]) this.c).length;
    }

    public Bitmap v(hu4 hu4Var) {
        Bitmap bitmap = (Bitmap) ((xm0) ((jj7) this.a).b).c(hu4Var);
        if (bitmap != null) {
            return bitmap;
        }
        int i = hu4Var.a;
        Bitmap bitmap2 = ((Bitmap[]) ((jj7) this.a).a)[i];
        if (bitmap2 != null) {
            cv4 cv4Var = (cv4) this.b;
            int iX = i == 24 ? a24.X(cv4Var.a() * 1) : a24.X(cv4Var.a() * 13);
            boolean z = bitmap2.getWidth() == iX;
            if (!z) {
                String name = cv4.class.getName();
                StringBuilder sbI = rf0.i("Sprite is not width enough - index: ", i, "; width: ", bitmap2.getWidth(), "; requiredWidth: ");
                sbI.append(iX);
                udd.s(name, "Sprite is not width enough, may be a problem of extracting emoji", new IllegalWidthSpriteException(sbI.toString()));
            }
            if (z) {
                float f = hu4Var.b;
                cv4 cv4Var2 = (cv4) this.b;
                int iX2 = a24.X(((Number) cv4Var2.b.getValue()).floatValue() * f);
                int iX3 = a24.X(((Number) cv4Var2.b.getValue()).floatValue() * hu4Var.c);
                int iX4 = a24.X(cv4Var2.a());
                Rect rect = cv4.c;
                rect.left = 0;
                rect.top = 0;
                rect.right = iX4;
                rect.bottom = iX4;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, gwf.j(iX2, 0, bitmap2.getWidth() - iX4), gwf.j(iX3, 0, bitmap2.getHeight() - iX4), iX4, iX4);
                ((xm0) ((jj7) this.a).b).d(new hu4(hu4Var.a, hu4Var.b, hu4Var.c), bitmapCreateBitmap);
                return bitmapCreateBitmap;
            }
        }
        String name2 = it4.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name2, us8.k("Cannot resolve SpriteBitmap. It's null - ", bitmap2 == null), null);
        }
        bv4 bv4Var = (bv4) this.c;
        bv4Var.g.computeIfAbsent(Integer.valueOf(i), new di(9, new q8(i, 2, bv4Var)));
        return null;
    }

    @Override // defpackage.i75
    public void w() {
        ((i75) this.a).w();
    }

    public it4() {
        this.b = w8f.a;
    }

    public it4(String str) {
        tu5 tu5Var = new tu5();
        tu5Var.k = str;
        this.a = new vu5(tu5Var);
    }

    public it4(i75 i75Var, s1e s1eVar) {
        this.a = i75Var;
        this.b = s1eVar;
        this.c = new SparseArray();
    }

    public it4(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.b = arrayDeque;
        this.a = bufferedReader;
    }
}
