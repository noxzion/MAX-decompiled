package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import android.util.Rational;
import android.util.SparseBooleanArray;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.internal.utils.ImageUtil$CodecFailedException;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes.dex */
public abstract class am7 {
    public static String a;
    public static final String[] b = {"com.sec.android.app.sbrowser"};
    public static final nu7 c = new nu7((Bundle) null);
    public static final jk9 d = new jk9();
    public static final /* synthetic */ int e = 0;
    public static Boolean f;
    public static String g;
    public static final /* synthetic */ int h = 0;

    public static long A(InputStream inputStream, int i) throws IOException {
        byte[] bArrY = y(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += (bArrY[i2] & 255) << (i2 * 8);
        }
        return j;
    }

    public static void B(kya kyaVar, jc8 jc8Var) {
        int i = jc8Var.b;
        ws6 ws6Var = jc8Var.a;
        if (i == -1) {
            if (kyaVar.t1(20)) {
                kyaVar.O0(ws6Var);
                return;
            } else {
                if (ws6Var.isEmpty()) {
                    return;
                }
                kyaVar.C0((l68) ws6Var.get(0));
                return;
            }
        }
        boolean zT1 = kyaVar.t1(20);
        long j = jc8Var.c;
        if (zT1) {
            kyaVar.H0(jc8Var.b, j, ws6Var);
        } else {
            if (ws6Var.isEmpty()) {
                return;
            }
            kyaVar.t((l68) ws6Var.get(0), j);
        }
    }

    public static String C(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List D(java.util.List r18, defpackage.zx1 r19, defpackage.zx1 r20, defpackage.mi3 r21, long r22, long r24) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am7.D(java.util.List, zx1, zx1, mi3, long, long):java.util.List");
    }

    public static final Object E(hu3 hu3Var, Object obj, Object obj2, i26 i26Var, Continuation continuation) {
        Object objInvoke;
        Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(hu3Var, obj2);
        try {
            hod hodVar = new hod(hu3Var, continuation);
            if (i26Var instanceof bh0) {
                ete.g(2, i26Var);
                objInvoke = i26Var.invoke(obj, hodVar);
            } else {
                objInvoke = urd.T(i26Var, obj, hodVar);
            }
            ThreadContextKt.restoreThreadContext(hu3Var, objUpdateThreadContext);
            return objInvoke;
        } catch (Throwable th) {
            ThreadContextKt.restoreThreadContext(hu3Var, objUpdateThreadContext);
            throw th;
        }
    }

    public static final mc7 F(em emVar, fm fmVar, nc7 nc7Var) {
        return new mc7(fmVar, nc7Var.R(), emVar);
    }

    public static void G(ByteArrayOutputStream byteArrayOutputStream, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void H(int i, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        G(byteArrayOutputStream, i, 2);
    }

    public static byte[] I(lr6 lr6Var, Rect rect, int i, int i2) throws ImageUtil$CodecFailedException {
        if (lr6Var.k0() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + lr6Var.k0());
        }
        mv4 mv4Var = lr6Var.v()[0];
        mv4 mv4Var2 = lr6Var.v()[1];
        mv4 mv4Var3 = lr6Var.v()[2];
        ByteBuffer byteBufferE = mv4Var.E();
        ByteBuffer byteBufferE2 = mv4Var2.E();
        ByteBuffer byteBufferE3 = mv4Var3.E();
        byteBufferE.rewind();
        byteBufferE2.rewind();
        byteBufferE3.rewind();
        int iRemaining = byteBufferE.remaining();
        byte[] bArr = new byte[((lr6Var.getHeight() * lr6Var.getWidth()) / 2) + iRemaining];
        int width = 0;
        for (int i3 = 0; i3 < lr6Var.getHeight(); i3++) {
            byteBufferE.get(bArr, width, lr6Var.getWidth());
            width += lr6Var.getWidth();
            byteBufferE.position(Math.min(iRemaining, mv4Var.H() + (byteBufferE.position() - lr6Var.getWidth())));
        }
        int height = lr6Var.getHeight() / 2;
        int width2 = lr6Var.getWidth() / 2;
        int iH = mv4Var3.H();
        int iH2 = mv4Var2.H();
        int iF = mv4Var3.F();
        int iF2 = mv4Var2.F();
        byte[] bArr2 = new byte[iH];
        byte[] bArr3 = new byte[iH2];
        for (int i4 = 0; i4 < height; i4++) {
            byteBufferE3.get(bArr2, 0, Math.min(iH, byteBufferE3.remaining()));
            byteBufferE2.get(bArr3, 0, Math.min(iH2, byteBufferE2.remaining()));
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < width2; i7++) {
                int i8 = width + 1;
                bArr[width] = bArr2[i5];
                width += 2;
                bArr[i8] = bArr3[i6];
                i5 += iF;
                i6 += iF2;
            }
        }
        YuvImage yuvImage = new YuvImage(bArr, 17, lr6Var.getWidth(), lr6Var.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        z25[] z25VarArr = n25.c;
        m25 m25Var = new m25(ByteOrder.BIG_ENDIAN);
        String strValueOf = String.valueOf(1);
        ArrayList arrayList = m25Var.a;
        m25Var.c("Orientation", strValueOf, arrayList);
        m25Var.c("XResolution", "72/1", arrayList);
        m25Var.c("YResolution", "72/1", arrayList);
        m25Var.c("ResolutionUnit", String.valueOf(2), arrayList);
        m25Var.c("YCbCrPositioning", String.valueOf(1), arrayList);
        m25Var.c("Make", Build.MANUFACTURER, arrayList);
        m25Var.c("Model", Build.MODEL, arrayList);
        if (lr6Var.getImageInfo() != null) {
            lr6Var.getImageInfo().c(m25Var);
        }
        m25Var.d(i2);
        m25Var.c("ImageWidth", String.valueOf(lr6Var.getWidth()), arrayList);
        m25Var.c("ImageLength", String.valueOf(lr6Var.getHeight()), arrayList);
        ArrayList list = Collections.list(new l25(m25Var));
        if (!((Map) list.get(1)).isEmpty()) {
            m25Var.b("ExposureProgram", String.valueOf(0), list);
            m25Var.b("ExifVersion", "0230", list);
            m25Var.b("ComponentsConfiguration", "1,2,3,0", list);
            m25Var.b("MeteringMode", String.valueOf(0), list);
            m25Var.b("LightSource", String.valueOf(0), list);
            m25Var.b("FlashpixVersion", "0100", list);
            m25Var.b("FocalPlaneResolutionUnit", String.valueOf(2), list);
            m25Var.b("FileSource", String.valueOf(3), list);
            m25Var.b("SceneType", String.valueOf(1), list);
            m25Var.b("CustomRendered", String.valueOf(0), list);
            m25Var.b("SceneCaptureType", String.valueOf(0), list);
            m25Var.b("Contrast", String.valueOf(0), list);
            m25Var.b("Saturation", String.valueOf(0), list);
            m25Var.b("Sharpness", String.valueOf(0), list);
        }
        if (!((Map) list.get(2)).isEmpty()) {
            m25Var.b("GPSVersionID", "2300", list);
            m25Var.b("GPSSpeedRef", "K", list);
            m25Var.b("GPSTrackRef", "T", list);
            m25Var.b("GPSImgDirectionRef", "T", list);
            m25Var.b("GPSDestBearingRef", "T", list);
            m25Var.b("GPSDestDistanceRef", "K", list);
        }
        if (yuvImage.compressToJpeg(rect == null ? new Rect(0, 0, lr6Var.getWidth(), lr6Var.getHeight()) : rect, i, new y25(byteArrayOutputStream, new n25(m25Var.b, list)))) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new ImageUtil$CodecFailedException("YuvImage failed to encode jpeg.");
    }

    public static int a(int i, int i2) {
        return c3d.d(i, i2, 31);
    }

    public static boolean b(n2d n2dVar, n2d n2dVar2) {
        jya jyaVar = n2dVar.a;
        int i = jyaVar.b;
        jya jyaVar2 = n2dVar2.a;
        return i == jyaVar2.b && jyaVar.e == jyaVar2.e && jyaVar.h == jyaVar2.h && jyaVar.i == jyaVar2.i;
    }

    public static final rn1 c(nv9 nv9Var) {
        return ez3.h(new oic(nv9Var, null));
    }

    public static Uri d(String str, String str2, String str3) {
        Uri.Builder builderEncodedPath = new Uri.Builder().scheme(str2).encodedAuthority(str3).encodedPath(h0e.w0(str, "?").toLowerCase(Locale.ROOT));
        StringBuilder sb = new StringBuilder();
        int iA0 = h0e.a0(str, "?", 0, false, 6);
        String strSubstring = iA0 == -1 ? "" : str.substring(iA0 + 1, str.length());
        int length = strSubstring.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (strSubstring.charAt(i2) == '=') {
                fz6 fz6VarS = gwf.S(i, i2);
                sb.append(strSubstring.substring(fz6VarS.a, fz6VarS.b + 1).toLowerCase(Locale.ROOT));
            } else if (strSubstring.charAt(i2) == '&') {
                fz6 fz6VarS2 = gwf.S(i, i2);
                sb.append(strSubstring.substring(fz6VarS2.a, fz6VarS2.b + 1));
            } else {
                if (i2 == strSubstring.length() - 1) {
                    fz6 fz6VarS3 = gwf.S(i, i2 + 1);
                    sb.append(strSubstring.substring(fz6VarS3.a, fz6VarS3.b + 1));
                }
            }
            i = i2;
        }
        return builderEncodedPath.encodedQuery(sb.toString()).build();
    }

    public static int e(long j, long j2) {
        if (j == -9223372036854775807L || j2 == -9223372036854775807L) {
            return 0;
        }
        if (j2 == 0) {
            return 100;
        }
        return oze.j((int) ((j * 100) / j2), 0, 100);
    }

    public static void f(gi3 gi3Var, String str, String str2) {
        if (str == null) {
            gi3Var.f.remove(0);
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        hi3 hi3Var = hi3.o;
        if (gi3Var.f.isEmpty()) {
            gi3Var.f.add(0, new ii3(str, hi3Var, str2));
        } else {
            gi3Var.f.set(0, new ii3(str, ((ii3) gi3Var.f.get(0)).c, str2));
        }
    }

    public static byte[] g(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static Bitmap h(lr6 lr6Var) {
        int iK0 = lr6Var.k0();
        if (iK0 == 1) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(lr6Var.getWidth(), lr6Var.getHeight(), Bitmap.Config.ARGB_8888);
            lr6Var.v()[0].E().rewind();
            ImageProcessingUtil.e(bitmapCreateBitmap, lr6Var.v()[0].E(), lr6Var.v()[0].H());
            return bitmapCreateBitmap;
        }
        if (iK0 == 35) {
            return ImageProcessingUtil.b(lr6Var);
        }
        if (iK0 != 256 && iK0 != 4101) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + lr6Var.k0() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
        }
        if (!u(lr6Var.k0())) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + lr6Var.k0());
        }
        ByteBuffer byteBufferE = lr6Var.v()[0].E();
        int iCapacity = byteBufferE.capacity();
        byte[] bArr = new byte[iCapacity];
        byteBufferE.rewind();
        byteBufferE.get(bArr);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iCapacity, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }

    public static ni3 i(uj3 uj3Var, mi3 mi3Var, long j, long j2) {
        ArrayList arrayListJ = fu7.j(uj3Var.X);
        s77 s77Var = uj3Var.C0;
        ji3 ji3Var = s77Var == null ? null : new ji3((String) s77Var.a);
        gi3 gi3Var = new gi3();
        gi3Var.a = uj3Var.a;
        gi3Var.f = arrayListJ;
        gi3Var.o = uj3Var.z0;
        gi3Var.p = uj3Var.A0;
        gi3Var.k = mi3Var;
        gi3Var.b = null;
        gi3Var.c = null;
        gi3Var.e = uj3Var.Y;
        gi3Var.s = j;
        gi3Var.t = j2;
        gi3Var.u = ji3Var;
        gi3Var.v = uj3Var.D0;
        return gi3Var.a();
    }

    public static boolean j(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static String k(String str) {
        Uri uri = Uri.parse(str);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str2 : queryParameterNames) {
            if (str2.equals(ApiProtocol.KEY_TOKEN)) {
                builderClearQuery.appendQueryParameter(str2, "<HIDDEN>");
            } else {
                builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
        }
        return builderClearQuery.build().toString();
    }

    public static String l(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(ApiProtocol.PARAM_JOIN_LINK)) {
                jSONObject.put(ApiProtocol.PARAM_JOIN_LINK, "<HIDDEN>");
            }
            if (jSONObject.has("conversation")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("conversation");
                if (jSONObject2.has(ApiProtocol.PARAM_JOIN_LINK)) {
                    jSONObject2.put(ApiProtocol.PARAM_JOIN_LINK, "<HIDDEN>");
                }
            }
            if (jSONObject.has(ApiProtocol.KEY_ENDPOINT)) {
                jSONObject.put(ApiProtocol.KEY_ENDPOINT, k(jSONObject.getString(ApiProtocol.KEY_ENDPOINT)));
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return str;
        }
    }

    public static String m(Map map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        String str = null;
        for (Map.Entry entry : map.entrySet()) {
            int iQ = q((String) entry.getKey());
            if (iQ != 0 && (str == null || iQ > q(str))) {
                str = (String) entry.getKey();
            }
        }
        if (str != null) {
            return (String) map.get(str);
        }
        return null;
    }

    public static Drawable n(Context context, int i) {
        return mbc.c().f(context, i);
    }

    public static Rational o(int i, Rational rational) {
        return (i == 90 || i == 270) ? rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator()) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    public static long p(fza fzaVar, long j, long j2, long j3) {
        boolean zEquals = fzaVar.c.equals(n2d.l);
        n2d n2dVar = fzaVar.c;
        boolean z = zEquals || j2 < n2dVar.c;
        if (!fzaVar.v) {
            return (z || j == -9223372036854775807L) ? n2dVar.a.f : j;
        }
        if (!z && j != -9223372036854775807L) {
            return j;
        }
        if (j3 == -9223372036854775807L) {
            j3 = SystemClock.elapsedRealtime() - n2dVar.c;
        }
        long j4 = n2dVar.a.f + ((long) (j3 * fzaVar.g.a));
        long j5 = n2dVar.d;
        return j5 != -9223372036854775807L ? Math.min(j4, j5) : j4;
    }

    public static int q(String str) {
        if (r1g.p(str)) {
            return 0;
        }
        if (!str.startsWith("MP4") && !str.startsWith("mp4")) {
            return 0;
        }
        try {
            return Integer.parseInt(str.split("_")[1]);
        } catch (Exception e2) {
            udd.s("am7", "failed to parse mp4 video key: ".concat(str), e2);
            return 0;
        }
    }

    public static final a13 r(uaf uafVar) {
        a13 a13Var;
        synchronized (d) {
            a13Var = (a13) uafVar.c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (a13Var == null) {
                hu3 immediate = bw4.a;
                try {
                    ha4 ha4Var = oi4.a;
                    immediate = MainDispatcherLoader.dispatcher.getImmediate();
                } catch (el9 | IllegalStateException unused) {
                }
                a13 a13Var2 = new a13(immediate.plus(x87.c()));
                uafVar.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", a13Var2);
                a13Var = a13Var2;
            }
        }
        return a13Var;
    }

    public static eya s(eya eyaVar, eya eyaVar2) {
        if (eyaVar == null || eyaVar2 == null) {
            return eya.b;
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i = 0; i < eyaVar.e(); i++) {
            wi5 wi5Var = eyaVar.a;
            if (eyaVar2.a(wi5Var.b(i))) {
                int iB = wi5Var.b(i);
                oyb.k(!false);
                sparseBooleanArray.append(iB, true);
            }
        }
        oyb.k(!false);
        return new eya(new wi5(sparseBooleanArray));
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x0284 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.kr5 t(defpackage.ws8 r22) {
        /*
            Method dump skipped, instructions count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am7.t(ws8):kr5");
    }

    public static boolean u(int i) {
        return i == 256 || i == 4101;
    }

    public static p3e v(p3e p3eVar) {
        if ((p3eVar instanceof v3e) || (p3eVar instanceof u3e)) {
            return p3eVar;
        }
        if (p3eVar instanceof Serializable) {
            return new u3e(p3eVar);
        }
        v3e v3eVar = new v3e();
        v3eVar.a = p3eVar;
        return v3eVar;
    }

    public static Pair w(fza fzaVar, dza dzaVar, fza fzaVar2, dza dzaVar2, eya eyaVar) {
        boolean z = dzaVar2.a;
        boolean z2 = dzaVar2.b;
        if (z && eyaVar.a(17) && !dzaVar.a) {
            fzaVar2 = fzaVar2.l(fzaVar.j);
            dzaVar2 = new dza(false, z2);
        }
        if (z2 && eyaVar.a(30) && !dzaVar.b) {
            fzaVar2 = fzaVar2.b(fzaVar.D);
            dzaVar2 = new dza(dzaVar2.a, false);
        }
        return new Pair(fzaVar2, dzaVar2);
    }

    public static final boolean x(Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static byte[] y(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                throw new IllegalStateException(wn6.h(i, "Not enough bytes to read: "));
            }
            i2 += i3;
        }
        return bArr;
    }

    public static byte[] z(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i3 == i) {
                if (inflater.finished()) {
                    return bArr;
                }
                throw new IllegalStateException("Inflater did not finish");
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } finally {
            inflater.end();
        }
    }
}
