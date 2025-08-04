package defpackage;

import android.opengl.GLES20;
import android.opengl.GLU;
import android.view.View;
import com.google.android.gms.common.api.Status;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLSocket;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.ThreadContextKt;

/* loaded from: classes.dex */
public abstract class ete {
    public static final x3a a = new x3a(28, "CRASH_FREE");
    public static final syc[] b = new syc[0];

    public static byte[] A(o10 o10Var) {
        a10 a10Var;
        if (o10Var.f()) {
            return o10Var.b.Y;
        }
        if (o10Var.i()) {
            return o10Var.d.j;
        }
        boolean zJ = J(o10Var);
        v00 v00Var = o10Var.j;
        if (zJ) {
            return v00Var.d.b.Y;
        }
        if (L(o10Var)) {
            return v00Var.d.d.j;
        }
        if (!o10Var.g() || (a10Var = o10Var.g.f) == null) {
            return null;
        }
        return a10Var.Y;
    }

    public static int B(o10 o10Var) {
        if (o10Var.f()) {
            return o10Var.b.c;
        }
        boolean zJ = J(o10Var);
        v00 v00Var = o10Var.j;
        if (zJ) {
            return v00Var.d.b.c;
        }
        if (o10Var.i()) {
            return o10Var.d.e;
        }
        if (L(o10Var)) {
            return v00Var.d.d.e;
        }
        if (o10Var.h()) {
            return o10Var.f.c;
        }
        return 0;
    }

    public static String C(v00 v00Var) {
        int iLastIndexOf;
        if (v00Var == null) {
            return null;
        }
        String str = v00Var.c;
        if (r1g.p(str) || (iLastIndexOf = str.lastIndexOf(46)) == -1 || iLastIndexOf >= str.length()) {
            return null;
        }
        return str.substring(iLastIndexOf + 1);
    }

    public static long D(byte b2, byte b3) {
        int i;
        int i2 = b2 & 255;
        int i3 = b2 & 3;
        if (i3 != 0) {
            i = 2;
            if (i3 != 1 && i3 != 2) {
                i = b3 & 63;
            }
        } else {
            i = 1;
        }
        int i4 = i2 >> 3;
        return i * (i4 >= 16 ? 2500 << r6 : i4 >= 12 ? 10000 << (i4 & 1) : (i4 & 3) == 3 ? 60000 : 10000 << r6);
    }

    public static void E(InputStream inputStream, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            s(inputStream, fileOutputStream);
            fileOutputStream.flush();
        } finally {
            o(inputStream);
            n(fileOutputStream);
        }
    }

    public static String F(InputStream inputStream) throws IOException {
        StringWriter stringWriter = new StringWriter();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        char[] cArr = new char[20480];
        while (true) {
            int i = inputStreamReader.read(cArr);
            if (-1 == i) {
                return stringWriter.toString();
            }
            stringWriter.write(cArr, 0, i);
        }
    }

    public static boolean G(o10 o10Var) {
        if (o10Var == null) {
            return false;
        }
        int iOrdinal = o10Var.a.ordinal();
        return iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal == 9 && o10Var.j.a == 0 : o10Var.e.a == 0 : o10Var.d.a == 0 : o10Var.b.w0 == 0;
    }

    public static boolean H(vo8 vo8Var) {
        if (!vo8Var.m()) {
            return false;
        }
        jj7 jj7Var = vo8Var.D0;
        return jj7Var.u(0).a() && r1g.q(jj7Var.u(0).e.f);
    }

    public static final boolean I(int i) {
        return i == 1 || i == 2;
    }

    public static boolean J(o10 o10Var) {
        v00 v00Var;
        o10 o10Var2;
        if (o10Var != null) {
            return (o10Var.a != j10.y0 || (v00Var = o10Var.j) == null || (o10Var2 = v00Var.d) == null || !o10Var2.f() || v00Var.d.b.X) ? false : true;
        }
        return false;
    }

    public static boolean K(m00 m00Var) {
        v00 v00VarB;
        o10 o10Var;
        return (m00Var == null || m00Var.a != j10.y0 || (v00VarB = m00Var.b()) == null || (o10Var = v00VarB.d) == null || !o10Var.i()) ? false : true;
    }

    public static boolean L(o10 o10Var) {
        v00 v00Var;
        o10 o10Var2;
        if (o10Var != null) {
            return o10Var.a == j10.y0 && (v00Var = o10Var.j) != null && (o10Var2 = v00Var.d) != null && o10Var2.i();
        }
        return false;
    }

    public static final boolean M(byte b2) {
        int i = b2 & 255;
        return i <= 127 || i >= 224;
    }

    public static boolean N(int i, Object obj) {
        if (obj instanceof n26) {
            return (obj instanceof v26 ? ((v26) obj).getArity() : obj instanceof s16 ? 0 : obj instanceof u16 ? 1 : obj instanceof i26 ? 2 : obj instanceof k26 ? 3 : obj instanceof m26 ? 4 : obj instanceof o26 ? 5 : obj instanceof p26 ? 6 : -1) == i;
        }
        return false;
    }

    public static boolean O(g2b g2bVar, n10 n10Var) {
        return n10Var != null && n10Var.g && ((j2b) g2bVar).a.m() < n10Var.k;
    }

    public static boolean Q(o10 o10Var) {
        if (o10Var == null) {
            return false;
        }
        g10 g10Var = o10Var.n;
        if (!g10Var.d()) {
            return false;
        }
        if (L(o10Var)) {
            v00 v00Var = o10Var.j;
            return (v00Var == null || v00Var.a != 0 || g10Var.b()) ? false : true;
        }
        n10 n10Var = o10Var.d;
        return (n10Var == null || n10Var.a != 0 || g10Var.b()) ? false : true;
    }

    public static int R(Map map) {
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public static String S(Map map) throws IOException {
        Object value;
        int i = 8;
        int i2 = 7;
        if (map.isEmpty()) {
            return "{}";
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        while (true) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            value = entry.getValue();
            str.getClass();
            switch (str) {
                case "mt_instanceid":
                case "verifyCode":
                case "pushToken":
                case "text":
                case "token":
                case "configHash":
                case "password":
                    cqc.Y.getClass();
                    value = "***";
                    break;
                case "messageIds":
                case "contactIds":
                case "chatIds":
                    if (!(value instanceof Iterable)) {
                        if (value instanceof long[]) {
                            long[] jArr = (long[]) value;
                            if (jArr != null && jArr.length != 0) {
                                value = cs.b0(jArr, ",", "[", "]", -1, "...", new xz6(i));
                                break;
                            }
                        }
                    } else {
                        Iterable iterable = (Iterable) value;
                        if (iterable != null) {
                            xz6 xz6Var = new xz6(i2);
                            StringBuilder sb2 = new StringBuilder();
                            o23.a0(iterable, sb2, ",", "[", "]", -1, "...", xz6Var);
                            value = sb2.toString();
                            break;
                        }
                    }
                    break;
                case "events":
                    value = "[]";
                    break;
                case "phones":
                case "attachments":
                case "contacts":
                case "elements":
                    if (!(value instanceof Collection)) {
                        if (!(value instanceof Map)) {
                            if (value instanceof long[]) {
                                value = Integer.valueOf(((long[]) value).length);
                                break;
                            }
                        } else {
                            value = Integer.valueOf(((Map) value).size());
                            break;
                        }
                    } else {
                        value = Integer.valueOf(((Collection) value).size());
                        break;
                    }
                    break;
                case "draft":
                case "message":
                    if (value instanceof Map) {
                        value = S((Map) value);
                        break;
                    }
                    break;
            }
            sb.append(str);
            sb.append('=');
            sb.append(value);
            if (!it.hasNext()) {
                sb.append('}');
                return sb.toString();
            }
            sb.append(", ");
        }
    }

    public static boolean T(o10 o10Var, xm8 xm8Var) {
        v00 v00Var;
        o10 o10Var2 = null;
        if (o10Var != null) {
            if (!o10Var.f()) {
                if (o10Var.a != j10.y0 || (v00Var = o10Var.j) == null || (o10Var = v00Var.d) == null || !o10Var.f()) {
                    o10Var = null;
                }
            }
            o10Var2 = o10Var;
        }
        return (o10Var2 == null || !o10Var2.f() || !o10Var2.y || o10Var2.x || xm8Var.b.Y) ? false : true;
    }

    public static yse U(yse yseVar, String[] strArr, Map map) {
        int i = 0;
        if (yseVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (yse) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                yse yseVar2 = new yse();
                int length = strArr.length;
                while (i < length) {
                    yseVar2.a((yse) map.get(strArr[i]));
                    i++;
                }
                return yseVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                yseVar.a((yse) map.get(strArr[0]));
                return yseVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    yseVar.a((yse) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return yseVar;
    }

    public static final void V(mi4 mi4Var, Continuation continuation, boolean z) {
        Object objTakeState$kotlinx_coroutines_core = mi4Var.takeState$kotlinx_coroutines_core();
        Throwable exceptionalResult$kotlinx_coroutines_core = mi4Var.getExceptionalResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
        Object kccVar = exceptionalResult$kotlinx_coroutines_core != null ? new kcc(exceptionalResult$kotlinx_coroutines_core) : mi4Var.getSuccessfulResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
        if (!z) {
            continuation.resumeWith(kccVar);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Continuation<T> continuation2 = dispatchedContinuation.continuation;
        Object obj = dispatchedContinuation.countOrElement;
        hu3 context = continuation2.getContext();
        Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(context, obj);
        eue eueVarL = objUpdateThreadContext != ThreadContextKt.NO_THREAD_ELEMENTS ? xie.L(continuation2, context, objUpdateThreadContext) : null;
        try {
            dispatchedContinuation.continuation.resumeWith(kccVar);
        } finally {
            if (eueVarL == null || eueVarL.H()) {
                ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
            }
        }
    }

    public static qjb W(int i, int i2) {
        if (i2 > i) {
            i2 = i;
            i = i2;
        }
        for (qjb qjbVar : qjb.values()) {
            if (qjbVar.c == i && qjbVar.o == i2) {
                return qjbVar;
            }
        }
        for (qjb qjbVar2 : qjb.values()) {
            if (qjbVar2.o == i2) {
                return qjbVar2;
            }
        }
        for (qjb qjbVar3 : qjb.values()) {
            if (qjbVar3.o == i) {
                return qjbVar3;
            }
        }
        float f = i;
        float f2 = f / i2;
        if (f2 > 1.7777778f) {
            for (qjb qjbVar4 : qjb.values()) {
                if (qjbVar4.c == i) {
                    return qjbVar4;
                }
            }
            int i3 = (int) (f / 1.7777778f);
            qjb qjbVar5 = null;
            try {
                qjb qjbVar6 = null;
                int i4 = -1;
                for (qjb qjbVar7 : qjb.values()) {
                    int iAbs = Math.abs(qjbVar7.o - i3);
                    if (i4 == -1 || iAbs < i4) {
                        qjbVar6 = qjbVar7;
                        i4 = iAbs;
                    }
                }
                qjbVar5 = qjbVar6;
            } catch (NumberFormatException e) {
                udd.s("ete", "Can't parse quality", e);
            }
            if (qjbVar5 != null) {
                return qjbVar5;
            }
        } else {
            for (qjb qjbVar8 : qjb.values()) {
                if (qjbVar8.o == i2) {
                    return qjbVar8;
                }
            }
        }
        if (f2 < 1.0f) {
            int i5 = i2;
            i2 = i;
            i = i5;
        }
        qjb qjbVar9 = qjb.P_144;
        for (qjb qjbVar10 : qjb.values()) {
            if (qjbVar10.c <= i && qjbVar10.o <= i2) {
                return qjbVar10;
            }
        }
        return qjbVar9;
    }

    public static final void X(View view, zkc zkcVar) {
        view.setTag(iob.view_tree_saved_state_registry_owner, zkcVar);
    }

    public static void Y(Status status, Object obj, vde vdeVar) {
        if (status.a <= 0) {
            vdeVar.b(obj);
        } else {
            vdeVar.a(e07.s(status));
        }
    }

    public static boolean Z(g2b g2bVar, n10 n10Var) {
        if (n10Var == null || !n10Var.g) {
            return false;
        }
        return O(g2bVar, n10Var) || r1g.p(n10Var.d);
    }

    public static void a(int i, int i2, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            new StringBuilder(str.length() + String.valueOf(GLES20.glGetShaderInfoLog(iGlCreateShader)).length() + 10);
        }
        GLES20.glAttachShader(i, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        k();
    }

    public static boolean a0(j2b j2bVar, o10 o10Var) {
        if (o10Var == null) {
            return false;
        }
        return Z(j2bVar, L(o10Var) ? o10Var.j.d.d : o10Var.d);
    }

    public static final StackTraceElement b(Exception exc, String str) {
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        return new StackTraceElement("_COROUTINE.".concat(str), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    public static void b0(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(me4.i(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        hhd.O(classCastException, ete.class.getName());
        throw classCastException;
    }

    public static final String c(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            new ArrayList().add("");
        } catch (Throwable th) {
            udd.s("ServerPrefs", "validate host failure", th);
            str = null;
        }
        if (bm3.J(smc.l(0, str, 0, 7, false)) != null) {
            return str;
        }
        throw new IllegalArgumentException("unexpected host: ".concat(str));
    }

    public static boolean d(xm8 xm8Var, xm8 xm8Var2) {
        if (xm8Var.a.m() != xm8Var2.a.m()) {
            return true;
        }
        vo8 vo8Var = xm8Var.a;
        boolean zM = vo8Var.m();
        vo8 vo8Var2 = xm8Var2.a;
        if (!zM && !vo8Var2.m()) {
            return false;
        }
        List list = (List) vo8Var.D0.a;
        List list2 = (List) vo8Var2.D0.a;
        if (list.size() != list2.size()) {
            return true;
        }
        Iterator it = list.iterator();
        Iterator it2 = list2.iterator();
        while (it.hasNext()) {
            if (!r1g.c(((o10) it.next()).q, ((o10) it2.next()).q)) {
                return true;
            }
        }
        return false;
    }

    public static List e(List list) {
        if (!(list instanceof z67) || (list instanceof b77)) {
            return list;
        }
        b0(list, "kotlin.collections.MutableList");
        throw null;
    }

    public static Map f(Map map) {
        if (!(map instanceof z67) || (map instanceof d77)) {
            return map;
        }
        b0(map, "kotlin.collections.MutableMap");
        throw null;
    }

    public static void g(int i, Object obj) {
        if (obj == null || N(i, obj)) {
            return;
        }
        b0(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    public static ArrayList h(byte[] bArr) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(((((bArr[11] & 255) << 8) | (bArr[10] & 255)) * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static final Set i(syc sycVar) {
        if (sycVar instanceof gw0) {
            return ((gw0) sycVar).b();
        }
        HashSet hashSet = new HashSet(sycVar.f());
        int iF = sycVar.f();
        for (int i = 0; i < iF; i++) {
            hashSet.add(sycVar.g(i));
        }
        return hashSet;
    }

    public static void j(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    public static void k() {
        int i = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            String strValueOf = String.valueOf(GLU.gluErrorString(iGlGetError));
            if (strValueOf.length() != 0) {
                "glError: ".concat(strValueOf);
            }
            i = iGlGetError;
        }
        if (i != 0) {
            String strValueOf2 = String.valueOf(GLU.gluErrorString(i));
            if (strValueOf2.length() != 0) {
                "glError: ".concat(strValueOf2);
            }
        }
    }

    public static void l(int i, String str) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    public static void m(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder sbI = rf0.i("fromIndex: ", i, ", toIndex: ", i2, ", size: ");
            sbI.append(i3);
            throw new IndexOutOfBoundsException(sbI.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(me4.g("fromIndex: ", i, i2, " > toIndex: "));
        }
    }

    public static void n(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static void o(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int p(Collection collection) {
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    public static final syc[] q(List list) {
        syc[] sycVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (sycVarArr = (syc[]) list.toArray(new syc[0])) == null) ? b : sycVarArr;
    }

    public static void r(File file, File file2) throws Throwable {
        FileChannel fileChannel;
        if (!file2.exists()) {
            file2.createNewFile();
        }
        FileChannel channel = null;
        try {
            FileChannel channel2 = new FileInputStream(file).getChannel();
            try {
                channel = new FileOutputStream(file2).getChannel();
                channel.transferFrom(channel2, 0L, channel2.size());
                channel2.close();
                channel.close();
            } catch (Throwable th) {
                th = th;
                FileChannel fileChannel2 = channel;
                channel = channel2;
                fileChannel = fileChannel2;
                if (channel != null) {
                    channel.close();
                }
                if (fileChannel != null) {
                    fileChannel.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileChannel = null;
        }
    }

    public static long s(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[20480];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 == i) {
                return j;
            }
            outputStream.write(bArr, 0, i);
            j += i;
        }
    }

    public static final List t() {
        return p23.B(new t07(s07.c, new hge(v5a.f), Integer.valueOf(phc.e1)), new t07(s07.b, new hge(v5a.l), Integer.valueOf(phc.M1)), new t07(s07.a, new hge(v5a.g), Integer.valueOf(phc.c0)));
    }

    public static boolean u(o10 o10Var) {
        if (L(o10Var)) {
            o10Var = o10Var.j.d;
        }
        n10 n10Var = o10Var.d;
        return n10Var != null && !n10Var.g && n10Var.c > 0 && n10Var.k > 0;
    }

    public static String v(SSLSocket sSLSocket, String str) {
        try {
            Certificate[] peerCertificates = sSLSocket.getSession().getPeerCertificates();
            StringBuilder sb = new StringBuilder("host=" + str + ", certificates(" + peerCertificates.length + ")=\n");
            int length = peerCertificates.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                sb.append("#" + i2 + " " + peerCertificates[i] + "\n");
                i++;
                i2++;
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "failed to retrieve certificates, host=".concat(str);
        }
    }

    public static boolean w(String str, String str2) {
        return (r1g.p(str) || r1g.p(str2) || !r1g.c(str, str2)) ? false : true;
    }

    public static o10 x(vo8 vo8Var, String str) {
        if (vo8Var == null || !vo8Var.m()) {
            return null;
        }
        int i = 0;
        while (true) {
            jj7 jj7Var = vo8Var.D0;
            if (i >= jj7Var.v()) {
                return null;
            }
            o10 o10VarU = jj7Var.u(i);
            if (r1g.c(o10VarU.q, str)) {
                return o10VarU;
            }
            i++;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|152|3|4|153|5|(1:7)(1:13)|(13:17|(1:19)(1:20)|(1:22)(1:23)|24|(1:26)(1:28)|27|29|(1:(2:31|(2:158|33)(1:34))(2:159|35))|(1:37)(1:38)|39|144|40|(1:164)(14:155|69|(1:71)(1:78)|79|(1:81)|85|(1:88)|89|(1:91)(1:92)|93|(4:95|(1:121)(5:102|(1:(1:106)(1:107))|(1:109)(1:110)|111|(1:(1:123)(1:124))(0))|(2:126|161)(1:162)|127)|160|128|129))|150|44|49|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b4, code lost:
    
        r6 = r0;
     */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x003a: MOVE (r4 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:9:0x0039 */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0229 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList y(android.net.Uri r30, android.content.Context r31, defpackage.xh0 r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 563
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ete.y(android.net.Uri, android.content.Context, xh0):java.util.ArrayList");
    }

    public static int z(o10 o10Var) {
        if (o10Var.f()) {
            return o10Var.b.o;
        }
        boolean zJ = J(o10Var);
        v00 v00Var = o10Var.j;
        if (zJ) {
            return v00Var.d.b.o;
        }
        if (o10Var.i()) {
            return o10Var.d.f;
        }
        if (L(o10Var)) {
            return v00Var.d.d.f;
        }
        if (o10Var.h()) {
            return o10Var.f.d;
        }
        return 0;
    }

    public boolean P() {
        return false;
    }
}
