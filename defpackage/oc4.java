package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;

/* loaded from: classes.dex */
public final /* synthetic */ class oc4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oc4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a() {
        st5 st5Var = (st5) this.b;
        synchronized (st5Var.o) {
            try {
                if (st5Var.w0 == null) {
                    return;
                }
                try {
                    cu5 cu5VarD = st5Var.d();
                    int i = cu5VarD.e;
                    if (i == 2) {
                        synchronized (st5Var.o) {
                        }
                    }
                    if (i != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                    }
                    try {
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        zl3 zl3Var = st5Var.c;
                        Context context = st5Var.a;
                        zl3Var.getClass();
                        Typeface typefaceA = gte.a(context, new cu5[]{cu5VarD}, 0);
                        MappedByteBuffer mappedByteBufferF = n1g.F(st5Var.a, cu5VarD.a);
                        if (mappedByteBufferF == null || typefaceA == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            ByteBuffer byteBufferDuplicate = mappedByteBufferF.duplicate();
                            byteBufferDuplicate.position((int) d8.k(new ea6(byteBufferDuplicate)).b);
                            h39 h39Var = new h39();
                            byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                            int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                            h39Var.o = byteBufferDuplicate;
                            h39Var.a = iPosition;
                            int i2 = iPosition - byteBufferDuplicate.getInt(iPosition);
                            h39Var.b = i2;
                            h39Var.c = ((ByteBuffer) h39Var.o).getShort(i2);
                            o39 o39Var = new o39(typefaceA, h39Var);
                            Trace.endSection();
                            synchronized (st5Var.o) {
                                try {
                                    a06 a06Var = st5Var.w0;
                                    if (a06Var != null) {
                                        a06Var.B(o39Var);
                                    }
                                } finally {
                                }
                            }
                            st5Var.a();
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    synchronized (st5Var.o) {
                        try {
                            a06 a06Var2 = st5Var.w0;
                            if (a06Var2 != null) {
                                a06Var2.A(th2);
                            }
                            st5Var.a();
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x022a A[Catch: all -> 0x01ad, InterruptedException -> 0x0212, TRY_LEAVE, TryCatch #2 {InterruptedException -> 0x0212, blocks: (B:110:0x020c, B:112:0x0215, B:115:0x022a), top: B:227:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x020c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc4.run():void");
    }
}
