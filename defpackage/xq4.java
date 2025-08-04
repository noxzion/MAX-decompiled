package defpackage;

import com.facebook.common.file.FileUtils$CreateDirectoryException;
import java.io.File;
import java.io.IOException;
import java.util.Collection;

/* loaded from: classes.dex */
public final class xq4 implements bi4 {
    public final int a;
    public final o3e b;
    public final String c;
    public final gk9 d;
    public volatile b2b e;

    public xq4(int i, o3e o3eVar, String str, gk9 gk9Var) {
        this.a = i;
        this.d = gk9Var;
        this.b = o3eVar;
        this.c = str;
        Object obj = null;
        this.e = new b2b(obj, 16, obj);
    }

    @Override // defpackage.bi4
    public final bd5 a(Object obj, String str) {
        return h().a(obj, str);
    }

    @Override // defpackage.bi4
    public final void b() {
        try {
            h().b();
        } catch (IOException e) {
            if (m75.a.i(6)) {
                m75.a.e(xq4.class.getSimpleName(), "purgeUnexpectedResources", e);
            }
        }
    }

    @Override // defpackage.bi4
    public final long c(j64 j64Var) {
        return h().c(j64Var);
    }

    @Override // defpackage.bi4
    public final Collection d() {
        return h().d();
    }

    @Override // defpackage.bi4
    public final void e() {
        h().e();
    }

    @Override // defpackage.bi4
    public final jg8 f(Object obj, String str) {
        return h().f(obj, str);
    }

    public final void g() throws FileUtils$CreateDirectoryException {
        File file = new File((File) this.b.get(), this.c);
        try {
            d8.w(file);
            String absolutePath = file.getAbsolutePath();
            if (m75.a.i(3)) {
                m75.a.d(xq4.class.getSimpleName(), "Created cache directory " + absolutePath);
            }
            this.e = new b2b(file, 16, new m64(file, this.a, this.d));
        } catch (FileUtils$CreateDirectoryException e) {
            this.d.getClass();
            throw e;
        }
    }

    public final synchronized bi4 h() {
        bi4 bi4Var;
        File file;
        try {
            b2b b2bVar = this.e;
            if (((bi4) b2bVar.b) == null || (file = (File) b2bVar.c) == null || !file.exists()) {
                if (((bi4) this.e.b) != null && ((File) this.e.c) != null) {
                    gwf.l((File) this.e.c);
                }
                g();
            }
            bi4Var = (bi4) this.e.b;
            bi4Var.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return bi4Var;
    }

    @Override // defpackage.bi4
    public final boolean isExternal() {
        try {
            return h().isExternal();
        } catch (IOException unused) {
            return false;
        }
    }
}
