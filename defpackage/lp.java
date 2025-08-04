package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.security.keystore.KeyGenParameterSpec;
import android.view.View;
import androidx.media3.common.ParserException;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ProtocolException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import kotlin.coroutines.Continuation;
import org.apache.http.util.LangUtils;

/* loaded from: classes.dex */
public abstract class lp implements bh9 {
    public static final int[] a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    public static final t13 c = new t13(20);
    public static final vg0 d = new vg0(14);
    public static final int[] e = {R.attr.state_pressed};
    public static final int[] f = {R.attr.state_focused};
    public static final int[] g = {R.attr.state_selected, R.attr.state_pressed};
    public static final int[] h = {R.attr.state_selected};
    public static final /* synthetic */ int i = 0;

    public static final int A(int i2, int i3) {
        if (i3 == 255) {
            return i2;
        }
        if (i3 == 0) {
            return i2 & 16777215;
        }
        return (i2 & 16777215) | ((((i2 >>> 24) * (i3 + (i3 >> 7))) >> 8) << 24);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0297 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v38, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v60, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v68 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.nzc B(defpackage.ws8 r26) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp.B(ws8):nzc");
    }

    public static jn C(String str) throws ProtocolException, NumberFormatException {
        int i2;
        String strSubstring;
        boolean zQ = p0e.Q(str, "HTTP/1.", false);
        vhb vhbVar = vhb.HTTP_1_0;
        if (zQ) {
            i2 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                vhbVar = vhb.HTTP_1_1;
            }
        } else {
            if (!p0e.Q(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i2 = 4;
        }
        int i3 = i2 + 3;
        if (str.length() < i3) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i4 = Integer.parseInt(str.substring(i2, i3));
            if (str.length() <= i3) {
                strSubstring = "";
            } else {
                if (str.charAt(i3) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i2 + 4);
            }
            return new jn(i4, 21, vhbVar, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static e D(wx1 wx1Var, boolean z) throws ParserException {
        int i2 = wx1Var.i(5);
        if (i2 == 31) {
            i2 = wx1Var.i(6) + 32;
        }
        int iS = s(wx1Var);
        int i3 = wx1Var.i(4);
        String strH = wn6.h(i2, "mp4a.40.");
        if (i2 == 5 || i2 == 29) {
            iS = s(wx1Var);
            int i4 = wx1Var.i(5);
            if (i4 == 31) {
                i4 = wx1Var.i(6) + 32;
            }
            i2 = i4;
            if (i2 == 22) {
                i3 = wx1Var.i(4);
            }
        }
        if (z) {
            if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 6 && i2 != 7 && i2 != 17) {
                switch (i2) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.c("Unsupported audio object type: " + i2);
                }
            }
            if (wx1Var.h()) {
                ez3.j0("Unexpected frameLengthFlag = 1");
            }
            if (wx1Var.h()) {
                wx1Var.t(14);
            }
            boolean zH = wx1Var.h();
            if (i3 == 0) {
                throw new UnsupportedOperationException();
            }
            if (i2 == 6 || i2 == 20) {
                wx1Var.t(3);
            }
            if (zH) {
                if (i2 == 22) {
                    wx1Var.t(16);
                }
                if (i2 == 17 || i2 == 19 || i2 == 20 || i2 == 23) {
                    wx1Var.t(3);
                }
                wx1Var.t(1);
            }
            switch (i2) {
                case LangUtils.HASH_SEED /* 17 */:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int i5 = wx1Var.i(2);
                    if (i5 == 2 || i5 == 3) {
                        throw ParserException.c("Unsupported epConfig: " + i5);
                    }
            }
        }
        int i6 = b[i3];
        if (i6 != -1) {
            return new e(iS, i6, strH);
        }
        throw ParserException.a(null, null);
    }

    public static y33 E(int i2, ija ijaVar) {
        int iG = ijaVar.g();
        if (ijaVar.g() == 1684108385) {
            ijaVar.H(8);
            String strQ = ijaVar.q(iG - 16);
            return new y33("und", strQ, strQ);
        }
        ez3.j0("Failed to parse comment attribute: " + rx.e(i2));
        return null;
    }

    public static ul F(ija ijaVar) {
        int iG = ijaVar.g();
        if (ijaVar.g() != 1684108385) {
            ez3.j0("Failed to parse cover art attribute");
            return null;
        }
        int iG2 = ijaVar.g() & 16777215;
        String str = iG2 == 13 ? "image/jpeg" : iG2 == 14 ? "image/png" : null;
        if (str == null) {
            us8.l(iG2, "Unrecognized cover art flags: ");
            return null;
        }
        ijaVar.H(4);
        int i2 = iG - 16;
        byte[] bArr = new byte[i2];
        ijaVar.e(0, bArr, i2);
        return new ul(str, null, 3, bArr);
    }

    public static ofe G(int i2, ija ijaVar, String str) {
        int iG = ijaVar.g();
        if (ijaVar.g() == 1684108385 && iG >= 22) {
            ijaVar.H(10);
            int iA = ijaVar.A();
            if (iA > 0) {
                String strH = wn6.h(iA, "");
                int iA2 = ijaVar.A();
                if (iA2 > 0) {
                    strH = strH + "/" + iA2;
                }
                return new ofe(str, null, ws6.n(strH));
            }
        }
        ez3.j0("Failed to parse index/count attribute: " + rx.e(i2));
        return null;
    }

    public static int H(ija ijaVar) {
        int iG = ijaVar.g();
        if (ijaVar.g() == 1684108385) {
            ijaVar.H(8);
            int i2 = iG - 16;
            if (i2 == 1) {
                return ijaVar.u();
            }
            if (i2 == 2) {
                return ijaVar.A();
            }
            if (i2 == 3) {
                return ijaVar.x();
            }
            if (i2 == 4 && (ijaVar.a[ijaVar.b] & 128) == 0) {
                return ijaVar.y();
            }
        }
        ez3.j0("Failed to parse data atom to int");
        return -1;
    }

    public static yo6 I(int i2, String str, ija ijaVar, boolean z, boolean z2) {
        int iH = H(ijaVar);
        if (z2) {
            iH = Math.min(1, iH);
        }
        if (iH >= 0) {
            return z ? new ofe(str, null, ws6.n(Integer.toString(iH))) : new y33("und", str, Integer.toString(iH));
        }
        ez3.j0("Failed to parse uint8 attribute: " + rx.e(i2));
        return null;
    }

    public static ofe J(int i2, ija ijaVar, String str) {
        int iG = ijaVar.g();
        if (ijaVar.g() == 1684108385) {
            ijaVar.H(8);
            return new ofe(str, null, ws6.n(ijaVar.q(iG - 16)));
        }
        ez3.j0("Failed to parse text attribute: " + rx.e(i2));
        return null;
    }

    public static final boolean K(View view, ke6 ke6Var) {
        Object kccVar;
        try {
            kccVar = Boolean.valueOf(view.performHapticFeedback(ke6Var.a()));
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Object obj = Boolean.FALSE;
        if (kccVar instanceof kcc) {
            kccVar = obj;
        }
        return ((Boolean) kccVar).booleanValue();
    }

    public static r2c L(Integer num) {
        int iIntValue = num.intValue();
        for (r2c r2cVar : r2c.values()) {
            if (r2cVar.a == iIntValue) {
                return r2cVar;
            }
        }
        return r2c.UNKNOWN;
    }

    public static int M(Object obj, Object obj2, int i2, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i3;
        int i4;
        int iF = gp0.F(obj);
        int i5 = iF & i2;
        int iR = R(i5, obj3);
        if (iR == 0) {
            return -1;
        }
        int i6 = ~i2;
        int i7 = iF & i6;
        int i8 = -1;
        while (true) {
            i3 = iR - 1;
            i4 = iArr[i3];
            if ((i4 & i6) == i7 && am7.j(obj, objArr[i3]) && (objArr2 == null || am7.j(obj2, objArr2[i3]))) {
                break;
            }
            int i9 = i4 & i2;
            if (i9 == 0) {
                return -1;
            }
            i8 = i3;
            iR = i9;
        }
        int i10 = i4 & i2;
        if (i8 == -1) {
            S(i5, i10, obj3);
        } else {
            iArr[i8] = z(iArr[i8], i10, i2);
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void N(Drawable drawable, Drawable.Callback callback, eqe eqeVar) {
        if (drawable == 0) {
            return;
        }
        drawable.setCallback(callback);
        dqe dqeVar = drawable instanceof dqe ? (dqe) drawable : null;
        if (dqeVar != null) {
            dqeVar.l(eqeVar);
        }
    }

    public static boolean O(int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i2 : iArr) {
            if (i2 == 16842910) {
                z = true;
            } else if (i2 == 16842908 || i2 == 16842919 || i2 == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }

    public static sz0 P(int i2, r74 r74Var, ija ijaVar) throws ParserException {
        sz0 sz0VarC = sz0.c(r74Var, ijaVar);
        while (true) {
            int i3 = sz0VarC.b;
            if (i3 == i2) {
                return sz0VarC;
            }
            us8.l(i3, "Ignoring unknown WAV chunk: ");
            long j = sz0VarC.c;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw ParserException.c("Chunk is too large (~2GB+) to skip; id: " + i3);
            }
            r74Var.z((int) j2);
            sz0VarC = sz0.c(r74Var, ijaVar);
        }
    }

    public static boolean Q(File file, Object obj) throws Throwable {
        ObjectOutputStream objectOutputStream;
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                objectOutputStream = new ObjectOutputStream(fileOutputStream2);
                try {
                    objectOutputStream.writeObject(obj);
                    g(fileOutputStream2, objectOutputStream);
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        udd.s("lp", "Failed to store object to file", e);
                        g(fileOutputStream, objectOutputStream);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        g(fileOutputStream, objectOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    g(fileOutputStream, objectOutputStream);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                objectOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                objectOutputStream = null;
            }
        } catch (Exception e4) {
            e = e4;
            objectOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            objectOutputStream = null;
        }
    }

    public static int R(int i2, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i2] & 255 : obj instanceof short[] ? ((short[]) obj)[i2] & 65535 : ((int[]) obj)[i2];
    }

    public static void S(int i2, int i3, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i2] = (byte) i3;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i2] = (short) i3;
        } else {
            ((int[]) obj)[i2] = i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044 A[PHI: r5
  0x0044: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:6:0x001e, B:13:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long[] T(defpackage.zb9 r15) {
        /*
            int r0 = r15.d
            long[] r0 = new long[r0]
            long[] r1 = r15.b
            long[] r15 = r15.a
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L49
            r3 = 0
            r4 = r3
            r5 = r4
        L10:
            r6 = r15[r4]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L44
            int r8 = r4 - r2
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r3
        L2a:
            if (r10 >= r8) goto L42
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L3e
            int r11 = r4 << 3
            int r11 = r11 + r10
            r11 = r1[r11]
            r0[r5] = r11
            int r5 = r5 + 1
        L3e:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L2a
        L42:
            if (r8 != r9) goto L49
        L44:
            if (r4 == r2) goto L49
            int r4 = r4 + 1
            goto L10
        L49:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp.T(zb9):long[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.ArrayList U(defpackage.zb9 r14) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r14.d
            r0.<init>(r1)
            long[] r1 = r14.b
            long[] r14 = r14.a
            int r2 = r14.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L4e
            r3 = 0
            r4 = r3
        L12:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L49
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L2c:
            if (r9 >= r7) goto L47
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L43
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            r0.add(r10)
        L43:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L2c
        L47:
            if (r7 != r8) goto L4e
        L49:
            if (r4 == r2) goto L4e
            int r4 = r4 + 1
            goto L12
        L4e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp.U(zb9):java.util.ArrayList");
    }

    public static final zb9 V(Collection collection) {
        zb9 zb9Var = new zb9(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zb9Var.a(((Number) it.next()).longValue());
        }
        return zb9Var;
    }

    public static BiometricPrompt.CryptoObject W(stf stfVar) {
        IdentityCredential identityCredential;
        if (stfVar == null) {
            return null;
        }
        Cipher cipher = (Cipher) stfVar.b;
        if (cipher != null) {
            return pw3.b(cipher);
        }
        Signature signature = (Signature) stfVar.a;
        if (signature != null) {
            return pw3.a(signature);
        }
        Mac mac = (Mac) stfVar.c;
        if (mac != null) {
            return pw3.c(mac);
        }
        if (Build.VERSION.SDK_INT < 30 || (identityCredential = (IdentityCredential) stfVar.o) == null) {
            return null;
        }
        return qw3.a(identityCredential);
    }

    public static h37 a() {
        return new h37(null);
    }

    public static final e00 b(int i2) {
        switch (fxe.$EnumSwitchMapping$0[hr1.t(i2)]) {
        }
        return e00.UNKNOWN;
    }

    public static final Object c(Collection collection, Continuation continuation) {
        return collection.isEmpty() ? hw4.a : new dd0((yc4[]) collection.toArray(new yc4[0])).a(continuation);
    }

    public static void d(hu3 hu3Var) {
        g37 g37Var = (g37) hu3Var.get(xhd.c);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
    }

    public static final void e(hu3 hu3Var, CancellationException cancellationException) {
        dyc children;
        g37 g37Var = (g37) hu3Var.get(xhd.c);
        if (g37Var == null || (children = g37Var.getChildren()) == null) {
            return;
        }
        Iterator it = children.iterator();
        while (it.hasNext()) {
            ((g37) it.next()).cancel(cancellationException);
        }
    }

    public static boolean f(r74 r74Var) {
        ija ijaVar = new ija(8);
        int i2 = sz0.c(r74Var, ijaVar).b;
        if (i2 != 1380533830 && i2 != 1380333108) {
            return false;
        }
        r74Var.r(ijaVar.a, 0, 4, false);
        ijaVar.G(0);
        int iG = ijaVar.g();
        if (iG == 1463899717) {
            return true;
        }
        ez3.A("Unsupported form type: " + iG);
        return false;
    }

    public static void g(Closeable... closeableArr) throws IOException {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e2) {
                    udd.q("lp", "Failed to close output stream: " + e2.getMessage());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.zb9 h(defpackage.zb9 r14) {
        /*
            zb9 r0 = new zb9
            int r1 = r14.d
            r0.<init>(r1)
            long[] r1 = r14.b
            long[] r14 = r14.a
            int r2 = r14.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L4a
            r3 = 0
            r4 = r3
        L12:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L45
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L2c:
            if (r9 >= r7) goto L43
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L3f
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            r0.a(r10)
        L3f:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L2c
        L43:
            if (r7 != r8) goto L4a
        L45:
            if (r4 == r2) goto L4a
            int r4 = r4 + 1
            goto L12
        L4a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp.h(zb9):zb9");
    }

    public static final void i(Drawable drawable, Drawable drawable2) {
        if (drawable2 == null || drawable == null || drawable == drawable2) {
            return;
        }
        drawable.setBounds(drawable2.getBounds());
        drawable.setChangingConfigurations(drawable2.getChangingConfigurations());
        drawable.setLevel(drawable2.getLevel());
        drawable.setVisible(drawable2.isVisible(), false);
        drawable.setState(drawable2.getState());
    }

    public static CameraDevice.StateCallback j(ArrayList arrayList) {
        return arrayList.isEmpty() ? new vt1() : arrayList.size() == 1 ? (CameraDevice.StateCallback) arrayList.get(0) : new ut1(arrayList);
    }

    public static stf k() throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyGenParameterSpec.Builder builderB = ow3.b("androidxBiometric", 3);
            ow3.d(builderB);
            ow3.e(builderB);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            ow3.c(keyGenerator, ow3.a(builderB));
            keyGenerator.generateKey();
            SecretKey secretKey = (SecretKey) keyStore.getKey("androidxBiometric", null);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, secretKey);
            return new stf(cipher);
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableKeyException | CertificateException | NoSuchPaddingException unused) {
            return null;
        }
    }

    public static Object l(int i2) {
        if (i2 < 2 || i2 > 1073741824 || Integer.highestOneBit(i2) != i2) {
            throw new IllegalArgumentException(wn6.h(i2, "must be power of 2 between 2^1 and 2^30: "));
        }
        return i2 <= 256 ? new byte[i2] : i2 <= 65536 ? new short[i2] : new int[i2];
    }

    public static final void m(hu3 hu3Var) {
        g37 g37Var = (g37) hu3Var.get(xhd.c);
        if (g37Var != null && !g37Var.isActive()) {
            throw g37Var.getCancellationException();
        }
    }

    public static boolean n(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.exists()) {
                return file.canRead();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean o(String str) {
        return !r1g.p(str) && n(new File(str));
    }

    public static int p(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return j33.h(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
    }

    public static final g37 q(hu3 hu3Var) {
        g37 g37Var = (g37) hu3Var.get(xhd.c);
        if (g37Var != null) {
            return g37Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + hu3Var).toString());
    }

    public static File r(File file, String str) {
        String string;
        File file2 = new File(file, str);
        if (!file2.exists()) {
            return file2;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        int i2 = 0;
        while (i2 < 100) {
            if (iLastIndexOf != -1) {
                string = str.substring(0, iLastIndexOf) + "(" + (i2 + 1) + ")" + str.substring(iLastIndexOf);
            } else {
                StringBuilder sbN = me4.n(str, "(");
                sbN.append(i2 + 1);
                sbN.append(")");
                string = sbN.toString();
            }
            File file3 = new File(file, string);
            if (!file3.exists()) {
                return file3;
            }
            i2++;
            file2 = file3;
        }
        return file2;
    }

    public static int s(wx1 wx1Var) throws ParserException {
        int i2 = wx1Var.i(4);
        if (i2 == 15) {
            if (wx1Var.b() >= 24) {
                return wx1Var.i(24);
            }
            throw ParserException.a(null, "AAC header insufficient data");
        }
        if (i2 < 13) {
            return a[i2];
        }
        throw ParserException.a(null, "AAC header wrong Sampling Frequency Index");
    }

    public static final aj4 t(g37 g37Var, boolean z, t37 t37Var) {
        if (g37Var instanceof i47) {
            return ((i47) g37Var).invokeOnCompletionInternal$kotlinx_coroutines_core(z, t37Var);
        }
        return g37Var.invokeOnCompletion(t37Var.c(), z, new f(1, t37Var, t37.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 28));
    }

    public static final boolean u(hu3 hu3Var) {
        g37 g37Var = (g37) hu3Var.get(xhd.c);
        if (g37Var != null) {
            return g37Var.isActive();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object v(java.util.ArrayList r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof defpackage.fd0
            if (r0 == 0) goto L13
            r0 = r5
            fd0 r0 = (defpackage.fd0) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            fd0 r0 = new fd0
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.util.Iterator r4 = r0.o
            defpackage.wx3.H(r5)
            goto L38
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.wx3.H(r5)
            java.util.Iterator r4 = r4.iterator()
        L38:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L4f
            java.lang.Object r5 = r4.next()
            g37 r5 = (defpackage.g37) r5
            r0.o = r4
            r0.Y = r3
            java.lang.Object r5 = r5.join(r0)
            if (r5 != r1) goto L38
            return r1
        L4f:
            jue r4 = defpackage.jue.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp.v(java.util.ArrayList, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0050 -> B:19:0x0053). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object w(defpackage.g37[] r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof defpackage.ed0
            if (r0 == 0) goto L13
            r0 = r7
            ed0 r0 = (defpackage.ed0) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            ed0 r0 = new ed0
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r6 = r0.Y
            int r2 = r0.X
            java.lang.Object[] r4 = r0.o
            g37[] r4 = (defpackage.g37[]) r4
            defpackage.wx3.H(r7)
            r7 = r4
            goto L53
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            defpackage.wx3.H(r7)
            int r7 = r6.length
            r2 = 0
            r5 = r7
            r7 = r6
            r6 = r5
        L40:
            if (r2 >= r6) goto L55
            r4 = r7[r2]
            r0.o = r7
            r0.X = r2
            r0.Y = r6
            r0.w0 = r3
            java.lang.Object r4 = r4.join(r0)
            if (r4 != r1) goto L53
            return r1
        L53:
            int r2 = r2 + r3
            goto L40
        L55:
            jue r6 = defpackage.jue.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp.w(g37[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static long x(String str) {
        if (r1g.p(str)) {
            return 0L;
        }
        try {
            return new File(str).lastModified();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static Object y(File file) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        ObjectInputStream objectInputStream;
        if (!n(file)) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                objectInputStream = new ObjectInputStream(fileInputStream);
            } catch (Throwable th2) {
                th = th2;
                objectInputStream = null;
            }
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
            objectInputStream = null;
        }
        try {
            Object object = objectInputStream.readObject();
            g(fileInputStream, objectInputStream);
            return object;
        } catch (Throwable th4) {
            th = th4;
            g(fileInputStream, objectInputStream);
            throw th;
        }
    }

    public static int z(int i2, int i3, int i4) {
        return (i2 & (~i4)) | (i3 & i4);
    }
}
