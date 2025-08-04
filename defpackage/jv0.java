package defpackage;

import java.io.File;

/* loaded from: classes2.dex */
public final class jv0 {
    public final File a;
    public final long b;
    public final long c;
    public final xv0 d;

    public jv0(File file, xv0 xv0Var) {
        this.a = file;
        this.b = file.length();
        this.c = file.lastModified();
        this.d = xv0Var;
    }

    public final String toString() {
        return "CacheEntry{file=" + this.a + ", length=" + this.b + ", lastModified=" + this.c + ", cacheType=" + this.d + '}';
    }
}
