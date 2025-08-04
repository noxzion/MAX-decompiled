package defpackage;

import android.content.Context;
import java.io.File;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class wd5 {
    public static final /* synthetic */ k77[] f;
    public static final String g;
    public final Context a;
    public final nj4 b;
    public final nj4 c;
    public final nj4 d;
    public final r7e e = new r7e(new xd3(26));

    static {
        khb khbVar = new khb(wd5.class, "fileSystem", "getFileSystem()Lru/ok/tamtam/FileSystem;", 0);
        n7c n7cVar = m7c.a;
        f = new k77[]{khbVar, wn6.e(n7cVar, wd5.class, "exceptionHandler", "getExceptionHandler()Lru/ok/tamtam/ExceptionHandler;", 0), wn6.f(wd5.class, "dispatcher", "getDispatcher()Lru/ok/tamtam/coroutines/IoDispatcher;", 0, n7cVar), wn6.f(wd5.class, "serverPrefs", "getServerPrefs()Lru/ok/tamtam/prefs/ServerPrefs;", 0, n7cVar)};
        g = wd5.class.getName();
    }

    public wd5(Context context, nj4 nj4Var, nj4 nj4Var2, nj4 nj4Var3) {
        this.a = context;
        this.b = nj4Var;
        this.c = nj4Var2;
        this.d = nj4Var3;
    }

    public final void a(File file, boolean z) {
        if (file == null) {
            udd.T(g, "file is null!", new Object[0]);
            return;
        }
        ou3 ou3Var = (ou3) this.e.getValue();
        k77 k77Var = f[2];
        xs7.E(ou3Var, ((b27) this.c.get()).a.plus(sk9.a), null, new vd5(file, this, z, null), 2);
    }

    public final void b(File file) {
        try {
            k77 k77Var = f[3];
            vqc vqcVar = (vqc) ((xzc) this.d.get());
            vqcVar.getClass();
            PmsKey pmsKey = PmsKey.f61maxdownloadedsizefornotifykb;
            long j = LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY;
            a(file, ((long) ((int) vqcVar.o(pmsKey, j))) < gwf.h(file.length(), 0L) / j);
        } catch (Throwable th) {
            udd.s(g, "notifyWithForegroundCheckAndSize fail!", th);
        }
    }
}
