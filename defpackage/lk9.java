package defpackage;

import android.media.MediaCodec;
import android.os.Trace;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import com.google.firebase.components.ComponentRegistrar;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* loaded from: classes.dex */
public final class lk9 implements ll8, j26, i13, cy, h28, dld {
    public static lk9 a;
    public static final /* synthetic */ lk9 b = new lk9();
    public static final hd1 c = new hd1(23);
    public static final lk9 o = new lk9();
    public static final lk9 X = new lk9();
    public static final lk9 Y = new lk9();
    public static final lk9 Z = new lk9();

    public static final String a(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5 = -1;
        byte[] bArr3 = PublicSuffixDatabase.e;
        int length = bArr.length;
        int i6 = 0;
        while (i6 < length) {
            int i7 = (i6 + length) / 2;
            while (i7 > i5 && bArr[i7] != ((byte) 10)) {
                i7 += i5;
            }
            int i8 = i7 + 1;
            int i9 = 1;
            while (true) {
                i2 = i8 + i9;
                if (bArr[i2] == ((byte) 10)) {
                    break;
                }
                i9++;
            }
            int i10 = i2 - i8;
            int i11 = i;
            boolean z2 = false;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte b2 = bArr2[i11][i12];
                    byte[] bArr4 = nze.a;
                    int i14 = b2 & 255;
                    z = z2;
                    i3 = i14;
                }
                byte b3 = bArr[i8 + i13];
                byte[] bArr5 = nze.a;
                i4 = i3 - (b3 & 255);
                if (i4 != 0) {
                    break;
                }
                i13++;
                i12++;
                if (i13 == i10) {
                    break;
                }
                if (bArr2[i11].length != i12) {
                    z2 = z;
                } else {
                    if (i11 == bArr2.length - 1) {
                        break;
                    }
                    i11++;
                    z2 = true;
                    i12 = -1;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i15 = i10 - i13;
                    int length2 = bArr2[i11].length - i12;
                    int length3 = bArr2.length;
                    for (int i16 = i11 + 1; i16 < length3; i16++) {
                        length2 += bArr2[i16].length;
                    }
                    if (length2 >= i15) {
                        if (length2 <= i15) {
                            return new String(bArr, i8, i10, StandardCharsets.UTF_8);
                        }
                    }
                    length = i7;
                }
                i6 = i2 + 1;
            } else {
                length = i7;
            }
            i5 = -1;
        }
        return null;
    }

    public static MediaCodec e(f28 f28Var) throws IOException {
        f28Var.a.getClass();
        String str = f28Var.a.a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return mediaCodecCreateByCodecName;
    }

    public static sz0 f(nv4 nv4Var, wi7 wi7Var) {
        int i;
        IOException iOException = wi7Var.a;
        if (!(iOException instanceof HttpDataSource$InvalidResponseCodeException) || ((i = ((HttpDataSource$InvalidResponseCodeException) iOException).c) != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503)) {
            return null;
        }
        if (nv4Var.a(1)) {
            return new sz0(1, 2, 300000L);
        }
        if (nv4Var.a(2)) {
            return new sz0(2, 2, 60000L);
        }
        return null;
    }

    public static synchronized lk9 g() {
        try {
            if (a == null) {
                a = new lk9();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static long j(wi7 wi7Var) {
        Throwable cause = wi7Var.a;
        if (!(cause instanceof ParserException) && !(cause instanceof FileNotFoundException) && !(cause instanceof HttpDataSource$CleartextNotPermittedException) && !(cause instanceof Loader$UnexpectedLoaderException)) {
            int i = DataSourceException.b;
            while (cause != null) {
                if (!(cause instanceof DataSourceException) || ((DataSourceException) cause).a != 2008) {
                    cause = cause.getCause();
                }
            }
            return Math.min((wi7Var.b - 1) * 1000, 5000);
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        f3f f3fVarA;
        hm4 hm4Var = (hm4) obj;
        zl4 zl4Var = hm4Var.a;
        yl4 yl4Var = new yl4(zl4Var.a, zl4Var.b);
        l10 l10Var = hm4Var.e;
        if (l10Var == null) {
            f3fVarA = null;
        } else {
            l10 l10Var2 = new l10(1);
            l10Var2.a = l10Var.a;
            l10Var2.c = l10Var.c;
            l10Var2.b = l10Var.b;
            l10Var2.d = l10Var.d;
            f3fVarA = l10Var2.a();
        }
        f3f f3fVar = f3fVarA;
        return new fm4(yl4Var, hm4Var.b, hm4Var.c, hm4Var.d, f3fVar);
    }

    @Override // defpackage.h28
    public j28 b(f28 f28Var) {
        MediaCodec mediaCodecE = null;
        try {
            mediaCodecE = e(f28Var);
            Trace.beginSection("configureCodec");
            mediaCodecE.configure(f28Var.b, f28Var.d, f28Var.e, 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodecE.start();
            Trace.endSection();
            return new jj7(mediaCodecE);
        } catch (IOException | RuntimeException e) {
            if (mediaCodecE != null) {
                mediaCodecE.release();
            }
            throw e;
        }
    }

    public /* bridge */ Object c(occ occVar) {
        return null;
    }

    @Override // defpackage.cy
    public void d(String str, Throwable th) {
    }

    public int h(int i) {
        return i == 7 ? 6 : 3;
    }

    public gjd i(e8c e8cVar) {
        return (gjd) e8cVar.get(0);
    }

    public List k(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (t73 t73Var : componentRegistrar.getComponents()) {
            String str = t73Var.a;
            if (str != null) {
                j9 j9Var = new j9(str, 19, t73Var);
                t73Var = new t73(str, t73Var.b, t73Var.c, t73Var.d, t73Var.e, j9Var, t73Var.g);
            }
            arrayList.add(t73Var);
        }
        return arrayList;
    }

    @Override // defpackage.i13
    public lbe q(ws8 ws8Var) {
        int iK;
        String strM;
        if (!ws8Var.m()) {
            return null;
        }
        try {
            iK = jjd.K(ws8Var);
        } catch (Throwable th) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
            Iterator it = uzc.a.iterator();
            while (it.hasNext()) {
                ((ny9) it.next()).getClass();
                ny9.a(th);
            }
            int iT = hr1.t(m4b.a);
            if (iT != 0) {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                throw th;
            }
            iK = 0;
        }
        Long lValueOf = null;
        for (int i = 0; i < iK; i++) {
            try {
                strM = jjd.M(ws8Var);
            } catch (Throwable th2) {
                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th2);
                Iterator it2 = uzc.a.iterator();
                while (it2.hasNext()) {
                    ((ny9) it2.next()).getClass();
                    ny9.a(th2);
                }
                int iT2 = hr1.t(m4b.a);
                if (iT2 != 0) {
                    if (iT2 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw th2;
                }
                strM = null;
            }
            if (strM != null) {
                if (strM.equals("timestamp")) {
                    long J = 0;
                    try {
                        J = jjd.J(ws8Var, 0L);
                    } catch (Throwable th3) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th3);
                        Iterator it3 = uzc.a.iterator();
                        while (it3.hasNext()) {
                            ((ny9) it3.next()).getClass();
                            ny9.a(th3);
                        }
                        int iT3 = hr1.t(m4b.a);
                        if (iT3 != 0) {
                            if (iT3 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th3;
                        }
                    }
                    lValueOf = Long.valueOf(J);
                } else {
                    try {
                        ws8Var.z();
                    } catch (Throwable th4) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th4);
                        Iterator it4 = uzc.a.iterator();
                        while (it4.hasNext()) {
                            ((ny9) it4.next()).getClass();
                            ny9.a(th4);
                        }
                        int iT4 = hr1.t(m4b.a);
                        if (iT4 != 0) {
                            if (iT4 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th4;
                        }
                    }
                }
            }
        }
        return new d9c(lValueOf);
    }
}
