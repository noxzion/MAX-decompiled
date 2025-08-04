package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class p64 implements ul4 {
    public static final SparseArray c;
    public final gv0 a;
    public final Executor b;

    static {
        SparseArray sparseArray = new SparseArray();
        try {
            sparseArray.put(0, b(cy3.class));
        } catch (ClassNotFoundException unused) {
        }
        try {
            sparseArray.put(2, b(vh6.class));
        } catch (ClassNotFoundException unused2) {
        }
        try {
            sparseArray.put(1, b(Class.forName("androidx.media3.exoplayer.smoothstreaming.offline.SsDownloader")));
        } catch (ClassNotFoundException unused3) {
        }
        c = sparseArray;
    }

    public p64(gv0 gv0Var, ExecutorService executorService) {
        this.a = gv0Var;
        this.b = executorService;
    }

    public static Constructor b(Class cls) {
        try {
            return cls.asSubclass(tl4.class).getConstructor(l68.class, gv0.class, Executor.class);
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException("Downloader constructor missing", e);
        }
    }

    public final tl4 a(pl4 pl4Var) {
        x58 x58Var;
        r58 r58Var;
        Constructor constructor;
        a68 a68Var;
        x58 x58Var2;
        r58 r58Var2;
        a68 a68Var2;
        int iJ = oze.J(pl4Var.b, pl4Var.c);
        Executor executor = this.b;
        gv0 gv0Var = this.a;
        Uri uri = pl4Var.b;
        if (iJ != 0 && iJ != 1 && iJ != 2) {
            if (iJ != 4) {
                throw new IllegalArgumentException(wn6.h(iJ, "Unsupported type: "));
            }
            r58 r58Var3 = new r58();
            q44 q44Var = new q44();
            List listEmptyList = Collections.emptyList();
            e8c e8cVar = e8c.X;
            x58 x58Var3 = new x58();
            d68 d68Var = d68.d;
            oyb.k(((Uri) q44Var.e) == null || ((UUID) q44Var.d) != null);
            if (uri != null) {
                r58Var2 = r58Var3;
                a68Var2 = new a68(uri, null, ((UUID) q44Var.d) != null ? new w58(q44Var) : null, null, listEmptyList, pl4Var.Y, e8cVar, null, -9223372036854775807L);
                x58Var2 = x58Var3;
            } else {
                x58Var2 = x58Var3;
                r58Var2 = r58Var3;
                a68Var2 = null;
            }
            return new mgb(new l68("", new v58(r58Var2), a68Var2, new z58(x58Var2), z78.J, d68Var), gv0Var, executor);
        }
        Constructor constructor2 = (Constructor) c.get(iJ);
        if (constructor2 == null) {
            throw new IllegalStateException(wn6.h(iJ, "Module missing for content type "));
        }
        r58 r58Var4 = new r58();
        q44 q44Var2 = new q44();
        Collections.emptyList();
        e8c e8cVar2 = e8c.X;
        x58 x58Var4 = new x58();
        d68 d68Var2 = d68.d;
        List list = pl4Var.o;
        List listEmptyList2 = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
        oyb.k(((Uri) q44Var2.e) == null || ((UUID) q44Var2.d) != null);
        if (uri != null) {
            r58Var = r58Var4;
            constructor = constructor2;
            a68Var = new a68(uri, null, ((UUID) q44Var2.d) != null ? new w58(q44Var2) : null, null, listEmptyList2, pl4Var.Y, e8cVar2, null, -9223372036854775807L);
            x58Var = x58Var4;
        } else {
            x58Var = x58Var4;
            r58Var = r58Var4;
            constructor = constructor2;
            a68Var = null;
        }
        try {
            return (tl4) constructor.newInstance(new l68("", new v58(r58Var), a68Var, new z58(x58Var), z78.J, d68Var2), gv0Var, executor);
        } catch (Exception e) {
            throw new IllegalStateException(wn6.h(iJ, "Failed to instantiate downloader for content type "), e);
        }
    }
}
