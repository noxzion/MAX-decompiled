package defpackage;

import android.os.SystemClock;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public final class ws4 implements nm6, i39 {
    public static final long[] X = new long[0];
    public long a;
    public final Object b;
    public final Object c;
    public final Object o;

    public ws4(kg5 kg5Var) {
        this.o = kg5Var;
        this.b = new ft4(0.3d, 0.0d, 6);
        this.c = new p7(1, false);
    }

    public void a(long j) {
        if (this.a != j) {
            this.a = j;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            kg5 kg5Var = (kg5) this.o;
            kg5Var.a = jElapsedRealtime;
            ((ft4) this.b).a(((p7) this.c).c(j, kg5Var.a));
        }
    }

    public void b(p39 p39Var, int i) {
        e07.j("Invalid metering mode " + i, i >= 1 && i <= 7);
        if ((i & 1) != 0) {
            ((ArrayList) this.b).add(p39Var);
        }
        if ((i & 2) != 0) {
            ((ArrayList) this.c).add(p39Var);
        }
    }

    public void c(int i) throws IOException {
        if (((InputStream) this.o).read((byte[]) this.b, 0, i) != i) {
            throw new IOException("read failed");
        }
        this.a += i;
    }

    @Override // defpackage.i39
    public long g() {
        return this.a;
    }

    @Override // defpackage.nm6
    public long getContentLength() {
        return this.a;
    }

    @Override // defpackage.nm6
    public String getContentType() {
        return (String) this.o;
    }

    @Override // defpackage.i39
    public int k() throws IOException {
        ByteBuffer byteBuffer = (ByteBuffer) this.c;
        byteBuffer.position(0);
        c(4);
        return byteBuffer.getInt();
    }

    @Override // defpackage.i39
    public void m(int i) {
        while (i > 0) {
            int iSkip = (int) ((InputStream) this.o).skip(i);
            if (iSkip < 1) {
                throw new IOException("Skip didn't move at least 1 byte forward");
            }
            i -= iSkip;
            this.a += iSkip;
        }
    }

    @Override // defpackage.i39
    public int readUnsignedShort() throws IOException {
        ByteBuffer byteBuffer = (ByteBuffer) this.c;
        byteBuffer.position(0);
        c(2);
        return byteBuffer.getShort() & 65535;
    }

    @Override // defpackage.i39
    public long s() throws IOException {
        ((ByteBuffer) this.c).position(0);
        c(4);
        return r1.getInt() & 4294967295L;
    }

    @Override // defpackage.nm6
    public void writeTo(OutputStream outputStream) throws IOException {
        Iterator it = ((List) this.c).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String str = (String) this.b;
            if (!zHasNext) {
                byte[] bArr = km6.b;
                outputStream.write(bArr);
                km6.c(outputStream, str);
                outputStream.write(bArr);
                return;
            }
            mm6 mm6Var = (mm6) it.next();
            outputStream.write(km6.b);
            km6.c(outputStream, str);
            byte[] bArr2 = km6.a;
            outputStream.write(bArr2);
            km6.c(outputStream, mm6Var.b);
            outputStream.write(bArr2);
            mm6Var.a.writeTo(outputStream);
            outputStream.write(bArr2);
        }
    }

    public ws4(syc sycVar, zv zvVar) {
        this.b = sycVar;
        this.c = zvVar;
        int iF = sycVar.f();
        if (iF <= 64) {
            this.a = iF != 64 ? (-1) << iF : 0L;
            this.o = X;
            return;
        }
        this.a = 0L;
        int i = (iF - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iF & 63) != 0) {
            jArr[i - 1] = (-1) << iF;
        }
        this.o = jArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ws4(java.lang.String r13, java.util.List r14) {
        /*
            r12 = this;
            r12.<init>()
            r12.b = r13
            r12.c = r14
            java.lang.String r0 = "multipart/form-data; boundary="
            java.lang.String r13 = r0.concat(r13)
            r12.o = r13
            boolean r13 = r14.isEmpty()
            r0 = -1
            r2 = 0
            if (r13 == 0) goto L1a
            goto L35
        L1a:
            java.util.Iterator r13 = r14.iterator()
        L1e:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L35
            java.lang.Object r14 = r13.next()
            mm6 r14 = (defpackage.mm6) r14
            nm6 r14 = r14.a
            long r4 = r14.getContentLength()
            int r14 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r14 >= 0) goto L1e
            goto L90
        L35:
            java.lang.Object r13 = r12.c
            java.util.List r13 = (java.util.List) r13
            byte[] r14 = defpackage.km6.b
            int r14 = r14.length
            long r4 = (long) r14
            java.lang.Object r14 = r12.b
            java.lang.String r14 = (java.lang.String) r14
            int r14 = defpackage.km6.b(r14)
            long r6 = (long) r14
            long r4 = r4 + r6
            byte[] r14 = defpackage.km6.a
            int r14 = r14.length
            long r6 = (long) r14
            long r4 = r4 + r6
            java.util.Iterator r13 = r13.iterator()
        L50:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L8f
            java.lang.Object r14 = r13.next()
            mm6 r14 = (defpackage.mm6) r14
            byte[] r6 = defpackage.km6.b
            int r6 = r6.length
            long r6 = (long) r6
            long r4 = r4 + r6
            java.lang.Object r6 = r12.b
            java.lang.String r6 = (java.lang.String) r6
            int r6 = defpackage.km6.b(r6)
            long r6 = (long) r6
            long r4 = r4 + r6
            byte[] r6 = defpackage.km6.a
            int r7 = r6.length
            long r7 = (long) r7
            long r4 = r4 + r7
            nm6 r7 = r14.a
            long r8 = r7.getContentLength()
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 >= 0) goto L7c
            r10 = r0
            goto L8d
        L7c:
            java.lang.String r14 = r14.b
            int r14 = defpackage.km6.b(r14)
            int r8 = r6.length
            int r14 = r14 + r8
            long r8 = (long) r14
            long r10 = r7.getContentLength()
            long r10 = r10 + r8
            int r14 = r6.length
            long r6 = (long) r14
            long r10 = r10 + r6
        L8d:
            long r4 = r4 + r10
            goto L50
        L8f:
            r0 = r4
        L90:
            r12.a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ws4.<init>(java.lang.String, java.util.List):void");
    }

    public ws4(ws4 ws4Var) {
        this.b = Collections.unmodifiableList((ArrayList) ws4Var.b);
        this.c = Collections.unmodifiableList((ArrayList) ws4Var.c);
        this.o = Collections.unmodifiableList((ArrayList) ws4Var.o);
        this.a = ws4Var.a;
    }

    public ws4(p39 p39Var) {
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.o = new ArrayList();
        this.a = MultiFileUploader.UPLOAD_NEXT_INTERVAL;
        b(p39Var, 1);
    }

    public ws4(FileInputStream fileInputStream) {
        this.a = 0L;
        this.o = fileInputStream;
        byte[] bArr = new byte[4];
        this.b = bArr;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.c = byteBufferWrap;
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
    }
}
