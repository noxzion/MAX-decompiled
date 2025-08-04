package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.facebook.common.file.FileUtils$CreateDirectoryException;
import com.facebook.common.file.FileUtils$FileDeleteException;
import com.facebook.common.file.FileUtils$ParentDirNotFoundException;
import com.facebook.common.file.FileUtils$RenameException;
import com.google.android.exoplayer2.ParserException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.apache.http.HttpStatus;
import org.apache.http.util.LangUtils;

/* loaded from: classes.dex */
public abstract class d8 {
    public static final Object b = null;
    public static final int[] c = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] d = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    public static final x3a e = new x3a(28, "SYSTRACE");
    public final /* synthetic */ int a;

    public /* synthetic */ d8(int i) {
        this.a = i;
    }

    public static void A(File file, File file2) throws FileUtils$RenameException {
        file.getClass();
        file2.delete();
        if (file.renameTo(file2)) {
            return;
        }
        Throwable fileNotFoundException = !file2.exists() ? file.getParentFile().exists() ? !file.exists() ? new FileNotFoundException(file.getAbsolutePath()) : null : new FileUtils$ParentDirNotFoundException(file.getAbsolutePath()) : new FileUtils$FileDeleteException(file2.getAbsolutePath());
        FileUtils$RenameException fileUtils$RenameException = new FileUtils$RenameException("Unknown error renaming " + file.getAbsolutePath() + " to " + file2.getAbsolutePath());
        fileUtils$RenameException.initCause(fileNotFoundException);
        throw fileUtils$RenameException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void B(Activity activity, String[] strArr, int i) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (TextUtils.isEmpty(strArr[i2])) {
                throw new IllegalArgumentException(wn6.l(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i2], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i2));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < strArr.length; i4++) {
                if (!hashSet.contains(Integer.valueOf(i4))) {
                    strArr2[i3] = strArr[i4];
                    i3++;
                }
            }
        }
        if (activity instanceof c8) {
            ((c8) activity).getClass();
        }
        z7.b(activity, strArr, i);
    }

    public static long C(long j, long j2) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros > 65) {
            return j * j2;
        }
        long j3 = ((j ^ j2) >>> 63) + Long.MAX_VALUE;
        if ((iNumberOfLeadingZeros < 64) || ((j2 == Long.MIN_VALUE) & (j < 0))) {
            return j3;
        }
        long j4 = j * j2;
        return (j == 0 || j4 / j == j2) ? j4 : j3;
    }

    public static sz0 D(int i, q74 q74Var, yze yzeVar) throws ParserException {
        sz0 sz0VarB = sz0.b(q74Var, yzeVar);
        while (true) {
            int i2 = sz0VarB.b;
            if (i2 == i) {
                return sz0VarB;
            }
            long j = sz0VarB.c + 8;
            if (j > 2147483647L) {
                StringBuilder sb = new StringBuilder(51);
                sb.append("Chunk is too large (~2GB+) to skip; id: ");
                sb.append(i2);
                throw ParserException.c(sb.toString());
            }
            q74Var.z((int) j);
            sz0VarB = sz0.b(q74Var, yzeVar);
        }
    }

    public static Bitmap E(Drawable drawable, int i, int i2) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return (i == bitmapDrawable.getBitmap().getWidth() && i2 == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), i, i2, true);
            }
            throw new IllegalArgumentException("bitmap is null");
        }
        Rect bounds = drawable.getBounds();
        int i3 = bounds.left;
        int i4 = bounds.top;
        int i5 = bounds.right;
        int i6 = bounds.bottom;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, i, i2);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i3, i4, i5, i6);
        return bitmapCreateBitmap;
    }

    public static final String F(int i, long j) {
        if (j >= 0) {
            iu7.f(i);
            return Long.toString(j, i);
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        iu7.f(i);
        String string = Long.toString(j3, i);
        iu7.f(i);
        return string.concat(Long.toString(j4, i));
    }

    public static void G(RippleDrawable rippleDrawable, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = rippleDrawable.getBounds().left;
        }
        if ((i4 & 2) != 0) {
            i2 = rippleDrawable.getBounds().top;
        }
        int i5 = rippleDrawable.getBounds().right;
        if ((i4 & 8) != 0) {
            i3 = rippleDrawable.getBounds().bottom;
        }
        rippleDrawable.setBounds(i, i2, i5, i3);
    }

    public static final void H(bve bveVar) {
        bveVar.e(xg9.class, new xpc(24));
        bveVar.e(hsd.class, new xpc(25));
        bveVar.e(ye1.class, new xpc(26));
        bveVar.e(xr7.class, new xpc(27));
        bveVar.e(uma.class, new xpc(28));
        bveVar.e(mna.class, new xpc(29));
        bveVar.e(gg0.class, new vrd(0));
        bveVar.e(iq1.class, new vrd(1));
        bveVar.e(iff.class, new vrd(2));
        bveVar.e(tif.class, new xpc(22));
        bveVar.e(bo8.class, new xpc(23));
    }

    public static int I(Intent intent, int i) {
        boolean z = (33554432 & i) != 0;
        if (Build.VERSION.SDK_INT < 34) {
            return i;
        }
        String str = intent.getPackage();
        return ((str == null || str.length() == 0 || intent.getComponent() == null) && z) ? i | 16777216 : i;
    }

    public static final String a(long j) {
        long hours = TimeUnit.MILLISECONDS.toHours(j);
        long j2 = j - (3600000 * hours);
        long j3 = j2 / 60000;
        long j4 = (j2 - (60000 * j3)) / 1000;
        if (hours > 0) {
            return String.format(hours + ":%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j4)}, 2));
        }
        return String.format(j3 + ":%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4)}, 1));
    }

    public static final String b(long j) {
        long hours = TimeUnit.MILLISECONDS.toHours(j);
        long j2 = j - (3600000 * hours);
        long j3 = j2 / 60000;
        long j4 = 1000;
        long j5 = (j2 - (60000 * j3)) / j4;
        long j6 = (j % j4) / 10;
        if (hours <= 0) {
            return String.format("%02d:%02d,%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j5), Long.valueOf(j6)}, 3));
        }
        return String.format(hours + ":%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j5), Long.valueOf(j6)}, 3));
    }

    public static boolean c(q74 q74Var) {
        yze yzeVar = new yze(8);
        int i = sz0.b(q74Var, yzeVar).b;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        q74Var.r(yzeVar.a, 0, 4, false);
        yzeVar.H(0);
        return yzeVar.h() == 1463899717;
    }

    public static int d(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : cp9.a(new ip9(context).b) ? 0 : -1;
        }
        throw new NullPointerException("permission must be non-null");
    }

    public static long e(long j, long j2) {
        long j3 = j + j2;
        if (((j ^ j2) < 0) || ((j ^ j3) >= 0)) {
            return j3;
        }
        throw new ArithmeticException(wn6.k(hr1.k(j, "overflow: checkedAdd(", ", "), j2, ")"));
    }

    public static final void f(AutoCloseable autoCloseable, Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                jjd.d(th, th2);
            }
        }
    }

    public static final Object g(rj5 rj5Var, s16 s16Var, k26 k26Var, Continuation continuation, pj5[] pj5VarArr) {
        o33 o33Var = new o33(rj5Var, s16Var, k26Var, null, pj5VarArr);
        sj5 sj5Var = new sj5(continuation.getContext(), continuation);
        Object objD = h2g.D(sj5Var, sj5Var, o33Var);
        return objD == pu3.a ? objD : jue.a;
    }

    public static long j(long j, long j2, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j3 = j / j2;
        long j4 = j - (j2 * j3);
        if (j4 == 0) {
            return j3;
        }
        int i = ((int) ((j ^ j2) >> 63)) | 1;
        switch (nq7.a[roundingMode.ordinal()]) {
            case 1:
                if (j4 == 0) {
                    return j3;
                }
                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
            case 2:
                return j3;
            case 3:
                if (i >= 0) {
                    return j3;
                }
                break;
            case 4:
                break;
            case 5:
                if (i <= 0) {
                    return j3;
                }
                break;
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j4);
                long jAbs2 = jAbs - (Math.abs(j2) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j3) == 0)) {
                        return j3;
                    }
                } else if (jAbs2 <= 0) {
                    return j3;
                }
                break;
            default:
                throw new AssertionError();
        }
        return j3 + i;
    }

    public static p7 k(i39 i39Var) throws IOException {
        long jS;
        i39Var.m(4);
        int unsignedShort = i39Var.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        i39Var.m(6);
        int i = 0;
        while (true) {
            if (i >= unsignedShort) {
                jS = -1;
                break;
            }
            int iK = i39Var.k();
            i39Var.m(4);
            jS = i39Var.s();
            i39Var.m(4);
            if (1835365473 == iK) {
                break;
            }
            i++;
        }
        if (jS != -1) {
            i39Var.m((int) (jS - i39Var.g()));
            i39Var.m(12);
            long jS2 = i39Var.s();
            for (int i2 = 0; i2 < jS2; i2++) {
                int iK2 = i39Var.k();
                long jS3 = i39Var.s();
                long jS4 = i39Var.s();
                if (1164798569 == iK2 || 1701669481 == iK2) {
                    return new p7(jS3 + jS, jS4, 7);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static final int l(int i) {
        return (Build.VERSION.SDK_INT < 31 || (67108864 & i) != 0) ? i : i | 33554432;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public static final int m(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        ?? r0 = z;
        if (z2) {
            r0 = (z ? 1 : 0) | 2;
        }
        if (z3) {
            r0 = (r0 == true ? 1 : 0) | 4;
        }
        if (z4) {
            r0 = (r0 == true ? 1 : 0) | '\b';
        }
        if (z5) {
            r0 = (r0 == true ? 1 : 0) | 16;
        }
        int i = r0 | 32;
        if (z6) {
            i = r0 | 96;
        }
        if (z7) {
            i |= 128;
        }
        if (z8) {
            i |= 256;
        }
        if (z9) {
            i |= 512;
        }
        if (z10) {
            i |= LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY;
        }
        if (i == 0) {
            return -1;
        }
        return i;
    }

    public static long n(long j, long j2) {
        a06.l(j, "a");
        a06.l(j2, "b");
        if (j == 0) {
            return j2;
        }
        if (j2 == 0) {
            return j;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long jNumberOfTrailingZeros = j >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j2);
        long j3 = j2 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j3) {
            long j4 = jNumberOfTrailingZeros - j3;
            long j5 = (j4 >> 63) & j4;
            long j6 = (j4 - j5) - j5;
            j3 += j5;
            jNumberOfTrailingZeros = j6 >> Long.numberOfTrailingZeros(j6);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static be6 o(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        List listK = hw4.a;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null".toString());
        }
        int iHashCode = cipherSuite.hashCode();
        if (iHashCode == 1019404634 ? cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") : iHashCode == 1208658923 && cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        ky2 ky2VarF = ky2.t.f(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null".toString());
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        jle jleVarA = a24.A(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
        }
        List listK2 = peerCertificates != null ? nze.k((Certificate[]) Arrays.copyOf(peerCertificates, peerCertificates.length)) : listK;
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listK = nze.k((Certificate[]) Arrays.copyOf(localCertificates, localCertificates.length));
        }
        return new be6(jleVarA, ky2VarF, listK, new ke(3, listK2));
    }

    public static final PendingIntent p(Context context, int i, Intent intent) {
        return PendingIntent.getActivity(context, i, intent, I(intent, l(134217728)));
    }

    public static final int q(int i) {
        if (i == 0 || i == 1) {
            return 0;
        }
        if (i == 3) {
            return 180;
        }
        if (i != 6) {
            return i != 8 ? 0 : 270;
        }
        return 90;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (r5.c == r8.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.content.res.ColorStateList r(android.content.Context r8, int r9) throws android.content.res.Resources.NotFoundException {
        /*
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.Resources$Theme r8 = r8.getTheme()
            rbc r1 = new rbc
            r1.<init>(r0, r8)
            java.lang.Object r2 = defpackage.ubc.c
            monitor-enter(r2)
            java.util.WeakHashMap r3 = defpackage.ubc.b     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L3c
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L3c
            r4 = 0
            if (r3 == 0) goto L50
            int r5 = r3.size()     // Catch: java.lang.Throwable -> L3c
            if (r5 <= 0) goto L50
            java.lang.Object r5 = r3.get(r9)     // Catch: java.lang.Throwable -> L3c
            qbc r5 = (defpackage.qbc) r5     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L50
            android.content.res.Configuration r6 = r5.b     // Catch: java.lang.Throwable -> L3c
            android.content.res.Configuration r7 = r0.getConfiguration()     // Catch: java.lang.Throwable -> L3c
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L4d
            if (r8 != 0) goto L3f
            int r6 = r5.c     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L49
            goto L3f
        L3c:
            r8 = move-exception
            goto Lb0
        L3f:
            if (r8 == 0) goto L4d
            int r6 = r5.c     // Catch: java.lang.Throwable -> L3c
            int r7 = r8.hashCode()     // Catch: java.lang.Throwable -> L3c
            if (r6 != r7) goto L4d
        L49:
            android.content.res.ColorStateList r3 = r5.a     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            goto L52
        L4d:
            r3.remove(r9)     // Catch: java.lang.Throwable -> L3c
        L50:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            r3 = r4
        L52:
            if (r3 == 0) goto L55
            goto Laf
        L55:
            java.lang.ThreadLocal r2 = defpackage.ubc.a
            java.lang.Object r3 = r2.get()
            android.util.TypedValue r3 = (android.util.TypedValue) r3
            if (r3 != 0) goto L67
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r2.set(r3)
        L67:
            r2 = 1
            r0.getValue(r9, r3, r2)
            int r2 = r3.type
            r3 = 28
            if (r2 < r3) goto L76
            r3 = 31
            if (r2 > r3) goto L76
            goto L7e
        L76:
            android.content.res.XmlResourceParser r2 = r0.getXml(r9)
            android.content.res.ColorStateList r4 = defpackage.i33.a(r0, r2, r8)     // Catch: java.lang.Exception -> L7e
        L7e:
            if (r4 == 0) goto Lab
            java.lang.Object r2 = defpackage.ubc.c
            monitor-enter(r2)
            java.util.WeakHashMap r0 = defpackage.ubc.b     // Catch: java.lang.Throwable -> L96
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L96
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L96
            if (r3 != 0) goto L98
            android.util.SparseArray r3 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L96
            r3.<init>()     // Catch: java.lang.Throwable -> L96
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> L96
            goto L98
        L96:
            r8 = move-exception
            goto La9
        L98:
            qbc r0 = new qbc     // Catch: java.lang.Throwable -> L96
            android.content.res.Resources r1 = r1.a     // Catch: java.lang.Throwable -> L96
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.Throwable -> L96
            r0.<init>(r4, r1, r8)     // Catch: java.lang.Throwable -> L96
            r3.append(r9, r0)     // Catch: java.lang.Throwable -> L96
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L96
            r3 = r4
            goto Laf
        La9:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L96
            throw r8
        Lab:
            android.content.res.ColorStateList r3 = defpackage.pbc.b(r0, r9, r8)
        Laf:
            return r3
        Lb0:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d8.r(android.content.Context, int):android.content.res.ColorStateList");
    }

    public static HashMap s() {
        HashMap map = new HashMap(286);
        ArrayList arrayList = new ArrayList(25);
        arrayList.add("US");
        arrayList.add("AG");
        arrayList.add("AI");
        arrayList.add("AS");
        arrayList.add("BB");
        arrayList.add("BM");
        arrayList.add("BS");
        arrayList.add("CA");
        arrayList.add("DM");
        arrayList.add("DO");
        arrayList.add("GD");
        arrayList.add("GU");
        arrayList.add("JM");
        arrayList.add("KN");
        arrayList.add("KY");
        arrayList.add("LC");
        arrayList.add("MP");
        arrayList.add("MS");
        arrayList.add("PR");
        arrayList.add("SX");
        arrayList.add("TC");
        arrayList.add("TT");
        arrayList.add("VC");
        arrayList.add("VG");
        arrayList.add("VI");
        map.put(1, arrayList);
        ArrayList arrayList2 = new ArrayList(2);
        arrayList2.add("RU");
        arrayList2.add("KZ");
        ArrayList arrayListH = th2.h(36, map, th2.h(34, map, th2.h(33, map, th2.h(32, map, th2.h(31, map, th2.h(30, map, th2.h(27, map, th2.h(20, map, th2.h(7, map, arrayList2, 1, "EG"), 1, "ZA"), 1, "GR"), 1, "NL"), 1, "BE"), 1, "FR"), 1, "ES"), 1, "HU"), 2, "IT");
        arrayListH.add("VA");
        map.put(39, arrayListH);
        ArrayList arrayList3 = new ArrayList(1);
        arrayList3.add("RO");
        ArrayList arrayListH2 = th2.h(43, map, th2.h(41, map, th2.h(40, map, arrayList3, 1, "CH"), 1, "AT"), 4, "GB");
        arrayListH2.add("GG");
        arrayListH2.add("IM");
        arrayListH2.add("JE");
        map.put(44, arrayListH2);
        ArrayList arrayList4 = new ArrayList(1);
        arrayList4.add("DK");
        ArrayList arrayListH3 = th2.h(46, map, th2.h(45, map, arrayList4, 1, "SE"), 2, "NO");
        arrayListH3.add("SJ");
        map.put(47, arrayListH3);
        ArrayList arrayList5 = new ArrayList(1);
        arrayList5.add("PL");
        ArrayList arrayListH4 = th2.h(60, map, th2.h(58, map, th2.h(57, map, th2.h(56, map, th2.h(55, map, th2.h(54, map, th2.h(53, map, th2.h(52, map, th2.h(51, map, th2.h(49, map, th2.h(48, map, arrayList5, 1, "DE"), 1, "PE"), 1, "MX"), 1, "CU"), 1, "AR"), 1, "BR"), 1, "CL"), 1, "CO"), 1, "VE"), 1, "MY"), 3, "AU");
        arrayListH4.add("CC");
        arrayListH4.add("CX");
        map.put(61, arrayListH4);
        ArrayList arrayList6 = new ArrayList(1);
        arrayList6.add("ID");
        ArrayList arrayListH5 = th2.h(211, map, th2.h(98, map, th2.h(95, map, th2.h(94, map, th2.h(93, map, th2.h(92, map, th2.h(91, map, th2.h(90, map, th2.h(86, map, th2.h(84, map, th2.h(82, map, th2.h(81, map, th2.h(66, map, th2.h(65, map, th2.h(64, map, th2.h(63, map, th2.h(62, map, arrayList6, 1, "PH"), 1, "NZ"), 1, "SG"), 1, "TH"), 1, "JP"), 1, "KR"), 1, "VN"), 1, "CN"), 1, "TR"), 1, "IN"), 1, "PK"), 1, "AF"), 1, "LK"), 1, "MM"), 1, "IR"), 1, "SS"), 2, "MA");
        arrayListH5.add("EH");
        map.put(212, arrayListH5);
        ArrayList arrayList7 = new ArrayList(1);
        arrayList7.add("DZ");
        ArrayList arrayListH6 = th2.h(261, map, th2.h(260, map, th2.h(258, map, th2.h(257, map, th2.h(256, map, th2.h(255, map, th2.h(254, map, th2.h(253, map, th2.h(252, map, th2.h(251, map, th2.h(250, map, th2.h(249, map, th2.h(248, map, th2.h(247, map, th2.h(246, map, th2.h(245, map, th2.h(244, map, th2.h(243, map, th2.h(242, map, th2.h(241, map, th2.h(240, map, th2.h(239, map, th2.h(238, map, th2.h(237, map, th2.h(236, map, th2.h(235, map, th2.h(234, map, th2.h(233, map, th2.h(232, map, th2.h(231, map, th2.h(230, map, th2.h(229, map, th2.h(228, map, th2.h(227, map, th2.h(226, map, th2.h(225, map, th2.h(224, map, th2.h(223, map, th2.h(222, map, th2.h(221, map, th2.h(220, map, th2.h(218, map, th2.h(216, map, th2.h(213, map, arrayList7, 1, "TN"), 1, "LY"), 1, "GM"), 1, "SN"), 1, "MR"), 1, "ML"), 1, "GN"), 1, "CI"), 1, "BF"), 1, "NE"), 1, "TG"), 1, "BJ"), 1, "MU"), 1, "LR"), 1, "SL"), 1, "GH"), 1, "NG"), 1, "TD"), 1, "CF"), 1, "CM"), 1, "CV"), 1, "ST"), 1, "GQ"), 1, "GA"), 1, "CG"), 1, "CD"), 1, "AO"), 1, "GW"), 1, "IO"), 1, "AC"), 1, "SC"), 1, "SD"), 1, "RW"), 1, "ET"), 1, "SO"), 1, "DJ"), 1, "KE"), 1, "TZ"), 1, "UG"), 1, "BI"), 1, "MZ"), 1, "ZM"), 1, "MG"), 2, "RE");
        arrayListH6.add("YT");
        map.put(262, arrayListH6);
        ArrayList arrayList8 = new ArrayList(1);
        arrayList8.add("ZW");
        ArrayList arrayListH7 = th2.h(269, map, th2.h(268, map, th2.h(267, map, th2.h(266, map, th2.h(265, map, th2.h(264, map, th2.h(263, map, arrayList8, 1, "NA"), 1, "MW"), 1, "LS"), 1, "BW"), 1, "SZ"), 1, "KM"), 2, "SH");
        arrayListH7.add("TA");
        map.put(290, arrayListH7);
        ArrayList arrayList9 = new ArrayList(1);
        arrayList9.add("ER");
        ArrayList arrayListH8 = th2.h(357, map, th2.h(356, map, th2.h(355, map, th2.h(354, map, th2.h(353, map, th2.h(352, map, th2.h(351, map, th2.h(350, map, th2.h(299, map, th2.h(298, map, th2.h(297, map, th2.h(291, map, arrayList9, 1, "AW"), 1, "FO"), 1, "GL"), 1, "GI"), 1, "PT"), 1, "LU"), 1, "IE"), 1, "IS"), 1, "AL"), 1, "MT"), 1, "CY"), 2, "FI");
        arrayListH8.add("AX");
        map.put(358, arrayListH8);
        ArrayList arrayList10 = new ArrayList(1);
        arrayList10.add("BG");
        ArrayList arrayListH9 = th2.h(509, map, th2.h(508, map, th2.h(HttpStatus.SC_INSUFFICIENT_STORAGE, map, th2.h(506, map, th2.h(HttpStatus.SC_HTTP_VERSION_NOT_SUPPORTED, map, th2.h(HttpStatus.SC_GATEWAY_TIMEOUT, map, th2.h(HttpStatus.SC_SERVICE_UNAVAILABLE, map, th2.h(HttpStatus.SC_BAD_GATEWAY, map, th2.h(HttpStatus.SC_NOT_IMPLEMENTED, map, th2.h(500, map, th2.h(HttpStatus.SC_LOCKED, map, th2.h(421, map, th2.h(HttpStatus.SC_METHOD_FAILURE, map, th2.h(389, map, th2.h(387, map, th2.h(386, map, th2.h(385, map, th2.h(383, map, th2.h(382, map, th2.h(381, map, th2.h(380, map, th2.h(378, map, th2.h(377, map, th2.h(376, map, th2.h(375, map, th2.h(374, map, th2.h(373, map, th2.h(372, map, th2.h(371, map, th2.h(370, map, th2.h(359, map, arrayList10, 1, "LT"), 1, "LV"), 1, "EE"), 1, "MD"), 1, "AM"), 1, "BY"), 1, "AD"), 1, "MC"), 1, "SM"), 1, "UA"), 1, "RS"), 1, "ME"), 1, "XK"), 1, "HR"), 1, "SI"), 1, "BA"), 1, "MK"), 1, "CZ"), 1, "SK"), 1, "LI"), 1, "FK"), 1, "BZ"), 1, "GT"), 1, "SV"), 1, "HN"), 1, "NI"), 1, "CR"), 1, "PA"), 1, "PM"), 1, "HT"), 3, "GP");
        arrayListH9.add("BL");
        arrayListH9.add("MF");
        map.put(590, arrayListH9);
        ArrayList arrayList11 = new ArrayList(1);
        arrayList11.add("BO");
        ArrayList arrayListH10 = th2.h(598, map, th2.h(597, map, th2.h(596, map, th2.h(595, map, th2.h(594, map, th2.h(593, map, th2.h(592, map, th2.h(591, map, arrayList11, 1, "GY"), 1, "EC"), 1, "GF"), 1, "PY"), 1, "MQ"), 1, "SR"), 1, "UY"), 2, "CW");
        arrayListH10.add("BQ");
        map.put(599, arrayListH10);
        ArrayList arrayList12 = new ArrayList(1);
        arrayList12.add("TL");
        map.put(998, th2.h(996, map, th2.h(995, map, th2.h(994, map, th2.h(993, map, th2.h(992, map, th2.h(979, map, th2.h(977, map, th2.h(976, map, th2.h(975, map, th2.h(974, map, th2.h(973, map, th2.h(972, map, th2.h(971, map, th2.h(970, map, th2.h(968, map, th2.h(967, map, th2.h(966, map, th2.h(965, map, th2.h(964, map, th2.h(963, map, th2.h(962, map, th2.h(961, map, th2.h(960, map, th2.h(888, map, th2.h(886, map, th2.h(883, map, th2.h(882, map, th2.h(881, map, th2.h(880, map, th2.h(878, map, th2.h(870, map, th2.h(856, map, th2.h(855, map, th2.h(853, map, th2.h(852, map, th2.h(850, map, th2.h(808, map, th2.h(800, map, th2.h(692, map, th2.h(691, map, th2.h(690, map, th2.h(689, map, th2.h(688, map, th2.h(687, map, th2.h(686, map, th2.h(685, map, th2.h(683, map, th2.h(682, map, th2.h(681, map, th2.h(680, map, th2.h(679, map, th2.h(678, map, th2.h(677, map, th2.h(676, map, th2.h(675, map, th2.h(674, map, th2.h(673, map, th2.h(672, map, th2.h(670, map, arrayList12, 1, "NF"), 1, "BN"), 1, "NR"), 1, "PG"), 1, "TO"), 1, "SB"), 1, "VU"), 1, "FJ"), 1, "PW"), 1, "WF"), 1, "CK"), 1, "NU"), 1, "WS"), 1, "KI"), 1, "NC"), 1, "TV"), 1, "PF"), 1, "TK"), 1, "FM"), 1, "MH"), 1, "001"), 1, "001"), 1, "KP"), 1, "HK"), 1, "MO"), 1, "KH"), 1, "LA"), 1, "001"), 1, "001"), 1, "BD"), 1, "001"), 1, "001"), 1, "001"), 1, "TW"), 1, "001"), 1, "MV"), 1, "LB"), 1, "JO"), 1, "SY"), 1, "IQ"), 1, "KW"), 1, "SA"), 1, "YE"), 1, "OM"), 1, "PS"), 1, "AE"), 1, "IL"), 1, "BH"), 1, "QA"), 1, "BT"), 1, "MN"), 1, "NP"), 1, "001"), 1, "TJ"), 1, "TM"), 1, "AZ"), 1, "GE"), 1, "KG"), 1, "UZ"));
        return map;
    }

    public static int t(wx1 wx1Var) throws ParserException {
        int i = wx1Var.i(4);
        if (i == 15) {
            return wx1Var.i(24);
        }
        if (i < 13) {
            return c[i];
        }
        throw ParserException.a(null, null);
    }

    public static String u(Context context, int i) {
        xl7 xl7VarA;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            Object systemService = context.getSystemService("locale");
            xl7VarA = systemService != null ? new xl7(new yl7(zl7.a(systemService))) : xl7.b;
        } else {
            xl7VarA = xl7.a(pa2.G(context));
        }
        if (i2 <= 32 && !xl7VarA.a.a.isEmpty()) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            va3.b(configuration, xl7VarA);
            context = context.createConfigurationContext(configuration);
        }
        return context.getString(i);
    }

    public static final boolean v(int i, int i2) {
        return (i & i2) == i2;
    }

    public static void w(File file) throws FileUtils$CreateDirectoryException {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!file.delete()) {
                String absolutePath = file.getAbsolutePath();
                FileUtils$FileDeleteException fileUtils$FileDeleteException = new FileUtils$FileDeleteException(file.getAbsolutePath());
                FileUtils$CreateDirectoryException fileUtils$CreateDirectoryException = new FileUtils$CreateDirectoryException(absolutePath);
                fileUtils$CreateDirectoryException.initCause(fileUtils$FileDeleteException);
                throw fileUtils$CreateDirectoryException;
            }
        }
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new FileUtils$CreateDirectoryException(file.getAbsolutePath());
        }
    }

    public static e x(wx1 wx1Var, boolean z) throws ParserException {
        int i = wx1Var.i(5);
        if (i == 31) {
            i = wx1Var.i(6) + 32;
        }
        int iT = t(wx1Var);
        int i2 = wx1Var.i(4);
        String strH = m4b.h(19, i, "mp4a.40.");
        if (i == 5 || i == 29) {
            iT = t(wx1Var);
            int i3 = wx1Var.i(5);
            if (i3 == 31) {
                i3 = wx1Var.i(6) + 32;
            }
            i = i3;
            if (i == 22) {
                i2 = wx1Var.i(4);
            }
        }
        if (z) {
            if (i != 1 && i != 2 && i != 3 && i != 4 && i != 6 && i != 7 && i != 17) {
                switch (i) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb = new StringBuilder(42);
                        sb.append("Unsupported audio object type: ");
                        sb.append(i);
                        throw ParserException.c(sb.toString());
                }
            }
            wx1Var.h();
            if (wx1Var.h()) {
                wx1Var.t(14);
            }
            boolean zH = wx1Var.h();
            if (i2 == 0) {
                throw new UnsupportedOperationException();
            }
            if (i == 6 || i == 20) {
                wx1Var.t(3);
            }
            if (zH) {
                if (i == 22) {
                    wx1Var.t(16);
                }
                if (i == 17 || i == 19 || i == 20 || i == 23) {
                    wx1Var.t(3);
                }
                wx1Var.t(1);
            }
            switch (i) {
                case LangUtils.HASH_SEED /* 17 */:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int i4 = wx1Var.i(2);
                    if (i4 == 2 || i4 == 3) {
                        StringBuilder sb2 = new StringBuilder(33);
                        sb2.append("Unsupported epConfig: ");
                        sb2.append(i4);
                        throw ParserException.c(sb2.toString());
                    }
            }
        }
        int i5 = d[i2];
        if (i5 != -1) {
            return new e(iT, i5, strH);
        }
        throw ParserException.a(null, null);
    }

    public static h39 y(FileInputStream fileInputStream) throws IOException {
        ws4 ws4Var = new ws4(fileInputStream);
        p7 p7VarK = k(ws4Var);
        ws4Var.m((int) (p7VarK.b - ws4Var.a));
        long j = p7VarK.c;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) j);
        int i = fileInputStream.read(byteBufferAllocate.array());
        if (i != j) {
            throw new IOException("Needed " + j + " bytes, got " + i);
        }
        h39 h39Var = new h39();
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        int iPosition = byteBufferAllocate.position() + byteBufferAllocate.getInt(byteBufferAllocate.position());
        h39Var.o = byteBufferAllocate;
        h39Var.a = iPosition;
        int i2 = iPosition - byteBufferAllocate.getInt(iPosition);
        h39Var.b = i2;
        h39Var.c = ((ByteBuffer) h39Var.o).getShort(i2);
        return h39Var;
    }

    public static Intent z(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, int i) {
        int i2 = i & 2;
        if (i2 == 0 && (i & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i2 == 0 || (i & 4) == 0) {
            return Build.VERSION.SDK_INT >= 33 ? lq3.a(context, broadcastReceiver, intentFilter, str, null, i) : jq3.a(context, broadcastReceiver, intentFilter, str, null, i);
        }
        throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
    }

    public abstract void J(zs0 zs0Var);

    public abstract long h();

    public int hashCode() {
        switch (this.a) {
            case LangUtils.HASH_SEED /* 17 */:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public abstract lg8 i();

    public String toString() {
        switch (this.a) {
            case LangUtils.HASH_SEED /* 17 */:
                return m7c.a(getClass()).b();
            default:
                return super.toString();
        }
    }
}
