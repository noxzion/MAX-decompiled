package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public final class yd extends kxa {
    public static final boolean e;
    public final ArrayList c;
    public final it4 d;

    static {
        boolean z = false;
        if (oa2.E() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        e = z;
    }

    public yd() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        sod sodVar;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            sodVar = new sod(cls);
        } catch (Exception e2) {
            kxa.a.getClass();
            kxa.i(5, "unable to load android socket classes", e2);
            sodVar = null;
        }
        ArrayList arrayListX = cs.X(new jld[]{sodVar, new fd4(fe.f), new fd4(de3.a), new fd4(lq0.a)});
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListX.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((jld) next).b()) {
                arrayList.add(next);
            }
        }
        this.c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new it4(method3, method2, method);
    }

    @Override // defpackage.kxa
    public final n06 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        kd kdVar = x509TrustManagerExtensions != null ? new kd(x509TrustManager, x509TrustManagerExtensions) : null;
        return kdVar != null ? kdVar : super.b(x509TrustManager);
    }

    @Override // defpackage.kxa
    public final gse c(X509TrustManager x509TrustManager) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new xd(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // defpackage.kxa
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object next;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((jld) next).a(sSLSocket)) {
                    break;
                }
            }
        }
        jld jldVar = (jld) next;
        if (jldVar != null) {
            jldVar.d(sSLSocket, str, list);
        }
    }

    @Override // defpackage.kxa
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    @Override // defpackage.kxa
    public final String f(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((jld) next).a(sSLSocket)) {
                break;
            }
        }
        jld jldVar = (jld) next;
        if (jldVar != null) {
            return jldVar.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.kxa
    public final Object g() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        it4 it4Var = this.d;
        Method method = (Method) it4Var.a;
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, null);
            ((Method) it4Var.b).invoke(objInvoke, "response.body().close()");
            return objInvoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // defpackage.kxa
    public final boolean h(String str) {
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // defpackage.kxa
    public final void j(Object obj, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        it4 it4Var = this.d;
        it4Var.getClass();
        if (obj != null) {
            try {
                ((Method) it4Var.c).invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        kxa.i(5, str, null);
    }
}
