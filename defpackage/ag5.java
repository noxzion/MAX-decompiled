package defpackage;

import java.io.File;
import java.net.URI;
import java.nio.ByteBuffer;
import kotlinx.coroutines.internal.ContextScope;
import one.me.sdk.transfer.exceptions.HttpErrorException;
import one.me.sdk.transfer.exceptions.UnexpectedResponseBodyException;

/* loaded from: classes2.dex */
public final class ag5 {
    public final int a;
    public final String b;
    public final zpe c;
    public final String d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final URI h;
    public final File i;
    public final long j;
    public final m2d k;
    public final tc9 l;
    public final r7e m;
    public final tc9 n;
    public final r7e o;
    public final h37 p;
    public final ContextScope q;
    public long r;
    public String s;
    public final oxe t;
    public final boolean u;

    public ag5(String str, String str2, pae paeVar, r7e r7eVar, t97 t97Var, t97 t97Var2, t97 t97Var3, int i, String str3, zpe zpeVar) throws HttpErrorException {
        String strConcat;
        String str4;
        this.a = i;
        this.b = str3;
        this.c = zpeVar;
        String name = ag5.class.getName();
        this.d = name;
        this.e = r7eVar;
        this.f = t97Var3;
        this.g = t97Var2;
        this.h = new URI(str);
        File file = new File(str2);
        this.i = file;
        long length = file.length();
        this.j = length;
        m2d m2dVar = new m2d();
        m2dVar.f = zpeVar.b();
        int iT = hr1.t(i);
        if (iT == 0) {
            strConcat = "HTTP_UPLOAD_IMAGE";
        } else if (iT == 1) {
            strConcat = "HTTP_UPLOAD_AUDIO";
        } else if (iT == 2) {
            strConcat = "HTTP_UPLOAD_VIDEO";
        } else if (iT != 3) {
            if (i == 1) {
                str4 = "PHOTO";
            } else if (i == 2) {
                str4 = "AUDIO";
            } else if (i == 3) {
                str4 = "VIDEO";
            } else if (i == 4) {
                str4 = "FILE";
            } else {
                if (i != 5) {
                    throw null;
                }
                str4 = "STICKER";
            }
            strConcat = "HTTP_UPLOAD_".concat(str4);
        } else {
            strConcat = "HTTP_UPLOAD_FILE";
        }
        m2dVar.a = strConcat;
        this.k = m2dVar;
        this.l = uc9.a();
        this.m = new r7e(new qf5(this, 0));
        this.n = uc9.a();
        this.o = new r7e(new xq(13, t97Var2));
        this.p = lp.a();
        this.q = n1g.a((ju3) ((n3a) paeVar).d.getValue());
        this.t = new oxe(t97Var, zpeVar, length, i);
        this.u = true;
        if (!file.exists()) {
            udd.s(name, "File by path not found=".concat(str2), null);
            throw new HttpErrorException("File not found", null, null, 6);
        }
        if (length == 0) {
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.w0, name, "Upload failed: trying to upload file with zero length", null);
            }
            throw new HttpErrorException("File is zero length", null, null, 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r12v3, types: [i26] */
    /* JADX WARN: Type inference failed for: r8v8, types: [i26] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.ag5 r8, defpackage.fle r9, defpackage.xve r10, java.nio.channels.AsynchronousFileChannel r11, defpackage.sf5 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 199
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag5.a(ag5, fle, xve, java.nio.channels.AsynchronousFileChannel, sf5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String b(String str) {
        Object kccVar;
        int i;
        int i2;
        try {
            int length = str.length();
            int i3 = 0;
            while (true) {
                i2 = -1;
                if (i3 >= length) {
                    i3 = -1;
                    break;
                }
                if (str.charAt(i3) == '{') {
                    break;
                }
                i3++;
            }
            int length2 = str.length() - 1;
            if (length2 >= 0) {
                while (true) {
                    int i4 = length2 - 1;
                    if (str.charAt(length2) == '}') {
                        i2 = length2;
                        break;
                    }
                    if (i4 < 0) {
                        break;
                    }
                    length2 = i4;
                }
            }
            kccVar = str.substring(i3, i2 + 1);
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (kccVar instanceof kcc) {
            kccVar = null;
        }
        String str2 = (String) kccVar;
        if (str2 == null && ((i = this.a) == 1 || i == 5)) {
            this.c.e(new UnexpectedResponseBodyException("Not found token in response", str));
        }
        return str2;
    }

    public final void c(xve xveVar, long j, long j2, long j3) {
        StringBuilder sb = new StringBuilder();
        long j4 = (j + j2) - 1;
        StringBuilder sbK = hr1.k(j, "Content-Range: bytes ", "-");
        sbK.append(j4);
        sbK.append("/");
        sbK.append(j3);
        sbK.append("\n");
        sb.append(sbK.toString());
        sb.append("Content-Length: " + j2 + "\n");
        sb.append('\n');
        String string = sb.toString();
        if (this.u) {
            String str = this.d;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, str, xveVar + ": remained headers " + string, null);
            }
        }
        ((ByteBuffer) this.o.getValue()).clear();
        ((ByteBuffer) this.o.getValue()).put(string.getBytes(e22.a));
        ((ByteBuffer) this.o.getValue()).flip();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(defpackage.fle r11, defpackage.xve r12, kotlin.coroutines.Continuation r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag5.d(fle, xve, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0137 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0152 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0172 -> B:48:0x0174). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x018e -> B:15:0x0042). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(defpackage.fle r20, defpackage.xve r21, java.nio.channels.AsynchronousFileChannel r22, defpackage.i26 r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag5.e(fle, xve, java.nio.channels.AsynchronousFileChannel, i26, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0112 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r0v15, types: [qc9] */
    /* JADX WARN: Type inference failed for: r0v19, types: [qc9] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(defpackage.fle r19, defpackage.xve r20, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag5.f(fle, xve, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
