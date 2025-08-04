package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLU;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneNumberUtils;
import android.view.View;
import android.view.Window;
import androidx.media3.common.util.GlUtil$GlException;
import io.michaelrocks.libphonenumber.android.NumberParseException;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import org.apache.http.HttpStatus;
import org.json.JSONObject;
import ru.ok.android.api.json.JsonSyntaxException;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public abstract class gt0 {
    public static final int[] a = {2002, 2000, 1920, 1601, 1600, MultiFileUploader.MSG_TRY_UPLOAD_NEXT, 1000, 960, 800, 800, 480, HttpStatus.SC_BAD_REQUEST, HttpStatus.SC_BAD_REQUEST, 2048};
    public static final int[] b = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
    public static final int[] c = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};
    public static final int[] d = {12445, 13120, 12344, 12344};
    public static final int[] e = {12445, 13632, 12344, 12344};
    public static final int[] f = {12344};
    public static final Object g = new Object();

    public static final String A(loa loaVar, String str) {
        cpa cpaVarE = loaVar.e(str);
        if (!loaVar.m(cpaVarE)) {
            return null;
        }
        String strReplaceAll = Pattern.compile("^\\+\\d{1,3}\\s?|[\\(\\)]").matcher(loaVar.d(cpaVarE, 2)).replaceAll("");
        Pattern patternCompile = Pattern.compile("\\d");
        String strReplaceAll2 = patternCompile.matcher(strReplaceAll).replaceAll(String.valueOf('X'));
        StringBuilder sb = new StringBuilder();
        int length = strReplaceAll2.length();
        int i = 1;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strReplaceAll2.charAt(i2);
            if (cCharAt == 'X') {
                sb.append(i);
                i = (i + 1) % 10;
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static boolean B(String str) {
        String strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        return strEglQueryString != null && strEglQueryString.contains(str);
    }

    public static boolean C() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.x3 F(defpackage.wx1 r9) {
        /*
            r0 = 16
            int r1 = r9.i(r0)
            int r0 = r9.i(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r9.i(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r1 = 2
            int r2 = r9.i(r1)
            r4 = 3
            if (r2 != r4) goto L32
        L29:
            r9.i(r1)
            boolean r2 = r9.h()
            if (r2 != 0) goto L29
        L32:
            r2 = 10
            int r2 = r9.i(r2)
            boolean r5 = r9.h()
            if (r5 == 0) goto L47
            int r5 = r9.i(r4)
            if (r5 <= 0) goto L47
            r9.t(r1)
        L47:
            boolean r5 = r9.h()
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 48000(0xbb80, float:6.7262E-41)
            if (r5 == 0) goto L55
            r5 = r7
            goto L56
        L55:
            r5 = r6
        L56:
            int r9 = r9.i(r3)
            int[] r8 = defpackage.gt0.a
            if (r5 != r6) goto L65
            r6 = 13
            if (r9 != r6) goto L65
            r9 = r8[r9]
            goto L93
        L65:
            if (r5 != r7) goto L92
            r6 = 14
            if (r9 >= r6) goto L92
            r6 = r8[r9]
            int r2 = r2 % 5
            r7 = 1
            r8 = 8
            if (r2 == r7) goto L8b
            r7 = 11
            if (r2 == r1) goto L86
            if (r2 == r4) goto L8b
            if (r2 == r3) goto L7d
            goto L90
        L7d:
            if (r9 == r4) goto L83
            if (r9 == r8) goto L83
            if (r9 != r7) goto L90
        L83:
            int r9 = r6 + 1
            goto L93
        L86:
            if (r9 == r8) goto L83
            if (r9 != r7) goto L90
            goto L83
        L8b:
            if (r9 == r4) goto L83
            if (r9 != r8) goto L90
            goto L83
        L90:
            r9 = r6
            goto L93
        L92:
            r9 = 0
        L93:
            x3 r1 = new x3
            r1.<init>(r5, r0, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gt0.F(wx1):x3");
    }

    public static b2b G(yze yzeVar) {
        yzeVar.I(1);
        int iX = yzeVar.x();
        long j = yzeVar.b + iX;
        int i = iX / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long jP = yzeVar.p();
            if (jP == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jP;
            jArrCopyOf2[i2] = yzeVar.p();
            yzeVar.I(2);
            i2++;
        }
        yzeVar.I((int) (j - yzeVar.b));
        return new b2b(jArrCopyOf, jArrCopyOf2, false, 18);
    }

    public static final Object H(pc7 pc7Var, ob7 ob7Var, i26 i26Var, Continuation continuation) {
        Object objF;
        if (ob7Var == ob7.b) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString());
        }
        ob7 ob7Var2 = pc7Var.d;
        ob7 ob7Var3 = ob7.a;
        jue jueVar = jue.a;
        return (ob7Var2 != ob7Var3 && (objF = n1g.f(new p9c(pc7Var, ob7Var, i26Var, null), continuation)) == pu3.a) ? objF : jueVar;
    }

    public static void I(Runnable runnable) {
        if (C()) {
            runnable.run();
        } else {
            e07.p("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(runnable));
        }
    }

    public static void J(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 30) {
            qrf.a(window, z);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    public static void K(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }

    public static void L(d67 d67Var, Appendable appendable) throws JsonSyntaxException {
        int iS = d67Var.S();
        if (iS != 34 && iS != 49) {
            boolean z = true;
            if (iS == 91) {
                d67Var.a(appendable);
                while (d67Var.S() != 93) {
                    if (!z) {
                        d67Var.d(44);
                        d67Var.a(appendable);
                    }
                    L(d67Var, appendable);
                    z = false;
                }
                d67Var.a(appendable);
                return;
            }
            if (iS != 98 && iS != 110) {
                if (iS != 123) {
                    throw JsonSyntaxException.b(d67Var.o, d67Var.m(), d67Var.S());
                }
                d67Var.a(appendable);
                while (d67Var.S() != 125) {
                    if (!z) {
                        d67Var.d(44);
                        d67Var.a(appendable);
                    }
                    d67Var.d(34);
                    d67Var.a(appendable);
                    d67Var.d(58);
                    d67Var.a(appendable);
                    L(d67Var, appendable);
                    z = false;
                }
                d67Var.a(appendable);
                return;
            }
        }
        d67Var.a(appendable);
    }

    public static ArrayList M(Collection collection, e26 e26Var) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) e26Var.mo45apply(it.next()));
        }
        return arrayList;
    }

    public static final File N(Uri uri) {
        if (!hhd.f(uri.getScheme(), "file")) {
            throw new IllegalArgumentException(("Uri lacks 'file' scheme: " + uri).toString());
        }
        String path = uri.getPath();
        if (path != null) {
            return new File(path);
        }
        throw new IllegalArgumentException(("Uri path is null: " + uri).toString());
    }

    public static final void O(bve bveVar) {
        bveVar.c(z24.class, new y7b(29));
    }

    public static final void P(bve bveVar) {
        bveVar.c(z24.class, new w8d(7));
    }

    public static double a(JSONObject jSONObject, String str, double d2) {
        return jSONObject != null ? jSONObject.optDouble(str, d2) : d2;
    }

    public static boolean b(JSONObject jSONObject, String str, boolean z) {
        return jSONObject != null ? jSONObject.optBoolean(str, z) : z;
    }

    public static void d(int i, int i2) throws GlUtil$GlException {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        int i3 = iArr[0];
        oyb.j("Create a OpenGL context first or run the GL methods on an OpenGL thread.", i3 > 0);
        if (i < 0 || i2 < 0) {
            throw new GlUtil$GlException("width or height is less than 0");
        }
        if (i > i3 || i2 > i3) {
            throw new GlUtil$GlException(wn6.h(i3, "width or height is greater than GL_MAX_TEXTURE_SIZE "));
        }
    }

    public static void e(int i, int i2, int i3) throws GlUtil$GlException {
        GLES20.glBindTexture(i, i2);
        g();
        GLES20.glTexParameteri(i, 10240, i3);
        g();
        GLES20.glTexParameteri(i, 10241, i3);
        g();
        GLES20.glTexParameteri(i, 10242, 33071);
        g();
        GLES20.glTexParameteri(i, 10243, 33071);
        g();
    }

    public static void f(String str) throws GlUtil$GlException {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        StringBuilder sbN = me4.n(str, ", error code: 0x");
        sbN.append(Integer.toHexString(iEglGetError));
        throw new GlUtil$GlException(sbN.toString());
    }

    public static void g() throws GlUtil$GlException {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z) {
                sb.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb.append("glError: ");
            sb.append(strGluErrorString);
            z = true;
        }
        if (z) {
            throw new GlUtil$GlException(sb.toString());
        }
    }

    public static void h(String str, boolean z) throws GlUtil$GlException {
        if (!z) {
            throw new GlUtil$GlException(str);
        }
    }

    public static void i() {
        e07.p("Not in application's main thread", C());
    }

    public static void j() throws GlUtil$GlException {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClearDepthf(1.0f);
        GLES20.glClear(16640);
        g();
    }

    public static float[] k() {
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        return fArr;
    }

    public static EGLContext l(EGLContext eGLContext, EGLDisplay eGLDisplay, int i, int[] iArr) throws GlUtil$GlException {
        boolean z = true;
        oyb.d(Arrays.equals(iArr, b) || Arrays.equals(iArr, c));
        if (i != 2 && i != 3) {
            z = false;
        }
        oyb.d(z);
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, y(eGLDisplay, iArr), eGLContext, new int[]{12440, i, 12344}, 0);
        if (eGLContextEglCreateContext != null) {
            g();
            return eGLContextEglCreateContext;
        }
        EGL14.eglTerminate(eGLDisplay);
        throw new GlUtil$GlException(wn6.h(i, "eglCreateContext() failed to create a valid context. The device may not support EGL version "));
    }

    public static EGLSurface m(EGLContext eGLContext, EGLDisplay eGLDisplay) throws GlUtil$GlException {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        int[] iArr = b;
        if (B("EGL_KHR_surfaceless_context")) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, y(eGLDisplay, iArr), new int[]{12375, 1, 12374, 1, 12344}, 0);
            f("Error creating a new EGL Pbuffer surface");
        }
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext);
        f("Error making context current");
        t(0, 1, 1);
        return eGLSurfaceEglCreatePbufferSurface;
    }

    public static long n() throws GlUtil$GlException {
        EGL14.eglQueryContext(EGL14.eglGetDisplay(0), EGL14.eglGetCurrentContext(), 12440, new int[1], 0);
        g();
        if (r0[0] < 3) {
            return 0L;
        }
        long jGlFenceSync = GLES30.glFenceSync(37143, 0);
        g();
        GLES20.glFlush();
        g();
        return jGlFenceSync;
    }

    public static float[] o(List list) {
        float[] fArr = new float[list.size() * 4];
        for (int i = 0; i < list.size(); i++) {
            System.arraycopy(list.get(i), 0, fArr, i * 4, 4);
        }
        return fArr;
    }

    public static final nj4 p(s16 s16Var) {
        lhd lhdVar = new lhd(24, new wwc(10, s16Var));
        nj4 nj4Var = new nj4();
        nj4Var.b = nj4.c;
        nj4Var.a = lhdVar;
        return nj4Var;
    }

    public static String q(ku1 ku1Var, Integer num, List list) {
        if (num == null || !list.contains("0") || !list.contains("1")) {
            return null;
        }
        if (num.intValue() == 1) {
            if (((Integer) ku1Var.a("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                return "1";
            }
            return null;
        }
        if (num.intValue() == 0 && ((Integer) ku1Var.a("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return "0";
        }
        return null;
    }

    public static void r(EGLContext eGLContext, EGLDisplay eGLDisplay) throws GlUtil$GlException {
        if (eGLDisplay == null) {
            return;
        }
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        f("Error releasing context");
        if (eGLContext != null) {
            EGL14.eglDestroyContext(eGLDisplay, eGLContext);
            f("Error destroying context");
        }
        EGL14.eglReleaseThread();
        f("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        f("Error terminating display");
    }

    public static final boolean s(og6 og6Var, og6 og6Var2) {
        if (og6Var.g() != og6Var2.g() || og6Var.h() != og6Var2.h() || og6Var.i().size() != og6Var2.i().size()) {
            return false;
        }
        int size = og6Var.i().size();
        for (int i = 0; i < size; i++) {
            yx2 yx2Var = (yx2) og6Var.i().get(i);
            yx2 yx2Var2 = (yx2) og6Var2.i().get(i);
            if (yx2Var.a() != yx2Var2.a() || yx2Var.b() != yx2Var2.b()) {
                return false;
            }
        }
        return true;
    }

    public static void t(int i, int i2, int i3) throws GlUtil$GlException {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        if (iArr[0] != i) {
            GLES20.glBindFramebuffer(36160, i);
        }
        g();
        GLES20.glViewport(0, 0, i2, i3);
        g();
    }

    public static final String u(loa loaVar, String str, String str2, String str3, int i) {
        try {
            cpa cpaVarT = loaVar.t(str3, str2);
            if (loaVar.m(cpaVarT)) {
                str2 = loaVar.d(cpaVarT, 2);
            }
        } catch (NumberParseException unused) {
        }
        if (h0e.y0(str.length(), str2).equals(str)) {
            str2 = str2.substring(str.length(), str2.length());
        }
        StringBuilder sb = new StringBuilder();
        int length = str2.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str2.charAt(i3);
            if (i2 == i) {
                break;
            }
            sb.append(cCharAt);
            if (PhoneNumberUtils.isNonSeparator(cCharAt)) {
                i2++;
            }
        }
        return h0e.B0(sb.toString()).toString();
    }

    public static e8c v(e26 e26Var, List list) {
        ts6 ts6VarI = ws6.i();
        for (int i = 0; i < list.size(); i++) {
            Bundle bundle = (Bundle) list.get(i);
            bundle.getClass();
            ts6VarI.a(e26Var.mo45apply(bundle));
        }
        return ts6VarI.j();
    }

    public static void w(int i, ija ijaVar) {
        ijaVar.D(7);
        byte[] bArr = ijaVar.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & 255);
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
    }

    public static EGLDisplay x() throws GlUtil$GlException {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        h("No EGL display.", !eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        h("Error in eglInitialize.", EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0));
        g();
        return eGLDisplayEglGetDisplay;
    }

    public static EGLConfig y(EGLDisplay eGLDisplay, int[] iArr) throws GlUtil$GlException {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            return eGLConfigArr[0];
        }
        throw new GlUtil$GlException("eglChooseConfig failed.");
    }

    public static final int z(loa loaVar, String str) {
        cpa cpaVarE = loaVar.e(str);
        if (!loaVar.m(cpaVarE)) {
            return Integer.MAX_VALUE;
        }
        return h0e.B0(h0e.k0(loaVar.d(cpaVarE, 1), "+" + cpaVarE.a)).toString().length();
    }

    public abstract void D();

    public void E() {
    }

    public abstract gt0 c(Object obj);
}
