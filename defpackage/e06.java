package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.Spatializer;
import android.net.Uri;
import android.opengl.Matrix;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.exoplayer.drm.MediaDrmCallbackException;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.ByteArrayOutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public final class e06 implements rm0 {
    public boolean a;
    public Object b;
    public Object c;
    public Object o;

    public e06(j8e j8eVar, boolean z) {
        this.b = j8eVar;
        this.a = z;
        this.c = new SparseArray();
    }

    public static void b(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        float f3 = fArr2[10] / fSqrt;
        fArr[0] = f3;
        float f4 = fArr2[8];
        fArr[2] = f4 / fSqrt;
        fArr[8] = (-f4) / fSqrt;
        fArr[10] = f3;
    }

    public static byte[] e(nz3 nz3Var, String str, byte[] bArr, Map map) throws MediaDrmCallbackException {
        Map map2;
        List list;
        fsd fsdVar = new fsd(nz3Var.a());
        Collections.emptyMap();
        Uri uri = Uri.parse(str);
        oyb.m(uri, "The uri must be set.");
        yz3 yz3Var = new yz3(uri, 0L, 2, bArr, map, 0L, -1L, null, 1, null);
        int i = 0;
        while (true) {
            try {
                tz3 tz3Var = new tz3(fsdVar, yz3Var);
                try {
                    return tu0.b(tz3Var);
                } catch (HttpDataSource$InvalidResponseCodeException e) {
                    try {
                        int i2 = e.o;
                        String str2 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.X) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 == null) {
                            throw e;
                        }
                        i++;
                        wz3 wz3VarA = yz3Var.a();
                        wz3VarA.b = Uri.parse(str2);
                        yz3Var = wz3VarA.b();
                    } finally {
                        oze.h(tz3Var);
                    }
                }
            } catch (Exception e2) {
                fsdVar.c.getClass();
                fsdVar.a.a();
                throw new MediaDrmCallbackException(e2);
            }
        }
    }

    public static byte[] f(tl6 tl6Var, String str, byte[] bArr, Map map) throws com.google.android.exoplayer2.drm.MediaDrmCallbackException {
        Map map2;
        List list;
        esd esdVar = new esd(tl6Var.a());
        Collections.emptyMap();
        Uri uri = Uri.parse(str);
        if (uri == null) {
            throw new IllegalStateException("The uri must be set.");
        }
        xz3 xz3Var = new xz3(uri, 0L, 2, bArr, map, 0L, -1L, null, 1, null);
        int i = 0;
        while (true) {
            try {
                tz3 tz3Var = new tz3(esdVar, xz3Var);
                try {
                    int i2 = mze.a;
                    byte[] bArr2 = new byte[4096];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int i3 = tz3Var.read(bArr2);
                        if (i3 == -1) {
                            return byteArrayOutputStream.toByteArray();
                        }
                        byteArrayOutputStream.write(bArr2, 0, i3);
                    }
                } catch (com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException e) {
                    try {
                        int i4 = e.c;
                        String str2 = null;
                        if ((i4 == 307 || i4 == 308) && i < 5 && (map2 = e.o) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 == null) {
                            throw e;
                        }
                        i++;
                        wz3 wz3VarA = xz3Var.a();
                        wz3VarA.b = Uri.parse(str2);
                        xz3Var = wz3VarA.a();
                    } finally {
                        mze.h(tz3Var);
                    }
                }
            } catch (Exception e2) {
                esdVar.c.getClass();
                esdVar.a.a();
                throw new com.google.android.exoplayer2.drm.MediaDrmCallbackException(e2);
            }
        }
    }

    public boolean a(k20 k20Var, xu5 xu5Var) throws IllegalArgumentException {
        boolean zEquals = "audio/eac3-joc".equals(xu5Var.n);
        int i = xu5Var.B;
        if (zEquals && i == 16) {
            i = 12;
        }
        int iT = oze.t(i);
        if (iT == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iT);
        int i2 = xu5Var.C;
        if (i2 != -1) {
            channelMask.setSampleRate(i2);
        }
        return ((Spatializer) this.b).canBeSpatialized((AudioAttributes) k20Var.b().b, channelMask.build());
    }

    public byte[] c(UUID uuid, h35 h35Var) throws com.google.android.exoplayer2.drm.MediaDrmCallbackException {
        String str = h35Var.b;
        if (this.a || TextUtils.isEmpty(str)) {
            str = (String) this.c;
        }
        if (TextUtils.isEmpty(str)) {
            Map mapEmptyMap = Collections.emptyMap();
            Uri uri = Uri.EMPTY;
            if (uri == null) {
                throw new IllegalStateException("The uri must be set.");
            }
            new xz3(uri, 0L, 1, null, mapEmptyMap, 0L, -1L, null, 0, null);
            throw new com.google.android.exoplayer2.drm.MediaDrmCallbackException(new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = vu0.e;
        map.put(HTTP.CONTENT_TYPE, uuid2.equals(uuid) ? "text/xml" : vu0.c.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.o)) {
            map.putAll((HashMap) this.o);
        }
        return f((tl6) this.b, str, h35Var.a, map);
    }

    @Override // defpackage.rm0
    public synchronized void clear() {
        try {
            e13.S((t54) this.o);
            this.o = null;
            int size = ((SparseArray) this.c).size();
            for (int i = 0; i < size; i++) {
                e13.S((e13) ((SparseArray) this.c).valueAt(i));
            }
            ((SparseArray) this.c).clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public byte[] d(UUID uuid, i35 i35Var) throws MediaDrmCallbackException {
        String str = i35Var.b;
        if (this.a || TextUtils.isEmpty(str)) {
            str = (String) this.c;
        }
        if (TextUtils.isEmpty(str)) {
            Map mapEmptyMap = Collections.emptyMap();
            Uri uri = Uri.EMPTY;
            oyb.m(uri, "The uri must be set.");
            new yz3(uri, 0L, 1, null, mapEmptyMap, 0L, -1L, null, 0, null);
            throw new MediaDrmCallbackException(new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = yu0.e;
        map.put(HTTP.CONTENT_TYPE, uuid2.equals(uuid) ? "text/xml" : yu0.c.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.o)) {
            map.putAll((HashMap) this.o);
        }
        return e((nz3) this.b, str, i35Var.a, map);
    }

    public byte[] g(j35 j35Var) {
        String strN = mze.n(j35Var.a);
        String str = j35Var.b;
        StringBuilder sb = new StringBuilder(strN.length() + me4.e(15, str));
        sb.append(str);
        sb.append("&signedRequest=");
        sb.append(strN);
        return f((tl6) this.b, sb.toString(), null, Collections.emptyMap());
    }

    public byte[] h(k35 k35Var) {
        return e((nz3) this.b, k35Var.b + "&signedRequest=" + oze.q(k35Var.a), null, Collections.emptyMap());
    }

    public int[] i() {
        synchronized (this) {
            try {
                if (!this.a) {
                    return null;
                }
                long[] jArr = (long[]) this.b;
                int length = jArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    int i4 = 1;
                    boolean z = jArr[i] > 0;
                    boolean[] zArr = (boolean[]) this.c;
                    if (z != zArr[i2]) {
                        int[] iArr = (int[]) this.o;
                        if (!z) {
                            i4 = 2;
                        }
                        iArr[i2] = i4;
                    } else {
                        ((int[]) this.o)[i2] = 0;
                    }
                    zArr[i2] = z;
                    i++;
                    i2 = i3;
                }
                this.a = false;
                return (int[]) ((int[]) this.o).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void j() {
        try {
            if (this.a) {
                return;
            }
            Boolean boolN = n();
            this.c = boolN;
            if (boolN == null) {
                ((k05) ((c1e) this.b)).a(new hs1());
            }
            this.a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean k() {
        boolean z;
        boolean zBooleanValue;
        try {
            j();
            Boolean bool = (Boolean) this.c;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                ih5 ih5Var = ((FirebaseMessaging) this.o).a;
                ih5Var.a();
                dz3 dz3Var = (dz3) ih5Var.g.get();
                synchronized (dz3Var) {
                    z = dz3Var.a;
                }
                zBooleanValue = z;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    public boolean l(ve veVar) {
        if (veVar.a == 0 && veVar.b == 0) {
            ue ueVar = (ue) this.b;
            if (veVar.c == ((Rect) ueVar.f).width()) {
                if (veVar.d == ((Rect) ueVar.f).height()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean m(int i) {
        if (i == 0) {
            return true;
        }
        ve[] veVarArr = (ve[]) ((ue) this.b).h;
        ve veVar = veVarArr[i];
        ve veVar2 = veVarArr[i - 1];
        veVar.getClass();
        return veVar2.e == 2 && l(veVar2);
    }

    public Boolean n() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        ih5 ih5Var = ((FirebaseMessaging) this.o).a;
        ih5Var.a();
        Context context = ih5Var.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public synchronized void o(int i) {
        e13 e13Var = (e13) ((SparseArray) this.c).get(i);
        if (e13Var != null) {
            ((SparseArray) this.c).delete(i);
            e13.S(e13Var);
            m75.e(e06.class, "removePreparedReference(%d) removed. Pending frames: %s", Integer.valueOf(i), (SparseArray) this.c);
        }
    }

    @Override // defpackage.rm0
    public synchronized boolean p(int i) {
        boolean zContainsKey;
        j8e j8eVar = (j8e) this.b;
        fv3 fv3Var = (fv3) j8eVar.b;
        cf cfVar = new cf((ov0) j8eVar.a, i);
        lr7 lr7Var = (lr7) fv3Var;
        synchronized (lr7Var) {
            jn jnVar = lr7Var.c;
            synchronized (jnVar) {
                zContainsKey = ((LinkedHashMap) jnVar.o).containsKey(cfVar);
            }
        }
        return zContainsKey;
    }

    @Override // defpackage.rm0
    public synchronized e13 q() {
        return qr4.l(e13.o((t54) this.o));
    }

    @Override // defpackage.rm0
    public synchronized void r(int i, e13 e13Var) {
        t54 t54VarO0;
        o(i);
        try {
            t54VarO0 = e13.o0(CloseableStaticBitmap.of(e13Var, et6.d, 0));
            if (t54VarO0 != null) {
                try {
                    e13.S((t54) this.o);
                    j8e j8eVar = (j8e) this.b;
                    this.o = ((lr7) ((fv3) j8eVar.b)).a(new cf((ov0) j8eVar.a, i), t54VarO0, (wwc) j8eVar.c);
                } catch (Throwable th) {
                    th = th;
                    e13.S(t54VarO0);
                    throw th;
                }
            }
            e13.S(t54VarO0);
        } catch (Throwable th2) {
            th = th2;
            t54VarO0 = null;
        }
    }

    @Override // defpackage.rm0
    public synchronized void s(int i, e13 e13Var) {
        t54 t54VarO0;
        try {
            t54VarO0 = e13.o0(CloseableStaticBitmap.of(e13Var, et6.d, 0));
            if (t54VarO0 == null) {
                e13.S(t54VarO0);
                return;
            }
            try {
                j8e j8eVar = (j8e) this.b;
                t54 t54VarA = ((lr7) ((fv3) j8eVar.b)).a(new cf((ov0) j8eVar.a, i), t54VarO0, (wwc) j8eVar.c);
                if (e13.n0(t54VarA)) {
                    e13.S((e13) ((SparseArray) this.c).get(i));
                    ((SparseArray) this.c).put(i, t54VarA);
                    m75.e(e06.class, "cachePreparedFrame(%d) cached. Pending frames: %s", Integer.valueOf(i), (SparseArray) this.c);
                }
                e13.S(t54VarO0);
            } catch (Throwable th) {
                th = th;
                e13.S(t54VarO0);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            t54VarO0 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x008e, code lost:
    
        r17 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t(android.graphics.Bitmap r19, int r20) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e06.t(android.graphics.Bitmap, int):void");
    }

    @Override // defpackage.rm0
    public synchronized e13 u() {
        if (!this.a) {
            return null;
        }
        return qr4.l(((j8e) this.b).n());
    }

    @Override // defpackage.rm0
    public synchronized e13 v(int i) {
        j8e j8eVar;
        j8eVar = (j8e) this.b;
        return qr4.l(((lr7) ((fv3) j8eVar.b)).get(new cf((ov0) j8eVar.a, i)));
    }

    public e06(ue ueVar, boolean z, e3 e3Var) {
        this.b = ueVar;
        this.c = e3Var;
        this.a = z;
        Paint paint = new Paint();
        this.o = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }
}
