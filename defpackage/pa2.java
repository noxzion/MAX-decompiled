package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EdgeEffect;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpStatus;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public abstract class pa2 {
    public static final Object a = new Object();
    public static final am6 b = new am6(HttpStatus.SC_NOT_FOUND, "SC_NOT_FOUND");
    public static final am6 c = new am6(HttpStatus.SC_REQUESTED_RANGE_NOT_SATISFIABLE, "SC_REQUESTED_RANGE_NOT_SATISFIABLE");
    public static final am6 d = new am6(500, "SC_INTERNAL_SERVER_ERROR");
    public static final am6 e = new am6(HttpStatus.SC_BAD_REQUEST, "SC_BAD_REQUEST");
    public static final am6 f = new am6(HttpStatus.SC_PRECONDITION_FAILED, "SC_PRECONDITION_FAILED");
    public static final am6 g = new am6(HttpStatus.SC_FORBIDDEN, "SC_FORBIDDEN");
    public static final am6 h = new am6(HttpStatus.SC_CONFLICT, "SC_CONFLICT");
    public static final am6 i = new am6(HttpStatus.SC_REQUEST_TOO_LONG, "SC_REQUEST_ENTITY_TOO_LARGE");
    public static final am6 j = new am6(HttpStatus.SC_UNSUPPORTED_MEDIA_TYPE, "SC_UNSUPPORTED_MEDIA_TYPE");
    public static final am6 k = new am6(HttpStatus.SC_NOT_ACCEPTABLE, "SC_NOT_ACCEPTABLE");
    public static final am6 l = new am6(-1, "UNKNOWN_ERROR");
    public static final am6 m = new am6(-100, "FILE_NOT_FOUND");
    public static final am6 n = new am6(-101, "FILE_ZERO_LENGTH");
    public static final int[] o = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    public static Constructor p;
    public static Method q;
    public static Method r;

    public static vd6 A() {
        if (at7.b != null) {
            return at7.b;
        }
        synchronized (at7.class) {
            try {
                if (at7.b == null) {
                    at7.b = new vd6(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return at7.b;
    }

    public static void B(Intent intent, ArrayList arrayList) {
        ClipData clipData = new ClipData(null, new String[]{intent.getType()}, new ClipData.Item(intent.getCharSequenceExtra("android.intent.extra.TEXT"), intent.getStringExtra("android.intent.extra.HTML_TEXT"), null, (Uri) arrayList.get(0)));
        int size = arrayList.size();
        for (int i2 = 1; i2 < size; i2++) {
            clipData.addItem(new ClipData.Item((Uri) arrayList.get(i2)));
        }
        intent.setClipData(clipData);
        intent.addFlags(1);
    }

    public static final void C(ViewGroup viewGroup, View view, View view2, View view3, float f2) {
        if (view2 != null) {
            view2.setTranslationX(viewGroup.getMeasuredWidth() * f2);
        }
        if (view3 != null) {
            view3.setAlpha(1.0f - f2);
        }
        if (view != null) {
            view.setScaleX((f2 * 0.05f) + 0.95f);
        }
        if (view != null) {
            view.setScaleY((f2 * 0.05f) + 0.95f);
        }
        if (view != null) {
            view.setPivotX(0.0f);
        }
        if (view != null) {
            view.setPivotY(0.0f);
        }
    }

    public static float D(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return kr4.c(edgeEffect, f2, f3);
        }
        jr4.a(edgeEffect, f2, f3);
        return f2;
    }

    public static final void E(ViewGroup viewGroup, View view, View view2, View view3, float f2) {
        if (view2 != null) {
            view2.setTranslationY(viewGroup.getContext().getResources().getDisplayMetrics().heightPixels * f2);
        }
        if (view3 != null) {
            view3.setAlpha(1.0f - Math.abs(f2));
        }
        float fAbs = Math.abs(f2) * 3;
        if (fAbs > 1.0f) {
            fAbs = 1.0f;
        }
        if (view != null) {
            view.setPivotX(view.getWidth() / 2.0f);
        }
        if (view != null) {
            view.setPivotY(view.getHeight() / 2.0f);
        }
        if (view != null) {
            view.setScaleX(((1 - fAbs) * 0.1f) + 1.0f);
        }
        if (view != null) {
            view.setScaleY(((1 - fAbs) * 0.1f) + 1.0f);
        }
    }

    public static void F(Context context, String str) {
        synchronized (a) {
            if (str.equals("")) {
                context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                return;
            }
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                    xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                    xmlSerializerNewSerializer.startTag(null, "locales");
                    xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                    xmlSerializerNewSerializer.endTag(null, "locales");
                    xmlSerializerNewSerializer.endDocument();
                } catch (Exception unused) {
                    if (fileOutputStreamOpenFileOutput != null) {
                    }
                } catch (Throwable th) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException unused3) {
                    }
                }
            } catch (FileNotFoundException unused4) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        r1 = r3.getAttributeValue(null, "application_locales");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String G(android.content.Context r8) {
        /*
            java.lang.Object r0 = defpackage.pa2.a
            monitor-enter(r0)
            java.lang.String r1 = ""
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.io.FileInputStream r2 = r8.openFileInput(r2)     // Catch: java.lang.Throwable -> L4a java.io.FileNotFoundException -> L63
            org.xmlpull.v1.XmlPullParser r3 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L52
            java.lang.String r4 = "UTF-8"
            r3.setInput(r2, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L52
            int r4 = r3.getDepth()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L52
        L18:
            int r5 = r3.next()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L52
            r6 = 1
            if (r5 == r6) goto L44
            r6 = 3
            if (r5 != r6) goto L2b
            int r7 = r3.getDepth()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L52
            if (r7 <= r4) goto L44
            goto L2b
        L29:
            r8 = move-exception
            goto L4c
        L2b:
            if (r5 == r6) goto L18
            r6 = 4
            if (r5 != r6) goto L31
            goto L18
        L31:
            java.lang.String r5 = r3.getName()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L52
            java.lang.String r6 = "locales"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L52
            if (r5 == 0) goto L18
            java.lang.String r4 = "application_locales"
            r5 = 0
            java.lang.String r1 = r3.getAttributeValue(r5, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L52
        L44:
            if (r2 == 0) goto L55
        L46:
            r2.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L55
            goto L55
        L4a:
            r8 = move-exception
            goto L65
        L4c:
            if (r2 == 0) goto L51
            r2.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L51
        L51:
            throw r8     // Catch: java.lang.Throwable -> L4a
        L52:
            if (r2 == 0) goto L55
            goto L46
        L55:
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L4a
            if (r2 != 0) goto L5c
            goto L61
        L5c:
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r8.deleteFile(r2)     // Catch: java.lang.Throwable -> L4a
        L61:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L63:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L65:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa2.G(android.content.Context):java.lang.String");
    }

    public static String H(int i2, int i3, StringBuilder sb) {
        int i4;
        int iLastIndexOf;
        if (i2 >= i3) {
            return sb.toString();
        }
        if (sb.charAt(i2) == '/') {
            i2++;
        }
        int i5 = i2;
        int i6 = i5;
        while (i5 <= i3) {
            if (i5 == i3) {
                i4 = i5;
            } else if (sb.charAt(i5) == '/') {
                i4 = i5 + 1;
            } else {
                i5++;
            }
            int i7 = i6 + 1;
            if (i5 == i7 && sb.charAt(i6) == '.') {
                sb.delete(i6, i4);
                i3 -= i4 - i6;
            } else {
                if (i5 == i6 + 2 && sb.charAt(i6) == '.' && sb.charAt(i7) == '.') {
                    iLastIndexOf = sb.lastIndexOf("/", i6 - 2) + 1;
                    int i8 = iLastIndexOf > i2 ? iLastIndexOf : i2;
                    sb.delete(i8, i4);
                    i3 -= i4 - i8;
                } else {
                    iLastIndexOf = i5 + 1;
                }
                i6 = iLastIndexOf;
            }
            i5 = i6;
        }
        return sb.toString();
    }

    public static String I(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrQ = q(str2);
        if (iArrQ[0] != -1) {
            sb.append(str2);
            H(iArrQ[1], iArrQ[2], sb);
            return sb.toString();
        }
        int[] iArrQ2 = q(str);
        if (iArrQ[3] == 0) {
            sb.append((CharSequence) str, 0, iArrQ2[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (iArrQ[2] == 0) {
            sb.append((CharSequence) str, 0, iArrQ2[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i2 = iArrQ[1];
        if (i2 != 0) {
            int i3 = iArrQ2[0] + 1;
            sb.append((CharSequence) str, 0, i3);
            sb.append(str2);
            return H(iArrQ[1] + i3, i3 + iArrQ[2], sb);
        }
        if (str2.charAt(i2) == '/') {
            sb.append((CharSequence) str, 0, iArrQ2[1]);
            sb.append(str2);
            int i4 = iArrQ2[1];
            return H(i4, iArrQ[2] + i4, sb);
        }
        int i5 = iArrQ2[0] + 2;
        int i6 = iArrQ2[1];
        if (i5 >= i6 || i6 != iArrQ2[2]) {
            int iLastIndexOf = str.lastIndexOf(47, iArrQ2[2] - 1);
            int i7 = iLastIndexOf == -1 ? iArrQ2[1] : iLastIndexOf + 1;
            sb.append((CharSequence) str, 0, i7);
            sb.append(str2);
            return H(iArrQ2[1], i7 + iArrQ[2], sb);
        }
        sb.append((CharSequence) str, 0, i6);
        sb.append('/');
        sb.append(str2);
        int i8 = iArrQ2[1];
        return H(i8, iArrQ[2] + i8 + 1, sb);
    }

    public static Uri J(String str, String str2) {
        return Uri.parse(I(str, str2));
    }

    public static boolean K(f75 f75Var, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        boolean z6;
        long jX = f75Var.x();
        long j2 = -1;
        int i3 = (jX > (-1L) ? 1 : (jX == (-1L) ? 0 : -1));
        long j3 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (i3 != 0 && jX <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j3 = jX;
        }
        int i4 = (int) j3;
        yze yzeVar = new yze(64);
        boolean z7 = false;
        int i5 = 0;
        boolean z8 = false;
        while (i5 < i4) {
            yzeVar.E(8);
            if (!f75Var.r(yzeVar.a, z7 ? 1 : 0, 8, true)) {
                break;
            }
            long jW = yzeVar.w();
            int iH = yzeVar.h();
            if (jW == 1) {
                f75Var.m(8, yzeVar.a, 8);
                yzeVar.G(16);
                i2 = 16;
                jW = yzeVar.p();
            } else {
                if (jW == 0) {
                    long jX2 = f75Var.x();
                    if (jX2 != j2) {
                        jW = (jX2 - f75Var.s()) + 8;
                    }
                }
                i2 = 8;
            }
            long j4 = i2;
            if (jW < j4) {
                return z7;
            }
            i5 += i2;
            if (iH == 1836019574) {
                i4 += (int) jW;
                if (i3 != 0 && i4 > jX) {
                    i4 = (int) jX;
                }
            } else {
                if (iH == 1836019558 || iH == 1836475768) {
                    z3 = z7 ? 1 : 0;
                    z4 = true;
                    z5 = true;
                    break;
                }
                int i6 = i3;
                if ((i5 + jW) - j4 >= i4) {
                    z3 = false;
                    z4 = true;
                    break;
                }
                int i7 = (int) (jW - j4);
                i5 += i7;
                if (iH != 1718909296) {
                    z6 = false;
                    z8 = z8;
                    if (i7 != 0) {
                        f75Var.t(i7);
                        z8 = z8;
                    }
                } else {
                    if (i7 < 8) {
                        return false;
                    }
                    yzeVar.E(i7);
                    f75Var.m(0, yzeVar.a, i7);
                    int i8 = i7 / 4;
                    for (int i9 = 0; i9 < i8; i9++) {
                        if (i9 != 1) {
                            int iH2 = yzeVar.h();
                            if ((iH2 >>> 8) != 3368816 && (iH2 != 1751476579 || !z2)) {
                                int[] iArr = o;
                                for (int i10 = 0; i10 < 29; i10++) {
                                    if (iArr[i10] != iH2) {
                                    }
                                }
                            }
                            z8 = true;
                            break;
                        }
                        yzeVar.I(4);
                    }
                    if (!z8) {
                        return false;
                    }
                    z6 = false;
                    z8 = z8;
                }
                z7 = z6;
                i3 = i6;
            }
            j2 = -1;
            z8 = z8;
        }
        z3 = z7 ? 1 : 0;
        z4 = true;
        z5 = z3;
        return (z8 && z == z5) ? z4 : z3;
    }

    public static void L(Spannable spannable, qt3 qt3Var, int i2, int i3) {
        Object kccVar;
        if (i2 < 0) {
            i2 = 0;
        }
        if (i2 >= spannable.length()) {
            return;
        }
        int length = spannable.length();
        if (i3 > length) {
            i3 = length;
        }
        try {
            kccVar = (qt3[]) spannable.getSpans(i2, i3, qt3Var.getClass());
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (kccVar instanceof kcc) {
            kccVar = null;
        }
        qt3[] qt3VarArr = (qt3[]) kccVar;
        if (qt3VarArr != null && qt3VarArr.length != 0) {
            for (qt3 qt3Var2 : qt3VarArr) {
                mt0.B(spannable, qt3Var2, i2, i3);
            }
        }
        try {
            spannable.setSpan(qt3Var, i2, i3, 33);
        } catch (Throwable th2) {
            udd.s("Markdown", "error while try to set span", th2);
        }
    }

    public static final void M(bve bveVar) {
        bveVar.e(c4f.class, new vz9(15));
        bveVar.e(yya.class, new vz9(16));
        bveVar.e(eid.class, new vz9(17));
        bveVar.e(g35.class, new vz9(18));
        bveVar.e(av0.class, new vz9(19));
        bveVar.e(x2f.class, new vz9(20));
        bveVar.e(okc.class, new ho7(27));
        bveVar.e(gza.class, new vz9(21));
    }

    public static final void N(bve bveVar) {
        bveVar.c(z24.class, new w8d(9));
    }

    public static final void a(Appendable appendable, int i2) throws IOException {
        for (int i3 = 0; i3 < i2; i3++) {
            appendable.append("\t");
        }
    }

    public static final void b(Throwable th, Appendable appendable) throws IOException {
        c(th, appendable, 0, "", th.getStackTrace(), 0, new IdentityHashMap());
    }

    public static final void c(Throwable th, Appendable appendable, int i2, String str, StackTraceElement[] stackTraceElementArr, int i3, IdentityHashMap identityHashMap) throws IOException {
        int i4 = 1;
        if (identityHashMap.containsKey(th)) {
            a(appendable, 1);
            appendable.append("[CIRCULAR REFERENCE: ").append(th.toString()).append("]").append('\n');
            return;
        }
        identityHashMap.put(th, jue.a);
        a(appendable, i2);
        appendable.append(str).append(th.toString()).append('\n');
        if (th instanceof StackOverflowError) {
            StackTraceElement stackTraceElement = stackTraceElementArr[0];
            int length = stackTraceElementArr.length;
            while (i4 < length) {
                if (hhd.f(stackTraceElement, stackTraceElementArr[i4])) {
                    break;
                } else {
                    i4++;
                }
            }
            i4 = 0;
        } else {
            i4 = 0;
        }
        int length2 = i4 > 0 ? i4 : stackTraceElementArr.length - i3;
        for (int i5 = 0; i5 < length2; i5++) {
            d(stackTraceElementArr[i5], appendable, i2 + 1, 4);
        }
        if (i4 > 0) {
            a(appendable, i2 + 1);
            appendable.append("... ").append(String.valueOf(i4)).append(" calls repeat").append('\n');
        } else if (i3 != 0) {
            a(appendable, i2 + 1);
            appendable.append("... ").append(String.valueOf(i3)).append(" more").append('\n');
        }
        for (Throwable th2 : th.getSuppressed()) {
            StackTraceElement[] stackTrace = th2.getStackTrace();
            c(th2, appendable, i2 + 1, "Suppressed: ", stackTrace, n(stackTraceElementArr, stackTrace), identityHashMap);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            StackTraceElement[] stackTrace2 = cause.getStackTrace();
            c(cause, appendable, i2, "Caused by: ", stackTrace2, n(stackTraceElementArr, stackTrace2), identityHashMap);
        }
    }

    public static void d(StackTraceElement stackTraceElement, Appendable appendable, int i2, int i3) throws IOException {
        String fileName;
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        a(appendable, i2);
        appendable.append("at ");
        if (stackTraceElement.isNativeMethod()) {
            fileName = "Native Method";
        } else {
            fileName = stackTraceElement.getFileName();
            if (fileName == null) {
                fileName = "Unknown Source";
            }
        }
        appendable.append(stackTraceElement.getClassName()).append(".").append(stackTraceElement.getMethodName()).append("(").append(fileName);
        if (stackTraceElement.getLineNumber() >= 0) {
            appendable.append(":").append(String.valueOf(stackTraceElement.getLineNumber()));
        }
        appendable.append(")").append('\n');
    }

    public static yz3 f(kac kacVar, String str, nxb nxbVar, int i2) {
        wz3 wz3Var = new wz3(1);
        wz3Var.b = J(str, nxbVar.c);
        wz3Var.g = nxbVar.a;
        wz3Var.h = nxbVar.b;
        String strA = kacVar.a();
        if (strA == null) {
            strA = nxbVar.b(((hj0) kacVar.b.get(0)).a).toString();
        }
        wz3Var.e(strA);
        wz3Var.c(i2);
        wz3Var.d();
        return wz3Var.b();
    }

    public static uaf h(Class cls) {
        try {
            return (uaf) cls.getDeclaredConstructor(null).newInstance(null);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e0, code lost:
    
        if (r7 != 4) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] i(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa2.i(java.lang.String):byte[]");
    }

    public static mh4 j() {
        if (mh4.b != null) {
            return mh4.b;
        }
        synchronized (mh4.class) {
            try {
                if (mh4.b == null) {
                    mh4.b = new mh4(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mh4.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void k(Activity activity, nb7 nb7Var) {
        if (activity instanceof nc7) {
            pc7 pc7VarR = ((nc7) activity).R();
            if (pc7VarR instanceof pc7) {
                pc7VarR.d(nb7Var);
            }
        }
    }

    public static byte[] l(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = kg0.k;
        int i2 = (length / 3) * 4;
        if (length % 3 > 0) {
            i2 += 4;
        }
        if (length > 0) {
            i2 += ((length - 1) / 57) + 1;
        }
        byte[] bArr3 = new byte[i2];
        int i3 = 0;
        int i4 = 19;
        int i5 = 0;
        while (true) {
            int i6 = i3 + 3;
            if (i6 > length) {
                break;
            }
            int i7 = (bArr[i3 + 2] & 255) | ((bArr[i3] & 255) << 16) | ((bArr[i3 + 1] & 255) << 8);
            bArr3[i5] = bArr2[(i7 >> 18) & 63];
            bArr3[i5 + 1] = bArr2[(i7 >> 12) & 63];
            bArr3[i5 + 2] = bArr2[(i7 >> 6) & 63];
            bArr3[i5 + 3] = bArr2[i7 & 63];
            int i8 = i5 + 4;
            i4--;
            if (i4 == 0) {
                i5 += 5;
                bArr3[i8] = 10;
                i4 = 19;
            } else {
                i5 = i8;
            }
            i3 = i6;
        }
        if (i3 == length - 1) {
            int i9 = (bArr[i3] & 255) << 4;
            bArr3[i5] = bArr2[(i9 >> 6) & 63];
            bArr3[i5 + 1] = bArr2[i9 & 63];
            bArr3[i5 + 2] = 61;
            bArr3[i5 + 3] = 61;
            bArr3[i5 + 4] = 10;
        } else if (i3 == length - 2) {
            int i10 = ((bArr[i3 + 1] & 255) << 2) | ((bArr[i3] & 255) << 10);
            bArr3[i5] = bArr2[(i10 >> 12) & 63];
            bArr3[i5 + 1] = bArr2[(i10 >> 6) & 63];
            bArr3[i5 + 2] = bArr2[i10 & 63];
            bArr3[i5 + 3] = 61;
            bArr3[i5 + 4] = 10;
        } else if (i5 > 0 && i4 != 19) {
            bArr3[i5] = 10;
        }
        return bArr3;
    }

    public static final int n(StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2) {
        int length = stackTraceElementArr.length - 1;
        for (int length2 = stackTraceElementArr2.length - 1; length >= 0 && length2 >= 0 && hhd.f(stackTraceElementArr[length], stackTraceElementArr2[length2]); length2--) {
            length--;
        }
        return (stackTraceElementArr.length - 1) - length;
    }

    public static am6 o(int i2, String str) {
        am6 am6Var = i2 != 400 ? i2 != 406 ? i2 != 409 ? i2 != 500 ? i2 != 403 ? i2 != 404 ? i2 != 412 ? i2 != 413 ? i2 != 415 ? i2 != 416 ? new am6(i2, null) : c : j : i : f : b : g : d : h : k : e;
        return str == null ? am6Var : new am6(am6Var.a, am6Var.b, str);
    }

    public static float p(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return kr4.b(edgeEffect);
        }
        return 0.0f;
    }

    public static int[] q(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i2 = iIndexOf5 + 2;
        if (i2 < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i2) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    public static yf6 s() {
        if (yf6.c != null) {
            return yf6.c;
        }
        synchronized (yf6.class) {
            try {
                if (yf6.c == null) {
                    yf6.c = new yf6();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return yf6.c;
    }

    public static void t(Activity activity) {
        z9c.Companion.getClass();
        activity.registerActivityLifecycleCallbacks(new z9c());
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new aac(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public static c27 u() {
        if (c27.c != null) {
            return c27.c;
        }
        synchronized (c27.class) {
            try {
                if (c27.c == null) {
                    c27.c = new c27(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c27.c;
    }

    public static boolean v(am6 am6Var) {
        return i.equals(am6Var) || j.equals(am6Var) || k.equals(am6Var) || d.equals(am6Var) || m.equals(am6Var) || n.equals(am6Var);
    }

    public static boolean w(rgc rgcVar) {
        Boolean bool;
        try {
            bool = (Boolean) rgcVar.b(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        } catch (BufferUnderflowException unused) {
            if (zf4.a.j(FlashAvailabilityBufferUnderflowQuirk.class) != null) {
                String.format("Device is known to throw an exception while checking flash availability. Flash is not available. [Manufacturer: %s, Model: %s, API Level: %d].", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT));
            } else {
                String.format("Exception thrown while checking for flash availability on device not known to throw exceptions during this check. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, API Level: %d].\nFlash is not available.", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT));
            }
            bool = Boolean.FALSE;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static cy2 x(qz3 qz3Var, int i2, kac kacVar) {
        nxb nxbVar = kacVar.X;
        ws6 ws6Var = kacVar.b;
        if (nxbVar == null) {
            return null;
        }
        xu5 xu5Var = kacVar.a;
        String str = xu5Var.m;
        hk9 hk9Var = s1e.W;
        qt0 qt0Var = new qt0((str == null || !(str.startsWith("video/webm") || str.startsWith("audio/webm"))) ? new ny5(32, hk9Var) : new yw7(2, hk9Var), i2, xu5Var);
        try {
            nxb nxbVarE = kacVar.e();
            oyb.g(nxbVarE);
            nxb nxbVarD = kacVar.d();
            if (nxbVarD != null) {
                nxb nxbVarA = nxbVarE.a(nxbVarD, ((hj0) ws6Var.get(0)).a);
                if (nxbVarA == null) {
                    new qw6(qz3Var, f(kacVar, ((hj0) ws6Var.get(0)).a, nxbVarE, 0), kacVar.a, 0, null, qt0Var).load();
                } else {
                    nxbVarD = nxbVarA;
                }
                new qw6(qz3Var, f(kacVar, ((hj0) ws6Var.get(0)).a, nxbVarD, 0), kacVar.a, 0, null, qt0Var).load();
            }
            qt0Var.c();
            return qt0Var.a();
        } catch (Throwable th) {
            qt0Var.c();
            throw th;
        }
    }

    public static final void y(kh6 kh6Var, List list) {
        kh6Var.c("history↓");
        if (list.isEmpty()) {
            kh6Var.c("empty");
            return;
        }
        StringBuilder sb = new StringBuilder();
        rg6 rg6VarL = mt0.l(list);
        if (rg6VarL != null) {
            sb.append(rg6VarL.getA());
            sb.append(" ");
        }
        sb.append("║║");
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            rg6 rg6Var = (rg6) list.get(i2);
            if (rg6Var instanceof qg6) {
                sb.append(" GAP ║║");
            } else {
                rg6 rg6Var2 = i2 > 0 ? (rg6) list.get(i2 - 1) : null;
                if ((rg6Var2 instanceof qg6) || rg6Var2 == null) {
                    sb.append(" ");
                    sb.append(kh6.b(rg6Var.getC()));
                    sb.append(" - ");
                    i3 = 0;
                }
                i3++;
                rg6 rg6Var3 = i2 < list.size() + (-1) ? (rg6) list.get(i2 + 1) : null;
                if ((rg6Var3 instanceof qg6) || rg6Var3 == null) {
                    sb.append(kh6.b(rg6Var.getC()));
                    sb.append(" (" + i3 + ")");
                    sb.append(" ║║");
                }
            }
            i2++;
        }
        rg6 rg6VarV = mt0.v(list);
        if (rg6VarV != null) {
            sb.append(" ");
            sb.append(rg6VarV.getA());
        }
        kh6Var.c(sb.toString());
    }

    public static final void z(kh6 kh6Var, og6 og6Var) {
        kh6Var.c("bounds↓");
        StringBuilder sb = new StringBuilder("firstId: ");
        sb.append(og6Var.g());
        sb.append(" ║║ lastId: ");
        sb.append(og6Var.h());
        sb.append(" ║║ chunks: ");
        if (og6Var.i().isEmpty()) {
            sb.append("empty");
        } else {
            sb.append("║║");
            for (yx2 yx2Var : og6Var.i()) {
                sb.append(" ");
                sb.append(kh6.b(yx2Var.a()));
                sb.append(" - ");
                sb.append(kh6.b(yx2Var.b()));
                sb.append(" ║║");
            }
        }
        kh6Var.c(sb.toString());
    }

    public og0 e() {
        ete.l(2, "expectedValuesPerKey");
        return new og0(this);
    }

    public abstract Map g();

    public abstract aga m();

    public abstract yh7 r();
}
