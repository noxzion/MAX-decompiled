package defpackage;

import android.net.Uri;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ur6 {
    public static final HashSet s = new HashSet();
    public Uri a;
    public sr6 b;
    public int c;
    public hbc d;
    public rfc e;
    public gq6 f;
    public rr6 g;
    public boolean h;
    public boolean i;
    public boolean j;
    public u3b k;
    public k1b l;
    public Boolean m;
    public tac n;
    public Boolean o;
    public vl4 p;
    public int q;
    public String r;

    public static ur6 b(tr6 tr6Var) {
        ur6 ur6VarD = d(tr6Var.b);
        ur6VarD.f = tr6Var.h;
        tr6Var.getClass();
        ur6VarD.getClass();
        rr6 rr6Var = tr6Var.a;
        ur6VarD.g = rr6Var;
        ur6VarD.i = tr6Var.f;
        ur6VarD.j = tr6Var.g;
        ur6VarD.b = tr6Var.l;
        ur6VarD.c = tr6Var.m;
        if (rr6Var != rr6.c) {
            ur6VarD.r = null;
        }
        ur6VarD.l = tr6Var.q;
        ur6VarD.h = tr6Var.e;
        ur6VarD.k = tr6Var.k;
        ur6VarD.d = tr6Var.i;
        ur6VarD.n = tr6Var.r;
        ur6VarD.e = tr6Var.j;
        ur6VarD.m = tr6Var.p;
        ur6VarD.q = tr6Var.v;
        ur6VarD.r = tr6Var.u;
        ur6VarD.p = tr6Var.t;
        ur6VarD.o = tr6Var.s;
        return ur6VarD;
    }

    public static boolean c(Uri uri) {
        HashSet hashSet = s;
        if (hashSet != null && uri != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(uri.getScheme())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ur6 d(Uri uri) {
        ur6 ur6Var = new ur6();
        ur6Var.a = null;
        ur6Var.b = sr6.FULL_FETCH;
        ur6Var.c = 0;
        ur6Var.d = null;
        ur6Var.e = null;
        ur6Var.f = gq6.c;
        ur6Var.g = rr6.b;
        ur6Var.h = false;
        ur6Var.i = false;
        ur6Var.j = false;
        ur6Var.k = u3b.c;
        ur6Var.l = null;
        ur6Var.m = null;
        ur6Var.o = null;
        ur6Var.p = null;
        ur6Var.r = null;
        uri.getClass();
        ur6Var.a = uri;
        return ur6Var;
    }

    public final tr6 a() throws NumberFormatException {
        Uri uri = this.a;
        if (uri == null) {
            final String str = "Source must be set!";
            throw new RuntimeException(str) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                {
                    super("Invalid request builder: ".concat(str));
                }
            };
        }
        if ("res".equals(fye.b(uri))) {
            if (!this.a.isAbsolute()) {
                final String str2 = "Resource URI path must be absolute.";
                throw new RuntimeException(str2) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                    {
                        super("Invalid request builder: ".concat(str2));
                    }
                };
            }
            if (this.a.getPath().isEmpty()) {
                final String str3 = "Resource URI must not be empty";
                throw new RuntimeException(str3) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                    {
                        super("Invalid request builder: ".concat(str3));
                    }
                };
            }
            try {
                Integer.parseInt(this.a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                final String str4 = "Resource URI path must be a resource id.";
                throw new RuntimeException(str4) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                    {
                        super("Invalid request builder: ".concat(str4));
                    }
                };
            }
        }
        if (!"asset".equals(fye.b(this.a)) || this.a.isAbsolute()) {
            return new tr6(this);
        }
        final String str5 = "Asset URI path must be absolute.";
        throw new RuntimeException(str5) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
            {
                super("Invalid request builder: ".concat(str5));
            }
        };
    }
}
