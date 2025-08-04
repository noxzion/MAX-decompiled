package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class h64 implements qz3 {
    public xs X;
    public rp3 Y;
    public qz3 Z;
    public final Context a;
    public final ArrayList b;
    public final qz3 c;
    public md5 o;
    public wte w0;
    public lz3 x0;
    public iyb y0;
    public qz3 z0;

    public h64(Context context) {
        this(context, new l84(null, 8000, 8000, false, new otf(19)));
    }

    public static void c(qz3 qz3Var, cqe cqeVar) {
        if (qz3Var != null) {
            qz3Var.H(cqeVar);
        }
    }

    @Override // defpackage.qz3
    public final long G(yz3 yz3Var) {
        oyb.k(this.z0 == null);
        String scheme = yz3Var.a.getScheme();
        int i = oze.a;
        Uri uri = yz3Var.a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (zIsEmpty || "file".equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.o == null) {
                    md5 md5Var = new md5(false);
                    this.o = md5Var;
                    b(md5Var);
                }
                this.z0 = this.o;
            } else {
                if (this.X == null) {
                    xs xsVar = new xs(context);
                    this.X = xsVar;
                    b(xsVar);
                }
                this.z0 = this.X;
            }
        } else if ("asset".equals(scheme)) {
            if (this.X == null) {
                xs xsVar2 = new xs(context);
                this.X = xsVar2;
                b(xsVar2);
            }
            this.z0 = this.X;
        } else if ("content".equals(scheme)) {
            if (this.Y == null) {
                rp3 rp3Var = new rp3(context);
                this.Y = rp3Var;
                b(rp3Var);
            }
            this.z0 = this.Y;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            qz3 qz3Var = this.c;
            if (zEquals) {
                if (this.Z == null) {
                    try {
                        qz3 qz3Var2 = (qz3) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.Z = qz3Var2;
                        b(qz3Var2);
                    } catch (ClassNotFoundException unused) {
                        ez3.j0("Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        throw new RuntimeException("Error instantiating RTMP extension", e);
                    }
                    if (this.Z == null) {
                        this.Z = qz3Var;
                    }
                }
                this.z0 = this.Z;
            } else if ("udp".equals(scheme)) {
                if (this.w0 == null) {
                    wte wteVar = new wte();
                    this.w0 = wteVar;
                    b(wteVar);
                }
                this.z0 = this.w0;
            } else if ("data".equals(scheme)) {
                if (this.x0 == null) {
                    lz3 lz3Var = new lz3(false);
                    this.x0 = lz3Var;
                    b(lz3Var);
                }
                this.z0 = this.x0;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.y0 == null) {
                    iyb iybVar = new iyb(context);
                    this.y0 = iybVar;
                    b(iybVar);
                }
                this.z0 = this.y0;
            } else {
                this.z0 = qz3Var;
            }
        }
        return this.z0.G(yz3Var);
    }

    @Override // defpackage.qz3
    public final void H(cqe cqeVar) {
        cqeVar.getClass();
        this.c.H(cqeVar);
        this.b.add(cqeVar);
        c(this.o, cqeVar);
        c(this.X, cqeVar);
        c(this.Y, cqeVar);
        c(this.Z, cqeVar);
        c(this.w0, cqeVar);
        c(this.x0, cqeVar);
        c(this.y0, cqeVar);
    }

    @Override // defpackage.qz3
    public final Map a() {
        qz3 qz3Var = this.z0;
        return qz3Var == null ? Collections.emptyMap() : qz3Var.a();
    }

    public final void b(qz3 qz3Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            qz3Var.H((cqe) arrayList.get(i));
            i++;
        }
    }

    @Override // defpackage.qz3
    public final void close() {
        qz3 qz3Var = this.z0;
        if (qz3Var != null) {
            try {
                qz3Var.close();
            } finally {
                this.z0 = null;
            }
        }
    }

    @Override // defpackage.qz3
    public final Uri getUri() {
        qz3 qz3Var = this.z0;
        if (qz3Var == null) {
            return null;
        }
        return qz3Var.getUri();
    }

    @Override // defpackage.jz3
    public final int read(byte[] bArr, int i, int i2) {
        qz3 qz3Var = this.z0;
        qz3Var.getClass();
        return qz3Var.read(bArr, i, i2);
    }

    public h64(Context context, qz3 qz3Var) {
        this.a = context.getApplicationContext();
        qz3Var.getClass();
        this.c = qz3Var;
        this.b = new ArrayList();
    }
}
