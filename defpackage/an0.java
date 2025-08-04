package defpackage;

import android.util.Pair;
import com.facebook.fresco.middleware.HasExtraData;
import java.io.Closeable;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class an0 implements y4b {
    public final HashMap a;
    public final y4b b;
    public final boolean c;
    public final String d;
    public final String e;
    public final /* synthetic */ int f;
    public final m54 g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public an0(m54 m54Var, boolean z, y4b y4bVar) {
        this(y4bVar, "EncodedCacheKeyMultiplexProducer", HasExtraData.KEY_MULTIPLEX_ENCODED_COUNT, z);
        this.f = 1;
        this.g = m54Var;
    }

    @Override // defpackage.y4b
    public final void a(ah0 ah0Var, z4b z4bVar) {
        oa9 oa9Var;
        int i;
        boolean z;
        try {
            n06.s();
            ((ji0) z4bVar).c.j(z4bVar, this.d);
            Pair pairD = d(z4bVar);
            do {
                synchronized (this) {
                    synchronized (this) {
                        oa9Var = (oa9) this.a.get(pairD);
                    }
                }
                i = 1;
                if (oa9Var == null) {
                    synchronized (this) {
                        oa9Var = new oa9(this, pairD);
                        this.a.put(pairD, oa9Var);
                        z = true;
                    }
                } else {
                    z = false;
                }
            } while (!oa9Var.a(ah0Var, z4bVar));
            if (z) {
                if (!((ji0) z4bVar).g()) {
                    i = 2;
                }
                oa9Var.i(i);
            }
        } finally {
            n06.s();
        }
    }

    public final Closeable c(Closeable closeable) {
        switch (this.f) {
            case 0:
                return e13.o((e13) closeable);
            default:
                return ax4.a((ax4) closeable);
        }
    }

    public final Pair d(z4b z4bVar) {
        switch (this.f) {
            case 0:
                ji0 ji0Var = (ji0) z4bVar;
                return Pair.create(this.g.l(ji0Var.a, ji0Var.o), ji0Var.X);
            default:
                ji0 ji0Var2 = (ji0) z4bVar;
                tr6 tr6Var = ji0Var2.a;
                m54 m54Var = this.g;
                m54Var.getClass();
                return Pair.create(m54Var.o(tr6Var.b), ji0Var2.X);
        }
    }

    public final synchronized void e(Object obj, oa9 oa9Var) {
        if (this.a.get(obj) == oa9Var) {
            this.a.remove(obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public an0(m54 m54Var, bn0 bn0Var) {
        this(bn0Var, "BitmapMemoryCacheKeyMultiplexProducer", HasExtraData.KEY_MULTIPLEX_BITMAP_COUNT, false);
        this.f = 0;
        this.g = m54Var;
    }

    public an0(y4b y4bVar, String str, String str2, boolean z) {
        this.b = y4bVar;
        this.a = new HashMap();
        this.c = z;
        this.d = str;
        this.e = str2;
    }
}
