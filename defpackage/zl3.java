package defpackage;

import android.graphics.drawable.Drawable;
import androidx.cardview.widget.CardView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class zl3 implements o20, gu3, v1b, gl0, fod, c6c {
    public static final zl3 a = new zl3();
    public static final /* synthetic */ zl3 b = new zl3();
    public static final zl3 c = new zl3();
    public static final zl3 o = new zl3();
    public static final zl3 X = new zl3();

    public static boolean e(File file) {
        Object kccVar;
        try {
            kccVar = Boolean.valueOf(file.exists() && file.canRead());
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Object obj = Boolean.FALSE;
        if (kccVar instanceof kcc) {
            kccVar = obj;
        }
        return ((Boolean) kccVar).booleanValue();
    }

    public static boolean f(String str) {
        Object kccVar;
        try {
            kccVar = Boolean.valueOf(e(new File(str)));
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Object obj = Boolean.FALSE;
        if (kccVar instanceof kcc) {
            kccVar = obj;
        }
        return ((Boolean) kccVar).booleanValue();
    }

    public static File g(File file, String str) {
        String str2;
        File file2 = new File(file, str);
        if (!file2.exists()) {
            return file2;
        }
        int iE0 = h0e.e0(str, '.', 0, 6);
        int i = 0;
        while (i < 100) {
            if (iE0 != -1) {
                str2 = str.substring(0, iE0) + "(" + (i + 1) + ")" + str.substring(iE0);
            } else {
                str2 = str + "(" + (i + 1) + ")";
            }
            File file3 = new File(file, str2);
            if (!file3.exists()) {
                return file3;
            }
            i++;
            file2 = file3;
        }
        return file2;
    }

    public static void j(String str) {
        Object kccVar;
        Object kccVar2;
        try {
            File file = new File(str);
            try {
                kccVar2 = Boolean.valueOf(file.exists() ? file.delete() : false);
            } catch (Throwable th) {
                kccVar2 = new kcc(th);
            }
            Object obj = Boolean.FALSE;
            if (kccVar2 instanceof kcc) {
                kccVar2 = obj;
            }
            kccVar = (Boolean) kccVar2;
        } catch (Throwable th2) {
            kccVar = new kcc(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (kccVar instanceof kcc) {
            kccVar = obj2;
        }
    }

    @Override // defpackage.gl0, defpackage.hl0
    public long a(long j) {
        return j;
    }

    @Override // defpackage.fod
    public long b(long j) {
        return -1L;
    }

    public at7 c(xu5 xu5Var) {
        int i = 1;
        int i2 = 0;
        String str = xu5Var.n;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new yo(i2);
                case "application/x-icy":
                    return new no6();
                case "application/id3":
                    return new wo6(null);
                case "application/x-emsg":
                    return new yo(i);
                case "application/x-scte35":
                    return new rmd();
            }
        }
        throw new IllegalArgumentException(rf0.h("Attempted to create decoder for unsupported MIME type: ", str));
    }

    public f55[] d(d55[] d55VarArr, bf0 bf0Var) {
        f55 f9Var;
        double dLog;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (d55 d55Var : d55VarArr) {
            if (d55Var == null || d55Var.b.length <= 1) {
                arrayList.add(null);
            } else {
                ts6 ts6VarI = ws6.i();
                ts6VarI.d(new d9(0L, 0L));
                arrayList.add(ts6VarI);
            }
        }
        int length = d55VarArr.length;
        long[][] jArr = new long[length][];
        for (int i2 = 0; i2 < d55VarArr.length; i2++) {
            d55 d55Var2 = d55VarArr[i2];
            if (d55Var2 == null) {
                jArr[i2] = new long[0];
            } else {
                int[] iArr = d55Var2.b;
                jArr[i2] = new long[iArr.length];
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    jArr[i2][i3] = d55Var2.a.c[iArr[i3]].w0;
                }
                Arrays.sort(jArr[i2]);
            }
        }
        int[] iArr2 = new int[length];
        long[] jArr2 = new long[length];
        for (int i4 = 0; i4 < length; i4++) {
            long[] jArr3 = jArr[i4];
            jArr2[i4] = jArr3.length == 0 ? 0L : jArr3[0];
        }
        f9.v(arrayList, jArr2);
        ia9 ia9VarG = og0.H().e().g();
        int i5 = 0;
        while (i5 < length) {
            long[] jArr4 = jArr[i5];
            if (jArr4.length > 1) {
                int length2 = jArr4.length;
                double[] dArr = new double[length2];
                int i6 = i;
                while (true) {
                    long[] jArr5 = jArr[i5];
                    dLog = 0.0d;
                    if (i6 >= jArr5.length) {
                        break;
                    }
                    long j = jArr5[i6];
                    if (j != -1) {
                        dLog = Math.log(j);
                    }
                    dArr[i6] = dLog;
                    i6++;
                }
                int i7 = length2 - 1;
                double d = dArr[i7] - dArr[i];
                int i8 = i;
                while (i8 < i7) {
                    double d2 = dArr[i8];
                    i8++;
                    ia9VarG.g(Double.valueOf(d == dLog ? 1.0d : (((d2 + dArr[i8]) * 0.5d) - dArr[i]) / d), Integer.valueOf(i5));
                    i = 0;
                    dLog = 0.0d;
                }
            }
            i5++;
            i = 0;
        }
        ws6 ws6VarJ = ws6.j(ia9VarG.h());
        for (int i9 = 0; i9 < ws6VarJ.size(); i9++) {
            int iIntValue = ((Integer) ws6VarJ.get(i9)).intValue();
            int i10 = iArr2[iIntValue] + 1;
            iArr2[iIntValue] = i10;
            jArr2[iIntValue] = jArr[iIntValue][i10];
            f9.v(arrayList, jArr2);
        }
        for (int i11 = 0; i11 < d55VarArr.length; i11++) {
            if (arrayList.get(i11) != null) {
                jArr2[i11] = jArr2[i11] * 2;
            }
        }
        f9.v(arrayList, jArr2);
        ts6 ts6VarI2 = ws6.i();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ts6 ts6Var = (ts6) arrayList.get(i12);
            ts6VarI2.d(ts6Var == null ? ws6.m() : ts6Var.j());
        }
        e8c e8cVarJ = ts6VarI2.j();
        f55[] f55VarArr = new f55[d55VarArr.length];
        for (int i13 = 0; i13 < d55VarArr.length; i13++) {
            d55 d55Var3 = d55VarArr[i13];
            if (d55Var3 != null) {
                int[] iArr3 = d55Var3.b;
                if (iArr3.length != 0) {
                    if (iArr3.length == 1) {
                        int i14 = iArr3[0];
                        int i15 = d55Var3.c;
                        f9Var = new ji5(d55Var3.a, new int[]{i14});
                    } else {
                        long j2 = 25000;
                        f9Var = new f9(d55Var3.a, iArr3, d55Var3.c, bf0Var, 10000, j2, j2, 1279, 719, 0.7f, 0.75f, (ws6) e8cVarJ.get(i13), y7e.a);
                    }
                    f55VarArr[i13] = f9Var;
                }
            }
        }
        return f55VarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d A[Catch: all -> 0x0082, TryCatch #1 {all -> 0x0082, blocks: (B:24:0x007a, B:21:0x005d, B:27:0x0084, B:19:0x004d), top: B:43:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084 A[Catch: all -> 0x0082, TRY_LEAVE, TryCatch #1 {all -> 0x0082, blocks: (B:24:0x007a, B:21:0x005d, B:27:0x0084, B:19:0x004d), top: B:43:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.io.Closeable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0077 -> B:24:0x007a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object h(java.io.File r13, java.io.InputStream r14, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof defpackage.lg5
            if (r0 == 0) goto L13
            r0 = r15
            lg5 r0 = (defpackage.lg5) r0
            int r1 = r0.A0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A0 = r1
            goto L18
        L13:
            lg5 r0 = new lg5
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r12 = r0.y0
            pu3 r15 = defpackage.pu3.a
            int r1 = r0.A0
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L43
            if (r1 != r3) goto L3b
            long r13 = r0.x0
            byte[] r1 = r0.w0
            java.io.OutputStream r4 = r0.Z
            java.io.Closeable r5 = r0.Y
            java.io.InputStream r6 = r0.X
            java.io.Closeable r7 = r0.o
            defpackage.wx3.H(r12)     // Catch: java.lang.Throwable -> L38
            r12 = r6
            r10 = r13
            r14 = r7
            r6 = r10
            goto L7a
        L38:
            r12 = move-exception
            r14 = r7
            goto L93
        L3b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L43:
            defpackage.wx3.H(r12)
            java.io.FileOutputStream r5 = new java.io.FileOutputStream
            r5.<init>(r13, r2)
            r12 = 8192(0x2000, float:1.148E-41)
            byte[] r12 = new byte[r12]     // Catch: java.lang.Throwable -> L82
            java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L82
            int r13 = r14.read(r12)     // Catch: java.lang.Throwable -> L82
            r6 = 0
            r1 = r12
            r12 = r14
            r4 = r5
        L5b:
            if (r13 < 0) goto L84
            java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L82
            r4.write(r1, r2, r13)     // Catch: java.lang.Throwable -> L82
            long r8 = (long) r13     // Catch: java.lang.Throwable -> L82
            long r6 = r6 + r8
            r0.o = r14     // Catch: java.lang.Throwable -> L82
            r0.X = r12     // Catch: java.lang.Throwable -> L82
            r0.Y = r5     // Catch: java.lang.Throwable -> L82
            r0.Z = r4     // Catch: java.lang.Throwable -> L82
            r0.w0 = r1     // Catch: java.lang.Throwable -> L82
            r0.x0 = r6     // Catch: java.lang.Throwable -> L82
            r0.A0 = r3     // Catch: java.lang.Throwable -> L82
            java.lang.Object r13 = defpackage.e07.O(r0)     // Catch: java.lang.Throwable -> L82
            if (r13 != r15) goto L7a
            return r15
        L7a:
            java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L82
            int r13 = r12.read(r1)     // Catch: java.lang.Throwable -> L82
            goto L5b
        L82:
            r12 = move-exception
            goto L93
        L84:
            r4.flush()     // Catch: java.lang.Throwable -> L82
            r12 = 0
            defpackage.urd.l(r5, r12)     // Catch: java.lang.Throwable -> L91
            defpackage.urd.l(r14, r12)
            jue r12 = defpackage.jue.a
            return r12
        L91:
            r12 = move-exception
            goto L99
        L93:
            throw r12     // Catch: java.lang.Throwable -> L94
        L94:
            r13 = move-exception
            defpackage.urd.l(r5, r12)     // Catch: java.lang.Throwable -> L91
            throw r13     // Catch: java.lang.Throwable -> L91
        L99:
            throw r12     // Catch: java.lang.Throwable -> L9a
        L9a:
            r13 = move-exception
            defpackage.urd.l(r14, r12)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl3.h(java.io.File, java.io.InputStream, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.c6c
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, ild[] ildVarArr) {
        String str = unsatisfiedLinkError instanceof hld ? ((hld) unsatisfiedLinkError).a : null;
        Objects.toString(unsatisfiedLinkError);
        if (str != null) {
            ", retrying for specific library ".concat(str);
        }
        for (ild ildVar : ildVarArr) {
            if (ildVar instanceof uue) {
                uue uueVar = (uue) ildVar;
                ildVar.b();
                uueVar.getClass();
                File file = uueVar.a;
                try {
                    t7e.d(file, new File(file, "dso_lock")).close();
                } catch (Exception unused) {
                    Objects.toString(file);
                }
            }
        }
        return true;
    }

    public void k(afc afcVar, float f) {
        egc egcVar = (egc) ((Drawable) afcVar.a);
        CardView cardView = (CardView) afcVar.b;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f != egcVar.e || egcVar.f != useCompatPadding || egcVar.g != preventCornerOverlap) {
            egcVar.e = f;
            egcVar.f = useCompatPadding;
            egcVar.g = preventCornerOverlap;
            egcVar.b(null);
            egcVar.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            afcVar.I(0, 0, 0, 0);
            return;
        }
        egc egcVar2 = (egc) ((Drawable) afcVar.a);
        float f2 = egcVar2.e;
        float f3 = egcVar2.a;
        int iCeil = (int) Math.ceil(fgc.a(f2, f3, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(fgc.b(f2, f3, cardView.getPreventCornerOverlap()));
        afcVar.I(iCeil, iCeil2, iCeil, iCeil2);
    }

    public boolean l(xu5 xu5Var) {
        String str = xu5Var.n;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        return lce.a(((Number) obj).intValue());
    }
}
