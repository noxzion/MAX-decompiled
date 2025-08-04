package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class wz5 implements d4e {
    public final boolean X;
    public final r7e Y = new r7e(new ke(2, this));
    public boolean Z;
    public final Context a;
    public final String b;
    public final ope c;
    public final boolean o;

    public wz5(Context context, String str, ope opeVar, boolean z, boolean z2) {
        this.a = context;
        this.b = str;
        this.c = opeVar;
        this.o = z;
        this.X = z2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        r7e r7eVar = this.Y;
        if (r7eVar.a()) {
            ((vz5) r7eVar.getValue()).close();
        }
    }

    @Override // defpackage.d4e
    public final sz5 getReadableDatabase() {
        return ((vz5) this.Y.getValue()).a(false);
    }

    @Override // defpackage.d4e
    public final sz5 getWritableDatabase() {
        return ((vz5) this.Y.getValue()).a(true);
    }

    @Override // defpackage.d4e
    public final void setWriteAheadLoggingEnabled(boolean z) {
        r7e r7eVar = this.Y;
        if (r7eVar.a()) {
            ((vz5) r7eVar.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.Z = z;
    }
}
