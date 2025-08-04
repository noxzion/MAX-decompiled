package defpackage;

import android.animation.Animator;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuationKt;

/* loaded from: classes.dex */
public abstract class vx3 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final gf6 b = new gf6(12);
    public static final Object c = new Object();
    public static final Object d = new Object();
    public static boolean e;
    public static long f;

    public static final boolean A(int i, int i2, hbc hbcVar) {
        if (hbcVar == null) {
            if (((int) (i * 1.3333334f)) < 2048.0f || ((int) (i2 * 1.3333334f)) < 2048) {
                return false;
            }
        } else if (((int) (i * 1.3333334f)) < hbcVar.a || ((int) (i2 * 1.3333334f)) < hbcVar.b) {
            return false;
        }
        return true;
    }

    public static final boolean B(ax4 ax4Var, hbc hbcVar) {
        if (ax4Var == null) {
            return false;
        }
        ax4Var.n0();
        int i = ax4Var.o;
        if (i == 90 || i == 270) {
            ax4Var.n0();
            int i2 = ax4Var.Z;
            ax4Var.n0();
            return A(i2, ax4Var.Y, hbcVar);
        }
        ax4Var.n0();
        int i3 = ax4Var.Y;
        ax4Var.n0();
        return A(i3, ax4Var.Z, hbcVar);
    }

    public static int C(int i, float f2, int i2) {
        return j33.f(j33.h(i2, Math.round(Color.alpha(i2) * f2)), i);
    }

    public static String F(Object obj) {
        return "'" + String.valueOf(obj) + "'";
    }

    public static long G(int i, byte[] bArr) {
        int i2 = bArr[i];
        int i3 = bArr[i + 1];
        int i4 = bArr[i + 2];
        int i5 = bArr[i + 3];
        if ((i2 & 128) == 128) {
            i2 = (i2 & 127) + 128;
        }
        if ((i3 & 128) == 128) {
            i3 = (i3 & 127) + 128;
        }
        if ((i4 & 128) == 128) {
            i4 = (i4 & 127) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
    }

    public static final int H(InputStream inputStream, int i, boolean z) throws IOException {
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = inputStream.read();
            if (i5 == -1) {
                throw new IOException("no more bytes");
            }
            if (z) {
                i2 = (i5 & 255) << (i4 * 8);
            } else {
                i3 <<= 8;
                i2 = i5 & 255;
            }
            i3 |= i2;
        }
        return i3;
    }

    public static long I(int i, byte[] bArr) {
        long jG = G(i, bArr);
        long jG2 = G(i + 4, bArr);
        if (jG == 0 && jG2 == 0) {
            return 0L;
        }
        return ((jG2 * 1000) / 4294967296L) + ((jG - 2208988800L) * 1000);
    }

    public static void J(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    public static void K(i26 i26Var, Object obj, Continuation continuation) {
        try {
            DispatchedContinuationKt.resumeCancellableWith(urd.y(urd.p(i26Var, obj, continuation)), jue.a, null);
        } catch (Throwable th) {
            continuation.resumeWith(new kcc(th));
            throw th;
        }
    }

    public static boolean L(String str) {
        return str != null && str.trim().length() > 0;
    }

    public static final q02 M(pj5 pj5Var, long j) {
        return new q02(new sk5(j, pj5Var, null), bw4.a, -2, 1, 0);
    }

    public static String N(int i) {
        Object[] objArr = {Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Double.valueOf(Color.alpha(i) / 255.0d)};
        int i2 = mze.a;
        return String.format(Locale.US, "rgba(%d,%d,%d,%.3f)", objArr);
    }

    public static long a() throws Throwable {
        DatagramSocket datagramSocket;
        long j;
        synchronized (d) {
        }
        InetAddress byName = InetAddress.getByName("time.android.com");
        DatagramSocket datagramSocket2 = new DatagramSocket();
        try {
            datagramSocket2.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = 27;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jCurrentTimeMillis == 0) {
                Arrays.fill(bArr, 40, 48, (byte) 0);
                j = jCurrentTimeMillis;
                datagramSocket = datagramSocket2;
            } else {
                long j2 = jCurrentTimeMillis / 1000;
                long j3 = jCurrentTimeMillis - (j2 * 1000);
                long j4 = j2 + 2208988800L;
                j = jCurrentTimeMillis;
                bArr[40] = (byte) (j4 >> 24);
                bArr[41] = (byte) (j4 >> 16);
                datagramSocket = datagramSocket2;
                try {
                    bArr[42] = (byte) (j4 >> 8);
                    bArr[43] = (byte) j4;
                    long j5 = (j3 * 4294967296L) / 1000;
                    bArr[44] = (byte) (j5 >> 24);
                    bArr[45] = (byte) (j5 >> 16);
                    bArr[46] = (byte) (j5 >> 8);
                    bArr[47] = (byte) (Math.random() * 255.0d);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        datagramSocket.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j6 = (jElapsedRealtime2 - jElapsedRealtime) + j;
            byte b2 = bArr[0];
            int i = bArr[1] & 255;
            long jI = I(24, bArr);
            long jI2 = I(32, bArr);
            long jI3 = I(40, bArr);
            g((byte) ((b2 >> 6) & 3), (byte) (b2 & 7), i, jI3);
            long j7 = (j6 + (((jI3 - j6) + (jI2 - jI)) / 2)) - jElapsedRealtime2;
            datagramSocket.close();
            return j7;
        } catch (Throwable th4) {
            th = th4;
            datagramSocket = datagramSocket2;
        }
    }

    public static final int b(char c2) {
        if ('0' <= c2 && '9' >= c2) {
            return c2 - '0';
        }
        if ('a' <= c2 && 'f' >= c2) {
            return c2 - 'W';
        }
        if ('A' <= c2 && 'F' >= c2) {
            return c2 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c2);
    }

    public static final boolean c(v2b v2bVar, String str) {
        Long l = (Long) ((Map) ((AtomicReference) ((r7e) v2bVar.c).getValue()).get()).get(str);
        return l != null && System.currentTimeMillis() < l.longValue();
    }

    public static final void d(ht7 ht7Var, String str, Long l) {
        Long lValueOf;
        if (l.longValue() <= 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(l.longValue() + System.currentTimeMillis());
        }
        ht7Var.put(str, lValueOf);
    }

    public static final void f(Animator animator) {
        animator.removeAllListeners();
        animator.cancel();
    }

    public static void g(byte b2, byte b3, int i, long j) throws IOException {
        if (b2 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b3 != 4 && b3 != 5) {
            throw new IOException(wn6.h(b3, "SNTP: Untrusted mode: "));
        }
        if (i == 0 || i > 15) {
            throw new IOException(wn6.h(i, "SNTP: Untrusted stratum: "));
        }
        if (j == 0) {
            throw new IOException("SNTP: Zero transmitTime");
        }
    }

    public static final ck5 h(pj5 pj5Var, long j, i26 i26Var) {
        return new ck5(new zi1(new q02(new yj5(j, pj5Var, null), bw4.a, -2, 1, 0), 29), i26Var, 0);
    }

    public static void i(qz3 qz3Var) {
        if (qz3Var != null) {
            try {
                qz3Var.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int j(int i, int i2) {
        return j33.h(i, (Color.alpha(i) * i2) / 255);
    }

    public static Uri k(Uri uri, Context context, bf5 bf5Var) throws IOException {
        InputStream inputStreamOpenInputStream;
        FileOutputStream fileOutputStream = null;
        try {
            udd.q("vx3", "Uri is from FileProvider, need copy: " + uri);
            String type = context.getContentResolver().getType(uri);
            if (type == null) {
                type = "application/octet-stream";
            }
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type);
            StringBuilder sb = new StringBuilder();
            if (uri.getLastPathSegment() != null) {
                sb.append(uri.getLastPathSegment());
            }
            if (extensionFromMimeType != null && !sb.toString().endsWith(extensionFromMimeType)) {
                sb.append(".");
                sb.append(extensionFromMimeType);
            }
            File fileQ = ((mg5) bf5Var).q(sb.toString());
            FileOutputStream fileOutputStream2 = new FileOutputStream(fileQ);
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                try {
                    ete.s(inputStreamOpenInputStream, fileOutputStream2);
                    fileOutputStream2.close();
                    inputStreamOpenInputStream.close();
                    Uri uriFromFile = Uri.fromFile(fileQ);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mime_type", type);
                    try {
                        try {
                            context.getContentResolver().update(uriFromFile, contentValues, null, null);
                        } catch (IllegalArgumentException unused) {
                            context.getContentResolver().insert(uriFromFile, contentValues);
                        }
                    } catch (IllegalArgumentException e2) {
                        udd.S("vx3", "copyContentOfUri failed to copy mimetype", e2);
                    }
                    try {
                        fileOutputStream2.close();
                        inputStreamOpenInputStream.close();
                    } catch (Exception unused2) {
                    }
                    return uriFromFile;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        udd.s("vx3", "handleSingleMediaIntent failed to copy FileProvider uri: ", th);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused3) {
                                return uri;
                            }
                        }
                        return uri;
                    } finally {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused4) {
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamOpenInputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenInputStream = null;
        }
    }

    public static String l(String str) {
        StringBuilder sb = new StringBuilder(me4.e(me4.e(5, str), str));
        sb.append(".");
        sb.append(str);
        sb.append(",.");
        sb.append(str);
        sb.append(" *");
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List m(defpackage.n1c r3, int r4) throws java.lang.Throwable {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            int r1 = r0.size()
            if (r1 != r4) goto Lc
            goto L1a
        Lc:
            java.lang.Object r1 = r3.f()
            boolean r2 = r1 instanceof defpackage.l12
            if (r2 == 0) goto L1c
            java.lang.Throwable r3 = defpackage.m12.a(r1)
            if (r3 != 0) goto L1b
        L1a:
            return r0
        L1b:
            throw r3
        L1c:
            r0.add(r1)
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vx3.m(n1c, int):java.util.List");
    }

    public static final bc n(pj5 pj5Var, long j, i26 i26Var) {
        int i = 3;
        int i2 = 0;
        nl5 nl5VarE0 = ez3.e0(new ck5(pj5Var, i26Var, 1), 1);
        int i3 = zp4.o;
        return new bc(new ik5(new tj5(i2, new dl5(mt0.Q(j, eq4.MILLISECONDS), nl5VarE0, null)), i2), 17, new ox2(i, (Continuation) null, i));
    }

    public static final btf o(ztf ztfVar) {
        return new btf(ztfVar.a, ztfVar.t);
    }

    public static int p(int i, int i2, Context context) {
        Integer numValueOf;
        TypedValue typedValueD = bm3.D(context, i);
        if (typedValueD != null) {
            int i3 = typedValueD.resourceId;
            numValueOf = Integer.valueOf(i3 != 0 ? hq3.a(context, i3) : typedValueD.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i2;
    }

    public static int q(int i, Context context, String str) {
        TypedValue typedValueF = bm3.F(i, context, str);
        int i2 = typedValueF.resourceId;
        return i2 != 0 ? hq3.a(context, i2) : typedValueF.data;
    }

    public static int r(View view, int i) {
        Context context = view.getContext();
        TypedValue typedValueF = bm3.F(i, view.getContext(), view.getClass().getCanonicalName());
        int i2 = typedValueF.resourceId;
        return i2 != 0 ? hq3.a(context, i2) : typedValueF.data;
    }

    public static int s(Intent intent) {
        String type = intent.getType();
        boolean z = false;
        if ((type != null ? p0e.Q(type, us8.f(10), true) : false) && intent.getParcelableExtra("android.intent.extra.STREAM") == null && intent.getParcelableArrayListExtra("android.intent.extra.STREAM") == null) {
            return 0;
        }
        if (type != null ? p0e.Q(type, us8.f(11), true) : false) {
            return 5;
        }
        if ((type == null || type.length() == 0 || !p0e.Q(type, "image/", true) || h0e.R(type, "djvu", true)) ? false : true) {
            return 1;
        }
        if (type != null && type.length() != 0 && p0e.Q(type, "video/", true)) {
            z = true;
        }
        return z ? 2 : 4;
    }

    public static String t(String str, fj0 fj0Var, ej0 ej0Var) {
        int iOrdinal = fj0Var.ordinal();
        ej0 ej0Var2 = ej0.a;
        String str2 = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? null : ej0Var == ej0Var2 ? "sqr_720" : "w_1440" : ej0Var == ej0Var2 ? "sqr_480" : "w_1080" : ej0Var == ej0Var2 ? "sqr_192" : "w_480" : ej0Var == ej0Var2 ? "sqr_96" : "w_240" : ej0Var == ej0Var2 ? "sqr_64" : "w_180";
        if (r1g.p(str)) {
            return null;
        }
        return me4.i(str, "&fn=", str2);
    }

    public static ArrayList u(Intent intent, Context context, g15 g15Var, bf5 bf5Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
        if (parcelableArrayListExtra != null) {
            Iterator it = parcelableArrayListExtra.iterator();
            while (it.hasNext()) {
                Parcelable parcelable = (Parcelable) it.next();
                Uri uriK = parcelable == null ? null : parcelable instanceof Uri ? (Uri) parcelable : Uri.parse(parcelable.toString());
                if (uriK != null && !js.y(uriK, context, g15Var)) {
                    if (bf5Var != null) {
                        uriK = k(uriK, context, bf5Var);
                    }
                    arrayList.add(uriK);
                }
            }
        }
        return arrayList;
    }

    public static ArrayList v(Intent intent, Context context, g15 g15Var, bf5 bf5Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        Parcelable parcelableExtra = intent.getParcelableExtra("android.intent.extra.STREAM");
        if (parcelableExtra == null) {
            return arrayList;
        }
        Uri uriK = parcelableExtra instanceof Uri ? (Uri) parcelableExtra : Uri.parse(parcelableExtra.toString());
        if (uriK == null) {
            return arrayList;
        }
        if (uriK.toString().startsWith("content://ru.oneme.app")) {
            arrayList.add(uriK);
        } else if (!js.y(uriK, context, g15Var)) {
            if (bf5Var != null) {
                uriK = k(uriK, context, bf5Var);
            }
            arrayList.add(uriK);
        }
        return arrayList;
    }

    public static String w(Intent intent) {
        CharSequence charSequenceExtra;
        String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
        return (stringExtra != null || (charSequenceExtra = intent.getCharSequenceExtra("android.intent.extra.TEXT")) == null) ? stringExtra : charSequenceExtra.toString();
    }

    public static final int x(syc sycVar, syc[] sycVarArr) {
        int iHashCode = (sycVar.a().hashCode() * 31) + Arrays.hashCode(sycVarArr);
        vyc vycVar = new vyc(sycVar, 0);
        int iHashCode2 = 1;
        int i = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!vycVar.hasNext()) {
                break;
            }
            int i2 = i * 31;
            String strA = ((syc) vycVar.next()).a();
            if (strA != null) {
                iHashCode3 = strA.hashCode();
            }
            i = i2 + iHashCode3;
        }
        vyc vycVar2 = new vyc(sycVar, 0);
        while (vycVar2.hasNext()) {
            int i3 = iHashCode2 * 31;
            d8 d8VarE = ((syc) vycVar2.next()).e();
            iHashCode2 = i3 + (d8VarE != null ? d8VarE.hashCode() : 0);
        }
        return (((iHashCode * 31) + i) * 31) + iHashCode2;
    }

    public static final void y(Activity activity) {
        View currentFocus;
        if (activity == null || (currentFocus = activity.getWindow().getCurrentFocus()) == null) {
            return;
        }
        currentFocus.clearFocus();
        try {
            ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        } catch (Throwable unused) {
        }
    }

    public static boolean z(int i) {
        return i != 0 && j33.d(i) > 0.5d;
    }

    public abstract void D(int i);

    public abstract void E(Typeface typeface);

    public void e(int i) {
        new Handler(Looper.getMainLooper()).post(new n30(i, 14, this));
    }
}
