package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class g64 implements oz3 {
    public ws X;
    public qp3 Y;
    public oz3 Z;
    public final Context a;
    public final ArrayList b;
    public final oz3 c;
    public ld5 o;
    public vte w0;
    public kz3 x0;
    public hyb y0;
    public oz3 z0;

    public g64(Context context, oz3 oz3Var) {
        this.a = context.getApplicationContext();
        oz3Var.getClass();
        this.c = oz3Var;
        this.b = new ArrayList();
    }

    public static void c(oz3 oz3Var, bqe bqeVar) {
        if (oz3Var != null) {
            oz3Var.O(bqeVar);
        }
    }

    @Override // defpackage.oz3
    public final long N(xz3 xz3Var) {
        swb.h(this.z0 == null);
        String scheme = xz3Var.a.getScheme();
        int i = mze.a;
        Uri uri = xz3Var.a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (zIsEmpty || "file".equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.o == null) {
                    ld5 ld5Var = new ld5(false);
                    this.o = ld5Var;
                    b(ld5Var);
                }
                this.z0 = this.o;
            } else {
                if (this.X == null) {
                    ws wsVar = new ws(context);
                    this.X = wsVar;
                    b(wsVar);
                }
                this.z0 = this.X;
            }
        } else if ("asset".equals(scheme)) {
            if (this.X == null) {
                ws wsVar2 = new ws(context);
                this.X = wsVar2;
                b(wsVar2);
            }
            this.z0 = this.X;
        } else if ("content".equals(scheme)) {
            if (this.Y == null) {
                qp3 qp3Var = new qp3(context);
                this.Y = qp3Var;
                b(qp3Var);
            }
            this.z0 = this.Y;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            oz3 oz3Var = this.c;
            if (zEquals) {
                if (this.Z == null) {
                    try {
                        oz3 oz3Var2 = (oz3) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.Z = oz3Var2;
                        b(oz3Var2);
                    } catch (ClassNotFoundException unused) {
                    } catch (Exception e) {
                        throw new RuntimeException("Error instantiating RTMP extension", e);
                    }
                    if (this.Z == null) {
                        this.Z = oz3Var;
                    }
                }
                this.z0 = this.Z;
            } else if ("udp".equals(scheme)) {
                if (this.w0 == null) {
                    vte vteVar = new vte();
                    this.w0 = vteVar;
                    b(vteVar);
                }
                this.z0 = this.w0;
            } else if ("data".equals(scheme)) {
                if (this.x0 == null) {
                    kz3 kz3Var = new kz3(false);
                    this.x0 = kz3Var;
                    b(kz3Var);
                }
                this.z0 = this.x0;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.y0 == null) {
                    hyb hybVar = new hyb(context);
                    this.y0 = hybVar;
                    b(hybVar);
                }
                this.z0 = this.y0;
            } else {
                this.z0 = oz3Var;
            }
        }
        return this.z0.N(xz3Var);
    }

    @Override // defpackage.oz3
    public final void O(bqe bqeVar) {
        bqeVar.getClass();
        this.c.O(bqeVar);
        this.b.add(bqeVar);
        c(this.o, bqeVar);
        c(this.X, bqeVar);
        c(this.Y, bqeVar);
        c(this.Z, bqeVar);
        c(this.w0, bqeVar);
        c(this.x0, bqeVar);
        c(this.y0, bqeVar);
    }

    @Override // defpackage.oz3
    public final Map a() {
        oz3 oz3Var = this.z0;
        return oz3Var == null ? Collections.emptyMap() : oz3Var.a();
    }

    public final void b(oz3 oz3Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            oz3Var.O((bqe) arrayList.get(i));
            i++;
        }
    }

    @Override // defpackage.oz3
    public final void close() {
        oz3 oz3Var = this.z0;
        if (oz3Var != null) {
            try {
                oz3Var.close();
            } finally {
                this.z0 = null;
            }
        }
    }

    @Override // defpackage.oz3
    public final Uri getUri() {
        oz3 oz3Var = this.z0;
        if (oz3Var == null) {
            return null;
        }
        return oz3Var.getUri();
    }

    @Override // defpackage.iz3
    public final int read(byte[] bArr, int i, int i2) {
        oz3 oz3Var = this.z0;
        oz3Var.getClass();
        return oz3Var.read(bArr, i, i2);
    }
}
